package cn.kycraft.kuayue.interlocking.survey;

import cn.kycraft.kuayue.interlocking.signal.SignalModule;

import cn.kycraft.lattice.core.saved.SavedSystem;

import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public final class CopySurveyDocument extends CustomRecipe {
    public static final RecipeSerializer<CopySurveyDocument> SERIALIZER =
            new SimpleCraftingRecipeSerializer<>(CopySurveyDocument::new);

    // A crafting grid can calculate its result repeatedly before anyone actually takes it.
    private final Map<ItemStack, UUID> previews =
            Collections.synchronizedMap(new WeakHashMap<>());

    public CopySurveyDocument(net.minecraft.resources.ResourceLocation id, CraftingBookCategory category) {
        super(id, category);
    }

    private static List<ItemStack> items(CraftingContainer input) {
        var items = new ArrayList<ItemStack>();
        for (int i = 0; i < input.getContainerSize(); i++) {
            var stack = input.getItem(i);
            if (!stack.isEmpty()) items.add(stack);
        }
        return items;
    }

    @Override
    public boolean matches(CraftingContainer input, Level level) {
        var items = items(input);
        if (items.size() != 2) return false;
        if (items.stream().anyMatch(SurveyPaper::isSheet))
            return items.stream()
                            .anyMatch(
                                    stack ->
                                            SurveyPaper.isSheet(stack)
                                                    && StationSheet.of(stack).measured())
                    && items.stream()
                            .anyMatch(stack -> stack.is(net.minecraft.world.item.Items.PAPER));
        return items.stream().anyMatch(LineApproval::isIssued)
                && items.stream()
                        .anyMatch(stack -> stack.is(SignalModule.BLANK_LINE_CARD.getEntry()));
    }

    @Override
    public ItemStack assemble(CraftingContainer input, RegistryAccess registries) {
        return items(input).stream()
                .filter(CopySurveyDocument::original)
                .findFirst()
                .map(this::preview)
                .orElse(ItemStack.EMPTY);
    }

    private ItemStack preview(ItemStack stack) {
        var output = stack.copyWithCount(1);
        if (SurveyPaper.isSheet(stack) && PaperArchive.onServer()) {
            var id = previews.computeIfAbsent(stack, ignored -> UUID.randomUUID());
            cn.kycraft.lattice.compat.component.ItemComponents.set(output, SavedSystem.ITEM_SAVE_ID.getEntry(), id);
        }
        return output;
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingContainer input) {
        var remaining = NonNullList.withSize(input.getContainerSize(), ItemStack.EMPTY);
        for (int i = 0; i < input.getContainerSize(); i++) {
            var source = input.getItem(i);
            if (!original(source)) continue;
            remaining.set(i, source.copyWithCount(1));
            if (SurveyPaper.isSheet(source) && PaperArchive.onServer()) {
                var id = previews.remove(source);
                if (id != null) PaperArchive.createCopy(source, id);
            }
        }
        return remaining;
    }

    private static boolean original(ItemStack stack) {
        return LineApproval.isIssued(stack) || SurveyPaper.isSheet(stack);
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return SERIALIZER;
    }
}

package com.lowdragmc.lowdraglib2.gui.ui.style;

public final class StylesheetManager {
    public static final StylesheetManager INSTANCE = new StylesheetManager();
    public static final String MC = "mc";
    public static final String GDP = "gdp";
    public static final Stylesheet GDP_SHEET = new Stylesheet();

    private final Stylesheet mcSheet = new Stylesheet();

    private StylesheetManager() {}

    public Stylesheet getStylesheetSafe(String id) {
        if (id == null) return mcSheet;
        return id.equals(GDP) ? GDP_SHEET : mcSheet;
    }
}

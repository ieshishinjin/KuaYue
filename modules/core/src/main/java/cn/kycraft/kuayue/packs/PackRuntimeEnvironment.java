package cn.kycraft.kuayue.packs;

import java.io.Serializable;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Runtime versions supplied by the host adapter.
 */
public record PackRuntimeEnvironment(Map<String, String> versions) implements Serializable {
    public PackRuntimeEnvironment {
        Objects.requireNonNull(versions, "versions");
        LinkedHashMap<String, String> copy = new LinkedHashMap<>();
        for (String modId : PackManifest.HOST_MODS) {
            String version = versions.get(modId);
            if (version == null || version.isBlank()) {
                continue;
            }
            copy.put(modId, version);
        }
        for (String modId : PackManifest.REQUIRED_HOST_MODS) {
            if (!copy.containsKey(modId)) {
                throw new IllegalArgumentException("Missing runtime version for mod: " + modId);
            }
        }
        if (!copy.containsKey("forge") && !copy.containsKey("neoforge")) {
            throw new IllegalArgumentException("Missing runtime version for mod: forge");
        }
        versions = Collections.unmodifiableMap(copy);
    }

    public String version(String modId) {
        return versions.get(modId);
    }
}

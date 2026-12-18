package dev.deepfreezeinfo;

import net.minecraft.resources.Identifier;

public final class DeepFreezeInfo {
    public static final String MOD_ID = "deepfreezeinfo";

    public static final Identifier BRITTLE_ICE = id("brittle_ice");
    public static final Identifier ICICLE = id("icicle");
    public static final Identifier JUKEBOX_PLAYLIST = id("jukebox_playlist");

    private DeepFreezeInfo() {}

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}

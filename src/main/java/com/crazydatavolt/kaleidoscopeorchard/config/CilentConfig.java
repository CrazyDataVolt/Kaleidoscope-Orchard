package com.crazydatavolt.kaleidoscopeorchard.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class CilentConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue CAKE_WITH_SPECIAL_OUTLINE = BUILDER
            .define("cake_with_special_outline", true);

    public static final ModConfigSpec SPEC = BUILDER.build();
}

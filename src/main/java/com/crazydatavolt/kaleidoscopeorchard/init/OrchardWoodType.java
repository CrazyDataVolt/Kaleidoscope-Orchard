package com.crazydatavolt.kaleidoscopeorchard.init;

import com.crazydatavolt.kaleidoscopeorchard.KaleidoscopeOrchard;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class OrchardWoodType {
    public static final BlockSetType PEACH_SET = BlockSetType.register(
            new BlockSetType("peach")
    );

    public static final WoodType PEACH = WoodType.register(
            new WoodType("peach", PEACH_SET)
    );

    public static final BlockSetType RUTACEAE_SET = BlockSetType.register(
            new BlockSetType(KaleidoscopeOrchard.path("rutaceae").toString())
    );

    public static final WoodType RUTACEAE = WoodType.register(
            new WoodType(KaleidoscopeOrchard.path("rutaceae").toString(), RUTACEAE_SET)
    );


    public static final BlockSetType ROSACEAE_SET = BlockSetType.register(
            new BlockSetType("rosaceae")
    );

    public static final WoodType ROSACEAE = new WoodType(
            "rosaceae", ROSACEAE_SET);
}

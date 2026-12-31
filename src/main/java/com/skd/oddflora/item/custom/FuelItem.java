package com.skd.oddflora.item.custom;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;

public class FuelItem extends BlockItem {
    private final int burnTime;

    public FuelItem(Block pBlock, Properties pProperties, int burnTime) {
        super(pBlock, pProperties);
        this.burnTime = burnTime;
    }

    public int getBurnTime() {
        return this.burnTime;
    }
}

package net.foxyas.changedaddon.datagen.ability_tree;

import net.ltxprogrammer.changed.datagen.ability.AbilityTreeDataProvider;
import net.minecraft.data.PackOutput;

public abstract class AbilityTreeProvider extends AbilityTreeDataProvider {

    public AbilityTreeProvider(PackOutput output, String modid) {
        super(output, modid);
    }
}

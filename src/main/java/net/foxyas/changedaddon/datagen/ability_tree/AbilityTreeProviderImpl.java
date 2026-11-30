package net.foxyas.changedaddon.datagen.ability_tree;

import net.foxyas.changedaddon.ChangedAddonMod;
import net.foxyas.changedaddon.init.ChangedAddonTransfurVariants;
import net.ltxprogrammer.changed.data.RegistryElementPredicate;
import net.ltxprogrammer.changed.datagen.ability.AbilityTreeDataProvider;
import net.ltxprogrammer.changed.entity.variant.TransfurVariant;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class AbilityTreeProviderImpl extends AbilityTreeProvider {
    public static final String DEFAULT_ABILITIES = "/default_abilities";

    public AbilityTreeProviderImpl(PackOutput output) {
        super(output, ChangedAddonMod.MODID);
    }

    @Override
    protected void addTrees() {
        for (RegistryObject<TransfurVariant<?>> variant : ChangedAddonTransfurVariants.REGISTRY.getEntries()) {
            ResourceLocation variantId = variant.getId();
            ResourceLocation treeLoc = treeLocation(variantId);

            addTree(treeLoc, new AbilityTreeBuilder(List.of(
                    RegistryElementPredicate.forID(registry, variantId)
            )).hidden(true));
        }
    }

    public static ResourceLocation treeLocation(ResourceLocation variantId) {
        return variantId.withPath(variantId.getPath() + DEFAULT_ABILITIES);
    }
}

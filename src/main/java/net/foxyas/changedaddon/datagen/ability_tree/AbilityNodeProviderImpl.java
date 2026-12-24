package net.foxyas.changedaddon.datagen.ability_tree;

import net.foxyas.changedaddon.ChangedAddonMod;
import net.foxyas.changedaddon.init.ChangedAddonTransfurVariants;
import net.ltxprogrammer.changed.ability.tree.PartialNode.TreeReference;
import net.ltxprogrammer.changed.ability.tree.condition.TrueCondition;
import net.ltxprogrammer.changed.ability.tree.effects.EnableFeatureNodeEffect;
import net.ltxprogrammer.changed.ability.tree.effects.UnlockActiveAbilityNodeEffect;
import net.ltxprogrammer.changed.datagen.ability.AbilityNodeDataProvider;
import net.ltxprogrammer.changed.entity.variant.TransfurVariant;
import net.ltxprogrammer.changed.init.ChangedVariantFeatures;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class AbilityNodeProviderImpl extends AbilityNodeDataProvider {

    public AbilityNodeProviderImpl(PackOutput output) {
        super(output, ChangedAddonMod.MODID);
    }

    @Override
    protected void addNodes() {
        for (RegistryObject<TransfurVariant<?>> variant : ChangedAddonTransfurVariants.REGISTRY.getEntries()) {
            ResourceLocation variantId = variant.getId();
            ResourceLocation treeLoc = AbilityTreeProviderImpl.treeLocation(variantId);

            AbilityNodeBuilder node = AbilityNodeBuilder.builder()
                    .parent(new TreeReference(treeLoc));

            for (var ability : variant.get().getDefaultAbilities()) {
                node.acquiredEffect(new UnlockActiveAbilityNodeEffect(ability.get(), 0));
            }

            if (variantId.equals(ChangedAddonTransfurVariants.PHOENIX_FOX_HYBRID.getId())) {
                for (var feature : List.of(ChangedVariantFeatures.FLIGHT, ChangedVariantFeatures.FLIGHT_UNLIMITED_STAMINA,
                        ChangedVariantFeatures.FLIGHT_PASSIVE_GLIDE)) {
                    node.acquiredEffect(new EnableFeatureNodeEffect(TrueCondition.INSTANCE, feature.get(), 1.0));
                }
            }

            addNode(treeLoc, node);
        }
    }
}

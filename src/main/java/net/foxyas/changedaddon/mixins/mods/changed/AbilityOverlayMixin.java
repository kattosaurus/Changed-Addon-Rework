package net.foxyas.changedaddon.mixins.mods.changed;

import net.foxyas.changedaddon.configuration.ChangedAddonServerConfiguration;
import net.foxyas.changedaddon.variant.TransfurVariantInstanceExtensor;
import net.ltxprogrammer.changed.ability.AbstractAbility;
import net.ltxprogrammer.changed.ability.AbstractAbilityInstance;
import net.ltxprogrammer.changed.ability.KeyReference;
import net.ltxprogrammer.changed.client.gui.AbilityOverlay;
import net.ltxprogrammer.changed.client.gui.AbstractRadialScreen;
import net.ltxprogrammer.changed.entity.variant.TransfurVariantInstance;
import net.ltxprogrammer.changed.util.Transition;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static net.ltxprogrammer.changed.client.gui.AbilityOverlay.renderBackground;
import static net.ltxprogrammer.changed.client.gui.AbilityOverlay.renderForeground;

@Mixin(value = AbilityOverlay.class, remap = false)
public class AbilityOverlayMixin {

    /**
     * Changed 0.16.0 changed the callback used by {@code renderSelectedAbility} from a
     * BiConsumer to an AbilityVisitor, so the injected handler has to use the new
     * (offset, screenHeight, graphics, colors, player, variant, index, count, key,
     * ability, instance) descriptor.
     */
    @Inject(method = "lambda$renderSelectedAbility$0", at = @At("HEAD"))
    private static void renderSelectedAbility(int offset, int screenHeight, GuiGraphics graphics,
                                              AbstractRadialScreen.ColorScheme color, Player player,
                                              TransfurVariantInstance<?> variant, int index, int count,
                                              KeyReference key, AbstractAbility<?> ability,
                                              AbstractAbilityInstance abilityInstance, CallbackInfo ci) {
        // The visitor is invoked once for every ability slot; only draw our extra
        // ability on the first invocation so it is not rendered multiple times.
        if (index != 0 || !(variant instanceof TransfurVariantInstanceExtensor extensor)) return;
        if (!ChangedAddonServerConfiguration.ALLOW_SECOND_ABILITY_USE.get()) return;

        AbstractAbilityInstance secondAbility = extensor.getSecondSelectedAbilityInstance();
        if (secondAbility == null || secondAbility.getUseType() == AbstractAbility.UseType.MENU) return;
        if (variant.isTemporaryFromSuit() || !variant.shouldApplyAbilities()) return;

        float partialTick = Minecraft.getInstance().getPartialTick();
        int secondOffset = (int) (Transition.easeInOutSine(Mth.clamp(Mth.map(
                (float) extensor.getTicksSinceSecondAbilityActivity() + partialTick,
                100.0F, 130.0F, 0.0F, 1.0F), 0.0F, 1.0F)) * 40.0F);
        if (secondOffset >= 39) return;

        renderBackground((10 + 32) - secondOffset, screenHeight - 42 + secondOffset, graphics, color, player, variant, secondAbility);
        renderForeground((15 + 32) - secondOffset, screenHeight - 47 + secondOffset, graphics, color, player, variant, secondAbility);
    }
}

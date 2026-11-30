package net.foxyas.changedaddon.mixins.entity.changedEntity;

import net.foxyas.changedaddon.entity.api.DarkLatexWolfPupAgeAccessor;
import net.ltxprogrammer.changed.entity.ChangedEntity;
import net.ltxprogrammer.changed.entity.beast.DarkLatexWolfPup;
import net.ltxprogrammer.changed.init.ChangedItems;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ChangedEntity.class, remap = false)
public abstract class TamedDarkLatexWolfPupMixin extends Monster {

    protected TamedDarkLatexWolfPupMixin(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true, remap = true)
    private void changedaddon$growTamedPupWithGoo(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        if (!(((Object) this) instanceof DarkLatexWolfPup pup)) return;

        ItemStack stack = player.getItemInHand(hand);
        boolean isTameItem = stack.is(ChangedItems.WHITE_LATEX_GOO.get()) || stack.is(ChangedItems.ORANGE.get());
        if (!isTameItem || !pup.isTame()) return;

        if (!pup.level().isClientSide) {
            ((DarkLatexWolfPupAgeAccessor) pup).changedaddon$addAge(5000);
            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }

        cir.setReturnValue(InteractionResult.sidedSuccess(pup.level().isClientSide));
    }
}

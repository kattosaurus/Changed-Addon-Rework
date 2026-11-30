package net.foxyas.changedaddon.mixins.entity.changedEntity;

import net.foxyas.changedaddon.entity.api.DarkLatexWolfPupAgeAccessor;
import net.ltxprogrammer.changed.entity.beast.DarkLatexWolfPup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(value = DarkLatexWolfPup.class, remap = false)
public abstract class DarkLatexWolfPupAgeAccessorMixin implements DarkLatexWolfPupAgeAccessor {

    @Shadow
    protected int age;

    @Override
    public void changedaddon$addAge(int amount) {
        this.age += amount;
    }
}

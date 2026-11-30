package net.foxyas.changedaddon.entity.defaults.tamable;

import net.ltxprogrammer.changed.entity.ChangedEntity;
import net.ltxprogrammer.changed.entity.TamableLatexEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractTamableLatexEntity extends ChangedEntity implements TamableLatexEntity {
    public AbstractTamableLatexEntity(EntityType<? extends ChangedEntity> type, Level level) {
        super(type, level);
    }

    public static LootTable.@NotNull Builder getLoot() {
        return LootTable.lootTable();
    }

    @Override
    public boolean wantsToAttack(LivingEntity target, LivingEntity owner) {
        return !(target instanceof AbstractTamableLatexEntity) && super.wantsToAttack(target, owner);
    }
}

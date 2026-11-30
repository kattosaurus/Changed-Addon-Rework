package net.foxyas.changedaddon.entity.defaults.tamable;

import net.foxyas.changedaddon.entity.api.TamableLatexEntityWithTameFunction;
import net.foxyas.changedaddon.menu.TamedLatexInventoryMenu;
import net.foxyas.changedaddon.menu.TamedLatexMenu;
import net.ltxprogrammer.changed.ability.active.GrabEntityAbilityInstance;
import net.ltxprogrammer.changed.entity.ai.TamedEntityAttackCondition;
import net.ltxprogrammer.changed.entity.ai.TamedEntityFavor;
import net.ltxprogrammer.changed.entity.beast.AbstractSnowLeopard;
import net.ltxprogrammer.changed.init.ChangedAbilities;
import net.ltxprogrammer.changed.init.ChangedTamedEntityFavors;
import net.ltxprogrammer.changed.process.ProcessTransfur;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

@Deprecated
public abstract class AbstractExp2SnepChangedEntityFavors extends AbstractExp2SnepChangedEntity implements TamableLatexEntityWithTameFunction {
    public static final int OWNER_HOSTILE_DURATION_TICKS = 600;

    public AbstractExp2SnepChangedEntityFavors(EntityType<? extends AbstractSnowLeopard> type, Level level) {
        super(type, level);
    }

    @Override
    public boolean canDoFavor(TamedEntityFavor favor) {
        if (this.isUnfusedFromHost())
            return favor != ChangedTamedEntityFavors.SUIT_OWNER.get();
        return true;
    }

    @Override
    public boolean wantsToAttack(LivingEntity target, LivingEntity owner) {
        if (target instanceof AbstractExp2SnepChangedEntityFavors)
            return false;
        if (getAttackCondition() == TamedEntityAttackCondition.NEVER)
            return false;
        return super.wantsToAttack(target, owner);
    }

    @Override
    public boolean isInteractingWith(LivingEntity entity) {
        if (entity instanceof Player player) {
            if (player.containerMenu instanceof TamedLatexMenu menu)
                return menu.tamedLatex == this;
            if (player.containerMenu instanceof TamedLatexInventoryMenu menu)
                return menu.tamedLatex == this;
        }

        return super.isInteractingWith(entity);
    }

    @Override
    protected boolean isTamableBy(Player player) {
        return true;
    }

    @Override
    protected float getTameChance(Player player, ItemStack itemStack) {
        return ProcessTransfur.isPlayerTransfurred(player) ? 1.0F / 12.0F : 0.5F;
    }

    @Override
    protected boolean isHealItem(ItemStack itemStack) {
        return isTameItem(itemStack);
    }

    @Override
    protected float getItemHealAmount(Player player, ItemStack itemStack) {
        return 2.0F;
    }

    @Override
    public boolean hasFavorSystem() {
        return true;
    }

    @Override
    public void tameEntityForPlayer(Player player) {
        this.tame(player);
    }

    @Override
    public void onDamagedBy(LivingEntity source) {
        super.onDamagedBy(source);
        if (source instanceof Player player && player.isCreative())
            return;
        if (getAttackCondition() == TamedEntityAttackCondition.NEVER)
            return;

        double d0 = this.getAttributeValue(Attributes.FOLLOW_RANGE);
        AABB aabb = AABB.unitCubeFromLowerCorner(this.position()).inflate(d0, 10.0D, d0);
        this.level().getEntitiesOfClass(AbstractExp2SnepChangedEntityFavors.class, aabb, EntitySelector.NO_SPECTATORS).forEach(nearby -> {
            if (nearby.getTarget() == null && !nearby.isAlliedTo(source))
                nearby.setTarget(source);
        });
    }

    @Override
    protected void setAttributes(AttributeMap attributes) {
        super.setAttributes(attributes);
        attributes.getInstance(Attributes.FOLLOW_RANGE).setBaseValue(25.0);
    }

    @Override
    public boolean tryTransfurTarget(Entity entity) {
        if (entity instanceof LivingEntity livingEntity && this.getUnderlyingPlayer() == null) {
            if (!getAttackType().test(this, livingEntity))
                return false;
        }

        return super.tryTransfurTarget(entity);
    }

    public boolean forceOwnerGrabControl() {
        return true;
    }

    public boolean forceOwnerGrabSuit() {
        return true;
    }

    @Override
    public void tick() {
        super.tick();

        GrabEntityAbilityInstance grabAbility = getAbilityInstance(ChangedAbilities.GRAB_ENTITY_ABILITY.get());
        if (grabAbility != null && grabAbility.grabbedEntity != null && grabAbility.grabbedEntity == this.getOwner()) {
            if (forceOwnerGrabControl())
                grabAbility.grabbedHasControl = true;
            if (forceOwnerGrabSuit())
                grabAbility.suited = true;
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);

        GrabEntityAbilityInstance grabAbility = getAbilityInstance(ChangedAbilities.GRAB_ENTITY_ABILITY.get());
        if (grabAbility != null) {
            CompoundTag grabAbilityTag = new CompoundTag();
            grabAbility.saveData(grabAbilityTag);
            tag.put("grabAbility", grabAbilityTag);
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);

        if (tag.contains("grabAbility")) {
            GrabEntityAbilityInstance grabAbility = getAbilityInstance(ChangedAbilities.GRAB_ENTITY_ABILITY.get());
            if (grabAbility != null)
                grabAbility.readData(tag.getCompound("grabAbility"));
        }
    }
}

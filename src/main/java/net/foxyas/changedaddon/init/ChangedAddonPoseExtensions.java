package net.foxyas.changedaddon.init;

import net.foxyas.changedaddon.ChangedAddonMod;
import net.ltxprogrammer.changed.entity.PoseExtension;
import net.ltxprogrammer.changed.init.ChangedRegistry;
import net.minecraft.world.entity.Pose;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ChangedAddonPoseExtensions {

    public static final DeferredRegister<PoseExtension> REGISTRY = ChangedRegistry.POSE_EXTENSION.createDeferred(ChangedAddonMod.MODID);

    public static final RegistryObject<PoseExtension> SPIN_ATTACK_PASSTHROUGH = REGISTRY.register("spin_attack_passthrough",
            () -> PoseExtension.passthrough(Pose.SPIN_ATTACK));
}

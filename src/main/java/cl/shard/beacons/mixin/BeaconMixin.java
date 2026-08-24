package cl.shard.beacons.mixin;

import cl.shard.beacons.BeaconConfig;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;


@Mixin(BeaconBlockEntity.class)
public class BeaconMixin {
	private BeaconMixin () {}

	/**
	 * The double 'd' is the first double stored in this method (the radius).
	 */
	@ModifyVariable(
			method = "applyEffects",
			at = @At("STORE"),
			ordinal = 0
	)
	private static double customBeaconRange(double d, Level level, BlockPos pos, int beaconLevel,
											@Nullable Holder<MobEffect> primary,
											@Nullable Holder<MobEffect> secondary) {

		int[] range = BeaconConfig.INSTANCE.range;

		// Check if array is correct and return the corresponding value
		if (beaconLevel >= 0 && beaconLevel < range.length) {
			return (double)range[beaconLevel];
		}

		// Return default value if you fugged up the config
		return d;

		//int[] range = {0, 16, 32, 64, 128};
		//return (double)range[beaconLevel];
	}
}
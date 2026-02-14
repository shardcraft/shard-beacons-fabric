package cl.shard.beacons.mixin;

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

		// Vanilla: d = (double)(beaconLevel * 10 + 10);
		// Custom: Let's make it 25 blocks per level + 50 base.
		int[] range = {0, 16, 32, 64, 128};
		return (double) range[beaconLevel];
	}
}
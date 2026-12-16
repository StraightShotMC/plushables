package com.khazoda.plushables.block.plushable;

import com.khazoda.plushables.block.BasePlushable;
import com.khazoda.plushables.block.interaction.InteractionEffectBuilder;
import com.khazoda.plushables.block.interaction.InteractionEffectData;
import com.khazoda.plushables.block.tooltip.TooltipDataBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PlushableSnowieBlock extends BasePlushable {
  public PlushableSnowieBlock(Properties settings) {
    super(settings,
        TooltipDataBuilder.create()
            .number(45)
            .artist("Khazoda")
            .creationDate("25th December 2024")
            .build(),
        InteractionEffectBuilder.create()
            .cooldown(20)
                .sound(BlockSoundSets.SNOW, set -> set.placeSound().map(Holder::value).orElse(((InteractionEffectData.Sound.Event) InteractionEffectData.DEFAULT.soundEvent()).event()))
            .volume(0.75f)
            .pitch(1.15f)
            .particle(ParticleTypes.SNOWFLAKE)
            .particleCount(4)
            .particleSpread(1.1)
            .build());
  }

  @Override
  public VoxelShape useShape() {
    VoxelShape shape = Shapes.empty();
    shape = Shapes.join(shape, Shapes.box(0.234375, 0, 0.234375, 0.765625, 0.375, 0.765625), BooleanOp.OR);
    shape = Shapes.join(shape, Shapes.box(0.296875, 0.375, 0.296875, 0.703125, 0.765625, 0.703125), BooleanOp.OR);
    shape = Shapes.join(shape, Shapes.box(0.21875, 0.375, 0.21875, 0.78125, 0.5, 0.78125), BooleanOp.OR);

    return shape;
  }
}
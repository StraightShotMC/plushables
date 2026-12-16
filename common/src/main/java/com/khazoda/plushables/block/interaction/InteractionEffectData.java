package com.khazoda.plushables.block.interaction;

import com.khazoda.plushables.registry.MainRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

public record InteractionEffectData(Sound soundEvent, float soundVolume, float soundPitch,
                                    @Nullable ParticleOptions particleEffect, int particleCount, double particleSpread,
                                    float particleYOffset, int cooldownPeriod, int lightLevel) {
  public static final InteractionEffectData DEFAULT = new InteractionEffectData(new Sound.Event(MainRegistry.PLUSHABLE_GENERIC.get()), 2.0F, 1.0F, null, 0, 0.5, 0, 10, 0);

  public interface Sound {
    record EventHolder(Holder<SoundEvent> event) implements Sound{
      @Override
      public SoundEvent get(ServerLevel level) {
        return event.value();
      }
    }
    record Event(SoundEvent event) implements Sound{
      @Override
      public SoundEvent get(ServerLevel level) {
        return event;
      }
    }
    record BlockSoundSet(ResourceKey<net.minecraft.world.level.block.sounds.BlockSoundSet> soundSet, Function<net.minecraft.world.level.block.sounds.BlockSoundSet, SoundEvent> eventGetter) implements Sound{
      @Override
      public SoundEvent get(ServerLevel level) {
        return level.registryAccess().get(this.soundSet).map(Holder::value).map(eventGetter).orElseGet(MainRegistry.PLUSHABLE_GENERIC);
      }
    }
    SoundEvent get(ServerLevel level);
  }
}
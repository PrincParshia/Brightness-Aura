package princ.brightaura.client.mixin.renderer;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import static princ.brightaura.client.Constants.*;

@Mixin(LightmapRenderStateExtractor.class)
public class LightmapRenderStateExtractorMixin {

    @Shadow
    @Final
    private Minecraft minecraft;

    @ModifyExpressionValue(
            method = "extract",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/renderer/LightmapRenderStateExtractor;needsUpdate:Z",
                    opcode = Opcodes.GETFIELD
            )
    )
    boolean brightnessAura$modifyNeedsUpdate(boolean needsUpdate) {
        if (brightnessState().execTransition) {
            return true;
        }
        return needsUpdate;
    }

    @ModifyExpressionValue(
            method = "extract",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/OptionInstance;get()Ljava/lang/Object;",
                    ordinal = 1
            )
    )
    Object brightnessAura$modifyGamma(Object gamma, LightmapRenderState renderState, float partialTicks) {
        DeltaTracker deltaTracker = this.minecraft.getDeltaTracker();
        return calcGamma(brightnessState(), config().transition, deltaTracker.getGameTimeDeltaTicks());
    }
}

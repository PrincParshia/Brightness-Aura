package princ.brightaura.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import princ.brightaura.client.OptionInstanceImpl;

@Mixin(Options.class)
public class OptionsMixin {

    @WrapOperation(
            method = "<init>",
            at = @At(
                    value = "NEW",
                    target = "(Ljava/lang/String;Lnet/minecraft/client/OptionInstance$TooltipSupplier;Lnet/minecraft/client/OptionInstance$CaptionBasedToString;Lnet/minecraft/client/OptionInstance$ValueSet;Ljava/lang/Object;Lnet/minecraft/client/OptionInstance$ValueUpdateListener;)Lnet/minecraft/client/OptionInstance;"
            )
    )
    <T> OptionInstance<T> brightnessAura$modifyGammaValueSet(String captionId, OptionInstance.TooltipSupplier<T> tooltip, OptionInstance.CaptionBasedToString<T> toString, OptionInstance.ValueSet<T> values, T initialValue, OptionInstance.ValueUpdateListener<T> onValueUpdate, Operation<OptionInstance<T>> optionInstance) {
        if (captionId.equals("options.gamma")) {
            values = (OptionInstance.ValueSet<T>) OptionInstanceImpl.UnitDouble.INSTANCE;
        }
        return optionInstance.call(captionId, tooltip, toString, values, initialValue, onValueUpdate);
    }
}

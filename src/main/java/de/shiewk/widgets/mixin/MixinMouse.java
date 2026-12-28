package de.shiewk.widgets.mixin;

import de.shiewk.widgets.widgets.CPSWidget;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class MixinMouse {

    @Inject(at = @At("HEAD"), method = "onButton")
    public void widgets$onButton(long handle, MouseButtonInfo rawButtonInfo, int action, CallbackInfo ci){
        if (action == 1){ // button down
            if (rawButtonInfo.isLeftMouse()) {
                CPSWidget.clickLeft();
            }
            if (rawButtonInfo.isRightMouse()) {
                CPSWidget.clickRight();
            }
            if (rawButtonInfo.isMiddleMouse()) {
                CPSWidget.clickMiddle();
            }
        } else if (action == 0){ // button up
            if (rawButtonInfo.isLeftMouse()) {
                CPSWidget.releaseLeft();
            }
            if (rawButtonInfo.isRightMouse()) {
                CPSWidget.releaseRight();
            }
            if (rawButtonInfo.isMiddleMouse()) {
                CPSWidget.releaseMiddle();
            }
        }
    }

}

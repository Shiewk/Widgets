package de.shiewk.widgets.screen;

import de.shiewk.widgets.utils.WidgetUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import org.joml.Matrix3x2fStack;
import org.jspecify.annotations.NonNull;

public abstract class AnimatedScreen extends Screen {
    protected final Screen parent;
    private final int animationDurationMs;
    private final long creationTime = Util.getNanos();
    protected AnimatedScreen(Component title, Screen parent, int animationDurationMs) {
        super(title);
        this.parent = parent;
        this.animationDurationMs = animationDurationMs;
    }

    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor context) {
        double timeMs = (Util.getNanos() - creationTime) / 1000000d;
        final boolean shouldAnimate = timeMs < animationDurationMs;
        if (shouldAnimate){
            double translation = WidgetUtils.computeEasing(timeMs / animationDurationMs) * this.width;
            Matrix3x2fStack stack = context.pose().pushMatrix();

            stack.translate((float) -translation, 0, stack);
            parent.extractRenderState(context);
            stack.translate(this.width, 0, stack);
        }
        super.extractRenderState(context);
        this.renderScreenContents(context);
        if (shouldAnimate){
            context.pose().popMatrix();
        }
    }

    public abstract void renderScreenContents(GuiGraphicsExtractor context);
}

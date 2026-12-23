package org.busya.flashlight;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;

/**
 * Lightweight Canvas view rendering the soft radial light beam cone below the flashlight icon.
 */
public class BeamView extends View {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path clipPath = new Path();
    private boolean isOn = false;
    private boolean isDark = false;

    public BeamView(Context ctx) {
        super(ctx);
    }

    public void setBeamState(boolean on, boolean dark) {
        if (this.isOn != on || this.isDark != dark) {
            this.isOn = on;
            this.isDark = dark;
            invalidate();
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isOn) return;

        float w = getWidth();
        float h = getHeight();
        if (w <= 0f || h <= 0f) return;

        clipPath.reset();
        clipPath.moveTo(w * 0.5f, 0f);
        clipPath.lineTo(w, h);
        clipPath.lineTo(0f, h);
        clipPath.close();

        int centerAlpha = isDark ? 204 : 153;
        int startColor = Color.argb(centerAlpha, 255, 214, 10);
        paint.setShader(new RadialGradient(
                w * 0.5f,
                h * 0.5f,
                Math.max(w, h) * 0.65f,
                startColor,
                Color.TRANSPARENT,
                Shader.TileMode.CLAMP
        ));

        int save = canvas.save();
        canvas.clipPath(clipPath);
        canvas.drawRect(0f, 0f, w, h, paint);
        canvas.restoreToCount(save);
    }
}

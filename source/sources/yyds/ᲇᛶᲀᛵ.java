package yyds;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.view.View;
import com.ss.android.ugc.awemes.MainActivity;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛶᲀᛵ extends View {
    public final Path ᛲᛲᛸᲈ;
    public final Paint ᛴᛱᛲᛵ;
    public ValueAnimator ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public float ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᛶᲀᛵ(MainActivity mainActivity) {
        super(mainActivity, null);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-330794630909952L);
        this.ᛴᛱᛲᛵ = new Paint(1);
        this.ᛲᛲᛸᲈ = new Path();
        this.ᲀᛵᛵᲁ = -15818898;
        setLayerType(2, null);
    }

    public static int ᛶᛴᛵᲁ(int i, int i2) {
        return Color.argb(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i2, 0, 255), Color.red(i), Color.green(i), Color.blue(i));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.ᛸᛳᛱᛷ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.ᛸᛳᛱᛷ = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-330828990648320L);
        super.onDraw(canvas);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float f = this.ᲁᲈᲁᛶ * width;
        float f2 = (0.15f * width) / 2.0f;
        float f3 = f - f2;
        float f4 = f + f2;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(f3, 0.0f, f4, 0.0f, new int[]{0, ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, 30), ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, 120), ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, 30), 0}, new float[]{0.0f, 0.25f, 0.5f, 0.75f, 1.0f}, tileMode);
        Paint paint = this.ᛴᛱᛲᛵ;
        paint.setShader(linearGradient);
        canvas.drawRect(f3, 0.0f, f4, height, paint);
        Paint paint2 = paint;
        paint2.setShader(null);
        float f5 = ((this.ᲁᲈᲁᛶ + 0.3f) % 1.0f) * height;
        float f6 = (0.08f * height) / 2.0f;
        float f7 = f5 - f6;
        float f8 = f5 + f6;
        paint2.setShader(new LinearGradient(0.0f, f7, 0.0f, f8, new int[]{0, ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, 40), ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, 100), ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, 40), 0}, new float[]{0.0f, 0.25f, 0.5f, 0.75f, 1.0f}, tileMode));
        canvas.drawRect(0.0f, f7, width, f8, paint2);
        paint2.setShader(null);
        float f9 = getResources().getDisplayMetrics().density;
        float f10 = 40.0f * f9;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f9 * 3.0f);
        paint2.setColor(ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, (int) ((Math.sin(((double) this.ᲁᲈᲁᛶ) * 3.141592653589793d * 2.0d) * 50.0d) + 180.0d)));
        paint2.setShader(null);
        char c = 1;
        float[][] fArr = {new float[]{0.0f, 0.0f}, new float[]{width, 0.0f}, new float[]{0.0f, height}, new float[]{width, height}};
        int i = 0;
        while (i < 4) {
            float[] fArr2 = fArr[i];
            float f11 = fArr2[0];
            float f12 = fArr2[c];
            Path path = this.ᛲᛲᛸᲈ;
            path.reset();
            if (f11 == 0.0f && f12 == 0.0f) {
                path.moveTo(0.0f, f10);
                path.lineTo(0.0f, 0.0f);
                path.lineTo(f10, 0.0f);
            } else if (f11 == width && f12 == 0.0f) {
                path.moveTo(width - f10, 0.0f);
                path.lineTo(width, 0.0f);
                path.lineTo(width, f10);
            } else if (f11 == 0.0f && f12 == height) {
                path.moveTo(0.0f, height - f10);
                path.lineTo(0.0f, height);
                path.lineTo(f10, height);
            } else {
                path.moveTo(width, height - f10);
                path.lineTo(width, height);
                path.lineTo(width - f10, height);
            }
            canvas.drawPath(path, paint2);
            i++;
            c = 1;
        }
        paint2.setStyle(Paint.Style.FILL);
        float f13 = getResources().getDisplayMetrics().density * 60.0f;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(1.0f);
        paint2.setColor(ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, 20));
        paint2.setShader(null);
        float f14 = f13;
        while (f14 < width) {
            paint2.setColor(ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, (int) ((Math.sin(((double) ((f14 / width) + this.ᲁᲈᲁᛶ)) * 3.141592653589793d * 4.0d) * 15.0d) + 20.0d)));
            Paint paint3 = paint2;
            float f15 = f14;
            canvas.drawLine(f15, 0.0f, f14, height, paint3);
            float f16 = f15 + f13;
            paint2 = paint3;
            f14 = f16;
        }
        float f17 = f13;
        while (true) {
            Paint paint4 = paint2;
            if (f17 >= height) {
                paint4.setStyle(Paint.Style.FILL);
                return;
            }
            paint4.setColor(ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, (int) ((Math.sin(((double) ((f17 / height) + this.ᲁᲈᲁᛶ)) * 3.141592653589793d * 4.0d) * 15.0d) + 20.0d)));
            paint2 = paint4;
            canvas.drawLine(0.0f, f17, width, f17, paint2);
            f17 += f13;
        }
    }

    public final void setAccentColor(int i) {
        this.ᲀᛵᛵᲁ = i;
        invalidate();
    }
}

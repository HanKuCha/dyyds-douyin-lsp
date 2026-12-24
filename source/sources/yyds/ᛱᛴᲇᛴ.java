package yyds;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛴᲇᛴ extends View {
    public final Paint ᛲᛲᛸᲈ;
    public final ArrayList ᛴᛱᛲᛵ;
    public int ᛷᲈᛸᲀ;
    public float ᛸᛳᛱᛷ;
    public final float ᲀᛵᛵᲁ;
    public ValueAnimator ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛴᲇᛴ(MainActivity mainActivity) {
        super(mainActivity, null);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-384619161063424L);
        this.ᛴᛱᛲᛵ = new ArrayList();
        this.ᛲᛲᛸᲈ = new Paint(1);
        this.ᲀᛵᛵᲁ = getResources().getDisplayMetrics().density;
        this.ᛷᲈᛸᲀ = -15818898;
        setLayerType(2, null);
    }

    public static int ᛶᛴᛵᲁ(int i, int i2) {
        return Color.argb(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i2, 0, 255), Color.red(i), Color.green(i), Color.blue(i));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.ᲁᲈᲁᛶ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.ᲁᲈᲁᛶ = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-384653520801792L);
        super.onDraw(canvas);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        float f2 = 2.0f;
        float f3 = width / 2.0f;
        float f4 = height / 2.0f;
        for (ᲇᛸᲁᛸ r2 : this.ᛴᛱᛲᛵ) {
            float f5 = r2.ᲇᛲᛲᛳ + r2.ᛸᛲᛵᲁ;
            r2.ᲇᛲᛲᛳ = f5;
            if (f5 > 1.0f) {
                ᛳᛵᛶᲁ r3 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
                r2.ᛶᛴᛵᲁ = r3.ᛴᛱᛲᛵ();
                r2.ᲈᛵᲇᛶ = r3.ᛴᛱᛲᛵ();
                r2.ᲇᛲᛲᛳ = 0.0f;
                f5 = 0.0f;
            }
            float f6 = (f5 * f2) + 1.0f;
            float f7 = ((r2.ᛶᛴᛵᲁ - 0.5f) * width * f6) + f3;
            float f8 = ((r2.ᲈᛵᲇᛶ - 0.5f) * height * f6) + f4;
            if (f7 < -50.0f || f7 > width + 50.0f || f8 < -50.0f || f8 > 50.0f + height) {
                f = f2;
            } else {
                float fSin = ((((float) Math.sin((this.ᛸᛳᛱᛷ * r2.ᛴᛱᛲᛵ) + r2.ᲇᛸᛵᛶ)) * 0.4f) + 1.0f) * ((3.0f * f5) + 1.0f) * this.ᲀᛵᛵᲁ;
                float f9 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ((0.6f * f5) + 0.2f, 0.0f, 1.0f);
                float f10 = fSin * 2.5f;
                int i = (int) (255.0f * f9);
                f = f2;
                float f11 = f5;
                RadialGradient radialGradient = new RadialGradient(f7, f8, f10, new int[]{ᛶᛴᛵᲁ(-1, i), ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ, (int) (f9 * 180.0f)), ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ, (int) (f9 * 60.0f)), 0}, new float[]{0.0f, 0.3f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = this.ᛲᛲᛸᲈ;
                paint.setShader(radialGradient);
                canvas.drawCircle(f7, f8, f10, paint);
                paint.setShader(null);
                paint.setColor(ᛶᛴᛵᲁ(-1, i));
                canvas.drawCircle(f7, f8, fSin, paint);
                if (f11 > 0.7f) {
                    float f12 = ((f11 - 0.05f) * f) + 1.0f;
                    float f13 = ((r2.ᛶᛴᛵᲁ - 0.5f) * width * f12) + f3;
                    float f14 = ((r2.ᲈᛵᲇᛶ - 0.5f) * height * f12) + f4;
                    paint.setStrokeWidth(fSin * 0.5f);
                    paint.setColor(ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ, (int) (f9 * 120.0f)));
                    canvas.drawLine(f7, f8, f13, f14, paint);
                }
            }
            f2 = f;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        ArrayList arrayList = this.ᛴᛱᛲᛵ;
        arrayList.clear();
        for (int i5 = 0; i5 < 120; i5++) {
            ᛳᛵᛶᲁ r9 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
            arrayList.add(new ᲇᛸᲁᛸ(r9.ᛴᛱᛲᛵ(), r9.ᛴᛱᛲᛵ(), r9.ᛴᛱᛲᛵ(), (r9.ᛴᛱᛲᛵ() * 0.002f) + 8.0E-4f, r9.ᛴᛱᛲᛵ() * 3.1415927f * 2.0f, (r9.ᛴᛱᛲᛵ() * 3.0f) + 2.0f));
        }
    }

    public final void setAccentColor(int i) {
        this.ᛷᲈᛸᲀ = i;
        invalidate();
    }
}

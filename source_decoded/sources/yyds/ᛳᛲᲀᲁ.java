package yyds;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛲᲀᲁ extends View {
    public final ArrayList ᛲᛲᛸᲈ;
    public final Paint ᛴᛱᛲᛵ;
    public int ᛷᲈᛸᲀ;
    public final float ᛸᛳᛱᛷ;
    public final float ᲀᛵᛵᲁ;
    public final char[] ᲁᲈᛳᛸ;
    public ValueAnimator ᲁᲈᲁᛶ;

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
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (getWidth() == 0 || getHeight() == 0) {
            return;
        }
        ArrayList arrayList = this.ᛲᛲᛸᲈ;
        arrayList.clear();
        float f = this.ᲀᛵᛵᲁ;
        float f2 = 1.2f * f;
        int width = ((int) (getWidth() / f2)) + 1;
        for (int i5 = 0; i5 < width; i5++) {
            int height = ((int) (getHeight() / f)) + 5;
            ArrayList arrayList2 = new ArrayList(height);
            for (int i6 = 0; i6 < height; i6++) {
                ᛳᛵᛶᲁ r4 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
                char[] cArr = this.ᲁᲈᛳᛸ;
                if (cArr.length == 0) {
                    ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Array is empty.");
                    return;
                }
                arrayList2.add(Character.valueOf(cArr[ᛵᲈᲈᛵ.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ(cArr.length)]));
            }
            ᛳᛵᛶᲁ r2 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
            arrayList.add(new ᛲᛱᛵᲀ(i5 * f2, (r2.ᛴᛱᛲᛵ() * getHeight()) - (getHeight() / 2.0f), ((r2.ᛴᛱᛲᛵ() * 1.5f) + 0.5f) * this.ᛸᛳᛱᛷ, arrayList2, 0.3f + (r2.ᛴᛱᛲᛵ() * 0.4f)));
        }
    }

    public final void setAccentColor(int i) {
        this.ᛷᲈᛸᲀ = i;
        invalidate();
    }

    public ᛳᛲᲀᲁ(MainActivity mainActivity) {
        super(mainActivity, null);
        Paint paint = new Paint(1);
        paint.setTypeface(Typeface.MONOSPACE);
        this.ᛴᛱᛲᛵ = paint;
        this.ᛲᛲᛸᲈ = new ArrayList();
        float f = getResources().getDisplayMetrics().density;
        this.ᛸᛳᛱᛷ = f;
        this.ᲀᛵᛵᲁ = f * 12.0f;
        this.ᛷᲈᛸᲀ = -15818898;
        this.ᲁᲈᛳᛸ = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZアイウエオカキクケコサシスセソタチツテトナニヌネノハヒフヘホマミムメモヤユヨラリルレロワヲン".toCharArray();
        setLayerType(2, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getWidth() > 0 && getHeight() > 0) {
            Paint paint = this.ᛴᛱᛲᛵ;
            float f = this.ᲀᛵᛵᲁ;
            paint.setTextSize(f);
            for (ᛲᛱᛵᲀ r3 : this.ᛲᛲᛸᲈ) {
                float f2 = r3.ᲈᛵᲇᛶ;
                ArrayList arrayList = r3.ᛸᛲᛵᲁ;
                float f3 = f2 + r3.ᲇᛲᛲᛳ;
                r3.ᲈᛵᲇᛶ = f3;
                if (f3 > (arrayList.size() * f) + getHeight()) {
                    ᛳᛵᛶᲁ r6 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
                    r3.ᲈᛵᲇᛶ = (-f) * ᛵᲈᲈᛵ.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ(5, 15);
                    r3.ᲇᛲᛲᛳ = ((r6.ᛴᛱᛲᛵ() * 1.5f) + 0.5f) * this.ᛸᛳᛱᛷ;
                    r3.ᲇᛸᛵᛶ = (r6.ᛴᛱᛲᛵ() * 0.4f) + 0.3f;
                }
                if (ᛵᲈᲈᛵ.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ() < 0.05f) {
                    int size = arrayList.size();
                    ᲈᛵᛷᛶ r7 = ᛵᲈᲈᛵ.ᛲᛲᛸᲈ;
                    int i = r7.ᛲᛲᛸᲈ(size);
                    char[] cArr = this.ᲁᲈᛳᛸ;
                    if (cArr.length != 0) {
                        arrayList.set(i, Character.valueOf(cArr[r7.ᛲᛲᛸᲈ(cArr.length)]));
                    } else {
                        ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Array is empty.");
                        return;
                    }
                }
                int i2 = 0;
                for (Object obj : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 >= 0) {
                        char cCharValue = ((Character) obj).charValue();
                        float f4 = i2;
                        float f5 = (f4 * f) + r3.ᲈᛵᲇᛶ;
                        if (f5 > (-f) && f5 < getHeight() + f) {
                            int size2 = (int) ((1.0f - (f4 / arrayList.size())) * r3.ᲇᛸᛵᛶ * 255.0f);
                            int i4 = this.ᛷᲈᛸᲀ;
                            paint.setColor(Color.argb(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(size2, 0, 255), Color.red(i4), Color.green(i4), Color.blue(i4)));
                            canvas.drawText(String.valueOf(cCharValue), r3.ᛶᛴᛵᲁ, f5, paint);
                        }
                        i2 = i3;
                    } else {
                        ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                        throw null;
                    }
                }
            }
        }
    }
}

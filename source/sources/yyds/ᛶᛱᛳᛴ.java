package yyds;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;
import com.ss.android.ugc.awemes.MainActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛱᛳᛴ extends View {
    public int[] ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final Paint ᛸᛳᛱᛷ;
    public final float ᲀᛵᛵᲁ;
    public final ArrayList ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᛱᛳᛴ(MainActivity mainActivity, byte b) {
        super(mainActivity);
        this.ᛴᛱᛲᛵ = b;
        switch (b) {
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1409394062921728L);
                super(mainActivity);
                this.ᛲᛲᛸᲈ = new int[0];
                this.ᲁᲈᲁᛶ = new ArrayList();
                this.ᛸᛳᛱᛷ = new Paint(1);
                this.ᲀᛵᛵᲁ = getResources().getDisplayMetrics().density;
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-420048346288128L);
                this.ᛲᛲᛸᲈ = new int[0];
                this.ᲁᲈᲁᛶ = new ArrayList();
                this.ᛸᛳᛱᛷ = new Paint(1);
                this.ᲀᛵᛵᲁ = getResources().getDisplayMetrics().density;
                setLayerType(2, null);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        byte b = this.ᛴᛱᛲᛵ;
        ArrayList arrayList = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-420108475830272L);
                super.onDraw(canvas);
                if (arrayList.isEmpty()) {
                    ᛶᛴᛵᲁ();
                    if (arrayList.isEmpty()) {
                    }
                }
                float width = getWidth();
                float height = getHeight();
                canvas2.save();
                canvas2.clipRect(0.0f, 0.0f, width, height);
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    Paint paint = this.ᛸᛳᛱᛷ;
                    if (!zHasNext) {
                        canvas.restore();
                        paint.setShader(null);
                        postInvalidateOnAnimation();
                    } else {
                        ᛳᲀᛲᛶ r2 = (ᛳᲀᛲᛶ) it.next();
                        r2.ᛶᛴᛵᲁ += r2.ᲇᛸᛵᛶ;
                        r2.ᲈᛵᲇᛶ += r2.ᛴᛱᛲᛵ;
                        float f = r2.ᲁᲈᲁᛶ + 0.008f;
                        r2.ᲁᲈᲁᛶ = f;
                        float fSin = ((((float) Math.sin(f)) * 0.18f) + 0.82f) * r2.ᛸᛲᛵᲁ;
                        r2.ᲇᛲᛲᛳ = fSin;
                        if (r2.ᛶᛴᛵᲁ < (-fSin) * 0.3f) {
                            r2.ᲇᛸᛵᛶ = Math.abs(r2.ᲇᛸᛵᛶ);
                        }
                        if (r2.ᛶᛴᛵᲁ > (r2.ᲇᛲᛲᛳ * 0.3f) + width) {
                            r2.ᲇᛸᛵᛶ = -Math.abs(r2.ᲇᛸᛵᛶ);
                        }
                        if (r2.ᲈᛵᲇᛶ < (-r2.ᲇᛲᛲᛳ) * 0.3f) {
                            r2.ᛴᛱᛲᛵ = Math.abs(r2.ᛴᛱᛲᛵ);
                        }
                        if (r2.ᲈᛵᲇᛶ > (r2.ᲇᛲᛲᛳ * 0.3f) + height) {
                            r2.ᛴᛱᛲᛵ = -Math.abs(r2.ᛴᛱᛲᛵ);
                        }
                        float f2 = r2.ᛶᛴᛵᲁ;
                        float f3 = r2.ᲈᛵᲇᛶ;
                        float f4 = r2.ᲇᛲᛲᛳ;
                        int i = r2.ᛲᛲᛸᲈ & 16777215;
                        paint.setShader(new RadialGradient(f2, f3, f4, new int[]{402653184 | i, i | 100663296, 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                        paint.setAlpha(255);
                        float f5 = r2.ᛶᛴᛵᲁ;
                        float f6 = r2.ᲇᛲᛲᛳ;
                        float f7 = r2.ᲈᛵᲇᛶ;
                        canvas2.drawRect(f5 - f6, f7 - f6, f5 + f6, f7 + f6, paint);
                        canvas2 = canvas;
                    }
                    break;
                }
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1409462782398464L);
                super.onDraw(canvas);
                Iterator it2 = arrayList.iterator();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1409492847169536L);
                while (it2.hasNext()) {
                    Object next = it2.next();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1409552976711680L);
                    ᛸᲁᛲᛱ r4 = (ᛸᲁᛲᛱ) next;
                    int i2 = r4.ᛲᛲᛸᲈ;
                    int i3 = r4.ᲁᲈᲁᛶ + 1;
                    r4.ᲁᲈᲁᛶ = i3;
                    if (i3 >= i2) {
                        it2.remove();
                    } else {
                        float f8 = r4.ᛶᛴᛵᲁ;
                        float f9 = r4.ᲇᛲᛲᛳ;
                        r4.ᛶᛴᛵᲁ = f8 + f9;
                        float f10 = r4.ᲈᛵᲇᛶ;
                        float f11 = r4.ᛸᛲᛵᲁ;
                        r4.ᲈᛵᲇᛶ = f10 + f11;
                        r4.ᛸᛲᛵᲁ = (this.ᲀᛵᛵᲁ * 0.35f) + f11;
                        r4.ᲇᛲᛲᛳ = f9 * 0.985f;
                        int i4 = r4.ᛴᛱᛲᛵ;
                        Paint paint2 = this.ᛸᛳᛱᛷ;
                        paint2.setColor(i4);
                        paint2.setAlpha((int) ((1.0f - (r4.ᲁᲈᲁᛶ / i2)) * 255.0f));
                        canvas2.drawCircle(r4.ᛶᛴᛵᲁ, r4.ᲈᛵᲇᛶ, r4.ᲇᛸᛵᛶ, paint2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    postInvalidateOnAnimation();
                }
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                super.onSizeChanged(i, i2, i3, i4);
                ᛶᛴᛵᲁ();
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    public final void ᛶᛴᛵᲁ() {
        if (getWidth() == 0 || getHeight() == 0 || this.ᛲᛲᛸᲈ.length == 0) {
            return;
        }
        ArrayList arrayList = this.ᲁᲈᲁᛶ;
        arrayList.clear();
        int[] iArr = this.ᛲᛲᛸᲈ;
        float width = getWidth();
        float height = getHeight();
        for (int i = 0; i < 5; i++) {
            int i2 = iArr[i % iArr.length];
            float fMin = ((i * 0.1f) + 0.35f) * Math.min(width, height);
            float f = this.ᲀᛵᛵᲁ;
            float f2 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(fMin, 120.0f * f, 600.0f * f);
            ᛳᛵᛶᲁ r11 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
            float f3 = r11.ᛴᛱᛲᛵ() * width;
            float f4 = r11.ᛴᛱᛲᛵ() * height;
            float f5 = (r11.ᛴᛱᛲᛵ() - 0.5f) * 0.35f * f;
            float f6 = (r11.ᛴᛱᛲᛵ() - 0.5f) * 0.35f * f;
            float f7 = r11.ᛴᛱᛲᛵ() * 1000.0f;
            ᛳᲀᛲᛶ r9 = new ᛳᲀᛲᛶ();
            r9.ᛶᛴᛵᲁ = f3;
            r9.ᲈᛵᲇᛶ = f4;
            r9.ᲇᛲᛲᛳ = f2;
            r9.ᛸᛲᛵᲁ = f2;
            r9.ᲇᛸᛵᛶ = f5;
            r9.ᛴᛱᛲᛵ = f6;
            r9.ᛲᛲᛸᲈ = i2;
            r9.ᲁᲈᲁᛶ = f7;
            arrayList.add(r9);
        }
    }

    public final void ᲈᛵᲇᛶ(float f, float f2) {
        int[] iArr = this.ᛲᛲᛸᲈ;
        if (iArr.length == 0) {
            iArr = null;
        }
        if (iArr == null) {
            return;
        }
        for (int i = 0; i < 22; i++) {
            ᛳᛵᛶᲁ r3 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
            ᲈᛵᛷᛶ r4 = ᛵᲈᲈᛵ.ᛲᛲᛸᲈ;
            double dNextDouble = r4.ᛴᛱᛲᛵ().nextDouble() * 2.0d * 3.141592653589793d;
            float f3 = (r3.ᛴᛱᛲᛵ() * 9.0f) + 2.0f;
            float f4 = this.ᲀᛵᛵᲁ;
            double d = f3 * f4;
            this.ᲁᲈᲁᛶ.add(new ᛸᲁᛲᛱ(f, f2, (float) (Math.cos(dNextDouble) * d), ((float) (Math.sin(dNextDouble) * d)) - (3.5f * f4), ((r3.ᛴᛱᛲᛵ() * 3.0f) + 2.0f) * f4, iArr[r4.ᛲᛲᛸᲈ(iArr.length)], r4.ᛲᛲᛸᲈ(20) + 28));
        }
        postInvalidateOnAnimation();
    }
}

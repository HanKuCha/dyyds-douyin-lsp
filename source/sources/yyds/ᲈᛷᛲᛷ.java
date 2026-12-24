package yyds;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛷᛲᛷ extends ReplacementSpan {
    public final Paint ᛲᛲᛸᲈ;
    public final float ᛴᛱᛲᛵ;

    public ᲈᛷᛲᛷ(float f) {
        this.ᛴᛱᛲᛵ = f;
        Paint paint = new Paint(1);
        paint.setColor(813727872);
        this.ᛲᛲᛸᲈ = paint;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1270812648148992L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1270842712920064L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1270864187756544L);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        int size = getSize(paint, charSequence, i, i2, null);
        float f2 = i4;
        float f3 = fontMetrics.top + f2;
        float f4 = this.ᛴᛱᛲᛵ;
        canvas.drawRoundRect(f, f3 - (f4 * 2.0f), f + size, (2.0f * f4) + fontMetrics.bottom + f2, f4 * 4.0f, f4 * 4.0f, this.ᛲᛲᛸᲈ);
        canvas.drawText(charSequence, i, i2, (f4 * 7.0f) + f, f2, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1270765403508736L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1270791173312512L);
        float f = this.ᛴᛱᛲᛵ;
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
            int iCeil = (int) Math.ceil(2.0f * f);
            fontMetricsInt.top -= iCeil;
            fontMetricsInt.ascent -= iCeil;
            fontMetricsInt.descent += iCeil;
            fontMetricsInt.bottom += iCeil;
        }
        return (int) Math.ceil((f * 14.0f) + paint.measureText(charSequence, i, i2));
    }
}

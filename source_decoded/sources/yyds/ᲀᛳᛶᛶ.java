package yyds;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛳᛶᛶ extends ReplacementSpan {
    public int ᛲᛲᛸᲈ;
    public Paint.FontMetricsInt ᛴᛱᛲᛵ;
    public boolean ᛸᛳᛱᛷ;
    public int ᲁᲈᲁᛶ;

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        this.ᛸᛳᛱᛷ = true;
        paint.getTextSize();
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        this.ᛴᛱᛲᛵ = fontMetricsInt2;
        int i3 = (fontMetricsInt2 != null ? fontMetricsInt2 : null).descent;
        if (fontMetricsInt2 == null) {
            fontMetricsInt2 = null;
        }
        if (i3 <= fontMetricsInt2.ascent) {
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("Invalid fontMetrics: line height can not be negative.");
        }
        this.ᛲᛲᛸᲈ = (int) Math.ceil(0.0d);
        this.ᲁᲈᲁᛶ = (int) Math.ceil(0.0d);
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.ᛴᛱᛲᛵ;
            int i4 = (fontMetricsInt3 != null ? fontMetricsInt3 : null).ascent;
            fontMetricsInt.ascent = i4;
            fontMetricsInt.descent = (fontMetricsInt3 != null ? fontMetricsInt3 : null).descent;
            if (fontMetricsInt3 == null) {
                fontMetricsInt3 = null;
            }
            fontMetricsInt.leading = fontMetricsInt3.leading;
            if (i4 > (-ᛶᛴᛵᲁ())) {
                fontMetricsInt.ascent = -ᛶᛴᛵᲁ();
            }
            Paint.FontMetricsInt fontMetricsInt4 = this.ᛴᛱᛲᛵ;
            if (fontMetricsInt4 == null) {
                fontMetricsInt4 = null;
            }
            fontMetricsInt.top = Math.min(fontMetricsInt4.top, fontMetricsInt.ascent);
            Paint.FontMetricsInt fontMetricsInt5 = this.ᛴᛱᛲᛵ;
            fontMetricsInt.bottom = Math.max((fontMetricsInt5 != null ? fontMetricsInt5 : null).bottom, fontMetricsInt.descent);
        }
        return ᲈᛵᲇᛶ();
    }

    public final int ᛶᛴᛵᲁ() {
        if (!this.ᛸᛳᛱᛷ) {
            ᛲᛶᲈᛳ.ᲈᛵᲇᛶ("PlaceholderSpan is not laid out yet.");
        }
        return this.ᲁᲈᲁᛶ;
    }

    public final int ᲈᛵᲇᛶ() {
        if (!this.ᛸᛳᛱᛷ) {
            ᛲᛶᲈᛳ.ᲈᛵᲇᛶ("PlaceholderSpan is not laid out yet.");
        }
        return this.ᛲᛲᛸᲈ;
    }
}

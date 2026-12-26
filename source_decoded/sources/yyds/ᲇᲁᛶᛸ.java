package yyds;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲁᛶᛸ implements LineHeightSpan {
    public final int ᛲᛲᛸᲈ;
    public final float ᛴᛱᛲᛵ;
    public int ᛵᛷᛶ;
    public final int ᛷᲈᛸᲀ;
    public final boolean ᛸᛳᛱᛷ;
    public final float ᲀᛵᛵᲁ;
    public final boolean ᲁᲈᲁᛶ;
    public int ᲇᲈᛱᛵ;
    public int ᲁᲈᛳᛸ = Integer.MIN_VALUE;
    public int ᛶᛲᲁᲀ = Integer.MIN_VALUE;
    public int ᲁᛱᲇᛳ = Integer.MIN_VALUE;
    public int ᛲᛴᲁᛷ = Integer.MIN_VALUE;

    public ᲇᲁᛶᛸ(float f, int i, boolean z, boolean z2, float f2, int i2) {
        this.ᛴᛱᛲᛵ = f;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = z;
        this.ᛸᛳᛱᛷ = z2;
        this.ᲀᛵᛵᲁ = f2;
        this.ᛷᲈᛸᲀ = i2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            ᛲᛶᲈᛳ.ᲈᛵᲇᛶ("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5 = fontMetricsInt.descent;
        int i6 = fontMetricsInt.ascent;
        if (i5 - i6 > 0) {
            boolean z = i == 0;
            boolean z2 = i2 == this.ᛲᛲᛸᲈ;
            int i7 = this.ᛷᲈᛸᲀ;
            boolean z3 = this.ᛸᛳᛱᛷ;
            boolean z4 = this.ᲁᲈᲁᛶ;
            if (z && z2 && z4 && z3 && i7 != 2) {
                return;
            }
            if (this.ᲁᲈᛳᛸ == Integer.MIN_VALUE) {
                int i8 = i5 - i6;
                int iCeil = (int) Math.ceil(this.ᛴᛱᛲᛵ);
                int i9 = iCeil - i8;
                if (i7 != 1 || i9 > 0) {
                    float fAbs = this.ᲀᛵᛵᲁ;
                    if (fAbs == -1.0f) {
                        fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                    }
                    float f = i9;
                    int iCeil2 = (int) (i9 <= 0 ? Math.ceil(f * fAbs) : Math.ceil((1.0f - fAbs) * f));
                    int i10 = fontMetricsInt.descent;
                    int i11 = iCeil2 + i10;
                    this.ᲁᛱᲇᛳ = i11;
                    int i12 = i11 - iCeil;
                    this.ᛶᛲᲁᲀ = i12;
                    if (i7 == 0 || i9 >= 0) {
                        if (z4) {
                            i12 = fontMetricsInt.ascent;
                        }
                        this.ᲁᲈᛳᛸ = i12;
                        if (z3) {
                            i11 = i10;
                        }
                        this.ᛲᛴᲁᛷ = i11;
                        this.ᲇᲈᛱᛵ = fontMetricsInt.ascent - i12;
                        this.ᛵᛷᛶ = i11 - i10;
                    } else if (i7 == 2) {
                        int i13 = fontMetricsInt.ascent;
                        this.ᲁᲈᛳᛸ = z4 ? Math.max(i13, i12) : Math.min(i13, i12);
                        int i14 = fontMetricsInt.descent;
                        int i15 = this.ᲁᛱᲇᛳ;
                        this.ᛲᛴᲁᛷ = z3 ? Math.min(i14, i15) : Math.max(i14, i15);
                        this.ᲇᲈᛱᛵ = 0;
                        this.ᛵᛷᛶ = 0;
                    }
                } else {
                    int i16 = fontMetricsInt.ascent;
                    this.ᛶᛲᲁᲀ = i16;
                    int i17 = fontMetricsInt.descent;
                    this.ᲁᛱᲇᛳ = i17;
                    this.ᲁᲈᛳᛸ = i16;
                    this.ᛲᛴᲁᛷ = i17;
                    this.ᲇᲈᛱᛵ = 0;
                    this.ᛵᛷᛶ = 0;
                }
            }
            fontMetricsInt.ascent = z ? this.ᲁᲈᛳᛸ : this.ᛶᛲᲁᲀ;
            fontMetricsInt.descent = z2 ? this.ᛲᛴᲁᛷ : this.ᲁᛱᲇᛳ;
        }
    }
}

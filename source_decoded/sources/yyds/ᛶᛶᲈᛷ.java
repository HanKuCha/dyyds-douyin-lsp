package yyds;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛶᲈᛷ {
    public final int ᛲᛲᛸᲈ;
    public ᛲᛷᛷᲈ ᛲᛴᲁᛷ;
    public final int ᛴᛱᛲᛵ;
    public final ᲇᲁᛶᛸ[] ᛶᛲᲁᲀ;
    public final TextPaint ᛶᛴᛵᲁ;
    public final Paint.FontMetricsInt ᛷᲈᛸᲀ;
    public final boolean ᛸᛲᛵᲁ;
    public final float ᛸᛳᛱᛷ;
    public final float ᲀᛵᛵᲁ;
    public final Rect ᲁᛱᲇᛳ = new Rect();
    public final int ᲁᲈᛳᛸ;
    public final int ᲁᲈᲁᛶ;
    public final boolean ᲇᛲᛲᛳ;
    public final Layout ᲇᛸᛵᛶ;
    public final TextUtils.TruncateAt ᲈᛵᲇᛶ;

    /* JADX WARN: Code duplicated, block: B:108:0x020b  */
    /* JADX WARN: Code duplicated, block: B:109:0x020d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0212  */
    /* JADX WARN: Code duplicated, block: B:112:0x0214  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r26v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17, types: [android.graphics.Paint$FontMetricsInt] */
    /* JADX WARN: Type inference failed for: r6v25 */
    public ᛶᛶᲈᛷ(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, ᲈᛲᛴᲁ r36) throws Throwable {
        int i9;
        TextDirectionHeuristic textDirectionHeuristic;
        Layout layout;
        boolean z2;
        ᲇᲁᛶᛸ[] r4;
        int i10;
        int i11;
        int i12;
        long j;
        int i13;
        long j2;
        char c;
        Throwable th;
        int i14;
        long j3;
        int i15;
        int i16;
        long j4;
        ?? IsFallbackLineSpacingEnabled;
        int i17;
        ?? r6;
        boolean z3;
        ?? r15;
        ᲇᲁᛶᛸ r7;
        ᲇᲁᛶᛸ r8;
        int i18;
        this.ᛶᛴᛵᲁ = textPaint;
        this.ᲈᛵᲇᛶ = truncateAt;
        this.ᲇᛲᛲᛳ = z;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristic2 = ᛶᛴᛶ.ᲈᛵᲇᛶ(i2);
        Layout.Alignment alignment = ᲈᛱᲀᲁ.ᛶᛴᛵᲁ;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : ᲈᛱᲀᲁ.ᲈᛵᲇᛶ : ᲈᛱᲀᲁ.ᛶᛴᛵᲁ : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z4 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, ᛷᛴᛳᛵ.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metrics = r36.ᛶᛴᛵᲁ();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            if (metrics == null || r36.ᲇᛲᛲᛳ() > f || z4) {
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristic2;
                layout = ᛲᛸᛸᛲ.ᲀᛵᛵᲁ(charSequence, textPaint, iCeil, charSequence.length(), textDirectionHeuristic, alignment2, i9, truncateAt, (int) Math.ceil(d), i8, z, i4, i5, i6, i7);
                z2 = false;
            } else {
                if (iCeil < 0) {
                    ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("negative width");
                    ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("negative ellipsized width");
                }
                layout = Build.VERSION.SDK_INT >= 33 ? ᛴᛴᛷᛸ.ᛴᛱᛲᛵ(charSequence, textPaint, iCeil, alignment2, metrics, z, truncateAt, iCeil) : new BoringLayout(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metrics, z, truncateAt, iCeil);
                i9 = i3;
                textDirectionHeuristic = textDirectionHeuristic2;
                z2 = true;
            }
            this.ᲇᛸᛵᛶ = layout;
            Trace.endSection();
            int iMin = Math.min(layout.getLineCount(), i9);
            this.ᛴᛱᛲᛵ = iMin;
            int i19 = iMin - 1;
            this.ᛸᛲᛵᲁ = iMin >= i9 && (layout.getEllipsisCount(i19) > 0 || layout.getLineEnd(i19) != charSequence.length());
            if (!(layout.getText() instanceof Spanned) || (!ᛱᛵᲀᛸ.ᛸᛳᛶᲁ((Spanned) layout.getText(), ᲇᲁᛶᛸ.class) && layout.getText().length() > 0)) {
                r4 = null;
                i10 = 0;
            } else {
                i10 = 0;
                r4 = (ᲇᲁᛶᛸ[]) ((Spanned) layout.getText()).getSpans(0, layout.getText().length(), ᲇᲁᛶᛸ.class);
            }
            this.ᛶᛲᲁᲀ = r4;
            if (r4 == null || (r8 = (ᲇᲁᛶᛸ) ᲁᲇᲁᲈ.ᛷᲀᛸᛶ(r4)) == null) {
                i11 = 2;
                i12 = i10;
            } else {
                if (r8.ᲁᲈᲁᛶ) {
                    i11 = 2;
                    i18 = r8.ᛷᲈᛸᲀ == 2 ? 1 : i18;
                    i12 = i18;
                } else {
                    i11 = 2;
                }
                i18 = i10;
                i12 = i18;
            }
            int i20 = (r4 == null || (r7 = (ᲇᲁᛶᛸ) ᲁᲇᲁᲈ.ᛷᲀᛸᛶ(r4)) == null || !r7.ᛸᛳᛱᛷ || r7.ᛷᲈᛸᲀ != i11) ? i10 : 1;
            if (i12 == 0 || i20 == 0) {
                j = ᛶᛴᛶ.ᲈᛵᲇᛶ;
                if (z) {
                    i13 = 33;
                } else {
                    if (z2) {
                        i13 = 33;
                        IsFallbackLineSpacingEnabled = Build.VERSION.SDK_INT >= 33 ? ((BoringLayout) layout).isFallbackLineSpacingEnabled() : i10;
                    } else {
                        i13 = 33;
                        IsFallbackLineSpacingEnabled = Build.VERSION.SDK_INT >= 33 ? ((StaticLayout) layout).isFallbackLineSpacingEnabled() : 1;
                    }
                    if (IsFallbackLineSpacingEnabled == 0) {
                        TextPaint paint = layout.getPaint();
                        CharSequence text = layout.getText();
                        th = null;
                        c = ' ';
                        Rect rect = ᛳᛱᛶᛸ.ᛲᛴᲁᛷ(paint, text, layout.getLineStart(i10), layout.getLineEnd(i10));
                        int lineAscent = layout.getLineAscent(i10);
                        j2 = 4294967295L;
                        int i21 = rect.top;
                        int topPadding = i21 < lineAscent ? lineAscent - i21 : layout.getTopPadding();
                        i14 = 1;
                        rect = iMin != 1 ? ᛳᛱᛶᛸ.ᛲᛴᲁᛷ(paint, text, layout.getLineStart(i19), layout.getLineEnd(i19)) : rect;
                        int lineDescent = layout.getLineDescent(i19);
                        int i22 = rect.bottom;
                        int bottomPadding = i22 > lineDescent ? i22 - lineDescent : layout.getBottomPadding();
                        j3 = (topPadding == 0 && bottomPadding == 0) ? j3 : ᛶᛴᛶ.ᛶᛴᛵᲁ(topPadding, bottomPadding);
                        if (i12 != 0) {
                            i15 = i10;
                        } else {
                            i15 = (int) (j3 >> c);
                        }
                        if (i20 != 0) {
                            i16 = i10;
                        } else {
                            i16 = (int) (j3 & j2);
                        }
                        j4 = ᛶᛴᛶ.ᛶᛴᛵᲁ(i15, i16);
                    }
                    j3 = j;
                    if (i12 != 0) {
                        i15 = i10;
                    } else {
                        i15 = (int) (j3 >> c);
                    }
                    if (i20 != 0) {
                        i16 = i10;
                    } else {
                        i16 = (int) (j3 & j2);
                    }
                    j4 = ᛶᛴᛶ.ᛶᛴᛵᲁ(i15, i16);
                }
                th = null;
                c = ' ';
                j2 = 4294967295L;
                i14 = 1;
                j3 = j;
                if (i12 != 0) {
                    i15 = i10;
                } else {
                    i15 = (int) (j3 >> c);
                }
                if (i20 != 0) {
                    i16 = i10;
                } else {
                    i16 = (int) (j3 & j2);
                }
                j4 = ᛶᛴᛶ.ᛶᛴᛵᲁ(i15, i16);
            } else {
                j4 = ᛶᛴᛶ.ᲈᛵᲇᛶ;
                j = j4;
                th = null;
                c = ' ';
                j2 = 4294967295L;
                i14 = 1;
                i13 = 33;
            }
            if (r4 != null) {
                int length2 = r4.length;
                int iMax = i10;
                int iMax2 = iMax;
                for (int i23 = iMax2; i23 < length2; i23++) {
                    ᲇᲁᛶᛸ r11 = r4[i23];
                    int i24 = r11.ᲇᲈᛱᛵ;
                    iMax = i24 < 0 ? Math.max(iMax, Math.abs(i24)) : iMax;
                    int i25 = r11.ᛵᛷᛶ;
                    if (i25 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i25));
                    }
                }
                j = (iMax == 0 && iMax2 == 0) ? ᛶᛴᛶ.ᲈᛵᲇᛶ : ᛶᛴᛶ.ᛶᛴᛵᲁ(iMax, iMax2);
            }
            this.ᛲᛲᛸᲈ = Math.max((int) (j4 >> c), (int) (j >> c));
            this.ᲁᲈᲁᛶ = Math.max((int) (j4 & j2), (int) (j & j2));
            TextPaint textPaint2 = this.ᛶᛴᛵᲁ;
            ᲇᲁᛶᛸ[] r1 = this.ᛶᛲᲁᲀ;
            int i26 = this.ᛴᛱᛲᛵ - i14;
            Layout layout2 = this.ᲇᛸᛵᛶ;
            if (layout2.getLineStart(i26) != layout2.getLineEnd(i26) || r1 == null || r1.length == 0) {
                i17 = i10;
                r6 = th;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                if (r1.length == 0) {
                    ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Array is empty.");
                    throw th;
                }
                ᲇᲁᛶᛸ r2 = r1[i10];
                int length3 = spannableString.length();
                if (i26 == 0 || !(z3 = r2.ᛸᛳᛱᛷ)) {
                    boolean z5 = r2.ᛸᛳᛱᛷ;
                    z3 = z5 ? 1 : 0;
                    r15 = z5;
                } else {
                    r15 = i10;
                }
                spannableString.setSpan(new ᲇᲁᛶᛸ(r2.ᛴᛱᛲᛵ, length3, r15, z3, r2.ᲀᛵᛵᲁ, r2.ᛷᲈᛸᲀ), i10, spannableString.length(), i13);
                i17 = i10;
                StaticLayout staticLayout = ᛲᛸᛸᛲ.ᲀᛵᛵᲁ(spannableString, textPaint2, Integer.MAX_VALUE, spannableString.length(), textDirectionHeuristic, ᛴᛲᲈᛳ.ᛶᛴᛵᲁ, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.ᲇᛲᛲᛳ, 0, 0, 0, 0);
                Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayout.getLineAscent(i17);
                fontMetricsInt.descent = staticLayout.getLineDescent(i17);
                fontMetricsInt.top = staticLayout.getLineTop(i17);
                fontMetricsInt.bottom = staticLayout.getLineBottom(i17);
                r6 = fontMetricsInt;
            }
            this.ᲁᲈᛳᛸ = r6 != 0 ? ((Paint.FontMetricsInt) r6).bottom - ((int) (ᲇᛲᛲᛳ(i19) - ᲇᛸᛵᛶ(i19))) : i17;
            this.ᛷᲈᛸᲀ = r6;
            Layout layout3 = this.ᲇᛸᛵᛶ;
            this.ᛸᛳᛱᛷ = ᲈᲀᛳᛷ.ᲁᛱᲇᛳ(layout3, i19, layout3.getPaint());
            Layout layout4 = this.ᲇᛸᛵᛶ;
            this.ᲀᛵᛵᲁ = ᲈᲀᛳᛷ.ᛲᛴᲁᛷ(layout4, i19, layout4.getPaint());
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final float ᛲᛲᛸᲈ(int i, boolean z) {
        ᛲᛷᛷᲈ r0 = this.ᛲᛴᲁᛷ;
        Layout layout = this.ᲇᛸᛵᛶ;
        if (r0 == null) {
            r0 = new ᛲᛷᛷᲈ(layout);
            this.ᛲᛴᲁᛷ = r0;
        }
        return (layout.getLineForOffset(i) == this.ᛴᛱᛲᛵ + (-1) ? this.ᛸᛳᛱᛷ + this.ᲀᛵᛵᲁ : 0.0f) + r0.ᲇᛸᛵᛶ(i, false, z);
    }

    public final float ᛴᛱᛲᛵ(int i, boolean z) {
        ᛲᛷᛷᲈ r0 = this.ᛲᛴᲁᛷ;
        Layout layout = this.ᲇᛸᛵᛶ;
        if (r0 == null) {
            r0 = new ᛲᛷᛷᲈ(layout);
            this.ᛲᛴᲁᛷ = r0;
        }
        return (layout.getLineForOffset(i) == this.ᛴᛱᛲᛵ - 1 ? this.ᛸᛳᛱᛷ + this.ᲀᛵᛵᲁ : 0.0f) + r0.ᲇᛸᛵᛶ(i, true, z);
    }

    public final int ᛶᛴᛵᲁ() {
        boolean z = this.ᛸᛲᛵᲁ;
        Layout layout = this.ᲇᛸᛵᛶ;
        return (z ? layout.getLineBottom(this.ᛴᛱᛲᛵ - 1) : layout.getHeight()) + this.ᛲᛲᛸᲈ + this.ᲁᲈᲁᛶ + this.ᲁᲈᛳᛸ;
    }

    public final int ᛸᛲᛵᲁ(int i) {
        ThreadLocal threadLocal = ᛶᛴᛶ.ᛶᛴᛵᲁ;
        Layout layout = this.ᲇᛸᛵᛶ;
        return (layout.getEllipsisCount(i) <= 0 || this.ᲈᛵᲇᛶ != TextUtils.TruncateAt.END) ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final float ᲇᛲᛲᛳ(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.ᛴᛱᛲᛵ;
        int i3 = i2 - 1;
        Layout layout = this.ᲇᛸᛵᛶ;
        if (i != i3 || (fontMetricsInt = this.ᛷᲈᛸᲀ) == null) {
            return this.ᛲᛲᛸᲈ + layout.getLineBottom(i) + (i == i2 + (-1) ? this.ᲁᲈᲁᛶ : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final float ᲇᛸᛵᛶ(int i) {
        return this.ᲇᛸᛵᛶ.getLineTop(i) + (i == 0 ? 0 : this.ᛲᛲᛸᲈ);
    }

    public final float ᲈᛵᲇᛶ(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.ᛲᛲᛸᲈ + ((i != this.ᛴᛱᛲᛵ + (-1) || (fontMetricsInt = this.ᛷᲈᛸᲀ) == null) ? this.ᲇᛸᛵᛶ.getLineBaseline(i) : ᲇᛸᛵᛶ(i) - fontMetricsInt.ascent);
    }
}

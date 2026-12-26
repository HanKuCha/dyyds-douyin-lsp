package yyds;

import android.graphics.Canvas;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᛲᛱ {
    public final List ᛴᛱᛲᛵ;
    public final ᛴᛶᛳᲈ ᛶᛴᛵᲁ;
    public final ᛶᛶᲈᛷ ᛸᛲᛵᲁ;
    public final long ᲇᛲᛲᛳ;
    public final CharSequence ᲇᛸᛵᛶ;
    public final int ᲈᛵᲇᛶ;

    /* JADX WARN: Code duplicated, block: B:102:0x017c  */
    /* JADX WARN: Code duplicated, block: B:124:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:127:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:129:0x0210  */
    /* JADX WARN: Code duplicated, block: B:130:0x0226  */
    /* JADX WARN: Code duplicated, block: B:132:0x022a  */
    /* JADX WARN: Code duplicated, block: B:134:0x022e A[LOOP:1: B:133:0x022c->B:134:0x022e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x0259  */
    /* JADX WARN: Code duplicated, block: B:138:0x025d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0275  */
    /* JADX WARN: Code duplicated, block: B:142:0x028d  */
    /* JADX WARN: Code duplicated, block: B:143:0x028f  */
    /* JADX WARN: Code duplicated, block: B:149:0x02af  */
    /* JADX WARN: Code duplicated, block: B:152:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:176:0x032c  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ef  */
    /* JADX WARN: Instruction removed from duplicated block: B:132:0x022a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:138:0x025d, please report this as an issue */
    public ᛱᲁᛲᛱ(ᛴᛶᛳᲈ r22, int i, int i2, long j) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        TextUtils.TruncateAt truncateAt;
        char c;
        TextUtils.TruncateAt truncateAt2;
        ᛶᛶᲈᛷ r14;
        int i8;
        ᛱᲁᛲᛱ r0;
        int i9;
        int i10;
        int i11;
        Layout layout;
        ᛸᛶᛲᛸ[] r1;
        CharSequence charSequence;
        Spanned spanned;
        ArrayList arrayList;
        int i12;
        List list;
        int spanEnd;
        int lineForOffset;
        boolean z;
        boolean z2;
        boolean z3;
        ᲀᛸᛱᲇ r11;
        boolean z4;
        float f;
        int i13;
        float f2;
        int i14;
        int i15;
        Spanned spanned2;
        int i16;
        this.ᛶᛴᛵᲁ = r22;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = j;
        if (ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j) != 0 || ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j) != 0) {
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i < 1) {
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("maxLines should be greater than 0");
        }
        ᛵᛶᲀᛶ r2 = r22.ᲈᛵᲇᛶ;
        CharSequence charSequence2 = r22.ᲁᲈᲁᛶ;
        ᛸᛱᛲᛴ r3 = r2.ᲈᛵᲇᛶ;
        ᛳᛸᛶᛶ r15 = r2.ᛶᛴᛵᲁ;
        if (i2 == 2) {
            i3 = 0;
            if (!ᛲᛲᛳᛸ.ᛶᛴᛵᲁ(r15.ᲁᲈᲁᛶ, ᛴᛸᛳᛶ.ᲁᛱᲇᛳ(0)) && !ᛲᛲᛳᛸ.ᛶᛴᛵᲁ(r15.ᲁᲈᲁᛶ, ᛲᛲᛳᛸ.ᲇᛲᛲᛳ) && (i16 = r3.ᛶᛴᛵᲁ) != 0 && i16 != 5 && i16 != 4 && charSequence2.length() != 0) {
                Spannable spannableString = charSequence2 instanceof Spannable ? (Spannable) charSequence2 : null;
                spannableString = spannableString == null ? new SpannableString(charSequence2) : spannableString;
                if (!ᛱᛵᲀᛸ.ᛸᛳᛶᲁ(spannableString, ᲁᲇᲇᲀ.class)) {
                    spannableString.setSpan(new ᲁᲇᲇᲀ(), spannableString.length() - 1, spannableString.length() - 1, 33);
                }
                charSequence2 = spannableString;
            }
        } else {
            i3 = 0;
        }
        CharSequence charSequence3 = charSequence2;
        this.ᲇᛸᛵᛶ = charSequence3;
        int i17 = r3.ᛶᛴᛵᲁ;
        int i18 = i17 == 1 ? 3 : i17 == 2 ? 4 : i17 == 3 ? 2 : (i17 == 5 || i17 != 6) ? i3 : 1;
        int i19 = i17 == 4 ? 1 : i3;
        int i20 = r3.ᲁᲈᲁᛶ == 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : i3;
        int i21 = r3.ᛲᛲᛸᲈ;
        int i22 = i21 & 255;
        if (i22 == 1) {
            i4 = i3;
        } else if (i22 == 2) {
            i4 = 1;
        } else if (i22 == 3) {
            i4 = 2;
        } else {
            i4 = i3;
        }
        int i23 = (i21 >> 8) & 255;
        if (i23 == 1) {
            i5 = i3;
        } else if (i23 == 2) {
            i5 = 1;
        } else if (i23 == 3) {
            i5 = 2;
        } else if (i23 == 4) {
            i5 = 3;
        } else {
            i5 = i3;
        }
        int i24 = (i21 >> 16) & 255;
        if (i24 == 1) {
            i7 = i3;
            i6 = 2;
        } else {
            i6 = 2;
            i7 = i24 == 2 ? 1 : i3;
        }
        if (i2 == i6) {
            truncateAt2 = TextUtils.TruncateAt.END;
        } else {
            if (i2 != 5) {
                if (i2 == 4) {
                    truncateAt2 = TextUtils.TruncateAt.START;
                } else {
                    truncateAt = null;
                    c = ' ';
                }
                r14 = ᛶᛴᛵᲁ(i18, i19, truncateAt, i, i20, i4, i5, i7, charSequence3);
                Layout layout2 = r14.ᲇᛸᛵᛶ;
                i8 = i18;
                if (Build.VERSION.SDK_INT < 35 || r22.ᛲᛲᛸᲈ.getLetterSpacing() == 0.0f || (!(i2 == 4 || i2 == 5) || layout2.getEllipsisCount(0) <= 0)) {
                    r0 = this;
                    i9 = i;
                    i10 = i8;
                    i11 = 2;
                } else {
                    int ellipsisStart = layout2.getEllipsisStart(0);
                    i11 = 2;
                    CharSequence[] charSequenceArr = {charSequence3.subSequence(0, ellipsisStart), "…", charSequence3.subSequence(layout2.getEllipsisCount(0) + ellipsisStart, charSequence3.length())};
                    r0 = this;
                    i9 = i;
                    i10 = i8;
                    r14 = r0.ᛶᛴᛵᲁ(i10, i19, truncateAt, i9, i20, i4, i5, i7, TextUtils.concat(charSequenceArr));
                }
                int i25 = r14.ᛴᛱᛲᛵ;
                if (i2 == i11 || r14.ᛶᛴᛵᲁ() <= ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j) || i9 <= 1) {
                    r0.ᛸᛲᛵᲁ = r14;
                } else {
                    int i26 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
                    for (int i27 = 0; i27 < i25; i27++) {
                        if (r14.ᲇᛲᛲᛳ(i27) > i26) {
                            i25 = i27;
                            break;
                        }
                    }
                    if (i25 >= 0 && i25 != r0.ᲈᛵᲇᛶ) {
                        r14 = r0.ᛶᛴᛵᲁ(i10, i19, truncateAt, i25 < 1 ? 1 : i25, i20, i4, i5, i7, r0.ᲇᛸᛵᛶ);
                    }
                    r0.ᛸᛲᛵᲁ = r14;
                }
                r0.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ(r15.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ(), (((long) Float.floatToRawIntBits(r0.ᲇᛲᛲᛳ())) << c) | (((long) Float.floatToRawIntBits(r0.ᲈᛵᲇᛶ())) & 4294967295L), r15.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ());
                layout = r14.ᲇᛸᛵᛶ;
                if (layout.getText() instanceof Spanned) {
                    spanned2 = (Spanned) layout.getText();
                    if (spanned2.nextSpanTransition(-1, spanned2.length(), ᛸᛶᛲᛸ.class) != spanned2.length()) {
                        r1 = (ᛸᛶᛲᛸ[]) ((Spanned) layout.getText()).getSpans(0, layout.getText().length(), ᛸᛶᛲᛸ.class);
                    } else {
                        r1 = null;
                    }
                } else {
                    r1 = null;
                }
                if (r1 != null) {
                    for (ᛸᛶᛲᛸ r4 : r1) {
                        r4.ᲁᲈᲁᛶ.setValue(new ᛶᲁᛲᛵ((((long) Float.floatToRawIntBits(r0.ᲇᛲᛲᛳ())) << c) | (((long) Float.floatToRawIntBits(r0.ᲈᛵᲇᛶ())) & 4294967295L)));
                    }
                }
                charSequence = r0.ᲇᛸᛵᛶ;
                if (charSequence instanceof Spanned) {
                    spanned = (Spanned) charSequence;
                    Object[] spans = spanned.getSpans(0, charSequence.length(), ᲀᛳᛶᛶ.class);
                    arrayList = new ArrayList(spans.length);
                    for (Object obj : spans) {
                        ᲀᛳᛶᛶ r5 = (ᲀᛳᛶᛶ) obj;
                        int spanStart = spanned.getSpanStart(r5);
                        spanEnd = spanned.getSpanEnd(r5);
                        lineForOffset = r0.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.getLineForOffset(spanStart);
                        if (lineForOffset >= r0.ᲈᛵᲇᛶ) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (r0.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.getEllipsisCount(lineForOffset) > 0 || spanEnd <= r0.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.getEllipsisStart(lineForOffset) + r0.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.getLineStart(lineForOffset)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (spanEnd > r0.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ(lineForOffset)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (!z2 || z3 || z) {
                            r11 = null;
                        } else {
                            boolean z5 = r0.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.getParagraphDirection(lineForOffset) == 1;
                            boolean zIsRtlCharAt = r0.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.isRtlCharAt(spanStart);
                            if (z5) {
                                if (zIsRtlCharAt) {
                                    z4 = false;
                                    if (zIsRtlCharAt) {
                                        f2 = r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(spanStart, false);
                                        i14 = r5.ᲈᛵᲇᛶ();
                                    }
                                    f = f2 - i14;
                                    ᛶᛶᲈᛷ r12 = r0.ᛸᛲᛵᲁ;
                                    r5.getClass();
                                    float f3 = r12.ᲈᛵᲇᛶ(lineForOffset) - r5.ᛶᛴᛵᲁ();
                                    r11 = new ᲀᛸᛱᲇ(f, f3, f2, r5.ᛶᛴᛵᲁ() + f3);
                                } else {
                                    f = r0.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ(spanStart, false);
                                    i13 = r5.ᲈᛵᲇᛶ();
                                }
                                f2 = i13 + f;
                                ᛶᛶᲈᛷ r13 = r0.ᛸᛲᛵᲁ;
                                r5.getClass();
                                float f4 = r13.ᲈᛵᲇᛶ(lineForOffset) - r5.ᛶᛴᛵᲁ();
                                r11 = new ᲀᛸᛱᲇ(f, f4, f2, r5.ᛶᛴᛵᲁ() + f4);
                            } else {
                                z4 = false;
                            }
                            ᛶᛶᲈᛷ r8 = r0.ᛸᛲᛵᲁ;
                            if (zIsRtlCharAt) {
                                f2 = r8.ᛴᛱᛲᛵ(spanStart, z4);
                                i14 = r5.ᲈᛵᲇᛶ();
                                f = f2 - i14;
                                ᛶᛶᲈᛷ r16 = r0.ᛸᛲᛵᲁ;
                                r5.getClass();
                                float f5 = r16.ᲈᛵᲇᛶ(lineForOffset) - r5.ᛶᛴᛵᲁ();
                                r11 = new ᲀᛸᛱᲇ(f, f5, f2, r5.ᛶᛴᛵᲁ() + f5);
                            } else {
                                f = r8.ᛲᛲᛸᲈ(spanStart, z4);
                                i13 = r5.ᲈᛵᲇᛶ();
                                f2 = i13 + f;
                                ᛶᛶᲈᛷ r17 = r0.ᛸᛲᛵᲁ;
                                r5.getClass();
                                float f6 = r17.ᲈᛵᲇᛶ(lineForOffset) - r5.ᛶᛴᛵᲁ();
                                r11 = new ᲀᛸᛱᲇ(f, f6, f2, r5.ᛶᛴᛵᲁ() + f6);
                            }
                        }
                        arrayList.add(r11);
                    }
                    list = arrayList;
                } else {
                    list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                }
                r0.ᛴᛱᛲᛵ = list;
            }
            truncateAt2 = TextUtils.TruncateAt.MIDDLE;
        }
        truncateAt = truncateAt2;
        c = ' ';
        r14 = ᛶᛴᛵᲁ(i18, i19, truncateAt, i, i20, i4, i5, i7, charSequence3);
        Layout layout3 = r14.ᲇᛸᛵᛶ;
        i8 = i18;
        if (Build.VERSION.SDK_INT < 35) {
            r0 = this;
            i9 = i;
            i10 = i8;
            i11 = 2;
        } else {
            r0 = this;
            i9 = i;
            i10 = i8;
            i11 = 2;
        }
        int i28 = r14.ᛴᛱᛲᛵ;
        if (i2 == i11) {
            r0.ᛸᛲᛵᲁ = r14;
        } else {
            r0.ᛸᛲᛵᲁ = r14;
        }
        r0.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ(r15.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ(), (((long) Float.floatToRawIntBits(r0.ᲇᛲᛲᛳ())) << c) | (((long) Float.floatToRawIntBits(r0.ᲈᛵᲇᛶ())) & 4294967295L), r15.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ());
        layout = r14.ᲇᛸᛵᛶ;
        if (layout.getText() instanceof Spanned) {
            spanned2 = (Spanned) layout.getText();
            if (spanned2.nextSpanTransition(-1, spanned2.length(), ᛸᛶᛲᛸ.class) != spanned2.length()) {
                r1 = (ᛸᛶᛲᛸ[]) ((Spanned) layout.getText()).getSpans(0, layout.getText().length(), ᛸᛶᛲᛸ.class);
            } else {
                r1 = null;
            }
        } else {
            r1 = null;
        }
        if (r1 != null) {
            while (i15 < r2) {
                r4.ᲁᲈᲁᛶ.setValue(new ᛶᲁᛲᛵ((((long) Float.floatToRawIntBits(r0.ᲇᛲᛲᛳ())) << c) | (((long) Float.floatToRawIntBits(r0.ᲈᛵᲇᛶ())) & 4294967295L)));
            }
        }
        charSequence = r0.ᲇᛸᛵᛶ;
        if (charSequence instanceof Spanned) {
            list = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        } else {
            spanned = (Spanned) charSequence;
            Object[] spans2 = spanned.getSpans(0, charSequence.length(), ᲀᛳᛶᛶ.class);
            arrayList = new ArrayList(spans2.length);
            while (i12 < r4) {
                ᲀᛳᛶᛶ r6 = (ᲀᛳᛶᛶ) obj;
                int spanStart2 = spanned.getSpanStart(r6);
                spanEnd = spanned.getSpanEnd(r6);
                lineForOffset = r0.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.getLineForOffset(spanStart2);
                if (lineForOffset >= r0.ᲈᛵᲇᛶ) {
                    z = true;
                } else {
                    z = false;
                }
                if (r0.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.getEllipsisCount(lineForOffset) > 0) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (spanEnd > r0.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ(lineForOffset)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z2) {
                    r11 = null;
                } else {
                    r11 = null;
                }
                arrayList.add(r11);
            }
            list = arrayList;
        }
        r0.ᛴᛱᛲᛵ = list;
    }

    public final ᛶᛶᲈᛷ ᛶᛴᛵᲁ(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        ᛱᛴᛲᛷ r15;
        float f = ᲇᛲᛲᛳ();
        ᛴᛶᛳᲈ r16 = this.ᛶᛴᛵᲁ;
        ᲈᛸᲀᛲ r3 = r16.ᛲᛲᛸᲈ;
        byte b = r16.ᲁᲈᛳᛸ;
        ᲈᛲᛴᲁ r14 = r16.ᛸᛳᛱᛷ;
        ᛵᛶᲀᛶ r17 = r16.ᲈᛵᲇᛶ;
        ᛱᲈᛷᛸ r0 = ᛶᲀᛵᛸ.ᛶᛴᛵᲁ;
        ᛲᛴᛵᲈ r18 = r17.ᲇᛲᛲᛳ;
        return new ᛶᛶᲈᛷ(charSequence, f, r3, i, truncateAt, b, (r18 == null || (r15 = r18.ᛶᛴᛵᲁ) == null) ? false : r15.ᛶᛴᛵᲁ, i3, i5, i6, i7, i4, i2, r14);
    }

    public final void ᛸᛲᛵᲁ(ᛱᲀᛱᲈ r6) {
        Canvas canvas = ᛷᲈᲈᛳ.ᛶᛴᛵᲁ;
        Canvas canvas2 = ((ᛵᛸᛷᲈ) r6).ᛶᛴᛵᲁ;
        ᛶᛶᲈᛷ r0 = this.ᛸᛲᛵᲁ;
        if (r0.ᛸᛲᛵᲁ) {
            canvas2.save();
            canvas2.clipRect(0.0f, 0.0f, ᲇᛲᛲᛳ(), ᲈᛵᲇᛶ());
        }
        int i = r0.ᛲᛲᛸᲈ;
        if (canvas2.getClipBounds(r0.ᲁᛱᲇᛳ)) {
            if (i != 0) {
                canvas2.translate(0.0f, i);
            }
            ThreadLocal threadLocal = ᛶᛴᛶ.ᛶᛴᛵᲁ;
            Object obj = threadLocal.get();
            if (obj == null) {
                obj = new ᛶᛷᛶᛳ();
                threadLocal.set(obj);
            }
            ᛶᛷᛶᛳ r3 = (ᛶᛷᛶᛳ) obj;
            r3.ᛶᛴᛵᲁ = canvas2;
            try {
                r0.ᲇᛸᛵᛶ.draw(r3);
                r3.ᛶᛴᛵᲁ = null;
                if (i != 0) {
                    canvas2.translate(0.0f, (-1.0f) * i);
                }
            } catch (Throwable th) {
                r3.ᛶᛴᛵᲁ = null;
                throw th;
            }
        }
        if (r0.ᛸᛲᛵᲁ) {
            canvas2.restore();
        }
    }

    public final float ᲇᛲᛲᛳ() {
        return ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(this.ᲇᛲᛲᛳ);
    }

    public final void ᲇᛸᛵᛶ(ᛱᲀᛱᲈ r10, ᛵᛶᲈᛱ r11, float f, ᲈᲁᛴᛱ r13, ᛳᛲᛶᲈ r14, ᛸᲁᛴᛵ r15) {
        ᛴᛶᛳᲈ r0 = this.ᛶᛴᛵᲁ;
        ᲈᛸᲀᛲ r1 = r0.ᛲᛲᛸᲈ;
        byte b = r1.ᲇᛲᛲᛳ;
        float f2 = ᲇᛲᛲᛳ();
        float f3 = ᲈᛵᲇᛶ();
        r1.ᲇᛲᛲᛳ(r11, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), f);
        r1.ᛴᛱᛲᛵ(r13);
        r1.ᛲᛲᛸᲈ(r14);
        r1.ᲇᛸᛵᛶ(r15);
        r1.ᲈᛵᲇᛶ(3);
        ᛸᛲᛵᲁ(r10);
        r0.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ(b);
    }

    public final float ᲈᛵᲇᛶ() {
        return this.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ();
    }
}

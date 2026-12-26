package yyds;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛶᛵᲀ extends ReplacementSpan {
    public final ᛵᛸᲇᲇ ᛲᛲᛸᲈ;
    public TextPaint ᲀᛵᛵᲁ;
    public final Paint.FontMetricsInt ᛴᛱᛲᛵ = new Paint.FontMetricsInt();
    public short ᲁᲈᲁᛶ = -1;
    public float ᛸᛳᛱᛷ = 1.0f;

    public ᲀᛶᛵᲀ(ᛵᛸᲇᲇ r2) {
        ᛶᛱᛱᛸ.ᲇᛸᛵᛶ(r2, "rasterizer cannot be null");
        this.ᛲᛲᛸᲈ = r2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.ᲀᛵᛵᲁ;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.ᲀᛵᛵᲁ = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            characterStyle.updateDrawState(textPaint);
                        }
                    }
                } else if (paint instanceof TextPaint) {
                    textPaint = (TextPaint) paint;
                }
            } else if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, i3, f + this.ᲁᲈᲁᛶ, i5, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        ᛵᲁᛲᛱ.ᛶᛴᛵᲁ().getClass();
        float f2 = i4;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        ᛵᛸᲇᲇ r0 = this.ᛲᛲᛸᲈ;
        ᛶᛴᛲᲀ r2 = r0.ᲈᛵᲇᛶ;
        Typeface typeface = (Typeface) r2.ᲀᛵᛵᲁ;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) r2.ᲁᲈᲁᛶ, r0.ᛶᛴᛵᲁ << 1, 2, f, f2, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.ᛴᛱᛲᛵ;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        ᛵᛸᲇᲇ r7 = this.ᛲᛲᛸᲈ;
        ᛵᲁᲀᲇ r8 = r7.ᲈᛵᲇᛶ();
        int i3 = r8.ᛶᛴᛵᲁ(14);
        this.ᛸᛳᛱᛷ = fAbs / (i3 != 0 ? ((ByteBuffer) r8.ᛸᛳᛱᛷ).getShort(i3 + r8.ᛴᛱᛲᛵ) : (short) 0);
        ᛵᲁᲀᲇ r5 = r7.ᲈᛵᲇᛶ();
        int i4 = r5.ᛶᛴᛵᲁ(14);
        if (i4 != 0) {
            ((ByteBuffer) r5.ᛸᛳᛱᛷ).getShort(i4 + r5.ᛴᛱᛲᛵ);
        }
        ᛵᲁᲀᲇ r6 = r7.ᲈᛵᲇᛶ();
        int i5 = r6.ᛶᛴᛵᲁ(12);
        short s = (short) ((i5 != 0 ? ((ByteBuffer) r6.ᛸᛳᛱᛷ).getShort(i5 + r6.ᛴᛱᛲᛵ) : (short) 0) * this.ᛸᛳᛱᛷ);
        this.ᲁᲈᲁᛶ = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}

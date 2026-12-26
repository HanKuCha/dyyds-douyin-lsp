package yyds;

import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᛵᛷ {
    public final TextPaint ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final TextDirectionHeuristic ᲈᛵᲇᛶ;

    public ᛵᛶᛵᛷ(PrecomputedText.Params params) {
        this.ᛶᛴᛵᲁ = params.getTextPaint();
        this.ᲈᛵᲇᛶ = params.getTextDirection();
        this.ᲇᛲᛲᛳ = params.getBreakStrategy();
        this.ᛸᛲᛵᲁ = params.getHyphenationFrequency();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ᛵᛶᛵᛷ)) {
            return false;
        }
        ᛵᛶᛵᛷ r7 = (ᛵᛶᛵᛷ) obj;
        int i = r7.ᲇᛲᛲᛳ;
        TextPaint textPaint = r7.ᛶᛴᛵᲁ;
        if (this.ᲇᛲᛲᛳ == i && this.ᛸᛲᛵᲁ == r7.ᛸᛲᛵᲁ) {
            TextPaint textPaint2 = this.ᛶᛴᛵᲁ;
            return textPaint2.getTextSize() == textPaint.getTextSize() && textPaint2.getTextScaleX() == textPaint.getTextScaleX() && textPaint2.getTextSkewX() == textPaint.getTextSkewX() && textPaint2.getLetterSpacing() == textPaint.getLetterSpacing() && TextUtils.equals(textPaint2.getFontFeatureSettings(), textPaint.getFontFeatureSettings()) && textPaint2.getFlags() == textPaint.getFlags() && textPaint2.getTextLocales().equals(textPaint.getTextLocales()) && (textPaint2.getTypeface() != null ? textPaint2.getTypeface().equals(textPaint.getTypeface()) : textPaint.getTypeface() == null) && this.ᲈᛵᲇᛶ == r7.ᲈᛵᲇᛶ;
        }
        return false;
    }

    public final int hashCode() {
        TextPaint textPaint = this.ᛶᛴᛵᲁ;
        return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.ᲈᛵᲇᛶ, Integer.valueOf(this.ᲇᛲᛲᛳ), Integer.valueOf(this.ᛸᛲᛵᲁ));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        StringBuilder sb2 = new StringBuilder("textSize=");
        TextPaint textPaint = this.ᛶᛴᛵᲁ;
        sb2.append(textPaint.getTextSize());
        sb.append(sb2.toString());
        sb.append(", textScaleX=" + textPaint.getTextScaleX());
        sb.append(", textSkewX=" + textPaint.getTextSkewX());
        sb.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        sb.append(", textLocale=" + textPaint.getTextLocales());
        sb.append(", typeface=" + textPaint.getTypeface());
        sb.append(", variationSettings=" + textPaint.getFontVariationSettings());
        sb.append(", textDir=" + this.ᲈᛵᲇᛶ);
        sb.append(", breakStrategy=" + this.ᲇᛲᛲᛳ);
        sb.append(", hyphenationFrequency=" + this.ᛸᛲᛵᲁ);
        sb.append("}");
        return sb.toString();
    }
}

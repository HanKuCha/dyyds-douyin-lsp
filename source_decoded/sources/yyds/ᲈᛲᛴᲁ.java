package yyds;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛲᛴᲁ {
    public boolean ᛲᛲᛸᲈ;
    public BoringLayout.Metrics ᛴᛱᛲᛵ;
    public final CharSequence ᛶᛴᛵᲁ;
    public CharSequence ᲁᲈᲁᛶ;
    public final byte ᲇᛲᛲᛳ;
    public final TextPaint ᲈᛵᲇᛶ;
    public float ᛸᛲᛵᲁ = Float.NaN;
    public float ᲇᛸᛵᛶ = Float.NaN;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲈᛲᛴᲁ(CharSequence charSequence, TextPaint textPaint, int i) {
        this.ᛶᛴᛵᲁ = charSequence;
        this.ᲈᛵᲇᛶ = textPaint;
        this.ᲇᛲᛲᛳ = i;
    }

    public final BoringLayout.Metrics ᛶᛴᛵᲁ() {
        BoringLayout.Metrics metricsIsBoring;
        if (!this.ᛲᛲᛸᲈ) {
            TextDirectionHeuristic textDirectionHeuristic = ᛶᛴᛶ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ);
            int i = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.ᛶᛴᛵᲁ;
            TextPaint textPaint = this.ᲈᛵᲇᛶ;
            if (i >= 33) {
                metricsIsBoring = BoringLayout.isBoring(charSequence, textPaint, textDirectionHeuristic, true, null);
            } else {
                metricsIsBoring = !textDirectionHeuristic.isRtl(charSequence, 0, charSequence.length()) ? BoringLayout.isBoring(charSequence, textPaint, null) : null;
            }
            this.ᛴᛱᛲᛵ = metricsIsBoring;
            this.ᛲᛲᛸᲈ = true;
        }
        return this.ᛴᛱᛲᛵ;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    public final float ᲇᛲᛲᛳ() {
        if (!Float.isNaN(this.ᛸᛲᛵᲁ)) {
            return this.ᛸᛲᛵᲁ;
        }
        BoringLayout.Metrics metrics = ᛶᛴᛵᲁ();
        float fCeil = metrics != null ? metrics.width : -1;
        TextPaint textPaint = this.ᲈᛵᲇᛶ;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(ᲈᛵᲇᛶ(), 0, ᲈᛵᲇᛶ().length(), textPaint));
        }
        if (fCeil != 0.0f) {
            CharSequence charSequence = this.ᛶᛴᛵᲁ;
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (ᛱᛵᲀᛸ.ᛸᛳᛶᲁ(spanned, ᲁᲁᲈᛷ.class) || ᛱᛵᲀᛸ.ᛸᛳᛶᲁ(spanned, ᛶᛳᲇᛴ.class)) {
                    fCeil += 0.5f;
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                    fCeil += 0.5f;
                }
            } else if (textPaint.getLetterSpacing() != 0.0f) {
                fCeil += 0.5f;
            }
        }
        this.ᛸᛲᛵᲁ = fCeil;
        return fCeil;
    }

    public final CharSequence ᲈᛵᲇᛶ() {
        CharSequence charSequence = this.ᲁᲈᲁᛶ;
        if (charSequence == null) {
            charSequence = this.ᛶᛴᛵᲁ;
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (ᛱᛵᲀᛸ.ᛸᛳᛶᲁ(spanned, CharacterStyle.class)) {
                    CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, charSequence.length(), CharacterStyle.class);
                    if (characterStyleArr != null && characterStyleArr.length != 0) {
                        SpannableString spannableString = null;
                        for (CharacterStyle characterStyle : characterStyleArr) {
                            if (!(characterStyle instanceof MetricAffectingSpan)) {
                                if (spannableString == null) {
                                    spannableString = new SpannableString(charSequence);
                                }
                                spannableString.removeSpan(characterStyle);
                            }
                        }
                        if (spannableString != null) {
                            charSequence = spannableString;
                        }
                    }
                }
            }
            this.ᲁᲈᲁᛶ = charSequence;
        }
        return charSequence;
    }
}

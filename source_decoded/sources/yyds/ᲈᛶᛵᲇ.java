package yyds;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛶᛵᲇ implements Spannable {
    public Spannable ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ = false;

    public ᲈᛶᛵᲇ(Spannable spannable) {
        this.ᛲᛲᛸᲈ = spannable;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.ᛲᛲᛸᲈ.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.ᛲᛲᛸᲈ.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.ᛲᛲᛸᲈ.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.ᛲᛲᛸᲈ.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.ᛲᛲᛸᲈ.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.ᛲᛲᛸᲈ.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.ᛲᛲᛸᲈ.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.ᛲᛲᛸᲈ.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.ᛲᛲᛸᲈ.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        Spannable spannable = this.ᛲᛲᛸᲈ;
        if (!this.ᛴᛱᛲᛵ && (spannable instanceof PrecomputedText)) {
            this.ᛲᛲᛸᲈ = new SpannableString(spannable);
        }
        this.ᛴᛱᛲᛵ = true;
        this.ᛲᛲᛸᲈ.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        Spannable spannable = this.ᛲᛲᛸᲈ;
        if (!this.ᛴᛱᛲᛵ && (spannable instanceof PrecomputedText)) {
            this.ᛲᛲᛸᲈ = new SpannableString(spannable);
        }
        this.ᛴᛱᛲᛵ = true;
        this.ᛲᛲᛸᲈ.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.ᛲᛲᛸᲈ.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.ᛲᛲᛸᲈ.toString();
    }
}

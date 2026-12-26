package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᲁᲀ implements Appendable {
    public boolean ᛲᛲᛸᲈ = true;
    public final Appendable ᛴᛱᛲᛵ;

    public ᛶᛴᲁᲀ(Appendable appendable) {
        this.ᛴᛱᛲᛵ = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z = this.ᛲᛲᛸᲈ;
        Appendable appendable = this.ᛴᛱᛲᛵ;
        boolean z2 = false;
        if (z) {
            this.ᛲᛲᛸᲈ = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i2 - 1) == '\n') {
            z2 = true;
        }
        this.ᛲᛲᛸᲈ = z2;
        appendable.append(charSequence, i, i2);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) throws IOException {
        boolean z = this.ᛲᛲᛸᲈ;
        Appendable appendable = this.ᛴᛱᛲᛵ;
        if (z) {
            this.ᛲᛲᛸᲈ = false;
            appendable.append("  ");
        }
        this.ᛲᛲᛸᲈ = c == '\n';
        appendable.append(c);
        return this;
    }
}

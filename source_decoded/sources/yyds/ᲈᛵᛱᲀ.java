package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᛱᲀ implements Iterator, ᛸᛱᛳᛸ {
    public byte ᛲᛲᛸᲈ;
    public final CharSequence ᛴᛱᛲᛵ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    public ᲈᛵᛱᲀ(CharSequence charSequence) {
        this.ᛴᛱᛲᛵ = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        byte b = this.ᛲᛲᛸᲈ;
        if (b != 0) {
            return b == 1;
        }
        if (this.ᲀᛵᛵᲁ < 0) {
            this.ᛲᛲᛸᲈ = (byte) 2;
            return false;
        }
        CharSequence charSequence = this.ᛴᛱᛲᛵ;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i3 = this.ᲁᲈᲁᛶ; i3 < length2; i3++) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i3 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i3;
                this.ᛲᛲᛸᲈ = (byte) 1;
                this.ᲀᛵᛵᲁ = i;
                this.ᛸᛳᛱᛷ = length;
                return true;
            }
        }
        i = -1;
        this.ᛲᛲᛸᲈ = (byte) 1;
        this.ᲀᛵᛵᲁ = i;
        this.ᛸᛳᛱᛷ = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        this.ᛲᛲᛸᲈ = (byte) 0;
        int i = this.ᛸᛳᛱᛷ;
        int i2 = this.ᲁᲈᲁᛶ;
        this.ᲁᲈᲁᛶ = this.ᲀᛵᛵᲁ + i;
        return this.ᛴᛱᛲᛵ.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

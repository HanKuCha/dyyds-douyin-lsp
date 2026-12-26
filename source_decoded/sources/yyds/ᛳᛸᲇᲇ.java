package yyds;

import java.text.CharacterIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛸᲇᲇ implements CharacterIterator {
    public final int ᛲᛲᛸᲈ;
    public final CharSequence ᛴᛱᛲᛵ;
    public int ᲁᲈᲁᛶ = 0;

    public ᛳᛸᲇᲇ(CharSequence charSequence, int i) {
        this.ᛴᛱᛲᛵ = charSequence;
        this.ᛲᛲᛸᲈ = i;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.ᲁᲈᲁᛶ;
        if (i == this.ᛲᛲᛸᲈ) {
            return (char) 65535;
        }
        return this.ᛴᛱᛲᛵ.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.ᲁᲈᲁᛶ = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.ᛲᛲᛸᲈ;
        if (i == 0) {
            this.ᲁᲈᲁᛶ = i;
            return (char) 65535;
        }
        int i2 = i - 1;
        this.ᲁᲈᲁᛶ = i2;
        return this.ᛴᛱᛲᛵ.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.ᲁᲈᲁᛶ + 1;
        this.ᲁᲈᲁᛶ = i;
        int i2 = this.ᛲᛲᛸᲈ;
        if (i < i2) {
            return this.ᛴᛱᛲᛵ.charAt(i);
        }
        this.ᲁᲈᲁᛶ = i2;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.ᲁᲈᲁᛶ;
        if (i <= 0) {
            return (char) 65535;
        }
        int i2 = i - 1;
        this.ᲁᲈᲁᛶ = i2;
        return this.ᛴᛱᛲᛵ.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i) {
        if (i > this.ᛲᛲᛸᲈ || i < 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("invalid position");
            return (char) 0;
        }
        this.ᲁᲈᲁᛶ = i;
        return current();
    }
}

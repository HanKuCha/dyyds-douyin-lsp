package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛴᛲᲇ extends ᲇᛳᲇᛸ {
    public static final ᲁᛴᛲᲇ ᛸᛳᛱᛷ = new ᲁᛴᛲᲇ(1, 0, 1);

    @Override // yyds.ᲇᛳᲇᛸ
    public final boolean equals(Object obj) {
        if (!(obj instanceof ᲁᛴᛲᲇ)) {
            return false;
        }
        if (isEmpty() && ((ᲁᛴᛲᲇ) obj).isEmpty()) {
            return true;
        }
        ᲁᛴᛲᲇ r3 = (ᲁᛴᛲᲇ) obj;
        return this.ᛴᛱᛲᛵ == r3.ᛴᛱᛲᛵ && this.ᛲᛲᛸᲈ == r3.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᲇᛳᲇᛸ
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.ᛴᛱᛲᛵ * 31) + this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᲇᛳᲇᛸ
    public final boolean isEmpty() {
        return this.ᛴᛱᛲᛵ > this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᲇᛳᲇᛸ
    public final String toString() {
        return this.ᛴᛱᛲᛵ + ".." + this.ᛲᛲᛸᲈ;
    }
}

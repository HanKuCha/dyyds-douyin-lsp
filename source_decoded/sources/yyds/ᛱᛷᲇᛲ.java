package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛷᲇᛲ extends ᛷᛳᲈᛲ {
    public final ᛱᛳᛱᛶ ᛴᛱᛲᛵ;

    public ᛱᛷᲇᛲ() {
        ᲁᛶᛳᲈ r1 = ᛱᛳᛱᛶ.ᲁᛱᲇᛳ;
        this.ᛴᛱᛲᛵ = new ᛱᛳᛱᛶ(false);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof ᛱᛷᲇᛲ) && ((ᛱᛷᲇᛲ) obj).ᛴᛱᛲᛵ.equals(this.ᛴᛱᛲᛵ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode();
    }
}

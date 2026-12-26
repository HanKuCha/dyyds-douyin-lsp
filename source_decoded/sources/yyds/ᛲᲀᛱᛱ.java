package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲀᛱᛱ implements ᛴᛸᛲᲇ {
    public final ᲇᛷᛲᛴ ᛴᛱᛲᛵ;

    public ᛲᲀᛱᛱ(ᲇᛷᛲᛴ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛲᲀᛱᛱ) {
            return this.ᛴᛱᛲᛵ.equals(((ᛲᲀᛱᛱ) obj).ᛴᛱᛲᛵ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode() * 31;
    }
}

package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛳᛲᛱ implements ᛴᛵᛲᛶ {
    public final String ᛶᛴᛵᲁ;

    public ᲀᛳᛲᛱ(String str) {
        this.ᛶᛴᛵᲁ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᲀᛳᛲᛱ) {
            return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, ((ᲀᛳᛲᛱ) obj).ᛶᛴᛵᲁ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.ᛶᛴᛵᲁ, ')');
    }
}

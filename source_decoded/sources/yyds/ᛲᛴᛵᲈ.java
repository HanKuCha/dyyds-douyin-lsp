package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᛵᲈ {
    public final ᛱᛴᛲᛷ ᛶᛴᛵᲁ;

    public ᛲᛴᛵᲈ(ᛱᛴᛲᛷ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛲᛴᛵᲈ) {
            return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, ((ᛲᛴᛵᲈ) obj).ᛶᛴᛵᲁ);
        }
        return false;
    }

    public final int hashCode() {
        ᛱᛴᛲᛷ r0 = this.ᛶᛴᛵᲁ;
        if (r0 != null) {
            return r0.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=null, paragraphSyle=" + this.ᛶᛴᛵᲁ + ')';
    }
}

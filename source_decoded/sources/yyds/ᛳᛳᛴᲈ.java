package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛳᛴᲈ implements ᛸᛸᲀᛴ {
    public final Class ᛶᛴᛵᲁ;

    public ᛳᛳᛴᲈ(Class cls) {
        this.ᛶᛴᛵᲁ = cls;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛳᛳᛴᲈ) {
            return this.ᛶᛴᛵᲁ.equals(((ᛳᛳᛴᲈ) obj).ᛶᛴᛵᲁ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return this.ᛶᛴᛵᲁ.toString() + " (Kotlin reflection is not available)";
    }

    @Override // yyds.ᛸᛸᲀᛴ
    public final Class ᛶᛴᛵᲁ() {
        return this.ᛶᛴᛵᲁ;
    }
}

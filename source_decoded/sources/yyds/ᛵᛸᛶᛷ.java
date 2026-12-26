package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᛶᛷ {
    public final String ᛶᛴᛵᲁ;

    public ᛵᛸᛶᛷ(String str) {
        this.ᛶᛴᛵᲁ = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛵᛸᛶᛷ) {
            return this.ᛶᛴᛵᲁ.equals(((ᛵᛸᛶᛷ) obj).ᛶᛴᛵᲁ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder("StringHeaderFactory{value='"), this.ᛶᛴᛵᲁ, "'}");
    }
}

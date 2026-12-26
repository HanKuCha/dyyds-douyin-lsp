package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲀᛱᲈ {
    public final long ᛶᛴᛵᲁ;

    public final boolean equals(Object obj) {
        if (obj instanceof ᛸᲀᛱᲈ) {
            return this.ᛶᛴᛵᲁ == ((ᛸᲀᛱᲈ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return "IndirectPointerEventData(packedValue=" + this.ᛶᛴᛵᲁ + ')';
    }
}

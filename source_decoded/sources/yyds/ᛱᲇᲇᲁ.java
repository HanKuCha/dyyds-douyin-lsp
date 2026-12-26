package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲇᲇᲁ {
    public final float ᛶᛴᛵᲁ;

    public final boolean equals(Object obj) {
        if (obj instanceof ᛱᲇᲇᲁ) {
            return Float.compare(this.ᛶᛴᛵᲁ, ((ᛱᲇᲇᲁ) obj).ᛶᛴᛵᲁ) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.ᛶᛴᛵᲁ + ')';
    }
}

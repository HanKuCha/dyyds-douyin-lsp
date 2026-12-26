package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛴᛶᛸ {
    public final int ᛶᛴᛵᲁ;

    public final boolean equals(Object obj) {
        if (obj instanceof ᲇᛴᛶᛸ) {
            return this.ᛶᛴᛵᲁ == ((ᲇᛴᛶᛸ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        int i = this.ᛶᛴᛵᲁ;
        if (i == 1) {
            return "Linearity.Linear";
        }
        if (i == 2) {
            return "Linearity.FontHinting";
        }
        return i == 3 ? "Linearity.None" : "Invalid";
    }
}

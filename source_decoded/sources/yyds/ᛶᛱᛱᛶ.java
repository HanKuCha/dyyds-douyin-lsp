package yyds;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛱᛱᛶ {
    public final LinkedHashMap ᛶᛴᛵᲁ = new LinkedHashMap();

    public final boolean equals(Object obj) {
        if (obj instanceof ᛶᛱᛱᛶ) {
            return this.ᛶᛴᛵᲁ.equals(((ᛶᛱᛱᛶ) obj).ᛶᛴᛵᲁ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.ᛶᛴᛵᲁ + ")";
    }
}

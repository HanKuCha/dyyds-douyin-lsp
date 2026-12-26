package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲀᛶᛲ implements Serializable {
    public final Object ᛲᛲᛸᲈ;
    public final Object ᛴᛱᛲᛵ;

    public ᲇᲀᛶᛲ(Object obj, Object obj2) {
        this.ᛴᛱᛲᛵ = obj;
        this.ᛲᛲᛸᲈ = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᲀᛶᛲ)) {
            return false;
        }
        ᲇᲀᛶᛲ r5 = (ᲇᲀᛶᛲ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r5.ᛲᛲᛸᲈ);
    }

    public final int hashCode() {
        Object obj = this.ᛴᛱᛲᛵ;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.ᛲᛲᛸᲈ;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.ᛴᛱᛲᛵ + ", " + this.ᛲᛲᛸᲈ + ')';
    }
}

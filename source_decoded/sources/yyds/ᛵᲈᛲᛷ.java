package yyds;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲈᛲᛷ implements Serializable {
    public final Object ᛲᛲᛸᲈ;
    public final Object ᛴᛱᛲᛵ;
    public final Object ᲁᲈᲁᛶ;

    public ᛵᲈᛲᛷ(Object obj, Object obj2, Object obj3) {
        this.ᛴᛱᛲᛵ = obj;
        this.ᛲᛲᛸᲈ = obj2;
        this.ᲁᲈᲁᛶ = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᲈᛲᛷ)) {
            return false;
        }
        ᛵᲈᛲᛷ r3 = (ᛵᲈᛲᛷ) obj;
        return this.ᛴᛱᛲᛵ.equals(r3.ᛴᛱᛲᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r3.ᛲᛲᛸᲈ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, r3.ᲁᲈᲁᛶ);
    }

    public final int hashCode() {
        int iHashCode = this.ᛴᛱᛲᛵ.hashCode() * 31;
        Object obj = this.ᛲᛲᛸᲈ;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.ᲁᲈᲁᛶ;
        return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.ᛴᛱᛲᛵ + ", " + this.ᛲᛲᛸᲈ + ", " + this.ᲁᲈᲁᛶ + ')';
    }
}

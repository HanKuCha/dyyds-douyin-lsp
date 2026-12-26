package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲁᲇᛸ {
    public final Object ᛶᛴᛵᲁ;
    public final Object ᲈᛵᲇᛶ;

    public ᛸᲁᲇᛸ(Object obj, Object obj2) {
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛸᲁᲇᛸ)) {
            return false;
        }
        ᛸᲁᲇᛸ r3 = (ᛸᲁᲇᛸ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        Object obj = this.ᛶᛴᛵᲁ;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.ᲈᛵᲇᛶ;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final boolean ᛶᛴᛵᲁ(Object obj, Object obj2) {
        return obj.equals(this.ᛶᛴᛵᲁ) && obj2.equals(this.ᲈᛵᲇᛶ);
    }
}

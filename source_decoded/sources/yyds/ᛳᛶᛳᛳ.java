package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᛳᛳ {
    public final int ᛶᛴᛵᲁ;
    public final Integer ᲈᛵᲇᛶ;

    public ᛳᛶᛳᛳ(int i, ᲀᛷᛷᛱ r2, Integer num) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᛶᛳᛳ)) {
            return false;
        }
        ᛳᛶᛳᛳ r5 = (ᛳᛶᛳᛳ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(null, null) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode = ((Integer.hashCode(this.ᛶᛴᛵᲁ) * 31) + 0) * 31;
        Integer num = this.ᲈᛵᲇᛶ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ComposeStackTraceFrame(groupKey=" + this.ᛶᛴᛵᲁ + ", sourceInfo=" + ((Object) null) + ", groupOffset=" + this.ᲈᛵᲇᛶ + ')';
    }
}

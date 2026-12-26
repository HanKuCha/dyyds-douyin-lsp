package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲇᛶᲈ {
    public final int ᛶᛴᛵᲁ;
    public final Integer ᲈᛵᲇᛶ;

    public ᲀᲇᛶᲈ(int i, Integer num) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲀᲇᛶᲈ)) {
            return false;
        }
        ᲀᲇᛶᲈ r5 = (ᲀᲇᛶᲈ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.ᛶᛴᛵᲁ) * 31;
        Integer num = this.ᲈᛵᲇᛶ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ObjectLocation(group=" + this.ᛶᛴᛵᲁ + ", dataOffset=" + this.ᲈᛵᲇᛶ + ')';
    }
}

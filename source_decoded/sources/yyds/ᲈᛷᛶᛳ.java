package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛷᛶᛳ {
    public final boolean ᛶᛴᛵᲁ;
    public final Boolean ᲈᛵᲇᛶ;

    public ᲈᛷᛶᛳ(boolean z, Boolean bool) {
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲈᛷᛶᛳ)) {
            return false;
        }
        ᲈᛷᛶᛳ r5 = (ᲈᛷᛶᛳ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.ᛶᛴᛵᲁ) * 31;
        Boolean bool = this.ᲈᛵᲇᛶ;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RootProjectionState(hidden=");
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛶᛴᛵᲁ, -894448958967808L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(')');
        return sb.toString();
    }
}

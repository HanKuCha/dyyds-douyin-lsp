package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲈᲇᛵ {
    public final String ᛶᛴᛵᲁ;
    public final ᛱᲁᛱᛱ ᲈᛵᲇᛶ;

    public ᛶᲈᲇᛵ(String str, ᛱᲁᛱᛱ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-909970970775552L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = r4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᲈᲇᛵ)) {
            return false;
        }
        ᛶᲈᲇᛵ r5 = (ᛶᲈᲇᛵ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode = this.ᛶᛴᛵᲁ.hashCode() * 31;
        ᛱᲁᛱᛱ r1 = this.ᲈᛵᲇᛶ;
        return iHashCode + (r1 == null ? 0 : r1.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-910048280186880L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -910138474500096L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(')');
        return sb.toString();
    }
}

package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛶᛶᲇ {
    public final String ᛶᛴᛵᲁ;
    public final ᛱᲁᛱᛱ ᲈᛵᲇᛶ;

    public ᛵᛶᛶᲇ(String str, ᛱᲁᛱᛱ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-912792764289024L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = r4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛶᛶᲇ)) {
            return false;
        }
        ᛵᛶᛶᲇ r3 = (ᛵᛶᛶᲇ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode = this.ᛶᛴᛵᲁ.hashCode() * 31;
        ᛱᲁᛱᛱ r1 = this.ᲈᛵᲇᛶ;
        return iHashCode + (r1 == null ? 0 : r1.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-912861483765760L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -912947383111680L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(')');
        return sb.toString();
    }
}

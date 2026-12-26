package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛲᛱ {
    public final String ᛶᛴᛵᲁ;
    public final ᛷᛲᲁᛶ ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛴᛲᛱ)) {
            return false;
        }
        ᛴᛲᛱ r3 = (ᛴᛲᛱ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r3.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        int i = ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31);
        String str = this.ᲇᛲᛲᛳ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ᛷᛲᲁᛶ r4 = this.ᛸᛲᛵᲁ;
        return iHashCode + (r4 != null ? r4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmptyState(title=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -421332541509632L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -421379786149888L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -421439915692032L);
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(')');
        return sb.toString();
    }

    public ᛴᛲᛱ(String str, String str2, String str3, ᛷᛲᲁᛶ r6) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = str3;
        this.ᛸᛲᛵᲁ = r6;
    }
}

package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛸᛵᛶ {
    public final boolean ᛲᛲᛸᲈ;
    public final ᛸᛲᛵᲁ ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final String ᲁᲈᲁᛶ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final ᛱᛸᛷᛸ ᲈᛵᲇᛶ;

    public ᲇᛸᛵᛶ(String str, ᛱᛸᛷᛸ r4, String str2, String str3, String str4, ᛸᛲᛵᲁ r8, boolean z, String str5) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-692491006775296L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-692508186644480L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = r4;
        this.ᲇᛲᛲᛳ = str2;
        this.ᛸᛲᛵᲁ = str3;
        this.ᲇᛸᛵᛶ = str4;
        this.ᛴᛱᛲᛵ = r8;
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛸᛵᛶ)) {
            return false;
        }
        ᲇᛸᛵᛶ r3 = (ᲇᛸᛵᛶ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r3.ᛸᛲᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, r3.ᲇᛸᛵᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r3.ᛴᛱᛲᛵ) && this.ᛲᛲᛸᲈ == r3.ᛲᛲᛸᲈ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, r3.ᲁᲈᲁᛶ);
    }

    public final int hashCode() {
        int iHashCode = (this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31;
        String str = this.ᲇᛲᛲᛳ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ᛸᛲᛵᲁ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ᲇᛸᛵᛶ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ᛸᛲᛵᲁ r3 = this.ᛴᛱᛲᛵ;
        int i = ᲁᛲᲀᛸ.ᲇᛲᛲᛳ((iHashCode4 + (r3 == null ? 0 : r3.hashCode())) * 31, 31, this.ᛲᛲᛸᲈ);
        String str4 = this.ᲁᲈᲁᛶ;
        return i + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-692568316186624L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -692641330630656L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-692675690369024L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -692748704813056L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛲᛵᲁ, -692817424289792L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛸᛵᛶ, -692899028668416L);
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-692967748145152L));
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛲᛲᛸᲈ, -693019287752704L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᲁᲈᲁᛶ, ')');
    }
}

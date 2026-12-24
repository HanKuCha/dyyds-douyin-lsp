package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᛱᲇᛵ {
    public final String ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲈᛵᲇᛶ;

    public ᛴᛱᲇᛵ(int i, String str, String str2, String str3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1385067368157184L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = str3;
        this.ᛸᛲᛵᲁ = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛴᛱᲇᛵ)) {
            return false;
        }
        ᛴᛱᲇᛵ r5 = (ᛴᛱᲇᛵ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ == r5.ᛸᛲᛵᲁ;
    }

    public final int hashCode() {
        int iHashCode = this.ᛶᛴᛵᲁ.hashCode() * 31;
        String str = this.ᲈᛵᲇᛶ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ᲇᛲᛲᛳ;
        return Integer.hashCode(this.ᛸᛲᛵᲁ) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1385153267503104L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -1385269231620096L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -1385329361162240L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -1385398080638976L);
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᛸᛲᛵᲁ, ')');
    }
}

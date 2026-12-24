package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛲᛲᛳ {
    public final String ᛲᛲᛸᲈ;
    public final long ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final ᛱᛸᛷᛸ ᲈᛵᲇᛶ;

    public ᲇᛲᛲᛳ(String str, ᛱᛸᛷᛸ r4, String str2, String str3, String str4, long j, String str5) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617732806021120L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617749985890304L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617771460726784L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617831590268928L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = r4;
        this.ᲇᛲᛲᛳ = str2;
        this.ᛸᛲᛵᲁ = str3;
        this.ᲇᛸᛵᛶ = str4;
        this.ᛴᛱᛲᛵ = j;
        this.ᛲᛲᛸᲈ = str5;
    }

    public static ᲇᛲᛲᛳ ᛶᛴᛵᲁ(ᲇᛲᛲᛳ r9, String str, String str2, String str3, int i) {
        String str4 = r9.ᛶᛴᛵᲁ;
        ᛱᛸᛷᛸ r2 = r9.ᲈᛵᲇᛶ;
        if ((i & 4) != 0) {
            str = r9.ᲇᛲᛲᛳ;
        }
        String str5 = str;
        if ((i & 8) != 0) {
            str2 = r9.ᛸᛲᛵᲁ;
        }
        String str6 = r9.ᲇᛸᛵᛶ;
        long j = r9.ᛴᛱᛲᛵ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617887424843776L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617904604712960L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617926079549440L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-617986209091584L);
        return new ᲇᛲᛲᛳ(str4, r2, str5, str2, str6, j, str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛲᛲᛳ)) {
            return false;
        }
        ᲇᛲᛲᛳ r5 = (ᲇᛲᛲᛳ) obj;
        return this.ᛶᛴᛵᲁ.equals(r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, r5.ᲇᛸᛵᛶ) && this.ᛴᛱᛲᛵ == r5.ᛴᛱᛲᛵ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r5.ᛲᛲᛸᲈ);
    }

    public final int hashCode() {
        int i = ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛲᛲᛳ, (this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31, 31), 31);
        String str = this.ᲇᛸᛵᛶ;
        int i2 = ᲁᛴᛸᛱ.ᛸᛳᛱᛷ((i + (str == null ? 0 : str.hashCode())) * 31, 31, this.ᛴᛱᛲᛵ);
        String str2 = this.ᛲᛲᛸᲈ;
        return i2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-618042043666432L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -618123648045056L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-618158007783424L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -618231022227456L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛲᛵᲁ, -618299741704192L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛸᛵᛶ, -618381346082816L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᛴᛱᛲᛵ, -618441475624960L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛲᛲᛸᲈ, ')');
    }
}

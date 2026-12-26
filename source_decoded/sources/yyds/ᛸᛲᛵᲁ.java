package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᛵᲁ {
    public final String ᛶᛴᛵᲁ;
    public final boolean ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final long ᲇᛸᛵᛶ;
    public final ᛱᛸᛷᛸ ᲈᛵᲇᛶ;

    public static ᛸᛲᛵᲁ ᛶᛴᛵᲁ(ᛸᛲᛵᲁ r7, String str, boolean z, long j, int i) {
        if ((i & 1) != 0) {
            str = r7.ᛶᛴᛵᲁ;
        }
        String str2 = str;
        ᛱᛸᛷᛸ r2 = r7.ᲈᛵᲇᛶ;
        String str3 = r7.ᲇᛲᛲᛳ;
        if ((i & 8) != 0) {
            z = r7.ᛸᛲᛵᲁ;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            j = r7.ᲇᛸᛵᛶ;
        }
        return new ᛸᛲᛵᲁ(str2, r2, str3, z2, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᛲᛵᲁ)) {
            return false;
        }
        ᛸᛲᛵᲁ r3 = (ᛸᛲᛵᲁ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r3.ᲇᛸᛵᛶ;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲇᛸᛵᛶ) + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛲᛲᛳ, (this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31, 31), 31, this.ᛸᛲᛵᲁ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ABOverrideRule(key=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -744576075173888L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", value=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -744649089617920L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛸᛲᛵᲁ, -744696334258176L);
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, this.ᲇᛸᛵᛶ, ')');
    }

    public ᛸᛲᛵᲁ(String str, ᛱᛸᛷᛸ r4, String str2, boolean z, long j) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = r4;
        this.ᲇᛲᛲᛳ = str2;
        this.ᛸᛲᛵᲁ = z;
        this.ᲇᛸᛵᛶ = j;
    }
}

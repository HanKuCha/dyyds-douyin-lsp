package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛶᲀᛱ {
    public final String ᛲᛲᛸᲈ;
    public final boolean ᛴᛱᛲᛵ;
    public final boolean ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public ᛲᛶᲀᛱ(boolean z, String str, int i, int i2, int i3, boolean z2, String str2, int i4) {
        str = (i4 & 2) != 0 ? null : str;
        i = (i4 & 4) != 0 ? 0 : i;
        i2 = (i4 & 8) != 0 ? 0 : i2;
        i3 = (i4 & 16) != 0 ? 0 : i3;
        z2 = (i4 & 32) != 0 ? false : z2;
        str2 = (i4 & 64) != 0 ? null : str2;
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = i2;
        this.ᲇᛸᛵᛶ = i3;
        this.ᛴᛱᛲᛵ = z2;
        this.ᛲᛲᛸᲈ = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᛶᲀᛱ)) {
            return false;
        }
        ᛲᛶᲀᛱ r3 = (ᛲᛶᲀᛱ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r3.ᲇᛸᛵᛶ && this.ᛴᛱᛲᛵ == r3.ᛴᛱᛲᛵ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r3.ᛲᛲᛸᲈ);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.ᛶᛴᛵᲁ) * 31;
        String str = this.ᲈᛵᲇᛶ;
        int i = ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛸᛵᛶ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31, this.ᛴᛱᛲᛵ);
        String str2 = this.ᛲᛲᛸᲈ;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConvertResult(success=");
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛶᛴᛵᲁ, -1410948841082880L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -1411008970625024L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛲᛲᛳ, -1411069100167168L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛸᛲᛵᲁ, -1411107754872832L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛸᛵᛶ, -1411150704545792L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛴᛱᛲᛵ, -1411232308924416L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛲᛲᛸᲈ, ')');
    }
}

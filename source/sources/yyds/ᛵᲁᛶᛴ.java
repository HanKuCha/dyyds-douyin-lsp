package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲁᛶᛴ {
    public final String ᛴᛱᛲᛵ;
    public final long ᛶᛴᛵᲁ;
    public final boolean ᛸᛲᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public ᛵᲁᛶᛴ(String str, String str2, int i, boolean z, boolean z2, long j) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1116438638628864L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1116485883269120L);
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = z;
        this.ᛸᛲᛵᲁ = z2;
        this.ᲇᛸᛵᛶ = i;
        this.ᛴᛱᛲᛵ = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᲁᛶᛴ)) {
            return false;
        }
        ᛵᲁᛶᛴ r5 = (ᛵᲁᛶᛴ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r5.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r5.ᲇᛸᛵᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ);
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode() + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛸᛵᛶ, ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, Long.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31, this.ᲇᛲᛲᛳ), 31, this.ᛸᛲᛵᲁ), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1116619027255296L));
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᛶᛴᛵᲁ, -1116722106470400L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -1116782236012544L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᲇᛲᛲᛳ, -1116833775620096L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛸᛲᛵᲁ, -1116876725293056L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛸᛵᛶ, -1116928264900608L);
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛴᛱᛲᛵ, ')');
    }
}

package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛷᛸᛳ {
    public final String ᛶᛴᛵᲁ;
    public final long ᛸᛲᛵᲁ;
    public final long ᲇᛲᛲᛳ;
    public final long ᲇᛸᛵᛶ;
    public final long ᲈᛵᲇᛶ;

    public ᛱᛷᛸᛳ(String str, long j, long j2, long j3, long j4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422678396768256L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = j;
        this.ᲇᛲᛲᛳ = j2;
        this.ᛸᛲᛵᲁ = j3;
        this.ᲇᛸᛵᛶ = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᛷᛸᛳ)) {
            return false;
        }
        ᛱᛷᛸᛳ r5 = (ᛱᛷᛸᛳ) obj;
        return this.ᛶᛴᛵᲁ.equals(r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r5.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r5.ᲇᛸᛵᛶ;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲇᛸᛵᛶ) + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(this.ᛶᛴᛵᲁ.hashCode() * 31, 31, this.ᲈᛵᲇᛶ), 31, this.ᲇᛲᛲᛳ), 31, this.ᛸᛲᛵᲁ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1422721346441216L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -1422764296114176L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᲈᛵᲇᛶ, -1422802950819840L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᲇᛲᛲᛳ, -1422837310558208L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᛸᛲᛵᲁ, -1422893145133056L);
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, this.ᲇᛸᛵᛶ, ')');
    }
}

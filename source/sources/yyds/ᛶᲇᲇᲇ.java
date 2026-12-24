package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲇᲇᲇ {
    public final long ᛲᛲᛸᲈ;
    public final long ᛴᛱᛲᛵ;
    public final long ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public ᛶᲇᲇᲇ(long j, String str, String str2, String str3, String str4, long j2, long j3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394825533853696L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394847008690176L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394881368428544L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1394924318101504L);
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = str2;
        this.ᛸᛲᛵᲁ = str3;
        this.ᲇᛸᛵᛶ = str4;
        this.ᛴᛱᛲᛵ = j2;
        this.ᛲᛲᛸᲈ = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᲇᲇᲇ)) {
            return false;
        }
        ᛶᲇᲇᲇ r5 = (ᛶᲇᲇᲇ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ.equals(r5.ᲇᛸᛵᛶ) && this.ᛴᛱᛲᛵ == r5.ᛴᛱᛲᛵ && this.ᛲᛲᛸᲈ == r5.ᛲᛲᛸᲈ;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛲᛲᛸᲈ) + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛸᛵᛶ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, Long.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31), 31), 31), 31, this.ᛴᛱᛲᛵ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1395143361433600L));
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᛶᛴᛵᲁ, -1395224965812224L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -1395259325550592L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -1395306570190848L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛲᛵᲁ, -1395362404765696L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛸᛵᛶ, -1395435419209728L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᛴᛱᛲᛵ, -1395486958817280L);
        return ᲁᛸᛵᛴ.ᛸᛳᛱᛷ(sb, this.ᛲᛲᛸᲈ, ')');
    }
}

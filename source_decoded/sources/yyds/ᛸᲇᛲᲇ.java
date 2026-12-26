package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲇᛲᲇ {
    public final boolean ᛲᛲᛸᲈ;
    public final boolean ᛴᛱᛲᛵ;
    public final int ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᛸᛳᛱᛷ;
    public final long ᲁᲈᲁᛶ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final int ᲈᛵᲇᛶ;

    public ᛸᲇᛲᲇ(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, long j, int i6) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = i3;
        this.ᛸᛲᛵᲁ = i4;
        this.ᲇᛸᛵᛶ = i5;
        this.ᛴᛱᛲᛵ = z;
        this.ᛲᛲᛸᲈ = z2;
        this.ᲁᲈᲁᛶ = j;
        this.ᛸᛳᛱᛷ = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᲇᛲᲇ)) {
            return false;
        }
        ᛸᲇᛲᲇ r5 = (ᛸᲇᛲᲇ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r5.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r5.ᲇᛸᛵᛶ && this.ᛴᛱᛲᛵ == r5.ᛴᛱᛲᛵ && this.ᛲᛲᛸᲈ == r5.ᛲᛲᛸᲈ && this.ᲁᲈᲁᛶ == r5.ᲁᲈᲁᛶ && this.ᛸᛳᛱᛷ == r5.ᛸᛳᛱᛷ;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᛸᛳᛱᛷ) + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛸᛵᛶ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, Integer.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31), 31), 31), 31, this.ᛴᛱᛲᛵ), 31, this.ᛲᛲᛸᲈ), 31, this.ᲁᲈᲁᛶ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrameInfo(offsetX=");
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛶᛴᛵᲁ, -1411382632779776L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲈᛵᲇᛶ, -1411429877420032L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛲᛲᛳ, -1411468532125696L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛸᛲᛵᲁ, -1411511481798656L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛸᛵᛶ, -1411571611340800L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛴᛱᛲᛵ, -1411631740882944L);
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛲᛲᛸᲈ, -1411730525130752L);
        ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, this.ᲁᲈᲁᛶ, -1411790654672896L);
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᛸᛳᛱᛷ, ')');
    }
}

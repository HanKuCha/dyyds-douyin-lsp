package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛷᛱᛱ {
    public final ᛷᛷᛲᲁ ᛶᛴᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final boolean ᲈᛵᲇᛶ;

    public ᛵᛷᛱᛱ(ᛷᛷᛲᲁ r3, boolean z, boolean z2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1327965777956864L);
        this.ᛶᛴᛵᲁ = r3;
        this.ᲈᛵᲇᛶ = z;
        this.ᲇᛲᛲᛳ = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛷᛱᛱ)) {
            return false;
        }
        ᛵᛷᛱᛱ r3 = (ᛵᛷᛱᛱ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᲇᛲᛲᛳ) + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(this.ᛶᛴᛵᲁ.hashCode() * 31, 31, this.ᲈᛵᲇᛶ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328000137695232L));
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328060267237376L));
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᲈᛵᲇᛶ, -1328094626975744L);
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲇᛲᛲᛳ, ')');
    }
}

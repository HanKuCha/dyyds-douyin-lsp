package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛷᲁᛳ {
    public final ᛴᛶᛳᲈ ᛶᛴᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛶᛷᲁᛳ(ᛴᛶᛳᲈ r1, int i, int i2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛶᛷᲁᛳ) {
            ᛶᛷᲁᛳ r4 = (ᛶᛷᲁᛳ) obj;
            if (this.ᛶᛴᛵᲁ == r4.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r4.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r4.ᲇᛲᛲᛳ) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᲇᛲᛲᛳ) + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", startIndex=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", endIndex=");
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᲇᛲᛲᛳ, ')');
    }
}

package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛷᛳᲈ {
    public final int ᛶᛴᛵᲁ;
    public final int ᲈᛵᲇᛶ;

    public ᛶᛷᛳᲈ(int i, int i2) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᛷᛳᲈ)) {
            return false;
        }
        ᛶᛷᛳᲈ r5 = (ᛶᛷᛳᲈ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᲈᛵᲇᛶ) + (Integer.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(standard=");
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛶᛴᛵᲁ, -1424662671659008L);
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}

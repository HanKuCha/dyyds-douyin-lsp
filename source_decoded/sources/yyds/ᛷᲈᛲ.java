package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲈᛲ {
    public final int ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛷᲈᛲ(int i, int i2, int i3, int i4) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = i3;
        this.ᛸᛲᛵᲁ = i4;
    }

    public static ᛷᲈᛲ ᛶᛴᛵᲁ(ᛷᲈᛲ r1, int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = r1.ᛶᛴᛵᲁ;
        }
        if ((i5 & 2) != 0) {
            i2 = r1.ᲈᛵᲇᛶ;
        }
        if ((i5 & 4) != 0) {
            i3 = r1.ᲇᛲᛲᛳ;
        }
        if ((i5 & 8) != 0) {
            i4 = r1.ᛸᛲᛵᲁ;
        }
        r1.getClass();
        return new ᛷᲈᛲ(i, i2, i3, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᲈᛲ)) {
            return false;
        }
        ᛷᲈᛲ r5 = (ᛷᲈᛲ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r5.ᛸᛲᛵᲁ;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᛸᛲᛵᲁ) + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, Integer.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeedBackgroundCropBounds(left=");
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛶᛴᛵᲁ, -688062895493120L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲈᛵᲇᛶ, -688092960264192L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛲᛲᛳ, -688131614969856L);
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᛸᛲᛵᲁ, ')');
    }

    public final int ᲇᛲᛲᛳ() {
        return this.ᲇᛲᛲᛳ - this.ᛶᛴᛵᲁ;
    }

    public final int ᲈᛵᲇᛶ() {
        return this.ᛸᛲᛵᲁ - this.ᲈᛵᲇᛶ;
    }
}

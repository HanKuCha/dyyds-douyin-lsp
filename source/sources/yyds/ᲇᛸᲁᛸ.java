package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛸᲁᛸ {
    public final float ᛴᛱᛲᛵ;
    public float ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public float ᲇᛲᛲᛳ;
    public final float ᲇᛸᛵᛶ;
    public float ᲈᛵᲇᛶ;

    public ᲇᛸᲁᛸ(float f, float f2, float f3, float f4, float f5, float f6) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = f3;
        this.ᛸᛲᛵᲁ = f4;
        this.ᲇᛸᛵᛶ = f5;
        this.ᛴᛱᛲᛵ = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛸᲁᛸ)) {
            return false;
        }
        ᲇᛸᲁᛸ r5 = (ᲇᛸᲁᛸ) obj;
        return Float.compare(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) == 0 && Float.compare(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) == 0 && Float.compare(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) == 0 && Float.compare(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) == 0 && Float.compare(this.ᲇᛸᛵᛶ, r5.ᲇᛸᛵᛶ) == 0 && Float.compare(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛴᛱᛲᛵ) + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛸᛵᛶ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-398285746999296L));
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛶᛴᛵᲁ, -398320106737664L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲈᛵᲇᛶ, -398341581574144L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲇᛲᛲᛳ, -398363056410624L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛸᛲᛵᲁ, -398401711116288L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲇᛸᛵᛶ, -398470430593024L);
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᛴᛱᛲᛵ, ')');
    }
}

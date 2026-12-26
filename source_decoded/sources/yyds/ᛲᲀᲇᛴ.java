package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲀᲇᛴ {
    public final float ᛶᛴᛵᲁ;
    public float ᛸᛲᛵᲁ = 0.0f;
    public final int ᲇᛲᛲᛳ;
    public final float ᲇᛸᛵᛶ;
    public final float ᲈᛵᲇᛶ;

    public ᛲᲀᲇᛴ(float f, float f2, float f3, int i) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = i;
        this.ᲇᛸᛵᛶ = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᲀᲇᛴ)) {
            return false;
        }
        ᛲᲀᲇᛴ r5 = (ᛲᲀᲇᛴ) obj;
        return Float.compare(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) == 0 && Float.compare(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) == 0 && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && Float.compare(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) == 0 && Float.compare(this.ᲇᛸᛵᛶ, r5.ᲇᛸᛵᛶ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲇᛸᛵᛶ) + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shockwave(centerX=");
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛶᛴᛵᲁ, -123622588420096L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲈᛵᲇᛶ, -123669833060352L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛲᛲᛳ, -123708487766016L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛸᛲᛵᲁ, -123760027373568L);
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᲇᛸᛵᛶ, ')');
    }
}

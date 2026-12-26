package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᲁᛸ {
    public final float ᛶᛴᛵᲁ;
    public final float ᲈᛵᲇᛶ;

    public ᛴᲀᲁᛸ(float f, float f2) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛴᲀᲁᛸ)) {
            return false;
        }
        ᛴᲀᲁᛸ r5 = (ᛴᲀᲁᛸ) obj;
        return Float.compare(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) == 0 && Float.compare(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲈᛵᲇᛶ) + (Float.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", y=");
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public final float[] ᛶᛴᛵᲁ() {
        float f = this.ᛶᛴᛵᲁ;
        float f2 = this.ᲈᛵᲇᛶ;
        return new float[]{f / f2, 1.0f, ((1.0f - f) - f2) / f2};
    }
}

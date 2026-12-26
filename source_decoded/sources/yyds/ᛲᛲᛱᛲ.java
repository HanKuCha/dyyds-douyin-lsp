package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛲᛱᛲ extends ᛴᛸᲁᛴ {
    public float ᛶᛴᛵᲁ;

    public ᛲᛲᛱᛲ(float f) {
        this.ᛶᛴᛵᲁ = f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ᛲᛲᛱᛲ) && ((ᛲᛲᛱᛲ) obj).ᛶᛴᛵᲁ == this.ᛶᛴᛵᲁ;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final float ᛶᛴᛵᲁ(int i) {
        if (i == 0) {
            return this.ᛶᛴᛵᲁ;
        }
        return 0.0f;
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final void ᛸᛲᛵᲁ() {
        this.ᛶᛴᛵᲁ = 0.0f;
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final void ᲇᛸᛵᛶ(int i, float f) {
        if (i == 0) {
            this.ᛶᛴᛵᲁ = f;
        }
    }
}

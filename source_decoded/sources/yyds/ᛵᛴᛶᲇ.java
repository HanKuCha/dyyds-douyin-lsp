package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛴᛶᲇ extends ᛴᛸᲁᛴ {
    public float ᛶᛴᛵᲁ;
    public float ᲇᛲᛲᛳ;
    public float ᲈᛵᲇᛶ;

    public ᛵᛴᛶᲇ(float f, float f2, float f3) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = f3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛵᛴᛶᲇ)) {
            return false;
        }
        ᛵᛴᛶᲇ r3 = (ᛵᛴᛶᲇ) obj;
        return r3.ᛶᛴᛵᲁ == this.ᛶᛴᛵᲁ && r3.ᲈᛵᲇᛶ == this.ᲈᛵᲇᛶ && r3.ᲇᛲᛲᛳ == this.ᲇᛲᛲᛳ;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲇᛲᛲᛳ) + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.ᛶᛴᛵᲁ + ", v2 = " + this.ᲈᛵᲇᛶ + ", v3 = " + this.ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final float ᛶᛴᛵᲁ(int i) {
        if (i == 0) {
            return this.ᛶᛴᛵᲁ;
        }
        if (i == 1) {
            return this.ᲈᛵᲇᛶ;
        }
        if (i != 2) {
            return 0.0f;
        }
        return this.ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final void ᛸᛲᛵᲁ() {
        this.ᛶᛴᛵᲁ = 0.0f;
        this.ᲈᛵᲇᛶ = 0.0f;
        this.ᲇᛲᛲᛳ = 0.0f;
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final ᛴᛸᲁᛴ ᲇᛲᛲᛳ() {
        return new ᛵᛴᛶᲇ(0.0f, 0.0f, 0.0f);
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final void ᲇᛸᛵᛶ(int i, float f) {
        if (i == 0) {
            this.ᛶᛴᛵᲁ = f;
        } else if (i == 1) {
            this.ᲈᛵᲇᛶ = f;
        } else {
            if (i != 2) {
                return;
            }
            this.ᲇᛲᛲᛳ = f;
        }
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final int ᲈᛵᲇᛶ() {
        return 3;
    }
}

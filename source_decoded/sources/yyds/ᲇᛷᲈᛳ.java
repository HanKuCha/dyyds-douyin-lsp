package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛷᲈᛳ extends ᛴᛸᲁᛴ {
    public float ᛶᛴᛵᲁ;
    public float ᲈᛵᲇᛶ;

    public ᲇᛷᲈᛳ(float f, float f2) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᲇᛷᲈᛳ)) {
            return false;
        }
        ᲇᛷᲈᛳ r3 = (ᲇᛷᲈᛳ) obj;
        return r3.ᛶᛴᛵᲁ == this.ᛶᛴᛵᲁ && r3.ᲈᛵᲇᛶ == this.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲈᛵᲇᛶ) + (Float.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.ᛶᛴᛵᲁ + ", v2 = " + this.ᲈᛵᲇᛶ;
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final float ᛶᛴᛵᲁ(int i) {
        if (i == 0) {
            return this.ᛶᛴᛵᲁ;
        }
        if (i != 1) {
            return 0.0f;
        }
        return this.ᲈᛵᲇᛶ;
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final void ᛸᛲᛵᲁ() {
        this.ᛶᛴᛵᲁ = 0.0f;
        this.ᲈᛵᲇᛶ = 0.0f;
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final ᛴᛸᲁᛴ ᲇᛲᛲᛳ() {
        return new ᲇᛷᲈᛳ(0.0f, 0.0f);
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final void ᲇᛸᛵᛶ(int i, float f) {
        if (i == 0) {
            this.ᛶᛴᛵᲁ = f;
        } else {
            if (i != 1) {
                return;
            }
            this.ᲈᛵᲇᛶ = f;
        }
    }

    @Override // yyds.ᛴᛸᲁᛴ
    public final int ᲈᛵᲇᛶ() {
        return 2;
    }
}

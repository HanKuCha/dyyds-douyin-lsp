package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᛲᲀ {
    public float ᛶᛴᛵᲁ = 0.0f;
    public float ᲈᛵᲇᛶ = 0.0f;
    public float ᲇᛲᛲᛳ = 0.0f;
    public float ᛸᛲᛵᲁ = 0.0f;

    public final String toString() {
        return "MutableRect(" + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(this.ᛶᛴᛵᲁ) + ", " + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(this.ᲈᛵᲇᛶ) + ", " + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(this.ᲇᛲᛲᛳ) + ", " + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(this.ᛸᛲᛵᲁ) + ')';
    }

    public final void ᛶᛴᛵᲁ(float f, float f2, float f3, float f4) {
        this.ᛶᛴᛵᲁ = Math.max(f, this.ᛶᛴᛵᲁ);
        this.ᲈᛵᲇᛶ = Math.max(f2, this.ᲈᛵᲇᛶ);
        this.ᲇᛲᛲᛳ = Math.min(f3, this.ᲇᛲᛲᛳ);
        this.ᛸᛲᛵᲁ = Math.min(f4, this.ᛸᛲᛵᲁ);
    }

    public final void ᲇᛲᛲᛳ(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        this.ᛶᛴᛵᲁ += fIntBitsToFloat;
        this.ᲈᛵᲇᛶ += fIntBitsToFloat2;
        this.ᲇᛲᛲᛳ += fIntBitsToFloat;
        this.ᛸᛲᛵᲁ += fIntBitsToFloat2;
    }

    public final boolean ᲈᛵᲇᛶ() {
        return (this.ᛶᛴᛵᲁ >= this.ᲇᛲᛲᛳ) | (this.ᲈᛵᲇᛶ >= this.ᛸᛲᛵᲁ);
    }
}

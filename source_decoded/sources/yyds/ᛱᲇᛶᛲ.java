package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲇᛶᛲ implements ᛵᲇᛳᲀ {
    public long ᛲᛴᲁᛷ;
    public int ᛴᛱᛲᛵ;
    public boolean ᛵᛷᛶ;
    public byte ᛵᲇᛴᲇ;
    public long ᛶᛲᲁᲀ;
    public float ᛷᲈᛸᲀ;
    public long ᛸᛳᛶᲁ;
    public ᛱᲈᛳᛲ ᛸᛴᲈᛳ;
    public float ᲀᛵᛵᲁ;
    public float ᲁᛱᲇᛳ;
    public ᛵᲇᛳᲀ ᲁᛵᲀᛵ;
    public long ᲁᲈᛳᛸ;
    public ᛸᛴᲇᲈ ᲇᲈᛱᛵ;
    public ᲀᲈᲈᲁ ᲈᛶᛱᛳ;
    public float ᛲᛲᛸᲈ = 1.0f;
    public float ᲁᲈᲁᛶ = 1.0f;
    public float ᛸᛳᛱᛷ = 1.0f;

    public ᛱᲇᛶᛲ() {
        long j = ᛵᛱᛳᛵ.ᛶᛴᛵᲁ;
        this.ᲁᲈᛳᛸ = j;
        this.ᛶᛲᲁᲀ = j;
        this.ᲁᛱᲇᛳ = 8.0f;
        this.ᛲᛴᲁᛷ = ᛲᛵᛳᛸ.ᲈᛵᲇᛶ;
        this.ᲇᲈᛱᛵ = ᲁᛲᲇᛳ.ᛲᛲᛸᲈ;
        this.ᛸᛳᛶᲁ = 9205357640488583168L;
        this.ᲁᛵᲀᛵ = new ᛷᛲᛴᲇ(1.0f, 1.0f);
        this.ᲈᛶᛱᛳ = ᲀᲈᲈᲁ.ᛴᛱᛲᛵ;
        this.ᛵᲇᛴᲇ = (byte) 3;
    }

    public final void ᛲᛲᛸᲈ(long j) {
        if (ᛲᛵᛳᛸ.ᛶᛴᛵᲁ(this.ᛲᛴᲁᛷ, j)) {
            return;
        }
        this.ᛴᛱᛲᛵ |= 4096;
        this.ᛲᛴᲁᛷ = j;
    }

    public final void ᛴᛱᛲᛵ(float f) {
        if (this.ᲁᲈᲁᛶ == f) {
            return;
        }
        this.ᛴᛱᛲᛵ |= 2;
        this.ᲁᲈᲁᛶ = f;
    }

    public final void ᛶᛴᛵᲁ() {
        ᲇᛸᛵᛶ(1.0f);
        ᛴᛱᛲᛵ(1.0f);
        ᲇᛲᛲᛳ(1.0f);
        ᛸᛳᛱᛷ(0.0f);
        if (this.ᛷᲈᛸᲀ != 0.0f) {
            this.ᛴᛱᛲᛵ |= 32;
            this.ᛷᲈᛸᲀ = 0.0f;
        }
        long j = ᛵᛱᛳᛵ.ᛶᛴᛵᲁ;
        long j2 = this.ᲁᲈᛳᛸ;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        if (!ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(j2, j)) {
            this.ᛴᛱᛲᛵ |= 64;
            this.ᲁᲈᛳᛸ = j;
        }
        if (!ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᛶᛲᲁᲀ, j)) {
            this.ᛴᛱᛲᛵ |= 128;
            this.ᛶᛲᲁᲀ = j;
        }
        if (this.ᲁᛱᲇᛳ != 8.0f) {
            this.ᛴᛱᛲᛵ |= 2048;
            this.ᲁᛱᲇᛳ = 8.0f;
        }
        ᛲᛲᛸᲈ(ᛲᛵᛳᛸ.ᲈᛵᲇᛶ);
        ᛴᲈᲇᛴ r0 = ᲁᛲᲇᛳ.ᛲᛲᛸᲈ;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᲈᛱᛵ, r0)) {
            this.ᛴᛱᛲᛵ |= 8192;
            this.ᲇᲈᛱᛵ = r0;
        }
        if (this.ᛵᛷᛶ) {
            this.ᛴᛱᛲᛵ |= 16384;
            this.ᛵᛷᛶ = false;
        }
        if (this.ᛵᲇᛴᲇ != 3) {
            this.ᛴᛱᛲᛵ |= 524288;
            this.ᛵᲇᛴᲇ = (byte) 3;
        }
        this.ᛸᛳᛶᲁ = 9205357640488583168L;
        this.ᛸᛴᲈᛳ = null;
        this.ᛴᛱᛲᛵ = 0;
    }

    public final void ᛸᛳᛱᛷ(float f) {
        if (this.ᲀᛵᛵᲁ == f) {
            return;
        }
        this.ᛴᛱᛲᛵ |= 16;
        this.ᲀᛵᛵᲁ = f;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        return this.ᲁᛵᲀᛵ.ᲀᛵᛵᲁ();
    }

    public final void ᲇᛲᛲᛳ(float f) {
        if (this.ᛸᛳᛱᛷ == f) {
            return;
        }
        this.ᛴᛱᛲᛵ |= 4;
        this.ᛸᛳᛱᛷ = f;
    }

    public final void ᲇᛸᛵᛶ(float f) {
        if (this.ᛲᛲᛸᲈ == f) {
            return;
        }
        this.ᛴᛱᛲᛵ |= 1;
        this.ᛲᛲᛸᲈ = f;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        return this.ᲁᛵᲀᛵ.ᲈᛵᲇᛶ();
    }
}

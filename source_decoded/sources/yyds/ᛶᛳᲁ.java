package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛳᲁ {
    public ᛶᛳᲁ ᛲᛲᛸᲈ;
    public ᛶᛳᲁ ᛴᛱᛲᛵ;
    public final byte[] ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public final boolean ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public ᛶᛳᲁ() {
        this.ᛶᛴᛵᲁ = new byte[8192];
        this.ᲇᛸᛵᛶ = true;
        this.ᛸᛲᛵᲁ = false;
    }

    public final ᛶᛳᲁ ᛶᛴᛵᲁ() {
        ᛶᛳᲁ r0 = this.ᛴᛱᛲᛵ;
        ᛶᛳᲁ r2 = r0 != this ? r0 : null;
        ᛶᛳᲁ r3 = this.ᛲᛲᛸᲈ;
        r3.ᛴᛱᛲᛵ = r0;
        this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ = r3;
        this.ᛴᛱᛲᛵ = null;
        this.ᛲᛲᛸᲈ = null;
        return r2;
    }

    public final void ᛸᛲᛵᲁ(ᛶᛳᲁ r8, int i) {
        if (!r8.ᲇᛸᛵᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("only owner can write");
            return;
        }
        int i2 = r8.ᲇᛲᛲᛳ;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (r8.ᛸᛲᛵᲁ) {
                ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                return;
            }
            int i4 = r8.ᲈᛵᲇᛶ;
            if (i3 - i4 > 8192) {
                ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                return;
            }
            byte[] bArr = r8.ᛶᛴᛵᲁ;
            ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr, bArr, 0, i4, i2, 2);
            i2 = r8.ᲇᛲᛲᛳ - r8.ᲈᛵᲇᛶ;
            r8.ᲇᛲᛲᛳ = i2;
            r8.ᲈᛵᲇᛶ = 0;
        }
        byte[] bArr2 = r8.ᛶᛴᛵᲁ;
        int i5 = this.ᲈᛵᲇᛶ;
        ᲁᲇᲁᲈ.ᲇᛱᲈᛵ(this.ᛶᛴᛵᲁ, bArr2, i2, i5, i5 + i);
        r8.ᲇᛲᛲᛳ += i;
        this.ᲈᛵᲇᛶ += i;
    }

    public final ᛶᛳᲁ ᲇᛲᛲᛳ() {
        this.ᛸᛲᛵᲁ = true;
        return new ᛶᛳᲁ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ, true);
    }

    public final void ᲈᛵᲇᛶ(ᛶᛳᲁ r2) {
        r2.ᛲᛲᛸᲈ = this;
        r2.ᛴᛱᛲᛵ = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ = r2;
        this.ᛴᛱᛲᛵ = r2;
    }

    public ᛶᛳᲁ(byte[] bArr, int i, int i2, boolean z) {
        this.ᛶᛴᛵᲁ = bArr;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = i2;
        this.ᛸᛲᛵᲁ = z;
        this.ᲇᛸᛵᛶ = false;
    }
}

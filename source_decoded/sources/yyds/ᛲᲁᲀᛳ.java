package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᲀᛳ {
    public final ᛶᲀᛸᛱ ᛶᛴᛵᲁ;
    public byte ᲈᛵᲇᛶ = 0;
    public int ᲇᛲᛲᛳ = -1;
    public int ᛸᛲᛵᲁ = -1;

    public ᛲᲁᲀᛳ(ᛶᲀᛸᛱ r2) {
        this.ᛶᛴᛵᲁ = r2;
    }

    public final void ᛶᛴᛵᲁ() {
        byte b = this.ᲈᛵᲇᛶ;
        if (b == 0) {
            return;
        }
        ᛶᲀᛸᛱ r2 = this.ᛶᛴᛵᲁ;
        if (b == 1) {
            r2.ᛸᛴᲈᛳ(this.ᲇᛲᛲᛳ, this.ᛸᛲᛵᲁ);
        } else if (b == 2) {
            r2.ᲈᛴᛱᲇ(this.ᲇᛲᛲᛳ, this.ᛸᛲᛵᲁ);
        } else if (b == 3) {
            ((ᲈᛵᛶᛴ) r2.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(this.ᲇᛲᛲᛳ, this.ᛸᛲᛵᲁ);
        }
        this.ᲈᛵᲇᛶ = (byte) 0;
    }

    public final void ᲇᛲᛲᛳ(int i, int i2) {
        ᛶᛴᛵᲁ();
        ((ᲈᛵᛶᛴ) this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(i, i2);
    }

    public final void ᲈᛵᲇᛶ(int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (this.ᲈᛵᲇᛶ == 3 && i <= (i4 = this.ᛸᛲᛵᲁ + (i3 = this.ᲇᛲᛲᛳ)) && (i5 = i + i2) >= i3) {
            this.ᲇᛲᛲᛳ = Math.min(i, i3);
            this.ᛸᛲᛵᲁ = Math.max(i4, i5) - this.ᲇᛲᛲᛳ;
        } else {
            ᛶᛴᛵᲁ();
            this.ᲇᛲᛲᛳ = i;
            this.ᛸᛲᛵᲁ = i2;
            this.ᲈᛵᲇᛶ = (byte) 3;
        }
    }
}

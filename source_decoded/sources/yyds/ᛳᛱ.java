package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᛱ {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public long ᲁᲈᲁᛶ = 0;
    public long ᛸᛳᛱᛷ = ᛷᛵᛸᲇ.ᛶᛴᛵᲁ;
    public long ᲀᛵᛵᲁ = 0;

    public abstract Object ᛲᛲᛸᲈ();

    public final void ᛳᛱᲈᛳ(long j) {
        if (ᛴᲁᛸᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, j)) {
            return;
        }
        this.ᛸᛳᛱᛷ = j;
        ᛴᛸᲁᛷ();
    }

    public final void ᛴᛸᲁᛷ() {
        this.ᛴᛱᛲᛵ = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (this.ᲁᲈᲁᛶ >> 32), ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(this.ᛸᛳᛱᛷ), ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(this.ᛸᛳᛱᛷ));
        int i = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (this.ᲁᲈᲁᛶ & 4294967295L), ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(this.ᛸᛳᛱᛷ), ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(this.ᛸᛳᛱᛷ));
        this.ᛲᛲᛸᲈ = i;
        int i2 = this.ᛴᛱᛲᛵ;
        long j = this.ᲁᲈᲁᛶ;
        this.ᲀᛵᛵᲁ = (((long) ((i2 - ((int) (j >> 32))) / 2)) << 32) | (((long) ((i - ((int) (j & 4294967295L))) / 2)) & 4294967295L);
    }

    public abstract void ᛶᛱᛸᛲ(long j, float f, ᲀᛸᲁᛱ r4);

    public int ᛶᛵ() {
        return (int) (this.ᲁᲈᲁᛶ >> 32);
    }

    public final void ᛸᛲᲁᲀ(long j) {
        if (ᛸᲇᛵᛶ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, j)) {
            return;
        }
        this.ᲁᲈᲁᛶ = j;
        ᛴᛸᲁᛷ();
    }

    public int ᲇᛱᲈᛵ() {
        return (int) (this.ᲁᲈᲁᛶ & 4294967295L);
    }
}

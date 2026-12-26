package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᛳᲇᛲ {
    public ᛶᛳᛶᛳ ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public boolean ᲇᛲᛲᛳ;
    public long ᲈᛵᲇᛶ;

    public ᛷᛳᲇᛲ(long j, ᛶᛳᛶᛳ r10) {
        int i;
        int iNumberOfTrailingZeros;
        this.ᛶᛴᛵᲁ = r10;
        this.ᲈᛵᲇᛶ = j;
        ᛳᛵᲀᛸ r11 = ᛲᲁᲈᲇ.ᛶᛴᛵᲁ;
        if (j != 0) {
            ᛶᛳᛶᛳ r12 = ᛸᛲᛵᲁ();
            long j2 = r12.ᲁᲈᲁᛶ;
            long[] jArr = r12.ᛸᛳᛱᛷ;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = r12.ᛲᛲᛸᲈ;
                if (j3 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = r12.ᛴᛱᛲᛵ;
                    if (j4 != 0) {
                        j2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = ((long) iNumberOfTrailingZeros) + j2;
            }
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                i = ᛲᲁᲈᲇ.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ(j);
            }
        } else {
            i = -1;
        }
        this.ᛸᛲᛵᲁ = i;
    }

    public static void ᛵᛷᛶ(ᛷᛳᲇᛲ r1) {
        ᛲᲁᲈᲇ.ᲈᛵᲇᛶ.ᛶᛱᛳᛸ(r1);
    }

    public long ᛲᛲᛸᲈ() {
        return this.ᲈᛵᲇᛶ;
    }

    public final void ᛲᛴᲁᛷ() {
        int i = this.ᛸᛲᛵᲁ;
        if (i >= 0) {
            ᛲᲁᲈᲇ.ᲈᛶᛱᛳ(i);
            this.ᛸᛲᛵᲁ = -1;
        }
    }

    public boolean ᛴᛱᛲᛵ() {
        return false;
    }

    public abstract ᛷᛳᲇᛲ ᛵᲇᛴᲇ(ᲀᛸᲁᛱ r1);

    public void ᛶᛲᲁᲀ() {
    }

    public final void ᛶᛴᛵᲁ() {
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            ᲈᛵᲇᛶ();
            ᲇᲈᛱᛵ();
        }
    }

    public void ᛷᲈᛸᲀ() {
        ᛲᲈᛴᛵ.ᛳᲈᲁᛲ();
        throw null;
    }

    public ᛶᛳᛶᛳ ᛸᛲᛵᲁ() {
        return this.ᛶᛴᛵᲁ;
    }

    public ᲀᛸᲁᛱ ᛸᛳᛱᛷ() {
        return null;
    }

    public void ᛸᛳᛶᲁ(ᛶᛳᛶᛳ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final ᛷᛳᲇᛲ ᲀᛵᛵᲁ() {
        ᲁᛴᛱᛵ r0 = ᛲᲁᲈᲇ.ᲈᛵᲇᛶ;
        ᛷᛳᲇᛲ r1 = (ᛷᛳᲇᛲ) r0.ᛲᛴᲁᛷ();
        r0.ᛶᛱᛳᛸ(this);
        return r1;
    }

    public void ᲁᛱᲇᛳ(ᛵᛶᛷᲀ r1) {
        ᛳᛵᲀᛸ r0 = ᛲᲁᲈᲇ.ᛶᛴᛵᲁ;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    public void ᲁᛵᲀᛵ(long j) {
        this.ᲈᛵᲇᛶ = j;
    }

    public void ᲁᲈᛳᛸ() {
        ᛲᲈᛴᛵ.ᛳᲈᲁᛲ();
        throw null;
    }

    public int ᲁᲈᲁᛶ() {
        return 0;
    }

    public abstract void ᲇᛲᛲᛳ();

    public abstract ᲀᛸᲁᛱ ᲇᛸᛵᛶ();

    public void ᲇᲈᛱᛵ() {
        ᛲᛴᲁᛷ();
    }

    public void ᲈᛵᲇᛶ() {
        ᛲᲁᲈᲇ.ᛸᛲᛵᲁ = ᛲᲁᲈᲇ.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(ᛲᛲᛸᲈ());
    }

    public void ᲈᛶᛱᛳ(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }
}

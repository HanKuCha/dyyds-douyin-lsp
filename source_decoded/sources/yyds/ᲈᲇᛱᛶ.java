package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲇᛱᛶ {
    public boolean ᛲᛲᛸᲈ;
    public ᲀᲈᲈᲁ ᛲᛴᲁᛷ;
    public int ᛴᛱᛲᛵ;
    public long ᛵᛷᛶ;
    public ᛲᛵᛳᛲ ᛶᛲᲁᲀ;
    public String ᛶᛴᛵᲁ;
    public boolean ᛷᲈᛸᲀ;
    public boolean ᛸᛲᛵᲁ;
    public ᛶᛷᛶᲁ ᛸᛳᛱᛷ;
    public ᛱᲁᛲᛱ ᲀᛵᛵᲁ;
    public ᛴᛶᛳᲈ ᲁᛱᲇᛳ;
    public ᲈᲁᛶ ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public ᛵᛶᲀᛶ ᲈᛵᲇᛶ;
    public long ᲁᲈᲁᛶ = ᛸᛷᛵᛳ.ᛶᛴᛵᲁ;
    public long ᲁᲈᛳᛸ = 0;
    public long ᲇᲈᛱᛵ = ᛴᛸᛶᛶ.ᛲᛲᛸᲈ(0, 0, 0, 0);

    /* JADX WARN: Multi-variable type inference failed */
    public ᲈᲇᛱᛶ(String str, ᛵᛶᲀᛶ r2, ᲈᲁᛶ r3, int i, boolean z, int i2, int i3) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = i;
        this.ᲇᛸᛵᛶ = z;
        this.ᛴᛱᛲᛵ = i2;
        this.ᛲᛲᛸᲈ = i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.ᲀᛵᛵᲁ != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) ᛸᛷᛵᛳ.ᲈᛵᲇᛶ(this.ᲁᲈᲁᛶ));
        sb.append(", history=");
        sb.append(this.ᛵᛷᛶ);
        sb.append(", constraints=$)");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    public final boolean ᛶᛴᛵᲁ(long j, ᲀᲈᲈᲁ r23) {
        long j2;
        ᛴᛶᛳᲈ r15;
        ᛴᛶᛳᲈ r12;
        int iRound;
        this.ᛵᛷᛶ = (this.ᛵᛷᛶ << 2) | 3;
        boolean z = false;
        boolean z2 = true;
        if (this.ᛲᛲᛸᲈ > 1) {
            ᛲᛵᛳᛲ r2 = ᛳᛴᛱᛸ.ᲁᲈᲁᛶ(this.ᛶᛲᲁᲀ, r23, this.ᲈᛵᲇᛶ, this.ᛸᛳᛱᛷ, this.ᲇᛲᛲᛳ);
            this.ᛶᛲᲁᲀ = r2;
            boolean z3 = this.ᛲᛲᛸᲈ;
            ᛷᛲᛴᲇ r11 = r2.ᲇᛲᛲᛳ;
            ᛵᛶᲀᛶ r8 = r2.ᲇᛸᛵᛶ;
            float f = r2.ᛲᛲᛸᲈ;
            float f2 = r2.ᛴᛱᛲᛵ;
            if (Float.isNaN(f) || Float.isNaN(f2)) {
                float f3 = ᲈᛳᛷᛷ.ᲈᛵᲇᛶ(ᛶᲁᲈᲇ.ᛶᛴᛵᲁ, r8, ᛴᛸᛶᛶ.ᲈᛵᲇᛶ(0, 0, 15), r11, r2.ᛸᛲᛵᲁ, 1).ᲈᛵᲇᛶ();
                f2 = ᲈᛳᛷᛷ.ᲈᛵᲇᛶ(ᛶᲁᲈᲇ.ᲈᛵᲇᛶ, r8, ᛴᛸᛶᛶ.ᲈᛵᲇᛶ(0, 0, 15), r11, r2.ᛸᛲᛵᲁ, 2).ᲈᛵᲇᛶ() - f3;
                r2.ᛲᛲᛸᲈ = f3;
                r2.ᛴᛱᛲᛵ = f2;
                f = f3;
            }
            if (!z3) {
                iRound = Math.round((f2 * ((z3 ? 1 : 0) - 1)) + f);
                if (iRound < 0) {
                    iRound = 0;
                }
                int i = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
                if (iRound > i) {
                    iRound = i;
                }
            } else {
                iRound = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j);
            }
            j2 = ᛴᛸᛶᛶ.ᛶᛴᛵᲁ(ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j), ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j), iRound, ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j));
        } else {
            j2 = j;
        }
        ᛱᲁᛲᛱ r3 = this.ᲀᛵᛵᲁ;
        if (r3 != null && (r12 = this.ᲁᛱᲇᛳ) != null && !r12.ᛶᛴᛵᲁ() && r23 == this.ᛲᛴᲁᛷ && (ᛴᲁᛸᛵ.ᛶᛴᛵᲁ(j2, this.ᲇᲈᛱᛵ) || (ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j2) == ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(this.ᲇᲈᛱᛵ) && ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j2) == ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(this.ᲇᲈᛱᛵ) && ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j2) >= r3.ᲈᛵᲇᛶ() && !r3.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ))) {
            if (!ᛴᲁᛸᛵ.ᛶᛴᛵᲁ(j2, this.ᲇᲈᛱᛵ)) {
                ᛱᲁᛲᛱ r1 = this.ᲀᛵᛵᲁ;
                long j3 = ᛴᛸᛶᛶ.ᛸᛲᛵᲁ(j2, (((long) ᲁᛱᛶᛷ.ᲇᛸᛵᛶ(Math.min(r1.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ(), r1.ᲇᛲᛲᛳ()))) << 32) | (((long) ᲁᛱᛶᛷ.ᲇᛸᛵᛶ(r1.ᲈᛵᲇᛶ())) & 4294967295L));
                this.ᲁᲈᛳᛸ = j3;
                if (this.ᛸᛲᛵᲁ == 3 || (((int) (j3 >> 32)) >= r1.ᲇᛲᛲᛳ() && ((int) (j3 & 4294967295L)) >= r1.ᲈᛵᲇᛶ())) {
                    z2 = false;
                }
                this.ᛷᲈᛸᲀ = z2;
                this.ᲇᲈᛱᛵ = j2;
            }
            return false;
        }
        ᛴᛶᛳᲈ r4 = this.ᲁᛱᲇᛳ;
        if (r4 == null || r23 != this.ᛲᛴᲁᛷ || r4.ᛶᛴᛵᲁ()) {
            this.ᛲᛴᲁᛷ = r23;
            String str = this.ᛶᛴᛵᲁ;
            ᛵᛶᲀᛶ r16 = ᛷᛴᛱᲀ.ᛳᲈᲁᛲ(this.ᲈᛵᲇᛶ, r23);
            ᛶᛷᛶᲁ r5 = this.ᛸᛳᛱᛷ;
            ᲈᲁᛶ r6 = this.ᲇᛲᛲᛳ;
            ᛶᛳᛲᲇ r17 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
            r15 = new ᛴᛶᛳᲈ(str, r16, r17, r17, r6, r5);
        } else {
            r15 = r4;
        }
        this.ᲁᛱᲇᛳ = r15;
        long j4 = ᲁᛲᲇᛳ.ᛲᛲᛸᲈ(j2, this.ᲇᛸᛵᛶ, this.ᛸᛲᛵᲁ ? 1 : 0, r15.ᛸᛳᛱᛷ.ᲇᛲᛲᛳ());
        boolean z4 = this.ᲇᛸᛵᛶ;
        boolean z5 = this.ᛸᛲᛵᲁ;
        int i2 = this.ᛴᛱᛲᛵ;
        ᛱᲁᛲᛱ r14 = new ᛱᲁᛲᛱ(r15, ((z4 || !(z5 == 2 || z5 == 4 || z5 == 5)) && i2 >= 1) ? i2 : 1, z5 ? 1 : 0, j4);
        this.ᲇᲈᛱᛵ = j2;
        long j5 = ᛴᛸᛶᛶ.ᛸᛲᛵᲁ(j2, (((long) ᲁᛱᛶᛷ.ᲇᛸᛵᛶ(r14.ᲇᛲᛲᛳ())) << 32) | (((long) ᲁᛱᛶᛷ.ᲇᛸᛵᛶ(r14.ᲈᛵᲇᛶ())) & 4294967295L));
        this.ᲁᲈᛳᛸ = j5;
        if (this.ᛸᛲᛵᲁ != 3 && (((int) (j5 >> 32)) < r14.ᲇᛲᛲᛳ() || ((int) (j5 & 4294967295L)) < r14.ᲈᛵᲇᛶ())) {
            z = true;
        }
        this.ᛷᲈᛸᲀ = z;
        this.ᲀᛵᛵᲁ = r14;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᲇᛲᛲᛳ(String str, ᛵᛶᲀᛶ r2, ᲈᲁᛶ r3, int i, boolean z, int i2, int i3) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = i;
        this.ᲇᛸᛵᛶ = z;
        this.ᛴᛱᛲᛵ = i2;
        this.ᛲᛲᛸᲈ = i3;
        this.ᛵᛷᛶ = (this.ᛵᛷᛶ << 2) | 2;
        this.ᲀᛵᛵᲁ = null;
        this.ᲁᛱᲇᛳ = null;
        this.ᛲᛴᲁᛷ = null;
        this.ᲇᲈᛱᛵ = ᛴᛸᛶᛶ.ᛲᛲᛸᲈ(0, 0, 0, 0);
        this.ᲁᲈᛳᛸ = 0L;
        this.ᛷᲈᛸᲀ = false;
    }

    public final void ᲈᛵᲇᛶ(ᛶᛷᛶᲁ r6) {
        long j;
        ᛶᛷᛶᲁ r0 = this.ᛸᛳᛱᛷ;
        if (r6 != null) {
            int i = ᛸᛷᛵᛳ.ᲈᛵᲇᛶ;
            j = ᛸᛷᛵᛳ.ᛶᛴᛵᲁ(r6.ᲈᛵᲇᛶ(), r6.ᲀᛵᛵᲁ());
        } else {
            j = ᛸᛷᛵᛳ.ᛶᛴᛵᲁ;
        }
        if (r0 == null) {
            this.ᛸᛳᛱᛷ = r6;
            this.ᲁᲈᲁᛶ = j;
            return;
        }
        if (r6 == null || this.ᲁᲈᲁᛶ != j) {
            this.ᛸᛳᛱᛷ = r6;
            this.ᲁᲈᲁᛶ = j;
            this.ᛵᛷᛶ = (this.ᛵᛷᛶ << 2) | 1;
            this.ᲀᛵᛵᲁ = null;
            this.ᲁᛱᲇᛳ = null;
            this.ᛲᛴᲁᛷ = null;
            this.ᲇᲈᛱᛵ = ᛴᛸᛶᛶ.ᛲᛲᛸᲈ(0, 0, 0, 0);
            this.ᲁᲈᛳᛸ = 0L;
            this.ᛷᲈᛸᲀ = false;
        }
    }
}

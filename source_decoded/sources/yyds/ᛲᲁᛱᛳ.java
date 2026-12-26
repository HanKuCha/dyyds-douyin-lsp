package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᛱᛳ implements ᲇᲁᛴᛷ {
    public final ᲁᛶᛵᲀ ᛴᛱᛲᛵ;

    public ᛲᲁᛱᛳ(ᲁᛶᛵᲀ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final boolean ᛱᛸᛷᛸ() {
        return this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ.ᛲᲈᛳᲀ().ᲁᛵᲀᛵ;
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final long ᛴᛱᛲᛵ(long j) {
        return this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ.ᛴᛱᛲᛵ(ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(j, ᛶᛴᛵᲁ()));
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final long ᛵᛱᛲᛴ(ᲇᲁᛴᛷ r1, long j) {
        return ᲈᛴᛱᲇ(r1, j);
    }

    public final long ᛶᛴᛵᲁ() {
        ᲁᛶᛵᲀ r0 = this.ᛴᛱᛲᛵ;
        ᲁᛶᛵᲀ r1 = ᛷᛴᛱᲀ.ᛸᛳᛶᲁ(r0);
        return ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(ᲈᛴᛱᲇ(r1.ᛸᛴᲈᛳ, 0L), r0.ᲁᛵᲀᛵ.ᲈᛴᛱᲇ(r1.ᲁᛵᲀᛵ, 0L));
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final ᲇᲁᛴᛷ ᛸᛳᛱᛷ() {
        ᲁᛶᛵᲀ r1;
        if (!ᛱᛸᛷᛸ()) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("LayoutCoordinate operations are only valid when isAttached is true");
        }
        ᛴᛶᛴᲀ r2 = ((ᛴᛶᛴᲀ) this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ.ᲁᛵᲀᛵ.ᛶᲈᛸ.ᛸᛳᛱᛷ).ᛵᲇᛴᲇ;
        if (r2 == null || (r1 = r2.ᲈᛷᛵᛱ()) == null) {
            return null;
        }
        return r1.ᛸᛴᲈᛳ;
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final long ᲀᲈᛳᲁ() {
        ᲁᛶᛵᲀ r6 = this.ᛴᛱᛲᛵ;
        return (((long) r6.ᛴᛱᛲᛵ) << 32) | (((long) r6.ᛲᛲᛸᲈ) & 4294967295L);
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final long ᲇᛲᛲᛳ(long j) {
        return this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ.ᲇᛲᛲᛳ(ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(0L, ᛶᛴᛵᲁ()));
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final ᲀᛸᛱᲇ ᲇᲈᛷᲈ(ᲇᲁᛴᛷ r1, boolean z) {
        return this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ.ᲇᲈᛷᲈ(r1, z);
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final long ᲈᛴᛱᲇ(ᲇᲁᛴᛷ r10, long j) {
        boolean z = r10 instanceof ᛲᲁᛱᛳ;
        ᲁᛶᛵᲀ r1 = this.ᛴᛱᛲᛵ;
        if (!z) {
            ᲁᛶᛵᲀ r0 = ᛷᛴᛱᲀ.ᛸᛳᛶᲁ(r1);
            ᛲᲁᛱᛳ r2 = r0.ᛸᛴᲈᛳ;
            ᛴᛶᛴᲀ r5 = r0.ᲁᛵᲀᛵ;
            long j2 = ᲈᛴᛱᲇ(r2, j);
            long j3 = r0.ᲈᛶᛱᛳ;
            long j4 = ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(j2, (((long) Float.floatToRawIntBits((int) (j3 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j3 & 4294967295L))) & 4294967295L));
            if (!r5.ᛲᲈᛳᲀ().ᲁᛵᲀᛵ) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("LayoutCoordinate operations are only valid when isAttached is true");
            }
            r5.ᛴᛲᲈᲇ();
            ᛴᛶᛴᲀ r9 = r5.ᛵᲇᛴᲇ;
            if (r9 != null) {
                r5 = r9;
            }
            return ᛳᛵᛸᛲ.ᛸᛲᛵᲁ(j4, r5.ᲈᛴᛱᲇ(r10, 0L));
        }
        ᲁᛶᛵᲀ r11 = ((ᛲᲁᛱᛳ) r10).ᛴᛱᛲᛵ;
        ᛴᛶᛴᲀ r12 = r11.ᲁᛵᲀᛵ;
        r12.ᛴᛲᲈᲇ();
        ᲁᛶᛵᲀ r13 = r1.ᲁᛵᲀᛵ.ᛲᛵᛱᛲ(r12).ᲈᛷᛵᛱ();
        if (r13 != null) {
            long j5 = ᛷᲀᲈᛶ.ᲈᛵᲇᛶ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(r11.ᛷᛵᲈᛱ(r13, false), ᲁᛱᛶᛷ.ᛱᛸᛷᛸ(j)), r1.ᛷᛵᲈᛱ(r13, false));
            return (((long) Float.floatToRawIntBits((int) (j5 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j5 & 4294967295L))) & 4294967295L);
        }
        ᲁᛶᛵᲀ r14 = ᛷᛴᛱᲀ.ᛸᛳᛶᲁ(r11);
        long j6 = ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(r11.ᛷᛵᲈᛱ(r14, false), r14.ᲈᛶᛱᛳ), ᲁᛱᛶᛷ.ᛱᛸᛷᛸ(j));
        ᲁᛶᛵᲀ r15 = ᛷᛴᛱᲀ.ᛸᛳᛶᲁ(r1);
        long j7 = ᛷᲀᲈᛶ.ᲈᛵᲇᛶ(j6, ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(r1.ᛷᛵᲈᛱ(r15, false), r15.ᲈᛶᛱᛳ));
        return r15.ᲁᛵᲀᛵ.ᛵᲇᛴᲇ.ᲈᛴᛱᲇ(r14.ᲁᛵᲀᛵ.ᛵᲇᛴᲇ, (((long) Float.floatToRawIntBits((int) (j7 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j7 & 4294967295L))) & 4294967295L));
    }
}

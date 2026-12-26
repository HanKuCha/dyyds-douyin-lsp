package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᲀᲇᲇ {
    public static final ᛴᲀᛶᛷ ᛶᛴᛵᲁ = ᲈᛵᲇᛶ(true);
    public static final ᛴᲀᛶᛷ ᲈᛵᲇᛶ = ᲈᛵᲇᛶ(false);
    public static final ᛴᲀᲀᛱ ᲇᛲᛲᛳ = ᛴᲀᲀᛱ.ᲇᛲᛲᛳ;

    public static final void ᛶᛴᛵᲁ(ᛶᲁᛵᛸ r6, ᛶᲁᲀᲁ r7, int i) {
        r7.ᲇᛳᛸᛱ(-211209833);
        int i2 = (r7.ᛴᛱᛲᛵ(r6) ? 4 : 2) | i;
        if (r7.ᛶᛵ(i2 & 1, (i2 & 3) != 2)) {
            int iHashCode = Long.hashCode(r7.ᛶᛷᛷᛶ);
            ᛶᲁᛵᛸ r1 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r7, r6);
            ᲁᲁᛶ r2 = r7.ᲁᲈᛳᛸ();
            ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
            ᛸᛴᲁᛱ r4 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
            r7.ᛷᲇᛲᛷ();
            if (r7.ᛸᛲᲁᲀ) {
                r7.ᛷᲈᛸᲀ(r4);
            } else {
                r7.ᛳᛵᲀᛶ();
            }
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(ᲇᛲᛲᛳ, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r7);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r2, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r7);
            ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r7, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r1, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r7);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r7);
            r7.ᲇᲈᛱᛵ(true);
        } else {
            r7.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r8 = r7.ᛸᛳᛶᲁ();
        if (r8 != null) {
            r8.ᛸᛲᛵᲁ = new ᲁᲈᛳᛸ(r6, i, (byte) 1);
        }
    }

    public static final void ᛸᛲᛵᲁ(ᛵᲈᛸᛶ r7, ᛳᛱ r8, ᛲᲈᲀᲇ r9, ᲀᲈᲈᲁ r10, int i, int i2, ᛳᛸᛷᛴ r13) {
        ᛳᛸᛷᛴ r11;
        Object obj = r9.ᛲᛲᛸᲈ();
        ᲁᲀᛵᛷ r12 = obj instanceof ᲁᲀᛵᛷ ? (ᲁᲀᛵᛷ) obj : null;
        ᛵᲈᛸᛶ.ᛸᛳᛱᛷ(r7, r8, ((r12 == null || (r11 = r12.ᲈᛶᛱᛳ) == null) ? r13 : r11).ᛶᛴᛵᲁ((((long) r8.ᛴᛱᛲᛵ) << 32) | (((long) r8.ᛲᛲᛸᲈ) & 4294967295L), (((long) i) << 32) | (((long) i2) & 4294967295L), r10));
    }

    public static final ᲁᛱᲈᛷ ᲇᛲᛲᛳ(ᛳᛸᛷᛴ r1, boolean z) {
        ᲁᛱᲈᛷ r0 = (ᲁᛱᲈᛷ) (z ? ᛶᛴᛵᲁ : ᲈᛵᲇᛶ).ᛲᛲᛸᲈ(r1);
        return r0 == null ? new ᛱᛴᛳᛱ(r1, z) : r0;
    }

    public static final ᛴᲀᛶᛷ ᲈᛵᲇᛶ(boolean z) {
        ᛴᲀᛶᛷ r0 = new ᛴᲀᛶᛷ(9);
        ᛳᛸᛷᛴ r1 = ᛶᲀᲇᛶ.ᛸᛳᛱᛷ;
        r0.ᲁᲈᛳᛸ(r1, new ᛱᛴᛳᛱ(r1, z));
        ᛳᛸᛷᛴ r2 = ᛶᲀᲇᛶ.ᲀᛵᛵᲁ;
        r0.ᲁᲈᛳᛸ(r2, new ᛱᛴᛳᛱ(r2, z));
        ᛳᛸᛷᛴ r3 = ᛶᲀᲇᛶ.ᛷᲈᛸᲀ;
        r0.ᲁᲈᛳᛸ(r3, new ᛱᛴᛳᛱ(r3, z));
        ᛳᛸᛷᛴ r4 = ᛶᲀᲇᛶ.ᲁᲈᛳᛸ;
        r0.ᲁᲈᛳᛸ(r4, new ᛱᛴᛳᛱ(r4, z));
        ᛳᛸᛷᛴ r5 = ᛶᲀᲇᛶ.ᛶᛲᲁᲀ;
        r0.ᲁᲈᛳᛸ(r5, new ᛱᛴᛳᛱ(r5, z));
        ᛳᛸᛷᛴ r6 = ᛶᲀᲇᛶ.ᲁᛱᲇᛳ;
        r0.ᲁᲈᛳᛸ(r6, new ᛱᛴᛳᛱ(r6, z));
        ᛳᛸᛷᛴ r7 = ᛶᲀᲇᛶ.ᛲᛴᲁᛷ;
        r0.ᲁᲈᛳᛸ(r7, new ᛱᛴᛳᛱ(r7, z));
        ᛳᛸᛷᛴ r8 = ᛶᲀᲇᛶ.ᲇᲈᛱᛵ;
        r0.ᲁᲈᛳᛸ(r8, new ᛱᛴᛳᛱ(r8, z));
        ᛳᛸᛷᛴ r9 = ᛶᲀᲇᛶ.ᛵᛷᛶ;
        r0.ᲁᲈᛳᛸ(r9, new ᛱᛴᛳᛱ(r9, z));
        return r0;
    }
}

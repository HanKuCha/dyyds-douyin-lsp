package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᲈᛸᛶ implements ᛵᲇᛳᲀ {
    public static void ᛲᛲᛸᲈ(ᛵᲈᛸᛶ r4, ᛳᛱ r5, int i, int i2) {
        r4.getClass();
        ᛴᛱᛲᛵ(r5);
        r5.ᛶᛱᛸᛲ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ((((long) i) << 32) | (((long) i2) & 4294967295L), r5.ᲀᛵᛵᲁ), 0.0f, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ᛴᛱᛲᛵ(ᛳᛱ r1) {
        if (r1 instanceof ᛸᛳᛳᛷ) {
            ((ᛸᛳᛳᛷ) r1).ᛷᲈᛸᲀ();
        }
    }

    public static void ᛶᛲᲁᲀ(ᛵᲈᛸᛶ r9, ᛳᛱ r10, int i, int i2) {
        int i3 = ᛷᛵᛸᲇ.ᲈᛵᲇᛶ;
        ᛵᛵᲁᲁ r0 = ᛵᛵᲁᲁ.ᲁᲈᲁᛶ;
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (r9.ᲇᛲᛲᛳ() == ᲀᲈᲈᲁ.ᛴᛱᛲᛵ || r9.ᲇᛸᛵᛶ() == 0) {
            ᛴᛱᛲᛵ(r10);
            r10.ᛶᛱᛸᛲ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(j, r10.ᲀᛵᛵᲁ), 0.0f, r0);
        } else {
            ᛴᛱᛲᛵ(r10);
            r10.ᛶᛱᛸᛲ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ((((long) ((r9.ᲇᛸᛵᛶ() - r10.ᛴᛱᛲᛵ) - ((int) (j >> 32)))) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), r10.ᲀᛵᛵᲁ), 0.0f, r0);
        }
    }

    public static void ᛷᲈᛸᲀ(ᛵᲈᛸᛶ r9, ᛳᛱ r10, int i, int i2) {
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (r9.ᲇᛲᛲᛳ() == ᲀᲈᲈᲁ.ᛴᛱᛲᛵ || r9.ᲇᛸᛵᛶ() == 0) {
            ᛴᛱᛲᛵ(r10);
            r10.ᛶᛱᛸᛲ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(j, r10.ᲀᛵᛵᲁ), 0.0f, null);
        } else {
            ᛴᛱᛲᛵ(r10);
            r10.ᛶᛱᛸᛲ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ((((long) ((r9.ᲇᛸᛵᛶ() - r10.ᛴᛱᛲᛵ) - ((int) (j >> 32)))) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), r10.ᲀᛵᛵᲁ), 0.0f, null);
        }
    }

    public static void ᛸᛳᛱᛷ(ᛵᲈᛸᛶ r2, ᛳᛱ r3, long j) {
        r2.getClass();
        ᛴᛱᛲᛵ(r3);
        r3.ᛶᛱᛸᛲ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ(j, r3.ᲀᛵᛵᲁ), 0.0f, null);
    }

    public static void ᲈᛶᛱᛳ(ᛵᲈᛸᛶ r4, ᛳᛱ r5, int i, int i2, ᲀᛸᲁᛱ r8, int i3) {
        if ((i3 & 8) != 0) {
            int i4 = ᛷᛵᛸᲇ.ᲈᛵᲇᛶ;
            r8 = ᛵᛵᲁᲁ.ᲁᲈᲁᛶ;
        }
        r4.getClass();
        ᛴᛱᛲᛵ(r5);
        r5.ᛶᛱᛸᛲ(ᛷᲀᲈᛶ.ᲇᛲᛲᛳ((((long) i) << 32) | (((long) i2) & 4294967295L), r5.ᲀᛵᛵᲁ), 0.0f, r8);
    }

    public float ᛶᛴᛵᲁ(ᛴᛲᛱᛷ r1) {
        return Float.NaN;
    }

    public abstract ᲀᲈᲈᲁ ᲇᛲᛲᛳ();

    public abstract int ᲇᛸᛵᛶ();
}

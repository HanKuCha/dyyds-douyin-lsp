package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public interface ᛵᲇᛳᲀ {
    default int ᛲᲀᛳᛶ(float f) {
        float f2 = ᲁᛵᲀᛵ(f);
        if (Float.isInfinite(f2)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(f2);
    }

    default float ᛲᲁᛷᛶ(float f) {
        return f / ᲈᛵᲇᛶ();
    }

    default long ᛳᲁᲇ(float f) {
        return ᲇᲈᛱᛵ(ᛲᲁᛷᛶ(f));
    }

    default long ᛵᛸᛵᛴ(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float f = ᲁᛵᲀᛵ(ᛶᛸᛵᛶ.ᲈᛶᛱᛳ(j));
        float f2 = ᲁᛵᲀᛵ(ᛶᛸᛵᛶ.ᛸᛳᛶᲁ(j));
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    default float ᛶᛱᛳᛸ(long j) {
        if (!ᛲᛴᲈᛶ.ᛶᛴᛵᲁ(ᛲᛲᛳᛸ.ᲈᛵᲇᛶ(j), 4294967296L)) {
            ᛷᛴᛸᲀ.ᲈᛵᲇᛶ("Only Sp can convert to Px");
        }
        float[] fArr = ᛵᲈᲀᛳ.ᛶᛴᛵᲁ;
        if (ᲀᛵᛵᲁ() < 1.03f) {
            return ᲀᛵᛵᲁ() * ᛲᛲᛳᛸ.ᲇᛲᛲᛳ(j);
        }
        ᲀᛷᛱᛵ r0 = ᛵᲈᲀᛳ.ᛶᛴᛵᲁ(ᲀᛵᛵᲁ());
        if (r0 != null) {
            return r0.ᲈᛵᲇᛶ(ᛲᛲᛳᛸ.ᲇᛲᛲᛳ(j));
        }
        return ᲀᛵᛵᲁ() * ᛲᛲᛳᛸ.ᲇᛲᛲᛳ(j);
    }

    default float ᛷᲀᛴᛱ(long j) {
        if (!ᛲᛴᲈᛶ.ᛶᛴᛵᲁ(ᛲᛲᛳᛸ.ᲈᛵᲇᛶ(j), 4294967296L)) {
            ᛷᛴᛸᲀ.ᲈᛵᲇᛶ("Only Sp can convert to Px");
        }
        return ᲁᛵᲀᛵ(ᛶᛱᛳᛸ(j));
    }

    default float ᛷᲀᛸᛶ(int i) {
        return i / ᲈᛵᲇᛶ();
    }

    default long ᛸᛳᛶᲁ(long j) {
        if (j != 9205357640488583168L) {
            return ᛱᛶᲀᲁ.ᲈᛵᲇᛶ(ᛲᲁᛷᛶ(Float.intBitsToFloat((int) (j >> 32))), ᛲᲁᛷᛶ(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    float ᲀᛵᛵᲁ();

    default float ᲁᛵᲀᛵ(float f) {
        return ᲈᛵᲇᛶ() * f;
    }

    default long ᲇᲈᛱᛵ(float f) {
        float[] fArr = ᛵᲈᲀᛳ.ᛶᛴᛵᲁ;
        if (ᲀᛵᛵᲁ() < 1.03f) {
            return ᛴᛸᛳᛶ.ᲁᛵᲀᛵ(4294967296L, f / ᲀᛵᛵᲁ());
        }
        ᲀᛷᛱᛵ r0 = ᛵᲈᲀᛳ.ᛶᛴᛵᲁ(ᲀᛵᛵᲁ());
        return ᛴᛸᛳᛶ.ᲁᛵᲀᛵ(4294967296L, r0 != null ? r0.ᛶᛴᛵᲁ(f) : f / ᲀᛵᛵᲁ());
    }

    float ᲈᛵᲇᛶ();
}

package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᲈᲈᛵ {
    public static final ᲈᛵᛷᛶ ᛲᛲᛸᲈ;
    public static final ᛳᛵᛶᲁ ᛴᛱᛲᛵ = new ᛳᛵᛶᲁ();

    static {
        Integer num = ᛲᛶᛵᛵ.ᛶᛴᛵᲁ;
        ᛲᛲᛸᲈ = (num == null || num.intValue() >= 34) ? new ᛲᲁᲁᛲ() : new ᛶᛷᛲᛲ();
    }

    public int ᛶᛴᛵᲁ(int i) {
        return ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(i);
    }

    public long ᛸᛲᛵᲁ() {
        return ᛲᛲᛸᲈ.ᛸᛲᛵᲁ();
    }

    public int ᲇᛲᛲᛳ(int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (i2 <= i) {
            ᛶᲀᲁᛲ.ᲁᲈᛳᛸ("Random range is empty: [", Integer.valueOf(i), ", ", Integer.valueOf(i2), ").");
            return 0;
        }
        int i6 = i2 - i;
        if (i6 > 0 || i6 == Integer.MIN_VALUE) {
            if (((-i6) & i6) == i6) {
                i5 = ᛶᛴᛵᲁ(31 - Integer.numberOfLeadingZeros(i6));
            } else {
                do {
                    i3 = ᲈᛵᲇᛶ() >>> 1;
                    i4 = i3 % i6;
                } while ((i6 - 1) + (i3 - i4) < 0);
                i5 = i4;
            }
            return i + i5;
        }
        while (true) {
            int i7 = ᲈᛵᲇᛶ();
            if (i <= i7 && i7 < i2) {
                return i7;
            }
        }
    }

    public long ᲇᛸᛵᛶ(long j, long j2) {
        long j3;
        long j4;
        long j5;
        int i;
        if (j2 <= j) {
            ᛶᲀᲁᛲ.ᲁᲈᛳᛸ("Random range is empty: [", Long.valueOf(j), ", ", Long.valueOf(j2), ").");
            return 0L;
        }
        long j6 = j2 - j;
        if (j6 > 0) {
            if (((-j6) & j6) == j6) {
                int i2 = (int) j6;
                int i3 = (int) (j6 >>> 32);
                if (i2 != 0) {
                    i = ᛶᛴᛵᲁ(31 - Integer.numberOfLeadingZeros(i2));
                } else if (i3 == 1) {
                    i = ᲈᛵᲇᛶ();
                } else {
                    j5 = (((long) ᲈᛵᲇᛶ()) & 4294967295L) + (((long) ᛶᛴᛵᲁ(31 - Integer.numberOfLeadingZeros(i3))) << 32);
                }
                j5 = ((long) i) & 4294967295L;
            } else {
                do {
                    j3 = ᛸᛲᛵᲁ() >>> 1;
                    j4 = j3 % j6;
                } while ((j6 - 1) + (j3 - j4) < 0);
                j5 = j4;
            }
            return j + j5;
        }
        while (true) {
            long j7 = ᛸᛲᛵᲁ();
            if (j <= j7 && j7 < j2) {
                return j7;
            }
        }
    }

    public int ᲈᛵᲇᛶ() {
        return ᛲᛲᛸᲈ.ᲈᛵᲇᛶ();
    }
}

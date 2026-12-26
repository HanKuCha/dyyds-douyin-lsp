package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛴᛸᛶᛶ {
    public static final long ᛲᛲᛸᲈ(int i, int i2, int i3, int i4) {
        int i5 = i4 == Integer.MAX_VALUE ? i3 : i4;
        int i6 = ᲇᛲᛲᛳ(i5);
        int i7 = i2 == Integer.MAX_VALUE ? i : i2;
        int i8 = ᲇᛲᛲᛳ(i7);
        if (i6 + i8 > 31) {
            ᛸᛳᛱᛷ(i7, i5);
        }
        int i9 = i2 + 1;
        int i10 = i4 + 1;
        int i11 = i8 - 13;
        return ((long) ((i11 >> 1) + (i11 & 1))) | (((long) i) << 2) | (((long) (i9 & (~(i9 >> 31)))) << 33) | (((long) i3) << (i8 + 2)) | (((long) (i10 & (~(i10 >> 31)))) << (i8 + 33));
    }

    public static final int ᛴᛱᛲᛵ(int i, long j) {
        int i2 = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j);
        int i3 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
        if (i < i2) {
            i = i2;
        }
        return i > i3 ? i3 : i;
    }

    public static final long ᛶᛴᛵᲁ(int i, int i2, int i3, int i4) {
        if (!((i2 >= i) & (i4 >= i3) & (i >= 0) & (i3 >= 0))) {
            ᛷᛴᛸᲀ.ᛶᛴᛵᲁ("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return ᛲᛲᛸᲈ(i, i2, i3, i4);
    }

    public static final long ᛸᛲᛵᲁ(long j, long j2) {
        int i = (int) (j2 >> 32);
        int i2 = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j);
        int i3 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
        if (i < i2) {
            i = i2;
        }
        if (i <= i3) {
            i3 = i;
        }
        int i4 = (int) (j2 & 4294967295L);
        int i5 = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j);
        int i6 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
        if (i4 < i5) {
            i4 = i5;
        }
        if (i4 <= i6) {
            i6 = i4;
        }
        return (((long) i3) << 32) | (((long) i6) & 4294967295L);
    }

    public static final void ᛸᛳᛱᛷ(int i, int i2) {
        throw new IllegalArgumentException("Can't represent a width of " + i + " and height of " + i2 + " in Constraints");
    }

    public static final Void ᲀᛵᛵᲁ(int i) {
        throw new IllegalArgumentException(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Can't represent a size of ", i, " in Constraints"));
    }

    public static final long ᲁᲈᲁᛶ(int i, int i2, long j) {
        int i3 = ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j) + i;
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
        if (i4 != Integer.MAX_VALUE && (i4 = i4 + i) < 0) {
            i4 = 0;
        }
        int i5 = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j) + i2;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
        return ᛶᛴᛵᲁ(i3, i4, i5, (i6 == Integer.MAX_VALUE || (i6 = i6 + i2) >= 0) ? i6 : 0);
    }

    public static final int ᲇᛲᛲᛳ(int i) {
        if (i < 8191) {
            return 13;
        }
        if (i < 32767) {
            return 15;
        }
        if (i < 65535) {
            return 16;
        }
        return i < 262143 ? 18 : 255;
    }

    public static final int ᲇᛸᛵᛶ(int i, long j) {
        int i2 = ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j);
        int i3 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
        if (i < i2) {
            i = i2;
        }
        return i > i3 ? i3 : i;
    }

    public static /* synthetic */ long ᲈᛵᲇᛶ(int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 8) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return ᛶᛴᛵᲁ(0, i, 0, i2);
    }
}

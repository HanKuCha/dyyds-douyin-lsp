package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲁᲀᲈ {
    public final int ᛶᛴᛵᲁ;
    public final Object[] ᲇᛲᛲᛳ;
    public final long[] ᲈᛵᲇᛶ;

    public ᛵᲁᲀᲈ(int i, long[] jArr, Object[] objArr) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = jArr;
        this.ᲇᛲᛲᛳ = objArr;
    }

    public final int ᛶᛴᛵᲁ(long j) {
        int i = this.ᛶᛴᛵᲁ - 1;
        if (i != -1) {
            long[] jArr = this.ᲈᛵᲇᛶ;
            int i2 = 0;
            if (i != 0) {
                while (i2 <= i) {
                    int i3 = (i2 + i) >>> 1;
                    long j2 = jArr[i3] - j;
                    if (j2 < 0) {
                        i2 = i3 + 1;
                    } else {
                        if (j2 <= 0) {
                            return i3;
                        }
                        i = i3 - 1;
                    }
                }
                return -(i2 + 1);
            }
            long j3 = jArr[0];
            if (j3 == j) {
                return 0;
            }
            if (j3 > j) {
                return -2;
            }
        }
        return -1;
    }

    public final ᛵᲁᲀᲈ ᲈᛵᲇᛶ(long j, Object obj) {
        long[] jArr;
        int i;
        Object[] objArr = this.ᲇᛲᛲᛳ;
        int i2 = 0;
        int i3 = 0;
        for (Object obj2 : objArr) {
            if (obj2 != null) {
                i3++;
            }
        }
        int i4 = i3 + 1;
        long[] jArr2 = new long[i4];
        Object[] objArr2 = new Object[i4];
        if (i4 > 1) {
            int i5 = 0;
            while (true) {
                jArr = this.ᲈᛵᲇᛶ;
                i = this.ᛶᛴᛵᲁ;
                if (i2 >= i4 || i5 >= i) {
                    break;
                }
                long j2 = jArr[i5];
                Object obj3 = objArr[i5];
                if (j2 > j) {
                    jArr2[i2] = j;
                    objArr2[i2] = obj;
                    i2++;
                    break;
                }
                if (obj3 != null) {
                    jArr2[i2] = j2;
                    objArr2[i2] = obj3;
                    i2++;
                }
                i5++;
            }
            if (i5 == i) {
                jArr2[i3] = j;
                objArr2[i3] = obj;
            } else {
                while (i2 < i4) {
                    long j3 = jArr[i5];
                    Object obj4 = objArr[i5];
                    if (obj4 != null) {
                        jArr2[i2] = j3;
                        objArr2[i2] = obj4;
                        i2++;
                    }
                    i5++;
                }
            }
        } else {
            jArr2[0] = j;
            objArr2[0] = obj;
        }
        return new ᛵᲁᲀᲈ(i4, jArr2, objArr2);
    }
}

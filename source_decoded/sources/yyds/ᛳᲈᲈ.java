package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲈᲈ {
    public int ᛸᛲᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public long[] ᛶᛴᛵᲁ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
    public long[] ᲈᛵᲇᛶ = ᛶᲀᲁᲁ.ᛶᛴᛵᲁ;

    public ᛳᲈᲈ(int i) {
        if (i >= 0) {
            ᲇᛲᛲᛳ(ᛵᲀᛳᛵ.ᛸᛲᛵᲁ(i));
        } else {
            ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[LOOP:0: B:14:0x001d->B:26:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ᛳᲈᲈ)) {
            return false;
        }
        ᛳᲈᲈ r15 = (ᛳᲈᲈ) obj;
        if (r15.ᛸᛲᛵᲁ != this.ᛸᛲᛵᲁ) {
            return false;
        }
        long[] jArr = this.ᲈᛵᲇᛶ;
        long[] jArr2 = this.ᛶᛴᛵᲁ;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr2[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && !r15.ᛶᛴᛵᲁ(jArr[(i << 3) + i3])) {
                            return false;
                        }
                        j >>= 8;
                    }
                    if (i2 == 8) {
                        if (i != length) {
                            i++;
                        }
                    }
                } else if (i != length) {
                    i++;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        long[] jArr = this.ᲈᛵᲇᛶ;
        long[] jArr2 = this.ᛶᛴᛵᲁ;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr2[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        iHashCode = Long.hashCode(jArr[(i << 3) + i3]) + iHashCode;
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return iHashCode;
                }
            }
            if (i == length) {
                return iHashCode;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058 A[DONT_INVERT, PHI: r5
  0x0058: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:6:0x0021, B:18:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x005a A[LOOP:0: B:5:0x0013->B:20:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005d A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        long[] jArr = this.ᲈᛵᲇᛶ;
        long[] jArr2 = this.ᛶᛴᛵᲁ;
        int length = jArr2.length - 2;
        if (length < 0) {
            sb.append((CharSequence) "]");
            break;
        }
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            long j = jArr2[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        long j2 = jArr[(i << 3) + i4];
                        if (i2 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append(j2);
                        i2++;
                    }
                    j >>= 8;
                }
                if (i3 == 8) {
                    if (i == length) {
                        i++;
                    }
                }
                sb.append((CharSequence) "]");
                break;
            }
            if (i == length) {
                sb.append((CharSequence) "]");
                break;
            }
            i++;
        }
        return sb.toString();
    }

    public final boolean ᛶᛴᛵᲁ(long j) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.ᲇᛲᛲᛳ;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.ᛶᛴᛵᲁ;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j2 = (jArr[i6] >>> i7) | ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63));
            long j3 = (((long) i2) * 72340172838076673L) ^ j2;
            for (long j4 = (j3 - 72340172838076673L) & (~j3) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i4) & i3;
                if (this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] == j) {
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final void ᲇᛲᛲᛳ(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, ᛵᲀᛳᛵ.ᲇᛲᛲᛳ(i)) : 0;
        this.ᲇᛲᛲᛳ = iMax;
        if (iMax == 0) {
            jArr = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        } else {
            int i2 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            Arrays.fill(jArr2, 0, i2, -9187201950435737472L);
            jArr = jArr2;
        }
        this.ᛶᛴᛵᲁ = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.ᲇᛸᛵᛶ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ) - this.ᛸᛲᛵᲁ;
        this.ᲈᛵᲇᛶ = new long[iMax];
    }

    public final int ᲈᛵᲇᛶ(int i) {
        int i2 = this.ᲇᛲᛲᛳ;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.ᛶᛴᛵᲁ;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = (jArr[i5] >>> i6) | ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63));
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }
}

package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲈᲈᲇ {
    public long[] ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public int[] ᲈᛵᲇᛶ;

    public ᲇᲈᲈᲇ(int i) {
        this.ᛶᛴᛵᲁ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        this.ᲈᛵᲇᛶ = ᲈᲀᛶᛸ.ᛶᛴᛵᲁ;
        if (i >= 0) {
            ᛸᛲᛵᲁ(ᛵᲀᛳᛵ.ᛸᛲᛵᲁ(i));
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
        if (!(obj instanceof ᲇᲈᲈᲇ)) {
            return false;
        }
        ᲇᲈᲈᲇ r15 = (ᲇᲈᲈᲇ) obj;
        if (r15.ᛸᛲᛵᲁ != this.ᛸᛲᛵᲁ) {
            return false;
        }
        int[] iArr = this.ᲈᛵᲇᛶ;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && !r15.ᲈᛵᲇᛶ(iArr[(i << 3) + i3])) {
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
        int[] iArr = this.ᲈᛵᲇᛶ;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        iHashCode = Integer.hashCode(iArr[(i << 3) + i3]) + iHashCode;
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
        int[] iArr = this.ᲈᛵᲇᛶ;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length < 0) {
            sb.append((CharSequence) "]");
            break;
        }
        int i = 0;
        int i2 = 0;
        loop0: while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        int i5 = iArr[(i << 3) + i4];
                        if (i2 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append(i5);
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

    public final void ᛴᛱᛲᛵ(int i) {
        this.ᛸᛲᛵᲁ--;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int i2 = this.ᲇᛲᛲᛳ;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    public final boolean ᛶᛴᛵᲁ(int i) {
        long j;
        boolean z;
        long j2;
        int iNumberOfTrailingZeros;
        long[] jArr;
        int[] iArr;
        int i2;
        int i3 = this.ᛸᛲᛵᲁ;
        int i4 = -862048943;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.ᲇᛲᛲᛳ;
        int i9 = i6 & i8;
        int i10 = 0;
        loop0: while (true) {
            long[] jArr2 = this.ᛶᛴᛵᲁ;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            boolean z2 = true;
            int i13 = i10;
            long j3 = (jArr2[i11] >>> i12) | ((jArr2[i11 + 1] << (64 - i12)) & ((-i12) >> 63));
            long j4 = i7;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
            while (j6 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i9) & i8;
                int i14 = i4;
                if (this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] == i) {
                    z = true;
                    break loop0;
                }
                j6 &= j6 - 1;
                i4 = i14;
            }
            int i15 = i4;
            char c = '\b';
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                int i16 = ᲇᛲᛲᛳ(i6);
                long j7 = 255;
                if (this.ᲇᛸᛵᛶ != 0 || ((this.ᛶᛴᛵᲁ[i16 >> 3] >> ((i16 & 7) << 3)) & 255) == 254) {
                    j = 255;
                    z = true;
                    j2 = 128;
                } else {
                    int i17 = this.ᲇᛲᛲᛳ;
                    if (i17 > 8) {
                        j2 = 128;
                        if (Long.compareUnsigned(((long) this.ᛸᛲᛵᲁ) << 5, ((long) i17) * 25) <= 0) {
                            long[] jArr3 = this.ᛶᛴᛵᲁ;
                            int i18 = this.ᲇᛲᛲᛳ;
                            int[] iArr2 = this.ᲈᛵᲇᛶ;
                            int i19 = (i18 + 7) >> 3;
                            int i20 = 0;
                            while (i20 < i19) {
                                char c2 = c;
                                long j8 = jArr3[i20] & (-9187201950435737472L);
                                int i21 = i20;
                                jArr3[i21] = ((~j8) + (j8 >>> 7)) & (-72340172838076674L);
                                i20 = i21 + 1;
                                c = c2;
                                j7 = j7;
                            }
                            j = j7;
                            char c3 = 7;
                            int length = jArr3.length;
                            int i22 = length - 1;
                            int i23 = length - 2;
                            jArr3[i23] = (jArr3[i23] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[i22] = jArr3[0];
                            int i24 = 0;
                            while (i24 != i18) {
                                int i25 = i24 >> 3;
                                int i26 = (i24 & 7) << 3;
                                long j9 = (jArr3[i25] >> i26) & j;
                                if (j9 == 128 || j9 != 254) {
                                    i24++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr2[i24]) * i15;
                                    int i27 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i28 = i27 >>> 7;
                                    int i29 = ᲇᛲᛲᛳ(i28);
                                    int i30 = i28 & i18;
                                    char c4 = c3;
                                    if (((i29 - i30) & i18) / 8 == ((i24 - i30) & i18) / 8) {
                                        iArr = iArr2;
                                        jArr3[i25] = (jArr3[i25] & (~(j << i26))) | (((long) (i27 & 127)) << i26);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i24++;
                                    } else {
                                        iArr = iArr2;
                                        int i31 = i24;
                                        int i32 = i29 >> 3;
                                        long j10 = jArr3[i32];
                                        int i33 = (i29 & 7) << 3;
                                        if (((j10 >> i33) & j) == 128) {
                                            jArr3[i32] = (j10 & (~(j << i33))) | (((long) (i27 & 127)) << i33);
                                            jArr3[i25] = (jArr3[i25] & (~(j << i26))) | (128 << i26);
                                            iArr[i29] = iArr[i31];
                                            iArr[i31] = 0;
                                            i2 = i31;
                                        } else {
                                            jArr3[i32] = (j10 & (~(j << i33))) | (((long) (i27 & 127)) << i33);
                                            int i34 = iArr[i29];
                                            iArr[i29] = iArr[i31];
                                            iArr[i31] = i34;
                                            i2 = i31 - 1;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i24 = i2 + 1;
                                    }
                                    iArr2 = iArr;
                                    c3 = c4;
                                }
                            }
                            this.ᲇᛸᛵᛶ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ) - this.ᛸᛲᛵᲁ;
                        }
                        z = z2;
                        i16 = ᲇᛲᛲᛳ(i6);
                    } else {
                        j2 = 128;
                    }
                    j = 255;
                    int i35 = ᛵᲀᛳᛵ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ);
                    long[] jArr4 = this.ᛶᛴᛵᲁ;
                    int[] iArr3 = this.ᲈᛵᲇᛶ;
                    int i36 = this.ᲇᛲᛲᛳ;
                    ᛸᛲᛵᲁ(i35);
                    long[] jArr5 = this.ᛶᛴᛵᲁ;
                    int[] iArr4 = this.ᲈᛵᲇᛶ;
                    int i37 = this.ᲇᛲᛲᛳ;
                    int i38 = 0;
                    while (i38 < i36) {
                        if (((jArr4[i38 >> 3] >> ((i38 & 7) << 3)) & 255) < j2) {
                            int i39 = iArr3[i38];
                            int iHashCode3 = Integer.hashCode(i39) * i15;
                            int i40 = iHashCode3 ^ (iHashCode3 << 16);
                            int i41 = ᲇᛲᛲᛳ(i40 >>> 7);
                            jArr = jArr5;
                            long j11 = i40 & 127;
                            int i42 = i41 >> 3;
                            int i43 = (i41 & 7) << 3;
                            long j12 = (jArr[i42] & (~(255 << i43))) | (j11 << i43);
                            jArr[i42] = j12;
                            jArr[(((i41 - 7) & i37) + (i37 & 7)) >> 3] = j12;
                            iArr4[i41] = i39;
                        } else {
                            jArr = jArr5;
                        }
                        i38++;
                        jArr4 = jArr4;
                        z2 = z2;
                        jArr5 = jArr;
                    }
                    z = z2;
                    i16 = ᲇᛲᛲᛳ(i6);
                }
                iNumberOfTrailingZeros = i16;
                this.ᛸᛲᛵᲁ++;
                int i44 = this.ᲇᛸᛵᛶ;
                long[] jArr6 = this.ᛶᛴᛵᲁ;
                int i45 = iNumberOfTrailingZeros >> 3;
                long j13 = jArr6[i45];
                int i46 = (iNumberOfTrailingZeros & 7) << 3;
                this.ᲇᛸᛵᛶ = i44 - (((j13 >> i46) & j) == j2 ? z : 0);
                int i47 = this.ᲇᛲᛲᛳ;
                long j14 = (j13 & (~(j << i46))) | (j4 << i46);
                jArr6[i45] = j14;
                jArr6[(((iNumberOfTrailingZeros - 7) & i47) + (i47 & 7)) >> 3] = j14;
                break;
            }
            i10 = i13 + 8;
            i9 = (i9 + i10) & i8;
            i4 = i15;
        }
        this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] = i;
        if (this.ᛸᛲᛵᲁ != i3) {
            return z;
        }
        return false;
    }

    public final void ᛸᛲᛵᲁ(int i) {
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
        this.ᲈᛵᲇᛶ = new int[iMax];
    }

    public final int ᲇᛲᛲᛳ(int i) {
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

    public final boolean ᲇᛸᛵᛶ(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.ᲇᛲᛲᛳ;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.ᛶᛴᛵᲁ;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        boolean z = iNumberOfTrailingZeros >= 0;
        if (z) {
            ᛴᛱᛲᛵ(iNumberOfTrailingZeros);
        }
        return z;
    }

    public final boolean ᲈᛵᲇᛶ(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.ᲇᛲᛲᛳ;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.ᛶᛴᛵᲁ;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public /* synthetic */ ᲇᲈᲈᲇ() {
        this(6);
    }
}

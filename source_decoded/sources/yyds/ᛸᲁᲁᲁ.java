package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲁᲁᲁ {
    public int ᛴᛱᛲᛵ;
    public long[] ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public int[] ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public int[] ᲈᛵᲇᛶ;

    public ᛸᲁᲁᲁ(int i) {
        this.ᛶᛴᛵᲁ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        int[] iArr = ᲈᲀᛶᛸ.ᛶᛴᛵᲁ;
        this.ᲈᛵᲇᛶ = iArr;
        this.ᲇᛲᛲᛳ = iArr;
        if (i >= 0) {
            ᲇᛸᛵᛶ(ᛵᲀᛳᛵ.ᛸᛲᛵᲁ(i));
        } else {
            ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0064 A[LOOP:0: B:14:0x0023->B:28:0x0064, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0067 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ᛸᲁᲁᲁ)) {
            return false;
        }
        ᛸᲁᲁᲁ r1 = (ᛸᲁᲁᲁ) obj;
        if (r1.ᲇᛸᛵᛶ != this.ᲇᛸᛵᛶ) {
            return false;
        }
        int[] iArr = this.ᲈᛵᲇᛶ;
        int[] iArr2 = this.ᲇᛲᛲᛳ;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            int i5 = iArr[i4];
                            int i6 = iArr2[i4];
                            int i7 = r1.ᲇᛲᛲᛳ(i5);
                            if (i7 < 0 || i6 != r1.ᲇᛲᛲᛳ[i7]) {
                                break loop0;
                            }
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
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int[] iArr = this.ᲈᛵᲇᛶ;
        int[] iArr2 = this.ᲇᛲᛲᛳ;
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
                        int i4 = (i << 3) + i3;
                        iHashCode += Integer.hashCode(iArr[i4]) ^ Integer.hashCode(iArr2[i4]);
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

    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[DONT_INVERT, PHI: r8
  0x0066: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:19:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0068 A[LOOP:0: B:9:0x001e->B:21:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[EDGE_INSN: B:25:0x006b->B:22:0x006b BREAK  A[LOOP:0: B:9:0x001e->B:21:0x0068], SYNTHETIC] */
    public final String toString() {
        if (this.ᲇᛸᛵᛶ == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.ᲈᛵᲇᛶ;
        int[] iArr2 = this.ᲇᛲᛲᛳ;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr[i5];
                            int i7 = iArr2[i5];
                            sb.append(i6);
                            sb.append("=");
                            sb.append(i7);
                            i2++;
                            if (i2 < this.ᲇᛸᛵᛶ) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final void ᛴᛱᛲᛵ(int i, int i2) {
        long j;
        int i3;
        long j2;
        int iNumberOfTrailingZeros;
        long[] jArr;
        int[] iArr;
        int[] iArr2;
        int i4 = i;
        int i5 = -862048943;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.ᛸᛲᛵᲁ;
        int i10 = i7 & i9;
        int i11 = 0;
        loop0: while (true) {
            long[] jArr2 = this.ᛶᛴᛵᲁ;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            int i14 = 1;
            int i15 = i11;
            long j3 = (jArr2[i12] >>> i13) | ((jArr2[i12 + 1] << (64 - i13)) & ((-i13) >> 63));
            long j4 = i8;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
            while (j6 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i10) & i9;
                int i16 = i5;
                if (this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] == i4) {
                    break loop0;
                }
                j6 &= j6 - 1;
                i5 = i16;
            }
            int i17 = i5;
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                int i18 = ᲈᛵᲇᛶ(i7);
                long j7 = 255;
                if (this.ᛴᛱᛲᛵ != 0 || ((this.ᛶᛴᛵᲁ[i18 >> 3] >> ((i18 & 7) << 3)) & 255) == 254) {
                    j = 255;
                    i3 = 1;
                    j2 = 128;
                } else {
                    int i19 = this.ᛸᛲᛵᲁ;
                    if (i19 > 8) {
                        j2 = 128;
                        if (Long.compareUnsigned(((long) this.ᲇᛸᛵᛶ) << 5, ((long) i19) * 25) <= 0) {
                            long[] jArr3 = this.ᛶᛴᛵᲁ;
                            int i20 = this.ᛸᛲᛵᲁ;
                            int[] iArr3 = this.ᲈᛵᲇᛶ;
                            int[] iArr4 = this.ᲇᛲᛲᛳ;
                            int i21 = (i20 + 7) >> 3;
                            int i22 = 0;
                            while (i22 < i21) {
                                long j8 = j7;
                                long j9 = jArr3[i22] & (-9187201950435737472L);
                                jArr3[i22] = ((~j9) + (j9 >>> 7)) & (-72340172838076674L);
                                i22++;
                                i21 = i21;
                                j7 = j8;
                            }
                            j = j7;
                            int length = jArr3.length;
                            int i23 = length - 1;
                            int i24 = length - 2;
                            jArr3[i24] = (jArr3[i24] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[i23] = jArr3[0];
                            int i25 = 0;
                            while (i25 != i20) {
                                int i26 = i25 >> 3;
                                int i27 = (i25 & 7) << 3;
                                long j10 = (jArr3[i26] >> i27) & j;
                                if (j10 == 128 || j10 != 254) {
                                    i25++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr3[i25]) * i17;
                                    int i28 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i29 = i28 >>> 7;
                                    int i30 = ᲈᛵᲇᛶ(i29);
                                    int i31 = i29 & i20;
                                    int i32 = i14;
                                    if (((i30 - i31) & i20) / 8 == ((i25 - i31) & i20) / 8) {
                                        iArr = iArr3;
                                        iArr2 = iArr4;
                                        jArr3[i26] = (jArr3[i26] & (~(j << i27))) | (((long) (i28 & 127)) << i27);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    } else {
                                        iArr = iArr3;
                                        iArr2 = iArr4;
                                        int i33 = i30 >> 3;
                                        long j11 = jArr3[i33];
                                        int i34 = (i30 & 7) << 3;
                                        if (((j11 >> i34) & j) == 128) {
                                            jArr3[i33] = (j11 & (~(j << i34))) | (((long) (i28 & 127)) << i34);
                                            jArr3[i26] = (jArr3[i26] & (~(j << i27))) | (128 << i27);
                                            iArr[i30] = iArr[i25];
                                            iArr[i25] = 0;
                                            iArr2[i30] = iArr2[i25];
                                            iArr2[i25] = 0;
                                        } else {
                                            jArr3[i33] = (j11 & (~(j << i34))) | (((long) (i28 & 127)) << i34);
                                            int i35 = iArr[i30];
                                            iArr[i30] = iArr[i25];
                                            iArr[i25] = i35;
                                            int i36 = iArr2[i30];
                                            iArr2[i30] = iArr2[i25];
                                            iArr2[i25] = i36;
                                            i25--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    }
                                    i25++;
                                    iArr3 = iArr;
                                    i14 = i32;
                                    iArr4 = iArr2;
                                }
                            }
                            i3 = i14;
                            this.ᛴᛱᛲᛵ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ) - this.ᲇᛸᛵᛶ;
                        }
                        i18 = ᲈᛵᲇᛶ(i7);
                    } else {
                        j2 = 128;
                    }
                    j = 255;
                    i3 = 1;
                    int i37 = ᛵᲀᛳᛵ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ);
                    long[] jArr4 = this.ᛶᛴᛵᲁ;
                    int[] iArr5 = this.ᲈᛵᲇᛶ;
                    int[] iArr6 = this.ᲇᛲᛲᛳ;
                    int i38 = this.ᛸᛲᛵᲁ;
                    ᲇᛸᛵᛶ(i37);
                    long[] jArr5 = this.ᛶᛴᛵᲁ;
                    int[] iArr7 = this.ᲈᛵᲇᛶ;
                    int[] iArr8 = this.ᲇᛲᛲᛳ;
                    int i39 = this.ᛸᛲᛵᲁ;
                    int i40 = 0;
                    while (i40 < i38) {
                        if (((jArr4[i40 >> 3] >> ((i40 & 7) << 3)) & 255) < j2) {
                            int i41 = iArr5[i40];
                            int iHashCode3 = Integer.hashCode(i41) * i17;
                            int i42 = iHashCode3 ^ (iHashCode3 << 16);
                            int i43 = ᲈᛵᲇᛶ(i42 >>> 7);
                            int i44 = i42 & 127;
                            jArr = jArr5;
                            int i45 = i43 >> 3;
                            int i46 = (i43 & 7) << 3;
                            long j12 = (jArr[i45] & (~(255 << i46))) | (((long) i44) << i46);
                            jArr[i45] = j12;
                            jArr[(((i43 - 7) & i39) + (i39 & 7)) >> 3] = j12;
                            iArr7[i43] = i41;
                            iArr8[i43] = iArr6[i40];
                        } else {
                            jArr = jArr5;
                        }
                        i40++;
                        jArr5 = jArr;
                    }
                    i18 = ᲈᛵᲇᛶ(i7);
                }
                this.ᲇᛸᛵᛶ++;
                int i47 = this.ᛴᛱᛲᛵ;
                long[] jArr6 = this.ᛶᛴᛵᲁ;
                int i48 = i18 >> 3;
                long j13 = jArr6[i48];
                int i49 = (i18 & 7) << 3;
                if (((j13 >> i49) & j) != j2) {
                    i3 = 0;
                }
                this.ᛴᛱᛲᛵ = i47 - i3;
                int i50 = this.ᛸᛲᛵᲁ;
                long j14 = (j13 & (~(j << i49))) | (j4 << i49);
                jArr6[i48] = j14;
                jArr6[(((i18 - 7) & i50) + (i50 & 7)) >> 3] = j14;
                iNumberOfTrailingZeros = ~i18;
                break;
            }
            i11 = i15 + 8;
            i10 = (i10 + i11) & i9;
            i4 = i;
            i5 = i17;
        }
        if (iNumberOfTrailingZeros < 0) {
            iNumberOfTrailingZeros = ~iNumberOfTrailingZeros;
        }
        this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] = i;
        this.ᲇᛲᛲᛳ[iNumberOfTrailingZeros] = i2;
    }

    public final void ᛶᛴᛵᲁ() {
        this.ᲇᛸᛵᛶ = 0;
        long[] jArr = this.ᛶᛴᛵᲁ;
        if (jArr != ᛵᲀᛳᛵ.ᛶᛴᛵᲁ) {
            ᲁᲇᲁᲈ.ᛶᛷᛷᛶ(-9187201950435737472L, jArr);
            long[] jArr2 = this.ᛶᛴᛵᲁ;
            int i = this.ᛸᛲᛵᲁ;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        this.ᛴᛱᛲᛵ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ) - this.ᲇᛸᛵᛶ;
    }

    public final int ᛸᛲᛵᲁ(int i) {
        int i2 = ᲇᛲᛲᛳ(i);
        if (i2 >= 0) {
            return this.ᲇᛲᛲᛳ[i2];
        }
        return -1;
    }

    public final int ᲇᛲᛲᛳ(int i) {
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.ᛸᛲᛵᲁ;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.ᛶᛴᛵᲁ;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] == i) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
    }

    public final void ᲇᛸᛵᛶ(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, ᛵᲀᛳᛵ.ᲇᛲᛲᛳ(i)) : 0;
        this.ᛸᛲᛵᲁ = iMax;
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
        this.ᛴᛱᛲᛵ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ) - this.ᲇᛸᛵᛶ;
        this.ᲈᛵᲇᛶ = new int[iMax];
        this.ᲇᛲᛲᛳ = new int[iMax];
    }

    public final int ᲈᛵᲇᛶ(int i) {
        int i2 = this.ᛸᛲᛵᲁ;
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

    public /* synthetic */ ᛸᲁᲁᲁ() {
        this(6);
    }
}

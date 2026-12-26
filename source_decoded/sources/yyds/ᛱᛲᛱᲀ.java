package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛱᲀ extends ᛲᲁᛸᛳ {
    public int ᛴᛱᛲᛵ;

    public ᛱᛲᛱᲀ(int i) {
        this.ᛶᛴᛵᲁ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        this.ᲈᛵᲇᛶ = ᲈᲀᛶᛸ.ᛶᛴᛵᲁ;
        this.ᲇᛲᛲᛳ = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ;
        if (i >= 0) {
            ᲇᛸᛵᛶ(ᛵᲀᛳᛵ.ᛸᛲᛵᲁ(i));
        } else {
            ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void ᛲᛲᛸᲈ(int i, Object obj) {
        long j;
        int i2;
        long j2;
        int iNumberOfTrailingZeros;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        int i3 = i;
        int i4 = -862048943;
        int iHashCode = Integer.hashCode(i3) * (-862048943);
        int i5 = iHashCode ^ (iHashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.ᛸᛲᛵᲁ;
        int i9 = i6 & i8;
        int i10 = 0;
        loop0: while (true) {
            long[] jArr2 = this.ᛶᛴᛵᲁ;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            int i13 = 1;
            int i14 = i10;
            long j3 = (jArr2[i11] >>> i12) | ((jArr2[i11 + 1] << (64 - i12)) & ((-i12) >> 63));
            long j4 = i7;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
            while (j6 != 0) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i9) & i8;
                int i15 = i4;
                if (this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] == i3) {
                    break loop0;
                }
                j6 &= j6 - 1;
                i4 = i15;
            }
            int i16 = i4;
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                int i17 = ᛸᛲᛵᲁ(i6);
                long j7 = 255;
                if (this.ᛴᛱᛲᛵ != 0 || ((this.ᛶᛴᛵᲁ[i17 >> 3] >> ((i17 & 7) << 3)) & 255) == 254) {
                    j = 255;
                    i2 = 1;
                    j2 = 128;
                    iNumberOfTrailingZeros = i17;
                } else {
                    int i18 = this.ᛸᛲᛵᲁ;
                    if (i18 > 8) {
                        j2 = 128;
                        if (Long.compareUnsigned(((long) this.ᲇᛸᛵᛶ) << 5, ((long) i18) * 25) <= 0) {
                            long[] jArr3 = this.ᛶᛴᛵᲁ;
                            int i19 = this.ᛸᛲᛵᲁ;
                            int[] iArr2 = this.ᲈᛵᲇᛶ;
                            Object[] objArr2 = this.ᲇᛲᛲᛳ;
                            int i20 = (i19 + 7) >> 3;
                            int i21 = 0;
                            while (i21 < i20) {
                                long j8 = j7;
                                long j9 = jArr3[i21] & (-9187201950435737472L);
                                jArr3[i21] = ((~j9) + (j9 >>> 7)) & (-72340172838076674L);
                                i21++;
                                i20 = i20;
                                j7 = j8;
                            }
                            j = j7;
                            int length = jArr3.length;
                            int i22 = length - 1;
                            int i23 = length - 2;
                            jArr3[i23] = (jArr3[i23] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[i22] = jArr3[0];
                            int i24 = 0;
                            while (i24 != i19) {
                                int i25 = i24 >> 3;
                                int i26 = (i24 & 7) << 3;
                                long j10 = (jArr3[i25] >> i26) & j;
                                if (j10 == 128 || j10 != 254) {
                                    i24++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr2[i24]) * i16;
                                    int i27 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i28 = i27 >>> 7;
                                    int i29 = ᛸᛲᛵᲁ(i28);
                                    int i30 = i28 & i19;
                                    int i31 = i13;
                                    if (((i29 - i30) & i19) / 8 == ((i24 - i30) & i19) / 8) {
                                        iArr = iArr2;
                                        objArr = objArr2;
                                        jArr3[i25] = (jArr3[i25] & (~(j << i26))) | (((long) (i27 & 127)) << i26);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    } else {
                                        iArr = iArr2;
                                        objArr = objArr2;
                                        int i32 = i29 >> 3;
                                        long j11 = jArr3[i32];
                                        int i33 = (i29 & 7) << 3;
                                        if (((j11 >> i33) & j) == 128) {
                                            jArr3[i32] = (j11 & (~(j << i33))) | (((long) (i27 & 127)) << i33);
                                            jArr3[i25] = (jArr3[i25] & (~(j << i26))) | (128 << i26);
                                            iArr[i29] = iArr[i24];
                                            iArr[i24] = 0;
                                            objArr[i29] = objArr[i24];
                                            objArr[i24] = null;
                                        } else {
                                            jArr3[i32] = (j11 & (~(j << i33))) | (((long) (i27 & 127)) << i33);
                                            int i34 = iArr[i29];
                                            iArr[i29] = iArr[i24];
                                            iArr[i24] = i34;
                                            Object obj2 = objArr[i29];
                                            objArr[i29] = objArr[i24];
                                            objArr[i24] = obj2;
                                            i24--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    }
                                    i24++;
                                    iArr2 = iArr;
                                    i13 = i31;
                                    objArr2 = objArr;
                                }
                            }
                            i2 = i13;
                            this.ᛴᛱᛲᛵ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ) - this.ᲇᛸᛵᛶ;
                        }
                        iNumberOfTrailingZeros = ᛸᛲᛵᲁ(i6);
                    } else {
                        j2 = 128;
                    }
                    j = 255;
                    i2 = 1;
                    int i35 = ᛵᲀᛳᛵ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ);
                    long[] jArr4 = this.ᛶᛴᛵᲁ;
                    int[] iArr3 = this.ᲈᛵᲇᛶ;
                    Object[] objArr3 = this.ᲇᛲᛲᛳ;
                    int i36 = this.ᛸᛲᛵᲁ;
                    ᲇᛸᛵᛶ(i35);
                    long[] jArr5 = this.ᛶᛴᛵᲁ;
                    int[] iArr4 = this.ᲈᛵᲇᛶ;
                    Object[] objArr4 = this.ᲇᛲᛲᛳ;
                    int i37 = this.ᛸᛲᛵᲁ;
                    int i38 = 0;
                    while (i38 < i36) {
                        if (((jArr4[i38 >> 3] >> ((i38 & 7) << 3)) & 255) < j2) {
                            int i39 = iArr3[i38];
                            int iHashCode3 = Integer.hashCode(i39) * i16;
                            int i40 = iHashCode3 ^ (iHashCode3 << 16);
                            int i41 = ᛸᛲᛵᲁ(i40 >>> 7);
                            int i42 = i40 & 127;
                            jArr = jArr5;
                            int i43 = i41 >> 3;
                            int i44 = (i41 & 7) << 3;
                            long j12 = (jArr[i43] & (~(255 << i44))) | (((long) i42) << i44);
                            jArr[i43] = j12;
                            jArr[(((i41 - 7) & i37) + (i37 & 7)) >> 3] = j12;
                            iArr4[i41] = i39;
                            objArr4[i41] = objArr3[i38];
                        } else {
                            jArr = jArr5;
                        }
                        i38++;
                        jArr5 = jArr;
                    }
                    iNumberOfTrailingZeros = ᛸᛲᛵᲁ(i6);
                }
                this.ᲇᛸᛵᛶ++;
                int i45 = this.ᛴᛱᛲᛵ;
                long[] jArr6 = this.ᛶᛴᛵᲁ;
                int i46 = iNumberOfTrailingZeros >> 3;
                long j13 = jArr6[i46];
                int i47 = (iNumberOfTrailingZeros & 7) << 3;
                if (((j13 >> i47) & j) != j2) {
                    i2 = 0;
                }
                this.ᛴᛱᛲᛵ = i45 - i2;
                int i48 = this.ᛸᛲᛵᲁ;
                long j14 = (j13 & (~(j << i47))) | (j4 << i47);
                jArr6[i46] = j14;
                jArr6[(((iNumberOfTrailingZeros - 7) & i48) + (i48 & 7)) >> 3] = j14;
                break;
            }
            i10 = i14 + 8;
            i9 = (i9 + i10) & i8;
            i3 = i;
            i4 = i16;
        }
        this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] = i;
        this.ᲇᛲᛲᛳ[iNumberOfTrailingZeros] = obj;
    }

    public final Object ᛴᛱᛲᛵ(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.ᛸᛲᛵᲁ;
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
        if (iNumberOfTrailingZeros < 0) {
            return null;
        }
        this.ᲇᛸᛵᛶ--;
        long[] jArr2 = this.ᛶᛴᛵᲁ;
        int i9 = this.ᛸᛲᛵᲁ;
        int i10 = iNumberOfTrailingZeros >> 3;
        int i11 = (iNumberOfTrailingZeros & 7) << 3;
        long j4 = (jArr2[i10] & (~(255 << i11))) | (254 << i11);
        jArr2[i10] = j4;
        jArr2[(((iNumberOfTrailingZeros - 7) & i9) + (i9 & 7)) >> 3] = j4;
        Object[] objArr = this.ᲇᛲᛲᛳ;
        Object obj = objArr[iNumberOfTrailingZeros];
        objArr[iNumberOfTrailingZeros] = null;
        return obj;
    }

    public final int ᛸᛲᛵᲁ(int i) {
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

    public final void ᲇᛲᛲᛳ() {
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
        Arrays.fill(this.ᲇᛲᛲᛳ, 0, this.ᛸᛲᛵᲁ, (Object) null);
        this.ᛴᛱᛲᛵ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ) - this.ᲇᛸᛵᛶ;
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
        this.ᲇᛲᛲᛳ = new Object[iMax];
    }

    public /* synthetic */ ᛱᛲᛱᲀ() {
        this(6);
    }
}

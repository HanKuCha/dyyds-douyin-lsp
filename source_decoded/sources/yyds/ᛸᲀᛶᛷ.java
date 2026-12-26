package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲀᛶᛷ {
    public int ᛴᛱᛲᛵ;
    public int ᛸᛲᛵᲁ;
    public int ᲇᛸᛵᛶ;
    public long[] ᛶᛴᛵᲁ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
    public long[] ᲈᛵᲇᛶ = ᛶᲀᲁᲁ.ᛶᛴᛵᲁ;
    public Object[] ᲇᛲᛲᛳ = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ;

    public ᛸᲀᛶᛷ(int i) {
        if (i >= 0) {
            ᲇᛸᛵᛶ(ᛵᲀᛳᛵ.ᛸᛲᛵᲁ(i));
        } else {
            ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ᛸᲀᛶᛷ)) {
            return false;
        }
        ᛸᲀᛶᛷ r1 = (ᛸᲀᛶᛷ) obj;
        if (r1.ᲇᛸᛵᛶ != this.ᲇᛸᛵᛶ) {
            return false;
        }
        long[] jArr = this.ᲈᛵᲇᛶ;
        Object[] objArr = this.ᲇᛲᛲᛳ;
        long[] jArr2 = this.ᛶᛴᛵᲁ;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr2[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            long j2 = jArr[i4];
                            Object obj2 = objArr[i4];
                            if (obj2 == null) {
                                if (r1.ᛸᛲᛵᲁ(j2) != null || !r1.ᲈᛵᲇᛶ(j2)) {
                                    return false;
                                }
                            } else if (!obj2.equals(r1.ᛸᛲᛵᲁ(j2))) {
                                return false;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        long[] jArr = this.ᲈᛵᲇᛶ;
        Object[] objArr = this.ᲇᛲᛲᛳ;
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
                        int i4 = (i << 3) + i3;
                        long j2 = jArr[i4];
                        Object obj = objArr[i4];
                        iHashCode += Long.hashCode(j2) ^ (obj != null ? obj.hashCode() : 0);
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

    public final String toString() {
        int i;
        int i2;
        if (this.ᲇᛸᛵᛶ == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.ᲈᛵᲇᛶ;
        Object[] objArr = this.ᲇᛲᛲᛳ;
        long[] jArr2 = this.ᛶᛴᛵᲁ;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                long j = jArr2[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j) < 128) {
                            int i7 = (i3 << 3) + i6;
                            i2 = i3;
                            long j2 = jArr[i7];
                            Object obj = objArr[i7];
                            sb.append(j2);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i4++;
                            if (i4 < this.ᲇᛸᛵᛶ) {
                                sb.append(", ");
                            }
                        } else {
                            i2 = i3;
                        }
                        j >>= 8;
                        i6++;
                        i3 = i2;
                    }
                    int i8 = i3;
                    if (i5 != 8) {
                        break;
                    }
                    i = i8;
                } else {
                    i = i3;
                }
                if (i == length) {
                    break;
                }
                i3 = i + 1;
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final void ᛴᛱᛲᛵ(long j, Object obj) {
        int i;
        int i2;
        long j2;
        long j3;
        int iNumberOfTrailingZeros;
        long[] jArr;
        long j4;
        long[] jArr2;
        Object[] objArr;
        int i3 = -862048943;
        int iHashCode = Long.hashCode(j) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this.ᛸᛲᛵᲁ;
        int i8 = i5 & i7;
        int i9 = 0;
        loop0: while (true) {
            long[] jArr3 = this.ᛶᛴᛵᲁ;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            int i12 = 1;
            long j5 = (jArr3[i10] >>> i11) | ((jArr3[i10 + 1] << (64 - i11)) & ((-i11) >> 63));
            long j6 = i6;
            int i13 = i9;
            int i14 = 0;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L);
            while (j8 != 0) {
                iNumberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j8) >> 3)) & i7;
                int i15 = i3;
                if (this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] == j) {
                    break loop0;
                }
                j8 &= j8 - 1;
                i3 = i15;
            }
            int i16 = i3;
            long j9 = j5 & ((~j5) << 6) & (-9187201950435737472L);
            char c = '\b';
            if (j9 != 0) {
                int i17 = ᲇᛲᛲᛳ(i5);
                long j10 = 255;
                if (this.ᛴᛱᛲᛵ != 0 || ((this.ᛶᛴᛵᲁ[i17 >> 3] >> ((i17 & 7) << 3)) & 255) == 254) {
                    i = 0;
                    i2 = 1;
                    j2 = 255;
                    j3 = 128;
                } else {
                    int i18 = this.ᛸᛲᛵᲁ;
                    if (i18 > 8) {
                        j3 = 128;
                        if (Long.compareUnsigned(((long) this.ᲇᛸᛵᛶ) << 5, ((long) i18) * 25) <= 0) {
                            long[] jArr4 = this.ᛶᛴᛵᲁ;
                            int i19 = this.ᛸᛲᛵᲁ;
                            long[] jArr5 = this.ᲈᛵᲇᛶ;
                            Object[] objArr2 = this.ᲇᛲᛲᛳ;
                            int i20 = (i19 + 7) >> 3;
                            int i21 = 0;
                            while (i21 < i20) {
                                int i22 = i14;
                                long j11 = jArr4[i21] & (-9187201950435737472L);
                                jArr4[i21] = ((~j11) + (j11 >>> 7)) & (-72340172838076674L);
                                i21++;
                                i12 = i12;
                                i14 = i22;
                                c = c;
                            }
                            i = i14;
                            i2 = i12;
                            int length = jArr4.length;
                            int i23 = length - 1;
                            int i24 = length - 2;
                            long j12 = 72057594037927935L;
                            jArr4[i24] = (jArr4[i24] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[i23] = jArr4[i];
                            int i25 = i;
                            while (i25 != i19) {
                                int i26 = i25 >> 3;
                                int i27 = (i25 & 7) << 3;
                                long j13 = (jArr4[i26] >> i27) & j10;
                                if (j13 == 128 || j13 != 254) {
                                    i25++;
                                } else {
                                    int iHashCode2 = Long.hashCode(jArr5[i25]) * i16;
                                    int i28 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i29 = i28 >>> 7;
                                    int i30 = ᲇᛲᛲᛳ(i29);
                                    int i31 = i29 & i19;
                                    long j14 = j12;
                                    if (((i30 - i31) & i19) / 8 == ((i25 - i31) & i19) / 8) {
                                        j4 = j10;
                                        jArr4[i26] = (jArr4[i26] & (~(j4 << i27))) | (((long) (i28 & 127)) << i27);
                                        jArr4[jArr4.length - 1] = (jArr4[i] & j14) | Long.MIN_VALUE;
                                        i25++;
                                    } else {
                                        j4 = j10;
                                        int i32 = i30 >> 3;
                                        long j15 = jArr4[i32];
                                        int i33 = (i30 & 7) << 3;
                                        if (((j15 >> i33) & j4) == 128) {
                                            jArr2 = jArr5;
                                            objArr = objArr2;
                                            jArr4[i32] = (j15 & (~(j4 << i33))) | (((long) (i28 & 127)) << i33);
                                            jArr4[i26] = (jArr4[i26] & (~(j4 << i27))) | (128 << i27);
                                            jArr2[i30] = jArr2[i25];
                                            jArr2[i25] = 0;
                                            objArr[i30] = objArr[i25];
                                            objArr[i25] = null;
                                        } else {
                                            jArr2 = jArr5;
                                            objArr = objArr2;
                                            jArr4[i32] = (j15 & (~(j4 << i33))) | (((long) (i28 & 127)) << i33);
                                            long j16 = jArr2[i30];
                                            jArr2[i30] = jArr2[i25];
                                            jArr2[i25] = j16;
                                            Object obj2 = objArr[i30];
                                            objArr[i30] = objArr[i25];
                                            objArr[i25] = obj2;
                                            i25--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[i] & j14) | Long.MIN_VALUE;
                                        i25++;
                                        jArr5 = jArr2;
                                        objArr2 = objArr;
                                    }
                                    j12 = j14;
                                    j10 = j4;
                                }
                            }
                            j2 = j10;
                            this.ᛴᛱᛲᛵ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ) - this.ᲇᛸᛵᛶ;
                        }
                        i17 = ᲇᛲᛲᛳ(i5);
                    } else {
                        j3 = 128;
                    }
                    i = 0;
                    i2 = 1;
                    j2 = 255;
                    int i34 = ᛵᲀᛳᛵ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ);
                    long[] jArr6 = this.ᛶᛴᛵᲁ;
                    long[] jArr7 = this.ᲈᛵᲇᛶ;
                    Object[] objArr3 = this.ᲇᛲᛲᛳ;
                    int i35 = this.ᛸᛲᛵᲁ;
                    ᲇᛸᛵᛶ(i34);
                    long[] jArr8 = this.ᛶᛴᛵᲁ;
                    long[] jArr9 = this.ᲈᛵᲇᛶ;
                    Object[] objArr4 = this.ᲇᛲᛲᛳ;
                    int i36 = this.ᛸᛲᛵᲁ;
                    int i37 = 0;
                    while (i37 < i35) {
                        if (((jArr6[i37 >> 3] >> ((i37 & 7) << 3)) & 255) < j3) {
                            long j17 = jArr7[i37];
                            int iHashCode3 = Long.hashCode(j17) * i16;
                            int i38 = iHashCode3 ^ (iHashCode3 << 16);
                            jArr = jArr8;
                            int i39 = ᲇᛲᛲᛳ(i38 >>> 7);
                            long j18 = i38 & 127;
                            int i40 = i39 >> 3;
                            int i41 = (i39 & 7) << 3;
                            long j19 = (jArr[i40] & (~(255 << i41))) | (j18 << i41);
                            jArr[i40] = j19;
                            jArr[(((i39 - 7) & i36) + (i36 & 7)) >> 3] = j19;
                            jArr9[i39] = j17;
                            objArr4[i39] = objArr3[i37];
                        } else {
                            jArr = jArr8;
                        }
                        i37++;
                        jArr8 = jArr;
                        jArr6 = jArr6;
                    }
                    i17 = ᲇᛲᛲᛳ(i5);
                }
                iNumberOfTrailingZeros = i17;
                this.ᲇᛸᛵᛶ++;
                int i42 = this.ᛴᛱᛲᛵ;
                long[] jArr10 = this.ᛶᛴᛵᲁ;
                int i43 = iNumberOfTrailingZeros >> 3;
                long j20 = jArr10[i43];
                int i44 = (iNumberOfTrailingZeros & 7) << 3;
                if (((j20 >> i44) & j2) == j3) {
                    i = i2;
                }
                this.ᛴᛱᛲᛵ = i42 - i;
                int i45 = this.ᛸᛲᛵᲁ;
                long j21 = (j20 & (~(j2 << i44))) | (j6 << i44);
                jArr10[i43] = j21;
                jArr10[(((iNumberOfTrailingZeros - 7) & i45) + (i45 & 7)) >> 3] = j21;
                break;
            }
            i9 = i13 + 8;
            i8 = (i8 + i9) & i7;
            i3 = i16;
        }
        this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] = j;
        this.ᲇᛲᛲᛳ[iNumberOfTrailingZeros] = obj;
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
        Arrays.fill(this.ᲇᛲᛲᛳ, 0, this.ᛸᛲᛵᲁ, (Object) null);
        this.ᛴᛱᛲᛵ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ) - this.ᲇᛸᛵᛶ;
    }

    public final Object ᛸᛲᛵᲁ(long j) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.ᛸᛲᛵᲁ;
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
        if (iNumberOfTrailingZeros >= 0) {
            return this.ᲇᛲᛲᛳ[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final int ᲇᛲᛲᛳ(int i) {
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
        this.ᲈᛵᲇᛶ = new long[iMax];
        this.ᲇᛲᛲᛳ = new Object[iMax];
    }

    public final boolean ᲈᛵᲇᛶ(long j) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.ᛸᛲᛵᲁ;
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
}

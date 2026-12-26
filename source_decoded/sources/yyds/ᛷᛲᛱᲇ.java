package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᛱᲇ {
    public long[] ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public Object[] ᲈᛵᲇᛶ;

    public ᛷᛲᛱᲇ(int i) {
        this.ᛶᛴᛵᲁ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        this.ᲈᛵᲇᛶ = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ;
        if (i >= 0) {
            ᛴᛱᛲᛵ(ᛵᲀᛳᛵ.ᛸᛲᛵᲁ(i));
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
        if (!(obj instanceof ᛷᛲᛱᲇ)) {
            return false;
        }
        ᛷᛲᛱᲇ r15 = (ᛷᛲᛱᲇ) obj;
        if (r15.ᛸᛲᛵᲁ != this.ᛸᛲᛵᲁ) {
            return false;
        }
        Object[] objArr = this.ᲈᛵᲇᛶ;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && !r15.ᲇᛲᛲᛳ(objArr[(i << 3) + i3])) {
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
        int iHashCode = (this.ᲇᛲᛲᛳ * 31) + this.ᛸᛲᛵᲁ;
        Object[] objArr = this.ᲈᛵᲇᛶ;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this)) {
                                iHashCode += obj != null ? obj.hashCode() : 0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return iHashCode;
                    }
                }
                if (i != length) {
                    i++;
                }
            }
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[DONT_INVERT, PHI: r7
  0x0063: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:6:0x0023, B:21:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0065 A[LOOP:0: B:5:0x0015->B:23:0x0065, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0068 A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Object[] objArr = this.ᲈᛵᲇᛶ;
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
                        Object obj = objArr[(i << 3) + i4];
                        if (i2 == -1) {
                            sb.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i2 != 0) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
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

    public final boolean ᛲᛲᛸᲈ() {
        return this.ᛸᛲᛵᲁ == 0;
    }

    public final void ᛴᛱᛲᛵ(int i) {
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
        this.ᲈᛵᲇᛶ = iMax == 0 ? ᛵᛳᲁᲈ.ᲇᛸᛵᛶ : new Object[iMax];
    }

    public final boolean ᛶᛴᛵᲁ(Object obj) {
        int i = this.ᛸᛲᛵᲁ;
        this.ᲈᛵᲇᛶ[ᛸᛲᛵᲁ(obj)] = obj;
        return this.ᛸᛲᛵᲁ != i;
    }

    public final boolean ᛷᲈᛸᲀ(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.ᲇᛲᛲᛳ;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.ᛶᛴᛵᲁ;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = (jArr[i6] >>> i7) | ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63));
            long j2 = (((long) i2) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        boolean z = iNumberOfTrailingZeros >= 0;
        if (z) {
            ᲁᲈᛳᛸ(iNumberOfTrailingZeros);
        }
        return z;
    }

    public final int ᛸᛲᛵᲁ(Object obj) {
        long j;
        int i;
        long j2;
        long j3;
        long[] jArr;
        long j4;
        int i2;
        int i3 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this.ᲇᛲᛲᛳ;
        int i8 = i5 & i7;
        int i9 = 0;
        while (true) {
            long[] jArr2 = this.ᛶᛴᛵᲁ;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            int i12 = 1;
            long j5 = (jArr2[i10] >>> i11) | ((jArr2[i10 + 1] << (64 - i11)) & ((-i11) >> 63));
            long j6 = i6;
            int i13 = i6;
            int i14 = 0;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            long j8 = (j7 - 72340172838076673L) & (~j7);
            long j9 = -9187201950435737472L;
            long j10 = j8 & (-9187201950435737472L);
            while (j10 != 0) {
                int iNumberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j10) >> 3)) & i7;
                long j11 = j9;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j10 &= j10 - 1;
                j9 = j11;
            }
            long j12 = j9;
            if ((j5 & ((~j5) << 6) & j12) != 0) {
                int i15 = ᲇᛸᛵᛶ(i5);
                long j13 = 255;
                if (this.ᲇᛸᛵᛶ != 0 || ((this.ᛶᛴᛵᲁ[i15 >> 3] >> ((i15 & 7) << 3)) & 255) == 254) {
                    j = j6;
                    i = 0;
                    j2 = 255;
                    j3 = 128;
                } else {
                    int i16 = this.ᲇᛲᛲᛳ;
                    if (i16 <= 8 || Long.compareUnsigned(((long) this.ᛸᛲᛵᲁ) << 5, ((long) i16) * 25) > 0) {
                        j = j6;
                        i = 0;
                        j2 = 255;
                        j3 = 128;
                        int i17 = ᛵᲀᛳᛵ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ);
                        long[] jArr3 = this.ᛶᛴᛵᲁ;
                        Object[] objArr = this.ᲈᛵᲇᛶ;
                        int i18 = this.ᲇᛲᛲᛳ;
                        ᛴᛱᛲᛵ(i17);
                        long[] jArr4 = this.ᛶᛴᛵᲁ;
                        Object[] objArr2 = this.ᲈᛵᲇᛶ;
                        int i19 = this.ᲇᛲᛲᛳ;
                        int i20 = 0;
                        while (i20 < i18) {
                            if (((jArr3[i20 >> 3] >> ((i20 & 7) << 3)) & 255) < 128) {
                                Object obj2 = objArr[i20];
                                int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i21 = iHashCode2 ^ (iHashCode2 << 16);
                                int i22 = ᲇᛸᛵᛶ(i21 >>> 7);
                                long j14 = i21 & 127;
                                int i23 = i22 >> 3;
                                int i24 = (i22 & 7) << 3;
                                jArr = jArr4;
                                long j15 = (jArr4[i23] & (~(255 << i24))) | (j14 << i24);
                                jArr[i23] = j15;
                                jArr[(((i22 - 7) & i19) + (i19 & 7)) >> 3] = j15;
                                objArr2[i22] = obj2;
                            } else {
                                jArr = jArr4;
                            }
                            i20++;
                            jArr3 = jArr3;
                            jArr4 = jArr;
                        }
                    } else {
                        long[] jArr5 = this.ᛶᛴᛵᲁ;
                        int i25 = this.ᲇᛲᛲᛳ;
                        Object[] objArr3 = this.ᲈᛵᲇᛶ;
                        int i26 = (i25 + 7) >> 3;
                        int i27 = 0;
                        while (i27 < i26) {
                            long j16 = jArr5[i27] & j12;
                            jArr5[i27] = ((~j16) + (j16 >>> 7)) & (-72340172838076674L);
                            i27++;
                            j6 = j6;
                        }
                        j = j6;
                        j3 = 128;
                        int length = jArr5.length;
                        int i28 = length - 1;
                        int i29 = length - 2;
                        long j17 = 72057594037927935L;
                        jArr5[i29] = (jArr5[i29] & 72057594037927935L) | (-72057594037927936L);
                        jArr5[i28] = jArr5[0];
                        int i30 = 0;
                        while (i30 != i25) {
                            int i31 = i30 >> 3;
                            int i32 = (i30 & 7) << 3;
                            long j18 = (jArr5[i31] >> i32) & j13;
                            if (j18 == 128 || j18 != 254) {
                                i30++;
                            } else {
                                Object obj3 = objArr3[i30];
                                int iHashCode3 = (obj3 != null ? obj3.hashCode() : i14) * i3;
                                int i33 = iHashCode3 ^ (iHashCode3 << 16);
                                int i34 = i33 >>> 7;
                                int i35 = ᲇᛸᛵᛶ(i34);
                                int i36 = i34 & i25;
                                int i37 = i3;
                                if (((i35 - i36) & i25) / 8 == ((i30 - i36) & i25) / 8) {
                                    long j19 = j17;
                                    jArr5[i31] = (jArr5[i31] & (~(j13 << i32))) | (((long) (i33 & 127)) << i32);
                                    jArr5[jArr5.length - 1] = (jArr5[i14] & j19) | Long.MIN_VALUE;
                                    i30++;
                                    i3 = i37;
                                    j17 = j19;
                                } else {
                                    long j20 = j17;
                                    int i38 = i35 >> 3;
                                    long j21 = jArr5[i38];
                                    int i39 = (i35 & 7) << 3;
                                    if (((j21 >> i39) & j13) == 128) {
                                        j4 = j13;
                                        int i40 = i30;
                                        jArr5[i38] = (j21 & (~(j4 << i39))) | (((long) (i33 & 127)) << i39);
                                        jArr5[i31] = (jArr5[i31] & (~(j4 << i32))) | (128 << i32);
                                        objArr3[i35] = objArr3[i40];
                                        objArr3[i40] = null;
                                        i2 = i40;
                                    } else {
                                        int i41 = i30;
                                        j4 = j13;
                                        jArr5[i38] = (j21 & (~(j4 << i39))) | (((long) (i33 & 127)) << i39);
                                        Object obj4 = objArr3[i35];
                                        objArr3[i35] = objArr3[i41];
                                        objArr3[i41] = obj4;
                                        i2 = i41 - 1;
                                    }
                                    jArr5[jArr5.length - 1] = (jArr5[i14] & j20) | Long.MIN_VALUE;
                                    i30 = i2 + 1;
                                    i25 = i25;
                                    i14 = i14;
                                    i3 = i37;
                                    j17 = j20;
                                    j13 = j4;
                                }
                            }
                        }
                        i = i14;
                        j2 = j13;
                        this.ᲇᛸᛵᛶ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ) - this.ᛸᛲᛵᲁ;
                    }
                    i15 = ᲇᛸᛵᛶ(i5);
                }
                this.ᛸᛲᛵᲁ++;
                int i42 = this.ᲇᛸᛵᛶ;
                long[] jArr6 = this.ᛶᛴᛵᲁ;
                int i43 = i15 >> 3;
                long j22 = jArr6[i43];
                int i44 = (i15 & 7) << 3;
                if (((j22 >> i44) & j2) != j3) {
                    i12 = i;
                }
                this.ᲇᛸᛵᛶ = i42 - i12;
                int i45 = this.ᲇᛲᛲᛳ;
                long j23 = (j22 & (~(j2 << i44))) | (j << i44);
                jArr6[i43] = j23;
                jArr6[(((i15 - 7) & i45) + (i45 & 7)) >> 3] = j23;
                return i15;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
            i6 = i13;
        }
    }

    public final void ᛸᛳᛱᛷ(Object obj) {
        this.ᲈᛵᲇᛶ[ᛸᛲᛵᲁ(obj)] = obj;
    }

    public final void ᲀᛵᛵᲁ(ᛷᛲᛱᲇ r14) {
        Object[] objArr = r14.ᲈᛵᲇᛶ;
        long[] jArr = r14.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        ᛸᛳᛱᛷ(objArr[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void ᲁᲈᛳᛸ(int i) {
        this.ᛸᛲᛵᲁ--;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int i2 = this.ᲇᛲᛲᛳ;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.ᲈᛵᲇᛶ[i] = null;
    }

    public final boolean ᲁᲈᲁᛶ() {
        return this.ᛸᛲᛵᲁ != 0;
    }

    public final boolean ᲇᛲᛲᛳ(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.ᲇᛲᛲᛳ;
        int i4 = (i >>> 7) & i3;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.ᛶᛴᛵᲁ;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j = (jArr[i6] >>> i7) | ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63));
            long j2 = (((long) i2) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i3;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int ᲇᛸᛵᛶ(int i) {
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

    public final void ᲈᛵᲇᛶ() {
        this.ᛸᛲᛵᲁ = 0;
        long[] jArr = this.ᛶᛴᛵᲁ;
        if (jArr != ᛵᲀᛳᛵ.ᛶᛴᛵᲁ) {
            ᲁᲇᲁᲈ.ᛶᛷᛷᛶ(-9187201950435737472L, jArr);
            long[] jArr2 = this.ᛶᛴᛵᲁ;
            int i = this.ᲇᛲᛲᛳ;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        Arrays.fill(this.ᲈᛵᲇᛶ, 0, this.ᲇᛲᛲᛳ, (Object) null);
        this.ᲇᛸᛵᛶ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ) - this.ᛸᛲᛵᲁ;
    }

    public /* synthetic */ ᛷᛲᛱᲇ() {
        this(6);
    }
}

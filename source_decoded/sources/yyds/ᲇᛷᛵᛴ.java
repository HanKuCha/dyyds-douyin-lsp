package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛷᛵᛴ {
    public int ᛴᛱᛲᛵ;
    public long[] ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public int[] ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public Object[] ᲈᛵᲇᛶ;

    public ᲇᛷᛵᛴ(int i) {
        this.ᛶᛴᛵᲁ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        this.ᲈᛵᲇᛶ = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ;
        this.ᲇᛲᛲᛳ = ᲈᲀᛶᛸ.ᛶᛴᛵᲁ;
        if (i >= 0) {
            ᛸᛲᛵᲁ(ᛵᲀᛳᛵ.ᛸᛲᛵᲁ(i));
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
        if (!(obj instanceof ᲇᛷᛵᛴ)) {
            return false;
        }
        ᲇᛷᛵᛴ r1 = (ᲇᛷᛵᛴ) obj;
        if (r1.ᲇᛸᛵᛶ != this.ᲇᛸᛵᛶ) {
            return false;
        }
        Object[] objArr = this.ᲈᛵᲇᛶ;
        int[] iArr = this.ᲇᛲᛲᛳ;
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
                            Object obj2 = objArr[i4];
                            int i5 = iArr[i4];
                            int i6 = r1.ᲇᛲᛲᛳ(obj2);
                            if (i6 < 0 || i5 != r1.ᲇᛲᛲᛳ[i6]) {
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
        Object[] objArr = this.ᲈᛵᲇᛶ;
        int[] iArr = this.ᲇᛲᛲᛳ;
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
                        Object obj = objArr[i4];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(iArr[i4]);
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

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
  0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.ᲇᛸᛵᛶ == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.ᲈᛵᲇᛶ;
        int[] iArr = this.ᲇᛲᛲᛳ;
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
                            Object obj = objArr[i5];
                            int i6 = iArr[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(i6);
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

    public final void ᛴᛱᛲᛵ(int i, Object obj) {
        int i2 = ᲈᛵᲇᛶ(obj);
        if (i2 < 0) {
            i2 = ~i2;
        }
        this.ᲈᛵᲇᛶ[i2] = obj;
        this.ᲇᛲᛲᛳ[i2] = i;
    }

    public final int ᛶᛴᛵᲁ(int i) {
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

    public final void ᛸᛲᛵᲁ(int i) {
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
        this.ᲈᛵᲇᛶ = new Object[iMax];
        this.ᲇᛲᛲᛳ = new int[iMax];
    }

    public final int ᲇᛲᛲᛳ(Object obj) {
        int i = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.ᛸᛲᛵᲁ;
        int i5 = i2 >>> 7;
        while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.ᛶᛴᛵᲁ;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i += 8;
            i5 = i6 + i;
        }
    }

    public final void ᲇᛸᛵᛶ(int i) {
        this.ᲇᛸᛵᛶ--;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int i2 = this.ᛸᛲᛵᲁ;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.ᲈᛵᲇᛶ[i] = null;
    }

    public final int ᲈᛵᲇᛶ(Object obj) {
        long j;
        int i;
        long j2;
        long j3;
        long[] jArr;
        int i2;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.ᛸᛲᛵᲁ;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr2 = this.ᛶᛴᛵᲁ;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = (jArr2[i9] >>> i10) | ((jArr2[i9 + 1] << (64 - i10)) & ((-i10) >> 63));
            long j5 = i5;
            int i11 = i5;
            int i12 = 0;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (j6 - 72340172838076673L) & (~j6);
            long j8 = -9187201950435737472L;
            long j9 = j7 & (-9187201950435737472L);
            while (j9 != 0) {
                int iNumberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j9) >> 3)) & i6;
                long j10 = j8;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j9 &= j9 - 1;
                j8 = j10;
            }
            long j11 = j8;
            if ((j4 & ((~j4) << 6) & j11) != 0) {
                int i13 = ᛶᛴᛵᲁ(i4);
                long j12 = 255;
                if (this.ᛴᛱᛲᛵ != 0 || ((this.ᛶᛴᛵᲁ[i13 >> 3] >> ((i13 & 7) << 3)) & 255) == 254) {
                    j = j5;
                    i = 0;
                    j2 = 255;
                    j3 = 128;
                } else {
                    int i14 = this.ᛸᛲᛵᲁ;
                    if (i14 <= 8 || Long.compareUnsigned(((long) this.ᲇᛸᛵᛶ) << 5, ((long) i14) * 25) > 0) {
                        j = j5;
                        i = 0;
                        j2 = 255;
                        j3 = 128;
                        int i15 = ᛵᲀᛳᛵ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ);
                        long[] jArr3 = this.ᛶᛴᛵᲁ;
                        Object[] objArr = this.ᲈᛵᲇᛶ;
                        int[] iArr = this.ᲇᛲᛲᛳ;
                        int i16 = this.ᛸᛲᛵᲁ;
                        ᛸᛲᛵᲁ(i15);
                        long[] jArr4 = this.ᛶᛴᛵᲁ;
                        Object[] objArr2 = this.ᲈᛵᲇᛶ;
                        int[] iArr2 = this.ᲇᛲᛲᛳ;
                        int i17 = this.ᛸᛲᛵᲁ;
                        int i18 = 0;
                        while (i18 < i16) {
                            if (((jArr3[i18 >> 3] >> ((i18 & 7) << 3)) & 255) < 128) {
                                Object obj2 = objArr[i18];
                                int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i19 = iHashCode2 ^ (iHashCode2 << 16);
                                int i20 = ᛶᛴᛵᲁ(i19 >>> 7);
                                long j13 = i19 & 127;
                                int i21 = i20 >> 3;
                                int i22 = (i20 & 7) << 3;
                                jArr = jArr4;
                                long j14 = (jArr4[i21] & (~(255 << i22))) | (j13 << i22);
                                jArr[i21] = j14;
                                jArr[(((i20 - 7) & i17) + (i17 & 7)) >> 3] = j14;
                                objArr2[i20] = obj2;
                                iArr2[i20] = iArr[i18];
                            } else {
                                jArr = jArr4;
                            }
                            i18++;
                            jArr3 = jArr3;
                            jArr4 = jArr;
                        }
                    } else {
                        long[] jArr5 = this.ᛶᛴᛵᲁ;
                        int i23 = this.ᛸᛲᛵᲁ;
                        Object[] objArr3 = this.ᲈᛵᲇᛶ;
                        int[] iArr3 = this.ᲇᛲᛲᛳ;
                        int i24 = (i23 + 7) >> 3;
                        int i25 = 0;
                        while (i25 < i24) {
                            long j15 = jArr5[i25] & j11;
                            jArr5[i25] = ((~j15) + (j15 >>> 7)) & (-72340172838076674L);
                            i25++;
                            j5 = j5;
                        }
                        j = j5;
                        j3 = 128;
                        int length = jArr5.length;
                        int i26 = length - 1;
                        int i27 = length - 2;
                        long j16 = 72057594037927935L;
                        jArr5[i27] = (jArr5[i27] & 72057594037927935L) | (-72057594037927936L);
                        jArr5[i26] = jArr5[0];
                        int i28 = 0;
                        while (i28 != i23) {
                            int i29 = i28 >> 3;
                            int i30 = (i28 & 7) << 3;
                            long j17 = (jArr5[i29] >> i30) & j12;
                            if (j17 == 128 || j17 != 254) {
                                i28++;
                            } else {
                                Object obj3 = objArr3[i28];
                                int iHashCode3 = (obj3 != null ? obj3.hashCode() : i12) * (-862048943);
                                int i31 = iHashCode3 ^ (iHashCode3 << 16);
                                int i32 = i31 >>> 7;
                                int i33 = ᛶᛴᛵᲁ(i32);
                                int i34 = i32 & i23;
                                long j18 = j16;
                                if (((i33 - i34) & i23) / 8 == ((i28 - i34) & i23) / 8) {
                                    int i35 = i12;
                                    long j19 = j12;
                                    jArr5[i29] = (jArr5[i29] & (~(j19 << i30))) | (((long) (i31 & 127)) << i30);
                                    jArr5[jArr5.length - 1] = (jArr5[i35] & j18) | Long.MIN_VALUE;
                                    i28++;
                                    j16 = j18;
                                    i12 = i35;
                                    j12 = j19;
                                } else {
                                    int i36 = i12;
                                    long j20 = j12;
                                    int i37 = i33 >> 3;
                                    long j21 = jArr5[i37];
                                    int i38 = (i33 & 7) << 3;
                                    if (((j21 >> i38) & j20) == 128) {
                                        int i39 = i28;
                                        jArr5[i37] = (j21 & (~(j20 << i38))) | (((long) (i31 & 127)) << i38);
                                        jArr5[i29] = (jArr5[i29] & (~(j20 << i30))) | (128 << i30);
                                        objArr3[i33] = objArr3[i39];
                                        objArr3[i39] = null;
                                        iArr3[i33] = iArr3[i39];
                                        iArr3[i39] = i36;
                                        i2 = i39;
                                    } else {
                                        int i40 = i28;
                                        jArr5[i37] = (j21 & (~(j20 << i38))) | (((long) (i31 & 127)) << i38);
                                        Object obj4 = objArr3[i33];
                                        objArr3[i33] = objArr3[i40];
                                        objArr3[i40] = obj4;
                                        int i41 = iArr3[i33];
                                        iArr3[i33] = iArr3[i40];
                                        iArr3[i40] = i41;
                                        i2 = i40 - 1;
                                    }
                                    jArr5[jArr5.length - 1] = (jArr5[i36] & j18) | Long.MIN_VALUE;
                                    i28 = i2 + 1;
                                    j16 = j18;
                                    i12 = i36;
                                    j12 = j20;
                                    i23 = i23;
                                }
                            }
                        }
                        i = i12;
                        j2 = j12;
                        this.ᛴᛱᛲᛵ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ) - this.ᲇᛸᛵᛶ;
                    }
                    i13 = ᛶᛴᛵᲁ(i4);
                }
                this.ᲇᛸᛵᛶ++;
                int i42 = this.ᛴᛱᛲᛵ;
                long[] jArr6 = this.ᛶᛴᛵᲁ;
                int i43 = i13 >> 3;
                long j22 = jArr6[i43];
                int i44 = (i13 & 7) << 3;
                if (((j22 >> i44) & j2) == j3) {
                    i = 1;
                }
                this.ᛴᛱᛲᛵ = i42 - i;
                int i45 = this.ᛸᛲᛵᲁ;
                long j23 = (j22 & (~(j2 << i44))) | (j << i44);
                jArr6[i43] = j23;
                jArr6[(((i13 - 7) & i45) + (i45 & 7)) >> 3] = j23;
                return ~i13;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
        }
    }

    public /* synthetic */ ᲇᛷᛵᛴ() {
        this(6);
    }
}

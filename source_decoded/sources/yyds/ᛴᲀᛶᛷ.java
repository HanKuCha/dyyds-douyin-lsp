package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᛶᛷ {
    public int ᛴᛱᛲᛵ;
    public long[] ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public Object[] ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public Object[] ᲈᛵᲇᛶ;

    public ᛴᲀᛶᛷ(int i) {
        this.ᛶᛴᛵᲁ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        Object[] objArr = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ;
        this.ᲈᛵᲇᛶ = objArr;
        this.ᲇᛲᛲᛳ = objArr;
        if (i >= 0) {
            ᲁᲈᲁᛶ(ᛵᲀᛳᛵ.ᛸᛲᛵᲁ(i));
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
        if (!(obj instanceof ᛴᲀᛶᛷ)) {
            return false;
        }
        ᛴᲀᛶᛷ r1 = (ᛴᲀᛶᛷ) obj;
        if (r1.ᲇᛸᛵᛶ != this.ᲇᛸᛵᛶ) {
            return false;
        }
        Object[] objArr = this.ᲈᛵᲇᛶ;
        Object[] objArr2 = this.ᲇᛲᛲᛳ;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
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
                            Object obj2 = objArr[i4];
                            Object obj3 = objArr2[i4];
                            if (obj3 == null) {
                                if (r1.ᛲᛲᛸᲈ(obj2) != null || !r1.ᲇᛲᛲᛳ(obj2)) {
                                    return false;
                                }
                            } else if (!obj3.equals(r1.ᛲᛲᛸᲈ(obj2))) {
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
        Object[] objArr = this.ᲈᛵᲇᛶ;
        Object[] objArr2 = this.ᲇᛲᛲᛳ;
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
                        Object obj2 = objArr2[i4];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ (obj2 != null ? obj2.hashCode() : 0);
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

    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[DONT_INVERT, PHI: r8
  0x0072: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002e, B:25:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0074 A[LOOP:0: B:9:0x0020->B:27:0x0074, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0077 A[EDGE_INSN: B:31:0x0077->B:28:0x0077 BREAK  A[LOOP:0: B:9:0x0020->B:27:0x0074], SYNTHETIC] */
    public final String toString() {
        if (ᛸᛳᛱᛷ()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.ᲈᛵᲇᛶ;
        Object[] objArr2 = this.ᲇᛲᛲᛳ;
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
                            Object obj2 = objArr2[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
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

    public final Object ᛲᛲᛸᲈ(Object obj) {
        int iNumberOfTrailingZeros;
        int i = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.ᛸᛲᛵᲁ;
        int i5 = i2 >>> 7;
        loop0: while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.ᛶᛴᛵᲁ;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i += 8;
            i5 = i6 + i;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.ᲇᛲᛲᛳ[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final int ᛴᛱᛲᛵ(Object obj) {
        long j;
        int i;
        long j2;
        long j3;
        long[] jArr;
        int i2;
        long j4;
        int i3;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this.ᛸᛲᛵᲁ;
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
                if (this.ᛴᛱᛲᛵ != 0 || ((this.ᛶᛴᛵᲁ[i15 >> 3] >> ((i15 & 7) << 3)) & 255) == 254) {
                    j = j6;
                    i = 0;
                    j2 = 255;
                    j3 = 128;
                } else {
                    int i16 = this.ᛸᛲᛵᲁ;
                    if (i16 <= 8 || Long.compareUnsigned(((long) this.ᲇᛸᛵᛶ) << 5, ((long) i16) * 25) > 0) {
                        j = j6;
                        i = 0;
                        j2 = 255;
                        j3 = 128;
                        int i17 = ᛵᲀᛳᛵ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ);
                        long[] jArr3 = this.ᛶᛴᛵᲁ;
                        Object[] objArr = this.ᲈᛵᲇᛶ;
                        Object[] objArr2 = this.ᲇᛲᛲᛳ;
                        int i18 = this.ᛸᛲᛵᲁ;
                        ᲁᲈᲁᛶ(i17);
                        long[] jArr4 = this.ᛶᛴᛵᲁ;
                        Object[] objArr3 = this.ᲈᛵᲇᛶ;
                        Object[] objArr4 = this.ᲇᛲᛲᛳ;
                        int i19 = this.ᛸᛲᛵᲁ;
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
                                objArr3[i22] = obj2;
                                objArr4[i22] = objArr2[i20];
                            } else {
                                jArr = jArr4;
                            }
                            i20++;
                            jArr3 = jArr3;
                            jArr4 = jArr;
                        }
                    } else {
                        long[] jArr5 = this.ᛶᛴᛵᲁ;
                        int i25 = this.ᛸᛲᛵᲁ;
                        Object[] objArr5 = this.ᲈᛵᲇᛶ;
                        Object[] objArr6 = this.ᲇᛲᛲᛳ;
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
                        jArr5[i29] = (jArr5[i29] & 72057594037927935L) | (-72057594037927936L);
                        jArr5[i28] = jArr5[0];
                        int i30 = 0;
                        while (i30 != i25) {
                            int i31 = i30 >> 3;
                            int i32 = (i30 & 7) << 3;
                            long j17 = (jArr5[i31] >> i32) & j13;
                            if (j17 == 128 || j17 != 254) {
                                i30++;
                            } else {
                                Object obj3 = objArr5[i30];
                                int iHashCode3 = (obj3 != null ? obj3.hashCode() : i14) * (-862048943);
                                int i33 = iHashCode3 ^ (iHashCode3 << 16);
                                int i34 = i33 >>> 7;
                                int i35 = ᲇᛸᛵᛶ(i34);
                                int i36 = i34 & i25;
                                if (((i35 - i36) & i25) / 8 == ((i30 - i36) & i25) / 8) {
                                    i2 = i14;
                                    j4 = j13;
                                    jArr5[i31] = (jArr5[i31] & (~(j4 << i32))) | (((long) (i33 & 127)) << i32);
                                    jArr5[jArr5.length - 1] = jArr5[i2];
                                    i30++;
                                } else {
                                    i2 = i14;
                                    j4 = j13;
                                    int i37 = i35 >> 3;
                                    long j18 = jArr5[i37];
                                    int i38 = (i35 & 7) << 3;
                                    if (((j18 >> i38) & j4) == 128) {
                                        int i39 = i30;
                                        jArr5[i37] = (j18 & (~(j4 << i38))) | (((long) (i33 & 127)) << i38);
                                        jArr5[i31] = (jArr5[i31] & (~(j4 << i32))) | (128 << i32);
                                        objArr5[i35] = objArr5[i39];
                                        objArr5[i39] = null;
                                        objArr6[i35] = objArr6[i39];
                                        objArr6[i39] = null;
                                        i3 = i39;
                                    } else {
                                        int i40 = i30;
                                        jArr5[i37] = (j18 & (~(j4 << i38))) | (((long) (i33 & 127)) << i38);
                                        Object obj4 = objArr5[i35];
                                        objArr5[i35] = objArr5[i40];
                                        objArr5[i40] = obj4;
                                        Object obj5 = objArr6[i35];
                                        objArr6[i35] = objArr6[i40];
                                        objArr6[i40] = obj5;
                                        i3 = i40 - 1;
                                    }
                                    jArr5[jArr5.length - 1] = jArr5[i2];
                                    i30 = i3 + 1;
                                    i25 = i25;
                                }
                                i14 = i2;
                                j13 = j4;
                            }
                        }
                        i = i14;
                        j2 = j13;
                        this.ᛴᛱᛲᛵ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ) - this.ᲇᛸᛵᛶ;
                    }
                    i15 = ᲇᛸᛵᛶ(i5);
                }
                this.ᲇᛸᛵᛶ++;
                int i41 = this.ᛴᛱᛲᛵ;
                long[] jArr6 = this.ᛶᛴᛵᲁ;
                int i42 = i15 >> 3;
                long j19 = jArr6[i42];
                int i43 = (i15 & 7) << 3;
                if (((j19 >> i43) & j2) != j3) {
                    i12 = i;
                }
                this.ᛴᛱᛲᛵ = i41 - i12;
                int i44 = this.ᛸᛲᛵᲁ;
                long j20 = (j19 & (~(j2 << i43))) | (j << i43);
                jArr6[i42] = j20;
                jArr6[(((i15 - 7) & i44) + (i44 & 7)) >> 3] = j20;
                return ~i15;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
            i6 = i13;
        }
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
        Arrays.fill(this.ᲈᛵᲇᛶ, 0, this.ᛸᛲᛵᲁ, (Object) null);
        this.ᛴᛱᛲᛵ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ) - this.ᲇᛸᛵᛶ;
    }

    public final Object ᛷᲈᛸᲀ(int i) {
        this.ᲇᛸᛵᛶ--;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int i2 = this.ᛸᛲᛵᲁ;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.ᲈᛵᲇᛶ[i] = null;
        Object[] objArr = this.ᲇᛲᛲᛳ;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[LOOP:0: B:5:0x000b->B:18:0x0045, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[SYNTHETIC] */
    public final boolean ᛸᛲᛵᲁ(Object obj) {
        Object[] objArr = this.ᲇᛲᛲᛳ;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, objArr[(i << 3) + i3])) {
                            return true;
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
        return false;
    }

    public final boolean ᛸᛳᛱᛷ() {
        return this.ᲇᛸᛵᛶ == 0;
    }

    public final Object ᲀᛵᛵᲁ(Object obj) {
        int iNumberOfTrailingZeros;
        int i = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.ᛸᛲᛵᲁ;
        int i5 = i2 >>> 7;
        loop0: while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.ᛶᛴᛵᲁ;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j2 = (((long) i3) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i += 8;
            i5 = i6 + i;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return ᛷᲈᛸᲀ(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final void ᲁᲈᛳᛸ(Object obj, Object obj2) {
        int i = ᛴᛱᛲᛵ(obj);
        if (i < 0) {
            i = ~i;
        }
        this.ᲈᛵᲇᛶ[i] = obj;
        this.ᲇᛲᛲᛳ[i] = obj2;
    }

    public final void ᲁᲈᲁᛶ(int i) {
        long[] jArr;
        Object[] objArr = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ;
        int iMax = i > 0 ? Math.max(7, ᛵᲀᛳᛵ.ᲇᛲᛲᛳ(i)) : 0;
        this.ᛸᛲᛵᲁ = iMax;
        if (iMax == 0) {
            jArr = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        } else {
            int i2 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            Arrays.fill(jArr2, 0, i2, -9187201950435737472L);
            int i3 = iMax >> 3;
            long j = 255 << ((iMax & 7) << 3);
            jArr2[i3] = (jArr2[i3] & (~j)) | j;
            jArr = jArr2;
        }
        this.ᛶᛴᛵᲁ = jArr;
        this.ᛴᛱᛲᛵ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ) - this.ᲇᛸᛵᛶ;
        this.ᲈᛵᲇᛶ = iMax == 0 ? objArr : new Object[iMax];
        if (iMax != 0) {
            objArr = new Object[iMax];
        }
        this.ᲇᛲᛲᛳ = objArr;
    }

    public final boolean ᲇᛲᛲᛳ(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.ᛸᛲᛵᲁ;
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

    public final boolean ᲈᛵᲇᛶ(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.ᛸᛲᛵᲁ;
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

    public /* synthetic */ ᛴᲀᛶᛷ() {
        this(6);
    }
}

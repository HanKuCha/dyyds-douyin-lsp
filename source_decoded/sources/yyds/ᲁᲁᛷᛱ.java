package yyds;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲁᛷᛱ {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public int ᲁᲈᲁᛶ;
    public long[] ᛶᛴᛵᲁ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
    public Object[] ᲈᛵᲇᛶ = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ;
    public long[] ᲇᛲᛲᛳ = ᛶᛱᛱᛸ.ᲇᛲᛲᛳ;
    public int ᛸᛲᛵᲁ = Integer.MAX_VALUE;
    public int ᲇᛸᛵᛶ = Integer.MAX_VALUE;

    public ᲁᲁᛷᛱ(int i) {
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
        if (!(obj instanceof ᲁᲁᛷᛱ)) {
            return false;
        }
        ᲁᲁᛷᛱ r15 = (ᲁᲁᛷᛱ) obj;
        if (r15.ᛲᛲᛸᲈ != this.ᛲᛲᛸᲈ) {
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
        int iHashCode = (this.ᛴᛱᛲᛵ * 31) + this.ᛲᛲᛸᲈ;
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

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Object[] objArr = this.ᲈᛵᲇᛶ;
        long[] jArr = this.ᲇᛲᛲᛳ;
        int i = this.ᲇᛸᛵᛶ;
        int i2 = 0;
        while (i != Integer.MAX_VALUE) {
            int i3 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
            i2++;
            i = i3;
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public final void ᛲᛲᛸᲈ(Object obj) {
        int i = ᛸᛲᛵᲁ(obj);
        this.ᲈᛵᲇᛶ[i] = obj;
        long[] jArr = this.ᲇᛲᛲᛳ;
        int i2 = this.ᛸᛲᛵᲁ;
        jArr[i] = (((long) i2) & 2147483647L) | 4611686016279904256L;
        if (i2 != Integer.MAX_VALUE) {
            jArr[i2] = (jArr[i2] & (-4611686016279904257L)) | ((((long) i) & 2147483647L) << 31);
        }
        this.ᛸᛲᛵᲁ = i;
        if (this.ᲇᛸᛵᛶ == Integer.MAX_VALUE) {
            this.ᲇᛸᛵᛶ = i;
        }
    }

    public final void ᛴᛱᛲᛵ(int i) {
        long[] jArr;
        long[] jArr2;
        int iMax = i > 0 ? Math.max(7, ᛵᲀᛳᛵ.ᲇᛲᛲᛳ(i)) : 0;
        this.ᛴᛱᛲᛵ = iMax;
        if (iMax == 0) {
            jArr = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        } else {
            int i2 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr3 = new long[i2];
            Arrays.fill(jArr3, 0, i2, -9187201950435737472L);
            jArr = jArr3;
        }
        this.ᛶᛴᛵᲁ = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.ᲁᲈᲁᛶ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ) - this.ᛲᛲᛸᲈ;
        this.ᲈᛵᲇᛶ = iMax == 0 ? ᛵᛳᲁᲈ.ᲇᛸᛵᛶ : new Object[iMax];
        if (iMax == 0) {
            jArr2 = ᛶᛱᛱᛸ.ᲇᛲᛲᛳ;
        } else {
            long[] jArr4 = new long[iMax];
            Arrays.fill(jArr4, 0, iMax, 4611686018427387903L);
            jArr2 = jArr4;
        }
        this.ᲇᛲᛲᛳ = jArr2;
    }

    public final boolean ᛶᛴᛵᲁ(Object obj) {
        int i = this.ᛲᛲᛸᲈ;
        int i2 = ᛸᛲᛵᲁ(obj);
        this.ᲈᛵᲇᛶ[i2] = obj;
        long[] jArr = this.ᲇᛲᛲᛳ;
        int i3 = this.ᛸᛲᛵᲁ;
        jArr[i2] = (((long) i3) & 2147483647L) | 4611686016279904256L;
        if (i3 != Integer.MAX_VALUE) {
            jArr[i3] = (jArr[i3] & (-4611686016279904257L)) | ((((long) i2) & 2147483647L) << 31);
        }
        this.ᛸᛲᛵᲁ = i2;
        if (this.ᲇᛸᛵᛶ == Integer.MAX_VALUE) {
            this.ᲇᛸᛵᛶ = i2;
        }
        return this.ᛲᛲᛸᲈ != i;
    }

    public final int ᛸᛲᛵᲁ(Object obj) {
        int i;
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        int i2;
        long[] jArr2;
        int i3 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this.ᛴᛱᛲᛵ;
        int i8 = i5 & i7;
        int i9 = 0;
        while (true) {
            long[] jArr3 = this.ᛶᛴᛵᲁ;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = (jArr3[i10] >>> i11) | ((jArr3[i10 + 1] << (64 - i11)) & ((-i11) >> 63));
            long j5 = i6;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (j6 - 72340172838076673L) & (~j6) & (-9187201950435737472L);
            while (j7 != 0) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j7) >> 3) + i8) & i7;
                int i12 = i3;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j7 &= j7 - 1;
                i3 = i12;
            }
            int i13 = i3;
            if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                int i14 = ᲇᛸᛵᛶ(i5);
                if (this.ᲁᲈᲁᛶ != 0 || ((this.ᛶᛴᛵᲁ[i14 >> 3] >> ((i14 & 7) << 3)) & 255) == 254) {
                    i = 0;
                    j = j5;
                    j2 = 255;
                    j3 = 128;
                } else {
                    int i15 = this.ᛴᛱᛲᛵ;
                    if (i15 > 8) {
                        c = 31;
                        j3 = 128;
                        j2 = 255;
                        if (Long.compareUnsigned(((long) this.ᛲᛲᛸᲈ) << 5, ((long) i15) * 25) <= 0) {
                            long[] jArr4 = this.ᛶᛴᛵᲁ;
                            if (jArr4 == null) {
                                i = 0;
                                j = j5;
                            } else {
                                int i16 = this.ᛴᛱᛲᛵ;
                                Object[] objArr = this.ᲈᛵᲇᛶ;
                                long[] jArr5 = this.ᲇᛲᛲᛳ;
                                long[] jArr6 = new long[i16];
                                long j8 = 9223372034707292159L;
                                Arrays.fill(jArr6, 0, i16, 9223372034707292159L);
                                i = 0;
                                int i17 = (i16 + 7) >> 3;
                                int i18 = 0;
                                while (i18 < i17) {
                                    long j9 = j8;
                                    long j10 = jArr4[i18] & (-9187201950435737472L);
                                    jArr4[i18] = ((~j10) + (j10 >>> 7)) & (-72340172838076674L);
                                    i18++;
                                    j8 = j9;
                                }
                                long j11 = j8;
                                int length = jArr4.length;
                                int i19 = length - 1;
                                int i20 = length - 2;
                                jArr4[i20] = (jArr4[i20] & 72057594037927935L) | (-72057594037927936L);
                                jArr4[i19] = jArr4[0];
                                int i21 = 0;
                                while (i21 != i16) {
                                    int i22 = i21 >> 3;
                                    int i23 = (i21 & 7) << 3;
                                    long j12 = (jArr4[i22] >> i23) & 255;
                                    if (j12 == 128 || j12 != 254) {
                                        i21++;
                                    } else {
                                        Object obj2 = objArr[i21];
                                        int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i13;
                                        int i24 = iHashCode2 ^ (iHashCode2 << 16);
                                        int i25 = i24 >>> 7;
                                        int i26 = ᲇᛸᛵᛶ(i25);
                                        int i27 = i25 & i16;
                                        if (((i26 - i27) & i16) / 8 == ((i21 - i27) & i16) / 8) {
                                            jArr4[i22] = (jArr4[i22] & (~(255 << i23))) | (((long) (i24 & 127)) << i23);
                                            if (jArr6[i21] == j11) {
                                                long j13 = i21;
                                                jArr6[i21] = (j13 << 32) | j13;
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i21++;
                                        } else {
                                            int i28 = i26 >> 3;
                                            long j14 = jArr4[i28];
                                            int i29 = (i26 & 7) << 3;
                                            if (((j14 >> i29) & 255) == 128) {
                                                jArr2 = jArr6;
                                                jArr4[i28] = (j14 & (~(255 << i29))) | (((long) (i24 & 127)) << i29);
                                                jArr4[i22] = (jArr4[i22] & (~(255 << i23))) | (128 << i23);
                                                objArr[i26] = objArr[i21];
                                                objArr[i21] = null;
                                                jArr5[i26] = jArr5[i21];
                                                jArr5[i21] = 4611686018427387903L;
                                                int i30 = (int) ((jArr2[i21] >> 32) & 4294967295L);
                                                if (i30 != Integer.MAX_VALUE) {
                                                    jArr2[i30] = (jArr2[i30] & (-4294967296L)) | ((long) i26);
                                                    jArr2[i21] = (jArr2[i21] & 4294967295L) | (-4294967296L);
                                                } else {
                                                    jArr2[i21] = 9223372032559808512L | ((long) i26);
                                                }
                                                jArr2[i26] = (((long) i21) << 32) | 2147483647L;
                                            } else {
                                                jArr2 = jArr6;
                                                jArr4[i28] = (j14 & (~(255 << i29))) | (((long) (i24 & 127)) << i29);
                                                Object obj3 = objArr[i26];
                                                objArr[i26] = objArr[i21];
                                                objArr[i21] = obj3;
                                                long j15 = jArr5[i26];
                                                jArr5[i26] = jArr5[i21];
                                                jArr5[i21] = j15;
                                                int i31 = (int) ((jArr2[i21] >> 32) & 4294967295L);
                                                if (i31 != Integer.MAX_VALUE) {
                                                    long j16 = i26;
                                                    jArr2[i31] = (jArr2[i31] & (-4294967296L)) | j16;
                                                    jArr2[i21] = (j16 << 32) | (jArr2[i21] & 4294967295L);
                                                } else {
                                                    long j17 = i26;
                                                    jArr2[i21] = (j17 << 32) | j17;
                                                    i31 = i21;
                                                }
                                                jArr2[i26] = (((long) i31) << 32) | ((long) i21);
                                                i21--;
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i21++;
                                            jArr6 = jArr2;
                                        }
                                        j5 = j5;
                                    }
                                }
                                j = j5;
                                long[] jArr7 = jArr6;
                                this.ᲁᲈᲁᛶ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ) - this.ᛲᛲᛸᲈ;
                                long[] jArr8 = this.ᲇᛲᛲᛳ;
                                int length2 = jArr8.length;
                                for (int i32 = 0; i32 < length2; i32++) {
                                    long j18 = jArr8[i32];
                                    int i33 = (int) ((j18 >> 31) & 2147483647L);
                                    int i34 = (int) (j18 & 2147483647L);
                                    jArr8[i32] = (((j18 & (-4611686018427387904L)) | ((long) (i33 == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr7[i33] & 4294967295L)))) << 31) | ((long) (i34 == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr7[i34] & 4294967295L)));
                                }
                                int i35 = this.ᛸᛲᛵᲁ;
                                if (i35 != Integer.MAX_VALUE) {
                                    this.ᛸᛲᛵᲁ = (int) (jArr7[i35] & 4294967295L);
                                }
                                int i36 = this.ᲇᛸᛵᛶ;
                                if (i36 != Integer.MAX_VALUE) {
                                    this.ᲇᛸᛵᛶ = (int) (jArr7[i36] & 4294967295L);
                                }
                            }
                        }
                        i14 = ᲇᛸᛵᛶ(i5);
                    } else {
                        j2 = 255;
                        c = 31;
                        j3 = 128;
                    }
                    i = 0;
                    j = j5;
                    int i37 = ᛵᲀᛳᛵ.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ);
                    long[] jArr9 = this.ᛶᛴᛵᲁ;
                    Object[] objArr2 = this.ᲈᛵᲇᛶ;
                    long[] jArr10 = this.ᲇᛲᛲᛳ;
                    int i38 = this.ᛴᛱᛲᛵ;
                    int[] iArr = new int[i38];
                    ᛴᛱᛲᛵ(i37);
                    long[] jArr11 = this.ᛶᛴᛵᲁ;
                    Object[] objArr3 = this.ᲈᛵᲇᛶ;
                    long[] jArr12 = this.ᲇᛲᛲᛳ;
                    int i39 = this.ᛴᛱᛲᛵ;
                    int i40 = 0;
                    while (i40 < i38) {
                        if (((jArr9[i40 >> 3] >> ((i40 & 7) << 3)) & j2) < j3) {
                            Object obj4 = objArr2[i40];
                            int iHashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i13;
                            int i41 = iHashCode3 ^ (iHashCode3 << 16);
                            int i42 = ᲇᛸᛵᛶ(i41 >>> 7);
                            i2 = i39;
                            long j19 = i41 & 127;
                            int i43 = i42 >> 3;
                            int i44 = (i42 & 7) << 3;
                            jArr = jArr11;
                            long j20 = (jArr11[i43] & (~(j2 << i44))) | (j19 << i44);
                            jArr[i43] = j20;
                            jArr[(((i42 - 7) & i2) + (i2 & 7)) >> 3] = j20;
                            objArr3[i42] = obj4;
                            jArr12[i42] = jArr10[i40];
                            iArr[i40] = i42;
                        } else {
                            jArr = jArr11;
                            i2 = i39;
                        }
                        i40++;
                        i39 = i2;
                        jArr9 = jArr9;
                        jArr11 = jArr;
                    }
                    long[] jArr13 = this.ᲇᛲᛲᛳ;
                    int length3 = jArr13.length;
                    for (int i45 = 0; i45 < length3; i45++) {
                        long j21 = jArr13[i45];
                        int i46 = (int) ((j21 >> c) & 2147483647L);
                        int i47 = (int) (j21 & 2147483647L);
                        jArr13[i45] = (((j21 & (-4611686018427387904L)) | ((long) (i46 == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[i46]))) << c) | ((long) (i47 == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[i47]));
                    }
                    int i48 = this.ᛸᛲᛵᲁ;
                    if (i48 != Integer.MAX_VALUE) {
                        this.ᛸᛲᛵᲁ = iArr[i48];
                    }
                    int i49 = this.ᲇᛸᛵᛶ;
                    if (i49 != Integer.MAX_VALUE) {
                        this.ᲇᛸᛵᛶ = iArr[i49];
                    }
                    i14 = ᲇᛸᛵᛶ(i5);
                }
                this.ᛲᛲᛸᲈ++;
                int i50 = this.ᲁᲈᲁᛶ;
                long[] jArr14 = this.ᛶᛴᛵᲁ;
                int i51 = i14 >> 3;
                long j22 = jArr14[i51];
                int i52 = (i14 & 7) << 3;
                if (((j22 >> i52) & j2) == j3) {
                    i = 1;
                }
                this.ᲁᲈᲁᛶ = i50 - i;
                int i53 = this.ᛴᛱᛲᛵ;
                long j23 = (j22 & (~(j2 << i52))) | (j << i52);
                jArr14[i51] = j23;
                jArr14[(((i14 - 7) & i53) + (i53 & 7)) >> 3] = j23;
                return i14;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
            i3 = i13;
        }
    }

    public final void ᛸᛳᛱᛷ(int i) {
        this.ᛲᛲᛸᲈ--;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int i2 = this.ᛴᛱᛲᛵ;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.ᲈᛵᲇᛶ[i] = null;
        long[] jArr2 = this.ᲇᛲᛲᛳ;
        long j2 = jArr2[i];
        int i5 = (int) ((j2 >> 31) & 2147483647L);
        int i6 = (int) (j2 & 2147483647L);
        if (i5 != Integer.MAX_VALUE) {
            jArr2[i5] = (jArr2[i5] & (-2147483648L)) | (((long) i6) & 2147483647L);
        } else {
            this.ᛸᛲᛵᲁ = i6;
        }
        if (i6 != Integer.MAX_VALUE) {
            jArr2[i6] = (jArr2[i6] & (-4611686016279904257L)) | ((((long) i5) & 2147483647L) << 31);
        } else {
            this.ᲇᛸᛵᛶ = i5;
        }
        jArr2[i] = 4611686018427387903L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004e A[LOOP:0: B:5:0x000f->B:17:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0051 A[EDGE_INSN: B:24:0x0051->B:18:0x0051 BREAK  A[LOOP:0: B:5:0x000f->B:17:0x004e], SYNTHETIC] */
    public final boolean ᲀᛵᛵᲁ(Collection collection) {
        Object[] objArr = this.ᲈᛵᲇᛶ;
        int i = this.ᛲᛲᛸᲈ;
        long[] jArr = this.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!ᲈᛴᛱᛵ.ᲀᛱᛶ(collection, objArr[i5])) {
                                ᛸᛳᛱᛷ(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return i != this.ᛲᛲᛸᲈ;
    }

    public final boolean ᲁᲈᲁᛶ(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.ᛴᛱᛲᛵ;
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
            ᛸᛳᛱᛷ(iNumberOfTrailingZeros);
        }
        return z;
    }

    public final boolean ᲇᛲᛲᛳ(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i & 127;
        int i3 = this.ᛴᛱᛲᛵ;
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
        int i2 = this.ᛴᛱᛲᛵ;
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
        this.ᛲᛲᛸᲈ = 0;
        long[] jArr = this.ᛶᛴᛵᲁ;
        if (jArr != ᛵᲀᛳᛵ.ᛶᛴᛵᲁ) {
            ᲁᲇᲁᲈ.ᛶᛷᛷᛶ(-9187201950435737472L, jArr);
            long[] jArr2 = this.ᛶᛴᛵᲁ;
            int i = this.ᛴᛱᛲᛵ;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        Arrays.fill(this.ᲈᛵᲇᛶ, 0, this.ᛴᛱᛲᛵ, (Object) null);
        ᲁᲇᲁᲈ.ᛶᛷᛷᛶ(4611686018427387903L, this.ᲇᛲᛲᛳ);
        this.ᛸᛲᛵᲁ = Integer.MAX_VALUE;
        this.ᲇᛸᛵᛶ = Integer.MAX_VALUE;
        this.ᲁᲈᲁᛶ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ) - this.ᛲᛲᛸᲈ;
    }
}

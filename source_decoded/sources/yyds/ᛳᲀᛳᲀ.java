package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲀᛳᲀ {
    public static final ᛳᲀᛳᲀ ᲇᛸᛵᛶ = new ᛳᲀᛳᲀ(0, 0, new Object[0], null);
    public int ᛶᛴᛵᲁ;
    public Object[] ᛸᛲᛵᲁ;
    public final ᲀᛷᲇᛵ ᲇᛲᛲᛳ;
    public int ᲈᛵᲇᛶ;

    public ᛳᲀᛳᲀ(int i, int i2, Object[] objArr, ᲀᛷᲇᛵ r4) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = r4;
        this.ᛸᛲᛵᲁ = objArr;
    }

    public static ᛳᲀᛳᲀ ᲀᛵᛵᲁ(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, ᲀᛷᲇᛵ r18) {
        if (i3 > 30) {
            return new ᛳᲀᛳᲀ(0, 0, new Object[]{obj, obj2, obj3, obj4}, r18);
        }
        int i4 = ᛳᲁᛲᲁ.ᛵᛷᛶ(i, i3);
        int i5 = ᛳᲁᛲᲁ.ᛵᛷᛶ(i2, i3);
        if (i4 != i5) {
            return new ᛳᲀᛳᲀ((1 << i4) | (1 << i5), 0, i4 < i5 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, r18);
        }
        return new ᛳᲀᛳᲀ(0, 1 << i4, new Object[]{ᲀᛵᛵᲁ(i, obj, obj2, i2, obj3, obj4, i3 + 5, r18)}, r18);
    }

    public final Object ᛲᛲᛸᲈ(int i, int i2, Object obj) {
        int i3 = 1 << ᛳᲁᛲᲁ.ᛵᛷᛶ(i, i2);
        if (ᲁᲈᲁᛶ(i3)) {
            int i4 = ᛴᛱᛲᛵ(i3);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛸᛲᛵᲁ[i4])) {
                return ᛶᛱᛳᛸ(i4);
            }
            return null;
        }
        if (!ᛸᛳᛱᛷ(i3)) {
            return null;
        }
        ᛳᲀᛳᲀ r2 = ᲁᛵᲀᛵ(ᲈᛶᛱᛳ(i3));
        if (i2 != 30) {
            return r2.ᛲᛲᛸᲈ(i, i2 + 5, obj);
        }
        ᲇᛳᲇᛸ r3 = ᛲᛸᛸᛲ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, r2.ᛸᛲᛵᲁ.length), 2);
        int i5 = r3.ᛴᛱᛲᛵ;
        int i6 = r3.ᛲᛲᛸᲈ;
        int i7 = r3.ᲁᲈᲁᛶ;
        if ((i7 <= 0 || i5 > i6) && (i7 >= 0 || i6 > i5)) {
            return null;
        }
        while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, r2.ᛸᛲᛵᲁ[i5])) {
            if (i5 == i6) {
                return null;
            }
            i5 += i7;
        }
        return r2.ᛶᛱᛳᛸ(i5);
    }

    public final ᛳᲀᛳᲀ ᛲᛴᲁᛷ(int i, Object obj, Object obj2, int i2, ᲇᲁᛲᛳ r12) {
        ᲇᲁᛲᛳ r6;
        ᛳᲀᛳᲀ r8;
        int i3 = 1 << ᛳᲁᛲᲁ.ᛵᛷᛶ(i, i2);
        if (ᲁᲈᲁᛶ(i3)) {
            int i4 = ᛴᛱᛲᛵ(i3);
            return (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛸᛲᛵᲁ[i4]) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj2, ᛶᛱᛳᛸ(i4))) ? ᲇᲈᛱᛵ(i4, i3, r12) : this;
        }
        if (!ᛸᛳᛱᛷ(i3)) {
            return this;
        }
        int i5 = ᲈᛶᛱᛳ(i3);
        ᛳᲀᛳᲀ r1 = ᲁᛵᲀᛵ(i5);
        if (i2 == 30) {
            ᲇᛳᲇᛸ r9 = ᛲᛸᛸᛲ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, r1.ᛸᛲᛵᲁ.length), 2);
            int i6 = r9.ᛴᛱᛲᛵ;
            int i7 = r9.ᛲᛲᛸᲈ;
            int i8 = r9.ᲁᲈᲁᛶ;
            if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                while (true) {
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, r1.ᛸᛲᛵᲁ[i6]) || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj2, r1.ᛶᛱᛳᛸ(i6))) {
                        if (i6 == i7) {
                            r8 = r1;
                            break;
                        }
                        i6 += i8;
                    } else {
                        r8 = r1.ᛷᲈᛸᲀ(i6, r12);
                        break;
                    }
                }
            } else {
                r8 = r1;
                break;
            }
            r6 = r12;
        } else {
            r6 = r12;
            r8 = r1.ᛲᛴᲁᛷ(i, obj, obj2, i2 + 5, r6);
        }
        return ᛵᛷᛶ(r1, r8, i5, i3, r6.ᛴᛱᛲᛵ);
    }

    public final int ᛴᛱᛲᛵ(int i) {
        return Integer.bitCount(this.ᛶᛴᛵᲁ & (i - 1)) << 1;
    }

    public final ᛳᲀᛳᲀ ᛵᛷᛶ(ᛳᲀᛳᲀ r3, ᛳᲀᛳᲀ r4, int i, int i2, ᲀᛷᲇᛵ r7) {
        ᲀᛷᲇᛵ r0 = this.ᲇᛲᛲᛳ;
        if (r4 != null) {
            return (r0 == r7 || r3 != r4) ? ᛸᛳᛶᲁ(i, r4, r7) : this;
        }
        Object[] objArr = this.ᛸᛲᛵᲁ;
        if (objArr.length == 1) {
            return null;
        }
        if (r0 != r7) {
            return new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ ^ i2, ᛳᲁᛲᲁ.ᛸᛴᲈᛳ(i, objArr), r7);
        }
        this.ᛸᛲᛵᲁ = ᛳᲁᛲᲁ.ᛸᛴᲈᛳ(i, objArr);
        this.ᲈᛵᲇᛶ ^= i2;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c4, code lost:
    
        if (r13 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cd, code lost:
    
        if (r13 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d0, code lost:
    
        r13.ᲈᛵᲇᛶ = ᲈᛴᛱᲇ(r11, r4, (yyds.ᛳᲀᛳᲀ) r13.ᲈᛵᲇᛶ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00da, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ᛷᛲᲈᛲ ᛵᲇᛴᲇ(int i, int i2, Object obj, Object obj2) {
        ᛷᛲᲈᛲ r13;
        int i3 = 1 << ᛳᲁᛲᲁ.ᛵᛷᛶ(i, i2);
        if (ᲁᲈᲁᛶ(i3)) {
            int i4 = ᛴᛱᛲᛵ(i3);
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛸᛲᛵᲁ[i4])) {
                return new ᛷᛲᲈᛲ(new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ ^ i3, this.ᲈᛵᲇᛶ | i3, ᛶᛴᛵᲁ(i4, i3, i, obj, obj2, i2, null), null), 1);
            }
            if (ᛶᛱᛳᛸ(i4) != obj2) {
                Object[] objArr = this.ᛸᛲᛵᲁ;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                objArrCopyOf[i4 + 1] = obj2;
                return new ᛷᛲᲈᛲ(new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, objArrCopyOf, null), 0);
            }
        } else {
            if (!ᛸᛳᛱᛷ(i3)) {
                return new ᛷᛲᲈᛲ(new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ | i3, this.ᲈᛵᲇᛶ, ᛳᲁᛲᲁ.ᛸᛳᛶᲁ(this.ᛸᛲᛵᲁ, ᛴᛱᛲᛵ(i3), obj, obj2), null), 1);
            }
            int i5 = ᲈᛶᛱᛳ(i3);
            ᛳᲀᛳᲀ r14 = ᲁᛵᲀᛵ(i5);
            if (i2 == 30) {
                ᲇᛳᲇᛸ r15 = ᛲᛸᛸᛲ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, r14.ᛸᛲᛵᲁ.length), 2);
                int i6 = r15.ᛴᛱᛲᛵ;
                int i7 = r15.ᛲᛲᛸᲈ;
                int i8 = r15.ᲁᲈᲁᛶ;
                if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                    while (true) {
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, r14.ᛸᛲᛵᲁ[i6])) {
                            if (i6 == i7) {
                                r13 = new ᛷᛲᲈᛲ(new ᛳᲀᛳᲀ(0, 0, ᛳᲁᛲᲁ.ᛸᛳᛶᲁ(r14.ᛸᛲᛵᲁ, 0, obj, obj2), null), 1);
                                break;
                            }
                            i6 += i8;
                        } else {
                            if (obj2 != r14.ᛶᛱᛳᛸ(i6)) {
                                Object[] objArr2 = r14.ᛸᛲᛵᲁ;
                                Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                                objArrCopyOf2[i6 + 1] = obj2;
                                r13 = new ᛷᛲᲈᛲ(new ᛳᲀᛳᲀ(0, 0, objArrCopyOf2, null), 0);
                                break;
                            }
                            r13 = null;
                            break;
                        }
                    }
                } else {
                    r13 = new ᛷᛲᲈᛲ(new ᛳᲀᛳᲀ(0, 0, ᛳᲁᛲᲁ.ᛸᛳᛶᲁ(r14.ᛸᛲᛵᲁ, 0, obj, obj2), null), 1);
                    break;
                }
            } else {
                r13 = r14.ᛵᲇᛴᲇ(i, i2 + 5, obj, obj2);
            }
        }
        return null;
    }

    public final Object ᛶᛱᛳᛸ(int i) {
        return this.ᛸᛲᛵᲁ[i + 1];
    }

    public final ᛳᲀᛳᲀ ᛶᛲᲁᲀ(ᛳᲀᛳᲀ r28, int i, ᛲᛱᛷᲈ r30, ᲇᲁᛲᛳ r31) {
        ᛳᲀᛳᲀ r12;
        Object[] objArr;
        ᛳᲀᛳᲀ r5;
        if (this == r28) {
            r30.ᛶᛴᛵᲁ += ᲈᛵᲇᛶ();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            ᲀᛷᲇᛵ r2 = r31.ᛴᛱᛲᛵ;
            int i3 = r28.ᲈᛵᲇᛶ;
            Object[] objArr2 = this.ᛸᛲᛵᲁ;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + r28.ᛸᛲᛵᲁ.length);
            int length = this.ᛸᛲᛵᲁ.length;
            ᲇᛳᲇᛸ r6 = ᛲᛸᛸᛲ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, r28.ᛸᛲᛵᲁ.length), 2);
            int i4 = r6.ᛴᛱᛲᛵ;
            int i5 = r6.ᛲᛲᛸᲈ;
            int i6 = r6.ᲁᲈᲁᛶ;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (ᲇᛲᛲᛳ(r28.ᛸᛲᛵᲁ[i4])) {
                        r30.ᛶᛴᛵᲁ++;
                    } else {
                        Object[] objArr3 = r28.ᛸᛲᛵᲁ;
                        objArrCopyOf[length] = objArr3[i4];
                        objArrCopyOf[length + 1] = objArr3[i4 + 1];
                        length += 2;
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
            if (length != this.ᛸᛲᛵᲁ.length) {
                if (length == r28.ᛸᛲᛵᲁ.length) {
                    return r28;
                }
                return length == objArrCopyOf.length ? new ᛳᲀᛳᲀ(0, 0, objArrCopyOf, r2) : new ᛳᲀᛳᲀ(0, 0, Arrays.copyOf(objArrCopyOf, length), r2);
            }
        } else {
            int i7 = this.ᲈᛵᲇᛶ | r28.ᲈᛵᲇᛶ;
            int i8 = this.ᛶᛴᛵᲁ;
            int i9 = r28.ᛶᛴᛵᲁ;
            int i10 = (i8 ^ i9) & (~i7);
            int i11 = i8 & i9;
            int i12 = i10;
            while (i11 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i11);
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ[ᛴᛱᛲᛵ(iLowestOneBit)], r28.ᛸᛲᛵᲁ[r28.ᛴᛱᛲᛵ(iLowestOneBit)])) {
                    i12 |= iLowestOneBit;
                } else {
                    i7 |= iLowestOneBit;
                }
                i11 ^= iLowestOneBit;
            }
            if ((i7 & i12) != 0) {
                ᛲᲇᛵᲇ.ᲈᛵᲇᛶ("Check failed.");
            }
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r31.ᛴᛱᛲᛵ) && this.ᛶᛴᛵᲁ == i12 && this.ᲈᛵᲇᛶ == i7) {
                r12 = this;
            } else {
                r12 = new ᛳᲀᛳᲀ(i12, i7, new Object[Integer.bitCount(i7) + (Integer.bitCount(i12) << 1)], null);
            }
            int i13 = i7;
            int i14 = 0;
            while (i13 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i13);
                Object[] objArr4 = r12.ᛸᛲᛵᲁ;
                int length2 = (objArr4.length - 1) - i14;
                if (ᛸᛳᛱᛷ(iLowestOneBit2)) {
                    r5 = ᲁᛵᲀᛵ(ᲈᛶᛱᛳ(iLowestOneBit2));
                    if (r28.ᛸᛳᛱᛷ(iLowestOneBit2)) {
                        r5 = r5.ᛶᛲᲁᲀ(r28.ᲁᛵᲀᛵ(r28.ᲈᛶᛱᛳ(iLowestOneBit2)), i + 5, r30, r31);
                    } else if (r28.ᲁᲈᲁᛶ(iLowestOneBit2)) {
                        int i15 = r28.ᛴᛱᛲᛵ(iLowestOneBit2);
                        Object obj = r28.ᛸᛲᛵᲁ[i15];
                        Object obj2 = r28.ᛶᛱᛳᛸ(i15);
                        int i16 = r31.ᲀᛵᛵᲁ;
                        objArr = objArr4;
                        r5 = r5.ᲁᲈᛳᛸ(obj != null ? obj.hashCode() : i2, obj, obj2, i + 5, r31);
                        if (r31.ᲀᛵᛵᲁ == i16) {
                            r30.ᛶᛴᛵᲁ++;
                        }
                    }
                    objArr = objArr4;
                } else {
                    objArr = objArr4;
                    if (r28.ᛸᛳᛱᛷ(iLowestOneBit2)) {
                        ᛳᲀᛳᲀ r4 = r28.ᲁᛵᲀᛵ(r28.ᲈᛶᛱᛳ(iLowestOneBit2));
                        if (ᲁᲈᲁᛶ(iLowestOneBit2)) {
                            int i17 = ᛴᛱᛲᛵ(iLowestOneBit2);
                            Object obj3 = this.ᛸᛲᛵᲁ[i17];
                            int i18 = i + 5;
                            if (r4.ᛸᛲᛵᲁ(obj3 != null ? obj3.hashCode() : 0, i18, obj3)) {
                                r30.ᛶᛴᛵᲁ++;
                                r5 = r4;
                            } else {
                                r5 = r4.ᲁᲈᛳᛸ(obj3 != null ? obj3.hashCode() : 0, obj3, ᛶᛱᛳᛸ(i17), i18, r31);
                            }
                        } else {
                            r5 = r4;
                        }
                    } else {
                        int i19 = ᛴᛱᛲᛵ(iLowestOneBit2);
                        Object obj4 = this.ᛸᛲᛵᲁ[i19];
                        Object obj5 = ᛶᛱᛳᛸ(i19);
                        int i20 = r28.ᛴᛱᛲᛵ(iLowestOneBit2);
                        Object obj6 = r28.ᛸᛲᛵᲁ[i20];
                        r5 = ᲀᛵᛵᲁ(obj4 != null ? obj4.hashCode() : 0, obj4, obj5, obj6 != null ? obj6.hashCode() : 0, obj6, r28.ᛶᛱᛳᛸ(i20), i + 5, r31.ᛴᛱᛲᛵ);
                    }
                }
                objArr[length2] = r5;
                i14++;
                i13 ^= iLowestOneBit2;
                i2 = 0;
            }
            int i21 = 0;
            while (i12 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i12);
                int i22 = i21 << 1;
                boolean z = r28.ᲁᲈᲁᛶ(iLowestOneBit3);
                Object[] objArr5 = r12.ᛸᛲᛵᲁ;
                if (z) {
                    int i23 = r28.ᛴᛱᛲᛵ(iLowestOneBit3);
                    objArr5[i22] = r28.ᛸᛲᛵᲁ[i23];
                    objArr5[i22 + 1] = r28.ᛶᛱᛳᛸ(i23);
                    if (ᲁᲈᲁᛶ(iLowestOneBit3)) {
                        r30.ᛶᛴᛵᲁ++;
                    }
                } else {
                    int i24 = ᛴᛱᛲᛵ(iLowestOneBit3);
                    objArr5[i22] = this.ᛸᛲᛵᲁ[i24];
                    objArr5[i22 + 1] = ᛶᛱᛳᛸ(i24);
                }
                i21++;
                i12 ^= iLowestOneBit3;
            }
            if (!ᲇᛸᛵᛶ(r12)) {
                return r28.ᲇᛸᛵᛶ(r12) ? r28 : r12;
            }
        }
        return this;
    }

    public final Object[] ᛶᛴᛵᲁ(int i, int i2, int i3, Object obj, Object obj2, int i4, ᲀᛷᲇᛵ r16) {
        Object obj3 = this.ᛸᛲᛵᲁ[i];
        ᛳᲀᛳᲀ r12 = ᲀᛵᛵᲁ(obj3 != null ? obj3.hashCode() : 0, obj3, ᛶᛱᛳᛸ(i), i3, obj, obj2, i4 + 5, r16);
        int i5 = ᲈᛶᛱᛳ(i2);
        int i6 = i5 + 1;
        Object[] objArr = this.ᛸᛲᛵᲁ;
        Object[] objArr2 = new Object[objArr.length - 1];
        ᲁᲇᲁᲈ.ᛴᛸᲁᛷ(0, i, 6, objArr, objArr2);
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i, i + 2, i6, objArr, objArr2);
        objArr2[i5 - 1] = r12;
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i5, i6, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final ᛳᲀᛳᲀ ᛷᲈᛸᲀ(int i, ᲇᲁᛲᛳ r5) {
        r5.ᲇᛸᛵᛶ(r5.ᲀᛵᛵᲁ - 1);
        r5.ᲁᲈᲁᛶ = ᛶᛱᛳᛸ(i);
        Object[] objArr = this.ᛸᛲᛵᲁ;
        if (objArr.length == 2) {
            return null;
        }
        if (this.ᲇᛲᛲᛳ != r5.ᛴᛱᛲᛵ) {
            return new ᛳᲀᛳᲀ(0, 0, ᛳᲁᛲᲁ.ᛵᲇᛴᲇ(i, objArr), r5.ᛴᛱᛲᛵ);
        }
        this.ᛸᛲᛵᲁ = ᛳᲁᛲᲁ.ᛵᲇᛴᲇ(i, objArr);
        return this;
    }

    public final boolean ᛸᛲᛵᲁ(int i, int i2, Object obj) {
        int i3 = 1 << ᛳᲁᛲᲁ.ᛵᛷᛶ(i, i2);
        if (ᲁᲈᲁᛶ(i3)) {
            return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛸᛲᛵᲁ[ᛴᛱᛲᛵ(i3)]);
        }
        if (!ᛸᛳᛱᛷ(i3)) {
            return false;
        }
        ᛳᲀᛳᲀ r2 = ᲁᛵᲀᛵ(ᲈᛶᛱᛳ(i3));
        return i2 == 30 ? r2.ᲇᛲᛲᛳ(obj) : r2.ᛸᛲᛵᲁ(i, i2 + 5, obj);
    }

    public final boolean ᛸᛳᛱᛷ(int i) {
        return (this.ᲈᛵᲇᛶ & i) != 0;
    }

    public final ᛳᲀᛳᲀ ᛸᛳᛶᲁ(int i, ᛳᲀᛳᲀ r5, ᲀᛷᲇᛵ r6) {
        Object[] objArr = this.ᛸᛲᛵᲁ;
        if (objArr.length == 1 && r5.ᛸᛲᛵᲁ.length == 2 && r5.ᲈᛵᲇᛶ == 0) {
            r5.ᛶᛴᛵᲁ = this.ᲈᛵᲇᛶ;
            return r5;
        }
        if (this.ᲇᛲᛲᛳ == r6) {
            objArr[i] = r5;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = r5;
        return new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, objArrCopyOf, r6);
    }

    public final ᛳᲀᛳᲀ ᛸᛴᲈᛳ(int i, ᲀᛷᲇᛵ r11, int i2) {
        ᛳᲀᛳᲀ r12;
        int i3 = 1 << ᛳᲁᛲᲁ.ᛵᛷᛶ(i, i2);
        if (ᲁᲈᲁᛶ(i3)) {
            int i4 = ᛴᛱᛲᛵ(i3);
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r11, this.ᛸᛲᛵᲁ[i4])) {
                return this;
            }
            Object[] objArr = this.ᛸᛲᛵᲁ;
            if (objArr.length != 2) {
                return new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ ^ i3, this.ᲈᛵᲇᛶ, ᛳᲁᛲᲁ.ᛵᲇᛴᲇ(i4, objArr), null);
            }
        } else {
            if (!ᛸᛳᛱᛷ(i3)) {
                return this;
            }
            int i5 = ᲈᛶᛱᛳ(i3);
            ᛳᲀᛳᲀ r5 = ᲁᛵᲀᛵ(i5);
            if (i2 == 30) {
                ᲇᛳᲇᛸ r10 = ᛲᛸᛸᛲ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, r5.ᛸᛲᛵᲁ.length), 2);
                int i6 = r10.ᛴᛱᛲᛵ;
                int i7 = r10.ᛲᛲᛸᲈ;
                int i8 = r10.ᲁᲈᲁᛶ;
                if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                    while (true) {
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r11, r5.ᛸᛲᛵᲁ[i6])) {
                            if (i6 == i7) {
                                r12 = r5;
                                break;
                            }
                            i6 += i8;
                        } else {
                            Object[] objArr2 = r5.ᛸᛲᛵᲁ;
                            if (objArr2.length != 2) {
                                r12 = new ᛳᲀᛳᲀ(0, 0, ᛳᲁᛲᲁ.ᛵᲇᛴᲇ(i6, objArr2), null);
                                break;
                            }
                            r12 = null;
                            break;
                        }
                    }
                } else {
                    r12 = r5;
                    break;
                }
            } else {
                r12 = r5.ᛸᛴᲈᛳ(i, r11, i2 + 5);
            }
            if (r12 != null) {
                return r5 != r12 ? ᲈᛴᛱᲇ(i5, i3, r12) : this;
            }
            Object[] objArr3 = this.ᛸᛲᛵᲁ;
            if (objArr3.length != 1) {
                return new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ ^ i3, ᛳᲁᛲᲁ.ᛸᛴᲈᛳ(i5, objArr3), null);
            }
        }
        return null;
    }

    public final ᛳᲀᛳᲀ ᲁᛱᲇᛳ(int i, Object obj, int i2, ᲇᲁᛲᛳ r12) {
        ᛳᲀᛳᲀ r9;
        int i3 = 1 << ᛳᲁᛲᲁ.ᛵᛷᛶ(i, i2);
        if (ᲁᲈᲁᛶ(i3)) {
            int i4 = ᛴᛱᛲᛵ(i3);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛸᛲᛵᲁ[i4])) {
                return ᲇᲈᛱᛵ(i4, i3, r12);
            }
        } else if (ᛸᛳᛱᛷ(i3)) {
            int i5 = ᲈᛶᛱᛳ(i3);
            ᛳᲀᛳᲀ r3 = ᲁᛵᲀᛵ(i5);
            if (i2 == 30) {
                ᲇᛳᲇᛸ r10 = ᛲᛸᛸᛲ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, r3.ᛸᛲᛵᲁ.length), 2);
                int i6 = r10.ᛴᛱᛲᛵ;
                int i7 = r10.ᛲᛲᛸᲈ;
                int i8 = r10.ᲁᲈᲁᛶ;
                if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                    while (true) {
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, r3.ᛸᛲᛵᲁ[i6])) {
                            if (i6 == i7) {
                                r9 = r3;
                                break;
                            }
                            i6 += i8;
                        } else {
                            r9 = r3.ᛷᲈᛸᲀ(i6, r12);
                            break;
                        }
                    }
                } else {
                    r9 = r3;
                    break;
                }
            } else {
                r9 = r3.ᲁᛱᲇᛳ(i, obj, i2 + 5, r12);
            }
            return ᛵᛷᛶ(r3, r9, i5, i3, r12.ᛴᛱᛲᛵ);
        }
        return this;
    }

    public final ᛳᲀᛳᲀ ᲁᛵᲀᛵ(int i) {
        return (ᛳᲀᛳᲀ) this.ᛸᛲᛵᲁ[i];
    }

    public final ᛳᲀᛳᲀ ᲁᲈᛳᛸ(int i, Object obj, Object obj2, int i2, ᲇᲁᛲᛳ r15) {
        ᲇᲁᛲᛳ r5;
        ᛳᲀᛳᲀ r14;
        int i3 = 1 << ᛳᲁᛲᲁ.ᛵᛷᛶ(i, i2);
        boolean z = ᲁᲈᲁᛶ(i3);
        ᲀᛷᲇᛵ r2 = this.ᲇᛲᛲᛳ;
        if (z) {
            int i4 = ᛴᛱᛲᛵ(i3);
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛸᛲᛵᲁ[i4])) {
                r15.ᲇᛸᛵᛶ(r15.ᲀᛵᛵᲁ + 1);
                ᲀᛷᲇᛵ r9 = r15.ᛴᛱᛲᛵ;
                if (r2 != r9) {
                    return new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ ^ i3, this.ᲈᛵᲇᛶ | i3, ᛶᛴᛵᲁ(i4, i3, i, obj, obj2, i2, r9), r9);
                }
                this.ᛸᛲᛵᲁ = ᛶᛴᛵᲁ(i4, i3, i, obj, obj2, i2, r9);
                this.ᛶᛴᛵᲁ ^= i3;
                this.ᲈᛵᲇᛶ |= i3;
                return this;
            }
            r15.ᲁᲈᲁᛶ = ᛶᛱᛳᛸ(i4);
            if (ᛶᛱᛳᛸ(i4) == obj2) {
                return this;
            }
            if (r2 == r15.ᛴᛱᛲᛵ) {
                this.ᛸᛲᛵᲁ[i4 + 1] = obj2;
                return this;
            }
            r15.ᛸᛳᛱᛷ++;
            Object[] objArr = this.ᛸᛲᛵᲁ;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[i4 + 1] = obj2;
            return new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, objArrCopyOf, r15.ᛴᛱᛲᛵ);
        }
        if (!ᛸᛳᛱᛷ(i3)) {
            r15.ᲇᛸᛵᛶ(r15.ᲀᛵᛵᲁ + 1);
            ᲀᛷᲇᛵ r10 = r15.ᛴᛱᛲᛵ;
            int i5 = ᛴᛱᛲᛵ(i3);
            Object[] objArr2 = this.ᛸᛲᛵᲁ;
            if (r2 != r10) {
                return new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ | i3, this.ᲈᛵᲇᛶ, ᛳᲁᛲᲁ.ᛸᛳᛶᲁ(objArr2, i5, obj, obj2), r10);
            }
            this.ᛸᛲᛵᲁ = ᛳᲁᛲᲁ.ᛸᛳᛶᲁ(objArr2, i5, obj, obj2);
            this.ᛶᛴᛵᲁ |= i3;
            return this;
        }
        int i6 = ᲈᛶᛱᛳ(i3);
        ᛳᲀᛳᲀ r0 = ᲁᛵᲀᛵ(i6);
        if (i2 == 30) {
            ᲇᛳᲇᛸ r12 = ᛲᛸᛸᛲ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, r0.ᛸᛲᛵᲁ.length), 2);
            int i7 = r12.ᛴᛱᛲᛵ;
            int i8 = r12.ᛲᛲᛸᲈ;
            int i9 = r12.ᲁᲈᲁᛶ;
            if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
                while (true) {
                    if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, r0.ᛸᛲᛵᲁ[i7])) {
                        if (i7 == i8) {
                            r15.ᲇᛸᛵᛶ(r15.ᲀᛵᛵᲁ + 1);
                            r14 = new ᛳᲀᛳᲀ(0, 0, ᛳᲁᛲᲁ.ᛸᛳᛶᲁ(r0.ᛸᛲᛵᲁ, 0, obj, obj2), r15.ᛴᛱᛲᛵ);
                            break;
                        }
                        i7 += i9;
                    } else {
                        r15.ᲁᲈᲁᛶ = r0.ᛶᛱᛳᛸ(i7);
                        if (r0.ᲇᛲᛲᛳ != r15.ᛴᛱᛲᛵ) {
                            r15.ᛸᛳᛱᛷ++;
                            Object[] objArr3 = r0.ᛸᛲᛵᲁ;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                            objArrCopyOf2[i7 + 1] = obj2;
                            r14 = new ᛳᲀᛳᲀ(0, 0, objArrCopyOf2, r15.ᛴᛱᛲᛵ);
                            break;
                        }
                        r0.ᛸᛲᛵᲁ[i7 + 1] = obj2;
                        r14 = r0;
                        break;
                    }
                }
            } else {
                r15.ᲇᛸᛵᛶ(r15.ᲀᛵᛵᲁ + 1);
                r14 = new ᛳᲀᛳᲀ(0, 0, ᛳᲁᛲᲁ.ᛸᛳᛶᲁ(r0.ᛸᛲᛵᲁ, 0, obj, obj2), r15.ᛴᛱᛲᛵ);
                break;
            }
            r5 = r15;
        } else {
            r5 = r15;
            r14 = r0.ᲁᲈᛳᛸ(i, obj, obj2, i2 + 5, r5);
        }
        return r0 == r14 ? this : ᛸᛳᛶᲁ(i6, r14, r5.ᛴᛱᛲᛵ);
    }

    public final boolean ᲁᲈᲁᛶ(int i) {
        return (this.ᛶᛴᛵᲁ & i) != 0;
    }

    public final boolean ᲇᛲᛲᛳ(Object obj) {
        ᲇᛳᲇᛸ r0 = ᛲᛸᛸᛲ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, this.ᛸᛲᛵᲁ.length), 2);
        int i = r0.ᛴᛱᛲᛵ;
        int i2 = r0.ᛲᛲᛸᲈ;
        int i3 = r0.ᲁᲈᲁᛶ;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, this.ᛸᛲᛵᲁ[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean ᲇᛸᛵᛶ(ᛳᲀᛳᲀ r7) {
        if (this == r7) {
            return true;
        }
        if (this.ᲈᛵᲇᛶ != r7.ᲈᛵᲇᛶ || this.ᛶᛴᛵᲁ != r7.ᛶᛴᛵᲁ) {
            return false;
        }
        int length = this.ᛸᛲᛵᲁ.length;
        for (int i = 0; i < length; i++) {
            if (this.ᛸᛲᛵᲁ[i] != r7.ᛸᛲᛵᲁ[i]) {
                return false;
            }
        }
        return true;
    }

    public final ᛳᲀᛳᲀ ᲇᲈᛱᛵ(int i, int i2, ᲇᲁᛲᛳ r6) {
        r6.ᲇᛸᛵᛶ(r6.ᲀᛵᛵᲁ - 1);
        r6.ᲁᲈᲁᛶ = ᛶᛱᛳᛸ(i);
        Object[] objArr = this.ᛸᛲᛵᲁ;
        if (objArr.length == 2) {
            return null;
        }
        if (this.ᲇᛲᛲᛳ != r6.ᛴᛱᛲᛵ) {
            return new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ ^ i2, this.ᲈᛵᲇᛶ, ᛳᲁᛲᲁ.ᛵᲇᛴᲇ(i, objArr), r6.ᛴᛱᛲᛵ);
        }
        this.ᛸᛲᛵᲁ = ᛳᲁᛲᲁ.ᛵᲇᛴᲇ(i, objArr);
        this.ᛶᛴᛵᲁ ^= i2;
        return this;
    }

    public final ᛳᲀᛳᲀ ᲈᛴᛱᲇ(int i, int i2, ᛳᲀᛳᲀ r11) {
        Object[] objArr = r11.ᛸᛲᛵᲁ;
        if (objArr.length != 2 || r11.ᲈᛵᲇᛶ != 0) {
            Object[] objArr2 = this.ᛸᛲᛵᲁ;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = r11;
            return new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, objArrCopyOf, null);
        }
        if (this.ᛸᛲᛵᲁ.length == 1) {
            r11.ᛶᛴᛵᲁ = this.ᲈᛵᲇᛶ;
            return r11;
        }
        int i3 = ᛴᛱᛲᛵ(i2);
        Object[] objArr3 = this.ᛸᛲᛵᲁ;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i + 2, i + 1, objArr3.length, objArrCopyOf2, objArrCopyOf2);
        ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i3 + 2, i3, i, objArrCopyOf2, objArrCopyOf2);
        objArrCopyOf2[i3] = obj;
        objArrCopyOf2[i3 + 1] = obj2;
        return new ᛳᲀᛳᲀ(this.ᛶᛴᛵᲁ ^ i2, this.ᲈᛵᲇᛶ ^ i2, objArrCopyOf2, null);
    }

    public final int ᲈᛵᲇᛶ() {
        if (this.ᲈᛵᲇᛶ == 0) {
            return this.ᛸᛲᛵᲁ.length / 2;
        }
        int iBitCount = Integer.bitCount(this.ᛶᛴᛵᲁ);
        int length = this.ᛸᛲᛵᲁ.length;
        for (int i = iBitCount << 1; i < length; i++) {
            iBitCount += ᲁᛵᲀᛵ(i).ᲈᛵᲇᛶ();
        }
        return iBitCount;
    }

    public final int ᲈᛶᛱᛳ(int i) {
        return (this.ᛸᛲᛵᲁ.length - 1) - Integer.bitCount(this.ᲈᛵᲇᛶ & (i - 1));
    }
}

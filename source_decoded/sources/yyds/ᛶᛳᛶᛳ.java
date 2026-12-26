package yyds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛳᛶᛳ implements Iterable, ᛸᛱᛳᛸ {
    public static final ᛶᛳᛶᛳ ᲀᛵᛵᲁ = new ᛶᛳᛶᛳ(0, 0, 0, null);
    public final long ᛲᛲᛸᲈ;
    public final long ᛴᛱᛲᛵ;
    public final long[] ᛸᛳᛱᛷ;
    public final long ᲁᲈᲁᛶ;

    public ᛶᛳᛶᛳ(long j, long j2, long j3, long[] jArr) {
        this.ᛴᛱᛲᛵ = j;
        this.ᛲᛲᛸᲈ = j2;
        this.ᲁᲈᲁᛶ = j3;
        this.ᛸᛳᛱᛷ = jArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ᛶᛵᲈ.ᲁᛵᲀᛵ(new ᛷᲀᲀᲈ(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) obj.toString());
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }

    public final ᛶᛳᛶᛳ ᛶᛴᛵᲁ(ᛶᛳᛶᛳ r20) {
        long[] jArr;
        ᛶᛳᛶᛳ r0 = this;
        ᛶᛳᛶᛳ r2 = ᲀᛵᛵᲁ;
        if (r20 == r2) {
            return r0;
        }
        if (r0 == r2) {
            return r2;
        }
        long j = r20.ᲁᲈᲁᛶ;
        long j2 = r20.ᲁᲈᲁᛶ;
        long[] jArr2 = r20.ᛸᛳᛱᛷ;
        long j3 = r20.ᛲᛲᛸᲈ;
        long j4 = r20.ᛴᛱᛲᛵ;
        long j5 = r0.ᲁᲈᲁᛶ;
        if (j == j5 && jArr2 == (jArr = r0.ᛸᛳᛱᛷ)) {
            return new ᛶᛳᛶᛳ(r0.ᛴᛱᛲᛵ & (~j4), r0.ᛲᛲᛸᲈ & (~j3), j5, jArr);
        }
        if (jArr2 != null) {
            for (long j6 : jArr2) {
                r0 = r0.ᲈᛵᲇᛶ(j6);
            }
        }
        if (j3 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j3) != 0) {
                    r0 = r0.ᲈᛵᲇᛶ(((long) i) + j2);
                }
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    r0 = r0.ᲈᛵᲇᛶ(((long) i2) + j2 + 64);
                }
            }
        }
        return r0;
    }

    public final ᛶᛳᛶᛳ ᛸᛲᛵᲁ(ᛶᛳᛶᛳ r23) {
        ᛶᛳᛶᛳ r5;
        long[] jArr;
        ᛶᛳᛶᛳ r0 = this;
        ᛶᛳᛶᛳ r2 = ᲀᛵᛵᲁ;
        if (r23 == r2) {
            return r0;
        }
        if (r0 == r2) {
            return r23;
        }
        long j = r23.ᲁᲈᲁᛶ;
        long j2 = r23.ᲁᲈᲁᛶ;
        long[] jArr2 = r23.ᛸᛳᛱᛷ;
        long j3 = r23.ᛲᛲᛸᲈ;
        long j4 = r23.ᛴᛱᛲᛵ;
        long j5 = r0.ᲁᲈᲁᛶ;
        long j6 = r0.ᛲᛲᛸᲈ;
        long j7 = r0.ᛴᛱᛲᛵ;
        if (j == j5 && jArr2 == (jArr = r0.ᛸᛳᛱᛷ)) {
            return new ᛶᛳᛶᛳ(j7 | j4, j6 | j3, j5, jArr);
        }
        long[] jArr3 = r0.ᛸᛳᛱᛷ;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j8 : jArr2) {
                    r0 = r0.ᲇᛸᛵᛶ(j8);
                }
            }
            if (j3 != 0) {
                for (int i = 0; i < 64; i++) {
                    if (((1 << i) & j3) != 0) {
                        r0 = r0.ᲇᛸᛵᛶ(((long) i) + j2);
                    }
                }
            }
            if (j4 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j4) != 0) {
                        r0 = r0.ᲇᛸᛵᛶ(((long) i2) + j2 + 64);
                    }
                }
            }
            return r0;
        }
        if (jArr3 != null) {
            r5 = r23;
            for (long j9 : jArr3) {
                r5 = r5.ᲇᛸᛵᛶ(j9);
            }
        } else {
            r5 = r23;
        }
        long j10 = r0.ᲁᲈᲁᛶ;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    r5 = r5.ᲇᛸᛵᛶ(((long) i3) + j10);
                }
            }
        }
        if (j7 != 0) {
            for (int i4 = 0; i4 < 64; i4++) {
                if (((1 << i4) & j7) != 0) {
                    r5 = r5.ᲇᛸᛵᛶ(((long) i4) + j10 + 64);
                }
            }
        }
        return r5;
    }

    public final boolean ᲇᛲᛲᛳ(long j) {
        long[] jArr;
        long j2 = j - this.ᲁᲈᲁᛶ;
        if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j2, 0L) >= 0 && ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j2, 64L) < 0) {
            return ((1 << ((int) j2)) & this.ᛲᛲᛸᲈ) != 0;
        }
        if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j2, 64L) < 0 || ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j2, 128L) >= 0) {
            return ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j2, 0L) <= 0 && (jArr = this.ᛸᛳᛱᛷ) != null && ᛴᛸᛳᛶ.ᲁᲈᲁᛶ(j, jArr) >= 0;
        }
        return ((1 << (((int) j2) + (-64))) & this.ᛴᛱᛲᛵ) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0149  */
    public final ᛶᛳᛶᛳ ᲇᛸᛵᛶ(long j) {
        long[] jArr;
        long j2;
        long j3;
        long[] jArr2;
        long[] jArr3;
        int i;
        ᛳᛶᲀ r13;
        long j4 = this.ᲁᲈᲁᛶ;
        long j5 = j - j4;
        long j6 = 0;
        int i2 = ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j5, 0L);
        long j7 = this.ᛲᛲᛸᲈ;
        if (i2 < 0 || ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j5, 64L) >= 0) {
            int i3 = ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j5, 64L);
            long j8 = this.ᛴᛱᛲᛵ;
            int i4 = 64;
            if (i3 < 0 || ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j5, 128L) >= 0) {
                int i5 = ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j5, 128L);
                long[] jArr4 = this.ᛸᛳᛱᛷ;
                if (i5 < 0) {
                    if (jArr4 == null) {
                        return new ᛶᛳᛶᛳ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, new long[]{j});
                    }
                    int i6 = ᛴᛸᛳᛶ.ᲁᲈᲁᛶ(j, jArr4);
                    if (i6 < 0) {
                        int i7 = -(i6 + 1);
                        int length = jArr4.length;
                        long[] jArr5 = new long[length + 1];
                        ᲁᲇᲁᲈ.ᲁᛳᛵᲀ(jArr4, jArr5, 0, 0, i7);
                        ᲁᲇᲁᲈ.ᲁᛳᛵᲀ(jArr4, jArr5, i7 + 1, i7, length);
                        jArr5[i7] = j;
                        return new ᛶᛳᛶᛳ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, jArr5);
                    }
                } else if (!ᲇᛲᛲᛳ(j)) {
                    long j9 = ((j + 1) / 64) << 6;
                    if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j9, 0L) < 0) {
                        j9 = 9223372036854775680L;
                    }
                    long j10 = j8;
                    ᲁᲀᛵᲀ r5 = null;
                    while (true) {
                        if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j4, j9) >= 0) {
                            jArr = null;
                            j2 = j4;
                            j3 = j7;
                            break;
                        }
                        if (j7 != j6) {
                            if (r5 == null) {
                                r5 = new ᲁᲀᛵᲀ();
                                if (jArr4 != null) {
                                    long[] jArrCopyOf = Arrays.copyOf(jArr4, jArr4.length);
                                    jArr = null;
                                    r13 = new ᛳᛶᲀ(jArrCopyOf.length);
                                    int i8 = r13.ᲈᛵᲇᛶ;
                                    if (i8 < 0) {
                                        ᲀᛵᛴᛶ.ᛶᲈᛸ("");
                                        throw null;
                                    }
                                    j3 = j6;
                                    if (jArrCopyOf.length != 0) {
                                        int length2 = jArrCopyOf.length + i8;
                                        long[] jArrCopyOf2 = r13.ᛶᛴᛵᲁ;
                                        if (jArrCopyOf2.length < length2) {
                                            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, Math.max(length2, (jArrCopyOf2.length * 3) / 2));
                                            r13.ᛶᛴᛵᲁ = jArrCopyOf2;
                                        }
                                        int i9 = r13.ᲈᛵᲇᛶ;
                                        if (i8 != i9) {
                                            ᲁᲇᲁᲈ.ᲁᛳᛵᲀ(jArrCopyOf2, jArrCopyOf2, jArrCopyOf.length + i8, i8, i9);
                                        }
                                        System.arraycopy(jArrCopyOf, 0, jArrCopyOf2, i8, jArrCopyOf.length);
                                        r13.ᲈᛵᲇᛶ += jArrCopyOf.length;
                                    }
                                } else {
                                    j3 = j6;
                                    jArr = null;
                                    r13 = new ᛳᛶᲀ();
                                }
                                r5.ᛴᛱᛲᛵ = r13;
                            } else {
                                j3 = j6;
                                jArr = null;
                            }
                            i = i4;
                            for (int i10 = 0; i10 < i; i10++) {
                                if (((1 << i10) & j7) != j3) {
                                    ((ᛳᛶᲀ) r5.ᛴᛱᛲᛵ).ᛶᛴᛵᲁ(((long) i10) + j4);
                                }
                            }
                        } else {
                            j3 = j6;
                            i = i4;
                            jArr = null;
                        }
                        if (j10 == j3) {
                            j2 = j9;
                            break;
                        }
                        j4 += 64;
                        i4 = i;
                        j7 = j10;
                        j6 = j3;
                        j10 = j6;
                    }
                    if (r5 == null) {
                        jArr2 = jArr4;
                    } else {
                        ᛳᛶᲀ r0 = (ᛳᛶᲀ) r5.ᛴᛱᛲᛵ;
                        int i11 = r0.ᲈᛵᲇᛶ;
                        if (i11 == 0) {
                            jArr3 = jArr;
                        } else {
                            long[] jArr6 = new long[i11];
                            long[] jArr7 = r0.ᛶᛴᛵᲁ;
                            for (int i12 = 0; i12 < i11; i12++) {
                                jArr6[i12] = jArr7[i12];
                            }
                            jArr3 = jArr6;
                        }
                        if (jArr3 != null) {
                            jArr2 = jArr3;
                        } else {
                            jArr2 = jArr4;
                        }
                    }
                    return new ᛶᛳᛶᛳ(j10, j3, j2, jArr2).ᲇᛸᛵᛶ(j);
                }
            } else {
                long j11 = 1 << (((int) j5) - 64);
                if ((j8 & j11) == 0) {
                    return new ᛶᛳᛶᛳ(j8 | j11, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ);
                }
            }
        } else {
            long j12 = 1 << ((int) j5);
            if ((j7 & j12) == 0) {
                return new ᛶᛳᛶᛳ(this.ᛴᛱᛲᛵ, j7 | j12, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ);
            }
        }
        return this;
    }

    public final ᛶᛳᛶᛳ ᲈᛵᲇᛶ(long j) {
        long[] jArr;
        int i;
        long[] jArr2;
        long j2 = j - this.ᲁᲈᲁᛶ;
        if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j2, 0L) >= 0 && ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j2, 64L) < 0) {
            long j3 = 1 << ((int) j2);
            long j4 = this.ᛲᛲᛸᲈ;
            if ((j4 & j3) != 0) {
                return new ᛶᛳᛶᛳ(this.ᛴᛱᛲᛵ, j4 & (~j3), this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ);
            }
        } else if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j2, 64L) >= 0 && ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j2, 128L) < 0) {
            long j5 = 1 << (((int) j2) - 64);
            long j6 = this.ᛴᛱᛲᛵ;
            if ((j6 & j5) != 0) {
                return new ᛶᛳᛶᛳ(j6 & (~j5), this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ);
            }
        } else if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j2, 0L) < 0 && (jArr = this.ᛸᛳᛱᛷ) != null && (i = ᛴᛸᛳᛶ.ᲁᲈᲁᛶ(j, jArr)) >= 0) {
            int length = jArr.length;
            int i2 = length - 1;
            if (i2 == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i2];
                if (i > 0) {
                    ᲁᲇᲁᲈ.ᲁᛳᛵᲀ(jArr, jArr3, 0, 0, i);
                }
                if (i < i2) {
                    ᲁᲇᲁᲈ.ᲁᛳᛵᲀ(jArr, jArr3, i, i + 1, length);
                }
                jArr2 = jArr3;
            }
            return new ᛶᛳᛶᛳ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, jArr2);
        }
        return this;
    }
}

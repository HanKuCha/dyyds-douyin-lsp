package yyds;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᲁᲈᲇ {
    public static final ᛲᛸᛱᲇ ᛲᛲᛸᲈ;
    public static final ᛱᛴᛴᛸ ᛴᛱᛲᛵ;
    public static final ᲁᛳᛸᛷ ᛷᲈᛸᲀ;
    public static ᛶᛳᛶᛳ ᛸᛲᛵᲁ;
    public static List ᛸᛳᛱᛷ;
    public static final ᛴᛵᛴᛱ ᲀᛵᛵᲁ;
    public static List ᲁᲈᲁᛶ;
    public static long ᲇᛸᛵᛶ;
    public static final ᛳᛵᲀᛸ ᛶᛴᛵᲁ = new ᛳᛵᲀᛸ(3);
    public static final ᲁᛴᛱᛵ ᲈᛵᲇᛶ = new ᲁᛴᛱᛵ((byte) 7);
    public static final Object ᲇᛲᛲᛳ = new Object();

    static {
        byte b = 7;
        ᛶᛳᛶᛳ r5 = ᛶᛳᛶᛳ.ᲀᛵᛵᲁ;
        ᛸᛲᛵᲁ = r5;
        ᲇᛸᛵᛶ = 2L;
        ᛱᛴᛴᛸ r0 = new ᛱᛴᛴᛸ();
        r0.ᲇᛲᛲᛳ = new long[16];
        r0.ᛸᛲᛵᲁ = new int[16];
        int[] iArr = new int[16];
        int i = 0;
        while (i < 16) {
            int i2 = i + 1;
            iArr[i] = i2;
            i = i2;
        }
        r0.ᲇᛸᛵᛶ = iArr;
        ᛴᛱᛲᛵ = r0;
        ᛲᛸᛱᲇ r1 = new ᛲᛸᛱᲇ(b);
        r1.ᲇᛲᛲᛳ = new int[16];
        r1.ᛸᛲᛵᲁ = new ᛳᛸᛳᲁ[16];
        ᛲᛲᛸᲈ = r1;
        ᛶᛳᛲᲇ r2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        ᲁᲈᲁᛶ = r2;
        ᛸᛳᛱᛷ = r2;
        long j = ᲇᛸᛵᛶ;
        ᲇᛸᛵᛶ = 1 + j;
        ᛴᛵᛴᛱ r3 = new ᛴᛵᛴᛱ(j, r5, null, new ᛱᛵᛳᲇ((byte) 29));
        ᛸᛲᛵᲁ = ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(r3.ᲈᛵᲇᛶ);
        ᲀᛵᛵᲁ = r3;
        ᛷᲈᛸᲀ = new ᲁᛳᛸᛷ(0);
    }

    public static final ᛶᛶᛶᲁ ᛲᛲᛸᲈ(ᛶᛶᛶᲁ r3, ᛷᛳᲇᛲ r4) {
        ᛶᛶᛶᲁ r5;
        ᛶᛶᛶᲁ r0 = ᛸᛳᛶᲁ(r3, r4.ᛲᛲᛸᲈ(), r4.ᛸᛲᛵᲁ());
        if (r0 != null) {
            return r0;
        }
        synchronized (ᲇᛲᛲᛳ) {
            r5 = ᛸᛳᛶᲁ(r3, r4.ᛲᛲᛸᲈ(), r4.ᛸᛲᛵᲁ());
        }
        if (r5 != null) {
            return r5;
        }
        ᛵᛷᛶ();
        throw null;
    }

    public static final boolean ᛲᛴᲁᛷ(ᛵᛶᛷᲀ r15) {
        ᛶᛶᛶᲁ r7;
        long j = ᲇᛸᛵᛶ;
        ᛱᛴᛴᛸ r3 = ᛴᛱᛲᛵ;
        if (r3.ᛶᛴᛵᲁ > 0) {
            j = ((long[]) r3.ᲇᛲᛲᛳ)[0];
        }
        ᛶᛶᛶᲁ r4 = null;
        ᛶᛶᛶᲁ r5 = null;
        int i = 0;
        for (ᛶᛶᛶᲁ r0 = r15.ᛶᛴᛵᲁ(); r0 != null; r0 = r0.ᲈᛵᲇᛶ) {
            long j2 = r0.ᛶᛴᛵᲁ;
            if (j2 != 0) {
                if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j2, j) >= 0) {
                    i++;
                } else if (r4 == null) {
                    i++;
                    r4 = r0;
                } else {
                    if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(r0.ᛶᛴᛵᲁ, r4.ᛶᛴᛵᲁ) < 0) {
                        r7 = r4;
                        r4 = r0;
                    } else {
                        r7 = r0;
                    }
                    if (r5 == null) {
                        r5 = r15.ᛶᛴᛵᲁ();
                        ᛶᛶᛶᲁ r8 = r5;
                        while (true) {
                            if (r5 == null) {
                                r5 = r8;
                                break;
                            }
                            if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(r5.ᛶᛴᛵᲁ, j) >= 0) {
                                break;
                            }
                            if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(r8.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) < 0) {
                                r8 = r5;
                            }
                            r5 = r5.ᲈᛵᲇᛶ;
                        }
                    }
                    r4.ᛶᛴᛵᲁ = 0L;
                    r4.ᛶᛴᛵᲁ(r5);
                    r4 = r7;
                }
            }
        }
        return i > 1;
    }

    public static final ᛶᛶᛶᲁ ᛴᛱᛲᛵ(ᛶᛶᛶᲁ r4) {
        ᛶᛶᛶᲁ r5;
        ᛷᛳᲇᛲ r0 = ᲁᲈᲁᛶ();
        ᛶᛶᛶᲁ r1 = ᛸᛳᛶᲁ(r4, r0.ᛲᛲᛸᲈ(), r0.ᛸᛲᛵᲁ());
        if (r1 != null) {
            return r1;
        }
        synchronized (ᲇᛲᛲᛳ) {
            ᛷᛳᲇᛲ r2 = ᲁᲈᲁᛶ();
            r5 = ᛸᛳᛶᲁ(r4, r2.ᛲᛲᛸᲈ(), r2.ᛸᛲᛵᲁ());
        }
        if (r5 != null) {
            return r5;
        }
        ᛵᛷᛶ();
        throw null;
    }

    public static final void ᛵᛷᛶ() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final Object ᛵᲇᛴᲇ(ᛴᛵᛴᛱ r6, ᲀᛸᲁᛱ r7) {
        long j = r6.ᲈᛵᲇᛶ;
        Object obj = r7.ᲁᲈᲁᛶ(ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(j));
        long j2 = ᲇᛸᛵᛶ;
        ᲇᛸᛵᛶ = 1 + j2;
        ᛶᛳᛶᛳ r0 = ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(j);
        ᛸᛲᛵᲁ = r0;
        r6.ᲈᛵᲇᛶ = j2;
        r6.ᛶᛴᛵᲁ = r0;
        r6.ᛲᛲᛸᲈ = 0;
        r6.ᲁᲈᲁᛶ = null;
        r6.ᛲᛴᲁᛷ();
        ᛸᛲᛵᲁ = ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(j2);
        return obj;
    }

    public static final HashMap ᛶᛲᲁᲀ(long j, ᛷᲁᛷᛳ r24, ᛶᛳᛶᛳ r25) {
        long[] jArr;
        ᛶᛳᛶᛳ r21;
        long[] jArr2;
        int i;
        int i2;
        ᛶᛶᛶᲁ r0;
        ᛷᛲᛱᲇ r1 = r24.ᛶᛱᛳᛸ();
        if (r1 != null) {
            long j2 = r24.ᛲᛲᛸᲈ();
            ᛶᛳᛶᛳ r4 = r24.ᛸᛲᛵᲁ().ᲇᛸᛵᛶ(j2).ᛸᛲᛵᲁ(r24.ᲀᛵᛵᲁ);
            Object[] objArr = r1.ᲈᛵᲇᛶ;
            long[] jArr3 = r1.ᛶᛴᛵᲁ;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i3 = 0;
                HashMap map = null;
                while (true) {
                    long j3 = jArr3[i3];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8;
                        int i5 = 8 - ((~(i3 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j3 & 255) < 128) {
                                ᛵᛶᛷᲀ r2 = (ᛵᛶᛷᲀ) objArr[(i3 << 3) + i6];
                                ᛶᛶᛶᲁ r8 = r2.ᛶᛴᛵᲁ();
                                jArr2 = jArr3;
                                i = i4;
                                i2 = i6;
                                ᛶᛶᛶᲁ r5 = ᛸᛳᛶᲁ(r8, j, r25);
                                if (r5 != null && (r0 = ᛸᛳᛶᲁ(r8, j2, r4)) != null && !r5.equals(r0)) {
                                    ᛶᛶᛶᲁ r6 = ᛸᛳᛶᲁ(r8, j2, r24.ᛸᛲᛵᲁ());
                                    if (r6 == null) {
                                        ᛵᛷᛶ();
                                        throw null;
                                    }
                                    ᛶᛶᛶᲁ r3 = r2.ᲈᛵᲇᛶ(r0, r5, r6);
                                    if (r3 == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(r5, r3);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                i = i4;
                                i2 = i6;
                            }
                            j3 >>= i;
                            i6 = i2 + 1;
                            i4 = i;
                            jArr3 = jArr2;
                            r4 = r4;
                        }
                        jArr = jArr3;
                        r21 = r4;
                        if (i5 != i4) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        r21 = r4;
                    }
                    if (i3 == length) {
                        return map;
                    }
                    i3++;
                    jArr3 = jArr;
                    r4 = r21;
                }
            }
        }
        return null;
    }

    public static final ᛶᛳᛶᛳ ᛶᛴᛵᲁ(ᛶᛳᛶᛳ r2, long j, long j2) {
        while (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j, j2) < 0) {
            r2 = r2.ᲇᛸᛵᛶ(j);
            j++;
        }
        return r2;
    }

    public static final ᛶᛶᛶᲁ ᛷᲈᛸᲀ(ᛶᛶᛶᲁ r10, ᛵᛶᛷᲀ r11) {
        long j = ᲇᛸᛵᛶ;
        ᛱᛴᛴᛸ r3 = ᛴᛱᛲᛵ;
        if (r3.ᛶᛴᛵᲁ > 0) {
            j = ((long[]) r3.ᲇᛲᛲᛳ)[0];
        }
        long j2 = j - 1;
        ᛶᛶᛶᲁ r4 = null;
        ᛶᛶᛶᲁ r5 = null;
        for (ᛶᛶᛶᲁ r0 = r11.ᛶᛴᛵᲁ(); r0 != null; r0 = r0.ᲈᛵᲇᛶ) {
            long j3 = r0.ᛶᛴᛵᲁ;
            if (j3 != 0) {
                if (j3 != 0 && ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j3, j2) <= 0 && !ᛶᛳᛶᛳ.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ(j3)) {
                    if (r5 != null) {
                        if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(r0.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) >= 0) {
                            r4 = r5;
                            break;
                        }
                        break;
                    }
                    r5 = r0;
                }
            }
            r4 = r0;
            break;
        }
        if (r4 != null) {
            r4.ᛶᛴᛵᲁ = Long.MAX_VALUE;
            return r4;
        }
        ᛶᛶᛶᲁ r12 = r10.ᲈᛵᲇᛶ(Long.MAX_VALUE);
        r12.ᲈᛵᲇᛶ = r11.ᛶᛴᛵᲁ();
        r11.ᲇᛲᛲᛳ(r12);
        return r12;
    }

    public static final void ᛸᛲᛵᲁ() {
        ᛲᛸᛱᲇ r0 = ᛲᛲᛸᲈ;
        int i = r0.ᲈᛵᲇᛶ;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            ᛳᛸᛳᲁ r6 = ((ᛳᛸᛳᲁ[]) r0.ᛸᛲᛵᲁ)[i2];
            Object obj = r6 != null ? r6.get() : null;
            if (obj != null && ᛲᛴᲁᛷ((ᛵᛶᛷᲀ) obj)) {
                if (i3 != i2) {
                    ((ᛳᛸᛳᲁ[]) r0.ᛸᛲᛵᲁ)[i3] = r6;
                    int[] iArr = (int[]) r0.ᲇᛲᛲᛳ;
                    iArr[i3] = iArr[i2];
                }
                i3++;
            }
            i2++;
        }
        for (int i4 = i3; i4 < i; i4++) {
            ((ᛳᛸᛳᲁ[]) r0.ᛸᛲᛵᲁ)[i4] = null;
            ((int[]) r0.ᲇᛲᛲᛳ)[i4] = 0;
        }
        if (i3 != i) {
            r0.ᲈᛵᲇᛶ = i3;
        }
    }

    public static final ᲀᛸᲁᛱ ᛸᛳᛱᛷ(ᲀᛸᲁᛱ r1, ᲀᛸᲁᛱ r2, boolean z) {
        if (!z) {
            r2 = null;
        }
        if (r1 == null || r2 == null || r1 == r2) {
            return r1 == null ? r2 : r1;
        }
        return new ᛳᛳᛲᛸ(r1, r2, (byte) 0);
    }

    public static final ᛶᛶᛶᲁ ᛸᛳᛶᲁ(ᛶᛶᛶᲁ r6, long j, ᛶᛳᛶᛳ r9) {
        ᛶᛶᛶᲁ r1 = null;
        while (r6 != null) {
            long j2 = r6.ᛶᛴᛵᲁ;
            if (j2 != 0 && ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(j2, j) <= 0 && !r9.ᲇᛲᛲᛳ(j2) && (r1 == null || ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(r1.ᛶᛴᛵᲁ, r6.ᛶᛴᛵᲁ) < 0)) {
                r1 = r6;
            }
            r6 = r6.ᲈᛵᲇᛶ;
        }
        if (r1 != null) {
            return r1;
        }
        return null;
    }

    public static final void ᛸᛴᲈᛳ(ᛷᛳᲇᛲ r3) {
        long j;
        if (ᛸᛲᛵᲁ.ᲇᛲᛲᛳ(r3.ᛲᛲᛸᲈ())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: snapshotId=");
        sb.append(r3.ᛲᛲᛸᲈ());
        sb.append(", disposed=");
        sb.append(r3.ᲇᛲᛲᛳ);
        sb.append(", applied=");
        ᛷᲁᛷᛳ r4 = r3 instanceof ᛷᲁᛷᛳ ? (ᛷᲁᛷᛳ) r3 : null;
        sb.append(r4 != null ? Boolean.valueOf(r4.ᛶᛲᲁᲀ) : "read-only");
        sb.append(", lowestPin=");
        synchronized (ᲇᛲᛲᛳ) {
            ᛱᛴᛴᛸ r1 = ᛴᛱᛲᛵ;
            j = r1.ᛶᛴᛵᲁ > 0 ? ((long[]) r1.ᲇᛲᛲᛳ)[0] : -1L;
        }
        sb.append(j);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final ᲀᛸᲁᛱ ᲀᛵᛵᲁ(ᲀᛸᲁᛱ r2, ᲀᛸᲁᛱ r3) {
        if (r2 == null || r3 == null || r2 == r3) {
            return r2 == null ? r3 : r2;
        }
        return new ᛳᛳᛲᛸ(r2, r3, (byte) 1);
    }

    public static final ᛶᛶᛶᲁ ᲁᛱᲇᛳ(ᛶᛶᛶᲁ r4, ᛶᛴᛸᲈ r5, ᛷᛳᲇᛲ r6, ᛶᛶᛶᲁ r7) {
        ᛶᛶᛶᲁ r8;
        if (r6.ᛴᛱᛲᛵ()) {
            r6.ᲁᛱᲇᛳ(r5);
        }
        long j = r6.ᛲᛲᛸᲈ();
        if (r7.ᛶᛴᛵᲁ == j) {
            return r7;
        }
        synchronized (ᲇᛲᛲᛳ) {
            r8 = ᛷᲈᛸᲀ(r4, r5);
        }
        r8.ᛶᛴᛵᲁ = j;
        if (r7.ᛶᛴᛵᲁ != 1) {
            r6.ᲁᛱᲇᛳ(r5);
        }
        return r8;
    }

    public static final ᛶᛶᛶᲁ ᲁᛵᲀᛵ(ᛶᛶᛶᲁ r3, ᛵᛶᛷᲀ r4) {
        ᛶᛶᛶᲁ r5;
        ᛷᛳᲇᛲ r0 = ᲁᲈᲁᛶ();
        ᲀᛸᲁᛱ r1 = r0.ᲇᛸᛵᛶ();
        if (r1 != null) {
            r1.ᲁᲈᲁᛶ(r4);
        }
        ᛶᛶᛶᲁ r6 = ᛸᛳᛶᲁ(r3, r0.ᛲᛲᛸᲈ(), r0.ᛸᛲᛵᲁ());
        if (r6 != null) {
            return r6;
        }
        synchronized (ᲇᛲᛲᛳ) {
            ᛷᛳᲇᛲ r2 = ᲁᲈᲁᛶ();
            r5 = ᛸᛳᛶᲁ(r4.ᛶᛴᛵᲁ(), r2.ᛲᛲᛸᲈ(), r2.ᛸᛲᛵᲁ());
            if (r5 == null) {
                ᛵᛷᛶ();
                throw null;
            }
        }
        return r5;
    }

    public static final void ᲁᲈᛳᛸ(ᛷᛳᲇᛲ r1, ᛵᛶᛷᲀ r2) {
        r1.ᲈᛶᛱᛳ(r1.ᲁᲈᲁᛶ() + 1);
        ᲀᛸᲁᛱ r3 = r1.ᛸᛳᛱᛷ();
        if (r3 != null) {
            r3.ᲁᲈᲁᛶ(r2);
        }
    }

    public static final ᛷᛳᲇᛲ ᲁᲈᲁᛶ() {
        ᛷᛳᲇᛲ r0 = (ᛷᛳᲇᛲ) ᲈᛵᲇᛶ.ᛲᛴᲁᛷ();
        return r0 == null ? ᲀᛵᛵᲁ : r0;
    }

    public static final void ᲇᛲᛲᛳ() {
        ᲈᛵᲇᛶ(ᛶᛴᛵᲁ);
    }

    public static final ᛷᛳᲇᛲ ᲇᛸᛵᛶ(ᛷᛳᲇᛲ r8, ᲀᛸᲁᛱ r9, boolean z) {
        boolean z2 = r8 instanceof ᛷᲁᛷᛳ;
        if (z2 || r8 == null) {
            return new ᲁᛵᲇᛸ(z2 ? (ᛷᲁᛷᛳ) r8 : null, r9, null, false, z);
        }
        return new ᛴᛳᛱᲈ(r8, r9, false, z);
    }

    public static final void ᲇᲈᛱᛵ(ᛵᛶᛷᲀ r10) {
        if (ᛲᛴᲁᛷ(r10)) {
            ᛲᛸᛱᲇ r0 = ᛲᛲᛸᲈ;
            int i = r0.ᲈᛵᲇᛶ;
            int iIdentityHashCode = System.identityHashCode(r10);
            int i2 = -1;
            if (i > 0) {
                int i3 = r0.ᲈᛵᲇᛶ - 1;
                int i4 = 0;
                while (true) {
                    if (i4 <= i3) {
                        int i5 = (i4 + i3) >>> 1;
                        int i6 = ((int[]) r0.ᲇᛲᛲᛳ)[i5];
                        if (i6 >= iIdentityHashCode) {
                            if (i6 <= iIdentityHashCode) {
                                ᛳᛸᛳᲁ r5 = ((ᛳᛸᛳᲁ[]) r0.ᛸᛲᛵᲁ)[i5];
                                if (r10 == (r5 != null ? r5.get() : null)) {
                                    i2 = i5;
                                    break;
                                }
                                int i7 = i5 - 1;
                                while (true) {
                                    if (-1 >= i7 || ((int[]) r0.ᲇᛲᛲᛳ)[i7] != iIdentityHashCode) {
                                        i5++;
                                        int i8 = r0.ᲈᛵᲇᛶ;
                                        while (true) {
                                            if (i5 >= i8) {
                                                i2 = -(r0.ᲈᛵᲇᛶ + 1);
                                                break;
                                            }
                                            if (((int[]) r0.ᲇᛲᛲᛳ)[i5] != iIdentityHashCode) {
                                                i2 = -(i5 + 1);
                                                break;
                                            }
                                            ᛳᛸᛳᲁ r6 = ((ᛳᛸᛳᲁ[]) r0.ᛸᛲᛵᲁ)[i5];
                                            if ((r6 != null ? r6.get() : null) == r10) {
                                                i2 = i5;
                                                break;
                                            }
                                            i5++;
                                        }
                                    } else {
                                        ᛳᛸᛳᲁ r8 = ((ᛳᛸᛳᲁ[]) r0.ᛸᛲᛵᲁ)[i7];
                                        if ((r8 != null ? r8.get() : null) == r10) {
                                            i2 = i7;
                                            break;
                                        }
                                        i7--;
                                    }
                                }
                            } else {
                                i3 = i5 - 1;
                            }
                        } else {
                            i4 = i5 + 1;
                        }
                    } else {
                        i2 = -(i4 + 1);
                        break;
                    }
                }
                if (i2 >= 0) {
                    return;
                }
            }
            int i9 = -(i2 + 1);
            ᛳᛸᛳᲁ[] r7 = (ᛳᛸᛳᲁ[]) r0.ᛸᛲᛵᲁ;
            int length = r7.length;
            if (i == length) {
                int i10 = length << 1;
                ᛳᛸᛳᲁ[] r9 = new ᛳᛸᛳᲁ[i10];
                int[] iArr = new int[i10];
                int i11 = i9 + 1;
                System.arraycopy(r7, i9, r9, i11, i - i9);
                System.arraycopy((ᛳᛸᛳᲁ[]) r0.ᛸᛲᛵᲁ, 0, r9, 0, i9);
                ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i11, i9, i, (int[]) r0.ᲇᛲᛲᛳ, iArr);
                ᲁᲇᲁᲈ.ᛶᛵ(0, i9, 6, (int[]) r0.ᲇᛲᛲᛳ, iArr);
                r0.ᛸᛲᛵᲁ = r9;
                r0.ᲇᛲᛲᛳ = iArr;
            } else {
                int i12 = i9 + 1;
                System.arraycopy(r7, i9, r7, i12, i - i9);
                int[] iArr2 = (int[]) r0.ᲇᛲᛲᛳ;
                ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i12, i9, i, iArr2, iArr2);
            }
            ((ᛳᛸᛳᲁ[]) r0.ᛸᛲᛵᲁ)[i9] = new ᛳᛸᛳᲁ(r10);
            ((int[]) r0.ᲇᛲᛲᛳ)[i9] = iIdentityHashCode;
            r0.ᲈᛵᲇᛶ++;
        }
    }

    public static final ᛶᛶᛶᲁ ᲈᛴᛱᲇ(ᛶᛶᛶᲁ r7, ᛵᛶᛷᲀ r8, ᛷᛳᲇᛲ r9) {
        ᛶᛶᛶᲁ r4;
        if (r9.ᛴᛱᛲᛵ()) {
            r9.ᲁᛱᲇᛳ(r8);
        }
        long j = r9.ᛲᛲᛸᲈ();
        ᛶᛶᛶᲁ r10 = ᛸᛳᛶᲁ(r7, j, r9.ᛸᛲᛵᲁ());
        if (r10 == null) {
            ᛵᛷᛶ();
            throw null;
        }
        if (r10.ᛶᛴᛵᲁ == r9.ᛲᛲᛸᲈ()) {
            return r10;
        }
        synchronized (ᲇᛲᛲᛳ) {
            r4 = ᛸᛳᛶᲁ(r8.ᛶᛴᛵᲁ(), j, r9.ᛸᛲᛵᲁ());
            if (r4 == null) {
                ᛵᛷᛶ();
                throw null;
            }
            if (r4.ᛶᛴᛵᲁ != j) {
                ᛶᛶᛶᲁ r0 = ᛷᲈᛸᲀ(r4, r8);
                r0.ᛶᛴᛵᲁ(r4);
                r0.ᛶᛴᛵᲁ = r9.ᛲᛲᛸᲈ();
                r4 = r0;
            }
        }
        if (r10.ᛶᛴᛵᲁ != 1) {
            r9.ᲁᛱᲇᛳ(r8);
        }
        return r4;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0088 A[LOOP:1: B:27:0x0051->B:37:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x008b A[EDGE_INSN: B:54:0x008b->B:38:0x008b BREAK  A[LOOP:1: B:27:0x0051->B:37:0x0088], SYNTHETIC] */
    public static final Object ᲈᛵᲇᛶ(ᲀᛸᲁᛱ r15) {
        ᛷᛲᛱᲇ r2;
        Object obj;
        ᛴᛵᛴᛱ r0 = ᲀᛵᛵᲁ;
        synchronized (ᲇᛲᛲᛳ) {
            r2 = r0.ᲁᲈᲁᛶ;
            if (r2 != null) {
                ᛷᲈᛸᲀ.addAndGet(1);
            }
            obj = ᛵᲇᛴᲇ(r0, r15);
        }
        if (r2 != null) {
            try {
                List list = ᲁᲈᲁᛶ;
                ᲀᛱᛵᛳ r5 = new ᲀᛱᛵᛳ(r2);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((ᛶᲀᲇᲁ) list.get(i)).ᛴᛱᛲᛵ(r5, r0);
                }
                ᛷᲈᛸᲀ.addAndGet(-1);
            } catch (Throwable th) {
                ᛷᲈᛸᲀ.addAndGet(-1);
                throw th;
            }
        }
        synchronized (ᲇᛲᛲᛳ) {
            ᛸᛲᛵᲁ();
            if (r2 != null) {
                Object[] objArr = r2.ᲈᛵᲇᛶ;
                long[] jArr = r2.ᛶᛴᛵᲁ;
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
                                    ᲇᲈᛱᛵ((ᛵᛶᛷᲀ) objArr[(i2 << 3) + i4]);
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
            }
        }
        return obj;
    }

    public static final void ᲈᛶᛱᛳ(int i) {
        ᛱᛴᛴᛸ r0 = ᛴᛱᛲᛵ;
        int i2 = ((int[]) r0.ᲇᛸᛵᛶ)[i];
        r0.ᲇᛲᛲᛳ(i2, r0.ᛶᛴᛵᲁ - 1);
        r0.ᛶᛴᛵᲁ--;
        long[] jArr = (long[]) r0.ᲇᛲᛲᛳ;
        long j = jArr[i2];
        int i3 = i2;
        while (i3 > 0) {
            int i4 = ((i3 + 1) >> 1) - 1;
            if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(jArr[i4], j) <= 0) {
                break;
            }
            r0.ᲇᛲᛲᛳ(i4, i3);
            i3 = i4;
        }
        long[] jArr2 = (long[]) r0.ᲇᛲᛲᛳ;
        int i5 = r0.ᛶᛴᛵᲁ >> 1;
        while (i2 < i5) {
            int i6 = (i2 + 1) << 1;
            int i7 = i6 - 1;
            if (i6 < r0.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(jArr2[i6], jArr2[i7]) < 0) {
                if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(jArr2[i6], jArr2[i2]) >= 0) {
                    break;
                }
                r0.ᲇᛲᛲᛳ(i6, i2);
                i2 = i6;
            } else {
                if (ᛸᲁᛴᛵ.ᛷᲈᛸᲀ(jArr2[i7], jArr2[i2]) >= 0) {
                    break;
                }
                r0.ᲇᛲᛲᛳ(i7, i2);
                i2 = i7;
            }
        }
        ((int[]) r0.ᲇᛸᛵᛶ)[i] = r0.ᲈᛵᲇᛶ;
        r0.ᲈᛵᲇᛶ = i;
    }
}

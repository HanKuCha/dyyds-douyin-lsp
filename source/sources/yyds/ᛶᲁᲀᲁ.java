package yyds;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲁᲀᲁ {
    public final ᛴᛴᛸᛷ ᛱᛸᛷᛸ;
    public final ᛷᛲᛴᛵ ᛲᛲᛸᲈ;
    public int[] ᛲᛴᲁᛷ;
    public int ᛲᲀᛳᛶ;
    public final ᛸᛸᲁᛸ ᛳᲁᲇ;
    public final ᛵᛳᛱᛴ ᛴᛱᛲᛵ;
    public ᛶᲀᲁᛲ ᛴᛸᲁᛷ;
    public ᲁᲁᛶ ᛵᛱᛲᛴ;
    public boolean ᛵᛷᛶ;
    public ᛲᛶᲀ ᛵᛸᛵᛴ;
    public final ᲁᲇᛷᛱ ᛶᛱᛸᛲ;
    public int ᛶᛲᲁᲀ;
    public ᛵᛳᛱᛴ ᛶᛲᲈᲈ;
    public final ᲁᛴᛱᛵ ᛶᛴᛵᲁ;
    public ᛷᛲᲀᛴ ᛶᛵ;
    public long ᛶᛷᛷᛶ;
    public ᲁᛳᲁᛵ ᛶᲈᛸ;
    public boolean ᛷᲀᛴᛱ;
    public int ᛷᲈᛸᲀ;
    public final ᛵᛱᛸᛳ ᛸᛲᛵᲁ;
    public boolean ᛸᛲᲁᲀ;
    public boolean ᛸᛳᛶᲁ;
    public ᛱᛲᛱᲀ ᛸᛴᲈᛳ;
    public ᛲᲀᛱᛱ ᲀᛱᛶ;
    public ᛲᲁᲇᲈ ᲀᛵᛵᲁ;
    public boolean ᲀᲈᛳᲁ;
    public ᛱᛵᲇᛱ ᲁᛱᲀᲈ;
    public ᛷᛳᲁᛵ ᲁᛳᛵᲀ;
    public int ᲁᛵᛵᛶ;
    public int ᲁᲈᛳᛸ;
    public final ᲇᛸᲇᛶ ᲁᲈᲁᛶ;
    public final ᛷᲇᲈᲇ ᲇᛱᲈᛵ;
    public final ᛲᛶᲀ ᲇᛲᛲᛳ;
    public final ArrayList ᲇᛵᲀᛷ;
    public final ᛵᛳᛱᛴ ᲇᛸᛵᛶ;
    public boolean ᲇᲀᛴᛸ;
    public ᛸᲁᲁᲁ ᲇᲈᛱᛵ;
    public boolean ᲇᲈᛷᲈ;
    public boolean ᲈᛴᛱᲇ;
    public final ᛸᲈᛸᲀ ᲈᛵᲇᛶ;
    public final ArrayList ᛸᛳᛱᛷ = new ArrayList();
    public final ᛸᛶᲇᲁ ᲁᛱᲇᛳ = new ᛸᛶᲇᲁ();
    public final ArrayList ᲁᛵᲀᛵ = new ArrayList();
    public final ᛸᛶᲇᲁ ᲈᛶᛱᛳ = new ᛸᛶᲇᲁ();
    public ᲁᲁᛶ ᛵᲇᛴᲇ = ᲁᲁᛶ.ᛸᛳᛱᛷ;
    public final ᛸᛶᲇᲁ ᛶᛱᛳᛸ = new ᛸᛶᲇᲁ();
    public int ᛳᲈᲁᛲ = -1;

    public ᛶᲁᲀᲁ(ᲁᛴᛱᛵ r1, ᛸᲈᛸᲀ r2, ᛲᛶᲀ r3, ᛵᛱᛸᛳ r4, ᛵᛳᛱᛴ r5, ᛵᛳᛱᛴ r6, ᛷᛲᛴᛵ r7, ᲇᛸᲇᛶ r8) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = r5;
        this.ᛴᛱᛲᛵ = r6;
        this.ᛲᛲᛸᲈ = r7;
        this.ᲁᲈᲁᛶ = r8;
        this.ᲇᲀᛴᛸ = r2.ᲇᛸᛵᛶ() || r2.ᲇᛲᛲᛳ();
        this.ᛱᛸᛷᛸ = new ᛴᛴᛸᛷ(this, (byte) 0);
        this.ᲇᛵᲀᛷ = new ArrayList();
        ᲁᛳᲁᛵ r9 = r3.ᲇᛲᛲᛳ();
        r9.ᲇᛲᛲᛳ();
        this.ᛶᲈᛸ = r9;
        ᛲᛶᲀ r10 = new ᛲᛶᲀ();
        if (r2.ᲇᛸᛵᛶ()) {
            r10.ᲈᛵᲇᛶ();
        }
        if (r2.ᲇᛲᛲᛳ()) {
            r10.ᲇᲈᛱᛵ = new ᛱᛲᛱᲀ();
        }
        this.ᛵᛸᛵᛴ = r10;
        ᛱᛵᲇᛱ r11 = r10.ᛸᛲᛵᲁ();
        r11.ᲇᛸᛵᛶ(true);
        this.ᲁᛱᲀᲈ = r11;
        this.ᲇᛱᲈᛵ = new ᛷᲇᲈᲇ(this, r5);
        ᲁᛳᲁᛵ r12 = this.ᛵᛸᛵᛴ.ᲇᛲᛲᛳ();
        try {
            ᛷᛳᲁᛵ r13 = r12.ᛶᛴᛵᲁ(0);
            r12.ᲇᛲᛲᛳ();
            this.ᲁᛳᛵᲀ = r13;
            this.ᛶᛵ = new ᛷᛲᲀᛴ();
            this.ᛳᲁᲇ = new ᛸᛸᲁᛸ(this);
            ᲁᲇᛷᛱ r14 = r2.ᛸᛳᛱᛷ();
            ᲁᲇᛷᛱ r15 = ᛳᲈᲁᛲ();
            this.ᛶᛱᛸᛲ = r14.ᲇᲀᛴᛸ(r15 == null ? ᛲᛲᲈᛶ.ᛴᛱᛲᛵ : r15);
        } catch (Throwable th) {
            r12.ᲇᛲᛲᛳ();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0191  */
    /* JADX WARN: Code duplicated, block: B:129:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0186  */
    /* JADX WARN: Code duplicated, block: B:97:0x0188  */
    public static final int ᲁᛳᛵᲀ(ᛶᲁᲀᲁ r19, int i, boolean z, int i2) throws Throwable {
        int i3;
        boolean z2;
        int i4;
        long[] jArr;
        int i5;
        int i6;
        ᲁᛳᲁᛵ r18;
        ᲁᛳᲁᛵ r2 = r19.ᛶᲈᛸ;
        int i7 = 0;
        if (r2.ᲀᛵᛵᲁ(i)) {
            int i8 = r2.ᛸᛳᛱᛷ(i);
            Object obj = r2.ᲇᲈᛱᛵ(r2.ᲈᛵᲇᛶ, i);
            if (i8 == 206 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, ᛱᛶᛲᛵ.ᲇᛸᛵᛶ)) {
                Object obj2 = r2.ᲁᲈᲁᛶ(i, 0);
                ᛷᲇᛸᛲ r3 = obj2 instanceof ᛷᲇᛸᛲ ? (ᛷᲇᛸᛲ) obj2 : null;
                ᲀᛴᛲᛴ r4 = r3 != null ? r3.ᛶᛴᛵᲁ : null;
                ᛱᛵᲈᛴ r7 = r4 instanceof ᛱᛵᲈᛴ ? (ᛱᛵᲈᛴ) r4 : null;
                if (r7 != null) {
                    ᛷᛲᛱᲇ r5 = r7.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ;
                    Object[] objArr = r5.ᲈᛵᲇᛶ;
                    long[] jArr2 = r5.ᛶᛴᛵᲁ;
                    int length = jArr2.length - 2;
                    if (length >= 0) {
                        int i9 = 0;
                        while (true) {
                            long j = jArr2[i9];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i10 = 8;
                                int i11 = 8 - ((~(i9 - length)) >>> 31);
                                int i12 = i7;
                                while (i12 < i11) {
                                    if ((255 & j) < 128) {
                                        ᛶᲁᲀᲁ r14 = (ᛶᲁᲀᲁ) objArr[(i9 << 3) + i12];
                                        ᛲᛶᲀ r15 = r14.ᲇᛲᛲᛳ;
                                        if (r15.ᛲᛲᛸᲈ <= 0 || (r15.ᛴᛱᛲᛵ[1] & 67108864) == 0) {
                                            i6 = i7;
                                        } else {
                                            ᲇᛸᲇᛶ r6 = r14.ᲁᲈᲁᛶ;
                                            synchronized (r6.ᛸᛳᛱᛷ) {
                                                try {
                                                    r6.ᛲᛴᲁᛷ();
                                                    ᛴᲀᛶᛷ r12 = r6.ᲁᛵᲀᛵ;
                                                    r6.ᲁᛵᲀᛵ = ᛱᛵᲀᛸ.ᛶᛲᲁᲀ();
                                                    try {
                                                        r6.ᲇᲈᛷᲈ.ᛸᲁᲈᲀ(r12);
                                                    } catch (Throwable th) {
                                                        r6.ᲁᛵᲀᛵ = r12;
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                            ᛵᛳᛱᛴ r8 = new ᛵᛳᛱᛴ();
                                            r14.ᛶᛲᲈᲈ = r8;
                                            ᲁᛳᲁᛵ r9 = r14.ᲇᛲᛲᛳ.ᲇᛲᛲᛳ();
                                            try {
                                                r14.ᛶᲈᛸ = r9;
                                                ᛷᲇᲈᲇ r13 = r14.ᲇᛱᲈᛵ;
                                                ᛵᛳᛱᛴ r16 = r13.ᲈᛵᲇᛶ;
                                                try {
                                                    r13.ᲈᛵᲇᛶ = r8;
                                                    r14.ᲇᛱᲈᛵ(0);
                                                    ᛷᲇᲈᲇ r10 = r14.ᲇᛱᲈᛵ;
                                                    r10.ᲈᛵᲇᛶ();
                                                    try {
                                                        if (r10.ᲇᛲᛲᛳ) {
                                                            r18 = r9;
                                                            try {
                                                                r10.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᛷᲈᲇ.ᲇᛲᛲᛳ);
                                                                if (r10.ᲇᛲᛲᛳ) {
                                                                    r10.ᛸᛲᛵᲁ(false);
                                                                    r10.ᛸᛲᛵᲁ(false);
                                                                    r10.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᲀᛴᛷᲈ.ᲇᛲᛲᛳ);
                                                                    i6 = 0;
                                                                    r10.ᲇᛲᛲᛳ = false;
                                                                }
                                                                r13.ᲈᛵᲇᛶ = r16;
                                                                r18.ᲇᛲᛲᛳ();
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                r13.ᲈᛵᲇᛶ = r16;
                                                                throw th;
                                                            }
                                                        } else {
                                                            r18 = r9;
                                                        }
                                                        r13.ᲈᛵᲇᛶ = r16;
                                                        r18.ᲇᛲᛲᛳ();
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        r18.ᲇᛲᛲᛳ();
                                                        throw th;
                                                    }
                                                    i6 = 0;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    r18 = r9;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                r18 = r9;
                                            }
                                        }
                                        r19.ᲈᛵᲇᛶ.ᛲᛴᲁᛷ(r14.ᲁᲈᲁᛶ);
                                    } else {
                                        jArr2 = jArr2;
                                        i6 = i7;
                                        i10 = i10;
                                    }
                                    j >>= i10;
                                    i12++;
                                    i10 = i10;
                                    i7 = i6;
                                    jArr2 = jArr2;
                                }
                                jArr = jArr2;
                                i5 = i7;
                                if (i11 != i10) {
                                    break;
                                }
                            } else {
                                jArr = jArr2;
                                i5 = i7;
                            }
                            if (i9 == length) {
                                break;
                            }
                            i9++;
                            i7 = i5;
                            jArr2 = jArr;
                        }
                    }
                }
                return r2.ᛲᛴᲁᛷ(i);
            }
            i3 = 1;
            if (!r2.ᲁᲈᛳᛸ(i)) {
                return r2.ᛲᛴᲁᛷ(i);
            }
        } else {
            i3 = 1;
            if (r2.ᛸᛲᛵᲁ(i)) {
                int i13 = r2.ᲈᛵᲇᛶ[(i * 5) + 3] + i;
                int i14 = 0;
                for (int i15 = i + 1; i15 < i13; i15 += r2.ᲈᛵᲇᛶ[(i15 * 5) + 3]) {
                    boolean z3 = r2.ᲁᲈᛳᛸ(i15);
                    if (z3) {
                        r19.ᲇᛱᲈᛵ.ᲇᛲᛲᛳ();
                        ᛷᲇᲈᲇ r11 = r19.ᲇᛱᲈᛵ;
                        Object obj3 = r2.ᲁᛱᲇᛳ(i15);
                        r11.ᲇᛲᛲᛳ();
                        r11.ᲁᲈᲁᛶ.add(obj3);
                    } else {
                        if (!z) {
                            z2 = false;
                        }
                        if (z3) {
                            i4 = 0;
                        } else {
                            i4 = i2 + i14;
                        }
                        i14 += ᲁᛳᛵᲀ(r19, i15, z2, i4);
                        if (z3) {
                            r19.ᲇᛱᲈᛵ.ᲇᛲᛲᛳ();
                            r19.ᲇᛱᲈᛵ.ᛶᛴᛵᲁ();
                        }
                    }
                    z2 = true;
                    if (z3) {
                        i4 = 0;
                    } else {
                        i4 = i2 + i14;
                    }
                    i14 += ᲁᛳᛵᲀ(r19, i15, z2, i4);
                    if (z3) {
                        r19.ᲇᛱᲈᛵ.ᲇᛲᛲᛳ();
                        r19.ᲇᛱᲈᛵ.ᛶᛴᛵᲁ();
                    }
                }
                if (!r2.ᲁᲈᛳᛸ(i)) {
                    return i14;
                }
            } else if (!r2.ᲁᲈᛳᛸ(i)) {
                return r2.ᛲᛴᲁᛷ(i);
            }
        }
        return i3;
    }

    public final Object ᛱᛸᛷᛸ() {
        boolean z = this.ᛸᛲᲁᲀ;
        ᛴᛶᛲᲀ r1 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        if (!z) {
            Object obj = this.ᛶᲈᛸ.ᛶᛲᲁᲀ();
            if (!this.ᲇᲈᛷᲈ || (obj instanceof ᛷᛱᛶᲇ)) {
                return obj;
            }
        } else if (this.ᛸᛳᛶᲁ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("A call to createNode(), emitNode() or useNode() expected");
            return r1;
        }
        return r1;
    }

    public final void ᛲᛲᛱᲀ(Object obj) {
        if (this.ᛸᛲᲁᲀ) {
            ᛱᛵᲇᛱ r6 = this.ᲁᛱᲀᲈ;
            if (r6.ᲁᛱᲇᛳ <= 0 || r6.ᛸᛳᛱᛷ == r6.ᛷᲈᛸᲀ) {
                r6.ᲇᛵᲀᛷ(obj);
                return;
            }
            ᛱᛲᛱᲀ r0 = r6.ᲁᛵᲀᛵ;
            if (r0 == null) {
                r0 = new ᛱᛲᛱᲀ();
            }
            r6.ᲁᛵᲀᛵ = r0;
            int i = r6.ᛸᛴᲈᛳ;
            Object obj2 = r0.ᲈᛵᲇᛶ(i);
            if (obj2 == null) {
                obj2 = new ᛸᛱᛴᛸ();
                r0.ᛲᛲᛸᲈ(i, obj2);
            }
            ((ᛸᛱᛴᛸ) obj2).ᛶᛴᛵᲁ(obj);
            return;
        }
        ᲁᛳᲁᛵ r1 = this.ᛶᲈᛸ;
        boolean z = r1.ᲁᛱᲇᛳ;
        ᛷᲇᲈᲇ r2 = this.ᲇᛱᲈᛵ;
        if (!z) {
            ᛷᛳᲁᛵ r7 = r1.ᛶᛴᛵᲁ(r1.ᛸᛳᛱᛷ);
            ᛸᛳᛶᛶ r3 = r2.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
            r3.ᛶᛲᲈᲈ(ᛲᛳᛲᛲ.ᲇᛲᛲᛳ);
            ᛸᛴᛷᛷ.ᛳᲈᲁᛲ(r3, 0, r7, 1, obj);
            return;
        }
        int i2 = (r1.ᲁᲈᛳᛸ - ᛵᲈᛲᲈ.ᛸᛲᛵᲁ(r1.ᲈᛵᲇᛶ, r1.ᛸᛳᛱᛷ)) - 1;
        if (r2.ᛶᛴᛵᲁ.ᛶᲈᛸ.ᛸᛳᛱᛷ - r2.ᛴᛱᛲᛵ >= 0) {
            r2.ᛸᛲᛵᲁ(true);
            ᛸᛳᛶᛶ r8 = r2.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
            r8.ᛶᛲᲈᲈ(ᛴᛸᛳᲇ.ᛲᛲᛸᲈ);
            ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r8, 0, obj);
            r8.ᛲᛲᛸᲈ[r8.ᲁᲈᲁᛶ - r8.ᲇᛸᛵᛶ[r8.ᛴᛱᛲᛵ - 1].ᛶᛴᛵᲁ] = i2;
            return;
        }
        ᲁᛳᲁᛵ r9 = this.ᛶᲈᛸ;
        ᛷᛳᲁᛵ r10 = r9.ᛶᛴᛵᲁ(r9.ᛸᛳᛱᛷ);
        ᛸᛳᛶᛶ r4 = r2.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
        r4.ᛶᛲᲈᲈ(ᛴᛸᛳᲇ.ᛴᛱᛲᛵ);
        ᛸᛴᛷᛷ.ᛳᲈᲁᛲ(r4, 0, obj, 1, r10);
        r4.ᛲᛲᛸᲈ[r4.ᲁᲈᲁᛶ - r4.ᲇᛸᛵᛶ[r4.ᛴᛱᛲᛵ - 1].ᛶᛴᛵᲁ] = i2;
    }

    public final boolean ᛲᛲᛸᲈ(boolean z) {
        Object obj = ᛱᛸᛷᛸ();
        if ((obj instanceof Boolean) && z == ((Boolean) obj).booleanValue()) {
            return false;
        }
        ᛲᛲᛱᲀ(Boolean.valueOf(z));
        return true;
    }

    public final void ᛲᛴᲁᛷ(int i, int i2) {
        if (i <= 0 || i == i2) {
            return;
        }
        ᛲᛴᲁᛷ(this.ᛶᲈᛸ.ᛵᛷᛶ(i), i2);
        if (this.ᛶᲈᛸ.ᲁᲈᛳᛸ(i)) {
            Object obj = this.ᛶᲈᛸ.ᲁᛱᲇᛳ(i);
            ᛷᲇᲈᲇ r1 = this.ᲇᛱᲈᛵ;
            r1.ᲇᛲᛲᛳ();
            r1.ᲁᲈᲁᛶ.add(obj);
        }
    }

    public final boolean ᛲᲀᛳᛶ() {
        ᛸᛳᲇᲇ r1;
        return (this.ᛸᛲᲁᲀ || this.ᲇᲈᛷᲈ || this.ᲈᛴᛱᲇ || (r1 = ᛶᛱᛳᛸ()) == null || (r1.ᲈᛵᲇᛶ & 8) != 0) ? false : true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void ᛲᲁᛷᛶ() {
        this.ᛶᛲᲁᲀ = 0;
        this.ᛶᲈᛸ = this.ᲇᛲᛲᛳ.ᲇᛲᛲᛳ();
        ᛸᛲᲁᲀ(100, 0, null, null);
        ᛸᲈᛸᲀ r1 = this.ᲈᛵᲇᛶ;
        r1.ᛵᛷᛶ();
        ᲁᲁᛶ r3 = r1.ᲁᲈᲁᛶ();
        this.ᛶᛱᛳᛸ.ᲇᛲᛲᛳ(this.ᲈᛴᛱᲇ ? 1 : 0);
        this.ᲈᛴᛱᲇ = ᛴᛱᛲᛵ(r3);
        this.ᛵᛱᛲᛴ = null;
        if (!this.ᛵᛷᛶ) {
            this.ᛵᛷᛶ = r1.ᛸᛲᛵᲁ();
        }
        boolean z = this.ᲇᲀᛴᛸ;
        if (!z) {
            z = r1.ᲇᛸᛵᛶ();
            this.ᲇᲀᛴᛸ = z;
        }
        if (z) {
            r3 = r3.ᲈᛵᲇᛶ(ᲁᲀᲇᲈ.ᛶᛴᛵᲁ, new ᛲᛷᲀᲈ(ᛳᲈᲁᛲ()));
        }
        this.ᛵᲇᛴᲇ = r3;
        Set set = (Set) ᲁᛲᲇᛳ.ᛶᛱᛳᛸ(r3, ᲈᛷᛵᲀ.ᛶᛴᛵᲁ);
        if (set != null) {
            set.add(ᲈᛴᛱᲇ());
            r1.ᛶᛲᲁᲀ(set);
        }
        ᛸᛲᲁᲀ(Long.hashCode(r1.ᛴᛱᛲᛵ()), 0, null, null);
    }

    public final void ᛳᛱᲈᛳ(Object obj, boolean z) {
        if (z) {
            ᲁᛳᲁᛵ r2 = this.ᛶᲈᛸ;
            if (r2.ᛷᲈᛸᲀ <= 0) {
                if ((r2.ᲈᛵᲇᛶ[(r2.ᛲᛲᛸᲈ * 5) + 1] & 1073741824) == 0) {
                    ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("Expected a node group");
                }
                r2.ᛵᲇᛴᲇ();
                return;
            }
            return;
        }
        if (obj != null && this.ᛶᲈᛸ.ᛴᛱᛲᛵ() != obj) {
            ᛷᲇᲈᲇ r4 = this.ᲇᛱᲈᛵ;
            r4.getClass();
            r4.ᛸᛲᛵᲁ(false);
            ᛸᛳᛶᛶ r5 = r4.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
            r5.ᛶᛲᲈᲈ(ᲈᲀᲀᛸ.ᲇᛲᛲᛳ);
            ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r5, 0, obj);
        }
        this.ᛶᲈᛸ.ᛵᲇᛴᲇ();
    }

    public final void ᛳᛵᲀᛶ() {
        if (!this.ᛸᛳᛶᲁ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.ᛸᛳᛶᲁ = false;
        if (this.ᛸᛲᲁᲀ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("useNode() called while inserting");
        }
        ᲁᛳᲁᛵ r0 = this.ᛶᲈᛸ;
        Object obj = r0.ᲁᛱᲇᛳ(r0.ᛸᛳᛱᛷ);
        ᛷᲇᲈᲇ r1 = this.ᲇᛱᲈᛵ;
        r1.ᲇᛲᛲᛳ();
        r1.ᲁᲈᲁᛶ.add(obj);
        if (this.ᲇᲈᛷᲈ && (obj instanceof ᛸᛱᛲᲁ)) {
            r1.ᲈᛵᲇᛶ();
            r1.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᛴᛲᲈᛲ.ᲇᛲᛲᛳ);
        }
    }

    public final void ᛳᲁᲇ() {
        ᲁᛳᲁᛵ r0 = this.ᛶᲈᛸ;
        int i = r0.ᛸᛳᛱᛷ;
        this.ᲁᲈᛳᛸ = i >= 0 ? r0.ᲈᛵᲇᛶ[(i * 5) + 1] & 67108863 : 0;
        r0.ᲈᛶᛱᛳ();
    }

    public final ᛸᛸᲁᛸ ᛳᲈᲁᛲ() {
        if (this.ᲈᛵᲇᛶ.ᲀᛵᛵᲁ()) {
            return this.ᛳᲁᲇ;
        }
        return null;
    }

    public final boolean ᛴᛱᛲᛵ(Object obj) {
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛱᛸᛷᛸ(), obj)) {
            return false;
        }
        ᛲᛲᛱᲀ(obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    public final void ᛴᛸᲁᛷ() throws Throwable {
        long jRotateLeft;
        if (this.ᲁᛵᲀᛵ.isEmpty()) {
            this.ᲁᲈᛳᛸ = this.ᛶᲈᛸ.ᲁᛵᲀᛵ() + this.ᲁᲈᛳᛸ;
            return;
        }
        ᲁᛳᲁᛵ r0 = this.ᛶᲈᛸ;
        int i = r0.ᛲᛲᛸᲈ();
        int[] iArr = r0.ᲈᛵᲇᛶ;
        int i2 = r0.ᛲᛲᛸᲈ;
        Object obj = i2 < r0.ᲁᲈᲁᛶ ? r0.ᲇᲈᛱᛵ(iArr, i2) : null;
        Object obj2 = r0.ᛴᛱᛲᛵ();
        int i3 = this.ᛶᛲᲁᲀ;
        ᛴᛶᛲᲀ r7 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        if (obj == null) {
            if (obj2 == null || i != 207 || obj2.equals(r7)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.ᛶᛷᛷᛶ, 3) ^ ((long) i), 3) ^ ((long) i3);
            } else {
                this.ᛶᛷᛷᛶ = Long.rotateLeft(Long.rotateLeft(this.ᛶᛷᛷᛶ, 3) ^ ((long) obj2.hashCode()), 3) ^ ((long) i3);
            }
            ᛳᛱᲈᛳ(null, (iArr[(r0.ᛲᛲᛸᲈ * 5) + 1] & 1073741824) != 0);
            ᛵᛸᛵᛴ();
            r0.ᲇᛸᛵᛶ();
            if (obj != null) {
                if (obj instanceof Enum) {
                    this.ᛶᛷᛷᛶ = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ, 3) ^ ((long) ((Enum) obj).ordinal()), 3);
                } else {
                    this.ᛶᛷᛷᛶ = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ, 3) ^ ((long) obj.hashCode()), 3);
                }
            }
            if (obj2 == null && i == 207 && !obj2.equals(r7)) {
                this.ᛶᛷᛷᛶ = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ ^ ((long) i3), 3) ^ ((long) obj2.hashCode()), 3);
                return;
            } else {
                this.ᛶᛷᛷᛶ = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ ^ ((long) i3), 3) ^ ((long) i), 3);
            }
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.ᛶᛷᛷᛶ, 3) ^ ((long) (obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode())), 3);
        this.ᛶᛷᛷᛶ = jRotateLeft;
        ᛳᛱᲈᛳ(null, (iArr[(r0.ᛲᛲᛸᲈ * 5) + 1] & 1073741824) != 0);
        ᛵᛸᛵᛴ();
        r0.ᲇᛸᛵᛶ();
        if (obj != null) {
            if (obj2 == null) {
            }
            this.ᛶᛷᛷᛶ = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ ^ ((long) i3), 3) ^ ((long) i), 3);
        } else if (obj instanceof Enum) {
            this.ᛶᛷᛷᛶ = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ, 3) ^ ((long) ((Enum) obj).ordinal()), 3);
        } else {
            this.ᛶᛷᛷᛶ = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ, 3) ^ ((long) obj.hashCode()), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    public final void ᛵᛱᛲᛴ(int i, int i2, int i3) {
        ᲁᛳᲁᛵ r0 = this.ᛶᲈᛸ;
        if (i == i2) {
            i3 = i;
        } else if (i != i3 && i2 != i3) {
            if (r0.ᛵᛷᛶ(i) == i2) {
                i3 = i2;
            } else if (r0.ᛵᛷᛶ(i2) == i) {
                i3 = i;
            } else if (r0.ᛵᛷᛶ(i) == r0.ᛵᛷᛶ(i2)) {
                i3 = r0.ᛵᛷᛶ(i);
            } else {
                int i4 = i;
                int i5 = 0;
                while (i4 > 0 && i4 != i3) {
                    i4 = r0.ᛵᛷᛶ(i4);
                    i5++;
                }
                int i6 = i2;
                int i7 = 0;
                while (i6 > 0 && i6 != i3) {
                    i6 = r0.ᛵᛷᛶ(i6);
                    i7++;
                }
                int i8 = i5 - i7;
                int i9 = i;
                for (int i10 = 0; i10 < i8; i10++) {
                    i9 = r0.ᛵᛷᛶ(i9);
                }
                int i11 = i7 - i5;
                int i12 = i2;
                for (int i13 = 0; i13 < i11; i13++) {
                    i12 = r0.ᛵᛷᛶ(i12);
                }
                i3 = i9;
                for (int i14 = i12; i3 != i14; i14 = r0.ᛵᛷᛶ(i14)) {
                    i3 = r0.ᛵᛷᛶ(i3);
                }
            }
        }
        while (i > 0 && i != i3) {
            if (r0.ᲁᲈᛳᛸ(i)) {
                this.ᲇᛱᲈᛵ.ᛶᛴᛵᲁ();
            }
            i = r0.ᛵᛷᛶ(i);
        }
        ᛲᛴᲁᛷ(i2, i3);
    }

    public final void ᛵᛷᛶ() {
        ᲇᲈᛱᛵ(false);
        ᛸᛳᲇᲇ r2 = ᛶᛱᛳᛸ();
        if (r2 != null) {
            int i = r2.ᲈᛵᲇᛶ;
            if ((i & 1) != 0) {
                r2.ᲈᛵᲇᛶ = i | 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x02db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x02dd A[LOOP:5: B:167:0x029b->B:139:0x02dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x0320  */
    /* JADX WARN: Code duplicated, block: B:187:0x02e9 A[EDGE_INSN: B:187:0x02e9->B:143:0x02e9 BREAK  A[LOOP:5: B:167:0x029b->B:139:0x02dd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0120  */
    /* JADX WARN: Code duplicated, block: B:56:0x0134  */
    /* JADX WARN: Code duplicated, block: B:63:0x015f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0161  */
    /* JADX WARN: Code duplicated, block: B:66:0x0165  */
    /* JADX WARN: Code duplicated, block: B:9:0x0039  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:67:0x0171
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void ᛵᛸᛵᛴ() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛶᲁᲀᲁ.ᛵᛸᛵᛴ():void");
    }

    public final void ᛵᲇᛴᲇ(boolean z, ᛲᲁᲇᲈ r4) {
        this.ᛸᛳᛱᛷ.add(this.ᲀᛵᛵᲁ);
        this.ᲀᛵᛵᲁ = r4;
        int i = this.ᲁᲈᛳᛸ;
        ᛸᛶᲇᲁ r0 = this.ᲁᛱᲇᛳ;
        r0.ᲇᛲᛲᛳ(i);
        r0.ᲇᛲᛲᛳ(this.ᛶᛲᲁᲀ);
        r0.ᲇᛲᛲᛳ(this.ᛷᲈᛸᲀ);
        if (z) {
            this.ᛷᲈᛸᲀ = 0;
        }
        this.ᲁᲈᛳᛸ = 0;
        this.ᛶᛲᲁᲀ = 0;
    }

    public final ᛸᛳᲇᲇ ᛶᛱᛳᛸ() {
        if (this.ᛲᲀᛳᛶ != 0) {
            return null;
        }
        ArrayList arrayList = this.ᲇᛵᲀᛷ;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (ᛸᛳᲇᲇ) arrayList.get(arrayList.size() - 1);
    }

    public final void ᛶᛱᛸᛲ() {
        if (this.ᲁᲈᛳᛸ != 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (this.ᛸᛲᲁᲀ) {
            return;
        }
        ᛸᛳᲇᲇ r0 = ᛶᛱᛳᛸ();
        if (r0 != null) {
            int i = r0.ᲈᛵᲇᛶ;
            if ((i & 128) == 0) {
                r0.ᲈᛵᲇᛶ = i | 16;
            }
        }
        if (this.ᲁᛵᲀᛵ.isEmpty()) {
            ᛳᲁᲇ();
        } else {
            ᛵᛸᛵᛴ();
        }
    }

    public final ᲇᛳᛶᲈ ᛶᛲᲁᲀ() {
        Collection collection;
        if (!this.ᲈᛵᲇᛶ.ᲀᛵᛵᲁ()) {
            return null;
        }
        ᛸᛴᛵᲈ r0 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
        ᛱᛵᲇᛱ r2 = this.ᲁᛱᲀᲈ;
        r0.addAll(ᛳᲁᛲᲁ.ᲁᲈᲁᛶ(r2, null, r2.ᲈᛶᛱᛳ, null));
        ᲁᛳᲁᛵ r1 = this.ᛶᲈᛸ;
        boolean z = r1.ᛴᛱᛲᛵ;
        int[] iArr = r1.ᲈᛵᲇᛶ;
        if (z || r1.ᲇᛲᛲᛳ == 0) {
            collection = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        } else {
            ᛵᛲᛶᲈ r3 = new ᛵᛲᛶᲈ(r1);
            int i = r1.ᛸᛳᛱᛷ;
            Object objValueOf = Integer.valueOf(r1.ᲁᲈᛳᛸ - ᛵᲈᛲᲈ.ᛸᛲᛵᲁ(iArr, i));
            while (i >= 0) {
                r3.ᛲᛲᛸᲈ(r1.ᛸᛳᛱᛷ(i), r1.ᛷᲈᛸᲀ(i) ? r1.ᲇᲈᛱᛵ(iArr, i) : ᛷᲈᲀᛵ.ᛶᛴᛵᲁ, r1.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(i), objValueOf);
                objValueOf = r1.ᛶᛴᛵᲁ(i);
                i = r1.ᛵᛷᛶ(i);
            }
            collection = (ArrayList) r3.ᛴᛱᛲᛵ;
        }
        r0.addAll(collection);
        r0.addAll(ᲇᛵᲀᛷ());
        return new ᲇᛳᛶᲈ(ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r0), this.ᲇᲀᛴᛸ);
    }

    public final Object ᛶᛲᲈᲈ() {
        boolean z = this.ᛸᛲᲁᲀ;
        ᛴᛶᛲᲀ r1 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        if (!z) {
            Object obj = this.ᛶᲈᛸ.ᛶᛲᲁᲀ();
            if (!this.ᲇᲈᛷᲈ || (obj instanceof ᛷᛱᛶᲇ)) {
                return obj instanceof ᛷᲇᛸᛲ ? ((ᛷᲇᛸᛲ) obj).ᛶᛴᛵᲁ : obj;
            }
        } else if (this.ᛸᛳᛶᲁ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("A call to createNode(), emitNode() or useNode() expected");
            return r1;
        }
        return r1;
    }

    public final void ᛶᛴᛵᲁ() {
        ᛸᛳᛱᛷ();
        this.ᛸᛳᛱᛷ.clear();
        this.ᲁᛱᲇᛳ.ᲈᛵᲇᛶ = 0;
        this.ᲈᛶᛱᛳ.ᲈᛵᲇᛶ = 0;
        this.ᛶᛱᛳᛸ.ᲈᛵᲇᛶ = 0;
        this.ᛸᛴᲈᛳ = null;
        ᛷᛲᲀᛴ r0 = this.ᛶᛵ;
        r0.ᛴᛱᛲᛵ.ᲁᛱᲀᲈ();
        r0.ᲇᛸᛵᛶ.ᲁᛱᲀᲈ();
        this.ᛶᛷᛷᛶ = 0L;
        this.ᛲᲀᛳᛶ = 0;
        this.ᛸᛳᛶᲁ = false;
        this.ᛸᛲᲁᲀ = false;
        this.ᲇᲈᛷᲈ = false;
        this.ᲀᲈᛳᲁ = false;
        this.ᛳᲈᲁᛲ = -1;
        ᲁᛳᲁᛵ r1 = this.ᛶᲈᛸ;
        if (!r1.ᛴᛱᛲᛵ) {
            r1.ᲇᛲᛲᛳ();
        }
        if (this.ᲁᛱᲀᲈ.ᲈᛴᛱᲇ) {
            return;
        }
        ᛸᛴᲈᛳ();
    }

    public final boolean ᛶᛵ(int i, boolean z) {
        if ((i & 1) == 0 && (this.ᛸᛲᲁᲀ || this.ᲇᲈᛷᲈ)) {
            if (this.ᛴᛸᲁᛷ != null) {
                ᛶᛱᛳᛸ();
                return true;
            }
        } else if (!z && ᛲᲀᛳᛶ()) {
            return false;
        }
        return true;
    }

    public final int ᛶᛵᛵᛷ(int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = this.ᛲᛴᲁᛷ;
            return (iArr == null || (i2 = iArr[i]) < 0) ? this.ᛶᲈᛸ.ᛲᛴᲁᛷ(i) : i2;
        }
        ᛸᲁᲁᲁ r2 = this.ᲇᲈᛱᛵ;
        if (r2 != null && r2.ᲇᛲᛲᛳ(i) >= 0) {
            int i3 = r2.ᲇᛲᛲᛳ(i);
            if (i3 >= 0) {
                return r2.ᲇᛲᛲᛳ[i3];
            }
            ᛶᲀᲁᛲ.ᲁᛵᲀᛵ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Cannot find value for key "));
        }
        return 0;
    }

    public final void ᛶᛷᛷᛶ() {
        ᛸᛲᲁᲀ(-127, 0, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #1 {all -> 0x005c, blocks: (B:3:0x0005, B:6:0x0012, B:8:0x0020, B:10:0x0027, B:9:0x0024, B:13:0x002e, B:18:0x003a, B:20:0x0042, B:22:0x0048, B:23:0x004c, B:24:0x004d, B:26:0x0053, B:19:0x003e), top: B:34:0x0005, inners: #0 }] */
    public final Object ᛶᲈᛸ(ᲇᛸᲇᛶ r9, ᲇᛸᲇᛶ r10, Integer num, List list, ᛷᛲᲁᛶ r13) {
        Object obj;
        boolean z = this.ᲀᲈᛳᲁ;
        int i = this.ᛷᲈᛸᲀ;
        try {
            this.ᲀᲈᛳᲁ = true;
            this.ᛷᲈᛸᲀ = 0;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ᲇᲀᛶᛲ r6 = (ᲇᲀᛶᛲ) list.get(i2);
                ᛸᛳᲇᲇ r7 = (ᛸᛳᲇᲇ) r6.ᛴᛱᛲᛵ;
                Object obj2 = r6.ᛲᛲᛸᲈ;
                if (obj2 != null) {
                    ᲀᛷᛲᲈ(r7, obj2);
                } else {
                    ᲀᛷᛲᲈ(r7, null);
                }
            }
            if (r9 == null) {
                obj = r13.ᲈᛵᲇᛶ();
            } else {
                int iIntValue = num != null ? num.intValue() : -1;
                if (r10 == null || r10 == r9 || iIntValue < 0) {
                    obj = r13.ᲈᛵᲇᛶ();
                } else {
                    r9.ᛵᲇᛴᲇ = r10;
                    r9.ᛸᛴᲈᛳ = iIntValue;
                    try {
                        obj = r13.ᲈᛵᲇᛶ();
                        r9.ᛵᲇᛴᲇ = null;
                        r9.ᛸᛴᲈᛳ = 0;
                    } catch (Throwable th) {
                        r9.ᛵᲇᛴᲇ = null;
                        r9.ᛸᛴᲈᛳ = 0;
                        throw th;
                    }
                }
                if (obj == null) {
                    obj = r13.ᲈᛵᲇᛶ();
                }
            }
            this.ᲀᲈᛳᲁ = z;
            this.ᛷᲈᛸᲀ = i;
            return obj;
        } catch (Throwable th2) {
            this.ᲀᲈᛳᲁ = z;
            this.ᛷᲈᛸᲀ = i;
            throw th2;
        }
    }

    public final void ᛷᲀᛴᛱ(ᲁᲁᛶ r2) {
        ᛱᛲᛱᲀ r0 = this.ᛸᛴᲈᛳ;
        if (r0 == null) {
            r0 = new ᛱᛲᛱᲀ();
            this.ᛸᛴᲈᛳ = r0;
        }
        r0.ᛲᛲᛸᲈ(this.ᛶᲈᛸ.ᛲᛲᛸᲈ, r2);
    }

    public final void ᛷᲀᛸᛶ(int i) {
        int i2;
        int i3;
        if (this.ᲀᛵᛵᲁ != null) {
            ᛸᛲᲁᲀ(i, 0, null, null);
            return;
        }
        if (this.ᛸᛳᛶᲁ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("A call to createNode(), emitNode() or useNode() expected");
        }
        this.ᛶᛷᛷᛶ = Long.rotateLeft(Long.rotateLeft(this.ᛶᛷᛷᛶ, 3) ^ ((long) i), 3) ^ ((long) this.ᛶᛲᲁᲀ);
        this.ᛶᛲᲁᲀ++;
        ᲁᛳᲁᛵ r0 = this.ᛶᲈᛸ;
        boolean z = this.ᛸᛲᲁᲀ;
        ᛴᛶᛲᲀ r5 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        if (z) {
            r0.ᛷᲈᛸᲀ++;
            this.ᲁᛱᲀᲈ.ᛴᛸᲁᛷ(i, r5, false, r5);
            ᛵᲇᛴᲇ(false, null);
            return;
        }
        if (r0.ᛲᛲᛸᲈ() == i && ((i3 = r0.ᛲᛲᛸᲈ) >= r0.ᲁᲈᲁᛶ || (r0.ᲈᛵᲇᛶ[(i3 * 5) + 1] & 536870912) == 0)) {
            r0.ᛵᲇᛴᲇ();
            ᛵᲇᛴᲇ(false, null);
            return;
        }
        if (r0.ᛷᲈᛸᲀ <= 0 && (i2 = r0.ᛲᛲᛸᲈ) != r0.ᲁᲈᲁᛶ) {
            int i4 = this.ᛷᲈᛸᲀ;
            ᲁᛱᲀᲈ();
            this.ᲇᛱᲈᛵ.ᲇᛸᛵᛶ(i4, r0.ᲁᛵᲀᛵ());
            ᲈᛳᛷᛷ.ᲇᲀᛴᛸ(this.ᲁᛵᲀᛵ, i2, r0.ᛲᛲᛸᲈ);
        }
        r0.ᛷᲈᛸᲀ++;
        this.ᛸᛲᲁᲀ = true;
        this.ᛵᛱᛲᛴ = null;
        if (this.ᲁᛱᲀᲈ.ᲈᛴᛱᲇ) {
            ᛱᛵᲇᛱ r1 = this.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ();
            this.ᲁᛱᲀᲈ = r1;
            r1.ᛶᛲᲈᲈ();
            this.ᛷᲀᛴᛱ = false;
            this.ᛵᛱᛲᛴ = null;
        }
        ᛱᛵᲇᛱ r2 = this.ᲁᛱᲀᲈ;
        r2.ᛸᛲᛵᲁ();
        int i5 = r2.ᲈᛶᛱᛳ;
        r2.ᛴᛸᲁᛷ(i, r5, false, r5);
        this.ᲁᛳᛵᲀ = r2.ᲈᛵᲇᛶ(i5);
        ᛵᲇᛴᲇ(false, null);
    }

    public final void ᛷᲇᛲᛷ() {
        ᛸᛲᲁᲀ(125, 2, null, null);
        this.ᛸᛳᛶᲁ = true;
    }

    public final void ᛷᲈᛸᲀ(ᛷᛲᲁᛶ r9) {
        if (!this.ᛸᛳᛶᲁ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.ᛸᛳᛶᲁ = false;
        if (!this.ᛸᛲᲁᲀ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("createNode() can only be called when inserting");
        }
        ᛸᛶᲇᲁ r1 = this.ᲁᛱᲇᛳ;
        int i = r1.ᛶᛴᛵᲁ[r1.ᲈᛵᲇᛶ - 1];
        ᛱᛵᲇᛱ r2 = this.ᲁᛱᲀᲈ;
        ᛷᛳᲁᛵ r3 = r2.ᲈᛵᲇᛶ(r2.ᛸᛴᲈᛳ);
        this.ᲁᲈᛳᛸ++;
        ᛷᛲᲀᛴ r8 = this.ᛶᛵ;
        ᛸᛳᛶᛶ r4 = r8.ᲇᛸᛵᛶ;
        r4.ᛶᛲᲈᲈ(ᛴᛸᛳᲇ.ᛸᛲᛵᲁ);
        ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r4, 0, r9);
        r4.ᛲᛲᛸᲈ[r4.ᲁᲈᲁᛶ - r4.ᲇᛸᛵᛶ[r4.ᛴᛱᛲᛵ - 1].ᛶᛴᛵᲁ] = i;
        ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r4, 1, r3);
        ᛸᛳᛶᛶ r10 = r8.ᛴᛱᛲᛵ;
        r10.ᛶᛲᲈᲈ(ᛴᛸᛳᲇ.ᲇᛸᛵᛶ);
        r10.ᛲᛲᛸᲈ[r10.ᲁᲈᲁᛶ - r10.ᲇᛸᛵᛶ[r10.ᛴᛱᛲᛵ - 1].ᛶᛴᛵᲁ] = i;
        ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r10, 0, r3);
    }

    public final void ᛸᛲᛱᲀ(int i, int i2) {
        int i3 = ᛶᛵᛵᛷ(i);
        if (i3 != i2) {
            int i4 = i2 - i3;
            ArrayList arrayList = this.ᛸᛳᛱᛷ;
            int size = arrayList.size() - 1;
            while (i != -1) {
                int i5 = ᛶᛵᛵᛷ(i) + i4;
                ᲈᛴᛸᲀ(i, i5);
                for (int i6 = size; -1 < i6; i6--) {
                    ᛲᲁᲇᲈ r5 = (ᛲᲁᲇᲈ) arrayList.get(i6);
                    if (r5 != null && r5.ᛶᛴᛵᲁ(i, i5)) {
                        size = i6 - 1;
                        break;
                    }
                }
                ᲁᛳᲁᛵ r2 = this.ᛶᲈᛸ;
                if (i < 0) {
                    i = r2.ᛸᛳᛱᛷ;
                } else if (r2.ᲁᲈᛳᛸ(i)) {
                    return;
                } else {
                    i = this.ᛶᲈᛸ.ᛵᛷᛶ(i);
                }
            }
        }
    }

    public final boolean ᛸᛲᛵᲁ(int i) {
        Object obj = ᛱᛸᛷᛸ();
        if ((obj instanceof Integer) && i == ((Number) obj).intValue()) {
            return false;
        }
        ᛲᛲᛱᲀ(Integer.valueOf(i));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x031f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0335  */
    /* JADX WARN: Code duplicated, block: B:177:0x0350  */
    /* JADX WARN: Code duplicated, block: B:178:0x0356 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0358 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:181:0x035c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0363  */
    /* JADX WARN: Code duplicated, block: B:185:0x0366  */
    /* JADX WARN: Code duplicated, block: B:186:0x0368  */
    /* JADX WARN: Code duplicated, block: B:190:0x0396  */
    /* JADX WARN: Code duplicated, block: B:191:0x0398  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:36:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x0106  */
    /* JADX WARN: Code duplicated, block: B:67:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0120  */
    /* JADX WARN: Code duplicated, block: B:70:0x0124  */
    /* JADX WARN: Code duplicated, block: B:75:0x0148  */
    /* JADX WARN: Code duplicated, block: B:77:0x0150  */
    /* JADX WARN: Code duplicated, block: B:78:0x015a  */
    /* JADX WARN: Code duplicated, block: B:81:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0170  */
    /* JADX WARN: Code duplicated, block: B:84:0x0174  */
    /* JADX WARN: Code duplicated, block: B:86:0x0181  */
    /* JADX WARN: Code duplicated, block: B:89:0x0189  */
    /* JADX WARN: Code duplicated, block: B:91:0x0192  */
    public final void ᛸᛲᲁᲀ(int i, int i2, Object obj, Object obj2) {
        long jRotateLeft;
        boolean z;
        boolean z2;
        boolean z3;
        ᛲᲁᲇᲈ r2;
        ᛲᲁᲇᲈ r13;
        ArrayList arrayList;
        ᛱᛲᛱᲀ r7;
        int i3;
        Object objValueOf;
        ᛴᲀᛶᛷ r12;
        Object obj3;
        ᛸᛱᛴᛸ r14;
        ᛱᛵᲇᛱ r3;
        int i4;
        Object obj4;
        int i5;
        int i6;
        Object[] objArr;
        Object[] objArr2;
        int i7;
        int i8;
        int i9;
        ᲁᛳᲁᛵ r15;
        int[] iArr;
        ArrayList arrayList2;
        int i10;
        int i11;
        int i12;
        ᲁᛳᲁᛵ r11;
        int i13;
        Object obj5;
        ᛱᛵᲇᛱ r4;
        int i14;
        ᛲᲁᲇᲈ r5;
        Object obj6 = obj;
        if (this.ᛸᛳᛶᲁ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("A call to createNode(), emitNode() or useNode() expected");
        }
        int i15 = this.ᛶᛲᲁᲀ;
        Object obj7 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        if (obj6 == null) {
            if (obj2 == null || i != 207 || obj2.equals(obj7)) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.ᛶᛷᛷᛶ, 3) ^ ((long) i), 3) ^ ((long) i15);
            } else {
                this.ᛶᛷᛷᛶ = Long.rotateLeft(Long.rotateLeft(this.ᛶᛷᛷᛶ, 3) ^ ((long) obj2.hashCode()), 3) ^ ((long) i15);
            }
            if (obj6 == null) {
                this.ᛶᛲᲁᲀ++;
            }
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.ᛸᛲᲁᲀ) {
                this.ᛶᲈᛸ.ᛷᲈᛸᲀ++;
                r4 = this.ᲁᛱᲀᲈ;
                i14 = r4.ᲈᛶᛱᛳ;
                if (z) {
                    r4.ᛴᛸᲁᛷ(i, obj7, true, obj7);
                } else if (obj2 != null) {
                    if (obj6 == null) {
                        obj6 = obj7;
                    }
                    r4.ᛴᛸᲁᛷ(i, obj6, false, obj2);
                } else {
                    if (obj6 == null) {
                        obj6 = obj7;
                    }
                    r4.ᛴᛸᲁᛷ(i, obj6, false, obj7);
                }
                r5 = this.ᲀᛵᛵᲁ;
                if (r5 != null) {
                    int i16 = (-2) - i14;
                    ᛴᲀᲈᛲ r6 = new ᛴᲀᲈᛲ(-1, i, i16, -1);
                    r5.ᲇᛸᛵᛶ.ᛲᛲᛸᲈ(i16, new ᲁᲁᛸᛴ(-1, this.ᛷᲈᛸᲀ - r5.ᲈᛵᲇᛶ, 0));
                    r5.ᛸᛲᛵᲁ.add(r6);
                }
                ᛵᲇᛴᲇ(z, null);
                return;
            }
            if (i2 == 1 || !this.ᲇᲈᛷᲈ) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (this.ᲀᛵᛵᲁ == null) {
                int i17 = this.ᛶᲈᛸ.ᛲᛲᛸᲈ();
                if (!z2 && i17 == i) {
                    r11 = this.ᛶᲈᛸ;
                    i13 = r11.ᛲᛲᛸᲈ;
                    if (i13 < r11.ᲁᲈᲁᛶ) {
                        obj5 = r11.ᲇᲈᛱᛵ(r11.ᲈᛵᲇᛶ, i13);
                    } else {
                        obj5 = null;
                    }
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj6, obj5)) {
                        ᛳᛱᲈᛳ(obj2, z);
                        z3 = z2;
                    }
                }
                r15 = this.ᛶᲈᛸ;
                iArr = r15.ᲈᛵᲇᛶ;
                arrayList2 = new ArrayList();
                if (r15.ᛷᲈᛸᲀ <= 0) {
                    i10 = r15.ᛲᛲᛸᲈ;
                    while (i10 < r15.ᲁᲈᲁᛶ) {
                        int i18 = i10 * 5;
                        int i19 = iArr[i18];
                        Object obj8 = r15.ᲇᲈᛱᛵ(iArr, i10);
                        i11 = iArr[i18 + 1];
                        if ((i11 & 1073741824) != 0) {
                            i12 = 1;
                        } else {
                            i12 = i11 & 67108863;
                        }
                        arrayList2.add(new ᛴᲀᲈᛲ(obj8, i19, i10, i12));
                        i10 += iArr[i18 + 3];
                        z2 = z2;
                    }
                }
                z3 = z2;
                this.ᲀᛵᛵᲁ = new ᛲᲁᲇᲈ(this.ᛷᲈᛸᲀ, arrayList2);
            } else {
                z3 = z2;
            }
            r2 = this.ᲀᛵᛵᲁ;
            if (r2 != null) {
                arrayList = r2.ᛸᛲᛵᲁ;
                r7 = r2.ᲇᛸᛵᛶ;
                i3 = r2.ᲈᛵᲇᛶ;
                if (obj6 != null) {
                    objValueOf = new ᛱᛱᛶ(Integer.valueOf(i), obj6);
                } else {
                    objValueOf = Integer.valueOf(i);
                }
                r12 = ((ᲇᲈᛵᛴ) r2.ᛴᛱᛲᛵ.getValue()).ᛶᛴᛵᲁ;
                obj3 = r12.ᛲᛲᛸᲈ(objValueOf);
                if (obj3 == null) {
                    obj3 = null;
                } else if (obj3 instanceof ᛸᛱᛴᛸ) {
                    r14 = (ᛸᛱᛴᛸ) obj3;
                    Object obj9 = r14.ᛷᲈᛸᲀ(0);
                    if (r14.ᲁᲈᲁᛶ()) {
                        r12.ᲀᛵᛵᲁ(objValueOf);
                    }
                    if (r14.ᲈᛵᲇᛶ == 1) {
                        r12.ᲁᲈᛳᛸ(objValueOf, r14.ᲇᛸᛵᛶ());
                    }
                    obj3 = obj9;
                } else {
                    r12.ᲀᛵᛵᲁ(objValueOf);
                }
                ᛴᲀᲈᛲ r16 = (ᛴᲀᲈᛲ) obj3;
                if (!z3 || r16 == null) {
                    this.ᛶᲈᛸ.ᛷᲈᛸᲀ++;
                    this.ᛸᛲᲁᲀ = true;
                    this.ᛵᛱᛲᛴ = null;
                    if (this.ᲁᛱᲀᲈ.ᲈᛴᛱᲇ) {
                        ᛱᛵᲇᛱ r8 = this.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ();
                        this.ᲁᛱᲀᲈ = r8;
                        r8.ᛶᛲᲈᲈ();
                        this.ᛷᲀᛴᛱ = false;
                        this.ᛵᛱᛲᛴ = null;
                    }
                    this.ᲁᛱᲀᲈ.ᛸᛲᛵᲁ();
                    r3 = this.ᲁᛱᲀᲈ;
                    int i20 = r3.ᲈᛶᛱᛳ;
                    if (z) {
                        r3.ᛴᛸᲁᛷ(i, obj7, true, obj7);
                        i4 = 0;
                    } else if (obj2 != null) {
                        if (obj != null) {
                            obj7 = obj;
                        }
                        i4 = 0;
                        r3.ᛴᛸᲁᛷ(i, obj7, false, obj2);
                    } else {
                        i4 = 0;
                        if (obj == null) {
                            obj4 = obj7;
                        } else {
                            obj4 = obj;
                        }
                        r3.ᛴᛸᲁᛷ(i, obj4, false, obj7);
                    }
                    this.ᲁᛳᛵᲀ = this.ᲁᛱᲀᲈ.ᲈᛵᲇᛶ(i20);
                    int i21 = (-2) - i20;
                    ᛴᲀᲈᛲ r9 = new ᛴᲀᲈᛲ(-1, i, i21, -1);
                    r7.ᛲᛲᛸᲈ(i21, new ᲁᲁᛸᛴ(-1, this.ᛷᲈᛸᲀ - i3, i4));
                    arrayList.add(r9);
                    ArrayList arrayList3 = new ArrayList();
                    if (z) {
                        i5 = i4;
                    } else {
                        i5 = this.ᛷᲈᛸᲀ;
                    }
                    r13 = new ᛲᲁᲇᲈ(i5, arrayList3);
                } else {
                    int i22 = r16.ᲇᛲᛲᛳ;
                    arrayList.add(r16);
                    ᲁᲁᛸᛴ r10 = (ᲁᲁᛸᛴ) r7.ᲈᛵᲇᛶ(i22);
                    this.ᛷᲈᛸᲀ = (r10 != null ? r10.ᲈᛵᲇᛶ : -1) + i3;
                    ᲁᲁᛸᛴ r17 = (ᲁᲁᛸᛴ) r7.ᲈᛵᲇᛶ(i22);
                    int i23 = r17 != null ? r17.ᛶᛴᛵᲁ : -1;
                    int i24 = r2.ᲇᛲᛲᛳ;
                    int i25 = i23 - i24;
                    int i26 = 8;
                    if (i23 <= i24) {
                        i6 = i25;
                        if (i24 > i23) {
                            Object[] objArr3 = r7.ᲇᛲᛲᛳ;
                            long[] jArr = r7.ᛶᛴᛵᲁ;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i27 = 0;
                                while (true) {
                                    long j = jArr[i27];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i28 = 8 - ((~(i27 - length)) >>> 31);
                                        int i29 = 0;
                                        while (i29 < i28) {
                                            if ((j & 255) >= 128) {
                                                objArr2 = objArr3;
                                            } else {
                                                ᲁᲁᛸᛴ r18 = (ᲁᲁᛸᛴ) objArr3[(i27 << 3) + i29];
                                                int i30 = r18.ᛶᛴᛵᲁ;
                                                if (i30 == i23) {
                                                    r18.ᛶᛴᛵᲁ = i24;
                                                    objArr2 = objArr3;
                                                } else {
                                                    objArr2 = objArr3;
                                                    if (i23 + 1 <= i30 && i30 < i24) {
                                                        r18.ᛶᛴᛵᲁ = i30 - 1;
                                                    }
                                                }
                                            }
                                            j >>= 8;
                                            i29++;
                                            objArr3 = objArr2;
                                        }
                                        objArr = objArr3;
                                        if (i28 != 8) {
                                            break;
                                        }
                                    } else {
                                        objArr = objArr3;
                                    }
                                    if (i27 == length) {
                                        break;
                                    }
                                    i27++;
                                    objArr3 = objArr;
                                }
                            }
                        }
                    } else {
                        Object[] objArr4 = r7.ᲇᛲᛲᛳ;
                        long[] jArr2 = r7.ᛶᛴᛵᲁ;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i31 = 0;
                            while (true) {
                                long j2 = jArr2[i31];
                                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i32 = 8 - ((~(i31 - length2)) >>> 31);
                                    int i33 = 0;
                                    while (i33 < i32) {
                                        if ((j2 & 255) < 128) {
                                            i9 = i26;
                                            ᲁᲁᛸᛴ r19 = (ᲁᲁᛸᛴ) objArr4[(i31 << 3) + i33];
                                            i8 = i25;
                                            int i34 = r19.ᛶᛴᛵᲁ;
                                            if (i34 == i23) {
                                                r19.ᛶᛴᛵᲁ = i24;
                                            } else if (i24 <= i34 && i34 < i23) {
                                                r19.ᛶᛴᛵᲁ = i34 + 1;
                                            }
                                        } else {
                                            i8 = i25;
                                            i9 = i26;
                                        }
                                        j2 >>= i9;
                                        i33++;
                                        i25 = i8;
                                        i26 = i9;
                                    }
                                    i6 = i25;
                                    if (i32 != i26) {
                                        break;
                                    }
                                } else {
                                    i6 = i25;
                                }
                                if (i31 == length2) {
                                    break;
                                }
                                i31++;
                                i25 = i6;
                                i26 = 8;
                            }
                        } else {
                            i6 = i25;
                        }
                    }
                    ᛷᲇᲈᲇ r20 = this.ᲇᛱᲈᛵ;
                    int i35 = r20.ᛴᛱᛲᛵ;
                    ᛶᲁᲀᲁ r21 = r20.ᛶᛴᛵᲁ;
                    r20.ᛴᛱᛲᛵ = (i22 - r21.ᛶᲈᛸ.ᛲᛲᛸᲈ) + i35;
                    this.ᛶᲈᛸ.ᛸᛳᛶᲁ(i22);
                    if (i6 > 0) {
                        r20.ᛸᛲᛵᲁ(false);
                        ᛸᛶᲇᲁ r1 = r20.ᛸᛲᛵᲁ;
                        ᲁᛳᲁᛵ r22 = r21.ᛶᲈᛸ;
                        if (r22.ᲇᛲᛲᛳ > 0 && r1.ᛶᛴᛵᲁ(-2) != (i7 = r22.ᛸᛳᛱᛷ)) {
                            if (!r20.ᲇᛲᛲᛳ && r20.ᲇᛸᛵᛶ) {
                                r20.ᛸᛲᛵᲁ(false);
                                r20.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᲁᛴᛵᛷ.ᲇᛲᛲᛳ);
                                r20.ᲇᛲᛲᛳ = true;
                            }
                            if (i7 > 0) {
                                ᛷᛳᲁᛵ r23 = r22.ᛶᛴᛵᲁ(i7);
                                r1.ᲇᛲᛲᛳ(i7);
                                r20.ᛸᛲᛵᲁ(false);
                                ᛸᛳᛶᛶ r24 = r20.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                                r24.ᛶᛲᲈᲈ(ᛳᛶᛷ.ᲇᛲᛲᛳ);
                                ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r24, 0, r23);
                                r20.ᲇᛲᛲᛳ = true;
                            }
                        }
                        ᛸᛳᛶᛶ r25 = r20.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                        r25.ᛶᛲᲈᲈ(ᛵᲀᛱᛳ.ᲇᛲᛲᛳ);
                        r25.ᛲᛲᛸᲈ[r25.ᲁᲈᲁᛶ - r25.ᲇᛸᛵᛶ[r25.ᛴᛱᛲᛵ - 1].ᛶᛴᛵᲁ] = i6;
                    }
                    ᛳᛱᲈᛳ(obj2, z);
                    r13 = null;
                }
            } else {
                r13 = null;
            }
            ᛵᲇᛴᲇ(z, r13);
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(this.ᛶᛷᛷᛶ, 3) ^ ((long) (obj6 instanceof Enum ? ((Enum) obj6).ordinal() : obj6.hashCode())), 3);
        this.ᛶᛷᛷᛶ = jRotateLeft;
        if (obj6 == null) {
            this.ᛶᛲᲁᲀ++;
        }
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.ᛸᛲᲁᲀ) {
            this.ᛶᲈᛸ.ᛷᲈᛸᲀ++;
            r4 = this.ᲁᛱᲀᲈ;
            i14 = r4.ᲈᛶᛱᛳ;
            if (z) {
                r4.ᛴᛸᲁᛷ(i, obj7, true, obj7);
            } else if (obj2 != null) {
                if (obj6 == null) {
                    obj6 = obj7;
                }
                r4.ᛴᛸᲁᛷ(i, obj6, false, obj2);
            } else {
                if (obj6 == null) {
                    obj6 = obj7;
                }
                r4.ᛴᛸᲁᛷ(i, obj6, false, obj7);
            }
            r5 = this.ᲀᛵᛵᲁ;
            if (r5 != null) {
                int i110 = (-2) - i14;
                ᛴᲀᲈᛲ r26 = new ᛴᲀᲈᛲ(-1, i, i110, -1);
                r5.ᲇᛸᛵᛶ.ᛲᛲᛸᲈ(i110, new ᲁᲁᛸᛴ(-1, this.ᛷᲈᛸᲀ - r5.ᲈᛵᲇᛶ, 0));
                r5.ᛸᛲᛵᲁ.add(r26);
            }
            ᛵᲇᛴᲇ(z, null);
            return;
        }
        if (i2 == 1) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (this.ᲀᛵᛵᲁ == null) {
            int i111 = this.ᛶᲈᛸ.ᛲᛲᛸᲈ();
            if (!z2) {
                r11 = this.ᛶᲈᛸ;
                i13 = r11.ᛲᛲᛸᲈ;
                if (i13 < r11.ᲁᲈᲁᛶ) {
                    obj5 = r11.ᲇᲈᛱᛵ(r11.ᲈᛵᲇᛶ, i13);
                } else {
                    obj5 = null;
                }
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj6, obj5)) {
                    ᛳᛱᲈᛳ(obj2, z);
                    z3 = z2;
                }
            }
            r15 = this.ᛶᲈᛸ;
            iArr = r15.ᲈᛵᲇᛶ;
            arrayList2 = new ArrayList();
            if (r15.ᛷᲈᛸᲀ <= 0) {
                i10 = r15.ᛲᛲᛸᲈ;
                while (i10 < r15.ᲁᲈᲁᛶ) {
                    int i112 = i10 * 5;
                    int i113 = iArr[i112];
                    Object obj10 = r15.ᲇᲈᛱᛵ(iArr, i10);
                    i11 = iArr[i112 + 1];
                    if ((i11 & 1073741824) != 0) {
                        i12 = 1;
                    } else {
                        i12 = i11 & 67108863;
                    }
                    arrayList2.add(new ᛴᲀᲈᛲ(obj10, i113, i10, i12));
                    i10 += iArr[i112 + 3];
                    z2 = z2;
                }
            }
            z3 = z2;
            this.ᲀᛵᛵᲁ = new ᛲᲁᲇᲈ(this.ᛷᲈᛸᲀ, arrayList2);
        } else {
            z3 = z2;
        }
        r2 = this.ᲀᛵᛵᲁ;
        if (r2 != null) {
            arrayList = r2.ᛸᛲᛵᲁ;
            r7 = r2.ᲇᛸᛵᛶ;
            i3 = r2.ᲈᛵᲇᛶ;
            if (obj6 != null) {
                objValueOf = new ᛱᛱᛶ(Integer.valueOf(i), obj6);
            } else {
                objValueOf = Integer.valueOf(i);
            }
            r12 = ((ᲇᲈᛵᛴ) r2.ᛴᛱᛲᛵ.getValue()).ᛶᛴᛵᲁ;
            obj3 = r12.ᛲᛲᛸᲈ(objValueOf);
            if (obj3 == null) {
                obj3 = null;
            } else if (obj3 instanceof ᛸᛱᛴᛸ) {
                r14 = (ᛸᛱᛴᛸ) obj3;
                Object obj11 = r14.ᛷᲈᛸᲀ(0);
                if (r14.ᲁᲈᲁᛶ()) {
                    r12.ᲀᛵᛵᲁ(objValueOf);
                }
                if (r14.ᲈᛵᲇᛶ == 1) {
                    r12.ᲁᲈᛳᛸ(objValueOf, r14.ᲇᛸᛵᛶ());
                }
                obj3 = obj11;
            } else {
                r12.ᲀᛵᛵᲁ(objValueOf);
            }
            ᛴᲀᲈᛲ r110 = (ᛴᲀᲈᛲ) obj3;
            if (z3) {
            }
            this.ᛶᲈᛸ.ᛷᲈᛸᲀ++;
            this.ᛸᛲᲁᲀ = true;
            this.ᛵᛱᛲᛴ = null;
            if (this.ᲁᛱᲀᲈ.ᲈᛴᛱᲇ) {
                ᛱᛵᲇᛱ r27 = this.ᛵᛸᛵᛴ.ᛸᛲᛵᲁ();
                this.ᲁᛱᲀᲈ = r27;
                r27.ᛶᛲᲈᲈ();
                this.ᛷᲀᛴᛱ = false;
                this.ᛵᛱᛲᛴ = null;
            }
            this.ᲁᛱᲀᲈ.ᛸᛲᛵᲁ();
            r3 = this.ᲁᛱᲀᲈ;
            int i210 = r3.ᲈᛶᛱᛳ;
            if (z) {
                r3.ᛴᛸᲁᛷ(i, obj7, true, obj7);
                i4 = 0;
            } else if (obj2 != null) {
                if (obj != null) {
                    obj7 = obj;
                }
                i4 = 0;
                r3.ᛴᛸᲁᛷ(i, obj7, false, obj2);
            } else {
                i4 = 0;
                if (obj == null) {
                    obj4 = obj7;
                } else {
                    obj4 = obj;
                }
                r3.ᛴᛸᲁᛷ(i, obj4, false, obj7);
            }
            this.ᲁᛳᛵᲀ = this.ᲁᛱᲀᲈ.ᲈᛵᲇᛶ(i210);
            int i211 = (-2) - i210;
            ᛴᲀᲈᛲ r28 = new ᛴᲀᲈᛲ(-1, i, i211, -1);
            r7.ᛲᛲᛸᲈ(i211, new ᲁᲁᛸᛴ(-1, this.ᛷᲈᛸᲀ - i3, i4));
            arrayList.add(r28);
            ArrayList arrayList4 = new ArrayList();
            if (z) {
                i5 = i4;
            } else {
                i5 = this.ᛷᲈᛸᲀ;
            }
            r13 = new ᛲᲁᲇᲈ(i5, arrayList4);
        } else {
            r13 = null;
        }
        ᛵᲇᛴᲇ(z, r13);
    }

    public final void ᛸᛳᛱᛷ() {
        this.ᲀᛵᛵᲁ = null;
        this.ᛷᲈᛸᲀ = 0;
        this.ᲁᲈᛳᛸ = 0;
        this.ᛶᛷᛷᛶ = 0L;
        this.ᛸᛳᛶᲁ = false;
        ᛷᲇᲈᲇ r2 = this.ᲇᛱᲈᛵ;
        r2.ᲇᛲᛲᛳ = false;
        r2.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ = 0;
        r2.ᛴᛱᛲᛵ = 0;
        r2.ᲇᛸᛵᛶ = true;
        r2.ᛲᛲᛸᲈ = 0;
        r2.ᲁᲈᲁᛶ.clear();
        r2.ᛸᛳᛱᛷ = -1;
        r2.ᲀᛵᛵᲁ = -1;
        r2.ᛷᲈᛸᲀ = -1;
        r2.ᲁᲈᛳᛸ = 0;
        this.ᲇᛵᲀᛷ.clear();
        this.ᛲᛴᲁᛷ = null;
        this.ᲇᲈᛱᛵ = null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x007f A[LOOP:0: B:15:0x003e->B:27:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[EDGE_INSN: B:28:0x0082->B:29:0x0083 BREAK  A[LOOP:0: B:15:0x003e->B:27:0x007f]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:59:0x0082 A[SYNTHETIC] */
    public final ᛸᛳᲇᲇ ᛸᛳᛶᲁ() {
        ᛸᛳᲇᲇ r4;
        ᛷᛳᲁᛵ r3;
        ᛷᛴᛳᛶ r5;
        ArrayList arrayList = this.ᲇᛵᲀᛷ;
        ᛸᛳᲇᲇ r1 = !arrayList.isEmpty() ? (ᛸᛳᲇᲇ) arrayList.remove(arrayList.size() - 1) : null;
        byte b = 0;
        if (r1 != null) {
            r1.ᲈᛵᲇᛶ &= -9;
            this.ᛲᛲᛸᲈ.ᲈᛶᛱᛳ();
            int i = this.ᲁᛵᛵᛶ;
            ᲇᛷᛵᛴ r6 = r1.ᛴᛱᛲᛵ;
            if (r6 == null || (r1.ᲈᛵᲇᛶ & 16) != 0) {
                r5 = null;
                break;
            }
            Object[] objArr = r6.ᲈᛵᲇᛶ;
            int[] iArr = r6.ᲇᛲᛲᛳ;
            long[] jArr = r6.ᛶᛴᛵᲁ;
            int length = jArr.length - 2;
            if (length < 0) {
                r5 = null;
                break;
            }
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((j & 255) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            if (iArr[i5] != i) {
                                r5 = new ᛷᛴᛳᛶ(b, i, r1, r6);
                                break loop0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 == 8) {
                        if (i2 == length) {
                            i2++;
                        }
                    }
                    r5 = null;
                    break;
                }
                if (i2 == length) {
                    r5 = null;
                    break;
                }
                i2++;
            }
            ᛷᲇᲈᲇ r7 = this.ᲇᛱᲈᛵ;
            if (r5 != null) {
                ᛸᛳᛶᛶ r8 = r7.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                r8.ᛶᛲᲈᲈ(ᲁᲇᲁᛵ.ᲇᛲᛲᛳ);
                ᛸᛴᛷᛷ.ᛳᲈᲁᛲ(r8, 0, r5, 1, this.ᲁᲈᲁᛶ);
            }
            int i6 = r1.ᲈᛵᲇᛶ;
            if ((i6 & 512) != 0) {
                r1.ᲈᛵᲇᛶ = i6 & (-513);
                ᛸᛳᛶᛶ r9 = r7.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                r9.ᛶᛲᲈᲈ(ᛱᛶᲈᛳ.ᲇᛲᛲᛳ);
                ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r9, 0, r1);
                int i7 = r1.ᲈᛵᲇᛶ;
                r1.ᲈᛵᲇᛶ = i7 & (-129);
                if ((i7 & 1024) != 0) {
                    r1.ᲈᛵᲇᛶ = i7 & (-1153);
                    if (this.ᛳᲈᲁᛲ == this.ᛶᲈᛸ.ᛸᛳᛱᛷ) {
                        this.ᲇᲈᛷᲈ = false;
                        this.ᛳᲈᲁᛲ = -1;
                    }
                }
            }
        }
        if (r1 != null) {
            int i8 = r1.ᲈᛵᲇᛶ;
            if ((i8 & 16) != 0 || ((i8 & 1) == 0 && !this.ᛵᛷᛶ)) {
                r4 = null;
            } else {
                if (r1.ᲇᛲᛲᛳ == null) {
                    if (this.ᛸᛲᲁᲀ) {
                        ᛱᛵᲇᛱ r10 = this.ᲁᛱᲀᲈ;
                        r3 = r10.ᲈᛵᲇᛶ(r10.ᛸᛴᲈᛳ);
                    } else {
                        ᲁᛳᲁᛵ r11 = this.ᛶᲈᛸ;
                        r3 = r11.ᛶᛴᛵᲁ(r11.ᛸᛳᛱᛷ);
                    }
                    r1.ᲇᛲᛲᛳ = r3;
                }
                r1.ᲈᛵᲇᛶ &= -5;
                r4 = r1;
            }
        } else {
            r4 = null;
        }
        ᲇᲈᛱᛵ(false);
        return r4;
    }

    public final void ᛸᛴᲈᛳ() {
        ᛲᛶᲀ r0 = new ᛲᛶᲀ();
        if (this.ᲇᲀᛴᛸ) {
            r0.ᲈᛵᲇᛶ();
        }
        if (this.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ()) {
            r0.ᲇᲈᛱᛵ = new ᛱᛲᛱᲀ();
        }
        this.ᛵᛸᛵᛴ = r0;
        ᛱᛵᲇᛱ r1 = r0.ᛸᛲᛵᲁ();
        r1.ᲇᛸᛵᛶ(true);
        this.ᲁᛱᲀᲈ = r1;
    }

    public final ᲁᲁᛶ ᛸᲀᲇᛲ(ᲁᲁᛶ r3, ᲁᲁᛶ r4) {
        r3.getClass();
        ᲇᲁᛲᛳ r0 = new ᲇᲁᛲᛳ(r3);
        r0.putAll(r4);
        ᲁᲁᛶ r5 = r0.ᛶᛴᛵᲁ();
        ᲀᛱᛶ(204, ᛱᛶᛲᛵ.ᛸᛲᛵᲁ);
        ᛱᛸᛷᛸ();
        ᛲᛲᛱᲀ(r5);
        ᛱᛸᛷᛸ();
        ᛲᛲᛱᲀ(r4);
        ᲇᲈᛱᛵ(false);
        return r5;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0090 A[LOOP:1: B:20:0x0043->B:35:0x0090, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[EDGE_INSN: B:43:0x0093->B:36:0x0093 BREAK  A[LOOP:1: B:20:0x0043->B:35:0x0090], SYNTHETIC] */
    public final void ᛸᲁᲈᲀ(ᛴᲀᛶᛷ r18) {
        ArrayList arrayList = this.ᲁᛵᲀᛵ;
        for (int i = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList); -1 < i; i--) {
            ᛷᲈᲀᛳ r4 = (ᛷᲈᲀᛳ) arrayList.get(i);
            ᛷᛳᲁᛵ r5 = r4.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ;
            ᛷᛳᲁᛵ r3 = r5 != null ? ᛸᲁᲇᛱ.ᲇᛸᛵᛶ(r5) : null;
            if (r3 == null || !r3.ᛶᛴᛵᲁ()) {
                arrayList.remove(i);
            } else {
                int i2 = r4.ᲈᛵᲇᛶ;
                int i3 = r3.ᛶᛴᛵᲁ;
                if (i2 != i3) {
                    r4.ᲈᛵᲇᛶ = i3;
                }
            }
        }
        Object[] objArr = r18.ᲈᛵᲇᛶ;
        Object[] objArr2 = r18.ᲇᛲᛲᛳ;
        long[] jArr = r18.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j = jArr[i4];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((255 & j) < 128) {
                            int i7 = (i4 << 3) + i6;
                            Object obj = objArr[i7];
                            Object obj2 = objArr2[i7];
                            ᛸᛳᲇᲇ r14 = (ᛸᛳᲇᲇ) obj;
                            ᛷᛳᲁᛵ r15 = r14.ᲇᛲᛲᛳ;
                            if (r15 != null) {
                                int i8 = ᛸᲁᲇᛱ.ᲇᛸᛵᛶ(r15).ᛶᛴᛵᲁ;
                                if (obj2 == ᛴᛳᛳᛵ.ᲇᲈᛱᛵ) {
                                    obj2 = null;
                                }
                                arrayList.add(new ᛷᲈᲀᛳ(r14, i8, obj2));
                            }
                        }
                        j >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        ᲁᛷᛲᛴ.ᛴᛸᲁᛷ(arrayList, ᲈᛳᛷᛷ.ᲇᛲᛲᛳ);
    }

    public final void ᲀᛱᛶ(int i, ᛷᛲᛴᲀ r4) {
        ᛸᛲᲁᲀ(i, 0, r4, null);
    }

    public final Object ᲀᛵᛵᲁ(ᛵᛵᛶᲀ r1) {
        return ᲁᛲᲇᛳ.ᛶᛱᛳᛸ(ᲁᲈᛳᛸ(), r1);
    }

    public final boolean ᲀᛷᛲᲈ(ᛸᛳᲇᲇ r6, Object obj) {
        ᛷᛳᲁᛵ r0 = r6.ᲇᛲᛲᛳ;
        if (r0 == null) {
            return false;
        }
        int i = this.ᛶᲈᛸ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(ᛸᲁᲇᛱ.ᲇᛸᛵᛶ(r0));
        if (!this.ᲀᲈᛳᲁ || i < this.ᛶᲈᛸ.ᛲᛲᛸᲈ) {
            return false;
        }
        ArrayList arrayList = this.ᲁᛵᲀᛵ;
        int i2 = ᲈᛳᛷᛷ.ᛶᛲᲁᲀ(i, arrayList);
        if (i2 < 0) {
            int i3 = -(i2 + 1);
            if (!(obj instanceof ᛱᛸᲇᛱ)) {
                obj = null;
            }
            arrayList.add(i3, new ᛷᲈᲀᛳ(r6, i, obj));
            return true;
        }
        ᛷᲈᲀᛳ r5 = (ᛷᲈᲀᛳ) arrayList.get(i2);
        if (!(obj instanceof ᛱᛸᲇᛱ)) {
            r5.ᲇᛲᛲᛳ = null;
            return true;
        }
        Object obj2 = r5.ᲇᛲᛲᛳ;
        if (obj2 == null) {
            r5.ᲇᛲᛲᛳ = obj;
            return true;
        }
        if (obj2 instanceof ᛷᛲᛱᲇ) {
            ((ᛷᛲᛱᲇ) obj2).ᛶᛴᛵᲁ(obj);
            return true;
        }
        int i4 = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
        ᛷᛲᛱᲇ r1 = new ᛷᛲᛱᲇ(2);
        r1.ᛸᛳᛱᛷ(obj2);
        r1.ᛸᛳᛱᛷ(obj);
        r5.ᲇᛲᛲᛳ = r1;
        return true;
    }

    public final int ᲀᲈᛳᲁ(int i) {
        int i2 = this.ᛶᲈᛸ.ᛵᛷᛶ(i) + 1;
        int i3 = 0;
        while (i2 < i) {
            if (!this.ᛶᲈᛸ.ᛷᲈᛸᲀ(i2)) {
                i3++;
            }
            i2 += this.ᛶᲈᛸ.ᲈᛵᲇᛶ[(i2 * 5) + 3];
        }
        return i3;
    }

    public final void ᲁᛱᲀᲈ() throws Throwable {
        int i;
        ᲇᛱᲈᛵ(this.ᛶᲈᛸ.ᛲᛲᛸᲈ);
        ᛷᲇᲈᲇ r8 = this.ᲇᛱᲈᛵ;
        r8.ᛸᛲᛵᲁ(false);
        ᛸᛶᲇᲁ r1 = r8.ᛸᛲᛵᲁ;
        ᛶᲁᲀᲁ r2 = r8.ᛶᛴᛵᲁ;
        ᲁᛳᲁᛵ r3 = r2.ᛶᲈᛸ;
        if (r3.ᲇᛲᛲᛳ > 0 && r1.ᛶᛴᛵᲁ(-2) != (i = r3.ᛸᛳᛱᛷ)) {
            if (!r8.ᲇᛲᛲᛳ && r8.ᲇᛸᛵᛶ) {
                r8.ᛸᛲᛵᲁ(false);
                r8.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᲁᛴᛵᛷ.ᲇᛲᛲᛳ);
                r8.ᲇᛲᛲᛳ = true;
            }
            if (i > 0) {
                ᛷᛳᲁᛵ r4 = r3.ᛶᛴᛵᲁ(i);
                r1.ᲇᛲᛲᛳ(i);
                r8.ᛸᛲᛵᲁ(false);
                ᛸᛳᛶᛶ r5 = r8.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                r5.ᛶᛲᲈᲈ(ᛳᛶᛷ.ᲇᛲᛲᛳ);
                ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r5, 0, r4);
                r8.ᲇᛲᛲᛳ = true;
            }
        }
        r8.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᛸᛸᛷ.ᲇᛲᛲᛳ);
        int i2 = r8.ᛴᛱᛲᛵ;
        ᲁᛳᲁᛵ r6 = r2.ᛶᲈᛸ;
        r8.ᛴᛱᛲᛵ = r6.ᲈᛵᲇᛶ[(r6.ᛲᛲᛸᲈ * 5) + 3] + i2;
    }

    public final void ᲁᛱᲇᛳ(ᛴᲀᛶᛷ r10, ᛶᲀᲇᲁ r11) {
        ArrayList arrayList = this.ᲁᛵᲀᛵ;
        if (this.ᲀᲈᛳᲁ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Reentrant composition is not supported");
        }
        this.ᛲᛲᛸᲈ.ᲈᛶᛱᛳ();
        Trace.beginSection("Compose:recompose");
        try {
            this.ᲁᛵᛵᛶ = Long.hashCode(ᛲᲁᲈᲇ.ᲁᲈᲁᛶ().ᛲᛲᛸᲈ());
            this.ᛸᛴᲈᛳ = null;
            ᛸᲁᲈᲀ(r10);
            this.ᛷᲈᛸᲀ = 0;
            this.ᲀᲈᛳᲁ = true;
            try {
                ᛲᲁᛷᛶ();
                Object obj = ᛱᛸᛷᛸ();
                if (obj != r11 && r11 != null) {
                    ᛲᛲᛱᲀ(r11);
                }
                ᛴᛴᛸᛷ r5 = this.ᛱᛸᛷᛸ;
                ᛵᲈᛴᛳ r6 = ᲈᛲᛴᛸ.ᛶᛴᛵᲁ();
                try {
                    r6.ᲈᛵᲇᛶ(r5);
                    ᛷᛲᛴᲀ r7 = ᛱᛶᛲᛵ.ᛶᛴᛵᲁ;
                    if (r11 != null) {
                        ᲀᛱᛶ(200, r7);
                        ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, r11);
                        r11.ᛴᛱᛲᛵ(this, 1);
                        ᲇᲈᛱᛵ(false);
                    } else if (!this.ᲈᛴᛱᲇ || obj == null || obj.equals(ᛷᲈᲀᛵ.ᛶᛴᛵᲁ)) {
                        ᛴᛸᲁᛷ();
                    } else {
                        ᲀᛱᛶ(200, r7);
                        ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, obj);
                        ᛶᲀᲇᲁ r4 = (ᛶᲀᲇᲁ) obj;
                        ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, r4);
                        r4.ᛴᛱᛲᛵ(this, 1);
                        ᲇᲈᛱᛵ(false);
                    }
                    r6.ᛷᲈᛸᲀ(r6.ᲁᲈᲁᛶ - 1);
                    ᲈᛶᛱᛳ();
                    this.ᲀᲈᛳᲁ = false;
                    arrayList.clear();
                    if (!this.ᲁᛱᲀᲈ.ᲈᛴᛱᲇ) {
                        ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Check failed");
                    }
                    ᛸᛴᲈᛳ();
                    Trace.endSection();
                } catch (Throwable th) {
                    r6.ᛷᲈᛸᲀ(r6.ᲁᲈᲁᛶ - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    ᛳᛱᛶᛸ.ᛸᛴᲈᛳ(th2, new ᛴᲁᛴᛵ(this, (byte) 1));
                    throw th2;
                } catch (Throwable th3) {
                    this.ᲀᲈᛳᲁ = false;
                    arrayList.clear();
                    ᛶᛴᛵᲁ();
                    if (!this.ᲁᛱᲀᲈ.ᲈᛴᛱᲇ) {
                        ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Check failed");
                    }
                    ᛸᛴᲈᛳ();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    public final void ᲁᛵᛵᛶ(ArrayList arrayList) {
        ᛶᲁᲀᲁ r0 = this;
        ᛵᛳᛱᛴ r1 = r0.ᛴᛱᛲᛵ;
        ᛷᲇᲈᲇ r6 = r0.ᲇᛱᲈᛵ;
        ᛵᛳᛱᛴ r7 = r6.ᲈᛵᲇᛶ;
        try {
            r6.ᲈᛵᲇᛶ = r1;
            r1.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᛸᛲᛲᛱ.ᲇᛲᛲᛳ);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                ᲇᲀᛶᛲ r2 = (ᲇᲀᛶᛲ) arrayList.get(i);
                ᲀᛳᲇᲁ r3 = (ᲀᛳᲇᲁ) r2.ᛴᛱᛲᛵ;
                r3.getClass();
                ᛷᛳᲁᛵ r4 = ᛸᲁᲇᛱ.ᲇᛸᛵᛶ(null);
                ᛲᛶᲀ r5 = ᛵᲈᛲᲈ.ᛶᛴᛵᲁ(null);
                int i2 = r5.ᛶᛴᛵᲁ(r4);
                ᲀᛸᲇ r12 = new ᲀᛸᲇ();
                r6.ᲈᛵᲇᛶ();
                ᛸᛳᛶᛶ r8 = r6.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                r8.ᛶᛲᲈᲈ(ᲈᛴᲁᛱ.ᲇᛲᛲᛳ);
                ᛸᛴᛷᛷ.ᛳᲈᲁᛲ(r8, 0, r12, 1, r4);
                if (r5 == r0.ᛵᛸᛵᛴ) {
                    if (!r0.ᲁᛱᲀᲈ.ᲈᛴᛱᲇ) {
                        ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Check failed");
                    }
                    r0.ᛸᛴᲈᛳ();
                }
                ᲁᛳᲁᛵ r14 = r5.ᲇᛲᛲᛳ();
                try {
                    r14.ᛸᛳᛶᲁ(i2);
                    r6.ᛴᛱᛲᛵ = i2;
                    ᛵᛳᛱᛴ r15 = new ᛵᛳᛱᛴ();
                    r0.ᛶᲈᛸ(null, null, null, ᛶᛳᛲᲇ.ᛴᛱᛲᛵ, new ᛱᛴᛴᛵ(r0, r15, r14, r3));
                    ᛵᛳᛱᛴ r9 = r6.ᲈᛵᲇᛶ;
                    r9.getClass();
                    if (!r15.ᲇᛸᛵᛶ.ᛵᛱᛲᛴ()) {
                        ᛸᛳᛶᛶ r10 = r9.ᲇᛸᛵᛶ;
                        r10.ᛶᛲᲈᲈ(ᛶᛲᛷᲀ.ᲇᛲᛲᛳ);
                        ᛸᛴᛷᛷ.ᛳᲈᲁᛲ(r10, 0, r15, 1, r12);
                    }
                    r14.ᲇᛲᛲᛳ();
                    r6.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᛷᲈᲇ.ᲇᛲᛲᛳ);
                    i++;
                    r0 = this;
                } catch (Throwable th) {
                    r14.ᲇᛲᛲᛳ();
                    throw th;
                }
            }
            r6.ᲈᛵᲇᛶ();
            r6.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᲁᛸᛵᛳ.ᲇᛲᛲᛳ);
            r6.ᛴᛱᛲᛵ = 0;
            r6.ᲈᛵᲇᛶ = r7;
        } catch (Throwable th2) {
            r6.ᲈᛵᲇᛶ = r7;
            throw th2;
        }
    }

    public final void ᲁᛵᲀᛵ() {
        if (this.ᲀᲈᛳᲁ || this.ᛳᲈᲁᛲ != 0) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("Cannot disable reuse from root if it was caused by other groups");
        }
        this.ᛳᲈᲁᛲ = -1;
        this.ᲇᲈᛷᲈ = false;
    }

    public final ᲁᲁᛶ ᲁᲈᛳᛸ() {
        ᲁᲁᛶ r1;
        ᲁᲁᛶ r0 = this.ᛵᛱᛲᛴ;
        if (r0 != null) {
            return r0;
        }
        int i = this.ᛶᲈᛸ.ᛸᛳᛱᛷ;
        boolean z = this.ᛸᛲᲁᲀ;
        ᛷᛲᛴᲀ r2 = ᛱᛶᛲᛵ.ᲇᛲᛲᛳ;
        if (z && this.ᛷᲀᛴᛱ) {
            int i2 = this.ᲁᛱᲀᲈ.ᛸᛴᲈᛳ;
            while (i2 > 0) {
                if (this.ᲁᛱᲀᲈ.ᛸᛳᛶᲁ(i2) == 202 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᛱᲀᲈ.ᲁᛵᲀᛵ(i2), r2)) {
                    ᲁᲁᛶ r3 = (ᲁᲁᛶ) this.ᲁᛱᲀᲈ.ᲇᲈᛱᛵ(i2);
                    this.ᛵᛱᛲᛴ = r3;
                    return r3;
                }
                ᛱᛵᲇᛱ r4 = this.ᲁᛱᲀᲈ;
                i2 = r4.ᛱᛸᛷᛸ(r4.ᲈᛵᲇᛶ, i2);
            }
        }
        if (this.ᛶᲈᛸ.ᲇᛲᛲᛳ > 0) {
            while (i > 0) {
                if (this.ᛶᲈᛸ.ᛸᛳᛱᛷ(i) == 202) {
                    ᲁᛳᲁᛵ r5 = this.ᛶᲈᛸ;
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᲇᲈᛱᛵ(r5.ᲈᛵᲇᛶ, i), r2)) {
                        ᛱᛲᛱᲀ r6 = this.ᛸᛴᲈᛳ;
                        if (r6 == null || (r1 = (ᲁᲁᛶ) r6.ᲈᛵᲇᛶ(i)) == null) {
                            ᲁᛳᲁᛵ r7 = this.ᛶᲈᛸ;
                            r1 = (ᲁᲁᛶ) r7.ᲈᛵᲇᛶ(r7.ᲈᛵᲇᛶ, i);
                        }
                        this.ᛵᛱᛲᛴ = r1;
                        return r1;
                    }
                }
                i = this.ᛶᲈᛸ.ᛵᛷᛶ(i);
            }
        }
        ᲁᲁᛶ r8 = this.ᛵᲇᛴᲇ;
        this.ᛵᛱᛲᛴ = r8;
        return r8;
    }

    public final boolean ᲁᲈᲁᛶ(Object obj) {
        if (ᛱᛸᛷᛸ() == obj) {
            return false;
        }
        ᛲᛲᛱᲀ(obj);
        return true;
    }

    public final void ᲇᛱᲈᛵ(int i) throws Throwable {
        boolean z = this.ᛶᲈᛸ.ᲁᲈᛳᛸ(i);
        ᛷᲇᲈᲇ r1 = this.ᲇᛱᲈᛵ;
        if (z) {
            r1.ᲇᛲᛲᛳ();
            Object obj = this.ᛶᲈᛸ.ᲁᛱᲇᛳ(i);
            r1.ᲇᛲᛲᛳ();
            r1.ᲁᲈᲁᛶ.add(obj);
        }
        ᲁᛳᛵᲀ(this, i, z, 0);
        r1.ᲇᛲᛲᛳ();
        if (z) {
            r1.ᛶᛴᛵᲁ();
        }
    }

    public final boolean ᲇᛲᛲᛳ(float f) {
        Object obj = ᛱᛸᛷᛸ();
        if ((obj instanceof Float) && f == ((Number) obj).floatValue()) {
            return false;
        }
        ᛲᛲᛱᲀ(Float.valueOf(f));
        return true;
    }

    public final ᛶᲁᲀᲁ ᲇᛳᛸᛱ(int i) {
        ᛸᛳᲇᲇ r3;
        boolean z;
        ᛷᲀᛸᛶ(i);
        boolean z2 = this.ᛸᛲᲁᲀ;
        ᛷᛲᛴᛵ r0 = this.ᛲᛲᛸᲈ;
        ArrayList arrayList = this.ᲇᛵᲀᛷ;
        ᲇᛸᲇᛶ r2 = this.ᲁᲈᲁᛶ;
        if (z2) {
            ᛸᛳᲇᲇ r7 = new ᛸᛳᲇᲇ(r2);
            arrayList.add(r7);
            ᛲᛲᛱᲀ(r7);
            r7.ᲇᛸᛵᛶ = this.ᲁᛵᛵᛶ;
            r7.ᲈᛵᲇᛶ &= -17;
            r0.ᲈᛶᛱᛳ();
            return this;
        }
        int i2 = this.ᛶᲈᛸ.ᛸᛳᛱᛷ;
        ArrayList arrayList2 = this.ᲁᛵᲀᛵ;
        int i3 = ᲈᛳᛷᛷ.ᛶᛲᲁᲀ(i2, arrayList2);
        ᛷᲈᲀᛳ r8 = i3 >= 0 ? (ᛷᲈᲀᛳ) arrayList2.remove(i3) : null;
        Object obj = this.ᛶᲈᛸ.ᛶᛲᲁᲀ();
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj, ᛷᲈᲀᛵ.ᛶᛴᛵᲁ)) {
            r3 = new ᛸᛳᲇᲇ(r2);
            ᛲᛲᛱᲀ(r3);
        } else {
            r3 = (ᛸᛳᲇᲇ) obj;
        }
        if (r8 == null) {
            int i4 = r3.ᲈᛵᲇᛶ;
            if ((i4 & 64) != 0) {
                r3.ᲈᛵᲇᛶ = i4 & (-65);
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        int i5 = r3.ᲈᛵᲇᛶ;
        r3.ᲈᛵᲇᛶ = z ? i5 | 8 : i5 & (-9);
        arrayList.add(r3);
        r3.ᲇᛸᛵᛶ = this.ᲁᛵᛵᛶ;
        r3.ᲈᛵᲇᛶ &= -17;
        r0.ᲈᛶᛱᛳ();
        int i6 = r3.ᲈᛵᲇᛶ;
        if ((i6 & 256) != 0) {
            r3.ᲈᛵᲇᛶ = (i6 & (-257)) | 512;
            ᛸᛳᛶᛶ r9 = this.ᲇᛱᲈᛵ.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
            r9.ᛶᛲᲈᲈ(ᛶᛱᲇᲁ.ᲇᛲᛲᛳ);
            ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r9, 0, r3);
            if (!this.ᲇᲈᛷᲈ) {
                int i7 = r3.ᲈᛵᲇᛶ;
                if ((i7 & 128) != 0) {
                    this.ᲇᲈᛷᲈ = true;
                    this.ᛳᲈᲁᛲ = this.ᛶᲈᛸ.ᛸᛳᛱᛷ;
                    r3.ᲈᛵᲇᛶ = i7 | 1024;
                }
            }
        }
        return this;
    }

    public final void ᲇᛴᲈᲈ(Object obj) {
        if (obj instanceof ᲀᛴᛲᛴ) {
            ᛷᲇᛸᛲ r0 = new ᛷᲇᛸᛲ((ᲀᛴᛲᛴ) obj, this.ᛶᛲᲁᲀ - 1);
            if (this.ᛸᛲᲁᲀ) {
                ᛸᛳᛶᛶ r1 = this.ᲇᛱᲈᛵ.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                r1.ᛶᛲᲈᲈ(ᛸᲇᛶᛷ.ᲇᛲᛲᛳ);
                ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r1, 0, r0);
            }
            this.ᛸᛲᛵᲁ.add(obj);
            obj = r0;
        }
        ᛲᛲᛱᲀ(obj);
    }

    public final List ᲇᛵᲀᛷ() {
        ᛸᲈᛸᲀ r5 = this.ᲈᛵᲇᛶ;
        ᲇᛷᛲᛴ r0 = r5.ᛲᛲᛸᲈ();
        ᲇᛸᲇᛶ r1 = r0 != null ? (ᲇᛸᲇᛶ) r0 : null;
        if (r1 != null) {
            ᛲᛶᲀ r2 = r1.ᛷᲈᛸᲀ;
            ᲁᛳᲁᛵ r3 = ᛵᲈᛲᲈ.ᛶᛴᛵᲁ(r2).ᲇᛲᛲᛳ();
            try {
                Integer num = ᛳᲁᛲᲁ.ᛷᲈᛸᲀ(r3, r5, 0, r3.ᲇᛲᛲᛳ);
                r3.ᲇᛲᛲᛳ();
                if (num != null) {
                    ᲁᛳᲁᛵ r4 = ᛵᲈᛲᲈ.ᛶᛴᛵᲁ(r2).ᲇᛲᛲᛳ();
                    try {
                        return ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(ᛳᲁᛲᲁ.ᲇᲀᛴᛸ(r4, num.intValue(), 0), r1.ᲇᲈᛷᲈ.ᲇᛵᲀᛷ());
                    } finally {
                        r4.ᲇᛲᛲᛳ();
                    }
                }
            } catch (Throwable th) {
                r3.ᲇᛲᛲᛳ();
                throw th;
            }
        }
        return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
    }

    public final boolean ᲇᛸᛵᛶ(long j) {
        Object obj = ᛱᛸᛷᛸ();
        if ((obj instanceof Long) && j == ((Number) obj).longValue()) {
            return false;
        }
        ᛲᛲᛱᲀ(Long.valueOf(j));
        return true;
    }

    public final void ᲇᲀᛴᛸ(ᲁᲁᛶ r10, Object obj) {
        ᛸᛲᲁᲀ(126665345, 0, null, null);
        ᛱᛸᛷᛸ();
        ᛲᛲᛱᲀ(obj);
        long j = this.ᛶᛷᛷᛶ;
        try {
            this.ᛶᛷᛷᛶ = 126665345L;
            if (this.ᛸᛲᲁᲀ) {
                ᛱᛵᲇᛱ.ᲇᲈᛷᲈ(this.ᲁᛱᲀᲈ);
            }
            boolean z = (this.ᛸᛲᲁᲀ || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᲈᛸ.ᛴᛱᛲᛵ(), r10)) ? false : true;
            if (z) {
                ᛷᲀᛴᛱ(r10);
            }
            ᛸᛲᲁᲀ(202, 0, ᛱᛶᛲᛵ.ᲇᛲᛲᛳ, r10);
            this.ᛵᛱᛲᛴ = null;
            boolean z2 = this.ᲈᛴᛱᲇ;
            this.ᲈᛴᛱᲇ = z;
            ᲁᛷᛷᛴ r11 = new ᲁᛷᛷᛴ(-59194059, true, new ᲁᲈᛳᛸ(obj, (byte) 4));
            ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, r11);
            r11.ᛴᛱᛲᛵ(this, 1);
            this.ᲈᛴᛱᲇ = z2;
            ᲇᲈᛱᛵ(false);
            this.ᛵᛱᛲᛴ = null;
            this.ᛶᛷᛷᛶ = j;
            ᲇᲈᛱᛵ(false);
        } catch (Throwable th) {
            try {
                ᛳᛱᛶᛸ.ᛸᛴᲈᛳ(th, new ᛴᲁᛴᛵ(this, (byte) 2));
                throw th;
            } catch (Throwable th2) {
                ᲇᲈᛱᛵ(false);
                this.ᛵᛱᛲᛴ = null;
                this.ᛶᛷᛷᛶ = j;
                ᲇᲈᛱᛵ(false);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x0395  */
    /* JADX WARN: Code duplicated, block: B:197:0x0502  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    public final void ᲇᲈᛱᛵ(boolean z) {
        long jRotateRight;
        ᛸᛶᲇᲁ r21;
        ArrayList arrayList;
        int i;
        ?? r3;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        ᛸᛶᲇᲁ r22;
        int i7;
        ᛷᛲᛱᲇ r23;
        int i8;
        int i9;
        ArrayList arrayList2;
        ArrayList arrayList3;
        HashSet hashSet;
        int i10;
        int i11;
        Object[] objArr;
        long[] jArr;
        int i12;
        Object[] objArr2;
        long[] jArr2;
        int i13;
        Object[] objArr3;
        long[] jArr3;
        int i14;
        Object[] objArr4;
        long[] jArr4;
        long jRotateRight2;
        ᛸᛶᲇᲁ r1 = this.ᲁᛱᲇᛳ;
        int i15 = r1.ᛶᛴᛵᲁ[r1.ᲈᛵᲇᛶ - 2] - 1;
        boolean z2 = this.ᛸᛲᲁᲀ;
        ᛴᛶᛲᲀ r5 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        if (z2) {
            ᛱᛵᲇᛱ r4 = this.ᲁᛱᲀᲈ;
            int i16 = r4.ᛸᛴᲈᛳ;
            int i17 = r4.ᛸᛳᛶᲁ(i16);
            Object obj = this.ᲁᛱᲀᲈ.ᲁᛵᲀᛵ(i16);
            Object obj2 = this.ᲁᛱᲀᲈ.ᲇᲈᛱᛵ(i16);
            if (obj != null) {
                jRotateRight2 = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ, 3) ^ ((long) (obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode())), 3);
            } else if (obj2 == null || i17 != 207 || obj2.equals(r5)) {
                jRotateRight2 = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ ^ ((long) i15), 3) ^ ((long) i17), 3);
            } else {
                this.ᛶᛷᛷᛶ = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ ^ ((long) i15), 3) ^ ((long) obj2.hashCode()), 3);
            }
            this.ᛶᛷᛷᛶ = jRotateRight2;
        } else {
            ᲁᛳᲁᛵ r6 = this.ᛶᲈᛸ;
            int i18 = r6.ᛸᛳᛱᛷ;
            int i19 = r6.ᛸᛳᛱᛷ(i18);
            ᲁᛳᲁᛵ r9 = this.ᛶᲈᛸ;
            Object obj3 = r9.ᲇᲈᛱᛵ(r9.ᲈᛵᲇᛶ, i18);
            ᲁᛳᲁᛵ r10 = this.ᛶᲈᛸ;
            Object obj4 = r10.ᲈᛵᲇᛶ(r10.ᲈᛵᲇᛶ, i18);
            if (obj3 != null) {
                jRotateRight = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ, 3) ^ ((long) (obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj3.hashCode())), 3);
            } else if (obj4 == null || i19 != 207 || obj4.equals(r5)) {
                jRotateRight = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ ^ ((long) i15), 3) ^ ((long) i19), 3);
            } else {
                this.ᛶᛷᛷᛶ = Long.rotateRight(Long.rotateRight(this.ᛶᛷᛷᛶ ^ ((long) i15), 3) ^ ((long) obj4.hashCode()), 3);
            }
            this.ᛶᛷᛷᛶ = jRotateRight;
        }
        int i20 = this.ᲁᲈᛳᛸ;
        ᛲᲁᲇᲈ r7 = this.ᲀᛵᛵᲁ;
        ArrayList arrayList4 = this.ᲁᛵᲀᛵ;
        ᛷᲇᲈᲇ r11 = this.ᲇᛱᲈᛵ;
        if (r7 != null) {
            ᛱᛲᛱᲀ r12 = r7.ᲇᛸᛵᛶ;
            int i21 = r7.ᲈᛵᲇᛶ;
            ArrayList arrayList5 = r7.ᛶᛴᛵᲁ;
            if (arrayList5.size() > 0) {
                ArrayList arrayList6 = r7.ᛸᛲᛵᲁ;
                HashSet hashSet2 = new HashSet(arrayList6.size());
                int size = arrayList6.size();
                for (int i22 = 0; i22 < size; i22++) {
                    hashSet2.add(arrayList6.get(i22));
                }
                i = -1;
                int i23 = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
                ᛷᛲᛱᲇ r8 = new ᛷᛲᛱᲇ();
                int size2 = arrayList6.size();
                int size3 = arrayList5.size();
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                while (i24 < size3) {
                    ᛴᲀᲈᛲ r13 = (ᛴᲀᲈᛲ) arrayList5.get(i24);
                    if (hashSet2.contains(r13)) {
                        r22 = r1;
                        i7 = i24;
                        if (!r8.ᲇᛲᛲᛳ(r13)) {
                            int i27 = i25;
                            if (i27 < size2) {
                                ᛴᲀᲈᛲ r14 = (ᛴᲀᲈᛲ) arrayList6.get(i27);
                                if (r14 != r13) {
                                    ᲁᲁᛸᛴ r15 = (ᲁᲁᛸᛴ) r12.ᲈᛵᲇᛶ(r14.ᲇᛲᛲᛳ);
                                    int i28 = r15 != null ? r15.ᲈᛵᲇᛶ : -1;
                                    r8.ᛶᛴᛵᲁ(r14);
                                    i10 = i26;
                                    if (i28 != i10) {
                                        ᲁᲁᛸᛴ r16 = (ᲁᲁᛸᛴ) r12.ᲈᛵᲇᛶ(r14.ᲇᛲᛲᛳ);
                                        int i29 = r16 != null ? r16.ᲇᛲᛲᛳ : r14.ᛸᛲᛵᲁ;
                                        r23 = r8;
                                        int i30 = i28 + i21;
                                        i8 = size2;
                                        int i31 = i10 + i21;
                                        i9 = i21;
                                        if (i29 > 0) {
                                            int i32 = r11.ᲁᲈᛳᛸ;
                                            if (i32 > 0) {
                                                arrayList2 = arrayList5;
                                                if (r11.ᲀᛵᛵᲁ == i30 - i32 && r11.ᛷᲈᛸᲀ == i31 - i32) {
                                                    r11.ᲁᲈᛳᛸ = i32 + i29;
                                                }
                                            } else {
                                                arrayList2 = arrayList5;
                                            }
                                            r11.ᲇᛲᛲᛳ();
                                            r11.ᲀᛵᛵᲁ = i30;
                                            r11.ᛷᲈᛸᲀ = i31;
                                            r11.ᲁᲈᛳᛸ = i29;
                                        } else {
                                            arrayList2 = arrayList5;
                                            r11.getClass();
                                        }
                                        if (i28 <= i10) {
                                            int i33 = i29;
                                            arrayList4 = arrayList4;
                                            arrayList3 = arrayList6;
                                            hashSet = hashSet2;
                                            if (i10 > i28) {
                                                Object[] objArr5 = r12.ᲇᛲᛲᛳ;
                                                long[] jArr5 = r12.ᛶᛴᛵᲁ;
                                                int length = jArr5.length - 2;
                                                if (length >= 0) {
                                                    int i34 = 0;
                                                    while (true) {
                                                        long j = jArr5[i34];
                                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i35 = 8 - ((~(i34 - length)) >>> 31);
                                                            int i36 = 0;
                                                            while (i36 < i35) {
                                                                if ((j & 255) < 128) {
                                                                    objArr2 = objArr5;
                                                                    ᲁᲁᛸᛴ r17 = (ᲁᲁᛸᛴ) objArr5[(i34 << 3) + i36];
                                                                    jArr2 = jArr5;
                                                                    int i37 = r17.ᲈᛵᲇᛶ;
                                                                    i13 = i28;
                                                                    if (i28 <= i37 && i37 < i13 + i33) {
                                                                        r17.ᲈᛵᲇᛶ = (i37 - i13) + i10;
                                                                    } else if (i13 + 1 <= i37 && i37 < i10) {
                                                                        r17.ᲈᛵᲇᛶ = i37 - i33;
                                                                    }
                                                                } else {
                                                                    objArr2 = objArr5;
                                                                    jArr2 = jArr5;
                                                                    i13 = i28;
                                                                }
                                                                j >>= 8;
                                                                i36++;
                                                                jArr5 = jArr2;
                                                                objArr5 = objArr2;
                                                                i28 = i13;
                                                            }
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i12 = i28;
                                                            if (i35 != 8) {
                                                                break;
                                                            }
                                                        } else {
                                                            objArr = objArr5;
                                                            jArr = jArr5;
                                                            i12 = i28;
                                                        }
                                                        if (i34 == length) {
                                                            break;
                                                        }
                                                        i34++;
                                                        jArr5 = jArr;
                                                        objArr5 = objArr;
                                                        i28 = i12;
                                                    }
                                                }
                                            }
                                        } else {
                                            Object[] objArr6 = r12.ᲇᛲᛲᛳ;
                                            long[] jArr6 = r12.ᛶᛴᛵᲁ;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                arrayList3 = arrayList6;
                                                hashSet = hashSet2;
                                                int i38 = 0;
                                                while (true) {
                                                    long j2 = jArr6[i38];
                                                    int i39 = i29;
                                                    arrayList4 = arrayList4;
                                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i40 = 8 - ((~(i38 - length2)) >>> 31);
                                                        int i41 = 0;
                                                        while (i41 < i40) {
                                                            if ((j2 & 255) < 128) {
                                                                i14 = i41;
                                                                ᲁᲁᛸᛴ r18 = (ᲁᲁᛸᛴ) objArr6[(i38 << 3) + i41];
                                                                objArr4 = objArr6;
                                                                int i42 = r18.ᲈᛵᲇᛶ;
                                                                jArr4 = jArr6;
                                                                if (i28 <= i42 && i42 < i28 + i39) {
                                                                    r18.ᲈᛵᲇᛶ = (i42 - i28) + i10;
                                                                } else if (i10 <= i42 && i42 < i28) {
                                                                    r18.ᲈᛵᲇᛶ = i42 + i39;
                                                                }
                                                            } else {
                                                                i14 = i41;
                                                                objArr4 = objArr6;
                                                                jArr4 = jArr6;
                                                            }
                                                            j2 >>= 8;
                                                            i41 = i14 + 1;
                                                            objArr6 = objArr4;
                                                            jArr6 = jArr4;
                                                        }
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                        if (i40 != 8) {
                                                            break;
                                                        }
                                                    } else {
                                                        objArr3 = objArr6;
                                                        jArr3 = jArr6;
                                                    }
                                                    if (i38 == length2) {
                                                        break;
                                                    }
                                                    i38++;
                                                    arrayList4 = arrayList4;
                                                    i29 = i39;
                                                    objArr6 = objArr3;
                                                    jArr6 = jArr3;
                                                }
                                            }
                                        }
                                        i11 = i7;
                                    } else {
                                        r23 = r8;
                                        i8 = size2;
                                        i9 = i21;
                                        arrayList2 = arrayList5;
                                    }
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i11 = i7;
                                } else {
                                    arrayList4 = arrayList4;
                                    r23 = r8;
                                    i8 = size2;
                                    i9 = i21;
                                    arrayList2 = arrayList5;
                                    arrayList3 = arrayList6;
                                    hashSet = hashSet2;
                                    i10 = i26;
                                    i11 = i7 + 1;
                                }
                                i25 = i27 + 1;
                                ᲁᲁᛸᛴ r19 = (ᲁᲁᛸᛴ) r12.ᲈᛵᲇᛶ(r14.ᲇᛲᛲᛳ);
                                int i43 = i10 + (r19 != null ? r19.ᲇᛲᛲᛳ : r14.ᛸᛲᛵᲁ);
                                i24 = i11;
                                r7 = r7;
                                r8 = r23;
                                size2 = i8;
                                i21 = i9;
                                arrayList5 = arrayList2;
                                arrayList6 = arrayList3;
                                hashSet2 = hashSet;
                                arrayList4 = arrayList4;
                                i26 = i43;
                                r1 = r22;
                            } else {
                                i25 = i27;
                                r1 = r22;
                                i24 = i7;
                            }
                        }
                    } else {
                        r22 = r1;
                        ᲁᲁᛸᛴ r2 = (ᲁᲁᛸᛴ) r12.ᲈᛵᲇᛶ(r13.ᲇᛲᛲᛳ);
                        int i44 = r2 != null ? r2.ᲈᛵᲇᛶ : -1;
                        int i45 = r13.ᲇᛲᛲᛳ;
                        i7 = i24;
                        r11.ᲇᛸᛵᛶ(i44 + i21, r13.ᛸᛲᛵᲁ);
                        r7.ᛶᛴᛵᲁ(i45, 0);
                        r11.ᛴᛱᛲᛵ = (i45 - r11.ᛶᛴᛵᲁ.ᛶᲈᛸ.ᛲᛲᛸᲈ) + r11.ᛴᛱᛲᛵ;
                        this.ᛶᲈᛸ.ᛸᛳᛶᲁ(i45);
                        ᲁᛱᲀᲈ();
                        this.ᛶᲈᛸ.ᲁᛵᲀᛵ();
                        ᲈᛳᛷᛷ.ᲇᲀᛴᛸ(arrayList4, i45, this.ᛶᲈᛸ.ᲈᛵᲇᛶ[(i45 * 5) + 3] + i45);
                    }
                    i24 = i7 + 1;
                    r1 = r22;
                }
                r21 = r1;
                arrayList = arrayList4;
                r11.ᲇᛲᛲᛳ();
                if (arrayList5.size() > 0) {
                    ᲁᛳᲁᛵ r20 = this.ᛶᲈᛸ;
                    r11.ᛴᛱᛲᛵ = (r20.ᲁᲈᲁᛶ - r11.ᛶᛴᛵᲁ.ᛶᲈᛸ.ᛲᛲᛸᲈ) + r11.ᛴᛱᛲᛵ;
                    r20.ᲈᛶᛱᛳ();
                }
            } else {
                r21 = r1;
                arrayList = arrayList4;
                i = -1;
            }
        } else {
            r21 = r1;
            arrayList = arrayList4;
            i = -1;
        }
        boolean z3 = this.ᛸᛲᲁᲀ;
        if (!z3) {
            ᲁᛳᲁᛵ r24 = this.ᛶᲈᛸ;
            int i46 = r24.ᛶᛲᲁᲀ - r24.ᲁᲈᛳᛸ;
            if (i46 > 0) {
                if (i46 > 0) {
                    r11.ᛸᛲᛵᲁ(false);
                    ᛸᛶᲇᲁ r25 = r11.ᛸᛲᛵᲁ;
                    ᲁᛳᲁᛵ r26 = r11.ᛶᛴᛵᲁ.ᛶᲈᛸ;
                    if (r26.ᲇᛲᛲᛳ > 0 && r25.ᛶᛴᛵᲁ(-2) != (i6 = r26.ᛸᛳᛱᛷ)) {
                        if (!r11.ᲇᛲᛲᛳ && r11.ᲇᛸᛵᛶ) {
                            r11.ᛸᛲᛵᲁ(false);
                            r11.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᲁᛴᛵᛷ.ᲇᛲᛲᛳ);
                            r11.ᲇᛲᛲᛳ = true;
                        }
                        if (i6 > 0) {
                            ᛷᛳᲁᛵ r27 = r26.ᛶᛴᛵᲁ(i6);
                            r25.ᲇᛲᛲᛳ(i6);
                            r11.ᛸᛲᛵᲁ(false);
                            ᛸᛳᛶᛶ r28 = r11.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                            r28.ᛶᛲᲈᲈ(ᛳᛶᛷ.ᲇᛲᛲᛳ);
                            ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r28, 0, r27);
                            r11.ᲇᛲᛲᛳ = true;
                        }
                    }
                    ᛸᛳᛶᛶ r29 = r11.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                    r29.ᛶᛲᲈᲈ(ᲈᛵᛵᛴ.ᲇᛲᛲᛳ);
                    r29.ᛲᛲᛸᲈ[r29.ᲁᲈᲁᛶ - r29.ᲇᛸᛵᛶ[r29.ᛴᛱᛲᛵ - 1].ᛶᛴᛵᲁ] = i46;
                } else {
                    r11.getClass();
                }
            }
        }
        int i47 = this.ᛷᲈᛸᲀ;
        while (true) {
            ᲁᛳᲁᛵ r30 = this.ᛶᲈᛸ;
            if (r30.ᛷᲈᛸᲀ > 0 || (i5 = r30.ᛲᛲᛸᲈ) == r30.ᲁᲈᲁᛶ) {
                break;
            }
            ᲁᛱᲀᲈ();
            r11.ᲇᛸᛵᛶ(i47, this.ᛶᲈᛸ.ᲁᛵᲀᛵ());
            ᲈᛳᛷᛷ.ᲇᲀᛴᛸ(arrayList, i5, this.ᛶᲈᛸ.ᛲᛲᛸᲈ);
        }
        if (z3) {
            if (z) {
                ᛷᛲᲀᛴ r31 = this.ᛶᛵ;
                ᛸᛳᛶᛶ r32 = r31.ᛴᛱᛲᛵ;
                if (r32.ᛴᛱᛲᛵ == 0) {
                    ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Cannot end node insertion, there are no pending operations that can be realized.");
                }
                ᛸᛳᛶᛶ r33 = r31.ᲇᛸᛵᛶ;
                ᲈᲈᛵᛴ[] r34 = r32.ᲇᛸᛵᛶ;
                int i48 = r32.ᛴᛱᛲᛵ - 1;
                r32.ᛴᛱᛲᛵ = i48;
                ᲈᲈᛵᛴ r35 = r34[i48];
                r34[i48] = null;
                r33.ᛶᛲᲈᲈ(r35);
                Object[] objArr7 = r32.ᛸᛳᛱᛷ;
                Object[] objArr8 = r33.ᛸᛳᛱᛷ;
                int i49 = r33.ᲀᛵᛵᲁ;
                int i50 = r35.ᲈᛵᲇᛶ;
                int i51 = r32.ᲀᛵᛵᲁ;
                int i52 = i51 - i50;
                System.arraycopy(objArr7, i52, objArr8, i49 - i50, i51 - i52);
                Object[] objArr9 = r32.ᛸᛳᛱᛷ;
                int i53 = r32.ᲀᛵᛵᲁ;
                Arrays.fill(objArr9, i53 - i50, i53, (Object) null);
                int[] iArr = r32.ᛲᛲᛸᲈ;
                int[] iArr2 = r33.ᛲᛲᛸᲈ;
                int i54 = r33.ᲁᲈᲁᛶ;
                int i55 = r35.ᛶᛴᛵᲁ;
                int i56 = r32.ᲁᲈᲁᛶ;
                ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i54 - i55, i56 - i55, i56, iArr, iArr2);
                r32.ᲀᛵᛵᲁ -= i50;
                r32.ᲁᲈᲁᛶ -= i55;
                i20 = 1;
            }
            ᲁᛳᲁᛵ r36 = this.ᛶᲈᛸ;
            if (r36.ᛷᲈᛸᲀ <= 0) {
                ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("Unbalanced begin/end empty");
            }
            r36.ᛷᲈᛸᲀ--;
            ᛱᛵᲇᛱ r37 = this.ᲁᛱᲀᲈ;
            int i57 = r37.ᛸᛴᲈᛳ;
            r37.ᛸᛳᛱᛷ();
            if (this.ᛶᲈᛸ.ᛷᲈᛸᲀ <= 0) {
                int i58 = (-2) - i57;
                this.ᲁᛱᲀᲈ.ᲀᛵᛵᲁ();
                this.ᲁᛱᲀᲈ.ᲇᛸᛵᛶ(true);
                ᛷᛳᲁᛵ r38 = this.ᲁᛳᛵᲀ;
                boolean z4 = this.ᛶᛵ.ᲇᛸᛵᛶ.ᛵᛱᛲᛴ();
                ᛲᛶᲀ r39 = this.ᛵᛸᛵᛴ;
                if (z4) {
                    r11.ᲈᛵᲇᛶ();
                    r11.ᛸᛲᛵᲁ(false);
                    ᛸᛶᲇᲁ r40 = r11.ᛸᛲᛵᲁ;
                    ᲁᛳᲁᛵ r41 = r11.ᛶᛴᛵᲁ.ᛶᲈᛸ;
                    if (r41.ᲇᛲᛲᛳ <= 0 || r40.ᛶᛴᛵᲁ(-2) == (i4 = r41.ᛸᛳᛱᛷ)) {
                        i3 = 1;
                    } else {
                        if (!r11.ᲇᛲᛲᛳ && r11.ᲇᛸᛵᛶ) {
                            r11.ᛸᛲᛵᲁ(false);
                            r11.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᲁᛴᛵᛷ.ᲇᛲᛲᛳ);
                            r11.ᲇᛲᛲᛳ = true;
                        }
                        if (i4 > 0) {
                            ᛷᛳᲁᛵ r42 = r41.ᛶᛴᛵᲁ(i4);
                            r40.ᲇᛲᛲᛳ(i4);
                            r11.ᛸᛲᛵᲁ(false);
                            ᛸᛳᛶᛶ r43 = r11.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                            r43.ᛶᛲᲈᲈ(ᛳᛶᛷ.ᲇᛲᛲᛳ);
                            ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r43, 0, r42);
                            i3 = 1;
                            r11.ᲇᛲᛲᛳ = true;
                        } else {
                            i3 = 1;
                        }
                    }
                    r11.ᲇᛲᛲᛳ();
                    ᛸᛳᛶᛶ r44 = r11.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                    r44.ᛶᛲᲈᲈ(ᲀᲀ.ᲇᛲᛲᛳ);
                    ᛸᛴᛷᛷ.ᛳᲈᲁᛲ(r44, 0, r38, i3, r39);
                    r3 = 0;
                } else {
                    ᛷᛲᲀᛴ r45 = this.ᛶᛵ;
                    r11.ᲈᛵᲇᛶ();
                    r11.ᛸᛲᛵᲁ(false);
                    ᛸᛶᲇᲁ r46 = r11.ᛸᛲᛵᲁ;
                    ᲁᛳᲁᛵ r110 = r11.ᛶᛴᛵᲁ.ᛶᲈᛸ;
                    if (r110.ᲇᛲᛲᛳ > 0 && r46.ᛶᛴᛵᲁ(-2) != (i2 = r110.ᛸᛳᛱᛷ)) {
                        if (!r11.ᲇᛲᛲᛳ && r11.ᲇᛸᛵᛶ) {
                            r11.ᛸᛲᛵᲁ(false);
                            r11.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᲁᛴᛵᛷ.ᲇᛲᛲᛳ);
                            r11.ᲇᛲᛲᛳ = true;
                        }
                        if (i2 > 0) {
                            ᛷᛳᲁᛵ r47 = r110.ᛶᛴᛵᲁ(i2);
                            r46.ᲇᛲᛲᛳ(i2);
                            r11.ᛸᛲᛵᲁ(false);
                            ᛸᛳᛶᛶ r111 = r11.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                            r111.ᛶᛲᲈᲈ(ᛳᛶᛷ.ᲇᛲᛲᛳ);
                            ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r111, 0, r47);
                            r11.ᲇᛲᛲᛳ = true;
                        }
                    }
                    r11.ᲇᛲᛲᛳ();
                    ᛸᛳᛶᛶ r48 = r11.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                    r48.ᛶᛲᲈᲈ(ᲇᲈᲁ.ᲇᛲᛲᛳ);
                    int i59 = r48.ᲀᛵᛵᲁ - r48.ᲇᛸᛵᛶ[r48.ᛴᛱᛲᛵ - 1].ᲈᛵᲇᛶ;
                    Object[] objArr10 = r48.ᛸᛳᛱᛷ;
                    objArr10[i59] = r38;
                    objArr10[i59 + 1] = r39;
                    objArr10[i59 + 2] = r45;
                    this.ᛶᛵ = new ᛷᛲᲀᛴ();
                    r3 = 0;
                }
                this.ᛸᛲᲁᲀ = r3;
                if (this.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ != 0) {
                    ᲈᛴᛸᲀ(i58, r3);
                    ᛸᛲᛱᲀ(i58, i20);
                }
            }
        } else {
            if (z) {
                r11.ᛶᛴᛵᲁ();
            }
            int i60 = r11.ᛶᛴᛵᲁ.ᛶᲈᛸ.ᛸᛳᛱᛷ;
            ᛸᛶᲇᲁ r49 = r11.ᛸᛲᛵᲁ;
            int i61 = i;
            if (r49.ᛶᛴᛵᲁ(i61) > i60) {
                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Missed recording an endGroup");
            }
            if (r49.ᛶᛴᛵᲁ(i61) == i60) {
                r11.ᛸᛲᛵᲁ(false);
                r49.ᲈᛵᲇᛶ();
                r11.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᲀᛴᛷᲈ.ᲇᛲᛲᛳ);
            }
            int i62 = this.ᛶᲈᛸ.ᛸᛳᛱᛷ;
            if (i20 != ᛶᛵᛵᛷ(i62)) {
                ᛸᛲᛱᲀ(i62, i20);
            }
            if (z) {
                i20 = 1;
            }
            this.ᛶᲈᛸ.ᲇᛸᛵᛶ();
            r11.ᲇᛲᛲᛳ();
        }
        ArrayList arrayList7 = this.ᛸᛳᛱᛷ;
        ᛲᲁᲇᲈ r50 = (ᛲᲁᲇᲈ) arrayList7.remove(arrayList7.size() - 1);
        if (r50 != null && !z3) {
            r50.ᲇᛲᛲᛳ++;
        }
        this.ᲀᛵᛵᲁ = r50;
        this.ᛷᲈᛸᲀ = r21.ᲈᛵᲇᛶ() + i20;
        this.ᛶᛲᲁᲀ = r21.ᲈᛵᲇᛶ();
        this.ᲁᲈᛳᛸ = r21.ᲈᛵᲇᛶ() + i20;
    }

    public final boolean ᲇᲈᛷᲈ() {
        if (!ᛲᲀᛳᛶ() || this.ᲈᛴᛱᲇ) {
            return true;
        }
        ᛸᛳᲇᲇ r1 = ᛶᛱᛳᛸ();
        return (r1 == null || (r1.ᲈᛵᲇᛶ & 4) == 0) ? false : true;
    }

    public final ᛴᛸᛲᲇ ᲈᛴᛱᲇ() {
        ᛲᲀᛱᛱ r0 = this.ᲀᛱᛶ;
        if (r0 != null) {
            return r0;
        }
        ᛲᲀᛱᛱ r1 = new ᛲᲀᛱᛱ(this.ᲁᲈᲁᛶ);
        this.ᲀᛱᛶ = r1;
        return r1;
    }

    public final void ᲈᛴᛸᲀ(int i, int i2) {
        if (ᛶᛵᛵᛷ(i) != i2) {
            if (i < 0) {
                ᛸᲁᲁᲁ r0 = this.ᲇᲈᛱᛵ;
                if (r0 == null) {
                    r0 = new ᛸᲁᲁᲁ();
                    this.ᲇᲈᛱᛵ = r0;
                }
                r0.ᛴᛱᛲᛵ(i, i2);
                return;
            }
            int[] iArr = this.ᛲᛴᲁᛷ;
            if (iArr == null) {
                int i3 = this.ᛶᲈᛸ.ᲇᛲᛲᛳ;
                int[] iArr2 = new int[i3];
                Arrays.fill(iArr2, 0, i3, -1);
                this.ᛲᛴᲁᛷ = iArr2;
                iArr = iArr2;
            }
            iArr[i] = i2;
        }
    }

    public final void ᲈᛵᲇᛶ(Object obj, ᛶᲀᲇᲁ r6) {
        if (this.ᛸᛲᲁᲀ) {
            ᛸᛳᛶᛶ r4 = this.ᛶᛵ.ᲇᛸᛵᛶ;
            r4.ᛶᛲᲈᲈ(ᛸᛵᲁᛴ.ᲇᛲᛲᛳ);
            ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r4, 0, obj);
            ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, r6);
            ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r4, 1, r6);
            return;
        }
        ᛷᲇᲈᲇ r5 = this.ᲇᛱᲈᛵ;
        r5.ᲈᛵᲇᛶ();
        ᛸᛳᛶᛶ r7 = r5.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
        r7.ᛶᛲᲈᲈ(ᛸᛵᲁᛴ.ᲇᛲᛲᛳ);
        ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(2, r6);
        ᛸᛴᛷᛷ.ᛳᲈᲁᛲ(r7, 0, obj, 1, r6);
    }

    public final void ᲈᛶᛱᛳ() {
        ᲇᲈᛱᛵ(false);
        this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ();
        ᲇᲈᛱᛵ(false);
        ᛷᲇᲈᲇ r1 = this.ᲇᛱᲈᛵ;
        if (r1.ᲇᛲᛲᛳ) {
            r1.ᛸᛲᛵᲁ(false);
            r1.ᛸᛲᛵᲁ(false);
            r1.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ.ᛶᛲᲈᲈ(ᲀᛴᛷᲈ.ᲇᛲᛲᛳ);
            r1.ᲇᛲᛲᛳ = false;
        }
        r1.ᲈᛵᲇᛶ();
        if (r1.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ != 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Missed recording an endGroup()");
        }
        if (!this.ᛸᛳᛱᛷ.isEmpty()) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Start/end imbalance");
        }
        ᛸᛳᛱᛷ();
        this.ᛶᲈᛸ.ᲇᛲᛲᛳ();
        this.ᲈᛴᛱᲇ = this.ᛶᛱᛳᛸ.ᲈᛵᲇᛶ() != 0;
    }
}

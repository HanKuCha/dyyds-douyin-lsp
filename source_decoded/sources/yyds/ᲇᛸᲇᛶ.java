package yyds;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛸᲇᛶ implements ᲇᛷᛲᛴ {
    public final ᲁᛴᛱᛵ ᛲᛲᛸᲈ;
    public final ᛴᲀᛶᛷ ᛲᛴᲁᛷ;
    public byte ᛳᲈᲁᛲ;
    public final ᛸᲈᛸᲀ ᛴᛱᛲᛵ;
    public final ᛵᛳᛱᛴ ᛵᛷᛶ;
    public ᲇᛸᲇᛶ ᛵᲇᛴᲇ;
    public final ᲈᲁᛴᛳ ᛶᛱᛳᛸ;
    public final ᛷᛲᛱᲇ ᛶᛲᲁᲀ;
    public final ᛲᛶᲀ ᛷᲈᛸᲀ;
    public final ᛴᲀᛶᛷ ᛸᛳᛶᲁ;
    public int ᛸᛴᲈᛳ;
    public final ᛵᛱᛸᛳ ᲀᛵᛵᲁ;
    public final ᛷᛲᛱᲇ ᲁᛱᲇᛳ;
    public ᛴᲀᛶᛷ ᲁᛵᲀᛵ;
    public final ᛴᲀᛶᛷ ᲁᲈᛳᛸ;
    public final ᛵᛳᛱᛴ ᲇᲈᛱᛵ;
    public final ᛶᲁᲀᲁ ᲇᲈᛷᲈ;
    public final ᛷᛲᛴᛵ ᲈᛴᛱᲇ;
    public boolean ᲈᛶᛱᛳ;
    public final AtomicReference ᲁᲈᲁᛶ = new AtomicReference(null);
    public final Object ᛸᛳᛱᛷ = new Object();

    public ᲇᛸᲇᛶ(ᛸᲈᛸᲀ r11, ᲁᛴᛱᛵ r12) {
        this.ᛴᛱᛲᛵ = r11;
        this.ᛲᛲᛸᲈ = r12;
        ᛵᛱᛸᛳ r5 = new ᛵᛱᛸᛳ(new ᛷᛲᛱᲇ());
        this.ᲀᛵᛵᲁ = r5;
        ᛲᛶᲀ r0 = new ᛲᛶᲀ();
        if (r11.ᲇᛲᛲᛳ()) {
            r0.ᲇᲈᛱᛵ = new ᛱᛲᛱᲀ();
        }
        if (r11.ᲇᛸᛵᛶ()) {
            r0.ᲈᛵᲇᛶ();
        }
        this.ᛷᲈᛸᲀ = r0;
        this.ᲁᲈᛳᛸ = ᛱᛵᲀᛸ.ᛶᛲᲁᲀ();
        this.ᛶᛲᲁᲀ = new ᛷᛲᛱᲇ();
        this.ᲁᛱᲇᛳ = new ᛷᛲᛱᲇ();
        this.ᛲᛴᲁᛷ = ᛱᛵᲀᛸ.ᛶᛲᲁᲀ();
        ᛵᛳᛱᛴ r6 = new ᛵᛳᛱᛴ();
        this.ᲇᲈᛱᛵ = r6;
        ᛵᛳᛱᛴ r7 = new ᛵᛳᛱᛴ();
        this.ᛵᛷᛶ = r7;
        this.ᛸᛳᛶᲁ = ᛱᛵᲀᛸ.ᛶᛲᲁᲀ();
        this.ᲁᛵᲀᛵ = ᛱᛵᲀᛸ.ᛶᛲᲁᲀ();
        ᛷᛲᛴᛵ r8 = new ᛷᛲᛴᛵ((Object) r11, (byte) 7);
        this.ᲈᛴᛱᲇ = r8;
        this.ᛶᛱᛳᛸ = new ᲈᲁᛴᛳ();
        ᛶᲁᲀᲁ r1 = new ᛶᲁᲀᲁ(r12, r11, ᛵᲈᛲᲈ.ᛶᛴᛵᲁ(r0), r5, r6, r7, r8, this);
        r11.ᲁᛱᲇᛳ(r1);
        this.ᲇᲈᛷᲈ = r1;
    }

    public final void ᛲᛲᛸᲈ() {
        synchronized (this.ᛸᛳᛱᛷ) {
            try {
                this.ᲇᲈᛷᲈ.ᛸᛴᲈᛳ = null;
                if (!this.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ()) {
                    ᲈᲁᛴᛳ r1 = this.ᛶᛱᛳᛸ;
                    try {
                        r1.ᲇᛸᛵᛶ(this.ᲀᛵᛵᲁ, this.ᲇᲈᛷᲈ.ᛳᲈᲁᛲ());
                        r1.ᲈᛵᲇᛶ();
                        r1.ᛶᛴᛵᲁ();
                    } catch (Throwable th) {
                        r1.ᛶᛴᛵᲁ();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    if (!this.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ()) {
                        ᲈᲁᛴᛳ r2 = this.ᛶᛱᛳᛸ;
                        try {
                            r2.ᲇᛸᛵᛶ(this.ᲀᛵᛵᲁ, this.ᲇᲈᛷᲈ.ᛳᲈᲁᛲ());
                            r2.ᲈᛵᲇᛶ();
                        } finally {
                            r2.ᛶᛴᛵᲁ();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    ᛶᛴᛵᲁ();
                    throw th3;
                }
            }
        }
    }

    public final void ᛲᛴᲁᛷ() {
        ᛳᛳᛸᛴ r0 = ᛳᛳᛸᛴ.ᛴᛱᛲᛵ;
        AtomicReference atomicReference = this.ᲁᲈᲁᛶ;
        Object andSet = atomicReference.getAndSet(r0);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(andSet, ᛱᛶᲀᲁ.ᛴᛱᛲᛵ) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            ᲇᛲᛲᛳ((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            ᛱᛶᛲᛵ.ᲈᛵᲇᛶ("corrupt pendingModifications drain: " + atomicReference);
            throw new ᲀᛸᛳᲀ();
        }
        for (Set set : (Set[]) andSet) {
            ᲇᛲᛲᛳ(set, false);
        }
    }

    public final void ᛳᲈᲁᛲ(ᛶᲀᲇᲁ r4) {
        boolean z = ᛸᛳᛱᛷ();
        ᲇᲈᛱᛵ();
        ᛸᲈᛸᲀ r1 = this.ᛴᛱᛲᛵ;
        if (!z) {
            r1.ᛶᛴᛵᲁ(this, r4);
            return;
        }
        ᛶᲁᲀᲁ r2 = this.ᲇᲈᛷᲈ;
        r2.ᛳᲈᲁᛲ = 0;
        r2.ᲇᲈᛷᲈ = true;
        r1.ᛶᛴᛵᲁ(this, r4);
        r2.ᲁᛵᲀᛵ();
    }

    public final void ᛴᛱᛲᛵ() {
        synchronized (this.ᛸᛳᛱᛷ) {
            try {
                ᛵᛳᛱᛴ r1 = this.ᛵᛷᛶ;
                r1.getClass();
                if (!r1.ᲇᛸᛵᛶ.ᛵᛱᛲᛴ()) {
                    ᲇᛸᛵᛶ(this.ᛵᛷᛶ);
                }
            } catch (Throwable th) {
                try {
                    if (!this.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ()) {
                        ᲈᲁᛴᛳ r2 = this.ᛶᛱᛳᛸ;
                        try {
                            r2.ᲇᛸᛵᛶ(this.ᲀᛵᛵᲁ, this.ᲇᲈᛷᲈ.ᛳᲈᲁᛲ());
                            r2.ᲈᛵᲇᛶ();
                        } finally {
                            r2.ᛶᛴᛵᲁ();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    ᛶᛴᛵᲁ();
                    throw th2;
                }
            }
        }
    }

    public final void ᛵᛷᛶ(ArrayList arrayList) {
        ᛵᛱᛸᛳ r0 = this.ᲀᛵᛵᲁ;
        ᛶᲁᲀᲁ r1 = this.ᲇᲈᛷᲈ;
        if (arrayList.size() > 0) {
            ((ᲀᛳᲇᲁ) ((ᲇᲀᛶᛲ) arrayList.get(0)).ᛴᛱᛲᛵ).getClass();
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Check failed");
        }
        try {
            r1.getClass();
            Trace.beginSection("Compose:insertMovableContent");
            try {
                try {
                    r1.ᲁᛵᛵᛶ(arrayList);
                    r1.ᛸᛳᛱᛷ();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                r1.ᛶᛴᛵᲁ();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                if (!r0.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ()) {
                    ᲈᲁᛴᛳ r2 = this.ᛶᛱᛳᛸ;
                    try {
                        r2.ᲇᛸᛵᛶ(r0, r1.ᛳᲈᲁᛲ());
                        r2.ᲈᛵᲇᛶ();
                    } finally {
                        r2.ᛶᛴᛵᲁ();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                ᛶᛴᛵᲁ();
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0051 A[LOOP:0: B:7:0x0013->B:20:0x0051, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0070 A[SYNTHETIC] */
    public final boolean ᛵᲇᛴᲇ(ᲀᛱᛵᛳ r15) {
        ᛴᲀᛶᛷ r0 = this.ᛲᛴᲁᛷ;
        ᛴᲀᛶᛷ r14 = this.ᲁᲈᛳᛸ;
        if (r15 != null) {
            ᛷᛲᛱᲇ r16 = r15.ᛴᛱᛲᛵ;
            Object[] objArr = r16.ᲈᛵᲇᛶ;
            long[] jArr = r16.ᛶᛴᛵᲁ;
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
                                if (r14.ᲇᛲᛲᛳ(obj) || r0.ᲇᛲᛲᛳ(obj)) {
                                    return true;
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
            }
        } else {
            for (Object obj2 : r15) {
                if (r14.ᲇᛲᛲᛳ(obj2) || r0.ᲇᛲᛲᛳ(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[LOOP:0: B:29:0x0075->B:44:0x00c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6 A[EDGE_INSN: B:51:0x00c6->B:45:0x00c6 BREAK  A[LOOP:0: B:29:0x0075->B:44:0x00c3], SYNTHETIC] */
    public final void ᛶᛱᛳᛸ(Object obj) {
        ᛸᛳᲇᲇ r2;
        boolean z;
        int i;
        ᛶᲁᲀᲁ r3 = this.ᲇᲈᛷᲈ;
        if (r3.ᛲᲀᛳᛶ > 0 || (r2 = r3.ᛶᛱᛳᛸ()) == null) {
            return;
        }
        int i2 = r2.ᲈᛵᲇᛶ | 1;
        r2.ᲈᛵᲇᛶ = i2;
        if ((i2 & 32) != 0) {
            z = false;
        } else {
            ᲇᛷᛵᛴ r4 = r2.ᛴᛱᛲᛵ;
            if (r4 == null) {
                r4 = new ᲇᛷᛵᛴ();
                r2.ᛴᛱᛲᛵ = r4;
            }
            int i3 = r2.ᲇᛸᛵᛶ;
            int i4 = r4.ᲈᛵᲇᛶ(obj);
            if (i4 < 0) {
                i4 = ~i4;
                i = -1;
            } else {
                i = r4.ᲇᛲᛲᛳ[i4];
            }
            r4.ᲈᛵᲇᛶ[i4] = obj;
            r4.ᲇᛲᛲᛳ[i4] = i3;
            if (i == r2.ᲇᛸᛵᛶ) {
                z = true;
            } else {
                z = false;
            }
        }
        this.ᲈᛴᛱᲇ.ᲈᛶᛱᛳ();
        if (z) {
            return;
        }
        if (obj instanceof ᛶᛴᛸᲈ) {
            ((ᛶᛴᛸᲈ) obj).ᛴᛱᛲᛵ(1);
        }
        ᛱᛵᲀᛸ.ᛲᛲᛸᲈ(this.ᲁᲈᛳᛸ, obj, r2);
        if (obj instanceof ᛱᛸᲇᛱ) {
            ᛱᛸᲇᛱ r5 = (ᛱᛸᲇᛱ) obj;
            ᲁᛱᲀᛴ r6 = r5.ᲁᲈᲁᛶ();
            ᛴᲀᛶᛷ r0 = this.ᛲᛴᲁᛷ;
            ᛱᛵᲀᛸ.ᛲᲀᛳᛶ(r0, obj);
            ᲇᛷᛵᛴ r7 = r6.ᲇᛸᛵᛶ;
            Object[] objArr = r7.ᲈᛵᲇᛶ;
            long[] jArr = r7.ᛶᛴᛵᲁ;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i5 = 0;
                while (true) {
                    long j = jArr[i5];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i5 != length) {
                            break;
                            break;
                        }
                        i5++;
                    } else {
                        int i6 = 8;
                        int i7 = 8 - ((~(i5 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j & 255) < 128) {
                                ᛵᛶᛷᲀ r8 = (ᛵᛶᛷᲀ) objArr[(i5 << 3) + i8];
                                if (r8 instanceof ᛶᛴᛸᲈ) {
                                    ((ᛶᛴᛸᲈ) r8).ᛴᛱᛲᛵ(1);
                                }
                                ᛱᛵᲀᛸ.ᛲᛲᛸᲈ(r0, r8, obj);
                            }
                            j >>= i6;
                            i8++;
                            i6 = i6;
                        }
                        if (i7 != i6) {
                            break;
                        } else if (i5 != length) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                }
            }
            Object obj2 = r6.ᛴᛱᛲᛵ;
            ᛴᲀᛶᛷ r1 = r2.ᛲᛲᛸᲈ;
            if (r1 == null) {
                r1 = new ᛴᲀᛶᛷ();
                r2.ᛲᛲᛸᲈ = r1;
            }
            r1.ᲁᲈᛳᛸ(r5, obj2);
        }
    }

    public final void ᛶᛲᲁᲀ() {
        Object obj = ᛱᛶᲀᲁ.ᛴᛱᛲᛵ;
        AtomicReference atomicReference = this.ᲁᲈᲁᛶ;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                ᛱᛶᛲᛵ.ᲈᛵᲇᛶ("pending composition has not been applied");
                throw new ᲀᛸᛳᲀ();
            }
            if (andSet instanceof Set) {
                ᲇᛲᛲᛳ((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                ᛱᛶᛲᛵ.ᲈᛵᲇᛶ("corrupt pendingModifications drain: " + atomicReference);
                throw new ᲀᛸᛳᲀ();
            }
            for (Set set : (Set[]) andSet) {
                ᲇᛲᛲᛳ(set, true);
            }
        }
    }

    public final void ᛶᛴᛵᲁ() {
        this.ᲁᲈᲁᛶ.set(null);
        this.ᲇᲈᛱᛵ.ᲇᛸᛵᛶ.ᲁᛱᲀᲈ();
        this.ᛵᛷᛶ.ᲇᛸᛵᛶ.ᲁᛱᲀᲈ();
        ᛵᛱᛸᛳ r0 = this.ᲀᛵᛵᲁ;
        if (r0.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ()) {
            return;
        }
        ᲈᲁᛴᛳ r1 = this.ᛶᛱᛳᛸ;
        try {
            r1.ᲇᛸᛵᛶ(r0, this.ᲇᲈᛷᲈ.ᛳᲈᲁᛲ());
            r1.ᲈᛵᲇᛶ();
        } finally {
            r1.ᛶᛴᛵᲁ();
        }
    }

    public final void ᛷᲈᛸᲀ() {
        synchronized (this.ᛸᛳᛱᛷ) {
            boolean z = this.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ == 0;
            if (!z || !this.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ()) {
                Trace.beginSection("Compose:deactivate");
                try {
                    ᲈᲁᛴᛳ r4 = this.ᛶᛱᛳᛸ;
                    try {
                        r4.ᲇᛸᛵᛶ(this.ᲀᛵᛵᲁ, this.ᲇᲈᛷᲈ.ᛳᲈᲁᛲ());
                        if (!z) {
                            ᛲᛶᲀ r1 = this.ᛷᲈᛸᲀ;
                            ᲈᲁᛴᛳ r5 = this.ᛶᛱᛳᛸ;
                            ᛱᛵᲇᛱ r2 = r1.ᛸᛲᛵᲁ();
                            try {
                                r2.ᛶᛲᲁᲀ(r2.ᲈᛶᛱᛳ, new ᛲᲀᛳᛶ((Object) r5, (Object) r2, (byte) 8));
                                r2.ᲇᛸᛵᛶ(true);
                                this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ();
                                r4.ᲇᛲᛲᛳ();
                            } catch (Throwable th) {
                                r2.ᲇᛸᛵᛶ(false);
                                throw th;
                            }
                        }
                        r4.ᲈᛵᲇᛶ();
                        r4.ᛶᛴᛵᲁ();
                        Trace.endSection();
                    } catch (Throwable th2) {
                        r4.ᛶᛴᛵᲁ();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            }
            this.ᲁᲈᛳᛸ.ᛶᛴᛵᲁ();
            this.ᛲᛴᲁᛷ.ᛶᛴᛵᲁ();
            this.ᲁᛵᲀᛵ.ᛶᛴᛵᲁ();
            this.ᲇᲈᛱᛵ.ᲇᛸᛵᛶ.ᲁᛱᲀᲈ();
            this.ᛵᛷᛶ.ᲇᛸᛵᛶ.ᲁᛱᲀᲈ();
            ᛶᲁᲀᲁ r3 = this.ᲇᲈᛷᲈ;
            r3.ᲇᛵᲀᛷ.clear();
            r3.ᲁᛵᲀᛵ.clear();
            r3.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᲁᛱᲀᲈ();
            r3.ᛸᛴᲈᛳ = null;
            this.ᛳᲈᲁᛲ = (byte) 1;
        }
    }

    public final void ᛸᛲᛵᲁ() {
        synchronized (this.ᛸᛳᛱᛷ) {
            try {
                ᲇᛸᛵᛶ(this.ᲇᲈᛱᛵ);
                ᲁᛱᲇᛳ();
            } catch (Throwable th) {
                try {
                    if (!this.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ()) {
                        ᲈᲁᛴᛳ r2 = this.ᛶᛱᛳᛸ;
                        try {
                            r2.ᲇᛸᛵᛶ(this.ᲀᛵᛵᲁ, this.ᲇᲈᛷᲈ.ᛳᲈᲁᛲ());
                            r2.ᲈᛵᲇᛶ();
                        } finally {
                            r2.ᛶᛴᛵᲁ();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    ᛶᛴᛵᲁ();
                    throw th2;
                }
            }
        }
    }

    public final boolean ᛸᛳᛱᛷ() {
        boolean z;
        synchronized (this.ᛸᛳᛱᛷ) {
            z = this.ᛳᲈᲁᛲ == 1;
            if (z) {
                this.ᛳᲈᲁᛲ = (byte) 0;
            }
        }
        return z;
    }

    public final int ᛸᛳᛶᲁ(ᛸᛳᲇᲇ r6, Object obj) {
        ᲇᛸᲇᛶ r5;
        int i = r6.ᲈᛵᲇᛶ;
        if ((i & 2) != 0) {
            r6.ᲈᛵᲇᛶ = i | 4;
        }
        ᛷᛳᲁᛵ r0 = r6.ᲇᛲᛲᛳ;
        if (r0 == null || !r0.ᛶᛴᛵᲁ()) {
            return 1;
        }
        ᛲᛶᲀ r3 = this.ᛷᲈᛸᲀ;
        r3.getClass();
        ᛷᛳᲁᛵ r4 = r6.ᲇᛲᛲᛳ;
        if (r4 != null && r3.ᲇᛸᛵᛶ(ᛸᲁᲇᛱ.ᲇᛸᛵᛶ(r4))) {
            if (r6.ᛸᛲᛵᲁ == null) {
                return 1;
            }
            int i2 = ᲁᛵᲀᛵ(r6, r0, obj);
            if (i2 != 1) {
                this.ᲈᛴᛱᲇ.ᲈᛶᛱᛳ();
            }
            return i2;
        }
        synchronized (this.ᛸᛳᛱᛷ) {
            r5 = this.ᛵᲇᛴᲇ;
        }
        if (r5 != null) {
            ᛶᲁᲀᲁ r7 = r5.ᲇᲈᛷᲈ;
            if (r7.ᲀᲈᛳᲁ && r7.ᲀᛷᛲᲈ(r6, obj)) {
                return 4;
            }
        }
        return 1;
    }

    public final boolean ᛸᛴᲈᛳ() {
        boolean z;
        synchronized (this.ᛸᛳᛱᛷ) {
            ᛶᛲᲁᲀ();
            try {
                ᛴᲀᛶᛷ r1 = this.ᲁᛵᲀᛵ;
                this.ᲁᛵᲀᛵ = ᛱᛵᲀᛸ.ᛶᛲᲁᲀ();
                try {
                    ᛶᲁᲀᲁ r2 = this.ᲇᲈᛷᲈ;
                    ᛸᛳᛶᛶ r3 = r2.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ;
                    if (!r3.ᛵᛱᛲᛴ()) {
                        ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Expected applyChanges() to have been called");
                    }
                    if (r1.ᲇᛸᛵᛶ > 0 || !r2.ᲁᛵᲀᛵ.isEmpty()) {
                        r2.ᛴᛸᲁᛷ = null;
                        try {
                            r2.ᲁᛱᲇᛳ(r1, null);
                            r2.ᛴᛸᲁᛷ = null;
                            z = !r3.ᛵᛱᛲᛴ();
                        } catch (Throwable th) {
                            r2.ᛴᛸᲁᛷ = null;
                            throw th;
                        }
                    } else {
                        z = false;
                    }
                    if (!z) {
                        ᲁᛱᲇᛳ();
                    }
                } catch (Throwable th2) {
                    this.ᲁᛵᲀᛵ = r1;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ()) {
                        ᲈᲁᛴᛳ r4 = this.ᛶᛱᛳᛸ;
                        try {
                            r4.ᲇᛸᛵᛶ(this.ᲀᛵᛵᲁ, this.ᲇᲈᛷᲈ.ᛳᲈᲁᛲ());
                            r4.ᲈᛵᲇᛶ();
                        } finally {
                            r4.ᛶᛴᛵᲁ();
                        }
                    }
                    throw th3;
                } catch (Throwable th4) {
                    ᛶᛴᛵᲁ();
                    throw th4;
                }
            }
        }
        return z;
    }

    public final void ᲀᛵᛵᲁ(ᛶᲀᲇᲁ r5) {
        try {
            synchronized (this.ᛸᛳᛱᛷ) {
                ᛶᛲᲁᲀ();
                ᛴᲀᛶᛷ r1 = this.ᲁᛵᲀᛵ;
                this.ᲁᛵᲀᛵ = ᛱᛵᲀᛸ.ᛶᛲᲁᲀ();
                try {
                    ᛶᲁᲀᲁ r2 = this.ᲇᲈᛷᲈ;
                    if (!r2.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛵᛱᛲᛴ()) {
                        ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Expected applyChanges() to have been called");
                    }
                    r2.ᛴᛸᲁᛷ = null;
                    try {
                        r2.ᲁᛱᲇᛳ(r1, r5);
                        r2.ᛴᛸᲁᛷ = null;
                    } catch (Throwable th) {
                        r2.ᛴᛸᲁᛷ = null;
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.ᲁᛵᲀᛵ = r1;
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                if (!this.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ()) {
                    ᲈᲁᛴᛳ r0 = this.ᛶᛱᛳᛸ;
                    try {
                        r0.ᲇᛸᛵᛶ(this.ᲀᛵᛵᲁ, this.ᲇᲈᛷᲈ.ᛳᲈᲁᛲ());
                        r0.ᲈᛵᲇᛶ();
                    } finally {
                        r0.ᛶᛴᛵᲁ();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                ᛶᛴᛵᲁ();
                throw th4;
            }
        }
    }

    public final void ᲁᛱᲇᛳ() {
        AtomicReference atomicReference = this.ᲁᲈᲁᛶ;
        Object andSet = atomicReference.getAndSet(null);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(andSet, ᛱᛶᲀᲁ.ᛴᛱᛲᛵ)) {
            return;
        }
        if (andSet instanceof Set) {
            ᲇᛲᛲᛳ((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                ᲇᛲᛲᛳ(set, false);
            }
            return;
        }
        if (andSet == null) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("calling recordModificationsOf and applyChanges concurrently is not supported");
            return;
        }
        ᛱᛶᛲᛵ.ᲈᛵᲇᛶ("corrupt pendingModifications drain: " + atomicReference);
        throw new ᲀᛸᛳᲀ();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0  */
    public final int ᲁᛵᲀᛵ(ᛸᛳᲇᲇ r22, ᛷᛳᲁᛵ r23, Object obj) {
        int i;
        int i2;
        synchronized (this.ᛸᛳᛱᛷ) {
            ᲇᛸᲇᛶ r4 = this.ᛵᲇᛴᲇ;
            int i3 = 3;
            ᲇᛸᲇᛶ r6 = null;
            if (r4 != null) {
                ᛲᛶᲀ r7 = this.ᛷᲈᛸᲀ;
                int i4 = this.ᛸᛴᲈᛳ;
                if (r7.ᲁᲈᛳᛸ) {
                    ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Writer is active");
                }
                if (i4 < 0 || i4 >= r7.ᛲᛲᛸᲈ) {
                    ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Invalid group index");
                }
                ᛷᛳᲁᛵ r9 = ᛸᲁᲇᛱ.ᲇᛸᛵᛶ(r23);
                if (r7.ᲇᛸᛵᛶ(r9)) {
                    int i5 = r7.ᛴᛱᛲᛵ[(i4 * 5) + 3] + i4;
                    int i6 = r9.ᛶᛴᛵᲁ;
                    if (i4 > i6 || i6 >= i5) {
                        r4 = null;
                    }
                } else {
                    r4 = null;
                }
                r6 = r4;
            }
            int i7 = 2;
            if (r6 == null) {
                ᛶᲁᲀᲁ r8 = this.ᲇᲈᛷᲈ;
                if (r8.ᲀᲈᛳᲁ && r8.ᲀᛷᛲᲈ(r22, obj)) {
                    return 4;
                }
                if (obj != null) {
                    boolean z = obj instanceof ᛱᛸᲇᛱ;
                    ᛴᲀᛶᛷ r10 = this.ᲁᛵᲀᛵ;
                    if (z) {
                        Object obj2 = r10.ᛲᛲᛸᲈ(r22);
                        if (obj2 != null) {
                            if (!(obj2 instanceof ᛷᛲᛱᲇ)) {
                                i = 2;
                                i2 = 3;
                                if (obj2 != ᛴᛳᛳᛵ.ᲇᲈᛱᛵ) {
                                    ᛱᛵᲀᛸ.ᛲᛲᛸᲈ(this.ᲁᛵᲀᛵ, r22, obj);
                                    break;
                                }
                            } else {
                                ᛷᛲᛱᲇ r11 = (ᛷᛲᛱᲇ) obj2;
                                Object[] objArr = r11.ᲈᛵᲇᛶ;
                                long[] jArr = r11.ᛶᛴᛵᲁ;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i8 = 0;
                                    loop0: while (true) {
                                        long j = jArr[i8];
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i9 = 8 - ((~(i8 - length)) >>> 31);
                                            i = i7;
                                            int i10 = 0;
                                            while (i10 < i9) {
                                                if ((j & 255) < 128) {
                                                    i2 = i3;
                                                    if (objArr[(i8 << 3) + i10] == ᛴᛳᛳᛵ.ᲇᲈᛱᛵ) {
                                                        break loop0;
                                                    }
                                                } else {
                                                    i2 = i3;
                                                }
                                                j >>= 8;
                                                i10++;
                                                i3 = i2;
                                            }
                                            i2 = i3;
                                            if (i9 == 8) {
                                            }
                                        } else {
                                            i = i7;
                                            i2 = i3;
                                        }
                                        if (i8 != length) {
                                            i8++;
                                            i7 = i;
                                            i3 = i2;
                                        }
                                    }
                                } else {
                                    i = 2;
                                    i2 = 3;
                                }
                                ᛱᛵᲀᛸ.ᛲᛲᛸᲈ(this.ᲁᛵᲀᛵ, r22, obj);
                                break;
                            }
                        } else {
                            i = 2;
                            i2 = 3;
                            ᛱᛵᲀᛸ.ᛲᛲᛸᲈ(this.ᲁᛵᲀᛵ, r22, obj);
                            break;
                        }
                    } else {
                        r10.ᲁᲈᛳᛸ(r22, ᛴᛳᛳᛵ.ᲇᲈᛱᛵ);
                    }
                } else {
                    this.ᲁᛵᲀᛵ.ᲁᲈᛳᛸ(r22, ᛴᛳᛳᛵ.ᲇᲈᛱᛵ);
                }
                i = 2;
                i2 = 3;
            } else {
                i = 2;
                i2 = 3;
            }
            if (r6 != null) {
                return r6.ᲁᛵᲀᛵ(r22, r23, obj);
            }
            this.ᛴᛱᛲᛵ.ᛷᲈᛸᲀ(this);
            return this.ᲇᲈᛷᲈ.ᲀᲈᛳᲁ ? i2 : i;
        }
    }

    public final void ᲁᲈᛳᛸ() {
        synchronized (this.ᛸᛳᛱᛷ) {
            if (this.ᲇᲈᛷᲈ.ᲀᲈᛳᲁ) {
                ᛲᲇᛵᲇ.ᲈᛵᲇᛶ("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
            }
            if (this.ᛳᲈᲁᛲ != 3) {
                this.ᛳᲈᲁᛲ = (byte) 3;
                ᛵᛳᛱᛴ r1 = this.ᲇᲈᛷᲈ.ᛶᛲᲈᲈ;
                if (r1 != null) {
                    ᲇᛸᛵᛶ(r1);
                }
                boolean z = this.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ == 0;
                if (!z || !this.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ()) {
                    ᲈᲁᛴᛳ r4 = this.ᛶᛱᛳᛸ;
                    try {
                        r4.ᲇᛸᛵᛶ(this.ᲀᛵᛵᲁ, this.ᲇᲈᛷᲈ.ᛳᲈᲁᛲ());
                        if (!z) {
                            ᛲᛶᲀ r2 = this.ᛷᲈᛸᲀ;
                            ᲈᲁᛴᛳ r5 = this.ᛶᛱᛳᛸ;
                            ᛱᛵᲇᛱ r3 = r2.ᛸᛲᛵᲁ();
                            try {
                                r3.ᛶᛲᲁᲀ(r3.ᲈᛶᛱᛳ, new ᲁᲈᛳᛸ(r5, (byte) 2));
                                r3.ᛶᲈᛸ();
                                r3.ᲇᛸᛵᛶ(true);
                                this.ᛲᛲᛸᲈ.ᲁᛱᲇᛳ();
                                this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ();
                                r4.ᲇᛲᛲᛳ();
                            } catch (Throwable th) {
                                r3.ᲇᛸᛵᛶ(false);
                                throw th;
                            }
                        }
                        r4.ᲈᛵᲇᛶ();
                        r4.ᛶᛴᛵᲁ();
                    } catch (Throwable th2) {
                        r4.ᛶᛴᛵᲁ();
                        throw th2;
                    }
                }
                ᛶᲁᲀᲁ r6 = this.ᲇᲈᛷᲈ;
                r6.getClass();
                Trace.beginSection("Compose:Composer.dispose");
                try {
                    r6.ᲈᛵᲇᛶ.ᛸᛳᛶᲁ(r6);
                    r6.ᲇᛵᲀᛷ.clear();
                    r6.ᲁᛵᲀᛵ.clear();
                    r6.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᲁᛱᲀᲈ();
                    r6.ᛸᛴᲈᛳ = null;
                    r6.ᛶᛴᛵᲁ.ᲁᛱᲇᛳ();
                    Trace.endSection();
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            }
        }
        this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ(this);
    }

    public final void ᲁᲈᲁᛶ() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        long j4;
        char c2;
        long j5;
        long j6;
        int i3;
        boolean z;
        int i4;
        int i5;
        ᛴᲀᛶᛷ r1 = this.ᛲᛴᲁᛷ;
        long[] jArr3 = r1.ᛶᛴᛵᲁ;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j9 = jArr3[i7];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i10 = (i7 << 3) + i9;
                            Object obj = r1.ᲈᛵᲇᛶ[i10];
                            Object obj2 = r1.ᲇᛲᛲᛳ[i10];
                            c2 = c3;
                            boolean z2 = obj2 instanceof ᛷᛲᛱᲇ;
                            j5 = j8;
                            ᛴᲀᛶᛷ r9 = this.ᲁᲈᛳᛸ;
                            if (z2) {
                                ᛷᛲᛱᲇ r7 = (ᛷᛲᛱᲇ) obj2;
                                Object[] objArr = r7.ᲈᛵᲇᛶ;
                                long[] jArr4 = r7.ᛶᛴᛵᲁ;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i11 = i6;
                                    j6 = j9;
                                    int i12 = 0;
                                    while (true) {
                                        long j10 = jArr4[i12];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j10 & j4) < 128) {
                                                    i4 = i14;
                                                    int i15 = (i12 << 3) + i4;
                                                    i5 = i9;
                                                    if (!r9.ᲇᛲᛲᛳ((ᛱᛸᲇᛱ) objArr[i15])) {
                                                        r7.ᲁᲈᛳᛸ(i15);
                                                    }
                                                } else {
                                                    i4 = i14;
                                                    i5 = i9;
                                                }
                                                j10 >>= i11;
                                                i14 = i4 + 1;
                                                i9 = i5;
                                            }
                                            i2 = i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = i9;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        jArr3 = jArr2;
                                        length = i;
                                        i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    i2 = i9;
                                    j6 = j9;
                                }
                                z = r7.ᛲᛲᛸᲈ();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j6 = j9;
                                z = !r9.ᲇᛲᛲᛳ((ᛱᛸᲇᛱ) obj2);
                            }
                            if (z) {
                                r1.ᛷᲈᛸᲀ(i10);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            i2 = i9;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i3 = i6;
                        }
                        j9 = j6 >> i3;
                        i9 = i2 + 1;
                        i6 = i3;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i16 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i6 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        ᛷᛲᛱᲇ r0 = this.ᲁᛱᲇᛳ;
        if (!r0.ᲁᲈᲁᛶ()) {
            return;
        }
        Object[] objArr2 = r0.ᲈᛵᲇᛶ;
        long[] jArr5 = r0.ᛶᛴᛵᲁ;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j11 = jArr5[i17];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j11 & j) < j3) {
                        int i20 = (i17 << 3) + i19;
                        if (((ᛸᛳᲇᲇ) objArr2[i20]).ᛲᛲᛸᲈ == null) {
                            r0.ᲁᲈᛳᛸ(i20);
                        }
                    }
                    j11 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:219:0x0122 A[EDGE_INSN: B:219:0x0122->B:214:0x0122 BREAK  A[LOOP:13: B:63:0x0150->B:74:0x0184], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0184 A[LOOP:13: B:63:0x0150->B:74:0x0184, LOOP_END] */
    public final void ᲇᛲᛲᛳ(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean z2;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean z3;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c2;
        long j8;
        int i;
        int i2;
        boolean z4 = set instanceof ᲀᛱᛵᛳ;
        ᛴᲀᛶᛷ r4 = this.ᛲᛴᲁᛷ;
        Object obj = null;
        int i3 = 8;
        if (z4) {
            ᛷᛲᛱᲇ r1 = ((ᲀᛱᛵᛳ) set).ᛴᛱᛲᛵ;
            Object[] objArr = r1.ᲈᛵᲇᛶ;
            long[] jArr9 = r1.ᛶᛴᛵᲁ;
            int length = jArr9.length - 2;
            if (length >= 0) {
                int i4 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr9[i4];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i4 << 3) + i6];
                                c2 = c3;
                                if (obj2 instanceof ᛸᛳᲇᲇ) {
                                    ((ᛸᛳᲇᲇ) obj2).ᲈᛵᲇᛶ(obj);
                                } else {
                                    ᲈᛵᲇᛶ(obj2, z);
                                    Object obj3 = r4.ᛲᛲᛸᲈ(obj2);
                                    if (obj3 != null) {
                                        if (obj3 instanceof ᛷᛲᛱᲇ) {
                                            ᛷᛲᛱᲇ r7 = (ᛷᛲᛱᲇ) obj3;
                                            Object[] objArr2 = r7.ᲈᛵᲇᛶ;
                                            long[] jArr10 = r7.ᛶᛴᛵᲁ;
                                            int length2 = jArr10.length - 2;
                                            if (length2 >= 0) {
                                                int i7 = i3;
                                                i = length;
                                                int i8 = 0;
                                                while (true) {
                                                    long j10 = jArr10[i8];
                                                    j8 = j9;
                                                    long[] jArr11 = jArr10;
                                                    if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                                        int i10 = 0;
                                                        while (i10 < i9) {
                                                            if ((j10 & 255) < 128) {
                                                                ᲈᛵᲇᛶ((ᛱᛸᲇᛱ) objArr2[(i8 << 3) + i10], z);
                                                            }
                                                            j10 >>= i7;
                                                            i10++;
                                                            jArr9 = jArr9;
                                                        }
                                                        jArr8 = jArr9;
                                                        if (i9 != i7) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr8 = jArr9;
                                                    }
                                                    if (i8 == length2) {
                                                        break;
                                                    }
                                                    i8++;
                                                    jArr10 = jArr11;
                                                    j9 = j8;
                                                    jArr9 = jArr8;
                                                    i7 = 8;
                                                }
                                            }
                                        } else {
                                            jArr8 = jArr9;
                                            j8 = j9;
                                            i = length;
                                            ᲈᛵᲇᛶ((ᛱᛸᲇᛱ) obj3, z);
                                        }
                                    }
                                    i2 = 8;
                                }
                                jArr8 = jArr9;
                                j8 = j9;
                                i = length;
                                i2 = 8;
                            } else {
                                jArr8 = jArr9;
                                c2 = c3;
                                j8 = j9;
                                i = length;
                                i2 = i3;
                            }
                            j9 = j8 >> i2;
                            i6++;
                            length = i;
                            i3 = i2;
                            c3 = c2;
                            jArr9 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr9;
                        c = c3;
                        int i11 = length;
                        if (i5 != i3) {
                            break;
                        } else {
                            length = i11;
                        }
                    } else {
                        jArr7 = jArr9;
                        c = 7;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr9 = jArr7;
                    obj = null;
                    i3 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj4 : set) {
                if (obj4 instanceof ᛸᛳᲇᲇ) {
                    ((ᛸᛳᲇᲇ) obj4).ᲈᛵᲇᛶ(null);
                } else {
                    ᲈᛵᲇᛶ(obj4, z);
                    Object obj5 = r4.ᛲᛲᛸᲈ(obj4);
                    if (obj5 != null) {
                        if (obj5 instanceof ᛷᛲᛱᲇ) {
                            ᛷᛲᛱᲇ r3 = (ᛷᛲᛱᲇ) obj5;
                            Object[] objArr3 = r3.ᲈᛵᲇᛶ;
                            long[] jArr12 = r3.ᛶᛴᛵᲁ;
                            int length3 = jArr12.length - 2;
                            if (length3 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j11 = jArr12[i12];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length3) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length3)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j11 & 255) < 128) {
                                                ᲈᛵᲇᛶ((ᛱᛸᲇᛱ) objArr3[(i12 << 3) + i14], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        } else if (i12 != length3) {
                                            break;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            }
                        } else {
                            ᲈᛵᲇᛶ((ᛱᛸᲇᛱ) obj5, z);
                        }
                    }
                }
            }
        }
        ᛴᲀᛶᛷ r2 = this.ᲁᲈᛳᛸ;
        ᛷᛲᛱᲇ r5 = this.ᛶᛲᲁᲀ;
        if (z) {
            ᛷᛲᛱᲇ r6 = this.ᲁᛱᲇᛳ;
            if (r6.ᲁᲈᲁᛶ()) {
                long[] jArr13 = r2.ᛶᛴᛵᲁ;
                int length4 = jArr13.length - 2;
                if (length4 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr13[i15];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i16 = 8 - ((~(i15 - length4)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & j2) < j) {
                                    int i18 = (i15 << 3) + i17;
                                    Object obj6 = r2.ᲈᛵᲇᛶ[i18];
                                    Object obj7 = r2.ᲇᛲᛲᛳ[i18];
                                    if (obj7 instanceof ᛷᛲᛱᲇ) {
                                        ᛷᛲᛱᲇ r11 = (ᛷᛲᛱᲇ) obj7;
                                        Object[] objArr4 = r11.ᲈᛵᲇᛶ;
                                        long[] jArr14 = r11.ᛶᛴᛵᲁ;
                                        int length5 = jArr14.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i19 = 0;
                                            while (true) {
                                                long j13 = jArr14[i19];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr15 = jArr14;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                    int i21 = 0;
                                                    while (i21 < i20) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr13;
                                                            int i22 = (i19 << 3) + i21;
                                                            j7 = j13;
                                                            ᛸᛳᲇᲇ r8 = (ᛸᛳᲇᲇ) objArr5[i22];
                                                            if (r6.ᲇᛲᛲᛳ(r8) || r5.ᲇᛲᛲᛳ(r8)) {
                                                                r11.ᲁᲈᛳᛸ(i22);
                                                            }
                                                        } else {
                                                            jArr6 = jArr13;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        i21++;
                                                        jArr13 = jArr6;
                                                    }
                                                    jArr5 = jArr13;
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr13;
                                                }
                                                if (i19 == length5) {
                                                    break;
                                                }
                                                i19++;
                                                objArr4 = objArr5;
                                                jArr14 = jArr15;
                                                jArr13 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr13;
                                            j6 = j12;
                                        }
                                        z3 = r11.ᛲᛲᛸᲈ();
                                    } else {
                                        jArr5 = jArr13;
                                        j6 = j12;
                                        ᛸᛳᲇᲇ r12 = (ᛸᛳᲇᲇ) obj7;
                                        z3 = r6.ᲇᛲᛲᛳ(r12) || r5.ᲇᛲᛲᛳ(r12);
                                    }
                                    if (z3) {
                                        r2.ᛷᲈᛸᲀ(i18);
                                    }
                                } else {
                                    jArr5 = jArr13;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i17++;
                                jArr13 = jArr5;
                            }
                            jArr4 = jArr13;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr13;
                        }
                        if (i15 == length4) {
                            break;
                        }
                        i15++;
                        jArr13 = jArr4;
                    }
                }
                r6.ᲈᛵᲇᛶ();
                ᲁᲈᲁᛶ();
                return;
            }
        }
        if (r5.ᲁᲈᲁᛶ()) {
            long[] jArr16 = r2.ᛶᛴᛵᲁ;
            int length6 = jArr16.length - 2;
            if (length6 >= 0) {
                int i23 = 0;
                while (true) {
                    long j14 = jArr16[i23];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i24 = 8 - ((~(i23 - length6)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & j2) < j) {
                                int i26 = (i23 << 3) + i25;
                                Object obj8 = r2.ᲈᛵᲇᛶ[i26];
                                Object obj9 = r2.ᲇᛲᛲᛳ[i26];
                                if (obj9 instanceof ᛷᛲᛱᲇ) {
                                    ᛷᛲᛱᲇ r9 = (ᛷᛲᛱᲇ) obj9;
                                    Object[] objArr6 = r9.ᲈᛵᲇᛶ;
                                    long[] jArr17 = r9.ᛶᛴᛵᲁ;
                                    int length7 = jArr17.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i27 = 0;
                                        while (true) {
                                            long j15 = jArr17[i27];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr18 = jArr17;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i28 = 8 - ((~(i27 - length7)) >>> 31);
                                                int i29 = 0;
                                                while (i29 < i28) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr16;
                                                        int i30 = (i27 << 3) + i29;
                                                        j5 = j15;
                                                        if (r5.ᲇᛲᛲᛳ((ᛸᛳᲇᲇ) objArr7[i30])) {
                                                            r9.ᲁᲈᛳᛸ(i30);
                                                        }
                                                    } else {
                                                        jArr3 = jArr16;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i29++;
                                                    jArr16 = jArr3;
                                                }
                                                jArr2 = jArr16;
                                                if (i28 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr16;
                                            }
                                            if (i27 == length7) {
                                                break;
                                            }
                                            i27++;
                                            objArr6 = objArr7;
                                            jArr17 = jArr18;
                                            jArr16 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr16;
                                        j4 = j14;
                                    }
                                    z2 = r9.ᛲᛲᛸᲈ();
                                } else {
                                    jArr2 = jArr16;
                                    j4 = j14;
                                    z2 = r5.ᲇᛲᛲᛳ((ᛸᛳᲇᲇ) obj9);
                                }
                                if (z2) {
                                    r2.ᛷᲈᛸᲀ(i26);
                                }
                            } else {
                                jArr2 = jArr16;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i25++;
                            jArr16 = jArr2;
                        }
                        jArr = jArr16;
                        if (i24 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr16;
                    }
                    if (i23 == length6) {
                        break;
                    }
                    i23++;
                    jArr16 = jArr;
                }
            }
            ᲁᲈᲁᛶ();
            r5.ᲈᛵᲇᛶ();
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01da A[Catch: all -> 0x01de, TRY_LEAVE, TryCatch #8 {all -> 0x01de, blocks: (B:97:0x01ad, B:99:0x01b5, B:116:0x01d2, B:118:0x01da), top: B:138:0x0013 }] */
    public final void ᲇᛸᛵᛶ(ᛵᛳᛱᛴ r32) throws Throwable {
        ᲈᲁᛴᛳ r25;
        long[] jArr;
        int i;
        long[] jArr2;
        ᲈᲁᛴᛳ r26;
        long j;
        char c;
        long j2;
        int i2;
        boolean z;
        int i3;
        ᛵᛳᛱᛴ r2 = this.ᛵᛷᛶ;
        ᛶᲁᲀᲁ r3 = this.ᲇᲈᛷᲈ;
        ᛸᛸᲁᛸ r4 = r3.ᛳᲈᲁᛲ();
        ᲈᲁᛴᛳ r5 = this.ᛶᛱᛳᛸ;
        r5.ᲇᛸᛵᛶ(this.ᲀᛵᛵᲁ, r4);
        try {
            try {
                if (r32.ᲇᛸᛵᛶ.ᛵᛱᛲᛴ()) {
                    try {
                        if (r2.ᲇᛸᛵᛶ.ᛵᛱᛲᛴ()) {
                            r5.ᲈᛵᲇᛶ();
                        }
                        return;
                    } finally {
                        r5.ᛶᛴᛵᲁ();
                    }
                }
                ᲁᛴᛱᛵ r6 = this.ᛲᛲᛸᲈ;
                try {
                    Trace.beginSection(r6.equals(null) ? "Compose:recordChanges" : "Compose:applyChanges");
                    try {
                        ᛲᛶᲀ r7 = this.ᛷᲈᛸᲀ;
                        ᛸᛸᲁᛸ r8 = r3.ᛳᲈᲁᛲ();
                        ᛱᛵᲇᛱ r9 = ᛵᲈᛲᲈ.ᛶᛴᛵᲁ(r7).ᛸᛲᛵᲁ();
                        int i4 = 0;
                        try {
                            r32.ᲁᛱᲀᲈ(r6, r9, r5, r8);
                            r9.ᲇᛸᛵᛶ(true);
                            r6.ᛲᛲᛸᲈ();
                            Trace.endSection();
                            r5.ᲇᛲᛲᛳ();
                            ᛵᲈᛴᛳ r10 = (ᛵᲈᛴᛳ) r5.ᲁᲈᛳᛸ;
                            if (r10.ᲁᲈᲁᛶ != 0) {
                                Trace.beginSection("Compose:sideeffects");
                                try {
                                    Object[] objArr = r10.ᛴᛱᛲᛵ;
                                    int i5 = r10.ᲁᲈᲁᛶ;
                                    for (int i6 = 0; i6 < i5; i6++) {
                                        ((ᛷᛲᲁᛶ) objArr[i6]).ᲈᛵᲇᛶ();
                                    }
                                    r10.ᛲᛲᛸᲈ();
                                    Trace.endSection();
                                } catch (Throwable th) {
                                    Trace.endSection();
                                    throw th;
                                }
                            }
                            if (this.ᲈᛶᛱᛳ) {
                                Trace.beginSection("Compose:unobserve");
                                try {
                                    this.ᲈᛶᛱᛳ = false;
                                    ᛴᲀᛶᛷ r11 = this.ᲁᲈᛳᛸ;
                                    long[] jArr3 = r11.ᛶᛴᛵᲁ;
                                    int length = jArr3.length - 2;
                                    if (length >= 0) {
                                        int i7 = 0;
                                        while (true) {
                                            long j3 = jArr3[i7];
                                            char c2 = 7;
                                            long j4 = -9187201950435737472L;
                                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i8 = 8;
                                                int i9 = 8 - ((~(i7 - length)) >>> 31);
                                                int i10 = i4;
                                                while (i10 < i9) {
                                                    if ((j3 & 255) < 128) {
                                                        c = c2;
                                                        int i11 = (i7 << 3) + i10;
                                                        j2 = j4;
                                                        Object obj = r11.ᲈᛵᲇᛶ[i11];
                                                        Object obj2 = r11.ᲇᛲᛲᛳ[i11];
                                                        if (obj2 instanceof ᛷᛲᛱᲇ) {
                                                            ᛷᛲᛱᲇ r14 = (ᛷᛲᛱᲇ) obj2;
                                                            Object[] objArr2 = r14.ᲈᛵᲇᛶ;
                                                            long[] jArr4 = r14.ᛶᛴᛵᲁ;
                                                            int i12 = i8;
                                                            int length2 = jArr4.length - 2;
                                                            if (length2 >= 0) {
                                                                jArr2 = jArr3;
                                                                r26 = r5;
                                                                int i13 = 0;
                                                                while (true) {
                                                                    try {
                                                                        long j5 = jArr4[i13];
                                                                        j = j3;
                                                                        if ((((~j5) << c) & j5 & j2) != j2) {
                                                                            int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                                                            int i15 = 0;
                                                                            while (i15 < i14) {
                                                                                if ((j5 & 255) < 128) {
                                                                                    i3 = i10;
                                                                                    int i16 = (i13 << 3) + i15;
                                                                                    if (!((ᛸᛳᲇᲇ) objArr2[i16]).ᛶᛴᛵᲁ()) {
                                                                                        r14.ᲁᲈᛳᛸ(i16);
                                                                                    }
                                                                                } else {
                                                                                    i3 = i10;
                                                                                }
                                                                                j5 >>= i12;
                                                                                i15++;
                                                                                i10 = i3;
                                                                            }
                                                                            i = i10;
                                                                            if (i14 != i12) {
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            i = i10;
                                                                        }
                                                                        if (i13 == length2) {
                                                                            break;
                                                                        }
                                                                        i13++;
                                                                        j3 = j;
                                                                        i10 = i;
                                                                        i12 = 8;
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        Trace.endSection();
                                                                        throw th;
                                                                    }
                                                                }
                                                            } else {
                                                                i = i10;
                                                                jArr2 = jArr3;
                                                                r26 = r5;
                                                                j = j3;
                                                            }
                                                            z = r14.ᛲᛲᛸᲈ();
                                                        } else {
                                                            i = i10;
                                                            jArr2 = jArr3;
                                                            r26 = r5;
                                                            j = j3;
                                                            z = !((ᛸᛳᲇᲇ) obj2).ᛶᛴᛵᲁ();
                                                        }
                                                        if (z) {
                                                            r11.ᛷᲈᛸᲀ(i11);
                                                        }
                                                        i2 = 8;
                                                    } else {
                                                        i = i10;
                                                        jArr2 = jArr3;
                                                        r26 = r5;
                                                        j = j3;
                                                        c = c2;
                                                        j2 = j4;
                                                        i2 = i8;
                                                    }
                                                    j3 = j >> i2;
                                                    i8 = i2;
                                                    c2 = c;
                                                    j4 = j2;
                                                    r5 = r26;
                                                    jArr3 = jArr2;
                                                    i10 = i + 1;
                                                }
                                                jArr = jArr3;
                                                r25 = r5;
                                                if (i9 != i8) {
                                                    break;
                                                }
                                            } else {
                                                jArr = jArr3;
                                                r25 = r5;
                                            }
                                            if (i7 == length) {
                                                break;
                                            }
                                            i7++;
                                            r5 = r25;
                                            jArr3 = jArr;
                                            i4 = 0;
                                        }
                                    } else {
                                        r25 = r5;
                                    }
                                    ᲁᲈᲁᛶ();
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } else {
                                r25 = r5;
                            }
                            if (r2.ᲇᛸᛵᛶ.ᛵᛱᛲᛴ()) {
                                r25.ᲈᛵᲇᛶ();
                            }
                            r25.ᛶᛴᛵᲁ();
                        } catch (Throwable th4) {
                            try {
                                r9.ᲇᛸᛵᛶ(false);
                                throw th4;
                            } catch (Throwable th5) {
                                th = th5;
                                Trace.endSection();
                                throw th;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    if (r2.ᲇᛸᛵᛶ.ᛵᛱᛲᛴ()) {
                        r5.ᲈᛵᲇᛶ();
                    }
                    r5.ᛶᛴᛵᲁ();
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
                r5.ᛶᛴᛵᲁ();
                throw th;
            }
        } catch (Throwable th9) {
            th = th9;
            if (r2.ᲇᛸᛵᛶ.ᛵᛱᛲᛴ()) {
                r5.ᲈᛵᲇᛶ();
            }
            r5.ᛶᛴᛵᲁ();
            throw th;
        }
    }

    public final void ᲇᲈᛱᛵ() {
        String str;
        byte b = this.ᛳᲈᲁᛲ;
        if (b != 0) {
            if (b == 1) {
                str = "The composition should be activated before setting content.";
            } else if (b != 2) {
                str = b != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            ᛲᲇᛵᲇ.ᲈᛵᲇᛶ(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[Catch: all -> 0x0060, LOOP:0: B:11:0x001f->B:21:0x0056, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:18:0x004e, B:21:0x0056, B:22:0x0059), top: B:28:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x005e A[EDGE_INSN: B:30:0x005e->B:23:0x005e BREAK  A[LOOP:0: B:11:0x001f->B:21:0x0056], SYNTHETIC] */
    public final void ᲇᲈᛷᲈ(Object obj) {
        synchronized (this.ᛸᛳᛱᛷ) {
            ᲈᛶᛱᛳ(obj);
            Object obj2 = this.ᛲᛴᲁᛷ.ᛲᛲᛸᲈ(obj);
            if (obj2 != null) {
                if (obj2 instanceof ᛷᛲᛱᲇ) {
                    ᛷᛲᛱᲇ r15 = (ᛷᛲᛱᲇ) obj2;
                    Object[] objArr = r15.ᲈᛵᲇᛶ;
                    long[] jArr = r15.ᛶᛴᛵᲁ;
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
                                        ᲈᛶᛱᛳ((ᛱᛸᲇᛱ) objArr[(i << 3) + i3]);
                                    }
                                    j >>= 8;
                                }
                                if (i2 != 8) {
                                    break;
                                } else if (i != length) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                } else {
                    ᲈᛶᛱᛳ((ᛱᛸᲇᛱ) obj2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᲈᛴᛱᲇ(ᲀᛱᛵᛳ r5) {
        Object obj;
        while (true) {
            Object obj2 = this.ᲁᲈᲁᛶ.get();
            if (obj2 == null || obj2.equals(ᛱᛶᲀᲁ.ᛴᛱᛲᛵ)) {
                obj = r5;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, r5};
            } else {
                if (!(obj2 instanceof Object[])) {
                    ᛶᲀᲁᛲ.ᛳᲈᲁᛲ(this.ᲁᲈᲁᛶ, "corrupt pendingModifications: ");
                    return;
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = r5;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.ᲁᲈᲁᛶ;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.ᛸᛳᛱᛷ) {
                            ᲁᛱᲇᛳ();
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    public final void ᲈᛵᲇᛶ(Object obj, boolean z) {
        Object obj2 = this.ᲁᲈᛳᛸ.ᛲᛲᛸᲈ(obj);
        if (obj2 == null) {
            return;
        }
        boolean z2 = obj2 instanceof ᛷᛲᛱᲇ;
        ᛷᛲᛱᲇ r5 = this.ᛶᛲᲁᲀ;
        ᛷᛲᛱᲇ r6 = this.ᲁᛱᲇᛳ;
        ᛴᲀᛶᛷ r0 = this.ᛸᛳᛶᲁ;
        if (!z2) {
            ᛸᛳᲇᲇ r2 = (ᛸᛳᲇᲇ) obj2;
            if (ᛱᛵᲀᛸ.ᛳᲈᲁᛲ(r0, obj, r2) || r2.ᲈᛵᲇᛶ(obj) == 1) {
                return;
            }
            if (r2.ᛲᛲᛸᲈ == null || z) {
                r5.ᛶᛴᛵᲁ(r2);
                return;
            } else {
                r6.ᛶᛴᛵᲁ(r2);
                return;
            }
        }
        ᛷᛲᛱᲇ r3 = (ᛷᛲᛱᲇ) obj2;
        Object[] objArr = r3.ᲈᛵᲇᛶ;
        long[] jArr = r3.ᛶᛴᛵᲁ;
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
                        ᛸᛳᲇᲇ r15 = (ᛸᛳᲇᲇ) objArr[(i << 3) + i3];
                        if (!ᛱᛵᲀᛸ.ᛳᲈᲁᛲ(r0, obj, r15) && r15.ᲈᛵᲇᛶ(obj) != 1) {
                            if (r15.ᛲᛲᛸᲈ == null || z) {
                                r5.ᛶᛴᛵᲁ(r15);
                            } else {
                                r6.ᛶᛴᛵᲁ(r15);
                            }
                        }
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

    public final void ᲈᛶᛱᛳ(Object obj) {
        Object obj2 = this.ᲁᲈᛳᛸ.ᛲᛲᛸᲈ(obj);
        if (obj2 == null) {
            return;
        }
        boolean z = obj2 instanceof ᛷᛲᛱᲇ;
        ᛴᲀᛶᛷ r0 = this.ᛸᛳᛶᲁ;
        if (!z) {
            ᛸᛳᲇᲇ r2 = (ᛸᛳᲇᲇ) obj2;
            if (r2.ᲈᛵᲇᛶ(obj) == 4) {
                ᛱᛵᲀᛸ.ᛲᛲᛸᲈ(r0, obj, r2);
                return;
            }
            return;
        }
        ᛷᛲᛱᲇ r3 = (ᛷᛲᛱᲇ) obj2;
        Object[] objArr = r3.ᲈᛵᲇᛶ;
        long[] jArr = r3.ᛶᛴᛵᲁ;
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
                        ᛸᛳᲇᲇ r13 = (ᛸᛳᲇᲇ) objArr[(i << 3) + i3];
                        if (r13.ᲈᛵᲇᛶ(obj) == 4) {
                            ᛱᛵᲀᛸ.ᛲᛲᛸᲈ(r0, obj, r13);
                        }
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
}

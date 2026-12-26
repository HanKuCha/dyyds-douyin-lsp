package yyds;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛶᲁᲇ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;
    public ᲁᛳᛳᛵ ᛸᛳᛱᛷ;
    public ᛵᛱᛵ ᲁᲈᲁᛶ;
    public boolean ᲇᛲᛲᛳ;
    public final AtomicReference ᲈᛵᲇᛶ = new AtomicReference(null);
    public final ᲁᲈᛳᛸ ᛸᛲᛵᲁ = new ᲁᲈᛳᛸ(this, 12);
    public final ᛸᛲᲁᲀ ᲇᛸᛵᛶ = new ᛸᛲᲁᲀ((Object) this, (byte) 28);
    public final ᛵᲈᛴᛳ ᛴᛱᛲᛵ = new ᛵᲈᛴᛳ(new ᲁᛳᛳᛵ[16]);
    public final Object ᛲᛲᛸᲈ = new Object();
    public long ᲀᛵᛵᲁ = -1;

    public ᲁᛶᲁᲇ(ᲀᛸᲁᛱ r3) {
        this.ᛶᛴᛵᲁ = r3;
    }

    public final boolean ᛶᛴᛵᲁ() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.ᛲᛲᛸᲈ) {
            z = this.ᲇᛲᛲᛳ;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.ᲈᛵᲇᛶ;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                Object obj2 = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        ᛱᛶᛲᛵ.ᲈᛵᲇᛶ("Unexpected notification");
                        throw new ᲀᛸᛳᲀ();
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set2 = set3;
                    obj2 = objSubList;
                }
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.ᛲᛲᛸᲈ) {
                ᛵᲈᛴᛳ r3 = this.ᛴᛱᛲᛵ;
                Object[] objArr = r3.ᛴᛱᛲᛵ;
                int i = r3.ᲁᲈᲁᛶ;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((ᲁᛳᛳᛵ) objArr[i2]).ᛶᛴᛵᲁ(set) || z2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0208 A[Catch: all -> 0x020e, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x020e, blocks: (B:121:0x0208, B:90:0x01d8), top: B:133:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01cd  */
    public final void ᲈᛵᲇᛶ(Object obj, ᲀᛸᲁᛱ r25, ᛷᛲᲁᛶ r26) {
        Object obj2;
        ᲁᛳᛳᛵ r12;
        ᲁᛳᛳᛵ r2;
        long j;
        long j2;
        ᲁᛳᛳᛵ r27;
        ᛷᛳᲇᛲ r15;
        long j3;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        long j5 = ᛳᛲᛵᲁ.ᛸᛲᛵᲁ();
        synchronized (this.ᛲᛲᛸᲈ) {
            ᛵᲈᛴᛳ r6 = this.ᛴᛱᛲᛵ;
            Object[] objArr = r6.ᛴᛱᛲᛵ;
            int i2 = r6.ᲁᲈᲁᛶ;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i3];
                if (((ᲁᛳᛳᛵ) obj2).ᛶᛴᛵᲁ == r25) {
                    break;
                } else {
                    i3++;
                }
            }
            r12 = (ᲁᛳᛳᛵ) obj2;
            if (r12 == null) {
                ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(1, r25);
                r12 = new ᲁᛳᛳᛵ(r25);
                r6.ᲈᛵᲇᛶ(r12);
            }
            r2 = this.ᛸᛳᛱᛷ;
            j = this.ᲀᛵᛵᲁ;
        }
        if (j != -1 && j != j5) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j + "), currentThread={id=" + j5 + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        }
        try {
            try {
                synchronized (this.ᛲᛲᛸᲈ) {
                    try {
                        this.ᛸᛳᛱᛷ = r12;
                        this.ᲀᛵᛵᲁ = j5;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
                ᛸᛲᲁᲀ r3 = this.ᲇᛸᛵᛶ;
                Object obj3 = r12.ᲈᛵᲇᛶ;
                ᲇᛷᛵᛴ r5 = r12.ᲇᛲᛲᛳ;
                int i4 = r12.ᛸᛲᛵᲁ;
                r12.ᲈᛵᲇᛶ = obj;
                r12.ᲇᛲᛲᛳ = (ᲇᛷᛵᛴ) r12.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(obj);
                if (r12.ᛸᛲᛵᲁ == -1) {
                    r12.ᛸᛲᛵᲁ = Long.hashCode(ᛲᲁᲈᲇ.ᲁᲈᲁᛶ().ᛲᛲᛸᲈ());
                }
                ᛴᛴᛸᛷ r0 = r12.ᛸᛳᛱᛷ;
                ᛵᲈᛴᛳ r8 = ᲈᛲᛴᛸ.ᛶᛴᛵᲁ();
                try {
                    r8.ᲈᛵᲇᛶ(r0);
                    if (r3 == null) {
                        r26.ᲈᛵᲇᛶ();
                        r27 = r12;
                    } else {
                        ᛷᛳᲇᛲ r10 = (ᛷᛳᲇᛲ) ᛲᲁᲈᲇ.ᲈᛵᲇᛶ.ᛲᛴᲁᛷ();
                        if (r10 instanceof ᲁᛵᲇᛸ) {
                            r27 = r12;
                            if (((ᲁᛵᲇᛸ) r10).ᲈᛶᛱᛳ == ᛳᛲᛵᲁ.ᛸᛲᛵᲁ()) {
                                ᲀᛸᲁᛱ r11 = ((ᲁᛵᲇᛸ) r10).ᛸᛳᛶᲁ;
                                ᲀᛸᲁᛱ r13 = ((ᲁᛵᲇᛸ) r10).ᲁᛵᲀᛵ;
                                try {
                                    ((ᲁᛵᲇᛸ) r10).ᛸᛳᛶᲁ = ᛲᲁᲈᲇ.ᛸᛳᛱᛷ(r3, r11, true);
                                    ((ᲁᛵᲇᛸ) r10).ᲁᛵᲀᛵ = r13;
                                    r26.ᲈᛵᲇᛶ();
                                    ((ᲁᛵᲇᛸ) r10).ᛸᛳᛶᲁ = r11;
                                    ((ᲁᛵᲇᛸ) r10).ᲁᛵᲀᛵ = r13;
                                } catch (Throwable th2) {
                                    ((ᲁᛵᲇᛸ) r10).ᛸᛳᛶᲁ = r11;
                                    ((ᲁᛵᲇᛸ) r10).ᲁᛵᲀᛵ = r13;
                                    throw th2;
                                }
                            }
                        } else {
                            r27 = r12;
                        }
                        if (r10 == null || (r10 instanceof ᛷᲁᛷᛳ)) {
                            r15 = new ᲁᛵᲇᛸ(r10 instanceof ᛷᲁᛷᛳ ? (ᛷᲁᛷᛳ) r10 : null, r3, null, true, false);
                        } else {
                            r15 = r10.ᛵᲇᛴᲇ(r3);
                        }
                        try {
                            ᛷᛳᲇᛲ r4 = r15.ᲀᛵᛵᲁ();
                            try {
                                r26.ᲈᛵᲇᛶ();
                                ᛷᛳᲇᛲ.ᛵᛷᛶ(r4);
                                r15.ᲇᛲᛲᛳ();
                            } catch (Throwable th3) {
                                try {
                                    ᛷᛳᲇᛲ.ᛵᛷᛶ(r4);
                                    throw th3;
                                } catch (Throwable th4) {
                                    th = th4;
                                    try {
                                        r15.ᲇᛲᛲᛳ();
                                        throw th;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        r8.ᛷᲈᛸᲀ(r8.ᲁᲈᲁᛶ - 1);
                                        throw th;
                                    }
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                    r8.ᛷᲈᛸᲀ(r8.ᲁᲈᲁᛶ - 1);
                    ᲁᛳᛳᛵ r14 = r27;
                    Object obj4 = r14.ᲈᛵᲇᛶ;
                    int i5 = r14.ᛸᛲᛵᲁ;
                    ᲇᛷᛵᛴ r7 = r14.ᲇᛲᛲᛳ;
                    if (r7 != null) {
                        try {
                            long[] jArr3 = r7.ᛶᛴᛵᲁ;
                            int length = jArr3.length - 2;
                            if (length >= 0) {
                                int i6 = 0;
                                while (true) {
                                    int i7 = length;
                                    long j6 = jArr3[i6];
                                    j3 = j;
                                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i8 = 8;
                                        int i9 = 8 - ((~(i6 - i7)) >>> 31);
                                        int i10 = 0;
                                        while (i10 < i9) {
                                            if ((j6 & 255) < 128) {
                                                i = i8;
                                                int i11 = (i6 << 3) + i10;
                                                jArr2 = jArr3;
                                                try {
                                                    Object obj5 = r7.ᲈᛵᲇᛶ[i11];
                                                    j4 = j6;
                                                    if (r7.ᲇᛲᛲᛳ[i11] != i5) {
                                                        ᛴᲀᛶᛷ r9 = r14.ᲇᛸᛵᛶ;
                                                        ᛱᛵᲀᛸ.ᛳᲈᲁᛲ(r9, obj5, obj4);
                                                        if ((obj5 instanceof ᛱᛸᲇᛱ) && !r9.ᲇᛲᛲᛳ(obj5)) {
                                                            ᛱᛵᲀᛸ.ᛲᲀᛳᛶ(r14.ᲁᲈᛳᛸ, obj5);
                                                            r14.ᛶᛲᲁᲀ.remove(obj5);
                                                        }
                                                        r7.ᲇᛸᛵᛶ(i11);
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    j2 = j3;
                                                    synchronized (this.ᛲᛲᛸᲈ) {
                                                        this.ᛸᛳᛱᛷ = r2;
                                                        this.ᲀᛵᛵᲁ = j2;
                                                    }
                                                    throw th;
                                                }
                                            } else {
                                                jArr2 = jArr3;
                                                j4 = j6;
                                                i = i8;
                                            }
                                            j6 = j4 >> i;
                                            i10++;
                                            i8 = i;
                                            jArr3 = jArr2;
                                        }
                                        jArr = jArr3;
                                        if (i9 != i8) {
                                            break;
                                        }
                                    } else {
                                        jArr = jArr3;
                                    }
                                    length = i7;
                                    if (i6 == length) {
                                        break;
                                    }
                                    i6++;
                                    j = j3;
                                    jArr3 = jArr;
                                }
                            } else {
                                j3 = j;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            j3 = j;
                            j2 = j3;
                            synchronized (this.ᛲᛲᛸᲈ) {
                                this.ᛸᛳᛱᛷ = r2;
                                this.ᲀᛵᛵᲁ = j2;
                                throw th;
                            }
                        }
                    } else {
                        j3 = j;
                    }
                    r14.ᲈᛵᲇᛶ = obj3;
                    r14.ᲇᛲᛲᛳ = r5;
                    r14.ᛸᛲᛵᲁ = i4;
                    synchronized (this.ᛲᛲᛸᲈ) {
                        this.ᛸᛳᛱᛷ = r2;
                        this.ᲀᛵᛵᲁ = j3;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    r8.ᛷᲈᛸᲀ(r8.ᲁᲈᲁᛶ - 1);
                    throw th;
                }
            } catch (Throwable th10) {
                th = th10;
                j2 = j;
            }
        } catch (Throwable th11) {
            throw th11;
        }
    }
}

package yyds;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛷᛴᲈ {
    public static final /* synthetic */ long ᛲᛲᛸᲈ;
    public static final /* synthetic */ long ᛴᛱᛲᛵ;
    public static final /* synthetic */ long ᲁᲈᲁᛶ;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        ᛴᛱᛲᛵ = unsafe.objectFieldOffset(ᛶᛷᛴᲈ.class.getDeclaredField("_next$volatile"));
        ᛲᛲᛸᲈ = unsafe.objectFieldOffset(ᛶᛷᛴᲈ.class.getDeclaredField("_prev$volatile"));
        ᲁᲈᲁᛶ = unsafe.objectFieldOffset(ᛶᛷᛴᲈ.class.getDeclaredField("_removedRef$volatile"));
    }

    public String toString() {
        return new ᲇᛴᛵᛵ(1, ᛳᛲᛵᲁ.class, this, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;") + '@' + ᛳᛲᛵᲁ.ᛷᲈᛸᲀ(this);
    }

    public final void ᛲᛲᛸᲈ(ᛶᛷᛴᲈ r10) {
        ᛶᛷᛴᲈ r8;
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛲᛲᛸᲈ;
            ᛶᛷᛴᲈ r7 = (ᛶᛷᛴᲈ) unsafe.getObjectVolatile(r10, j);
            if (this.ᲁᲈᲁᛶ() != r10) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                r8 = this;
                ᛶᛷᛴᲈ r4 = r10;
                if (unsafe2.compareAndSwapObject(r4, ᛲᛲᛸᲈ, r7, r8)) {
                    if (r8.ᛷᲈᛸᲀ()) {
                        r4.ᛴᛱᛲᛵ();
                        return;
                    }
                    return;
                } else {
                    r10 = r4;
                    if (unsafe2.getObjectVolatile(r4, j) != r7) {
                        break;
                    } else {
                        this = r8;
                    }
                }
            }
            this = r8;
        }
    }

    public final ᛶᛷᛴᲈ ᛴᛱᛲᛵ() {
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛲᛲᛸᲈ;
            ᛶᛷᛴᲈ r7 = (ᛶᛷᛴᲈ) unsafe.getObjectVolatile(this, j);
            ᛶᛷᛴᲈ r9 = null;
            ᛶᛷᛴᲈ r8 = r7;
            while (true) {
                if (r8 == null) {
                    ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                    return null;
                }
                Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                long j2 = ᛴᛱᛲᛵ;
                Object objectVolatile = unsafe2.getObjectVolatile(r8, j2);
                if (objectVolatile == this) {
                    if (r7 != r8) {
                        while (true) {
                            Unsafe unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                            ᛶᛷᛴᲈ r4 = this;
                            boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(r4, ᛲᛲᛸᲈ, r7, r8);
                            ᛶᛷᛴᲈ r14 = r7;
                            this = r4;
                            if (!zCompareAndSwapObject) {
                                if (unsafe3.getObjectVolatile(this, j) != r14) {
                                    break;
                                }
                                this = this;
                                r7 = r14;
                            }
                        }
                    }
                    return r8;
                }
                r7 = r7;
                this = this;
                if (this.ᛷᲈᛸᲀ()) {
                    return null;
                }
                if (!(objectVolatile instanceof ᛶᲀᛶᲁ)) {
                    r9 = r8;
                    r8 = (ᛶᛷᛴᲈ) objectVolatile;
                } else if (r9 != null) {
                    ᛶᛷᛴᲈ r13 = ((ᛶᲀᛶᲁ) objectVolatile).ᛶᛴᛵᲁ;
                    while (true) {
                        ᛶᛷᛴᲈ r12 = r8;
                        Unsafe unsafe4 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        boolean zCompareAndSwapObject2 = unsafe4.compareAndSwapObject(r9, ᛴᛱᛲᛵ, r12, r13);
                        r8 = r12;
                        if (zCompareAndSwapObject2) {
                            r8 = r9;
                            r9 = null;
                            break;
                        }
                        if (unsafe4.getObjectVolatile(r9, j2) != r8) {
                            break;
                        }
                    }
                } else {
                    if (r8 == null) {
                        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                        return null;
                    }
                    r8 = (ᛶᛷᛴᲈ) unsafe2.getObjectVolatile(r8, j);
                }
            }
            this = this;
        }
    }

    public boolean ᛷᲈᛸᲀ() {
        return ᲁᲈᲁᛶ() instanceof ᛶᲀᛶᲁ;
    }

    public final ᛶᛷᛴᲈ ᛸᛳᛱᛷ() {
        Object obj = ᲁᲈᲁᛶ();
        ᛶᲀᛶᲁ r0 = obj instanceof ᛶᲀᛶᲁ ? (ᛶᲀᛶᲁ) obj : null;
        return r0 != null ? r0.ᛶᛴᛵᲁ : (ᛶᛷᛴᲈ) obj;
    }

    public final ᛶᛷᛴᲈ ᲀᛵᛵᲁ() {
        ᛶᛷᛴᲈ r0 = ᛴᛱᛲᛵ();
        if (r0 != null) {
            return r0;
        }
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        long j = ᛲᛲᛸᲈ;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            ᛶᛷᛴᲈ r3 = (ᛶᛷᛴᲈ) objectVolatile;
            if (!r3.ᛷᲈᛸᲀ()) {
                return r3;
            }
            objectVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r3, j);
        }
    }

    public final Object ᲁᲈᲁᛶ() {
        return ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᛴᛱᛲᛵ);
    }

    public final boolean ᲇᛸᛵᛶ(ᛶᛷᛴᲈ r10, int i) {
        ᛶᛷᛴᲈ r4;
        ᛶᛷᛴᲈ r5;
        while (true) {
            ᛶᛷᛴᲈ r1 = this.ᲀᛵᛵᲁ();
            if (r1 instanceof ᛸᛵᛴᲁ) {
                return (((ᛸᛵᛴᲁ) r1).ᛸᛳᛱᛷ & i) == 0 && r1.ᲇᛸᛵᛶ(r10, i);
            }
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            unsafe.putObjectVolatile(r10, ᛲᛲᛸᲈ, r1);
            long j = ᛴᛱᛲᛵ;
            unsafe.putObjectVolatile(r10, j, this);
            while (true) {
                Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                r4 = this;
                r5 = r10;
                if (unsafe2.compareAndSwapObject(r1, ᛴᛱᛲᛵ, r4, r5)) {
                    r5.ᛲᛲᛸᲈ(r4);
                    return true;
                }
                if (unsafe2.getObjectVolatile(r1, j) != r4) {
                    break;
                }
                this = r4;
                r10 = r5;
            }
            this = r4;
            r10 = r5;
        }
    }
}

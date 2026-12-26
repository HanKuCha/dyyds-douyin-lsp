package yyds;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛶᛴᛲᛵ extends ᛸᛴᛴᛵ implements ᲀᲀᲈᛶ, ᛵᲇᲀᛱ, ᲁᛳᛵᛶ {
    public static final /* synthetic */ long ᛶᛲᲁᲀ;
    public static final /* synthetic */ long ᛷᲈᛸᲀ;
    public static final /* synthetic */ long ᲁᲈᛳᛸ;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final ᛲᛲᛷ ᛸᛳᛱᛷ;
    public final ᲁᲇᛷᛱ ᲀᛵᛵᲁ;

    static {
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        ᛷᲈᛸᲀ = unsafe.objectFieldOffset(ᛶᛴᛲᛵ.class.getDeclaredField("_decisionAndIndex$volatile"));
        ᛶᛲᲁᲀ = unsafe.objectFieldOffset(ᛶᛴᛲᛵ.class.getDeclaredField("_state$volatile"));
        ᲁᲈᛳᛸ = unsafe.objectFieldOffset(ᛶᛴᛲᛵ.class.getDeclaredField("_parentHandle$volatile"));
    }

    public ᛶᛴᛲᛵ(int i, ᛲᛲᛷ r2) {
        super(i);
        this.ᛸᛳᛱᛷ = r2;
        this.ᲀᛵᛵᲁ = r2.ᛶᛴᛵᲁ();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = ᛸᛶᛴᛴ.ᛶᛴᛵᲁ;
    }

    public static Object ᛶᲈᛸ(ᛶᛸᛶᛴ r6, Object obj, int i, ᛱᲀᛶᲁ r9) {
        if (obj instanceof ᲈᛸᛷᛶ) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (r9 != null || (r6 instanceof ᛵᲁᛴᛱ)) {
            return new ᲇᛵᛱᛴ(obj, r6 instanceof ᛵᲁᛴᛱ ? (ᛵᲁᛴᛱ) r6 : null, r9, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void ᲁᛵᛵᛶ(ᛶᛸᛶᛴ r3, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + r3 + ", already has " + obj).toString());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(ᲇᲀᛴᛸ());
        sb.append('(');
        sb.append(ᛳᛲᛵᲁ.ᲀᲈᛳᲁ(this.ᛸᛳᛱᛷ));
        sb.append("){");
        Object obj = ᛸᛴᲈᛳ();
        if (obj instanceof ᛶᛸᛶᛴ) {
            str = "Active";
        } else {
            str = obj instanceof ᲀᛸᛴᛲ ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(ᛳᛲᛵᲁ.ᛷᲈᛸᲀ(this));
        return sb.toString();
    }

    public final void ᛱᛸᛷᛸ() {
        ᛶᛴᛲᛵ r9;
        ᛲᛲᛷ r0 = this.ᛸᛳᛱᛷ;
        Throwable th = null;
        ᛴᛷᛴᛸ r4 = r0 instanceof ᛴᛷᛴᛸ ? (ᛴᛷᛴᛸ) r0 : null;
        if (r4 != null) {
            long j = ᛴᛷᛴᛸ.ᛶᛲᲁᲀ;
            loop0: while (true) {
                Object objectVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r4, j);
                ᛸᛲᲈᛴ r7 = ᛴᛸᛳᛶ.ᲇᛲᛲᛳ;
                if (objectVolatile == r7) {
                    while (true) {
                        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        ᛶᛴᛲᛵ r8 = this;
                        r9 = r8;
                        if (unsafe.compareAndSwapObject(r4, ᛴᛷᛴᛸ.ᛶᛲᲁᲀ, r7, r8)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(r4, j) != r7) {
                            break;
                        } else {
                            this = r9;
                        }
                    }
                    this = r9;
                } else {
                    r9 = this;
                    if (!(objectVolatile instanceof Throwable)) {
                        ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(objectVolatile, "Inconsistent state ");
                        return;
                    }
                    while (true) {
                        Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        if (unsafe2.compareAndSwapObject(r4, ᛴᛷᛴᛸ.ᛶᛲᲁᲀ, objectVolatile, (Object) null)) {
                            th = (Throwable) objectVolatile;
                            break;
                        } else if (unsafe2.getObjectVolatile(r4, j) != objectVolatile) {
                            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Failed requirement.");
                            return;
                        }
                    }
                }
            }
            if (th != null) {
                r9.ᲇᲈᛱᛵ();
                r9.ᛲᛴᲁᛷ(th);
            }
        }
    }

    @Override // yyds.ᛵᲇᲀᛱ
    public final ᛵᲇᲀᛱ ᛲᛲᛸᲈ() {
        ᛲᛲᛷ r1 = this.ᛸᛳᛱᛷ;
        if (r1 instanceof ᛵᲇᲀᛱ) {
            return (ᛵᲇᲀᛱ) r1;
        }
        return null;
    }

    public final boolean ᛲᛴᲁᛷ(Throwable th) {
        ᛶᛴᛲᛵ r4;
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛶᛲᲁᲀ;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof ᛶᛸᛶᛴ)) {
                return false;
            }
            ᲀᛸᛴᛲ r8 = new ᲀᛸᛴᛲ(this, th, (objectVolatile instanceof ᛵᲁᛴᛱ) || (objectVolatile instanceof ᛱᲁᲇᛱ));
            while (true) {
                Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                r4 = this;
                if (unsafe2.compareAndSwapObject(r4, ᛶᛲᲁᲀ, objectVolatile, r8)) {
                    ᛶᛸᛶᛴ r10 = (ᛶᛸᛶᛴ) objectVolatile;
                    if (r10 instanceof ᛵᲁᛴᛱ) {
                        r4.ᲀᛵᛵᲁ((ᛵᲁᛴᛱ) objectVolatile, th);
                    } else if (r10 instanceof ᛱᲁᲇᛱ) {
                        r4.ᲁᛱᲇᛳ((ᛱᲁᲇᛱ) objectVolatile, th);
                    }
                    if (!r4.ᛲᲀᛳᛶ()) {
                        r4.ᲇᲈᛱᛵ();
                    }
                    r4.ᛵᛷᛶ(r4.ᲁᲈᲁᛶ);
                    return true;
                }
                if (unsafe2.getObjectVolatile(r4, j) != objectVolatile) {
                    break;
                }
                this = r4;
            }
            this = r4;
        }
    }

    public final boolean ᛲᲀᛳᛶ() {
        if (this.ᲁᲈᲁᛶ == 2) {
            return ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile((ᛴᛷᛴᛸ) this.ᛸᛳᛱᛷ, ᛴᛷᛴᛸ.ᛶᛲᲁᲀ) != null;
        }
        return false;
    }

    public final void ᛳᲈᲁᛲ(ᛶᛸᛶᛴ r11) {
        ᛶᛸᛶᛴ r9;
        ᛶᛴᛲᛵ r12;
        ᛶᛴᛲᛵ r4;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛶᛲᲁᲀ;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof ᛸᛶᛴᛴ) {
                while (true) {
                    Unsafe unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    ᛶᛴᛲᛵ r5 = this;
                    ᛶᛸᛶᛴ r8 = r11;
                    r12 = r5;
                    r9 = r8;
                    if (!unsafe3.compareAndSwapObject(r5, ᛶᛲᲁᲀ, objectVolatile, r8)) {
                        if (unsafe3.getObjectVolatile(r12, j) != objectVolatile) {
                            break;
                        }
                        this = r12;
                        r11 = r9;
                    } else {
                        return;
                    }
                }
            } else {
                r9 = r11;
                r12 = this;
                if ((objectVolatile instanceof ᛵᲁᛴᛱ) || (objectVolatile instanceof ᛱᲁᲇᛱ)) {
                    ᲁᛵᛵᛶ(r9, objectVolatile);
                    throw null;
                }
                if (objectVolatile instanceof ᲈᛸᛷᛶ) {
                    ᲈᛸᛷᛶ r1 = (ᲈᛸᛷᛶ) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(r1, ᲈᛸᛷᛶ.ᲈᛵᲇᛶ, 0, 1)) {
                        ᲁᛵᛵᛶ(r9, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof ᲀᛸᛴᛲ) {
                        Throwable th = r1.ᛶᛴᛵᲁ;
                        if (r9 instanceof ᛵᲁᛴᛱ) {
                            r12.ᲀᛵᛵᲁ((ᛵᲁᛴᛱ) r9, th);
                            return;
                        } else {
                            r12.ᲁᛱᲇᛳ((ᛱᲁᲇᛱ) r9, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof ᲇᛵᛱᛴ) {
                    ᲇᛵᛱᛴ r10 = (ᲇᛵᛱᛴ) objectVolatile;
                    if (r10.ᲈᛵᲇᛶ != null) {
                        ᲁᛵᛵᛶ(r9, objectVolatile);
                        throw null;
                    }
                    if (r9 instanceof ᛱᲁᲇᛱ) {
                        return;
                    }
                    ᛵᲁᛴᛱ r0 = (ᛵᲁᛴᛱ) r9;
                    Throwable th2 = r10.ᲇᛸᛵᛶ;
                    if (th2 != null) {
                        r12.ᲀᛵᛵᲁ(r0, th2);
                        return;
                    }
                    ᲇᛵᛱᛴ r13 = ᲇᛵᛱᛴ.ᛶᛴᛵᲁ(r10, r0, null, 29);
                    do {
                        unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        if (unsafe.compareAndSwapObject(r12, ᛶᛲᲁᲀ, objectVolatile, r13)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(r12, j) == objectVolatile);
                } else {
                    if (r9 instanceof ᛱᲁᲇᛱ) {
                        return;
                    }
                    ᲇᛵᛱᛴ r3 = new ᲇᛵᛱᛴ(objectVolatile, (ᛵᲁᛴᛱ) r9, (ᛱᲀᛶᲁ) null, (CancellationException) null, 28);
                    while (true) {
                        ᲇᛵᛱᛴ r14 = r3;
                        Unsafe unsafe4 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        r4 = r12;
                        boolean zCompareAndSwapObject = unsafe4.compareAndSwapObject(r4, ᛶᛲᲁᲀ, objectVolatile, r14);
                        r3 = r14;
                        if (zCompareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(r4, j) != objectVolatile) {
                            break;
                        } else {
                            r12 = r4;
                        }
                    }
                }
                this = r4;
                r11 = r9;
            }
            r4 = r12;
            this = r4;
            r11 = r9;
        }
    }

    @Override // yyds.ᛸᛴᛴᛵ
    public final Object ᛴᛱᛲᛵ(Object obj) {
        return obj instanceof ᲇᛵᛱᛴ ? ((ᲇᛵᛱᛴ) obj).ᛶᛴᛵᲁ : obj;
    }

    public final void ᛵᛷᛶ(int i) {
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛷᲈᛸᲀ;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Already resumed");
                    return;
                }
                boolean z = i == 4;
                ᛲᛲᛷ r3 = this.ᛸᛳᛱᛷ;
                if (!z && (r3 instanceof ᛴᛷᛴᛸ)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.ᲁᲈᲁᛶ;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        ᛴᛷᛴᛸ r7 = (ᛴᛷᛴᛸ) r3;
                        ᛴᛶᛲᛳ r0 = r7.ᛸᛳᛱᛷ;
                        ᲁᲇᛷᛱ r8 = r7.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ();
                        if (r0.ᲇᛵᲀᛷ(r8)) {
                            r0.ᛱᛸᛷᛸ(r8, this);
                            return;
                        }
                        ᛵᛵᛱᲁ r9 = ᛶᛳᲇᲁ.ᛶᛴᛵᲁ();
                        if (r9.ᛲᛲᛸᲈ >= 4294967296L) {
                            r9.ᛵᛸᛵᛴ(this);
                            return;
                        }
                        r9.ᲇᛱᲈᛵ(true);
                        try {
                            ᛷᛵᛷᛳ.ᛵᲇᛴᲇ(this, r3, true);
                            do {
                            } while (r9.ᛴᛸᲁᛷ());
                        } catch (Throwable th) {
                            try {
                                this.ᲁᲈᲁᛶ(th);
                            } finally {
                                r9.ᛶᲈᛸ(true);
                            }
                        }
                        return;
                    }
                }
                ᛷᛵᛷᛳ.ᛵᲇᛴᲇ(this, r3, z);
                return;
            }
            ᛶᛴᛲᛵ r1 = this;
            if (unsafe.compareAndSwapInt(r1, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            } else {
                this = r1;
            }
        }
    }

    public final ᛸᛲᲈᛴ ᛵᛸᛵᛴ(Object obj, ᛱᲀᛶᲁ r12) {
        ᛶᛴᛲᛵ r5;
        ᛸᛲᲈᛴ r0 = ᛱᛵᲀᛸ.ᛶᛴᛵᲁ;
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛶᛲᲁᲀ;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof ᛶᛸᛶᛴ)) {
                return null;
            }
            Object obj2 = ᛶᲈᛸ((ᛶᛸᛶᛴ) objectVolatile, obj, this.ᲁᲈᲁᛶ, r12);
            while (true) {
                Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                r5 = this;
                if (unsafe2.compareAndSwapObject(r5, ᛶᛲᲁᲀ, objectVolatile, obj2)) {
                    if (!r5.ᛲᲀᛳᛶ()) {
                        r5.ᲇᲈᛱᛵ();
                    }
                    return r0;
                }
                if (unsafe2.getObjectVolatile(r5, j) != objectVolatile) {
                    break;
                }
                this = r5;
            }
            this = r5;
        }
    }

    @Override // yyds.ᲀᲀᲈᛶ
    public final void ᛵᲇᛴᲇ(Object obj) {
        ᛵᛷᛶ(this.ᲁᲈᲁᛶ);
    }

    public final ᛳᛸᲈᛴ ᛶᛱᛳᛸ() {
        ᛵᛳᛵᛶ r0 = (ᛵᛳᛵᛶ) this.ᲀᛵᛵᲁ.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
        if (r0 == null) {
            return null;
        }
        ᛳᛸᲈᛴ r8 = ᛳᛲᛵᲁ.ᲇᲈᛱᛵ(r0, true, new ᲇᛸᛶᲁ(this));
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᲁᲈᛳᛸ;
            ᛶᛴᛲᛵ r4 = this;
            if (unsafe.compareAndSwapObject(r4, j, (Object) null, r8) || unsafe.getObjectVolatile(r4, j) != null) {
                break;
            }
            this = r4;
        }
        return r8;
    }

    @Override // yyds.ᲀᲀᲈᛶ
    public final void ᛶᛲᲁᲀ(Object obj, ᛱᲀᛶᲁ r3) {
        ᲇᛵᲀᛷ(obj, this.ᲁᲈᲁᛶ, r3);
    }

    @Override // yyds.ᛲᛲᛷ
    public final ᲁᲇᛷᛱ ᛶᛴᛵᲁ() {
        return this.ᲀᛵᛵᲁ;
    }

    @Override // yyds.ᛲᛲᛷ
    public final void ᛷᲈᛸᲀ(Object obj) {
        Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th != null) {
            obj = new ᲈᛸᛷᛶ(th, false);
        }
        ᲇᛵᲀᛷ(obj, this.ᲁᲈᲁᛶ, null);
    }

    @Override // yyds.ᛸᛴᛴᛵ
    public final ᛲᛲᛷ ᛸᛲᛵᲁ() {
        return this.ᛸᛳᛱᛷ;
    }

    @Override // yyds.ᛸᛴᛴᛵ
    public final Object ᛸᛳᛱᛷ() {
        return ᛸᛴᲈᛳ();
    }

    public Throwable ᛸᛳᛶᲁ(ᛵᛳᛵᛶ r1) {
        return r1.ᛵᛷᛶ();
    }

    public final Object ᛸᛴᲈᛳ() {
        return ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᛶᛲᲁᲀ);
    }

    public final void ᲀᛵᛵᲁ(ᛵᲁᛴᛱ r3, Throwable th) {
        try {
            r3.ᛶᛴᛵᲁ(th);
        } catch (Throwable th2) {
            ᛲᲈᛴᛵ.ᲁᲈᲁᛶ(new ᲀᛸᛳᲀ("Exception in invokeOnCancellation handler for " + this, th2), this.ᲀᛵᛵᲁ);
        }
    }

    public final void ᲀᲈᛳᲁ(ᛴᛶᛲᛳ r4) {
        ᛲᛲᛷ r0 = this.ᛸᛳᛱᛷ;
        ᛴᛷᛴᛸ r1 = r0 instanceof ᛴᛷᛴᛸ ? (ᛴᛷᛴᛸ) r0 : null;
        ᲇᛵᲀᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ, (r1 != null ? r1.ᛸᛳᛱᛷ : null) == r4 ? 4 : this.ᲁᲈᲁᛶ, null);
    }

    public final void ᲁᛱᲇᛳ(ᛱᲁᲇᛱ r4, Throwable th) {
        ᲁᲇᛷᛱ r5 = this.ᲀᛵᛵᲁ;
        int intVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(this, ᛷᲈᛸᲀ) & 536870911;
        if (intVolatile == 536870911) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            r4.ᲁᲈᲁᛶ(intVolatile, r5);
        } catch (Throwable th2) {
            ᛲᲈᛴᛵ.ᲁᲈᲁᛶ(new ᲀᛸᛳᲀ("Exception in invokeOnCancellation handler for " + this, th2), r5);
        }
    }

    public final Object ᲁᛵᲀᛵ() {
        ᛵᛳᛵᛶ r1;
        boolean z = ᛲᲀᛳᛶ();
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛷᲈᛸᲀ;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Already suspended");
                    return null;
                }
                if (z) {
                    this.ᛱᛸᛷᛸ();
                }
                Object obj = this.ᛸᛴᲈᛳ();
                if (obj instanceof ᲈᛸᛷᛶ) {
                    throw ((ᲈᛸᛷᛶ) obj).ᛶᛴᛵᲁ;
                }
                int i2 = this.ᲁᲈᲁᛶ;
                if ((i2 != 1 && i2 != 2) || (r1 = (ᛵᛳᛵᛶ) this.ᲀᛵᛵᲁ.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ)) == null || r1.ᲈᛵᲇᛶ()) {
                    return this.ᛴᛱᛲᛵ(obj);
                }
                CancellationException cancellationException = r1.ᛵᛷᛶ();
                this.ᲇᛲᛲᛳ(cancellationException);
                throw cancellationException;
            }
            ᛶᛴᛲᛵ r2 = this;
            if (unsafe.compareAndSwapInt(r2, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((ᛳᛸᲈᛴ) unsafe.getObjectVolatile(r2, ᲁᲈᛳᛸ)) == null) {
                    r2.ᛶᛱᛳᛸ();
                }
                if (z) {
                    r2.ᛱᛸᛷᛸ();
                }
                return ᛱᲇᛶ.ᛴᛱᛲᛵ;
            }
            this = r2;
        }
    }

    public final void ᲁᲈᛳᛸ(ᛱᲀᛶᲁ r3, Throwable th, Object obj) {
        ᲁᲇᛷᛱ r0 = this.ᲀᛵᛵᲁ;
        try {
            r3.ᲇᛸᛵᛶ(th, obj, r0);
        } catch (Throwable th2) {
            ᛲᲈᛴᛵ.ᲁᲈᲁᛶ(new ᲀᛸᛳᲀ("Exception in resume onCancellation handler for " + this, th2), r0);
        }
    }

    @Override // yyds.ᛸᛴᛴᛵ
    public final void ᲇᛲᛲᛳ(CancellationException cancellationException) {
        CancellationException cancellationException2;
        ᛶᛴᛲᛵ r4;
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛶᛲᲁᲀ;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof ᛶᛸᛶᛴ) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Not completed");
                return;
            }
            if (objectVolatile instanceof ᲈᛸᛷᛶ) {
                return;
            }
            if (objectVolatile instanceof ᲇᛵᛱᛴ) {
                ᲇᛵᛱᛴ r0 = (ᲇᛵᛱᛴ) objectVolatile;
                if (r0.ᲇᛸᛵᛶ != null) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Must be called at most once");
                    return;
                }
                ᲇᛵᛱᛴ r8 = ᲇᛵᛱᛴ.ᛶᛴᛵᲁ(r0, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    ᛶᛴᛲᛵ r5 = this;
                    if (unsafe2.compareAndSwapObject(r5, ᛶᛲᲁᲀ, objectVolatile, r8)) {
                        ᛵᲁᛴᛱ r10 = r0.ᲈᛵᲇᛶ;
                        if (r10 != null) {
                            r5.ᲀᛵᛵᲁ(r10, cancellationException);
                        }
                        ᛱᲀᛶᲁ r11 = r0.ᲇᛲᛲᛳ;
                        if (r11 != null) {
                            r5.ᲁᲈᛳᛸ(r11, cancellationException, r0.ᛶᛴᛵᲁ);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(r5, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        r4 = r5;
                        break;
                    }
                    this = r5;
                }
            } else {
                ᛶᛴᛲᛵ r9 = this;
                CancellationException cancellationException3 = cancellationException;
                ᲇᛵᛱᛴ r3 = new ᲇᛵᛱᛴ(objectVolatile, (ᛵᲁᛴᛱ) null, (ᛱᲀᛶᲁ) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    ᲇᛵᛱᛴ r12 = r3;
                    Unsafe unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    r4 = r9;
                    boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(r4, ᛶᛲᲁᲀ, objectVolatile, r12);
                    r3 = r12;
                    if (zCompareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(r4, j) != objectVolatile) {
                        break;
                    } else {
                        r9 = r4;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = r4;
        }
    }

    public final void ᲇᛵᲀᛷ(Object obj, int i, ᛱᲀᛶᲁ r12) {
        ᛶᛴᛲᛵ r4;
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛶᛲᲁᲀ;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof ᛶᛸᛶᛴ)) {
                ᛶᛴᛲᛵ r6 = this;
                if (objectVolatile instanceof ᲀᛸᛴᛲ) {
                    ᲀᛸᛴᛲ r1 = (ᲀᛸᛴᛲ) objectVolatile;
                    if (unsafe.compareAndSwapInt(r1, ᲀᛸᛴᛲ.ᲇᛲᛲᛳ, 0, 1)) {
                        if (r12 != null) {
                            r6.ᲁᲈᛳᛸ(r12, r1.ᛶᛴᛵᲁ, obj);
                            return;
                        }
                        return;
                    }
                }
                ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object obj2 = ᛶᲈᛸ((ᛶᛸᛶᛴ) objectVolatile, obj, i, r12);
            while (true) {
                Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                r4 = this;
                if (unsafe2.compareAndSwapObject(r4, ᛶᛲᲁᲀ, objectVolatile, obj2)) {
                    if (!r4.ᛲᲀᛳᛶ()) {
                        r4.ᲇᲈᛱᛵ();
                    }
                    r4.ᛵᛷᛶ(i);
                    return;
                } else if (unsafe2.getObjectVolatile(r4, j) != objectVolatile) {
                    break;
                } else {
                    this = r4;
                }
            }
            this = r4;
        }
    }

    @Override // yyds.ᛸᛴᛴᛵ
    public final Throwable ᲇᛸᛵᛶ(Object obj) {
        Throwable th = super.ᲇᛸᛵᛶ(obj);
        if (th != null) {
            return th;
        }
        return null;
    }

    public String ᲇᲀᛴᛸ() {
        return "CancellableContinuation";
    }

    public final void ᲇᲈᛱᛵ() {
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        long j = ᲁᲈᛳᛸ;
        ᛳᛸᲈᛴ r3 = (ᛳᛸᲈᛴ) unsafe.getObjectVolatile(this, j);
        if (r3 == null) {
            return;
        }
        r3.ᛶᛴᛵᲁ();
        unsafe.putObjectVolatile(this, j, ᛶᛳᛴᲁ.ᛴᛱᛲᛵ);
    }

    public final void ᲇᲈᛷᲈ(ᲀᛸᲁᛱ r3) {
        ᛳᲈᲁᛲ(new ᛴᛱᛳ(r3, (byte) 1));
    }

    public final void ᲈᛴᛱᲇ() {
        ᛳᛸᲈᛴ r0 = ᛶᛱᛳᛸ();
        if (r0 == null || (ᛸᛴᲈᛳ() instanceof ᛶᛸᛶᛴ)) {
            return;
        }
        r0.ᛶᛴᛵᲁ();
        ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.putObjectVolatile(this, ᲁᲈᛳᛸ, ᛶᛳᛴᲁ.ᛴᛱᛲᛵ);
    }

    @Override // yyds.ᲁᛳᛵᛶ
    public final void ᲈᛵᲇᛶ(ᛱᲁᲇᛱ r7, int i) {
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛷᲈᛸᲀ;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("invokeOnCancellation should be called at most once");
                return;
            }
            ᛶᛴᛲᛵ r1 = this;
            if (unsafe.compareAndSwapInt(r1, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                r1.ᛳᲈᲁᛲ(r7);
                return;
            }
            this = r1;
        }
    }

    @Override // yyds.ᲀᲀᲈᛶ
    public final ᛸᛲᲈᛴ ᲈᛶᛱᛳ(Object obj, ᛱᲀᛶᲁ r2) {
        return ᛵᛸᛵᛴ(obj, r2);
    }
}

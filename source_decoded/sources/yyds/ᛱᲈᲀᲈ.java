package yyds;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᲈᲀᲈ implements ᛵᛳᛵᛶ {
    public static final /* synthetic */ long ᛲᛲᛸᲈ;
    public static final /* synthetic */ long ᛴᛱᛲᛵ;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        ᛲᛲᛸᲈ = unsafe.objectFieldOffset(ᛱᲈᲀᲈ.class.getDeclaredField("_state$volatile"));
        ᛴᛱᛲᛵ = unsafe.objectFieldOffset(ᛱᲈᲀᲈ.class.getDeclaredField("_parentHandle$volatile"));
    }

    public ᛱᲈᲀᲈ(boolean z) {
        this._state$volatile = z ? ᛵᛳᲁᲈ.ᲁᲈᛳᛸ : ᛵᛳᲁᲈ.ᛷᲈᛸᲀ;
    }

    public static ᲁᛶᲁᲈ ᛳᛱᲈᛳ(ᛶᛷᛴᲈ r1) {
        while (r1.ᛷᲈᛸᲀ()) {
            r1 = r1.ᲀᛵᛵᲁ();
        }
        while (true) {
            r1 = r1.ᛸᛳᛱᛷ();
            if (!r1.ᛷᲈᛸᲀ()) {
                if (r1 instanceof ᲁᛶᲁᲈ) {
                    return (ᲁᛶᲁᲈ) r1;
                }
                if (r1 instanceof ᛱᛸᛶᛶ) {
                    return null;
                }
            }
        }
    }

    public static String ᲈᛴᛸᲀ(Object obj) {
        if (!(obj instanceof ᲁᲇᲇᛶ)) {
            if (obj instanceof ᛳᛱᛱᲈ) {
                return ((ᛳᛱᛱᲈ) obj).ᲈᛵᲇᛶ() ? "Active" : "New";
            }
            return obj instanceof ᲈᛸᛷᛶ ? "Cancelled" : "Completed";
        }
        ᲁᲇᲇᛶ r1 = (ᲁᲇᲇᛶ) obj;
        if (r1.ᲇᛸᛵᛶ()) {
            return "Cancelling";
        }
        return r1.ᛴᛱᛲᛵ() ? "Completing" : "Active";
    }

    @Override // yyds.ᲁᛴᲀᛳ
    public final ᛱᛶᛸᲀ getKey() {
        return ᛴᛶᛲᲀ.ᛲᛴᲁᛷ;
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final boolean start() {
        int i;
        do {
            i = ᛸᲁᲈᲀ(ᲇᛱᲈᛵ());
            if (i == 0) {
                return false;
            }
        } while (i != 1);
        return true;
    }

    public final String toString() {
        return (ᲀᛱᛶ() + '{' + ᲈᛴᛸᲀ(ᲇᛱᲈᛵ()) + '}') + '@' + ᛳᛲᛵᲁ.ᛷᲈᛸᲀ(this);
    }

    public boolean ᛱᛸᛷᛸ(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return ᲈᛴᛱᲇ(th) && ᛷᲀᛴᛱ();
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final ᲈᛵᛸᲈ ᛲᛴᲁᛷ(ᛱᲈᲀᲈ r7) {
        ᛱᲈᲀᲈ r1;
        ᲁᛶᲁᲈ r5 = new ᲁᛶᲁᲈ(r7);
        r5.ᛸᛳᛱᛷ = this;
        loop0: while (true) {
            Object obj = this.ᲇᛱᲈᛵ();
            if (obj instanceof ᲀᛱᛶᛸ) {
                ᲀᛱᛶᛸ r8 = (ᲀᛱᛶᛸ) obj;
                if (r8.ᛴᛱᛲᛵ) {
                    while (true) {
                        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        long j = ᛲᛲᛸᲈ;
                        r1 = this;
                        if (!unsafe.compareAndSwapObject(r1, j, obj, r5)) {
                            if (unsafe.getObjectVolatile(r1, j) != obj) {
                                break;
                            }
                            this = r1;
                        } else {
                            break loop0;
                        }
                    }
                } else {
                    r1 = this;
                    r1.ᛲᲁᛷᛶ(r8);
                }
                this = r1;
            } else {
                r1 = this;
                boolean z = obj instanceof ᛳᛱᛱᲈ;
                ᛶᛳᛴᲁ r9 = ᛶᛳᛴᲁ.ᛴᛱᛲᛵ;
                Throwable th = null;
                if (!z) {
                    Object obj2 = r1.ᲇᛱᲈᛵ();
                    ᲈᛸᛷᛶ r6 = obj2 instanceof ᲈᛸᛷᛶ ? (ᲈᛸᛷᛶ) obj2 : null;
                    r5.ᛶᛲᲁᲀ(r6 != null ? r6.ᛶᛴᛵᲁ : null);
                    return r9;
                }
                ᛱᛸᛶᛶ r10 = ((ᛳᛱᛱᲈ) obj).ᛸᛲᛵᲁ();
                if (r10 != null) {
                    if (r10.ᲇᛸᛵᛶ(r5, 7)) {
                        break;
                    }
                    boolean z2 = r10.ᲇᛸᛵᛶ(r5, 3);
                    Object obj3 = r1.ᲇᛱᲈᛵ();
                    if (obj3 instanceof ᲁᲇᲇᛶ) {
                        th = ((ᲁᲇᲇᛶ) obj3).ᲇᛲᛲᛳ();
                    } else {
                        ᲈᛸᛷᛶ r2 = obj3 instanceof ᲈᛸᛷᛶ ? (ᲈᛸᛷᛶ) obj3 : null;
                        if (r2 != null) {
                            th = r2.ᛶᛴᛵᲁ;
                        }
                    }
                    r5.ᛶᛲᲁᲀ(th);
                    if (z2) {
                        break;
                    }
                    return r9;
                }
                r1.ᲀᛷᛲᲈ((ᲈᛶᛱᲁ) obj);
                this = r1;
            }
        }
        return r5;
    }

    public final boolean ᛲᲀᛳᛶ(Throwable th) {
        if (ᛶᛱᛸᛲ()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        ᲈᛵᛸᲈ r4 = (ᲈᛵᛸᲈ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᛴᛱᛲᛵ);
        if (r4 == null || r4 == ᛶᛳᛴᲁ.ᛴᛱᛲᛵ) {
            return z;
        }
        return r4.ᲇᛲᛲᛳ(th) || z;
    }

    public final void ᛲᲁᛷᛶ(ᲀᛱᛶᛸ r9) {
        ᛱᛸᛶᛶ r0 = new ᛱᛸᛶᛶ();
        Object obj = r9.ᛴᛱᛲᛵ ? r0 : new ᛱᲁᛸᛳ(r0);
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛲᛲᛸᲈ;
            ᛱᲈᲀᲈ r3 = this;
            ᲀᛱᛶᛸ r6 = r9;
            if (unsafe.compareAndSwapObject(r3, j, r6, obj) || unsafe.getObjectVolatile(r3, j) != r6) {
                return;
            }
            this = r3;
            r9 = r6;
        }
    }

    public final ᛳᛸᲈᛴ ᛳᲁᲇ(boolean z, ᲈᛶᛱᲁ r8) {
        ᛱᲈᲀᲈ r1;
        ᲈᛶᛱᲁ r5;
        boolean z2;
        r8.ᛸᛳᛱᛷ = this;
        loop0: while (true) {
            Object obj = this.ᲇᛱᲈᛵ();
            if (!(obj instanceof ᲀᛱᛶᛸ)) {
                r1 = this;
                r5 = r8;
                boolean z3 = obj instanceof ᛳᛱᛱᲈ;
                ᛶᛳᛴᲁ r9 = ᛶᛳᛴᲁ.ᛴᛱᛲᛵ;
                if (z3) {
                    ᛳᛱᛱᲈ r6 = (ᛳᛱᛱᲈ) obj;
                    ᛱᛸᛶᛶ r2 = r6.ᛸᛲᛵᲁ();
                    if (r2 == null) {
                        r1.ᲀᛷᛲᲈ((ᲈᛶᛱᲁ) obj);
                    } else {
                        if (r5.ᲁᲈᛳᛸ()) {
                            ᲁᲇᲇᛶ r7 = r6 instanceof ᲁᲇᲇᛶ ? (ᲁᲇᲇᛶ) r6 : null;
                            Throwable th = r7 != null ? r7.ᲇᛲᛲᛳ() : null;
                            if (th == null) {
                                z2 = r2.ᲇᛸᛵᛶ(r5, 5);
                            } else if (z) {
                                r5.ᛶᛲᲁᲀ(th);
                                return r9;
                            }
                        } else {
                            z2 = r2.ᲇᛸᛵᛶ(r5, 1);
                        }
                        if (z2) {
                            break;
                        }
                    }
                    this = r1;
                    r8 = r5;
                } else if (z) {
                    Object obj2 = r1.ᲇᛱᲈᛵ();
                    ᲈᛸᛷᛶ r10 = obj2 instanceof ᲈᛸᛷᛶ ? (ᲈᛸᛷᛶ) obj2 : null;
                    r5.ᛶᛲᲁᲀ(r10 != null ? r10.ᛶᛴᛵᲁ : null);
                }
                return r9;
            }
            ᲀᛱᛶᛸ r0 = (ᲀᛱᛶᛸ) obj;
            if (r0.ᛴᛱᛲᛵ) {
                while (true) {
                    Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    long j = ᛲᛲᛸᲈ;
                    r1 = this;
                    r5 = r8;
                    if (!unsafe.compareAndSwapObject(r1, j, obj, r5)) {
                        if (unsafe.getObjectVolatile(r1, j) != obj) {
                            break;
                        }
                        this = r1;
                        r8 = r5;
                    } else {
                        break loop0;
                    }
                }
            } else {
                r1 = this;
                r5 = r8;
                r1.ᛲᲁᛷᛶ(r0);
            }
            this = r1;
            r8 = r5;
        }
        return r5;
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᛴᲀᛳ ᛳᲈᲁᛲ(ᛱᛶᛸᲀ r1) {
        return ᛷᛴᛱᲀ.ᲁᛱᲇᛳ(this, r1);
    }

    public final Object ᛴᛱᛲᛵ() {
        return ᛵᛸᛵᛴ();
    }

    public final void ᛴᛸᲁᛷ(ᛵᛳᛵᛶ r6) {
        long j = ᛴᛱᛲᛵ;
        ᛶᛳᛴᲁ r2 = ᛶᛳᛴᲁ.ᛴᛱᛲᛵ;
        if (r6 == null) {
            ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.putObjectVolatile(this, j, r2);
            return;
        }
        r6.start();
        ᲈᛵᛸᲈ r7 = r6.ᛲᛴᲁᛷ(this);
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        unsafe.putObjectVolatile(this, j, r7);
        if (ᲇᛱᲈᛵ() instanceof ᛳᛱᛱᲈ) {
            return;
        }
        r7.ᛶᛴᛵᲁ();
        unsafe.putObjectVolatile(this, j, r2);
    }

    public boolean ᛵᛱᛲᛴ() {
        return this instanceof ᛶᲈᲈᛴ;
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final CancellationException ᛵᛷᛶ() {
        CancellationException cancellationException;
        Object obj = ᲇᛱᲈᛵ();
        if (obj instanceof ᲁᲇᲇᛶ) {
            Throwable th = ((ᲁᲇᲇᛶ) obj).ᲇᛲᛲᛳ();
            if (th == null) {
                ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(this, "Job is still new or active: ");
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new ᲈᛷᛸᲈ(strConcat, th, this) : cancellationException;
        }
        if (obj instanceof ᛳᛱᛱᲈ) {
            ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(this, "Job is still new or active: ");
            return null;
        }
        if (!(obj instanceof ᲈᛸᛷᛶ)) {
            return new ᲈᛷᛸᲈ(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th2 = ((ᲈᛸᛷᛶ) obj).ᛶᛴᛵᲁ;
        cancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        return cancellationException == null ? new ᲈᛷᛸᲈ(ᲁᛵᛵᛶ(), th2, this) : cancellationException;
    }

    public final Object ᛵᛸᛵᛴ() throws Throwable {
        Object obj = ᲇᛱᲈᛵ();
        if (obj instanceof ᛳᛱᛱᲈ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This job has not completed yet");
            return null;
        }
        if (obj instanceof ᲈᛸᛷᛶ) {
            throw ((ᲈᛸᛷᛶ) obj).ᛶᛴᛵᲁ;
        }
        return ᛵᛳᲁᲈ.ᲇᲀᛴᛸ(obj);
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final Object ᛶᛱᛳᛸ(ᛲᛲᛷ r4) {
        Object obj;
        ᛲᛱᛴᲀ r2;
        do {
            obj = ᲇᛱᲈᛵ();
            boolean z = obj instanceof ᛳᛱᛱᲈ;
            r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            if (!z) {
                ᛳᛲᛵᲁ.ᛴᛱᛲᛵ(r4.ᛶᛴᛵᲁ());
                return r2;
            }
        } while (ᛸᲁᲈᲀ(obj) < 0);
        ᛶᛴᛲᛵ r0 = new ᛶᛴᛲᛵ(1, ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r4));
        r0.ᲈᛴᛱᲇ();
        r0.ᛳᲈᲁᛲ(new ᛴᛱᛳ(ᛳᛲᛵᲁ.ᲇᲈᛱᛵ(this, true, new ᲁᲈᛵᛷ(r0)), (byte) 2));
        Object obj2 = r0.ᲁᛵᲀᛵ();
        ᛱᲇᛶ r5 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (obj2 != r5) {
            obj2 = r2;
        }
        return obj2 == r5 ? obj2 : r2;
    }

    public boolean ᛶᛱᛸᛲ() {
        return this instanceof ᛲᲇᛱᛵ;
    }

    public final ᛱᛸᛶᛶ ᛶᛲᲈᲈ(ᛳᛱᛱᲈ r3) {
        ᛱᛸᛶᛶ r0 = r3.ᛸᛲᛵᲁ();
        if (r0 != null) {
            return r0;
        }
        if (r3 instanceof ᲀᛱᛶᛸ) {
            return new ᛱᛸᛶᛶ();
        }
        if (r3 instanceof ᲈᛶᛱᲁ) {
            ᲀᛷᛲᲈ((ᲈᛶᛱᲁ) r3);
            return null;
        }
        ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(r3, "State should have list: ");
        return null;
    }

    public void ᛶᛵ(ᲀᛸᛳᲀ r1) {
        throw r1;
    }

    public final Object ᛶᛷᛷᛶ(Object obj) {
        Object obj2;
        do {
            obj2 = ᛸᛲᛱᲀ(ᲇᛱᲈᛵ(), obj);
            if (obj2 == ᛵᛳᲁᲈ.ᛴᛱᛲᛵ) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                ᲈᛸᛷᛶ r4 = obj instanceof ᲈᛸᛷᛶ ? (ᲈᛸᛷᛶ) obj : null;
                throw new IllegalStateException(str, r4 != null ? r4.ᛶᛴᛵᲁ : null);
            }
        } while (obj2 == ᛵᛳᲁᲈ.ᲁᲈᲁᛶ);
        return obj2;
    }

    public final Object ᛶᲈᛸ(ᲁᲇᲇᛶ r9, Object obj) throws Throwable {
        Throwable th;
        ᛱᲈᲀᲈ r3;
        ᲁᲇᲇᛶ r6;
        ᲈᛸᛷᛶ r0 = obj instanceof ᲈᛸᛷᛶ ? (ᲈᛸᛷᛶ) obj : null;
        Throwable th2 = r0 != null ? r0.ᛶᛴᛵᲁ : null;
        synchronized (r9) {
            try {
                r9.ᲇᛸᛵᛶ();
                ArrayList<Throwable> arrayList = r9.ᛲᛲᛸᲈ(th2);
                Throwable th3 = ᲁᛱᲀᲈ(r9, arrayList);
                if (th3 != null) {
                    try {
                        if (arrayList.size() > 1) {
                            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayList.size()));
                            for (Throwable th4 : arrayList) {
                                if (th4 != th3 && th4 != th3 && !(th4 instanceof CancellationException) && setNewSetFromMap.add(th4)) {
                                    ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(th3, th4);
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        throw th;
                    }
                }
                if (th3 != null && th3 != th2) {
                    obj = new ᲈᛸᛷᛶ(th3, false);
                }
                if (th3 != null && (ᛲᲀᛳᛶ(th3) || ᲁᛳᛵᲀ(th3))) {
                    ᲈᛸᛷᛶ r2 = (ᲈᛸᛷᛶ) obj;
                    r2.getClass();
                    ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.compareAndSwapInt(r2, ᲈᛸᛷᛶ.ᲈᛵᲇᛶ, 0, 1);
                }
                ᲇᛳᛸᛱ(obj);
                Object obj2 = obj instanceof ᛳᛱᛱᲈ ? new ᲀᛲᛵᛸ((ᛳᛱᛱᲈ) obj) : obj;
                while (true) {
                    Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    long j = ᛲᛲᛸᲈ;
                    r3 = this;
                    r6 = r9;
                    if (unsafe.compareAndSwapObject(r3, j, r6, obj2) || unsafe.getObjectVolatile(r3, j) != r6) {
                        break;
                    }
                    this = r3;
                    r9 = r6;
                }
                r3.ᲇᛵᲀᛷ(r6, obj);
                return obj;
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    public boolean ᛷᲀᛴᛱ() {
        return true;
    }

    public final void ᛷᲀᛸᛶ(ᛱᛸᛶᛶ r6, Throwable th) {
        r6.ᲇᛸᛵᛶ(new ᛸᛵᛴᲁ(4), 4);
        ᲀᛸᛳᲀ r1 = null;
        for (ᛶᛷᛴᲈ r0 = (ᛶᛷᛴᲈ) r6.ᲁᲈᲁᛶ(); !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0, r6); r0 = r0.ᛸᛳᛱᛷ()) {
            if ((r0 instanceof ᲈᛶᛱᲁ) && ((ᲈᛶᛱᲁ) r0).ᲁᲈᛳᛸ()) {
                try {
                    ((ᲈᛶᛱᲁ) r0).ᛶᛲᲁᲀ(th);
                } catch (Throwable th2) {
                    if (r1 != null) {
                        ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(r1, th2);
                    } else {
                        r1 = new ᲀᛸᛳᲀ("Exception in completion handler " + r0 + " for " + this, th2);
                    }
                }
            }
        }
        if (r1 != null) {
            ᛶᛵ(r1);
        }
        ᛲᲀᛳᛶ(th);
    }

    public void ᛷᲇᛲᛷ() {
    }

    public final Object ᛸᛲᛱᲀ(Object obj, Object obj2) {
        if (!(obj instanceof ᛳᛱᛱᲈ)) {
            return ᛵᛳᲁᲈ.ᛴᛱᛲᛵ;
        }
        if ((!(obj instanceof ᲀᛱᛶᛸ) && !(obj instanceof ᲈᛶᛱᲁ)) || (obj instanceof ᲁᛶᲁᲈ) || (obj2 instanceof ᲈᛸᛷᛶ)) {
            ᛱᲈᲀᲈ r2 = this;
            ᛳᛱᛱᲈ r11 = (ᛳᛱᛱᲈ) obj;
            ᛱᛸᛶᛶ r13 = r2.ᛶᛲᲈᲈ(r11);
            if (r13 == null) {
                return ᛵᛳᲁᲈ.ᲁᲈᲁᛶ;
            }
            ᲁᲇᲇᛶ r14 = r11 instanceof ᲁᲇᲇᛶ ? (ᲁᲇᲇᛶ) r11 : null;
            if (r14 == null) {
                r14 = new ᲁᲇᲇᛶ(r13, null);
            }
            ᲁᲇᲇᛶ r12 = r14;
            synchronized (r12) {
                if (r12.ᛴᛱᛲᛵ()) {
                    return ᛵᛳᲁᲈ.ᛴᛱᛲᛵ;
                }
                ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.putIntVolatile(r12, ᲁᲇᲇᛶ.ᲁᲈᲁᛶ, 1);
                if (r12 != r11) {
                    while (true) {
                        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        long j = ᛲᛲᛸᲈ;
                        ᛱᲈᲀᲈ r8 = r2;
                        r2 = r8;
                        if (unsafe.compareAndSwapObject(r8, j, r11, r12)) {
                            break;
                        }
                        if (unsafe.getObjectVolatile(r2, j) != r11) {
                            return ᛵᛳᲁᲈ.ᲁᲈᲁᛶ;
                        }
                    }
                }
                boolean z = r12.ᲇᛸᛵᛶ();
                ᲈᛸᛷᛶ r1 = obj2 instanceof ᲈᛸᛷᛶ ? (ᲈᛸᛷᛶ) obj2 : null;
                if (r1 != null) {
                    r12.ᛶᛴᛵᲁ(r1.ᛶᛴᛵᲁ);
                }
                Throwable th = z ? null : r12.ᲇᛲᛲᛳ();
                if (th != null) {
                    r2.ᛷᲀᛸᛶ(r13, th);
                }
                ᲁᛶᲁᲈ r15 = ᛳᛱᲈᛳ(r13);
                if (r15 != null && r2.ᛸᲀᲇᛲ(r12, r15, obj2)) {
                    return ᛵᛳᲁᲈ.ᛲᛲᛸᲈ;
                }
                r13.ᲇᛸᛵᛶ(new ᛸᛵᛴᲁ(2), 2);
                ᲁᛶᲁᲈ r16 = ᛳᛱᲈᛳ(r13);
                return (r16 == null || !r2.ᛸᲀᲇᛲ(r12, r16, obj2)) ? r2.ᛶᲈᛸ(r12, obj2) : ᛵᛳᲁᲈ.ᛲᛲᛸᲈ;
            }
        }
        ᛳᛱᛱᲈ r5 = (ᛳᛱᛱᲈ) obj;
        Object obj3 = obj2 instanceof ᛳᛱᛱᲈ ? new ᲀᛲᛵᛸ((ᛳᛱᛱᲈ) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j2 = ᛲᛲᛸᲈ;
            ᛱᲈᲀᲈ r3 = this;
            if (unsafe2.compareAndSwapObject(r3, j2, r5, obj3)) {
                r3.ᲇᛳᛸᛱ(obj2);
                r3.ᲇᛵᲀᛷ(r5, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(r3, j2) != r5) {
                return ᛵᛳᲁᲈ.ᲁᲈᲁᛶ;
            }
            this = r3;
        }
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final ᛳᛸᲈᛴ ᛸᛲᛵᲁ(boolean z, boolean z2, ᛶᛲᲈᲈ r3) {
        return ᛳᲁᲇ(z2, z ? new ᛵᛸᛲᛳ(r3) : new ᛱᛸᛳᛶ(r3));
    }

    public final boolean ᛸᛲᲁᲀ(Object obj) {
        Object obj2;
        do {
            obj2 = ᛸᛲᛱᲀ(ᲇᛱᲈᛵ(), obj);
            if (obj2 == ᛵᛳᲁᲈ.ᛴᛱᛲᛵ) {
                return false;
            }
            if (obj2 == ᛵᛳᲁᲈ.ᛲᛲᛸᲈ) {
                return true;
            }
        } while (obj2 == ᛵᛳᲁᲈ.ᲁᲈᲁᛶ);
        ᲁᛵᲀᛵ(obj2);
        return true;
    }

    public void ᛸᛴᲈᛳ(Object obj) {
        ᲁᛵᲀᛵ(obj);
    }

    public final boolean ᛸᲀᲇᛲ(ᲁᲇᲇᛶ r4, ᲁᛶᲁᲈ r5, Object obj) {
        while (ᛳᛲᛵᲁ.ᲇᲈᛱᛵ(r5.ᲀᛵᛵᲁ, false, new ᛷᲀᛵᛷ(this, r4, r5, obj)) == ᛶᛳᛴᲁ.ᛴᛱᛲᛵ) {
            r5 = ᛳᛱᲈᛳ(r5);
            if (r5 == null) {
                return false;
            }
        }
        return true;
    }

    public final int ᛸᲁᲈᲀ(Object obj) {
        Unsafe unsafe;
        Unsafe unsafe2;
        boolean z = obj instanceof ᲀᛱᛶᛸ;
        long j = ᛲᛲᛸᲈ;
        if (z) {
            if (((ᲀᛱᛶᛸ) obj).ᛴᛱᛲᛵ) {
                return 0;
            }
            ᲀᛱᛶᛸ r5 = ᛵᛳᲁᲈ.ᲁᲈᛳᛸ;
            do {
                unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                if (unsafe2.compareAndSwapObject(this, ᛲᛲᛸᲈ, obj, r5)) {
                    ᛷᲇᛲᛷ();
                    return 1;
                }
            } while (unsafe2.getObjectVolatile(this, j) == obj);
            return -1;
        }
        if (!(obj instanceof ᛱᲁᛸᛳ)) {
            return 0;
        }
        ᛱᛸᛶᛶ r6 = ((ᛱᲁᛸᛳ) obj).ᛴᛱᛲᛵ;
        do {
            unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            if (unsafe.compareAndSwapObject(this, ᛲᛲᛸᲈ, obj, r6)) {
                ᛷᲇᛲᛷ();
                return 1;
            }
        } while (unsafe.getObjectVolatile(this, j) == obj);
        return -1;
    }

    public String ᲀᛱᛶ() {
        return getClass().getSimpleName();
    }

    public final void ᲀᛷᛲᲈ(ᲈᛶᛱᲁ r15) {
        ᲈᛶᛱᲁ r1;
        ᛱᲈᲀᲈ r9;
        ᛱᛸᛶᛶ r5 = new ᛱᛸᛶᛶ();
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        unsafe.putObjectVolatile(r5, ᛶᛷᛴᲈ.ᛲᛲᛸᲈ, r15);
        long j = ᛶᛷᛴᲈ.ᛴᛱᛲᛵ;
        unsafe.putObjectVolatile(r5, j, r15);
        loop0: while (true) {
            if (r15.ᲁᲈᲁᛶ() != r15) {
                r1 = r15;
                break;
            }
            while (true) {
                Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                r1 = r15;
                if (unsafe2.compareAndSwapObject(r1, ᛶᛷᛴᲈ.ᛴᛱᛲᛵ, r15, r5)) {
                    r5.ᛲᛲᛸᲈ(r1);
                    break loop0;
                }
                r9 = this;
                r15 = r1;
                if (unsafe2.getObjectVolatile(r1, j) != r1) {
                    break;
                } else {
                    this = r9;
                }
            }
            this = r9;
        }
        ᛶᛷᛴᲈ r13 = r1.ᛸᛳᛱᛷ();
        while (true) {
            Unsafe unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j2 = ᛲᛲᛸᲈ;
            ᛱᲈᲀᲈ r10 = this;
            if (unsafe3.compareAndSwapObject(r10, j2, r1, r13) || unsafe3.getObjectVolatile(r10, j2) != r1) {
                return;
            } else {
                this = r10;
            }
        }
    }

    public final Throwable ᲀᲈᛳᲁ(Object obj) {
        Throwable th;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th2 = (Throwable) obj;
            return th2 == null ? new ᲈᛷᛸᲈ(ᲁᛵᛵᛶ(), null, this) : th2;
        }
        ᛱᲈᲀᲈ r4 = (ᛱᲈᲀᲈ) obj;
        Object obj2 = r4.ᲇᛱᲈᛵ();
        if (obj2 instanceof ᲁᲇᲇᛶ) {
            th = ((ᲁᲇᲇᛶ) obj2).ᲇᛲᛲᛳ();
        } else if (obj2 instanceof ᲈᛸᛷᛶ) {
            th = ((ᲈᛸᛷᛶ) obj2).ᛶᛴᛵᲁ;
        } else {
            if (obj2 instanceof ᛳᛱᛱᲈ) {
                ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(obj2, "Cannot be cancelling child in this state: ");
                return null;
            }
            th = null;
        }
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new ᲈᛷᛸᲈ("Parent job is ".concat(ᲈᛴᛸᲀ(obj2)), th, r4) : cancellationException;
    }

    public final Throwable ᲁᛱᲀᲈ(ᲁᲇᲇᛶ r3, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (r3.ᲇᛸᛵᛶ()) {
                return new ᲈᛷᛸᲈ(ᲁᛵᛵᛶ(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof ᛲᛲᛸᛱ) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof ᛲᛲᛸᛱ)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲁᛱᲇᛳ(ᛱᛶᛸᲀ r1) {
        return ᛷᛴᛱᲀ.ᲇᲈᛷᲈ(this, r1);
    }

    public boolean ᲁᛳᛵᲀ(Throwable th) {
        return false;
    }

    public String ᲁᛵᛵᛶ() {
        return "Job was cancelled";
    }

    public void ᲁᛵᲀᛵ(Object obj) {
    }

    public final Object ᲇᛱᲈᛵ() {
        return ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᛲᛲᛸᲈ);
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public void ᲇᛲᛲᛳ(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new ᲈᛷᛸᲈ(ᲁᛵᛵᛶ(), null, this);
        }
        ᲇᲈᛷᲈ(cancellationException);
    }

    public void ᲇᛳᛸᛱ(Object obj) {
    }

    public final void ᲇᛵᲀᛷ(ᛳᛱᛱᲈ r7, Object obj) {
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        long j = ᛴᛱᛲᛵ;
        ᲈᛵᛸᲈ r3 = (ᲈᛵᛸᲈ) unsafe.getObjectVolatile(this, j);
        if (r3 != null) {
            r3.ᛶᛴᛵᲁ();
            unsafe.putObjectVolatile(this, j, ᛶᛳᛴᲁ.ᛴᛱᛲᛵ);
        }
        ᲀᛸᛳᲀ r1 = null;
        ᲈᛸᛷᛶ r8 = obj instanceof ᲈᛸᛷᛶ ? (ᲈᛸᛷᛶ) obj : null;
        Throwable th = r8 != null ? r8.ᛶᛴᛵᲁ : null;
        if (r7 instanceof ᲈᛶᛱᲁ) {
            try {
                ((ᲈᛶᛱᲁ) r7).ᛶᛲᲁᲀ(th);
                return;
            } catch (Throwable th2) {
                ᛶᛵ(new ᲀᛸᛳᲀ("Exception in completion handler " + r7 + " for " + this, th2));
                return;
            }
        }
        ᛱᛸᛶᛶ r9 = r7.ᛸᛲᛵᲁ();
        if (r9 != null) {
            r9.ᲇᛸᛵᛶ(new ᛸᛵᛴᲁ(1), 1);
            for (ᛶᛷᛴᲈ r0 = (ᛶᛷᛴᲈ) r9.ᲁᲈᲁᛶ(); !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0, r9); r0 = r0.ᛸᛳᛱᛷ()) {
                if (r0 instanceof ᲈᛶᛱᲁ) {
                    try {
                        ((ᲈᛶᛱᲁ) r0).ᛶᛲᲁᲀ(th);
                    } catch (Throwable th3) {
                        if (r1 != null) {
                            ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(r1, th3);
                        } else {
                            r1 = new ᲀᛸᛳᲀ("Exception in completion handler " + r0 + " for " + this, th3);
                        }
                    }
                }
            }
            if (r1 != null) {
                ᛶᛵ(r1);
            }
        }
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final Object ᲇᛸᛵᛶ(Object obj, ᛶᲀᲇᲁ r2) {
        return r2.ᛴᛱᛲᛵ(obj, this);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲇᲀᛴᛸ(ᲁᲇᛷᛱ r1) {
        return ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(this, r1);
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final ᛳᛸᲈᛴ ᲇᲈᛱᛵ(ᲀᛸᲁᛱ r2) {
        return ᛳᲁᲇ(true, new ᛱᛸᛳᛶ(r2));
    }

    public void ᲇᲈᛷᲈ(CancellationException cancellationException) {
        ᲈᛴᛱᲇ(cancellationException);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[PHI: r0
  0x0037: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0055 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #0 {, blocks: (B:22:0x0046, B:24:0x0055, B:27:0x005c, B:33:0x0073, B:31:0x0069, B:32:0x006d), top: B:80:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005c A[Catch: all -> 0x008a, TRY_ENTER, TryCatch #0 {, blocks: (B:22:0x0046, B:24:0x0055, B:27:0x005c, B:33:0x0073, B:31:0x0069, B:32:0x006d), top: B:80:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0069 A[Catch: all -> 0x008a, TryCatch #0 {, blocks: (B:22:0x0046, B:24:0x0055, B:27:0x005c, B:33:0x0073, B:31:0x0069, B:32:0x006d), top: B:80:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6 A[LOOP:2: B:54:0x00ae->B:60:0x00c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:80:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00da A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x003b, please report this as an issue */
    public final boolean ᲈᛴᛱᲇ(Object obj) {
        ᛱᲈᲀᲈ r6;
        Throwable th;
        Object obj2;
        Throwable th2;
        ᛸᛲᲈᛴ r13;
        Object obj3;
        ᛳᛱᛱᲈ r9;
        ᛱᛸᛶᛶ r11;
        ᲁᲇᲇᛶ r10;
        Unsafe unsafe;
        long j;
        Object obj4 = ᛵᛳᲁᲈ.ᛴᛱᛲᛵ;
        if (ᛵᛱᛲᛴ()) {
            do {
                Object obj5 = ᲇᛱᲈᛵ();
                if (!(obj5 instanceof ᛳᛱᛱᲈ) || ((obj5 instanceof ᲁᲇᲇᛶ) && ((ᲁᲇᲇᛶ) obj5).ᛴᛱᛲᛵ())) {
                    obj4 = ᛵᛳᲁᲈ.ᛴᛱᛲᛵ;
                    break;
                }
                obj4 = ᛸᛲᛱᲀ(obj5, new ᲈᛸᛷᛶ(ᲀᲈᛳᲁ(obj), false));
            } while (obj4 == ᛵᛳᲁᲈ.ᲁᲈᲁᛶ);
            if (obj4 != ᛵᛳᲁᲈ.ᛲᛲᛸᲈ) {
                if (obj4 == ᛵᛳᲁᲈ.ᛴᛱᛲᛵ) {
                    th = null;
                    loop1: while (true) {
                        obj2 = this.ᲇᛱᲈᛵ();
                        if (obj2 instanceof ᲁᲇᲇᛶ) {
                            if (obj2 instanceof ᛳᛱᛱᲈ) {
                                if (th == null) {
                                    th = this.ᲀᲈᛳᲁ(obj);
                                }
                                r9 = (ᛳᛱᛱᲈ) obj2;
                                if (r9.ᲈᛵᲇᛶ()) {
                                    r11 = this.ᛶᛲᲈᲈ(r9);
                                    if (r11 == null) {
                                        r6 = this;
                                    } else {
                                        r10 = new ᲁᲇᲇᛶ(r11, th);
                                        while (true) {
                                            unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                                            j = ᛲᛲᛸᲈ;
                                            r6 = this;
                                            if (unsafe.compareAndSwapObject(r6, j, r9, r10)) {
                                                r6.ᛷᲀᛸᛶ(r11, th);
                                                obj3 = ᛵᛳᲁᲈ.ᛴᛱᛲᛵ;
                                            } else if (unsafe.getObjectVolatile(r6, j) == r9) {
                                                this = r6;
                                            }
                                        }
                                    }
                                    this = r6;
                                } else {
                                    r6 = this;
                                    obj3 = r6.ᛸᛲᛱᲀ(obj2, new ᲈᛸᛷᛶ(th, false));
                                    if (obj3 != ᛵᛳᲁᲈ.ᛴᛱᛲᛵ) {
                                        ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(obj2, "Cannot happen in ");
                                        return false;
                                    }
                                    if (obj3 == ᛵᛳᲁᲈ.ᲁᲈᲁᛶ) {
                                        this = r6;
                                    }
                                }
                            } else {
                                r6 = this;
                                obj3 = ᛵᛳᲁᲈ.ᛸᛳᛱᛷ;
                            }
                            obj4 = obj3;
                            break;
                        }
                        synchronized (obj2) {
                            if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile((ᲁᲇᲇᛶ) obj2, ᲁᲇᲇᛶ.ᛲᛲᛸᲈ) == ᛵᛳᲁᲈ.ᲀᛵᛵᲁ) {
                                r13 = ᛵᛳᲁᲈ.ᛸᛳᛱᛷ;
                            } else {
                                boolean z = ((ᲁᲇᲇᛶ) obj2).ᲇᛸᛵᛶ();
                                if (obj == null || !z) {
                                    if (th == null) {
                                        th = this.ᲀᲈᛳᲁ(obj);
                                    }
                                    ((ᲁᲇᲇᛶ) obj2).ᛶᛴᛵᲁ(th);
                                }
                                th2 = z ? null : ((ᲁᲇᲇᛶ) obj2).ᲇᛲᛲᛳ();
                                if (th2 != null) {
                                    this.ᛷᲀᛸᛶ(((ᲁᲇᲇᛶ) obj2).ᛴᛱᛲᛵ, th2);
                                }
                                r13 = ᛵᛳᲁᲈ.ᛴᛱᛲᛵ;
                            }
                        }
                        r6 = this;
                        obj4 = r13;
                        break;
                    }
                }
                r6 = this;
                if (obj4 != ᛵᛳᲁᲈ.ᛴᛱᛲᛵ && obj4 != ᛵᛳᲁᲈ.ᛲᛲᛸᲈ) {
                    if (obj4 == ᛵᛳᲁᲈ.ᛸᛳᛱᛷ) {
                        return false;
                    }
                    r6.ᲁᛵᲀᛵ(obj4);
                    return true;
                }
            }
        } else {
            if (obj4 == ᛵᛳᲁᲈ.ᛴᛱᛲᛵ) {
                th = null;
                loop1: while (true) {
                    obj2 = this.ᲇᛱᲈᛵ();
                    if (obj2 instanceof ᲁᲇᲇᛶ) {
                        if (obj2 instanceof ᛳᛱᛱᲈ) {
                            if (th == null) {
                                th = this.ᲀᲈᛳᲁ(obj);
                            }
                            r9 = (ᛳᛱᛱᲈ) obj2;
                            if (r9.ᲈᛵᲇᛶ()) {
                                r11 = this.ᛶᛲᲈᲈ(r9);
                                if (r11 == null) {
                                    r6 = this;
                                } else {
                                    r10 = new ᲁᲇᲇᛶ(r11, th);
                                    while (true) {
                                        unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                                        j = ᛲᛲᛸᲈ;
                                        r6 = this;
                                        if (unsafe.compareAndSwapObject(r6, j, r9, r10)) {
                                            r6.ᛷᲀᛸᛶ(r11, th);
                                            obj3 = ᛵᛳᲁᲈ.ᛴᛱᛲᛵ;
                                        } else if (unsafe.getObjectVolatile(r6, j) == r9) {
                                            this = r6;
                                        }
                                    }
                                }
                                this = r6;
                            } else {
                                r6 = this;
                                obj3 = r6.ᛸᛲᛱᲀ(obj2, new ᲈᛸᛷᛶ(th, false));
                                if (obj3 != ᛵᛳᲁᲈ.ᛴᛱᛲᛵ) {
                                    ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(obj2, "Cannot happen in ");
                                    return false;
                                }
                                if (obj3 == ᛵᛳᲁᲈ.ᲁᲈᲁᛶ) {
                                    this = r6;
                                }
                            }
                        } else {
                            r6 = this;
                            obj3 = ᛵᛳᲁᲈ.ᛸᛳᛱᛷ;
                        }
                        obj4 = obj3;
                        break;
                    }
                    synchronized (obj2) {
                        if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile((ᲁᲇᲇᛶ) obj2, ᲁᲇᲇᛶ.ᛲᛲᛸᲈ) == ᛵᛳᲁᲈ.ᲀᛵᛵᲁ) {
                            r13 = ᛵᛳᲁᲈ.ᛸᛳᛱᛷ;
                        } else {
                            boolean z2 = ((ᲁᲇᲇᛶ) obj2).ᲇᛸᛵᛶ();
                            if (obj == null) {
                                if (th == null) {
                                    th = this.ᲀᲈᛳᲁ(obj);
                                }
                                ((ᲁᲇᲇᛶ) obj2).ᛶᛴᛵᲁ(th);
                            } else {
                                if (th == null) {
                                    th = this.ᲀᲈᛳᲁ(obj);
                                }
                                ((ᲁᲇᲇᛶ) obj2).ᛶᛴᛵᲁ(th);
                            }
                            if (z2) {
                            }
                            if (th2 != null) {
                                this.ᛷᲀᛸᛶ(((ᲁᲇᲇᛶ) obj2).ᛴᛱᛲᛵ, th2);
                            }
                            r13 = ᛵᛳᲁᲈ.ᛴᛱᛲᛵ;
                        }
                        r6 = this;
                        obj4 = r13;
                        break;
                    }
                }
            }
            r6 = this;
            if (obj4 != ᛵᛳᲁᲈ.ᛴᛱᛲᛵ) {
                if (obj4 == ᛵᛳᲁᲈ.ᛸᛳᛱᛷ) {
                    return false;
                }
                r6.ᲁᛵᲀᛵ(obj4);
                return true;
            }
        }
        return true;
    }

    @Override // yyds.ᛵᛳᛵᛶ
    public final boolean ᲈᛵᲇᛶ() {
        Object obj = ᲇᛱᲈᛵ();
        return (obj instanceof ᛳᛱᛱᲈ) && ((ᛳᛱᛱᲈ) obj).ᲈᛵᲇᛶ();
    }
}

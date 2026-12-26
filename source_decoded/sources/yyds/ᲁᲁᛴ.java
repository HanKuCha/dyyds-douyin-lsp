package yyds;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲁᲁᛴ implements ᛴᛱᛳᛱ {
    public static final /* synthetic */ AtomicLongFieldUpdater ᛲᛲᛸᲈ = AtomicLongFieldUpdater.newUpdater(ᲁᲁᛴ.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ long ᛲᛴᲁᛷ;
    public static final /* synthetic */ long ᛵᛷᛶ;
    public static final /* synthetic */ long ᛶᛲᲁᲀ;
    public static final /* synthetic */ AtomicReferenceFieldUpdater ᛷᲈᛸᲀ;
    public static final /* synthetic */ AtomicLongFieldUpdater ᛸᛳᛱᛷ;
    public static final /* synthetic */ long ᛸᛳᛶᲁ;
    public static final /* synthetic */ AtomicLongFieldUpdater ᲀᛵᛵᲁ;
    public static final /* synthetic */ long ᲁᛱᲇᛳ;
    public static final /* synthetic */ long ᲁᛵᲀᛵ;
    public static final /* synthetic */ long ᲁᲈᛳᛸ;
    public static final /* synthetic */ AtomicLongFieldUpdater ᲁᲈᲁᛶ;
    public static final /* synthetic */ long ᲇᲈᛱᛵ;
    public static final /* synthetic */ long ᲈᛶᛱᛳ;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;
    public final int ᛴᛱᛲᛵ;

    static {
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        ᲈᛶᛱᛳ = unsafe.objectFieldOffset(ᲁᲁᛴ.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        ᲁᲈᲁᛶ = AtomicLongFieldUpdater.newUpdater(ᲁᲁᛴ.class, "receivers$volatile");
        ᛸᛳᛶᲁ = unsafe.objectFieldOffset(ᲁᲁᛴ.class.getDeclaredField("receivers$volatile"));
        ᛸᛳᛱᛷ = AtomicLongFieldUpdater.newUpdater(ᲁᲁᛴ.class, "bufferEnd$volatile");
        ᛶᛲᲁᲀ = unsafe.objectFieldOffset(ᲁᲁᛴ.class.getDeclaredField("bufferEnd$volatile"));
        ᲀᛵᛵᲁ = AtomicLongFieldUpdater.newUpdater(ᲁᲁᛴ.class, "completedExpandBuffersAndPauseFlag$volatile");
        ᲇᲈᛱᛵ = unsafe.objectFieldOffset(ᲁᲁᛴ.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        ᲁᛵᲀᛵ = unsafe.objectFieldOffset(ᲁᲁᛴ.class.getDeclaredField("sendSegment$volatile"));
        ᛷᲈᛸᲀ = AtomicReferenceFieldUpdater.newUpdater(ᲁᲁᛴ.class, Object.class, "receiveSegment$volatile");
        ᛵᛷᛶ = unsafe.objectFieldOffset(ᲁᲁᛴ.class.getDeclaredField("receiveSegment$volatile"));
        ᲁᛱᲇᛳ = unsafe.objectFieldOffset(ᲁᲁᛴ.class.getDeclaredField("bufferEndSegment$volatile"));
        ᲁᲈᛳᛸ = unsafe.objectFieldOffset(ᲁᲁᛴ.class.getDeclaredField("_closeCause$volatile"));
        ᛲᛴᲁᛷ = unsafe.objectFieldOffset(ᲁᲁᛴ.class.getDeclaredField("closeHandler$volatile"));
    }

    public ᲁᲁᛴ(int i) {
        long j;
        this.ᛴᛱᛲᛵ = i;
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Invalid channel capacity: ", i, ", should be >=0"));
            throw null;
        }
        ᛲᲀᛴᲀ r0 = ᲁᛶᛸᛶ.ᛶᛴᛵᲁ;
        if (i != 0) {
            j = i != Integer.MAX_VALUE ? i : Long.MAX_VALUE;
        } else {
            j = 0;
        }
        this.bufferEnd$volatile = j;
        this.completedExpandBuffersAndPauseFlag$volatile = ᲀᛵᛵᲁ();
        ᛲᲀᛴᲀ r2 = new ᛲᲀᛴᲀ(0L, null, this, 3);
        this.sendSegment$volatile = r2;
        this.receiveSegment$volatile = r2;
        this.bufferEndSegment$volatile = ᲈᛴᛱᲇ() ? ᲁᛶᛸᛶ.ᛶᛴᛵᲁ : r2;
        this._closeCause$volatile = ᲁᛶᛸᛶ.ᲁᛵᲀᛵ;
    }

    public static boolean ᲇᲀᛴᛸ(Object obj) {
        if (!(obj instanceof ᲀᲀᲈᛶ)) {
            ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(obj, "Unexpected waiter: ");
            return false;
        }
        ᲀᲀᲈᛶ r3 = (ᲀᲀᲈᛶ) obj;
        ᛲᲀᛴᲀ r0 = ᲁᛶᛸᛶ.ᛶᛴᛵᲁ;
        ᛸᛲᲈᛴ r1 = r3.ᲈᛶᛱᛳ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ, null);
        if (r1 == null) {
            return false;
        }
        r3.ᛵᲇᛴᲇ(r1);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        String string;
        StringBuilder sb = new StringBuilder();
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        int longVolatile = (int) (unsafe.getLongVolatile(this, ᲈᛶᛱᛳ) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.ᛴᛱᛲᛵ + ',');
        sb.append("data=[");
        int i = 0;
        boolean z = true;
        List list = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(unsafe.getObjectVolatile(this, ᛵᛷᛶ), unsafe.getObjectVolatile(this, ᲁᛵᲀᛵ), unsafe.getObjectVolatile(this, ᲁᛱᲇᛳ));
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((ᛲᲀᛴᲀ) obj) != ᲁᛶᛸᛶ.ᛶᛴᛵᲁ) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((ᛲᲀᛴᲀ) next).ᛸᛲᛵᲁ;
            do {
                Object next2 = it.next();
                long j2 = ((ᛲᲀᛴᲀ) next2).ᛸᛲᛵᲁ;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        ᛲᲀᛴᲀ r3 = (ᛲᲀᛴᲀ) next;
        long j3 = ᲁᛱᲇᛳ();
        long j4 = ᲇᲈᛱᛵ();
        loop2: while (true) {
            int i2 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
            int i3 = i;
            while (i3 < i2) {
                str = null;
                long j5 = (r3.ᛸᛲᛵᲁ * ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ)) + ((long) i3);
                if (j5 >= j4 && j5 >= j3) {
                    break loop2;
                }
                Object obj2 = r3.ᲁᲈᛳᛸ(i3);
                boolean z2 = z;
                Object obj3 = r3.ᲁᲈᲁᛶ.get(i3 << 1);
                if (obj2 instanceof ᲀᲀᲈᛶ) {
                    string = (j5 >= j3 || j5 < j4) ? (j5 >= j4 || j5 < j3) ? "cont" : "send" : "receive";
                } else if (obj2 instanceof ᛴᛱᛱᲀ) {
                    string = "EB(" + obj2 + ')';
                } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj2, ᲁᛶᛸᛶ.ᛴᛱᛲᛵ) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj2, ᲁᛶᛸᛶ.ᛲᛲᛸᲈ)) {
                    string = "resuming_sender";
                } else {
                    if (obj2 != null && !obj2.equals(ᲁᛶᛸᛶ.ᲇᛸᛵᛶ) && !obj2.equals(ᲁᛶᛸᛶ.ᛸᛳᛱᛷ) && !obj2.equals(ᲁᛶᛸᛶ.ᲁᲈᲁᛶ) && !obj2.equals(ᲁᛶᛸᛶ.ᛷᲈᛸᲀ) && !obj2.equals(ᲁᛶᛸᛶ.ᲀᛵᛵᲁ) && !obj2.equals(ᲁᛶᛸᛶ.ᲁᲈᛳᛸ)) {
                        string = obj2.toString();
                    }
                    i3++;
                    z = z2;
                }
                if (obj3 != null) {
                    sb.append("(" + string + ',' + obj3 + "),");
                } else {
                    sb.append(string + ',');
                }
                i3++;
                z = z2;
            }
            boolean z3 = z;
            str = null;
            r3 = (ᛲᲀᛴᲀ) r3.ᲇᛲᛲᛳ();
            if (r3 == null) {
                break;
            }
            z = z3;
            i = 0;
        }
        if (sb.length() == 0) {
            ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Char sequence is empty.");
            return str;
        }
        if (sb.charAt(ᛷᛶᲈᛳ.ᛶᛷᛷᛶ(sb)) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append("]");
        return sb.toString();
    }

    public final Object ᛱᛸᛷᛸ(ᛲᲀᛴᲀ r10, int i, long j, ᲁᛳᛵᛶ r14) {
        AtomicReferenceArray atomicReferenceArray = r10.ᲁᲈᲁᛶ;
        Object obj = r10.ᲁᲈᛳᛸ(i);
        long j2 = ᲈᛶᛱᛳ;
        if (obj == null) {
            if (j >= (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (r14 == null) {
                    return ᲁᛶᛸᛶ.ᲁᛱᲇᛳ;
                }
                if (r10.ᛷᲈᛸᲀ(obj, i, r14)) {
                    ᛴᛱᛲᛵ();
                    return ᲁᛶᛸᛶ.ᛶᛲᲁᲀ;
                }
            }
        } else if (obj == ᲁᛶᛸᛶ.ᛸᛲᛵᲁ && r10.ᛷᲈᛸᲀ(obj, i, ᲁᛶᛸᛶ.ᛸᛳᛱᛷ)) {
            ᛴᛱᛲᛵ();
            Object obj2 = atomicReferenceArray.get(i << 1);
            r10.ᲁᛱᲇᛳ(i, null);
            return obj2;
        }
        while (true) {
            Object obj3 = r10.ᲁᲈᛳᛸ(i);
            if (obj3 == null || obj3 == ᲁᛶᛸᛶ.ᲇᛸᛵᛶ) {
                if (j < (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (r10.ᛷᲈᛸᲀ(obj3, i, ᲁᛶᛸᛶ.ᲁᲈᲁᛶ)) {
                        ᛴᛱᛲᛵ();
                        return ᲁᛶᛸᛶ.ᛲᛴᲁᛷ;
                    }
                } else {
                    if (r14 == null) {
                        return ᲁᛶᛸᛶ.ᲁᛱᲇᛳ;
                    }
                    if (r10.ᛷᲈᛸᲀ(obj3, i, r14)) {
                        ᛴᛱᛲᛵ();
                        return ᲁᛶᛸᛶ.ᛶᛲᲁᲀ;
                    }
                }
            } else if (obj3 != ᲁᛶᛸᛶ.ᛸᛲᛵᲁ) {
                ᛸᛲᲈᛴ r7 = ᲁᛶᛸᛶ.ᲀᛵᛵᲁ;
                if (obj3 == r7) {
                    return ᲁᛶᛸᛶ.ᛲᛴᲁᛷ;
                }
                if (obj3 == ᲁᛶᛸᛶ.ᲁᲈᲁᛶ) {
                    return ᲁᛶᛸᛶ.ᛲᛴᲁᛷ;
                }
                if (obj3 == ᲁᛶᛸᛶ.ᲁᲈᛳᛸ) {
                    ᛴᛱᛲᛵ();
                    return ᲁᛶᛸᛶ.ᛲᛴᲁᛷ;
                }
                if (obj3 != ᲁᛶᛸᛶ.ᛲᛲᛸᲈ && r10.ᛷᲈᛸᲀ(obj3, i, ᲁᛶᛸᛶ.ᛴᛱᛲᛵ)) {
                    boolean z = obj3 instanceof ᛴᛱᛱᲀ;
                    if (z) {
                        obj3 = ((ᛴᛱᛱᲀ) obj3).ᛶᛴᛵᲁ;
                    }
                    if (ᲇᲀᛴᛸ(obj3)) {
                        r10.ᛲᛴᲁᛷ(i, ᲁᛶᛸᛶ.ᛸᛳᛱᛷ);
                        ᛴᛱᛲᛵ();
                        Object obj4 = atomicReferenceArray.get(i << 1);
                        r10.ᲁᛱᲇᛳ(i, null);
                        return obj4;
                    }
                    r10.ᛲᛴᲁᛷ(i, r7);
                    r10.ᛸᛳᛱᛷ();
                    if (z) {
                        ᛴᛱᛲᛵ();
                    }
                    return ᲁᛶᛸᛶ.ᛲᛴᲁᛷ;
                }
            } else if (r10.ᛷᲈᛸᲀ(obj3, i, ᲁᛶᛸᛶ.ᛸᛳᛱᛷ)) {
                ᛴᛱᛲᛵ();
                Object obj5 = atomicReferenceArray.get(i << 1);
                r10.ᲁᛱᲇᛳ(i, null);
                return obj5;
            }
        }
    }

    public final ᛲᲀᛴᲀ ᛲᛲᛸᲈ(long j, ᛲᲀᛴᲀ r18) {
        Object obj;
        ᛲᲀᛴᲀ r8;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        ᛲᲀᛴᲀ r0 = ᲁᛶᛸᛶ.ᛶᛴᛵᲁ;
        ᛳᲁᛷᛲ r9 = ᛳᲁᛷᛲ.ᛶᛲᲁᲀ;
        loop0: while (true) {
            obj = ᛶᛸᛵᛶ.ᲇᲈᛱᛵ(r18, j, r9);
            if (ᛱᲈᛳᛲ.ᛸᛳᛶᲁ(obj)) {
                break;
            }
            ᛱᲁᲇᛱ r5 = ᛱᲈᛳᛲ.ᲇᲈᛱᛵ(obj);
            while (true) {
                Unsafe unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                long j3 = ᛵᛷᛶ;
                ᛱᲁᲇᛱ r4 = (ᛱᲁᲇᛱ) unsafe3.getObjectVolatile(this, j3);
                if (r4.ᛸᛲᛵᲁ >= r5.ᛸᛲᛵᲁ) {
                    break loop0;
                }
                if (r5.ᲀᛵᛵᲁ()) {
                    do {
                        unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        if (unsafe2.compareAndSwapObject(this, ᛵᛷᛶ, r4, r5)) {
                            if (!r4.ᛴᛱᛲᛵ()) {
                                break loop0;
                            }
                            r4.ᲇᛸᛵᛶ();
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == r4);
                    if (r5.ᛴᛱᛲᛵ()) {
                        r5.ᲇᛸᛵᛶ();
                    }
                }
            }
        }
        if (ᛱᲈᛳᛲ.ᛸᛳᛶᲁ(obj)) {
            ᛵᲇᛴᲇ();
            if (r18.ᛸᛲᛵᲁ * ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ) < ᲇᲈᛱᛵ()) {
                r18.ᲈᛵᲇᛶ();
                return null;
            }
        } else {
            ᛲᲀᛴᲀ r6 = (ᛲᲀᛴᲀ) ᛱᲈᛳᛲ.ᲇᲈᛱᛵ(obj);
            long j4 = r6.ᛸᛲᛵᲁ;
            if (ᲈᛴᛱᲇ() || j > ᲀᛵᛵᲁ() / ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ)) {
                r8 = r6;
                break;
            }
            loop3: while (true) {
                Unsafe unsafe4 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                long j5 = ᲁᛱᲇᛳ;
                ᛱᲁᲇᛱ r7 = (ᛱᲁᲇᛱ) unsafe4.getObjectVolatile(this, j5);
                if (r7.ᛸᛲᛵᲁ >= j4 || !r6.ᲀᛵᛵᲁ()) {
                    r8 = r6;
                    break;
                }
                while (true) {
                    Unsafe unsafe5 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    r8 = r6;
                    if (unsafe5.compareAndSwapObject(this, ᲁᛱᲇᛳ, r7, r6)) {
                        if (!r7.ᛴᛱᛲᛵ()) {
                            break loop3;
                        }
                        r7.ᲇᛸᛵᛶ();
                        break loop3;
                    }
                    if (unsafe5.getObjectVolatile(this, j5) != r7) {
                        break;
                    }
                    r6 = r8;
                }
                if (r8.ᛴᛱᛲᛵ()) {
                    r8.ᲇᛸᛵᛶ();
                }
                r6 = r8;
            }
            if (j4 <= j) {
                return r8;
            }
            long j6 = j4 * ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ);
            do {
                unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                j2 = ᛸᛳᛶᲁ;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ) < ᲇᲈᛱᛵ()) {
                r8.ᲈᛵᲇᛶ();
            }
        }
        return null;
    }

    public final Throwable ᛲᛴᲁᛷ() {
        Throwable th = ᛷᲈᛸᲀ();
        return th == null ? new ᛸᛵᲁᛶ("Channel was closed") : th;
    }

    public final void ᛲᲀᛳᛶ(ᲁᛳᛵᛶ r2, boolean z) {
        if (r2 instanceof ᲀᲀᲈᛶ) {
            ((ᛲᛲᛷ) r2).ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(z ? ᛶᛲᲁᲀ() : ᛲᛴᲁᛷ()));
            return;
        }
        if (!(r2 instanceof ᛸᲇᛶᛸ)) {
            ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(r2, "Unexpected waiter: ");
            return;
        }
        ᛸᲇᛶᛸ r3 = (ᛸᲇᛶᛸ) r2;
        ᛶᛴᛲᛵ r1 = r3.ᛲᛲᛸᲈ;
        r3.ᛲᛲᛸᲈ = null;
        r3.ᛴᛱᛲᛵ = ᲁᛶᛸᛶ.ᲁᲈᛳᛸ;
        Throwable th = r3.ᲁᲈᲁᛶ.ᛷᲈᛸᲀ();
        if (th == null) {
            r1.ᛷᲈᛸᲀ(Boolean.FALSE);
        } else {
            r1.ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(th));
        }
    }

    public final void ᛳᲈᲁᛲ(Object obj, ᛶᛴᛲᛵ r2) {
        r2.ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(ᛲᛴᲁᛷ()));
    }

    public final void ᛴᛱᛲᛵ() {
        Object obj;
        Unsafe unsafe;
        ᲁᲁᛴ r1 = this;
        if (r1.ᲈᛴᛱᲇ()) {
            return;
        }
        Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        long j = ᲁᛱᲇᛳ;
        ᛲᲀᛴᲀ r10 = (ᛲᲀᛴᲀ) unsafe2.getObjectVolatile(r1, j);
        while (true) {
            long andIncrement = ᛸᛳᛱᛷ.getAndIncrement(r1);
            long j2 = andIncrement / ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ);
            if (r1.ᲇᲈᛱᛵ() <= andIncrement) {
                if (r10.ᛸᛲᛵᲁ < j2 && r10.ᲇᛲᛲᛳ() != null) {
                    r1.ᛶᛱᛳᛸ(j2, r10);
                }
                r1.ᛵᛷᛶ(1L);
                return;
            }
            if (r10.ᛸᛲᛵᲁ != j2) {
                ᛳᲁᛷᛲ r13 = ᛳᲁᛷᛲ.ᛶᛲᲁᲀ;
                while (true) {
                    obj = ᛶᛸᛵᛶ.ᲇᲈᛱᛵ(r10, j2, r13);
                    if (ᛱᲈᛳᛲ.ᛸᛳᛶᲁ(obj)) {
                        break;
                    }
                    ᛱᲁᲇᛱ r5 = ᛱᲈᛳᛲ.ᲇᲈᛱᛵ(obj);
                    while (true) {
                        ᛱᲁᲇᛱ r4 = (ᛱᲁᲇᛱ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r1, j);
                        if (r4.ᛸᛲᛵᲁ >= r5.ᛸᛲᛵᲁ) {
                            r1 = this;
                            break;
                        }
                        if (!r5.ᲀᛵᛵᲁ()) {
                            break;
                        }
                        do {
                            unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                            r1 = this;
                            if (unsafe.compareAndSwapObject(r1, ᲁᛱᲇᛳ, r4, r5)) {
                                if (!r4.ᛴᛱᛲᛵ()) {
                                    break;
                                }
                                r4.ᲇᛸᛵᛶ();
                                break;
                            }
                        } while (unsafe.getObjectVolatile(r1, j) == r4);
                        if (r5.ᛴᛱᛲᛵ()) {
                            r5.ᲇᛸᛵᛶ();
                        }
                    }
                    r1 = this;
                }
                ᛲᲀᛴᲀ r14 = null;
                if (ᛱᲈᛳᛲ.ᛸᛳᛶᲁ(obj)) {
                    r1.ᛵᲇᛴᲇ();
                    r1.ᛶᛱᛳᛸ(j2, r10);
                    r1.ᛵᛷᛶ(1L);
                } else {
                    ᛲᲀᛴᲀ r0 = (ᛲᲀᛴᲀ) ᛱᲈᛳᛲ.ᲇᲈᛱᛵ(obj);
                    long j3 = r0.ᛸᛲᛵᲁ;
                    if (j3 > j2) {
                        long j4 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
                        if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.compareAndSwapLong(r1, ᛶᛲᲁᲀ, andIncrement + 1, j3 * j4)) {
                            r1.ᛵᛷᛶ((j3 * j4) - andIncrement);
                        } else {
                            r1.ᛵᛷᛶ(1L);
                        }
                    } else {
                        r14 = r0;
                    }
                }
                if (r14 != null) {
                    r10 = r14;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ));
            Object obj2 = r10.ᲁᲈᛳᛸ(i);
            boolean z = obj2 instanceof ᲁᛳᛵᛶ;
            long j5 = ᛸᛳᛶᲁ;
            if (!z || andIncrement < ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(r1, j5) || !r10.ᛷᲈᛸᲀ(obj2, i, ᲁᛶᛸᛶ.ᛲᛲᛸᲈ)) {
                while (true) {
                    Object obj3 = r10.ᲁᲈᛳᛸ(i);
                    if (obj3 instanceof ᲁᛳᛵᛶ) {
                        if (andIncrement < ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(r1, j5)) {
                            if (r10.ᛷᲈᛸᲀ(obj3, i, new ᛴᛱᛱᲀ((ᲁᛳᛵᛶ) obj3))) {
                                r1.ᛵᛷᛶ(1L);
                                return;
                            }
                        } else if (r10.ᛷᲈᛸᲀ(obj3, i, ᲁᛶᛸᛶ.ᛲᛲᛸᲈ)) {
                            if (!ᲇᲀᛴᛸ(obj3)) {
                                r10.ᛲᛴᲁᛷ(i, ᲁᛶᛸᛶ.ᲀᛵᛵᲁ);
                                r10.ᛸᛳᛱᛷ();
                                break;
                            } else {
                                r10.ᛲᛴᲁᛷ(i, ᲁᛶᛸᛶ.ᛸᛲᛵᲁ);
                                r1.ᛵᛷᛶ(1L);
                                return;
                            }
                        }
                    } else {
                        if (obj3 == ᲁᛶᛸᛶ.ᲀᛵᛵᲁ) {
                            break;
                        }
                        if (obj3 == null) {
                            if (r10.ᛷᲈᛸᲀ(obj3, i, ᲁᛶᛸᛶ.ᲇᛸᛵᛶ)) {
                                r1.ᛵᛷᛶ(1L);
                                return;
                            }
                        } else if (obj3 == ᲁᛶᛸᛶ.ᛸᛲᛵᲁ || obj3 == ᲁᛶᛸᛶ.ᲁᲈᲁᛶ || obj3 == ᲁᛶᛸᛶ.ᛸᛳᛱᛷ || obj3 == ᲁᛶᛸᛶ.ᛷᲈᛸᲀ || obj3 == ᲁᛶᛸᛶ.ᲁᲈᛳᛸ) {
                            r1.ᛵᛷᛶ(1L);
                            return;
                        } else if (obj3 != ᲁᛶᛸᛶ.ᛴᛱᛲᛵ) {
                            ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(obj3, "Unexpected cell state: ");
                            return;
                        }
                    }
                }
                r1.ᛵᛷᛶ(1L);
            } else if (ᲇᲀᛴᛸ(obj2)) {
                r10.ᛲᛴᲁᛷ(i, ᲁᛶᛸᛶ.ᛸᛲᛵᲁ);
                r1.ᛵᛷᛶ(1L);
                return;
            } else {
                r10.ᛲᛴᲁᛷ(i, ᲁᛶᛸᛶ.ᲀᛵᛵᲁ);
                r10.ᛸᛳᛱᛷ();
                r1.ᛵᛷᛶ(1L);
            }
        }
    }

    public final void ᛵᛷᛶ(long j) {
        if ((ᲀᛵᛵᲁ.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(this, ᲇᲈᛱᛵ) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final boolean ᛵᲇᛴᲇ() {
        return ᲈᛶᛱᛳ(ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(this, ᲈᛶᛱᛳ), false);
    }

    public final void ᛶᛱᛳᛸ(long j, ᛲᲀᛴᲀ r9) {
        ᲁᲁᛴ r1;
        ᛲᲀᛴᲀ r7;
        ᛲᲀᛴᲀ r0;
        while (r9.ᛸᛲᛵᲁ < j && (r0 = (ᛲᲀᛴᲀ) r9.ᲇᛲᛲᛳ()) != null) {
            r9 = r0;
        }
        while (true) {
            ᛲᲀᛴᲀ r5 = r9;
            while (r5.ᛸᛲᛵᲁ() && (r7 = (ᛲᲀᛴᲀ) r5.ᲇᛲᛲᛳ()) != null) {
                r5 = r7;
            }
            while (true) {
                Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                long j2 = ᲁᛱᲇᛳ;
                ᛱᲁᲇᛱ r4 = (ᛱᲁᲇᛱ) unsafe.getObjectVolatile(this, j2);
                if (r4.ᛸᛲᛵᲁ >= r5.ᛸᛲᛵᲁ) {
                    return;
                }
                if (!r5.ᲀᛵᛵᲁ()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    r1 = this;
                    if (unsafe2.compareAndSwapObject(r1, ᲁᛱᲇᛳ, r4, r5)) {
                        if (r4.ᛴᛱᛲᛵ()) {
                            r4.ᲇᛸᛵᛶ();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(r1, j2) != r4) {
                        break;
                    } else {
                        this = r1;
                    }
                }
                if (r5.ᛴᛱᛲᛵ()) {
                    r5.ᲇᛸᛵᛶ();
                }
                this = r1;
            }
            r9 = r5;
        }
    }

    public final Throwable ᛶᛲᲁᲀ() {
        Throwable th = ᛷᲈᛸᲀ();
        return th == null ? new ᛶᛵᛱᲇ("Channel was closed") : th;
    }

    public final boolean ᛶᛴᛵᲁ(long j) {
        return j < ᲀᛵᛵᲁ() || j < ᲁᛱᲇᛳ() + ((long) this.ᛴᛱᛲᛵ);
    }

    public final Throwable ᛷᲈᛸᲀ() {
        return (Throwable) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᲁᲈᛳᛸ);
    }

    public final ᛲᲀᛴᲀ ᛸᛲᛵᲁ(long j) {
        ᲁᛵᛳᲁ r3;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        Object objectVolatile = unsafe2.getObjectVolatile(this, ᲁᛱᲇᛳ);
        ᛲᲀᛴᲀ r2 = (ᛲᲀᛴᲀ) unsafe2.getObjectVolatile(this, ᲁᛵᲀᛵ);
        if (r2.ᛸᛲᛵᲁ > ((ᛲᲀᛴᲀ) objectVolatile).ᛸᛲᛵᲁ) {
            objectVolatile = r2;
        }
        ᛲᲀᛴᲀ r0 = (ᛲᲀᛴᲀ) unsafe2.getObjectVolatile(this, ᛵᛷᛶ);
        if (r0.ᛸᛲᛵᲁ > ((ᛲᲀᛴᲀ) objectVolatile).ᛸᛲᛵᲁ) {
            objectVolatile = r0;
        }
        ᲁᛵᛳᲁ r1 = (ᲁᛵᛳᲁ) objectVolatile;
        loop0: while (true) {
            r3 = r1;
            while (true) {
                int i = ᲁᛵᛳᲁ.ᲇᛲᛲᛳ;
                r3.getClass();
                Object objectVolatile2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r3, ᲁᛵᛳᲁ.ᛶᛴᛵᲁ);
                ᛸᛲᲈᛴ r7 = ᛶᛸᛵᛶ.ᛶᛴᛵᲁ;
                if (objectVolatile2 == r7) {
                    break loop0;
                }
                r1 = (ᲁᛵᛳᲁ) objectVolatile2;
                if (r1 == null) {
                    do {
                        unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        j3 = ᲁᛵᛳᲁ.ᛶᛴᛵᲁ;
                        if (unsafe.compareAndSwapObject(r3, j3, (Object) null, r7)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(r3, j3) == null);
                }
            }
        }
        ᛲᲀᛴᲀ r4 = (ᛲᲀᛴᲀ) r3;
        if (ᛸᛴᲈᛳ()) {
            ᛲᲀᛴᲀ r5 = r4;
            loop3: while (true) {
                int i2 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ - 1;
                while (true) {
                    if (-1 < i2) {
                        j2 = (r5.ᛸᛲᛵᲁ * ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ)) + ((long) i2);
                        if (j2 >= ᲁᛱᲇᛳ()) {
                            while (true) {
                                Object obj = r5.ᲁᲈᛳᛸ(i2);
                                if (obj != null && obj != ᲁᛶᛸᛶ.ᲇᛸᛵᛶ) {
                                    if (obj != ᲁᛶᛸᛶ.ᛸᛲᛵᲁ) {
                                        break;
                                    }
                                    break loop3;
                                }
                                if (r5.ᛷᲈᛸᲀ(obj, i2, ᲁᛶᛸᛶ.ᲁᲈᛳᛸ)) {
                                    r5.ᛸᛳᛱᛷ();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        r5 = (ᛲᲀᛴᲀ) ((ᲁᛵᛳᲁ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r5, ᲁᛵᛳᲁ.ᲈᛵᲇᛶ));
                        if (r5 == null) {
                        }
                    }
                    j2 = -1;
                    break;
                }
            }
            if (j2 != -1) {
                ᲇᛸᛵᛶ(j2);
            }
        }
        Object obj2 = null;
        loop6: for (ᛲᲀᛴᲀ r6 = r4; r6 != null; r6 = (ᛲᲀᛴᲀ) ((ᲁᛵᛳᲁ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r6, ᲁᛵᛳᲁ.ᲈᛵᲇᛶ))) {
            for (int i3 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ - 1; -1 < i3; i3--) {
                if ((r6.ᛸᛲᛵᲁ * ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ)) + ((long) i3) < j) {
                    break loop6;
                }
                while (true) {
                    Object obj3 = r6.ᲁᲈᛳᛸ(i3);
                    if (obj3 != null && obj3 != ᲁᛶᛸᛶ.ᲇᛸᛵᛶ) {
                        if (!(obj3 instanceof ᛴᛱᛱᲀ)) {
                            if (!(obj3 instanceof ᲁᛳᛵᛶ)) {
                                break;
                            }
                            if (r6.ᛷᲈᛸᲀ(obj3, i3, ᲁᛶᛸᛶ.ᲁᲈᛳᛸ)) {
                                obj2 = ᛵᛳᲁᲈ.ᛸᛴᲈᛳ(obj2, obj3);
                                r6.ᛶᛲᲁᲀ(i3, true);
                                break;
                            }
                        } else {
                            if (r6.ᛷᲈᛸᲀ(obj3, i3, ᲁᛶᛸᛶ.ᲁᲈᛳᛸ)) {
                                obj2 = ᛵᛳᲁᲈ.ᛸᛴᲈᛳ(obj2, ((ᛴᛱᛱᲀ) obj3).ᛶᛴᛵᲁ);
                                r6.ᛶᛲᲁᲀ(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (r6.ᛷᲈᛸᲀ(obj3, i3, ᲁᛶᛸᛶ.ᲁᲈᛳᛸ)) {
                            r6.ᛸᛳᛱᛷ();
                            break;
                        }
                    }
                }
            }
        }
        if (obj2 != null) {
            if (!(obj2 instanceof ArrayList)) {
                ᛲᲀᛳᛶ((ᲁᛳᛵᛶ) obj2, true);
                return r4;
            }
            ArrayList arrayList = (ArrayList) obj2;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                ᛲᲀᛳᛶ((ᲁᛳᛵᛶ) arrayList.get(size), true);
            }
        }
        return r4;
    }

    public final ᛲᲀᛴᲀ ᛸᛳᛱᛷ(long j, ᛲᲀᛴᲀ r21) {
        Object obj;
        ᛲᲀᛴᲀ r15;
        long j2;
        Unsafe unsafe;
        ᲁᲁᛴ r1 = this;
        ᛲᲀᛴᲀ r0 = ᲁᛶᛸᛶ.ᛶᛴᛵᲁ;
        ᛳᲁᛷᛲ r9 = ᛳᲁᛷᛲ.ᛶᛲᲁᲀ;
        loop0: while (true) {
            obj = ᛶᛸᛵᛶ.ᲇᲈᛱᛵ(r21, j, r9);
            if (ᛱᲈᛳᛲ.ᛸᛳᛶᲁ(obj)) {
                break;
            }
            ᛱᲁᲇᛱ r5 = ᛱᲈᛳᛲ.ᲇᲈᛱᛵ(obj);
            while (true) {
                Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                long j3 = ᲁᛵᲀᛵ;
                ᛱᲁᲇᛱ r4 = (ᛱᲁᲇᛱ) unsafe2.getObjectVolatile(r1, j3);
                if (r4.ᛸᛲᛵᲁ >= r5.ᛸᛲᛵᲁ) {
                    break loop0;
                }
                if (r5.ᲀᛵᛵᲁ()) {
                    do {
                        unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        if (unsafe.compareAndSwapObject(r1, ᲁᛵᲀᛵ, r4, r5)) {
                            if (!r4.ᛴᛱᛲᛵ()) {
                                break loop0;
                            }
                            r4.ᲇᛸᛵᛶ();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(r1, j3) == r4);
                    if (r5.ᛴᛱᛲᛵ()) {
                        r5.ᲇᛸᛵᛶ();
                    }
                }
            }
        }
        ᛲᲀᛴᲀ r10 = null;
        if (ᛱᲈᛳᛲ.ᛸᛳᛶᲁ(obj)) {
            r1.ᛵᲇᛴᲇ();
            if (r21.ᛸᛲᛵᲁ * ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ) >= r1.ᲁᛱᲇᛳ()) {
                return null;
            }
            r21.ᲈᛵᲇᛶ();
            return null;
        }
        ᛲᲀᛴᲀ r8 = (ᛲᲀᛴᲀ) ᛱᲈᛳᛲ.ᲇᲈᛱᛵ(obj);
        long j4 = r8.ᛸᛲᛵᲁ;
        if (j4 <= j) {
            return r8;
        }
        long j5 = j4 * ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ);
        while (true) {
            Unsafe unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j6 = ᲈᛶᛱᛳ;
            long longVolatile = unsafe3.getLongVolatile(r1, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                r15 = r10;
                j2 = j4;
                break;
            }
            r15 = r10;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(r1, j6, longVolatile, j7 + (((long) ((int) (longVolatile >> 60))) << 60))) {
                break;
            }
            r1 = this;
            r10 = r15;
            j4 = j2;
        }
        if (j2 * ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ) >= ᲁᛱᲇᛳ()) {
            return r15;
        }
        r8.ᲈᛵᲇᛶ();
        return r15;
    }

    @Override // yyds.ᲀᲈᲇᛷ
    public Object ᛸᛳᛶᲁ(Object obj) {
        ᲁᲁᛴ r0 = this;
        ᲈᛴᛴ r8 = ᛲᛸᛸᛲ.ᛶᛴᛵᲁ;
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        long longVolatile = unsafe.getLongVolatile(r0, ᲈᛶᛱᛳ);
        long j = 1152921504606846975L;
        if (r0.ᲈᛶᛱᛳ(longVolatile, false) ? false : !r0.ᛶᛴᛵᲁ(longVolatile & 1152921504606846975L)) {
            return r8;
        }
        Object obj2 = ᲁᛶᛸᛶ.ᲀᛵᛵᲁ;
        ᛲᲀᛴᲀ r1 = (ᛲᲀᛴᲀ) unsafe.getObjectVolatile(r0, ᲁᛵᲀᛵ);
        while (true) {
            long andIncrement = ᛲᛲᛸᲈ.getAndIncrement(r0);
            long j2 = andIncrement & j;
            boolean z = r0.ᲈᛶᛱᛳ(andIncrement, false);
            int i = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (r1.ᛸᛲᛵᲁ != j4) {
                ᛲᲀᛴᲀ r3 = r0.ᛸᛳᛱᛷ(j4, r1);
                if (r3 != null) {
                    r1 = r3;
                } else {
                    if (z) {
                        return new ᲀᛲᛶ(r0.ᛲᛴᲁᛷ());
                    }
                    j = 1152921504606846975L;
                }
            }
            int i3 = r0.ᲇᛵᲀᛷ(r1, i2, obj, j2, obj2, z);
            ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            if (i3 == 0) {
                r1.ᲈᛵᲇᛶ();
                return r2;
            }
            if (i3 == 1) {
                return r2;
            }
            if (i3 == 2) {
                if (z) {
                    r1.ᛸᛳᛱᛷ();
                    return new ᲀᛲᛶ(ᛲᛴᲁᛷ());
                }
                ᲁᛳᛵᛶ r4 = obj2 instanceof ᲁᛳᛵᛶ ? (ᲁᛳᛵᛶ) obj2 : null;
                if (r4 != null) {
                    r4.ᲈᛵᲇᛶ(r1, i2 + i);
                }
                r1.ᛸᛳᛱᛷ();
                return r8;
            }
            if (i3 == 3) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("unexpected");
                return null;
            }
            if (i3 == 4) {
                if (j2 < ᲁᛱᲇᛳ()) {
                    r1.ᲈᛵᲇᛶ();
                }
                return new ᲀᛲᛶ(ᛲᛴᲁᛷ());
            }
            if (i3 == 5) {
                r1.ᲈᛵᲇᛶ();
            }
            j = 1152921504606846975L;
            r0 = this;
        }
    }

    public boolean ᛸᛴᲈᛳ() {
        return false;
    }

    public final long ᲀᛵᛵᲁ() {
        return ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(this, ᛶᛲᲁᲀ);
    }

    public final int ᲀᲈᛳᲁ(ᛲᲀᛴᲀ r6, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object obj3 = r6.ᲁᲈᛳᛸ(i);
            if (obj3 == null) {
                if (!ᛶᛴᛵᲁ(j) || z) {
                    if (z) {
                        if (r6.ᛷᲈᛸᲀ(null, i, ᲁᛶᛸᛶ.ᲀᛵᛵᲁ)) {
                            r6.ᛸᛳᛱᛷ();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (r6.ᛷᲈᛸᲀ(null, i, obj2)) {
                            return 2;
                        }
                    }
                } else if (r6.ᛷᲈᛸᲀ(null, i, ᲁᛶᛸᛶ.ᛸᛲᛵᲁ)) {
                    break;
                }
            } else {
                if (obj3 != ᲁᛶᛸᛶ.ᲇᛸᛵᛶ) {
                    ᛸᛲᲈᛴ r9 = ᲁᛶᛸᛶ.ᛷᲈᛸᲀ;
                    if (obj3 == r9) {
                        r6.ᲁᛱᲇᛳ(i, null);
                        return 5;
                    }
                    if (obj3 == ᲁᛶᛸᛶ.ᲁᲈᲁᛶ) {
                        r6.ᲁᛱᲇᛳ(i, null);
                        return 5;
                    }
                    if (obj3 == ᲁᛶᛸᛶ.ᲁᲈᛳᛸ) {
                        r6.ᲁᛱᲇᛳ(i, null);
                        ᛵᲇᛴᲇ();
                        return 4;
                    }
                    r6.ᲁᛱᲇᛳ(i, null);
                    if (obj3 instanceof ᛴᛱᛱᲀ) {
                        obj3 = ((ᛴᛱᛱᲀ) obj3).ᛶᛴᛵᲁ;
                    }
                    if (ᲁᛵᛵᛶ(obj3, obj)) {
                        r6.ᛲᛴᲁᛷ(i, ᲁᛶᛸᛶ.ᛸᛳᛱᛷ);
                        return 0;
                    }
                    if (r6.ᲁᲈᲁᛶ.getAndSet((i << 1) + 1, r9) != r9) {
                        r6.ᛶᛲᲁᲀ(i, true);
                    }
                    return 5;
                }
                if (r6.ᛷᲈᛸᲀ(obj3, i, ᲁᛶᛸᛶ.ᛸᛲᛵᲁ)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final long ᲁᛱᲇᛳ() {
        return ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(this, ᛸᛳᛶᲁ);
    }

    public final boolean ᲁᛵᛵᛶ(Object obj, Object obj2) {
        if (!(obj instanceof ᛸᲇᛶᛸ)) {
            if (!(obj instanceof ᲀᲀᲈᛶ)) {
                ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(obj, "Unexpected receiver type: ");
                return false;
            }
            ᲀᲀᲈᛶ r4 = (ᲀᲀᲈᛶ) obj;
            ᛲᲀᛴᲀ r3 = ᲁᛶᛸᛶ.ᛶᛴᛵᲁ;
            ᛸᛲᲈᛴ r5 = r4.ᲈᛶᛱᛳ(obj2, null);
            if (r5 == null) {
                return false;
            }
            r4.ᛵᲇᛴᲇ(r5);
            return true;
        }
        ᛸᲇᛶᛸ r6 = (ᛸᲇᛶᛸ) obj;
        ᛶᛴᛲᛵ r7 = r6.ᛲᛲᛸᲈ;
        r6.ᛲᛲᛸᲈ = null;
        r6.ᛴᛱᛲᛵ = obj2;
        Boolean bool = Boolean.TRUE;
        r6.ᲁᲈᲁᛶ.getClass();
        ᛲᲀᛴᲀ r8 = ᲁᛶᛸᛶ.ᛶᛴᛵᲁ;
        ᛸᛲᲈᛴ r9 = r7.ᲈᛶᛱᛳ(bool, null);
        if (r9 == null) {
            return false;
        }
        r7.ᛵᲇᛴᲇ(r9);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0156  */
    /* JADX WARN: Code duplicated, block: B:87:0x0159 A[RETURN] */
    @Override // yyds.ᲀᲈᲇᛷ
    public Object ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r28) {
        ᛲᛱᛴᲀ r13;
        ᛲᛱᛴᲀ r8;
        Object obj2;
        int i;
        ᲁᲁᛴ r0 = this;
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        long j = ᲁᛵᲀᛵ;
        ᛲᲀᛴᲀ r1 = (ᛲᲀᛴᲀ) unsafe.getObjectVolatile(r0, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ᛲᛲᛸᲈ;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(r0);
            long j2 = andIncrement & 1152921504606846975L;
            boolean z = r0.ᲈᛶᛱᛳ(andIncrement, false);
            int i2 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = r1.ᛸᛲᛵᲁ;
            r13 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            ᛱᲇᛶ r14 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (j5 != j4) {
                ᛲᲀᛴᲀ r3 = r0.ᛸᛳᛱᛷ(j4, r1);
                if (r3 != null) {
                    r1 = r3;
                } else if (z) {
                    Object obj3 = ᲇᲈᛷᲈ(obj, r28);
                    if (obj3 != r14) {
                        break;
                    }
                    return obj3;
                }
            }
            int i4 = r0.ᲇᛵᲀᛷ(r1, i3, obj, j2, null, z);
            if (i4 == 0) {
                r1.ᲈᛵᲇᛶ();
                return r13;
            }
            if (i4 == 1) {
                break;
            }
            if (i4 == 2) {
                if (!z) {
                    return r13;
                }
                r1.ᛸᛳᛱᛷ();
                Object obj4 = ᲇᲈᛷᲈ(obj, r28);
                return obj4 == r14 ? obj4 : r13;
            }
            if (i4 == 3) {
                ᛶᛴᛲᛵ r6 = ᛳᛱᛶᛸ.ᲇᲈᛱᛵ(ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r28));
                try {
                    int i5 = ᲇᛵᲀᛷ(r1, i3, obj, j2, r6, false);
                    if (i5 != 0) {
                        if (i5 == 1) {
                            r8 = r13;
                            r6.ᛷᲈᛸᲀ(r8);
                        } else if (i5 == 2) {
                            r8 = r13;
                            r6.ᲈᛵᲇᛶ(r1, i3 + i2);
                        } else if (i5 != 4) {
                            String str = "unexpected";
                            if (i5 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            r1.ᲈᛵᲇᛶ();
                            ᛲᲀᛴᲀ r2 = (ᛲᲀᛴᲀ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, j);
                            while (true) {
                                long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                long j6 = andIncrement2 & 1152921504606846975L;
                                boolean z2 = ᲈᛶᛱᛳ(andIncrement2, false);
                                int i6 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
                                long j7 = i6;
                                ᛲᛱᛴᲀ r19 = r13;
                                long j8 = j6 / j7;
                                int i7 = (int) (j6 % j7);
                                if (r2.ᛸᛲᛵᲁ != j8) {
                                    ᛲᲀᛴᲀ r11 = ᛸᛳᛱᛷ(j8, r2);
                                    if (r11 != null) {
                                        i = i7;
                                        r2 = r11;
                                    } else if (z2) {
                                        ᛳᲈᲁᛲ(obj, r6);
                                        r8 = r19;
                                    } else {
                                        atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                        r13 = r19;
                                    }
                                } else {
                                    i = i7;
                                }
                                int i8 = ᲇᛵᲀᛷ(r2, i, obj, j6, r6, z2);
                                if (i8 == 0) {
                                    r8 = r19;
                                    r2.ᲈᛵᲇᛶ();
                                } else if (i8 != 1) {
                                    if (i8 == 2) {
                                        if (z2) {
                                            r2.ᛸᛳᛱᛷ();
                                        } else {
                                            r6.ᲈᛵᲇᛶ(r2, i + i6);
                                        }
                                        r8 = r19;
                                    } else {
                                        if (i8 == 3) {
                                            throw new IllegalStateException(str);
                                        }
                                        if (i8 != 4) {
                                            if (i8 == 5) {
                                                r2.ᲈᛵᲇᛶ();
                                            }
                                            str = str;
                                            atomicLongFieldUpdater = atomicLongFieldUpdater2;
                                            r13 = r19;
                                        } else if (j6 < ᲁᛱᲇᛳ()) {
                                            r2.ᲈᛵᲇᛶ();
                                        }
                                    }
                                    ᛳᲈᲁᛲ(obj, r6);
                                    r8 = r19;
                                } else {
                                    r8 = r19;
                                    r6.ᛷᲈᛸᲀ(r8);
                                }
                            }
                        } else {
                            r8 = r13;
                            if (j2 < ᲁᛱᲇᛳ()) {
                                r1.ᲈᛵᲇᛶ();
                            }
                            ᛳᲈᲁᛲ(obj, r6);
                        }
                        obj2 = r6.ᲁᛵᲀᛵ();
                        if (obj2 != r14) {
                            obj2 = r8;
                        }
                        if (obj2 == r14) {
                            return obj2;
                        }
                        return r8;
                    }
                    r8 = r13;
                    r1.ᲈᛵᲇᛶ();
                    r6.ᛷᲈᛸᲀ(r8);
                    obj2 = r6.ᲁᛵᲀᛵ();
                    if (obj2 != r14) {
                        obj2 = r8;
                    }
                    if (obj2 == r14) {
                        return obj2;
                    }
                    return r8;
                } catch (Throwable th) {
                    r6.ᛱᛸᛷᛸ();
                    throw th;
                }
            }
            if (i4 == 4) {
                if (j2 < ᲁᛱᲇᛳ()) {
                    r1.ᲈᛵᲇᛶ();
                }
                Object obj5 = ᲇᲈᛷᲈ(obj, r28);
                if (obj5 != r14) {
                    break;
                }
                return obj5;
            }
            if (i4 == 5) {
                r1.ᲈᛵᲇᛶ();
            }
            r0 = this;
        }
        return r13;
    }

    @Override // yyds.ᛴᛱᛳᛱ
    public final Object ᲁᲈᲁᛶ(ᛸᛶᛶᛳ r18) throws Throwable {
        ᲁᲁᛴ r0 = this;
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        long j = ᛵᛷᛶ;
        ᛲᲀᛴᲀ r1 = (ᛲᲀᛴᲀ) unsafe.getObjectVolatile(r0, j);
        while (true) {
            Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j2 = ᲈᛶᛱᛳ;
            if (r0.ᲈᛶᛱᛳ(unsafe2.getLongVolatile(r0, j2), true)) {
                Throwable th = ᛶᛲᲁᲀ();
                int i = ᛵᲈᛶᛱ.ᛶᛴᛵᲁ;
                throw th;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = ᲁᲈᲁᛶ;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(r0);
            long j3 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = atomicLongFieldUpdater;
            long j4 = andIncrement / j3;
            int i2 = (int) (andIncrement % j3);
            if (r1.ᛸᛲᛵᲁ != j4) {
                ᛲᲀᛴᲀ r5 = r0.ᛲᛲᛸᲈ(j4, r1);
                if (r5 != null) {
                    r1 = r5;
                } else {
                    continue;
                }
            }
            Object obj = r0.ᛱᛸᛷᛸ(r1, i2, andIncrement, null);
            ᛸᛲᲈᛴ r11 = ᲁᛶᛸᛶ.ᛶᛲᲁᲀ;
            String str = "unexpected";
            if (obj == r11) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("unexpected");
                return null;
            }
            ᛸᛲᲈᛴ r14 = ᲁᛶᛸᛶ.ᛲᛴᲁᛷ;
            if (obj != r14) {
                if (obj != ᲁᛶᛸᛶ.ᲁᛱᲇᛳ) {
                    r1.ᲈᛵᲇᛶ();
                    return obj;
                }
                ᛶᛴᛲᛵ r6 = ᛳᛱᛶᛸ.ᲇᲈᛱᛵ(ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r18));
                ᲁᲁᛴ r2 = this;
                try {
                    Object obj2 = r2.ᛱᛸᛷᛸ(r1, i2, andIncrement, r6);
                    if (obj2 == r11) {
                        r6.ᲈᛵᲇᛶ(r1, i2);
                    } else if (obj2 == r14) {
                        if (andIncrement < r2.ᲇᲈᛱᛵ()) {
                            r1.ᲈᛵᲇᛶ();
                        }
                        ᛲᲀᛴᲀ r3 = (ᛲᲀᛴᲀ) unsafe2.getObjectVolatile(r2, j);
                        while (!r2.ᲈᛶᛱᛳ(ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(r2, j2), true)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                            long andIncrement2 = atomicLongFieldUpdater3.getAndIncrement(r2);
                            long j5 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
                            String str2 = str;
                            long j6 = andIncrement2 / j5;
                            int i3 = (int) (andIncrement2 % j5);
                            if (r3.ᛸᛲᛵᲁ != j6) {
                                ᛲᲀᛴᲀ r7 = r2.ᛲᛲᛸᲈ(j6, r3);
                                if (r7 == null) {
                                    continue;
                                } else {
                                    r3 = r7;
                                }
                                atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                str = str2;
                            }
                            Object obj3 = r2.ᛱᛸᛷᛸ(r3, i3, andIncrement2, r6);
                            if (obj3 == ᲁᛶᛸᛶ.ᛶᛲᲁᲀ) {
                                r6.ᲈᛵᲇᛶ(r3, i3);
                            } else if (obj3 == ᲁᛶᛸᛶ.ᛲᛴᲁᛷ) {
                                if (andIncrement2 < ᲇᲈᛱᛵ()) {
                                    r3.ᲈᛵᲇᛶ();
                                }
                                r2 = this;
                                atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                str = str2;
                            } else {
                                if (obj3 == ᲁᛶᛸᛶ.ᲁᛱᲇᛳ) {
                                    throw new IllegalStateException(str2);
                                }
                                r3.ᲈᛵᲇᛶ();
                                r6.ᛶᛲᲁᲀ(obj3, null);
                            }
                        }
                        r6.ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(r2.ᛶᛲᲁᲀ()));
                    } else {
                        r1.ᲈᛵᲇᛶ();
                        r6.ᛶᛲᲁᲀ(obj2, null);
                    }
                    return r6.ᲁᛵᲀᛵ();
                } catch (Throwable th2) {
                    r6.ᛱᛸᛷᛸ();
                    throw th2;
                }
            }
            if (andIncrement < ᲇᲈᛱᛵ()) {
                r1.ᲈᛵᲇᛶ();
            }
            r0 = this;
        }
    }

    @Override // yyds.ᛴᛱᛳᛱ
    public final void ᲇᛲᛲᛳ(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        ᲈᛵᲇᛶ(cancellationException, true);
    }

    public final int ᲇᛵᲀᛷ(ᛲᲀᛴᲀ r5, int i, Object obj, long j, Object obj2, boolean z) {
        r5.ᲁᛱᲇᛳ(i, obj);
        if (z) {
            return ᲀᲈᛳᲁ(r5, i, obj, j, obj2, z);
        }
        Object obj3 = r5.ᲁᲈᛳᛸ(i);
        if (obj3 == null) {
            if (ᛶᛴᛵᲁ(j)) {
                if (r5.ᛷᲈᛸᲀ(null, i, ᲁᛶᛸᛶ.ᛸᛲᛵᲁ)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (r5.ᛷᲈᛸᲀ(null, i, obj2)) {
                    return 2;
                }
            }
        } else if (obj3 instanceof ᲁᛳᛵᛶ) {
            r5.ᲁᛱᲇᛳ(i, null);
            if (ᲁᛵᛵᛶ(obj3, obj)) {
                r5.ᛲᛴᲁᛷ(i, ᲁᛶᛸᛶ.ᛸᛳᛱᛷ);
                return 0;
            }
            ᛸᛲᲈᛴ r4 = ᲁᛶᛸᛶ.ᛷᲈᛸᲀ;
            if (r5.ᲁᲈᲁᛶ.getAndSet((i << 1) + 1, r4) == r4) {
                return 5;
            }
            r5.ᛶᛲᲁᲀ(i, true);
            return 5;
        }
        return ᲀᲈᛳᲁ(r5, i, obj, j, obj2, z);
    }

    public final void ᲇᛸᛵᛶ(long j) {
        ᛲᲀᛴᲀ r0 = (ᛲᲀᛴᲀ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᛵᛷᛶ);
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j2 = ᛸᛳᛶᲁ;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(((long) this.ᛴᛱᛲᛵ) + longVolatile, this.ᲀᛵᛵᲁ())) {
                return;
            }
            this = this;
            if (unsafe.compareAndSwapLong(this, j2, longVolatile, 1 + longVolatile)) {
                long j3 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (r0.ᛸᛲᛵᲁ != j4) {
                    ᛲᲀᛴᲀ r1 = this.ᛲᛲᛸᲈ(j4, r0);
                    if (r1 != null) {
                        r0 = r1;
                    }
                }
                ᛲᲀᛴᲀ r6 = r0;
                if (this.ᛱᛸᛷᛸ(r6, i, longVolatile, null) != ᲁᛶᛸᛶ.ᛲᛴᲁᛷ || longVolatile < this.ᲇᲈᛱᛵ()) {
                    r6.ᲈᛵᲇᛶ();
                }
                r0 = r6;
            }
        }
    }

    public final long ᲇᲈᛱᛵ() {
        return ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(this, ᲈᛶᛱᛳ) & 1152921504606846975L;
    }

    public final Object ᲇᲈᛷᲈ(Object obj, ᛲᛲᛷ r3) {
        ᛶᛴᛲᛵ r2 = new ᛶᛴᛲᛵ(1, ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r3));
        r2.ᲈᛴᛱᲇ();
        r2.ᛷᲈᛸᲀ(new ᛴᲇᛴᛶ(ᛲᛴᲁᛷ()));
        Object obj2 = r2.ᲁᛵᲀᛵ();
        return obj2 == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj2 : ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    public final boolean ᲈᛴᛱᲇ() {
        long j = ᲀᛵᛵᲁ();
        return j == 0 || j == Long.MAX_VALUE;
    }

    public final boolean ᲈᛵᲇᛶ(Throwable th, boolean z) {
        boolean z2;
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Object objectVolatile;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        Unsafe unsafe4;
        long j4;
        long longVolatile3;
        if (z) {
            do {
                unsafe4 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                j4 = ᲈᛶᛱᛳ;
                longVolatile3 = unsafe4.getLongVolatile(this, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                ᛲᲀᛴᲀ r11 = ᲁᛶᛸᛶ.ᛶᛴᛵᲁ;
            } while (!unsafe4.compareAndSwapLong(this, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L));
        }
        ᛸᛲᲈᛴ r4 = ᲁᛶᛸᛶ.ᲁᛵᲀᛵ;
        while (true) {
            Unsafe unsafe5 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j5 = ᲁᲈᛳᛸ;
            if (unsafe5.compareAndSwapObject(this, j5, r4, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != r4) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                j3 = ᲈᛶᛱᛳ;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                j = ᲈᛶᛱᛳ;
                longVolatile = unsafe.getLongVolatile(this, j);
                int i = (int) (longVolatile >> 60);
                if (i == 0) {
                    j2 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        }
        ᛵᲇᛴᲇ();
        if (z2) {
            loop3: while (true) {
                Unsafe unsafe6 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                long j6 = ᛲᛴᲁᛷ;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                ᛸᛲᲈᛴ r5 = objectVolatile == null ? ᲁᛶᛸᛶ.ᛵᛷᛶ : ᲁᛶᛸᛶ.ᛸᛳᛶᲁ;
                do {
                    unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    if (unsafe2.compareAndSwapObject(this, ᛲᛴᲁᛷ, objectVolatile, r5)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                ᛶᛸᛵᛶ.ᛴᛱᛲᛵ(1, objectVolatile);
                ((ᲀᛸᲁᛱ) objectVolatile).ᲁᲈᲁᛶ(ᛷᲈᛸᲀ());
                return z2;
            }
        }
        return z2;
    }

    public final boolean ᲈᛶᛱᛳ(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i == 2) {
                ᛸᛲᛵᲁ(j & 1152921504606846975L);
                if (z) {
                    while (true) {
                        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        long j2 = ᛵᛷᛶ;
                        ᛲᲀᛴᲀ r0 = (ᛲᲀᛴᲀ) unsafe.getObjectVolatile(this, j2);
                        long j3 = ᲁᛱᲇᛳ();
                        if (ᲇᲈᛱᛵ() <= j3) {
                            break;
                        }
                        long j4 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ;
                        long j5 = j3 / j4;
                        if (r0.ᛸᛲᛵᲁ != j5 && (r0 = ᛲᛲᛸᲈ(j5, r0)) == null) {
                            if (((ᛲᲀᛴᲀ) unsafe.getObjectVolatile(this, j2)).ᛸᛲᛵᲁ < j5) {
                                break;
                            }
                        } else {
                            r0.ᲈᛵᲇᛶ();
                            int i2 = (int) (j3 % j4);
                            while (true) {
                                Object obj = r0.ᲁᲈᛳᛸ(i2);
                                if (obj != null && obj != ᲁᛶᛸᛶ.ᲇᛸᛵᛶ) {
                                    if (obj != ᲁᛶᛸᛶ.ᛸᛲᛵᲁ && (obj == ᲁᛶᛸᛶ.ᲀᛵᛵᲁ || obj == ᲁᛶᛸᛶ.ᲁᲈᛳᛸ || obj == ᲁᛶᛸᛶ.ᛸᛳᛱᛷ || obj == ᲁᛶᛸᛶ.ᲁᲈᲁᛶ || (obj != ᲁᛶᛸᛶ.ᛲᛲᛸᲈ && (obj == ᲁᛶᛸᛶ.ᛴᛱᛲᛵ || j3 != ᲁᛱᲇᛳ())))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (r0.ᛷᲈᛸᲀ(obj, i2, ᲁᛶᛸᛶ.ᲁᲈᲁᛶ)) {
                                    ᛴᛱᛲᛵ();
                                    break;
                                }
                            }
                            ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.compareAndSwapLong(this, ᛸᛳᛶᲁ, j3, j3 + 1);
                        }
                    }
                }
            } else {
                if (i != 3) {
                    ᛶᲀᲁᛲ.ᲇᛸᛵᛶ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "unexpected close status: "));
                    return false;
                }
                ᛲᲀᛴᲀ r12 = ᛸᛲᛵᲁ(j & 1152921504606846975L);
                Object obj2 = null;
                loop0: do {
                    for (int i3 = ᲁᛶᛸᛶ.ᲈᛵᲇᛶ - 1; -1 < i3; i3--) {
                        long j6 = (r12.ᛸᛲᛵᲁ * ((long) ᲁᛶᛸᛶ.ᲈᛵᲇᛶ)) + ((long) i3);
                        while (true) {
                            Object obj3 = r12.ᲁᲈᛳᛸ(i3);
                            if (obj3 == ᲁᛶᛸᛶ.ᛸᛳᛱᛷ) {
                                break loop0;
                            }
                            if (obj3 != ᲁᛶᛸᛶ.ᛸᛲᛵᲁ) {
                                if (obj3 != ᲁᛶᛸᛶ.ᲇᛸᛵᛶ && obj3 != null) {
                                    if (!(obj3 instanceof ᲁᛳᛵᛶ) && !(obj3 instanceof ᛴᛱᛱᲀ)) {
                                        ᛸᛲᲈᛴ r7 = ᲁᛶᛸᛶ.ᛲᛲᛸᲈ;
                                        if (obj3 == r7 || obj3 == ᲁᛶᛸᛶ.ᛴᛱᛲᛵ) {
                                            break loop0;
                                        }
                                        if (obj3 != r7) {
                                            break;
                                        }
                                    } else {
                                        if (j6 < ᲁᛱᲇᛳ()) {
                                            break loop0;
                                        }
                                        ᲁᛳᛵᛶ r8 = obj3 instanceof ᛴᛱᛱᲀ ? ((ᛴᛱᛱᲀ) obj3).ᛶᛴᛵᲁ : (ᲁᛳᛵᛶ) obj3;
                                        if (r12.ᛷᲈᛸᲀ(obj3, i3, ᲁᛶᛸᛶ.ᲁᲈᛳᛸ)) {
                                            obj2 = ᛵᛳᲁᲈ.ᛸᛴᲈᛳ(obj2, r8);
                                            r12.ᲁᛱᲇᛳ(i3, null);
                                            r12.ᛸᛳᛱᛷ();
                                            break;
                                        }
                                    }
                                } else {
                                    if (r12.ᛷᲈᛸᲀ(obj3, i3, ᲁᛶᛸᛶ.ᲁᲈᛳᛸ)) {
                                        r12.ᛸᛳᛱᛷ();
                                        break;
                                    }
                                }
                            } else {
                                if (j6 < ᲁᛱᲇᛳ()) {
                                    break loop0;
                                }
                                if (r12.ᛷᲈᛸᲀ(obj3, i3, ᲁᛶᛸᛶ.ᲁᲈᛳᛸ)) {
                                    r12.ᲁᛱᲇᛳ(i3, null);
                                    r12.ᛸᛳᛱᛷ();
                                    break;
                                }
                            }
                        }
                    }
                    r12 = (ᛲᲀᛴᲀ) ((ᲁᛵᛳᲁ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r12, ᲁᛵᛳᲁ.ᲈᛵᲇᛶ));
                } while (r12 != null);
                if (obj2 != null) {
                    if (obj2 instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) obj2;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            ᛲᲀᛳᛶ((ᲁᛳᛵᛶ) arrayList.get(size), false);
                        }
                    } else {
                        ᛲᲀᛳᛶ((ᲁᛳᛵᛶ) obj2, false);
                    }
                }
            }
            return true;
        }
        return false;
    }
}

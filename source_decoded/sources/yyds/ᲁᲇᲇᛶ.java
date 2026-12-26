package yyds;

import java.util.ArrayList;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲇᲇᛶ implements ᛳᛱᛱᲈ {
    public static final /* synthetic */ long ᛲᛲᛸᲈ;
    public static final /* synthetic */ long ᛸᛳᛱᛷ;
    public static final /* synthetic */ long ᲁᲈᲁᛶ;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;
    public final ᛱᛸᛶᛶ ᛴᛱᛲᛵ;

    static {
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        ᲁᲈᲁᛶ = unsafe.objectFieldOffset(ᲁᲇᲇᛶ.class.getDeclaredField("_isCompleting$volatile"));
        ᛸᛳᛱᛷ = unsafe.objectFieldOffset(ᲁᲇᲇᛶ.class.getDeclaredField("_rootCause$volatile"));
        ᛲᛲᛸᲈ = unsafe.objectFieldOffset(ᲁᲇᲇᛶ.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public ᲁᲇᲇᛶ(ᛱᛸᛶᛶ r1, Throwable th) {
        this.ᛴᛱᛲᛵ = r1;
        this._rootCause$volatile = th;
    }

    public final String toString() {
        return "Finishing[cancelling=" + ᲇᛸᛵᛶ() + ", completing=" + ᛴᛱᛲᛵ() + ", rootCause=" + ᲇᛲᛲᛳ() + ", exceptions=" + ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᛲᛲᛸᲈ) + ", list=" + this.ᛴᛱᛲᛵ + ']';
    }

    public final ArrayList ᛲᛲᛸᲈ(Throwable th) {
        ArrayList arrayList;
        Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
        long j = ᛲᛲᛸᲈ;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if (objectVolatile == null) {
            arrayList = new ArrayList(4);
        } else if (objectVolatile instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objectVolatile);
            arrayList = arrayList2;
        } else {
            if (!(objectVolatile instanceof ArrayList)) {
                ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(objectVolatile, "State is ");
                return null;
            }
            arrayList = (ArrayList) objectVolatile;
        }
        Throwable th2 = ᲇᛲᛲᛳ();
        if (th2 != null) {
            arrayList.add(0, th2);
        }
        if (th != null && !th.equals(th2)) {
            arrayList.add(th);
        }
        unsafe.putObjectVolatile(this, j, ᛵᛳᲁᲈ.ᲀᛵᛵᲁ);
        return arrayList;
    }

    public final boolean ᛴᛱᛲᛵ() {
        return ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(this, ᲁᲈᲁᛶ) != 0;
    }

    public final void ᛶᛴᛵᲁ(Throwable th) {
        Throwable th2 = ᲇᛲᛲᛳ();
        if (th2 == null) {
            ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.putObjectVolatile(this, ᛸᛳᛱᛷ, th);
            return;
        }
        if (th != th2) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛲᛲᛸᲈ;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(this, j, th);
                return;
            }
            if (!(objectVolatile instanceof Throwable)) {
                if (objectVolatile instanceof ArrayList) {
                    ((ArrayList) objectVolatile).add(th);
                    return;
                } else {
                    ᛱᛶᲁᛸ.ᛷᲈᛸᲀ(objectVolatile, "State is ");
                    return;
                }
            }
            if (th == objectVolatile) {
                return;
            }
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(objectVolatile);
            arrayList.add(th);
            unsafe.putObjectVolatile(this, j, arrayList);
        }
    }

    @Override // yyds.ᛳᛱᛱᲈ
    public final ᛱᛸᛶᛶ ᛸᛲᛵᲁ() {
        return this.ᛴᛱᛲᛵ;
    }

    public final Throwable ᲇᛲᛲᛳ() {
        return (Throwable) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᛸᛳᛱᛷ);
    }

    public final boolean ᲇᛸᛵᛶ() {
        return ᲇᛲᛲᛳ() != null;
    }

    @Override // yyds.ᛳᛱᛱᲈ
    public final boolean ᲈᛵᲇᛶ() {
        return ᲇᛲᛲᛳ() == null;
    }
}

package yyds;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᲁᲇᛱ extends ᲁᛵᛳᲁ implements ᛶᛸᛶᛴ {
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long ᛸᛲᛵᲁ;
    public static final /* synthetic */ AtomicIntegerFieldUpdater ᲇᛸᛵᛶ = AtomicIntegerFieldUpdater.newUpdater(ᛱᲁᲇᛱ.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long ᛴᛱᛲᛵ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᛱᲁᲇᛱ.class.getDeclaredField("cleanedAndPointers$volatile"));

    public ᛱᲁᲇᛱ(long j, ᛱᲁᲇᛱ r3, int i) {
        super(r3);
        this.ᛸᛲᛵᲁ = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    public abstract int ᛲᛲᛸᲈ();

    public final boolean ᛴᛱᛲᛵ() {
        return ᲇᛸᛵᛶ.addAndGet(this, -65536) == ᛲᛲᛸᲈ() && ᲇᛲᛲᛳ() != null;
    }

    @Override // yyds.ᲁᛵᛳᲁ
    public final boolean ᛸᛲᛵᲁ() {
        return ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getIntVolatile(this, ᛴᛱᛲᛵ) == ᛲᛲᛸᲈ() && ᲇᛲᛲᛳ() != null;
    }

    public final void ᛸᛳᛱᛷ() {
        if (ᲇᛸᛵᛶ.incrementAndGet(this) == ᛲᛲᛸᲈ()) {
            ᲇᛸᛵᛶ();
        }
    }

    public final boolean ᲀᛵᛵᲁ() {
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛴᛱᛲᛵ;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.ᛲᛲᛸᲈ() && this.ᲇᛲᛲᛳ() != null) {
                return false;
            }
            ᛱᲁᲇᛱ r1 = this;
            if (unsafe.compareAndSwapInt(r1, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = r1;
        }
    }

    public abstract void ᲁᲈᲁᛶ(int i, ᲁᲇᛷᛱ r2);
}

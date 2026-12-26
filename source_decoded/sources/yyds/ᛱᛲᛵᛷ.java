package yyds;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛱᛲᛵᛷ {
    public static final /* synthetic */ long ᛶᛴᛵᲁ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᛱᛲᛵᛷ.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new ᲈᲈᛴᲇ(8, false);

    public final boolean ᛶᛴᛵᲁ(Runnable runnable) {
        ᛱᛲᛵᛷ r4;
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛶᛴᛵᲁ;
            ᲈᲈᛴᲇ r7 = (ᲈᲈᛴᲇ) unsafe.getObjectVolatile(this, j);
            int i = r7.ᛶᛴᛵᲁ(runnable);
            if (i == 0) {
                return true;
            }
            if (i == 1) {
                ᲈᲈᛴᲇ r8 = r7.ᲇᛲᛲᛳ();
                while (true) {
                    Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    r4 = this;
                    if (unsafe2.compareAndSwapObject(r4, ᛶᛴᛵᲁ, r7, r8) || unsafe2.getObjectVolatile(r4, j) != r7) {
                        break;
                    }
                    this = r4;
                }
            } else {
                if (i == 2) {
                    return false;
                }
                r4 = this;
            }
            this = r4;
        }
    }

    public final Object ᛸᛲᛵᲁ() {
        ᛱᛲᛵᛷ r4;
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛶᛴᛵᲁ;
            ᲈᲈᛴᲇ r7 = (ᲈᲈᛴᲇ) unsafe.getObjectVolatile(this, j);
            Object obj = r7.ᛸᛲᛵᲁ();
            if (obj != ᲈᲈᛴᲇ.ᲇᛸᛵᛶ) {
                return obj;
            }
            ᲈᲈᛴᲇ r8 = r7.ᲇᛲᛲᛳ();
            while (true) {
                r4 = this;
                if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.compareAndSwapObject(r4, ᛶᛴᛵᲁ, r7, r8) || ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r4, j) != r7) {
                    break;
                }
                this = r4;
            }
            this = r4;
        }
    }

    public final int ᲇᛲᛲᛳ() {
        ᲈᲈᛴᲇ r4 = (ᲈᲈᛴᲇ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᛶᛴᛵᲁ);
        r4.getClass();
        long longVolatile = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getLongVolatile(r4, ᲈᲈᛴᲇ.ᛲᛲᛸᲈ);
        return (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile))) & 1073741823;
    }

    public final void ᲈᛵᲇᛶ() {
        ᛱᛲᛵᛷ r4;
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᛶᛴᛵᲁ;
            ᲈᲈᛴᲇ r7 = (ᲈᲈᛴᲇ) unsafe.getObjectVolatile(this, j);
            if (r7.ᲈᛵᲇᛶ()) {
                return;
            }
            ᲈᲈᛴᲇ r8 = r7.ᲇᛲᛲᛳ();
            while (true) {
                r4 = this;
                if (ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.compareAndSwapObject(r4, ᛶᛴᛵᲁ, r7, r8) || ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(r4, j) != r7) {
                    break;
                } else {
                    this = r4;
                }
            }
            this = r4;
        }
    }
}

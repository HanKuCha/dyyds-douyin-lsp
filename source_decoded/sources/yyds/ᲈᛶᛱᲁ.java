package yyds;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛶᛱᲁ extends ᛶᛷᛴᲈ implements ᛳᛸᲈᛴ, ᛳᛱᛱᲈ {
    public ᛱᲈᲀᲈ ᛸᛳᛱᛷ;

    @Override // yyds.ᛶᛷᛴᲈ
    public final String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append('@');
        sb.append(ᛳᛲᛵᲁ.ᛷᲈᛸᲀ(this));
        sb.append("[job@");
        ᛱᲈᲀᲈ r2 = this.ᛸᛳᛱᛷ;
        if (r2 == null) {
            r2 = null;
        }
        sb.append(ᛳᛲᛵᲁ.ᛷᲈᛸᲀ(r2));
        sb.append(']');
        return sb.toString();
    }

    public abstract void ᛶᛲᲁᲀ(Throwable th);

    @Override // yyds.ᛳᛸᲈᛴ
    public final void ᛶᛴᛵᲁ() {
        ᲈᛶᛱᲁ r2;
        Unsafe unsafe;
        long j;
        ᛱᲈᲀᲈ r0 = this.ᛸᛳᛱᛷ;
        if (r0 == null) {
            r0 = null;
        }
        ᛱᲈᲀᲈ r3 = r0;
        while (true) {
            Object obj = r3.ᲇᛱᲈᛵ();
            if (obj instanceof ᲈᛶᛱᲁ) {
                if (obj != this) {
                    return;
                }
                ᲀᛱᛶᛸ r6 = ᛵᛳᲁᲈ.ᲁᲈᛳᛸ;
                do {
                    unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    j = ᛱᲈᲀᲈ.ᛲᛲᛸᲈ;
                    if (unsafe.compareAndSwapObject(r3, j, obj, r6)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(r3, j) == obj);
            } else {
                if (!(obj instanceof ᛳᛱᛱᲈ) || ((ᛳᛱᛱᲈ) obj).ᛸᛲᛵᲁ() == null) {
                    return;
                }
                while (true) {
                    Object obj2 = this.ᲁᲈᲁᛶ();
                    if (obj2 instanceof ᛶᲀᛶᲁ) {
                        return;
                    }
                    if (obj2 == this) {
                        return;
                    }
                    ᛶᛷᛴᲈ r1 = (ᛶᛷᛴᲈ) obj2;
                    r1.getClass();
                    Unsafe unsafe2 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                    long j2 = ᛶᛷᛴᲈ.ᲁᲈᲁᛶ;
                    ᛶᲀᛶᲁ r4 = (ᛶᲀᛶᲁ) unsafe2.getObjectVolatile(r1, j2);
                    if (r4 == null) {
                        r4 = new ᛶᲀᛶᲁ(r1);
                        unsafe2.putObjectVolatile(r1, j2, r4);
                    }
                    ᛶᲀᛶᲁ r7 = r4;
                    while (true) {
                        Unsafe unsafe3 = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
                        long j3 = ᛶᛷᛴᲈ.ᛴᛱᛲᛵ;
                        r2 = this;
                        if (unsafe3.compareAndSwapObject(r2, j3, obj2, r7)) {
                            r1.ᛴᛱᛲᛵ();
                            return;
                        } else if (unsafe3.getObjectVolatile(r2, j3) != obj2) {
                            break;
                        } else {
                            this = r2;
                        }
                    }
                    this = r2;
                }
            }
        }
    }

    @Override // yyds.ᛳᛱᛱᲈ
    public final ᛱᛸᛶᛶ ᛸᛲᛵᲁ() {
        return null;
    }

    public boolean ᲁᲈᛳᛸ() {
        return false;
    }

    @Override // yyds.ᛳᛱᛱᲈ
    public final boolean ᲈᛵᲇᛶ() {
        return true;
    }
}

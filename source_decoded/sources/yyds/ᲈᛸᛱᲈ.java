package yyds;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛸᛱᲈ extends ᲁᛸᛸᲀ {
    public static final /* synthetic */ long ᲀᛵᛵᲁ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᲈᛸᛱᲈ.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // yyds.ᲁᛸᛸᲀ, yyds.ᛱᲈᲀᲈ
    public final void ᛸᛴᲈᛳ(Object obj) {
        while (true) {
            Unsafe unsafe = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ;
            long j = ᲀᛵᛵᲁ;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile != 1) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Already resumed");
                    return;
                } else {
                    ᛴᛸᛳᛶ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛳᛶᲁ(obj), ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(this.ᛸᛳᛱᛷ));
                    return;
                }
            }
            ᲈᛸᛱᲈ r1 = this;
            if (unsafe.compareAndSwapInt(r1, j, 0, 2)) {
                return;
            } else {
                this = r1;
            }
        }
    }

    @Override // yyds.ᲁᛸᛸᲀ, yyds.ᛱᲈᲀᲈ
    public final void ᲁᛵᲀᛵ(Object obj) {
        ᛸᛴᲈᛳ(obj);
    }
}

package yyds;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛳᲈᛵ extends ᲈᛶᛱᲁ {
    public static final /* synthetic */ long ᛶᛲᲁᲀ = ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.objectFieldOffset(ᲇᛳᲈᛵ.class.getDeclaredField("_disposer$volatile"));
    private volatile /* synthetic */ Object _disposer$volatile;
    public ᛳᛸᲈᛴ ᛷᲈᛸᲀ;
    public final ᛶᛴᛲᛵ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲀᲁᛷᲈ ᲁᲈᛳᛸ;

    public ᲇᛳᲈᛵ(ᲀᲁᛷᲈ r1, ᛶᛴᛲᛵ r2) {
        this.ᲁᲈᛳᛸ = r1;
        this.ᲀᛵᛵᲁ = r2;
    }

    @Override // yyds.ᲈᛶᛱᲁ
    public final void ᛶᛲᲁᲀ(Throwable th) {
        ᛶᛴᛲᛵ r1 = this.ᲀᛵᛵᲁ;
        if (th != null) {
            ᛸᛲᲈᛴ r5 = r1.ᛵᛸᛵᛴ(new ᲈᛸᛷᛶ(th, false), null);
            if (r5 != null) {
                r1.ᛵᲇᛴᲇ(r5);
                ᛳᛲᛶᛶ r4 = (ᛳᛲᛶᛶ) ᛲᛷᲀᛷ.ᛶᛴᛵᲁ.getObjectVolatile(this, ᛶᛲᲁᲀ);
                if (r4 != null) {
                    r4.ᲈᛵᲇᛶ();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ᲀᲁᛷᲈ.ᲈᛵᲇᛶ;
        ᲀᲁᛷᲈ r6 = this.ᲁᲈᛳᛸ;
        if (atomicIntegerFieldUpdater.decrementAndGet(r6) == 0) {
            ᛵᛶᛱᲀ[] r7 = r6.ᛶᛴᛵᲁ;
            ArrayList arrayList = new ArrayList(r7.length);
            for (ᛵᛶᛱᲀ r0 : r7) {
                arrayList.add(r0.ᛴᛱᛲᛵ());
            }
            r1.ᛷᲈᛸᲀ(arrayList);
        }
    }
}

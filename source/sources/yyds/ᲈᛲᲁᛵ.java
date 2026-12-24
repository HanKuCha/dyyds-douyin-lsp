package yyds;

import android.view.View;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛲᲁᛵ extends ᲈᲇᛱᲀ {
    public final /* synthetic */ EnumMap ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛸᛲᲁᲀ ᛷᲈᛸᲀ;
    public final /* synthetic */ AtomicBoolean ᲀᛵᛵᲁ;
    public final /* synthetic */ ArrayList ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲈᛲᲁᛵ(ᲀᲁᛳᛶ r1, AtomicBoolean atomicBoolean, ᛸᛲᲁᲀ r3, ArrayList arrayList, EnumMap enumMap) {
        super(r1);
        this.ᲀᛵᛵᲁ = atomicBoolean;
        this.ᛷᲈᛸᲀ = r3;
        this.ᲁᲈᛳᛸ = arrayList;
        this.ᛶᛲᲁᲀ = enumMap;
    }

    @Override // yyds.ᲈᲇᛱᲀ
    public final void ᛸᛳᛱᛷ(ᛱᛴᲀᲁ r3, View view, ᛷᛵᲇᛴ r5) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-348824903618560L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-348854968389632L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-348863558324224L);
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᛵᲇᛴᲇ(view);
        if (this.ᲀᛵᛵᲁ.compareAndSet(false, true)) {
            ᛷᛷᛵᛶ r4 = ᛷᛷᛵᛶ.ᛶᛴᛵᲁ;
            ᛷᛷᛵᛶ.ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ);
        }
        Iterator it = this.ᲁᲈᛳᛸ.iterator();
        while (it.hasNext()) {
            ᛴᛶᛲᲀ.ᲁᛵᛵᛶ(this.ᛶᛲᲁᲀ, (ᲇᲈᲁᲈ) it.next());
        }
    }
}

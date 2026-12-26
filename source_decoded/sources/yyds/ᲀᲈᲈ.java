package yyds;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᲈ implements ᲁᛸᛴᲀ {
    public final /* synthetic */ ᛶᛲᛲᛶ ᛶᛴᛵᲁ;

    public ᲀᲈᲈ(ᛶᛲᛲᛶ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // yyds.ᲁᛸᛴᲀ
    public final void ᛶᛴᛵᲁ(boolean z) {
        ArrayList arrayList;
        ᲀᛵᛴᛶ.ᛴᛱᛲᛵ();
        synchronized (this.ᛶᛴᛵᲁ) {
            arrayList = new ArrayList((HashSet) this.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ᲁᛸᛴᲀ) it.next()).ᛶᛴᛵᲁ(z);
        }
    }
}

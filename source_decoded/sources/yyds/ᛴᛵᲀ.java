package yyds;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᲀ extends ᲈᛳᛲᛸ {
    public final ᲈᛶᛲᛴ ᛴᛱᛲᛵ;

    public ᛴᛵᲀ(ᲈᛶᛲᛴ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final boolean ᛲᛲᛸᲈ() {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.size() == 1;
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final void ᛶᛴᛵᲁ(String str, ᲈᲇᲁᛴ r4, Object obj, ᛱᛵᛵᛵ r6) {
        List list = this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
        if (ᲀᛵᛵᲁ(str, obj, r6)) {
            if (list.size() == 1) {
                ᲇᛲᛲᛳ(((Integer) list.get(0)).intValue(), str, obj, r6);
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ᲇᛲᛲᛳ(((Integer) it.next()).intValue(), str, obj, r6);
            }
        }
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final String ᲈᛵᲇᛶ() {
        return this.ᛴᛱᛲᛵ.toString();
    }
}

package yyds;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛸᲈᛴ extends ᛷᲈᛱᲇ {
    public final List ᛴᛱᛲᛵ;

    public ᲇᛸᲈᛴ(ᛱᲈᛲᛶ r1) {
        this.ᛴᛱᛲᛵ = Collections.singletonList(r1);
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final boolean ᛲᛲᛸᲈ() {
        return false;
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final void ᛶᛴᛵᲁ(String str, ᲈᲇᲁᛴ r6, Object obj, ᛱᛵᛵᛵ r8) {
        ᛷᛷᛴᲈ r7 = r8.ᛶᛴᛵᲁ;
        Object obj2 = r8.ᲇᛸᛵᛶ;
        ᛶᲀᛸᛱ r1 = r7.ᛶᛴᛵᲁ;
        if (obj instanceof Map) {
            if (ᲀᛵᛵᲁ(obj, obj2, r7, r8)) {
                boolean z = ᲇᛸᛵᛶ();
                ᲇᛴᛷ r0 = ᲈᲇᲁᛴ.ᛲᛲᛸᲈ;
                if (z) {
                    r8.ᛶᛴᛵᲁ(str, r0, obj);
                    return;
                } else {
                    ᛸᛳᛱᛷ().ᛶᛴᛵᲁ(str, r0, obj, r8);
                    return;
                }
            }
            return;
        }
        if (!(obj instanceof List)) {
            if (ᲁᲈᲁᛶ()) {
                throw new ᲁᛸᲇᛶ(String.format("Filter: %s can not be applied to primitives. Current context is: %s", toString(), obj));
            }
            return;
        }
        Iterator it = r1.ᛲᲀᛳᛶ(obj).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (ᲀᛵᛵᲁ(it.next(), obj2, r7, r8)) {
                ᲇᛲᛲᛳ(i, str, obj, r8);
            }
            i++;
        }
    }

    public final boolean ᲀᛵᛵᲁ(Object obj, Object obj2, ᛷᛷᛴᲈ r4, ᛱᛵᛵᛵ r5) {
        ᲈᛱᛶ r0 = new ᲈᛱᛶ(obj, obj2, r4, r5.ᛴᛱᛲᛵ);
        Iterator it = this.ᛴᛱᛲᛵ.iterator();
        while (it.hasNext()) {
            try {
                if (!((ᛶᲈᛷᛴ) it.next()).ᛶᛴᛵᲁ(r0)) {
                    return false;
                }
            } catch (ᲁᛸᲇᛶ unused) {
            }
        }
        return true;
    }

    @Override // yyds.ᛷᲈᛱᲇ
    public final String ᲈᛵᲇᛶ() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < this.ᛴᛱᛲᛵ.size(); i++) {
            if (i != 0) {
                sb.append(",");
            }
            sb.append("?");
        }
        sb.append("]");
        return sb.toString();
    }

    public ᲇᛸᲈᛴ(ArrayList arrayList) {
        this.ᛴᛱᛲᛵ = arrayList;
    }
}

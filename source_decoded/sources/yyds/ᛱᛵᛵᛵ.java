package yyds;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᛵᛵ {
    public final boolean ᛲᛲᛸᲈ;
    public final ᛷᛷᛴᲈ ᛶᛴᛵᲁ;
    public final ᛳᛷᲈᛵ ᛸᛲᛵᲁ;
    public final Object ᲇᛲᛲᛳ;
    public final Object ᲇᛸᛵᛶ;
    public final Object ᲈᛵᲇᛶ;
    public final HashMap ᛴᛱᛲᛵ = new HashMap();
    public int ᲁᲈᲁᛶ = 0;

    public ᛱᛵᛵᛵ(ᛳᛷᲈᛵ r2, Object obj, ᛷᛷᛴᲈ r4) {
        ᛵᛳᲁᲈ.ᛵᲇᛴᲇ(obj, "root can not be null");
        ᛵᛳᲁᲈ.ᛵᲇᛴᲇ(r4, "configuration can not be null");
        this.ᛸᛲᛵᲁ = r2;
        this.ᲇᛸᛵᛶ = obj;
        this.ᛶᛴᛵᲁ = r4;
        ((ᛸᲈᲈᲀ) r4.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ).getClass();
        this.ᲈᛵᲇᛶ = new ᛲᲈᲇᛲ();
        this.ᲇᛲᛲᛳ = new ᛲᲈᲇᛲ();
        this.ᛲᛲᛸᲈ = r4.ᲇᛲᛲᛳ.contains(ᲀᲇᛷᛷ.ᛸᛳᛱᛷ);
    }

    public final void ᛶᛴᛵᲁ(String str, ᲈᲇᲁᛴ r5, Object obj) {
        ᛷᛷᛴᲈ r6 = this.ᛶᛴᛵᲁ;
        r6.ᛶᛴᛵᲁ.ᛳᲈᲁᛲ(this.ᲈᛵᲇᛶ, this.ᲁᲈᲁᛶ, obj);
        r6.ᛶᛴᛵᲁ.ᛳᲈᲁᛲ(this.ᲇᛲᛲᛳ, this.ᲁᲈᲁᛶ, str);
        this.ᲁᲈᲁᛶ++;
        Collection collection = r6.ᛸᛲᛵᲁ;
        if (collection.isEmpty()) {
            return;
        }
        Iterator it = collection.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        }
    }

    public final Object ᲇᛲᛲᛳ(boolean z) {
        ᛴᲇᛸᲁ r4 = this.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ;
        boolean z2 = r4.ᛴᛱᛲᛵ();
        Object obj = this.ᲈᛵᲇᛶ;
        if (!z2) {
            return obj;
        }
        if (this.ᲁᲈᲁᛶ != 0) {
            int i = this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.ᲈᛶᛱᛳ(obj);
            if (i <= 0) {
                return null;
            }
            return ((List) obj).get(i - 1);
        }
        if (this.ᛲᛲᛸᲈ) {
            return null;
        }
        throw new ᛶᲈᛲᲁ("No results for path: " + r4.toString());
    }

    public final ArrayList ᲈᛵᲇᛶ() {
        ArrayList arrayList = new ArrayList();
        if (this.ᲁᲈᲁᛶ > 0) {
            Iterator it = this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.ᛲᲀᛳᛶ(this.ᲇᛲᛲᛳ).iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
        }
        return arrayList;
    }
}

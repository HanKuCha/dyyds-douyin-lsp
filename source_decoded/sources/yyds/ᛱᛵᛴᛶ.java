package yyds;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᛴᛶ {
    public static final ᛶᛳᛶᛶ ᲁᲈᲁᛶ = new ᛶᛳᛶᛶ();
    public int ᛲᛲᛸᲈ;
    public final ᛶᲀᛸᛱ ᛶᛴᛵᲁ;
    public List ᲇᛸᛵᛶ;
    public final ᛸᛴᲇ ᲈᛵᲇᛶ;
    public final CopyOnWriteArrayList ᛸᛲᛵᲁ = new CopyOnWriteArrayList();
    public List ᛴᛱᛲᛵ = Collections.EMPTY_LIST;
    public final ᛶᛳᛶᛶ ᲇᛲᛲᛳ = ᲁᲈᲁᛶ;

    public ᛱᛵᛴᛶ(ᛶᲀᛸᛱ r2, ᛸᛴᲇ r3) {
        this.ᛶᛴᛵᲁ = r2;
        this.ᲈᛵᲇᛶ = r3;
    }

    public final void ᛶᛴᛵᲁ(ᲀᛲᛳᲁ r2) {
        Iterator it = this.ᛸᛲᛵᲁ.iterator();
        while (it.hasNext()) {
            ᲈᛵᛶᛴ r0 = ((ᲀᛲᛳᛷ) it.next()).ᛶᛴᛵᲁ;
        }
        if (r2 != null) {
            r2.run();
        }
    }

    public final void ᲈᛵᲇᛶ(List list, ᲀᛲᛳᲁ r9) {
        int i = this.ᛲᛲᛸᲈ + 1;
        this.ᛲᛲᛸᲈ = i;
        List list2 = this.ᲇᛸᛵᛶ;
        if (list == list2) {
            if (r9 != null) {
                r9.run();
                return;
            }
            return;
        }
        ᛶᲀᛸᛱ r1 = this.ᛶᛴᛵᲁ;
        if (list == null) {
            int size = list2.size();
            this.ᲇᛸᛵᛶ = null;
            this.ᛴᛱᛲᛵ = Collections.EMPTY_LIST;
            r1.ᲈᛴᛱᲇ(0, size);
            ᛶᛴᛵᲁ(r9);
            return;
        }
        if (list2 != null) {
            ((ExecutorService) this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ).execute(new ᲁᲈᛷᛶ(this, list2, list, i, r9));
            return;
        }
        this.ᲇᛸᛵᛶ = list;
        this.ᛴᛱᛲᛵ = Collections.unmodifiableList(list);
        r1.ᛸᛴᲈᛳ(0, list.size());
        ᛶᛴᛵᲁ(r9);
    }
}

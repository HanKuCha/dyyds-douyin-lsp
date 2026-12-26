package yyds;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᛲᛵ implements ᛴᛴᲁᛲ, ᲁᛴᲁᛱ {
    public final ᛸᲀᲈᛷ ᛲᛲᛸᲈ;
    public final ArrayList ᛴᛱᛲᛵ;
    public List ᛷᲈᛸᲀ;
    public ᲁᛱᲀᛳ ᛸᛳᛱᛷ;
    public ᲁᛴᲁᛱ ᲀᛵᛵᲁ;
    public boolean ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;

    public ᲁᛸᛲᛵ(ArrayList arrayList, ᛸᲀᲈᛷ r2) {
        this.ᛲᛲᛸᲈ = r2;
        if (arrayList.isEmpty()) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Must not be empty.");
            throw null;
        }
        this.ᛴᛱᛲᛵ = arrayList;
        this.ᲁᲈᲁᛶ = 0;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void cancel() {
        this.ᲁᲈᛳᛸ = true;
        Iterator it = this.ᛴᛱᛲᛵ.iterator();
        while (it.hasNext()) {
            ((ᛴᛴᲁᛲ) it.next()).cancel();
        }
    }

    public final void ᛲᛲᛸᲈ() {
        if (this.ᲁᲈᛳᛸ) {
            return;
        }
        if (this.ᲁᲈᲁᛶ < this.ᛴᛱᛲᛵ.size() - 1) {
            this.ᲁᲈᲁᛶ++;
            ᛸᛲᛵᲁ(this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ);
        } else {
            ᲀᛵᛴᛶ.ᛸᛳᛱᛷ(this.ᛷᲈᛸᲀ);
            this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ(new ᛳᲈᲇᛶ("Fetch failed", new ArrayList(this.ᛷᲈᛸᲀ)));
        }
    }

    @Override // yyds.ᲁᛴᲁᛱ
    public final void ᛴᛱᛲᛵ(Object obj) {
        if (obj != null) {
            this.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ(obj);
        } else {
            ᛲᛲᛸᲈ();
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final Class ᛶᛴᛵᲁ() {
        return ((ᛴᛴᲁᛲ) this.ᛴᛱᛲᛵ.get(0)).ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᛸᛲᛵᲁ(ᲁᛱᲀᛳ r2, ᲁᛴᲁᛱ r3) {
        this.ᛸᛳᛱᛷ = r2;
        this.ᲀᛵᛵᲁ = r3;
        this.ᛷᲈᛸᲀ = (List) this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ();
        ((ᛴᛴᲁᛲ) this.ᛴᛱᛲᛵ.get(this.ᲁᲈᲁᛶ)).ᛸᛲᛵᲁ(r2, this);
        if (this.ᲁᲈᛳᛸ) {
            cancel();
        }
    }

    @Override // yyds.ᲁᛴᲁᛱ
    public final void ᲇᛲᛲᛳ(Exception exc) {
        List list = this.ᛷᲈᛸᲀ;
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(list, "Argument must not be null");
        list.add(exc);
        ᛲᛲᛸᲈ();
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final int ᲇᛸᛵᛶ() {
        return ((ᛴᛴᲁᛲ) this.ᛴᛱᛲᛵ.get(0)).ᲇᛸᛵᛶ();
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᲈᛵᲇᛶ() {
        List list = this.ᛷᲈᛸᲀ;
        if (list != null) {
            this.ᛲᛲᛸᲈ.ᲇᛵᲀᛷ(list);
        }
        this.ᛷᲈᛸᲀ = null;
        Iterator it = this.ᛴᛱᛲᛵ.iterator();
        while (it.hasNext()) {
            ((ᛴᛴᲁᛲ) it.next()).ᲈᛵᲇᛶ();
        }
    }
}

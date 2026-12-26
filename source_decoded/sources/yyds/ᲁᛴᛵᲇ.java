package yyds;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛴᛵᲇ extends ᛷᛳᲈᛲ implements Iterable {
    public final ArrayList ᛴᛱᛲᛵ = new ArrayList();

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof ᲁᛴᛵᲇ) && ((ᲁᛴᛵᲇ) obj).ᛴᛱᛲᛵ.equals(this.ᛴᛱᛲᛵ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.ᛴᛱᛲᛵ.iterator();
    }

    @Override // yyds.ᛷᛳᲈᛲ
    public final int ᛶᛴᛵᲁ() {
        return ᛸᛲᛵᲁ().ᛶᛴᛵᲁ();
    }

    public final ᛷᛳᲈᛲ ᛸᛲᛵᲁ() {
        ArrayList arrayList = this.ᛴᛱᛲᛵ;
        int size = arrayList.size();
        if (size == 1) {
            return (ᛷᛳᲈᛲ) arrayList.get(0);
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(size, "Array must have size 1, but has size "));
        return null;
    }

    @Override // yyds.ᛷᛳᲈᛲ
    public final String ᲇᛲᛲᛳ() {
        return ᛸᛲᛵᲁ().ᲇᛲᛲᛳ();
    }
}

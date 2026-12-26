package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛸᲇᛶ implements Iterator, ᛸᛱᛳᛸ {
    public Iterator ᛲᛲᛸᲈ;
    public final Iterator ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛶᛱᛸᲇ ᛸᛳᛱᛷ;
    public byte ᲁᲈᲁᛶ;

    public ᛴᛸᲇᛶ(ᛶᛱᛸᲇ r1) {
        this.ᛸᛳᛱᛷ = r1;
        this.ᛴᛱᛲᛵ = r1.ᛶᛴᛵᲁ.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.ᲁᲈᲁᛶ;
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        return ᛶᛴᛵᲁ();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.ᲁᲈᲁᛶ;
        if (b == 2) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        if (b != 0 || ᛶᛴᛵᲁ()) {
            this.ᲁᲈᲁᛶ = (byte) 0;
            return this.ᛲᛲᛸᲈ.next();
        }
        ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean ᛶᛴᛵᲁ() {
        Iterator it;
        Iterator it2 = this.ᛲᛲᛸᲈ;
        if (it2 != null && it2.hasNext()) {
            this.ᲁᲈᲁᛶ = (byte) 1;
            return true;
        }
        do {
            Iterator it3 = this.ᛴᛱᛲᛵ;
            if (!it3.hasNext()) {
                this.ᲁᲈᲁᛶ = (byte) 2;
                this.ᛲᛲᛸᲈ = null;
                return false;
            }
            Object next = it3.next();
            ᛶᛱᛸᲇ r2 = this.ᛸᛳᛱᛷ;
            it = (Iterator) r2.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(r2.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ(next));
        } while (!it.hasNext());
        this.ᛲᛲᛸᲈ = it;
        this.ᲁᲈᲁᛶ = (byte) 1;
        return true;
    }
}

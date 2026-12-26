package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᲁᲈᲀ implements Iterator, ᛸᛱᛳᛸ {
    public Object ᛲᛲᛸᲈ;
    public byte ᛴᛱᛲᛵ;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.ᛴᛱᛲᛵ;
        if (b == 0) {
            this.ᛴᛱᛲᛵ = (byte) 3;
            ᛶᛴᛵᲁ();
            return this.ᛴᛱᛲᛵ == 1;
        }
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.ᛴᛱᛲᛵ;
        if (b == 1) {
            this.ᛴᛱᛲᛵ = (byte) 0;
            return this.ᛲᛲᛸᲈ;
        }
        if (b != 2) {
            this.ᛴᛱᛲᛵ = (byte) 3;
            ᛶᛴᛵᲁ();
            if (this.ᛴᛱᛲᛵ == 1) {
                this.ᛴᛱᛲᛵ = (byte) 0;
                return this.ᛲᛲᛸᲈ;
            }
        }
        ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public abstract void ᛶᛴᛵᲁ();
}

package yyds;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛴᛳᛲ implements Iterator, ᛲᛲᛷ, ᛸᛱᛳᛸ {
    public Object ᛲᛲᛸᲈ;
    public byte ᛴᛱᛲᛵ;
    public ᛲᛲᛷ ᛸᛳᛱᛷ;
    public Iterator ᲁᲈᲁᛶ;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            byte b = this.ᛴᛱᛲᛵ;
            if (b != 0) {
                if (b != 1) {
                    if (b == 2 || b == 3) {
                        return true;
                    }
                    if (b == 4) {
                        return false;
                    }
                    throw ᲈᛵᲇᛶ();
                }
                if (this.ᲁᲈᲁᛶ.hasNext()) {
                    this.ᛴᛱᛲᛵ = (byte) 2;
                    return true;
                }
                this.ᲁᲈᲁᛶ = null;
            }
            this.ᛴᛱᛲᛵ = (byte) 5;
            ᛲᛲᛷ r0 = this.ᛸᛳᛱᛷ;
            this.ᛸᛳᛱᛷ = null;
            r0.ᛷᲈᛸᲀ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.ᛴᛱᛲᛵ;
        if (b == 0 || b == 1) {
            if (hasNext()) {
                return next();
            }
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        if (b == 2) {
            this.ᛴᛱᛲᛵ = (byte) 1;
            return this.ᲁᲈᲁᛶ.next();
        }
        if (b != 3) {
            throw ᲈᛵᲇᛶ();
        }
        this.ᛴᛱᛲᛵ = (byte) 0;
        Object obj = this.ᛲᛲᛸᲈ;
        this.ᛲᛲᛸᲈ = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // yyds.ᛲᛲᛷ
    public final ᲁᲇᛷᛱ ᛶᛴᛵᲁ() {
        return ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛲᛲᛷ
    public final void ᛷᲈᛸᲀ(Object obj) {
        ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        this.ᛴᛱᛲᛵ = (byte) 4;
    }

    public final void ᲇᛲᛲᛳ(Object obj, ᛲᛲᛷ r2) {
        this.ᛲᛲᛸᲈ = obj;
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᛸᛳᛱᛷ = r2;
    }

    public final RuntimeException ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        if (b == 4) {
            return new NoSuchElementException();
        }
        if (b == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + ((int) this.ᛴᛱᛲᛵ));
    }
}

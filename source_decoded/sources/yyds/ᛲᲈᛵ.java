package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᲈᛵ implements Iterator, ᛸᛱᛳᛸ {
    public int ᛲᛲᛸᲈ;
    public Object[] ᛴᛱᛲᛵ = ᛳᲀᛳᲀ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ;
    public int ᲁᲈᲁᛶ;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ᲁᲈᲁᛶ < this.ᛲᛲᛸᲈ;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void ᛶᛴᛵᲁ(Object[] objArr, int i, int i2) {
        this.ᛴᛱᛲᛵ = objArr;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = i2;
    }
}

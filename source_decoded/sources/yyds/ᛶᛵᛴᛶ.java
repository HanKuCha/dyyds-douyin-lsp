package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵᛴᛶ implements Iterator, ᛸᛱᛳᛸ {
    public final int ᛲᛲᛸᲈ;
    public final ᛲᛶᲀ ᛴᛱᛲᛵ;
    public final int ᛸᛳᛱᛷ;
    public int ᲁᲈᲁᛶ;

    public ᛶᛵᛴᛶ(ᛲᛶᲀ r1, int i, int i2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = i2;
        this.ᲁᲈᲁᛶ = i;
        this.ᛸᛳᛱᛷ = r1.ᛶᛲᲁᲀ;
        if (r1.ᲁᲈᛳᛸ) {
            ᛵᲈᛲᲈ.ᲇᛸᛵᛶ();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ᲁᲈᲁᛶ < this.ᛲᛲᛸᲈ;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ᛲᛶᲀ r0 = this.ᛴᛱᛲᛵ;
        int i = r0.ᛶᛲᲁᲀ;
        int i2 = this.ᛸᛳᛱᛷ;
        if (i != i2) {
            ᛵᲈᛲᲈ.ᲇᛸᛵᛶ();
        }
        int i3 = this.ᲁᲈᲁᛶ;
        this.ᲁᲈᲁᛶ = r0.ᛴᛱᛲᛵ[(i3 * 5) + 3] + i3;
        return new ᛸᛵᛴᛵ(r0, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

package yyds;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᛱᲀ extends ᲈᛴᛸᲀ implements ListIterator {
    public final /* synthetic */ ᲇᛴᲈᲈ ᛸᛳᛱᛷ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᛲᛱᲀ(ᲇᛴᲈᲈ r3, int i) {
        super(r3, (byte) 0);
        this.ᛸᛳᛱᛷ = r3;
        int i2 = r3.ᛶᛴᛵᲁ();
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        this.ᛲᛲᛸᲈ = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.ᛲᛲᛸᲈ > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        int i = this.ᛲᛲᛸᲈ - 1;
        this.ᛲᛲᛸᲈ = i;
        return this.ᛸᛳᛱᛷ.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.ᛲᛲᛸᲈ - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

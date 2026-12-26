package yyds;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᛲᛱᲀ implements ListIterator, ᛸᛱᛳᛸ {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;

    public ᛲᛲᛱᲀ(int i, int i2) {
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = i2;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.ᛴᛱᛲᛵ < this.ᛲᛲᛸᲈ;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.ᛴᛱᛲᛵ > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.ᛴᛱᛲᛵ - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

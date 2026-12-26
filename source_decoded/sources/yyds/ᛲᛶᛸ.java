package yyds;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛶᛸ implements ListIterator, ᛸᛱᛳᛸ {
    public int ᛲᛲᛸᲈ;
    public final List ᛴᛱᛲᛵ;

    public ᛲᛶᛸ(int i, List list) {
        this.ᛴᛱᛲᛵ = list;
        this.ᛲᛲᛸᲈ = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.ᛴᛱᛲᛵ.add(this.ᛲᛲᛸᲈ, obj);
        this.ᛲᛲᛸᲈ++;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.ᛲᛲᛸᲈ < this.ᛴᛱᛲᛵ.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.ᛲᛲᛸᲈ > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.ᛲᛲᛸᲈ;
        this.ᛲᛲᛸᲈ = i + 1;
        return this.ᛴᛱᛲᛵ.get(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.ᛲᛲᛸᲈ - 1;
        this.ᛲᛲᛸᲈ = i;
        return this.ᛴᛱᛲᛵ.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.ᛲᛲᛸᲈ - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i = this.ᛲᛲᛸᲈ - 1;
        this.ᛲᛲᛸᲈ = i;
        this.ᛴᛱᛲᛵ.remove(i);
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.ᛴᛱᛲᛵ.set(this.ᛲᛲᛸᲈ, obj);
    }
}

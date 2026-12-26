package yyds;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᛵᛷ implements ListIterator, ᛸᛱᛳᛸ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public ᲁᛸᛵᛷ(ᛱᛳᛷᛱ r4, int i) {
        this.ᲁᲈᲁᛶ = r4;
        List list = (List) r4.ᛲᛲᛸᲈ;
        if (i >= 0 && i <= r4.ᛶᛴᛵᲁ()) {
            this.ᛲᛲᛸᲈ = list.listIterator(r4.ᛶᛴᛵᲁ() - i);
            return;
        }
        StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("Position index ", i, " must be in range [");
        sb.append(new ᲁᛴᛲᲇ(0, r4.ᛶᛴᛵᲁ(), 1));
        sb.append("].");
        throw new IndexOutOfBoundsException(sb.toString());
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ListIterator) obj).hasPrevious();
            default:
                return ((ᛷᛷᛳᛸ) obj).ᛴᛱᛲᛵ < ((ᲀᛲᲇᲈ) this.ᲁᲈᲁᛶ).ᛸᛳᛱᛷ - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ListIterator) obj).hasNext();
            default:
                return ((ᛷᛷᛳᛸ) obj).ᛴᛱᛲᛵ >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ListIterator) obj).previous();
            default:
                ᛷᛷᛳᛸ r1 = (ᛷᛷᛳᛸ) obj;
                int i = r1.ᛴᛱᛲᛵ + 1;
                ᲀᛲᲇᲈ r3 = (ᲀᛲᲇᲈ) this.ᲁᲈᲁᛶ;
                ᛴᛸᛳᛶ.ᲁᛵᛵᛶ(i, r3.ᛸᛳᛱᛷ);
                r1.ᛴᛱᛲᛵ = i;
                return r3.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛳᛷᛱ r2 = (ᛱᛳᛷᛱ) this.ᲁᲈᲁᛶ;
                return ᛸᲁᛴᛵ.ᛵᛷᛶ(r2) - ((ListIterator) obj).previousIndex();
            default:
                return ((ᛷᛷᛳᛸ) obj).ᛴᛱᛲᛵ + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ListIterator) obj).next();
            default:
                ᛷᛷᛳᛸ r1 = (ᛷᛷᛳᛸ) obj;
                int i = r1.ᛴᛱᛲᛵ;
                ᲀᛲᲇᲈ r3 = (ᲀᛲᲇᲈ) this.ᲁᲈᲁᛶ;
                ᛴᛸᛳᛶ.ᲁᛵᛵᛶ(i, r3.ᛸᛳᛱᛷ);
                r1.ᛴᛱᛲᛵ = i - 1;
                return r3.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛳᛷᛱ r2 = (ᛱᛳᛷᛱ) this.ᲁᲈᲁᛶ;
                return ᛸᲁᛴᛵ.ᛵᛷᛶ(r2) - ((ListIterator) obj).nextIndex();
            default:
                return ((ᛷᛷᛳᛸ) obj).ᛴᛱᛲᛵ;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public ᲁᛸᛵᛷ(ᛷᛷᛳᛸ r2, ᲀᛲᲇᲈ r3) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
    }
}

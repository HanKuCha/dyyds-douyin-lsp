package yyds;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛵᲈᛸ implements ListIterator, ᛸᛱᛳᛸ {
    public int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public int ᛸᛳᛱᛷ;
    public final Object ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    public ᲇᛵᲈᛸ(ᛱᲀᲀᲈ r2, int i) {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᲀᛵᛵᲁ = r2;
        this.ᛲᛲᛸᲈ = i - 1;
        this.ᲁᲈᲁᛶ = -1;
        this.ᛸᛳᛱᛷ = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r2.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj2 = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                ᛶᛴᛵᲁ();
                ᛷᛶᛱᛱ r2 = (ᛷᛶᛱᛱ) obj2;
                int i = this.ᛲᛲᛸᲈ;
                this.ᛲᛲᛸᲈ = i + 1;
                r2.add(i, obj);
                this.ᲁᲈᲁᛶ = -1;
                this.ᛸᛳᛱᛷ = ((AbstractList) r2).modCount;
                return;
            case 2:
                ᲈᛵᲇᛶ();
                ᛸᛴᛵᲈ r3 = (ᛸᛴᛵᲈ) obj2;
                int i2 = this.ᛲᛲᛸᲈ;
                this.ᛲᛲᛸᲈ = i2 + 1;
                r3.add(i2, obj);
                this.ᲁᲈᲁᛶ = -1;
                this.ᛸᛳᛱᛷ = ((AbstractList) r3).modCount;
                return;
            default:
                ᲇᛲᛲᛳ();
                ᛱᲀᲀᲈ r4 = (ᛱᲀᲀᲈ) obj2;
                r4.add(this.ᛲᛲᛸᲈ + 1, obj);
                this.ᲁᲈᲁᛶ = -1;
                this.ᛲᛲᛸᲈ++;
                this.ᛸᛳᛱᛷ = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r4.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ;
                return;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return this.ᛲᛲᛸᲈ < this.ᛸᛳᛱᛷ;
            case 1:
                return this.ᛲᛲᛸᲈ < ((ᛷᛶᛱᛱ) obj).ᲁᲈᲁᛶ;
            case 2:
                return this.ᛲᛲᛸᲈ < ((ᛸᛴᛵᲈ) obj).ᛲᛲᛸᲈ;
            default:
                return this.ᛲᛲᛸᲈ < ((ᛱᲀᲀᲈ) obj).size() - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return this.ᛲᛲᛸᲈ > this.ᲁᲈᲁᛶ;
            case 1:
                return this.ᛲᛲᛸᲈ > 0;
            case 2:
                return this.ᛲᛲᛸᲈ > 0;
            default:
                return this.ᛲᛲᛸᲈ >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᛱᛴᛸ r0 = ((ᛷᛶᛱᲁ) obj).ᛴᛱᛲᛵ;
                int i = this.ᛲᛲᛸᲈ;
                this.ᛲᛲᛸᲈ = i + 1;
                return (ᲁᛱᛵᲁ) r0.ᛴᛱᛲᛵ(i);
            case 1:
                ᛶᛴᛵᲁ();
                int i2 = this.ᛲᛲᛸᲈ;
                ᛷᛶᛱᛱ r2 = (ᛷᛶᛱᛱ) obj;
                if (i2 >= r2.ᲁᲈᲁᛶ) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                this.ᛲᛲᛸᲈ = i2 + 1;
                this.ᲁᲈᲁᛶ = i2;
                return r2.ᛴᛱᛲᛵ[r2.ᛲᛲᛸᲈ + i2];
            case 2:
                ᲈᛵᲇᛶ();
                int i3 = this.ᛲᛲᛸᲈ;
                ᛸᛴᛵᲈ r3 = (ᛸᛴᛵᲈ) obj;
                if (i3 >= r3.ᛲᛲᛸᲈ) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                this.ᛲᛲᛸᲈ = i3 + 1;
                this.ᲁᲈᲁᛶ = i3;
                return r3.ᛴᛱᛲᛵ[i3];
            default:
                ᲇᛲᛲᛳ();
                int i4 = this.ᛲᛲᛸᲈ + 1;
                this.ᲁᲈᲁᛶ = i4;
                ᛱᲀᲀᲈ r4 = (ᛱᲀᲀᲈ) obj;
                ᛴᛸᛳᛶ.ᲁᛵᛵᛶ(i4, r4.size());
                Object obj2 = r4.get(i4);
                this.ᛲᛲᛸᲈ = i4;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return this.ᛲᛲᛸᲈ - this.ᲁᲈᲁᛶ;
            case 1:
                return this.ᛲᛲᛸᲈ;
            case 2:
                return this.ᛲᛲᛸᲈ;
            default:
                return this.ᛲᛲᛸᲈ + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᛱᛴᛸ r0 = ((ᛷᛶᛱᲁ) obj).ᛴᛱᛲᛵ;
                int i = this.ᛲᛲᛸᲈ - 1;
                this.ᛲᛲᛸᲈ = i;
                return (ᲁᛱᛵᲁ) r0.ᛴᛱᛲᛵ(i);
            case 1:
                ᛶᛴᛵᲁ();
                int i2 = this.ᛲᛲᛸᲈ;
                if (i2 <= 0) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                int i3 = i2 - 1;
                this.ᛲᛲᛸᲈ = i3;
                this.ᲁᲈᲁᛶ = i3;
                ᛷᛶᛱᛱ r2 = (ᛷᛶᛱᛱ) obj;
                return r2.ᛴᛱᛲᛵ[r2.ᛲᛲᛸᲈ + i3];
            case 2:
                ᲈᛵᲇᛶ();
                int i4 = this.ᛲᛲᛸᲈ;
                if (i4 <= 0) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                int i5 = i4 - 1;
                this.ᛲᛲᛸᲈ = i5;
                this.ᲁᲈᲁᛶ = i5;
                return ((ᛸᛴᛵᲈ) obj).ᛴᛱᛲᛵ[i5];
            default:
                ᲇᛲᛲᛳ();
                ᛱᲀᲀᲈ r3 = (ᛱᲀᲀᲈ) obj;
                ᛴᛸᛳᛶ.ᲁᛵᛵᛶ(this.ᛲᛲᛸᲈ, r3.size());
                int i6 = this.ᛲᛲᛸᲈ;
                this.ᲁᲈᲁᛶ = i6;
                Object obj2 = r3.get(i6);
                this.ᛲᛲᛸᲈ--;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return (this.ᛲᛲᛸᲈ - this.ᲁᲈᲁᛶ) - 1;
            case 1:
                i = this.ᛲᛲᛸᲈ;
                break;
            case 2:
                i = this.ᛲᛲᛸᲈ;
                break;
            default:
                return this.ᛲᛲᛸᲈ;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                ᛷᛶᛱᛱ r3 = (ᛷᛶᛱᛱ) obj;
                ᛶᛴᛵᲁ();
                int i = this.ᲁᲈᲁᛶ;
                if (i == -1) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                r3.ᲈᛵᲇᛶ(i);
                this.ᛲᛲᛸᲈ = this.ᲁᲈᲁᛶ;
                this.ᲁᲈᲁᛶ = -1;
                this.ᛸᛳᛱᛷ = ((AbstractList) r3).modCount;
                return;
            case 2:
                ᛸᛴᛵᲈ r4 = (ᛸᛴᛵᲈ) obj;
                ᲈᛵᲇᛶ();
                int i2 = this.ᲁᲈᲁᛶ;
                if (i2 == -1) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                r4.ᲈᛵᲇᛶ(i2);
                this.ᛲᛲᛸᲈ = this.ᲁᲈᲁᛶ;
                this.ᲁᲈᲁᛶ = -1;
                this.ᛸᛳᛱᛷ = ((AbstractList) r4).modCount;
                return;
            default:
                ᲇᛲᛲᛳ();
                ᛱᲀᲀᲈ r5 = (ᛱᲀᲀᲈ) obj;
                r5.remove(this.ᲁᲈᲁᛶ);
                this.ᛲᛲᛸᲈ--;
                this.ᲁᲈᲁᛶ = -1;
                this.ᛸᛳᛱᛷ = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r5.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj2 = this.ᲀᛵᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                ᛶᛴᛵᲁ();
                int i = this.ᲁᲈᲁᛶ;
                if (i != -1) {
                    ((ᛷᛶᛱᛱ) obj2).set(i, obj);
                    return;
                } else {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            case 2:
                ᲈᛵᲇᛶ();
                int i2 = this.ᲁᲈᲁᛶ;
                if (i2 != -1) {
                    ((ᛸᛴᛵᲈ) obj2).set(i2, obj);
                    return;
                } else {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            default:
                ᛱᲀᲀᲈ r3 = (ᛱᲀᲀᲈ) obj2;
                ᲇᛲᛲᛳ();
                int i3 = this.ᲁᲈᲁᛶ;
                if (i3 < 0) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                    return;
                } else {
                    r3.set(i3, obj);
                    this.ᛸᛳᛱᛷ = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(r3.ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ;
                    return;
                }
        }
    }

    public final void ᛶᛴᛵᲁ() {
        if (((AbstractList) ((ᛷᛶᛱᛱ) this.ᲀᛵᛵᲁ).ᲀᛵᛵᲁ).modCount != this.ᛸᛳᛱᛷ) {
            throw new ConcurrentModificationException();
        }
    }

    public final void ᲇᛲᛲᛳ() {
        if (((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(((ᛱᲀᲀᲈ) this.ᲀᛵᛵᲁ).ᛴᛱᛲᛵ)).ᲇᛸᛵᛶ != this.ᛸᛳᛱᛷ) {
            throw new ConcurrentModificationException();
        }
    }

    public final void ᲈᛵᲇᛶ() {
        if (((AbstractList) ((ᛸᛴᛵᲈ) this.ᲀᛵᛵᲁ)).modCount != this.ᛸᛳᛱᛷ) {
            throw new ConcurrentModificationException();
        }
    }

    public ᲇᛵᲈᛸ(ᛸᛴᛵᲈ r2, int i) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᲀᛵᛵᲁ = r2;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = -1;
        this.ᛸᛳᛱᛷ = ((AbstractList) r2).modCount;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ᲇᛵᲈᛸ(ᛷᛶᛱᲁ r2, int i, int i2) {
        this(r2, (i2 & 1) != 0 ? 0 : i, 0, r2.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ);
        this.ᛴᛱᛲᛵ = (byte) 0;
    }

    public ᲇᛵᲈᛸ(ᛷᛶᛱᲁ r2, int i, int i2, int i3) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᲀᛵᛵᲁ = r2;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = i2;
        this.ᛸᛳᛱᛷ = i3;
    }

    public ᲇᛵᲈᛸ(ᛷᛶᛱᛱ r2, int i) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᲀᛵᛵᲁ = r2;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = -1;
        this.ᛸᛳᛱᛷ = ((AbstractList) r2).modCount;
    }
}

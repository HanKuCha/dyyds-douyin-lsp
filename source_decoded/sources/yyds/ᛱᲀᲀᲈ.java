package yyds;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲀᲀᲈ implements Parcelable, ᛵᛶᛷᲀ, List, RandomAccess, ᛵᛵᲈᲈ {
    public static final Parcelable.Creator<ᛱᲀᲀᲈ> CREATOR = new ᛵᛲᲁᛳ((byte) 0);
    public ᲀᛸᛶᲀ ᛴᛱᛲᛵ;

    public ᛱᲀᲀᲈ(ᛵᛵᛴ r5) {
        ᛷᛳᲇᛲ r0 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
        ᲀᛸᛶᲀ r1 = new ᲀᛸᛶᲀ(r0.ᛲᛲᛸᲈ(), r5);
        if (!(r0 instanceof ᛴᛵᛴᛱ)) {
            r1.ᲈᛵᲇᛶ = new ᲀᛸᛶᲀ(1L, r5);
        }
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        ᛵᛵᛴ r1;
        ᛷᛳᲇᛲ r4;
        boolean z;
        do {
            synchronized (ᛴᛸᛳᛶ.ᲇᛸᛵᛶ) {
                ᲀᛸᛶᲀ r2 = (ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ);
                i = r2.ᛸᛲᛵᲁ;
                r1 = r2.ᲇᛲᛲᛳ;
            }
            ᛵᛵᛴ r0 = r1.ᲇᛲᛲᛳ(obj);
            if (r0.equals(r1)) {
                return false;
            }
            ᲀᛸᛶᲀ r3 = this.ᛴᛱᛲᛵ;
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                r4 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                z = ᛴᛸᛳᛶ.ᛲᛲᛸᲈ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲈᛴᛱᲇ(r3, this, r4), i, r0, true);
            }
            ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r4, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        ᛵᛵᛴ r1;
        ᛷᛳᲇᛲ r4;
        boolean z;
        do {
            synchronized (ᛴᛸᛳᛶ.ᲇᛸᛵᛶ) {
                ᲀᛸᛶᲀ r2 = (ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ);
                i = r2.ᛸᛲᛵᲁ;
                r1 = r2.ᲇᛲᛲᛳ;
            }
            ᛵᛵᛴ r0 = r1.ᛸᛲᛵᲁ(collection);
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0, r1)) {
                return false;
            }
            ᲀᛸᛶᲀ r3 = this.ᛴᛱᛲᛵ;
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                r4 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                z = ᛴᛸᛳᛶ.ᛲᛲᛸᲈ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲈᛴᛱᲇ(r3, this, r4), i, r0, true);
            }
            ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r4, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        ᛷᛳᲇᛲ r2;
        ᲀᛸᛶᲀ r0 = this.ᛴᛱᛲᛵ;
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            r2 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
            ᲀᛸᛶᲀ r1 = (ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲈᛴᛱᲇ(r0, this, r2);
            synchronized (ᛴᛸᛳᛶ.ᲇᛸᛵᛶ) {
                r1.ᲇᛲᛲᛳ = ᛴᛶᲀᛴ.ᛲᛲᛸᲈ;
                r1.ᛸᛲᛵᲁ++;
                r1.ᲇᛸᛵᛶ++;
            }
        }
        ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r2, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲁᛵᲀᛵ(this.ᛴᛱᛲᛵ, this)).ᲇᛲᛲᛳ.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲁᛵᲀᛵ(this.ᛴᛱᛲᛵ, this)).ᲇᛲᛲᛳ.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲁᛵᲀᛵ(this.ᛴᛱᛲᛵ, this)).ᲇᛲᛲᛳ.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲁᛵᲀᛵ(this.ᛴᛱᛲᛵ, this)).ᲇᛲᛲᛳ.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲁᛵᲀᛵ(this.ᛴᛱᛲᛵ, this)).ᲇᛲᛲᛳ.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲁᛵᲀᛵ(this.ᛴᛱᛲᛵ, this)).ᲇᛲᛲᛳ.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new ᲇᛵᲈᛸ(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        ᛵᛵᛴ r1;
        ᛷᛳᲇᛲ r4;
        boolean z;
        do {
            synchronized (ᛴᛸᛳᛶ.ᲇᛸᛵᛶ) {
                ᲀᛸᛶᲀ r2 = (ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ);
                i = r2.ᛸᛲᛵᲁ;
                r1 = r2.ᲇᛲᛲᛳ;
            }
            int iIndexOf = r1.indexOf(obj);
            ᛵᛵᛴ r0 = iIndexOf != -1 ? r1.ᛲᛲᛸᲈ(iIndexOf) : r1;
            if (r0.equals(r1)) {
                return false;
            }
            ᲀᛸᛶᲀ r3 = this.ᛴᛱᛲᛵ;
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                r4 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                z = ᛴᛸᛳᛶ.ᛲᛲᛸᲈ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲈᛴᛱᲇ(r3, this, r4), i, r0, true);
            }
            ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r4, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        ᛵᛵᛴ r1;
        ᛷᛳᲇᛲ r4;
        boolean z;
        do {
            synchronized (ᛴᛸᛳᛶ.ᲇᛸᛵᛶ) {
                ᲀᛸᛶᲀ r2 = (ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ);
                i = r2.ᛸᛲᛵᲁ;
                r1 = r2.ᲇᛲᛲᛳ;
            }
            r1.getClass();
            ᛵᛵᛴ r0 = r1.ᛴᛱᛲᛵ(new ᛱᲀᛲᲀ(collection, (byte) 0));
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0, r1)) {
                return false;
            }
            ᲀᛸᛶᲀ r3 = this.ᛴᛱᛲᛵ;
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                r4 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                z = ᛴᛸᛳᛶ.ᛲᛲᛸᲈ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲈᛴᛱᲇ(r3, this, r4), i, r0, true);
            }
            ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r4, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return ᛴᛸᛳᛶ.ᲇᲈᛱᛵ(this, new ᛱᲀᛲᲀ(collection, (byte) 2));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        ᛵᛵᛴ r2;
        ᛷᛳᲇᛲ r5;
        boolean z;
        Object obj2 = get(i);
        do {
            synchronized (ᛴᛸᛳᛶ.ᲇᛸᛵᛶ) {
                ᲀᛸᛶᲀ r3 = (ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ);
                i2 = r3.ᛸᛲᛵᲁ;
                r2 = r3.ᲇᛲᛲᛳ;
            }
            ᛵᛵᛴ r1 = r2.ᲁᲈᲁᛶ(i, obj);
            if (r1.equals(r2)) {
                break;
            }
            ᲀᛸᛶᲀ r4 = this.ᛴᛱᛲᛵ;
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                r5 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                z = ᛴᛸᛳᛶ.ᛲᛲᛸᲈ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲈᛴᛱᲇ(r4, this, r5), i2, r1, false);
            }
            ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r5, this);
        } while (!z);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲁᛵᲀᛵ(this.ᛴᛱᛲᛵ, this)).ᲇᛲᛲᛳ.ᛶᛴᛵᲁ();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("fromIndex or toIndex are out of bounds");
        }
        return new ᲀᛲᲇᲈ(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return ᛴᛵᲈᛷ.ᛸᛴᲈᛳ(this);
    }

    public final String toString() {
        return "SnapshotStateList(value=" + ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ)).ᲇᛲᛲᛳ + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ᛵᛵᛴ r2 = ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲁᛵᲀᛵ(this.ᛴᛱᛲᛵ, this)).ᲇᛲᛲᛳ;
        int i2 = r2.ᛶᛴᛵᲁ();
        parcel.writeInt(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            parcel.writeValue(r2.get(i3));
        }
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final ᛶᛶᛶᲁ ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ;
    }

    public final void ᛸᛲᛵᲁ(int i, int i2) {
        int i3;
        ᛵᛵᛴ r1;
        ᛷᛳᲇᛲ r4;
        boolean z;
        do {
            synchronized (ᛴᛸᛳᛶ.ᲇᛸᛵᛶ) {
                ᲀᛸᛶᲀ r2 = (ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ);
                i3 = r2.ᛸᛲᛵᲁ;
                r1 = r2.ᲇᛲᛲᛳ;
            }
            ᲁᛳᲈᛱ r0 = r1.ᲇᛸᛵᛶ();
            r0.subList(i, i2).clear();
            ᛵᛵᛴ r3 = r0.ᲇᛲᛲᛳ();
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3, r1)) {
                return;
            }
            ᲀᛸᛶᲀ r5 = this.ᛴᛱᛲᛵ;
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                r4 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                z = ᛴᛸᛳᛶ.ᛲᛲᛸᲈ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲈᛴᛱᲇ(r5, this, r4), i3, r3, true);
            }
            ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r4, this);
        } while (!z);
    }

    @Override // yyds.ᛵᛶᛷᲀ
    public final void ᲇᛲᛲᛳ(ᛶᛶᛶᲁ r2) {
        r2.ᲈᛵᲇᛶ = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = (ᲀᛸᛶᲀ) r2;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return ᛴᛵᲈᛷ.ᲈᛴᛱᲇ(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new ᲇᛵᲈᛸ(this, i);
    }

    public ᛱᲀᲀᲈ() {
        this(ᛴᛶᲀᛴ.ᛲᛲᛸᲈ);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        ᛵᛵᛴ r1;
        ᛷᛳᲇᛲ r4;
        boolean z;
        do {
            synchronized (ᛴᛸᛳᛶ.ᲇᛸᛵᛶ) {
                ᲀᛸᛶᲀ r2 = (ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ);
                i2 = r2.ᛸᛲᛵᲁ;
                r1 = r2.ᲇᛲᛲᛳ;
            }
            ᛵᛵᛴ r0 = r1.ᲈᛵᲇᛶ(i, obj);
            if (r0.equals(r1)) {
                return;
            }
            ᲀᛸᛶᲀ r3 = this.ᛴᛱᛲᛵ;
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                r4 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                z = ᛴᛸᛳᛶ.ᛲᛲᛸᲈ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲈᛴᛱᲇ(r3, this, r4), i2, r0, true);
            }
            ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r4, this);
        } while (!z);
    }

    @Override // java.util.List
    public final boolean addAll(final int i, final Collection collection) {
        return ᛴᛸᛳᛶ.ᲇᲈᛱᛵ(this, new ᲀᛸᲁᛱ() { // from class: yyds.ᲈᲇᛶᛳ
            @Override // yyds.ᲀᛸᲁᛱ
            public final Object ᲁᲈᲁᛶ(Object obj) {
                return Boolean.valueOf(((List) obj).addAll(i, collection));
            }
        });
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        ᛵᛵᛴ r2;
        ᛷᛳᲇᛲ r5;
        boolean z;
        Object obj = get(i);
        do {
            synchronized (ᛴᛸᛳᛶ.ᲇᛸᛵᛶ) {
                ᲀᛸᛶᲀ r3 = (ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᛴᛱᛲᛵ(this.ᛴᛱᛲᛵ);
                i2 = r3.ᛸᛲᛵᲁ;
                r2 = r3.ᲇᛲᛲᛳ;
            }
            ᛵᛵᛴ r1 = r2.ᛲᛲᛸᲈ(i);
            if (r1.equals(r2)) {
                break;
            }
            ᲀᛸᛶᲀ r4 = this.ᛴᛱᛲᛵ;
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                r5 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ();
                z = ᛴᛸᛳᛶ.ᛲᛲᛸᲈ((ᲀᛸᛶᲀ) ᛲᲁᲈᲇ.ᲈᛴᛱᲇ(r4, this, r5), i2, r1, true);
            }
            ᛲᲁᲈᲇ.ᲁᲈᛳᛸ(r5, this);
        } while (!z);
        return obj;
    }
}

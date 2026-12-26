package yyds;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛵᛷᲀ extends AbstractCollection implements Collection, ᲁᲀᛶᛲ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲁᛵᛷᲀ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛴᲈᛱᛷ) this.ᛲᛲᛸᲈ).clear();
                break;
            default:
                ((ᲇᲁᛲᛳ) this.ᛲᛲᛸᲈ).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛴᲈᛱᛷ) this.ᛲᛲᛸᲈ).containsValue(obj);
            default:
                return ((ᲇᲁᛲᛳ) this.ᛲᛲᛸᲈ).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛴᲈᛱᛷ) this.ᛲᛲᛸᲈ).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᲈᛱᛷ r6 = (ᛴᲈᛱᛷ) obj;
                r6.getClass();
                return new ᲁᛶᛸᛷ(r6, (byte) 2);
            default:
                ᲇᲁᛲᛳ r7 = (ᲇᲁᛲᛳ) obj;
                ᛲᲈᛵ[] r3 = new ᛲᲈᛵ[8];
                for (int i = 0; i < 8; i++) {
                    r3[i] = new ᲇᲈᛳᛴ((byte) 2);
                }
                return new ᛴᲀᲀ(r7, r3);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᲈᛱᛷ r2 = (ᛴᲈᛱᛷ) this.ᛲᛲᛸᲈ;
                r2.ᲇᛲᛲᛳ();
                int i2 = r2.ᛷᲈᛸᲀ;
                while (true) {
                    i = -1;
                    i2--;
                    if (i2 >= 0) {
                        if (r2.ᲁᲈᲁᛶ[i2] >= 0 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᛲᛲᛸᲈ[i2], obj)) {
                            i = i2;
                        }
                    }
                }
                if (i < 0) {
                    return false;
                }
                r2.ᛸᛳᛱᛷ(i);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛴᲈᛱᛷ) this.ᛲᛲᛸᲈ).ᲇᛲᛲᛳ();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛴᲈᛱᛷ) this.ᛲᛲᛸᲈ).ᲇᛲᛲᛳ();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ((ᛴᲈᛱᛷ) this.ᛲᛲᛸᲈ).ᲁᛱᲇᛳ;
            default:
                return ((ᲇᲁᛲᛳ) this.ᛲᛲᛸᲈ).ᲀᛵᛵᲁ;
        }
    }
}

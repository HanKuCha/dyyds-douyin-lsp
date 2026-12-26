package yyds;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛵᛳᛴ extends ᛳᛵᲀᛶ {
    public final ᛴᲈᛱᛷ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛸᛵᛳᛴ(ᛴᲈᛱᛷ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                this.ᛲᛲᛸᲈ.clear();
                break;
            default:
                this.ᛲᛲᛸᲈ.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛴᲈᛱᛷ r2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                r2.getClass();
                int i = r2.ᛴᛱᛲᛵ(entry.getKey());
                if (i >= 0) {
                    return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᛲᛲᛸᲈ[i], entry.getValue());
                }
                return false;
            default:
                return r2.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᲈᛱᛷ r4 = this.ᛲᛲᛸᲈ;
                r4.getClass();
                for (Object obj : collection) {
                    if (obj == null) {
                        return false;
                    }
                    try {
                        Map.Entry entry = (Map.Entry) obj;
                        int i = r4.ᛴᛱᛲᛵ(entry.getKey());
                        if (!(i < 0 ? false : ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᛲᛲᛸᲈ[i], entry.getValue()))) {
                            return false;
                        }
                    } catch (ClassCastException unused) {
                        return false;
                    }
                }
                return true;
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return this.ᛲᛲᛸᲈ.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛴᲈᛱᛷ r2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r2.getClass();
                return new ᲁᛶᛸᛷ(r2, (byte) 0);
            default:
                r2.getClass();
                return new ᲁᛶᛸᛷ(r2, (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛴᲈᛱᛷ r4 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    r4.ᲇᛲᛲᛳ();
                    int i = r4.ᛴᛱᛲᛵ(entry.getKey());
                    if (i >= 0 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᛲᛲᛸᲈ[i], entry.getValue())) {
                        r4.ᛸᛳᛱᛷ(i);
                        return true;
                    }
                }
                return false;
            default:
                r4.ᲇᛲᛲᛳ();
                int i2 = r4.ᛴᛱᛲᛵ(obj);
                if (i2 < 0) {
                    return false;
                }
                r4.ᛸᛳᛱᛷ(i2);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛴᲈᛱᛷ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r1.ᲇᛲᛲᛳ();
                break;
            default:
                r1.ᲇᛲᛲᛳ();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛴᲈᛱᛷ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r1.ᲇᛲᛲᛳ();
                break;
            default:
                r1.ᲇᛲᛲᛳ();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // yyds.ᛳᛵᲀᛶ
    public final int ᛶᛴᛵᲁ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return this.ᛲᛲᛸᲈ.ᲁᛱᲇᛳ;
    }
}

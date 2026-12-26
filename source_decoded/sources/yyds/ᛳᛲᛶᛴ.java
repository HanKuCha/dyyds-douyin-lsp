package yyds;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛲᛶᛴ implements Iterator, ᛸᛱᛳᛸ {
    public int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final Object ᛸᛳᛱᛷ;
    public Object ᲁᲈᲁᛶ;

    public ᛳᛲᛶᛴ(ᛵᛱᛸᛳ r3) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛸᛳᛱᛷ = r3;
        this.ᛲᛲᛸᲈ = -1;
        this.ᲁᲈᲁᛶ = ᛶᛵᲈ.ᲁᛵᲀᛵ(new ᛱᲁᛳᲀ(r3, this, null));
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛸᛳᛱᛷ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (this.ᛲᛲᛸᲈ < 0) {
                    ᛶᛴᛵᲁ();
                }
                return this.ᛲᛲᛸᲈ == 1;
            case 1:
                return ((ᲈᛴᛳᛲ) this.ᲁᲈᲁᛶ).hasNext();
            case 2:
                return ((ᲈᛴᛳᛲ) this.ᲁᲈᲁᛶ).hasNext();
            case 3:
                return this.ᛲᛲᛸᲈ < ((Map) obj).size();
            default:
                ᛲᛲᲁᲈ r1 = (ᛲᛲᲁᲈ) obj;
                Iterator it = (Iterator) this.ᲁᲈᲁᛶ;
                while (this.ᛲᛲᛸᲈ < r1.ᲈᛵᲇᛶ && it.hasNext()) {
                    it.next();
                    this.ᛲᛲᛸᲈ++;
                }
                return this.ᛲᛲᛸᲈ < r1.ᲇᛲᛲᛳ && it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛸᛳᛱᛷ;
        Object obj2 = null;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (this.ᛲᛲᛸᲈ < 0) {
                    ᛶᛴᛵᲁ();
                }
                if (this.ᛲᛲᛸᲈ == 0) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                Object obj3 = this.ᲁᲈᲁᛶ;
                this.ᛲᛲᛸᲈ = -1;
                return obj3;
            case 1:
                return ((ᲈᛴᛳᛲ) this.ᲁᲈᲁᛶ).next();
            case 2:
                return ((ᲈᛴᛳᛲ) this.ᲁᲈᲁᛶ).next();
            case 3:
                if (hasNext()) {
                    obj2 = this.ᲁᲈᲁᛶ;
                    this.ᛲᛲᛸᲈ++;
                    Object obj4 = ((Map) obj).get(obj2);
                    if (obj4 == null) {
                        throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
                    }
                    this.ᲁᲈᲁᛶ = ((ᛳᛸᛷᛲ) obj4).ᲈᛵᲇᛶ;
                } else {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                }
                return obj2;
            default:
                ᛲᛲᲁᲈ r1 = (ᛲᛲᲁᲈ) obj;
                Iterator it = (Iterator) this.ᲁᲈᲁᛶ;
                while (this.ᛲᛲᛸᲈ < r1.ᲈᛵᲇᛶ && it.hasNext()) {
                    it.next();
                    this.ᛲᛲᛸᲈ++;
                }
                int i = this.ᛲᛲᛸᲈ;
                if (i < r1.ᲇᛲᛲᛳ) {
                    this.ᛲᛲᛸᲈ = i + 1;
                    return it.next();
                }
                ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛸᛳᛱᛷ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i = this.ᛲᛲᛸᲈ;
                if (i != -1) {
                    ((ᛶᛴᲀᛵ) obj).ᛲᛲᛸᲈ.ᛸᛳᛱᛷ(i);
                    this.ᛲᛲᛸᲈ = -1;
                    return;
                }
                return;
            case 2:
                int i2 = this.ᛲᛲᛸᲈ;
                if (i2 != -1) {
                    ((ᛵᛱᛸᛳ) obj).ᛲᛲᛸᲈ.ᲁᲈᛳᛸ(i2);
                    this.ᛲᛲᛸᲈ = -1;
                    return;
                }
                return;
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public final void ᛶᛴᛵᲁ() {
        int i = this.ᛲᛲᛸᲈ;
        ᲇᲈᲇᛴ r1 = (ᲇᲈᲇᛴ) this.ᛸᛳᛱᛷ;
        Object obj = i == -2 ? ((ᛷᛲᲁᛶ) r1.ᲇᛲᛲᛳ).ᲈᛵᲇᛶ() : r1.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ(this.ᲁᲈᲁᛶ);
        this.ᲁᲈᲁᛶ = obj;
        this.ᛲᛲᛸᲈ = obj == null ? 0 : 1;
    }

    public ᛳᛲᛶᛴ(ᛲᛲᲁᲈ r2) {
        this.ᛴᛱᛲᛵ = (byte) 4;
        this.ᛸᛳᛱᛷ = r2;
        this.ᲁᲈᲁᛶ = r2.ᛶᛴᛵᲁ.iterator();
    }

    public ᛳᛲᛶᛴ(ᲇᲈᲇᛴ r2) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛸᛳᛱᛷ = r2;
        this.ᛲᛲᛸᲈ = -2;
    }

    public ᛳᛲᛶᛴ(Object obj, Map map) {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = map;
    }

    public ᛳᛲᛶᛴ(ᛶᛴᲀᛵ r3) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᛸᛳᛱᛷ = r3;
        this.ᛲᛲᛸᲈ = -1;
        this.ᲁᲈᲁᛶ = ᛶᛵᲈ.ᲁᛵᲀᛵ(new ᛷᛱᛱᛳ(r3, this, null));
    }
}

package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛷᲀᛵ implements Iterator, ᛸᛱᛳᛸ {
    public final Iterator ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;
    public int ᲁᲈᲁᛶ;

    public ᛱᛷᲀᛵ(ᲀᲀᛸᛳ r2) {
        this.ᲁᲈᲁᛶ = r2.ᲈᛵᲇᛶ;
        this.ᛲᛲᛸᲈ = r2.ᛶᛴᛵᲁ.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.ᛴᛱᛲᛵ;
        Iterator it = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            case 1:
                return it.hasNext();
            case 2:
                return it.hasNext();
            default:
                return this.ᲁᲈᲁᛶ > 0 && it.hasNext();
        }
        while (this.ᲁᲈᲁᛶ > 0 && it.hasNext()) {
            it.next();
            this.ᲁᲈᲁᛶ--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.ᛴᛱᛲᛵ;
        Iterator it = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            case 1:
                int i = this.ᲁᲈᲁᛶ;
                this.ᲁᲈᲁᛶ = i + 1;
                if (i >= 0) {
                    return new ᛲᛳᲈᛴ(i, it.next());
                }
                ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                throw null;
            case 2:
                int i2 = this.ᲁᲈᲁᛶ;
                this.ᲁᲈᲁᛶ = i2 + 1;
                if (i2 >= 0) {
                    return new ᛲᛳᲈᛴ(i2, it.next());
                }
                ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                throw null;
            default:
                int i3 = this.ᲁᲈᲁᛶ;
                if (i3 != 0) {
                    this.ᲁᲈᲁᛶ = i3 - 1;
                    return it.next();
                }
                ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                return null;
        }
        while (this.ᲁᲈᲁᛶ > 0 && it.hasNext()) {
            it.next();
            this.ᲁᲈᲁᛶ--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ᛱᛷᲀᛵ(ᛵᛴᛲᛷ r2) {
        this.ᛲᛲᛸᲈ = new ᛵᛱᲇᲇ((ᲈᛶᛴᲁ) r2.ᲈᛵᲇᛶ);
    }

    public ᛱᛷᲀᛵ(Iterator it) {
        this.ᛲᛲᛸᲈ = it;
    }

    public ᛱᛷᲀᛵ(ᛷᛸᛴᛲ r2) {
        this.ᛲᛲᛸᲈ = r2.ᛶᛴᛵᲁ.iterator();
        this.ᲁᲈᲁᛶ = r2.ᲈᛵᲇᛶ;
    }
}

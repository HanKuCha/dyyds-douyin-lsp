package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛱᲇᲇ implements Iterator, ᛸᛱᛳᛸ {
    public final Iterator ᛲᛲᛸᲈ;
    public Object ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲁᛳᛷᛲ ᲀᛵᛵᲁ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;
    public int ᲁᲈᲁᛶ = -1;

    public ᛵᛱᲇᲇ(ᲇᲈᲇᛴ r2) {
        this.ᲀᛵᛵᲁ = r2;
        this.ᛲᛲᛸᲈ = ((ᲁᛳᛷᛲ) r2.ᲇᛲᛲᛳ).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (this.ᲁᲈᲁᛶ == -1) {
                    ᛶᛴᛵᲁ();
                }
                return this.ᲁᲈᲁᛶ == 1;
            default:
                if (this.ᲁᲈᲁᛶ == -1) {
                    ᲈᛵᲇᛶ();
                }
                return this.ᲁᲈᲁᛶ == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (this.ᲁᲈᲁᛶ == -1) {
                    ᛶᛴᛵᲁ();
                }
                if (this.ᲁᲈᲁᛶ == 0) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                Object obj = this.ᛸᛳᛱᛷ;
                this.ᛸᛳᛱᛷ = null;
                this.ᲁᲈᲁᛶ = -1;
                return obj;
            default:
                if (this.ᲁᲈᲁᛶ == -1) {
                    ᲈᛵᲇᛶ();
                }
                if (this.ᲁᲈᲁᛶ == 0) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                Object obj2 = this.ᛸᛳᛱᛷ;
                this.ᛸᛳᛱᛷ = null;
                this.ᲁᲈᲁᛶ = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public final void ᛶᛴᛵᲁ() {
        Object next;
        ᲈᛶᛴᲁ r0 = (ᲈᛶᛴᲁ) this.ᲀᛵᛵᲁ;
        do {
            Iterator it = this.ᛲᛲᛸᲈ;
            if (!it.hasNext()) {
                this.ᲁᲈᲁᛶ = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) r0.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ(next)).booleanValue() != r0.ᲈᛵᲇᛶ);
        this.ᛸᛳᛱᛷ = next;
        this.ᲁᲈᲁᛶ = 1;
    }

    public final void ᲈᛵᲇᛶ() {
        Iterator it = this.ᛲᛲᛸᲈ;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((ᲇᲈᲇᛴ) this.ᲀᛵᛵᲁ).ᲈᛵᲇᛶ.ᲁᲈᲁᛶ(next)).booleanValue()) {
                this.ᲁᲈᲁᛶ = 1;
                this.ᛸᛳᛱᛷ = next;
                return;
            }
        }
        this.ᲁᲈᲁᛶ = 0;
    }

    public ᛵᛱᲇᲇ(ᲈᛶᛴᲁ r2) {
        this.ᲀᛵᛵᲁ = r2;
        this.ᛲᛲᛸᲈ = r2.ᛶᛴᛵᲁ.iterator();
    }
}

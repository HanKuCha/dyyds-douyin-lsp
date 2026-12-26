package yyds;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᛴᛶ implements Iterator {
    public ᲀᛲᛲᛷ ᛲᛲᛸᲈ = null;
    public ᲀᛲᛲᛷ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛱᛳᛱᛶ ᛸᛳᛱᛷ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    public ᛱᛸᛴᛶ(ᛱᛳᛱᛶ r1, byte b) {
        this.ᲀᛵᛵᲁ = b;
        this.ᛸᛳᛱᛷ = r1;
        this.ᛴᛱᛲᛵ = r1.ᛷᲈᛸᲀ.ᛸᛳᛱᛷ;
        this.ᲁᲈᲁᛶ = r1.ᲀᛵᛵᲁ;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ᛴᛱᛲᛵ != this.ᛸᛳᛱᛷ.ᛷᲈᛸᲀ;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛶᛴᛵᲁ();
            default:
                return ᛶᛴᛵᲁ().ᛷᲈᛸᲀ;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        ᲀᛲᛲᛷ r0 = this.ᛲᛲᛸᲈ;
        if (r0 == null) {
            throw new IllegalStateException();
        }
        ᛱᛳᛱᛶ r2 = this.ᛸᛳᛱᛷ;
        r2.ᲇᛲᛲᛳ(r0, true);
        this.ᛲᛲᛸᲈ = null;
        this.ᲁᲈᲁᛶ = r2.ᲀᛵᛵᲁ;
    }

    public final ᲀᛲᛲᛷ ᛶᛴᛵᲁ() {
        ᲀᛲᛲᛷ r0 = this.ᛴᛱᛲᛵ;
        ᛱᛳᛱᛶ r1 = this.ᛸᛳᛱᛷ;
        if (r0 == r1.ᛷᲈᛸᲀ) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        if (r1.ᲀᛵᛵᲁ != this.ᲁᲈᲁᛶ) {
            throw new ConcurrentModificationException();
        }
        this.ᛴᛱᛲᛵ = r0.ᛸᛳᛱᛷ;
        this.ᛲᛲᛸᲈ = r0;
        return r0;
    }
}

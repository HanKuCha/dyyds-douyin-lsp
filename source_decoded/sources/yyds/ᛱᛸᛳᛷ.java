package yyds;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᛳᛷ implements Iterator, ᛸᛱᛳᛸ {
    public final ᲀᛵᛴᲀ ᛴᛱᛲᛵ;

    public ᛱᛸᛳᛷ(ᲇᲁᛲᛳ r5) {
        ᛲᲈᛵ[] r1 = new ᛲᲈᛵ[8];
        for (int i = 0; i < 8; i++) {
            r1[i] = new ᛴᛷᛱᛳ(this);
        }
        this.ᛴᛱᛲᛵ = new ᲀᛵᛴᲀ(r5, r1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (Map.Entry) this.ᛴᛱᛲᛵ.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.ᛴᛱᛲᛵ.remove();
    }
}

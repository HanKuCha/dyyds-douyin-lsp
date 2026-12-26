package yyds;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᛲᛲ extends ᛷᛵᲈᛱ implements Set, Collection, ᛸᛱᛳᛸ {
    public static final ᛷᛸᛲᛲ ᛸᛳᛱᛷ;
    public final Object ᛲᛲᛸᲈ;
    public final Object ᛴᛱᛲᛵ;
    public final ᲇᲀᲀᲇ ᲁᲈᲁᛶ;

    static {
        ᛱᲇᛵ r1 = ᛱᲇᛵ.ᛷᲈᛸᲀ;
        ᛸᛳᛱᛷ = new ᛷᛸᛲᛲ(r1, r1, ᲇᲀᲀᲇ.ᲁᲈᲁᛶ);
    }

    public ᛷᛸᛲᛲ(Object obj, Object obj2, ᲇᲀᲀᲇ r3) {
        this.ᛴᛱᛲᛵ = obj;
        this.ᛲᛲᛸᲈ = obj2;
        this.ᲁᲈᲁᛶ = r3;
    }

    @Override // yyds.ᛶᛷᛷᛶ, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.ᲁᲈᲁᛶ.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ᛳᛲᛶᛴ(this.ᛴᛱᛲᛵ, this.ᲁᲈᲁᛶ);
    }

    @Override // yyds.ᛶᛷᛷᛶ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ;
    }
}

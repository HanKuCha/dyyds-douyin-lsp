package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛲᲈᲈ implements ᛴᛸᛲᲇ, Iterable, ᛸᛱᛳᛸ {
    public final int ᛲᛲᛸᲈ;
    public final ᛲᛶᲀ ᛴᛱᛲᛵ;
    public final ᛷᲀᲁᛳ ᲁᲈᲁᛶ;

    public ᲈᛲᲈᲈ(ᛲᛶᲀ r1, int i, ᛶᛸᲁᲀ r3, ᛷᲀᲁᛳ r4) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = r4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᲈᛲᲈᲈ)) {
            return false;
        }
        ᲈᛲᲈᲈ r3 = (ᲈᛲᲈᲈ) obj;
        return r3.ᛲᛲᛸᲈ == this.ᛲᛲᛸᲈ && r3.ᛴᛱᛲᛵ == this.ᛴᛱᛲᛵ && r3.ᲁᲈᲁᛶ.equals(this.ᲁᲈᲁᛶ);
    }

    public final int hashCode() {
        return this.ᲁᲈᲁᛶ.hashCode() + ((this.ᛴᛱᛲᛵ.hashCode() + (this.ᛲᛲᛸᲈ * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ᛸᛵᲁᲀ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, null, this.ᲁᲈᲁᛶ);
    }
}

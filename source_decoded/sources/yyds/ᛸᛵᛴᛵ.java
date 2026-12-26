package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛵᛴᛵ implements ᛴᛸᛲᲇ, Iterable, ᛸᛱᛳᛸ {
    public final int ᛲᛲᛸᲈ;
    public final ᛲᛶᲀ ᛴᛱᛲᛵ;
    public final int ᲁᲈᲁᛶ;

    public ᛸᛵᛴᛵ(ᛲᛶᲀ r1, int i, int i2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛸᛵᛴᛵ)) {
            return false;
        }
        ᛸᛵᛴᛵ r3 = (ᛸᛵᛴᛵ) obj;
        return r3.ᛲᛲᛸᲈ == this.ᛲᛲᛸᲈ && r3.ᲁᲈᲁᛶ == this.ᲁᲈᲁᛶ && r3.ᛴᛱᛲᛵ == this.ᛴᛱᛲᛵ;
    }

    public final int hashCode() {
        return (this.ᛴᛱᛲᛵ.hashCode() * 31) + this.ᛲᛲᛸᲈ;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ᛲᛶᲀ r0 = this.ᛴᛱᛲᛵ;
        if (r0.ᛶᛲᲁᲀ != this.ᲁᲈᲁᛶ) {
            ᛵᲈᛲᲈ.ᲇᛸᛵᛶ();
        }
        int i = this.ᛲᛲᛸᲈ;
        r0.ᛴᛱᛲᛵ(i);
        return new ᛶᛵᛴᛶ(r0, i + 1, r0.ᛴᛱᛲᛵ[(i * 5) + 3] + i);
    }
}

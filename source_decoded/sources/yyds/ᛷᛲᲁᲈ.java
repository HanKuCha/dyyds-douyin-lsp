package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᲁᲈ {
    public final ᲈᛴᲀᛲ ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final List ᲇᛲᛲᛳ;
    public ᛸᛴᛵᲈ ᲇᛸᛵᛶ;
    public final List ᲈᛵᲇᛶ;

    public ᛷᛲᲁᲈ(ᲈᛴᲀᛲ r1, List list, List list2, int i) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = list;
        this.ᲇᛲᛲᛳ = list2;
        this.ᛸᛲᛵᲁ = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ᛷᛲᲁᲈ.class != obj.getClass()) {
            return false;
        }
        ᛷᛲᲁᲈ r3 = (ᛷᛲᲁᲈ) obj;
        return this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛶᛴᛵᲁ(), r3.ᛶᛴᛵᲁ());
    }

    public final int hashCode() {
        return ᛶᛴᛵᲁ().hashCode() + (this.ᛸᛲᛵᲁ * 31);
    }

    public final String toString() {
        return "NavigationEventHistory(currentIndex=" + this.ᛸᛲᛵᲁ + ", mergedHistory=" + ᛶᛴᛵᲁ() + ')';
    }

    public final List ᛶᛴᛵᲁ() {
        ᛸᛴᛵᲈ r0 = this.ᲇᛸᛵᛶ;
        if (r0 != null) {
            return r0;
        }
        ᛸᛴᛵᲈ r1 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
        r1.addAll(this.ᲈᛵᲇᛶ);
        ᲈᛴᲀᛲ r2 = this.ᛶᛴᛵᲁ;
        if (r2 != null) {
            r1.add(r2);
        }
        r1.addAll(this.ᲇᛲᛲᛳ);
        ᛸᛴᛵᲈ r3 = ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r1);
        this.ᲇᛸᛵᛶ = r3;
        return r3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ᛷᛲᲁᲈ() {
        ᛶᛳᛲᲇ r1 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        this(null, r1, r1, -1);
    }
}

package yyds;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛱᛶᛸ {
    public final Map ᛴᛱᛲᛵ;
    public final ᲀᛶᛴᛴ ᛶᛴᛵᲁ;
    public final ᛶᛵᲇᛲ ᛸᛲᛵᲁ;
    public final ᛱᛲᛱᛷ ᲇᛲᛲᛳ;
    public final boolean ᲇᛸᛵᛶ;
    public final ᛴᛳᛲᲈ ᲈᛵᲇᛶ;

    public /* synthetic */ ᲇᛱᛶᛸ(ᲀᛶᛴᛴ r3, ᛴᛳᛲᲈ r4, ᛱᛲᛱᛷ r5, ᛶᛵᲇᛲ r6, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : r3, (i & 2) != 0 ? null : r4, (i & 4) != 0 ? null : r5, (i & 8) != 0 ? null : r6, (i & 32) == 0, (i & 64) != 0 ? ᛶᲇᛵᲈ.ᛴᛱᛲᛵ : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛱᛶᛸ)) {
            return false;
        }
        ᲇᛱᛶᛸ r5 = (ᲇᛱᛶᛸ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ == r5.ᲇᛸᛵᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ);
    }

    public final int hashCode() {
        ᲀᛶᛴᛴ r1 = this.ᛶᛴᛵᲁ;
        int iHashCode = (r1 == null ? 0 : r1.ᛶᛴᛵᲁ.hashCode()) * 31;
        ᛴᛳᛲᲈ r3 = this.ᲈᛵᲇᛶ;
        int iHashCode2 = (iHashCode + (r3 == null ? 0 : r3.hashCode())) * 31;
        ᛱᛲᛱᛷ r4 = this.ᲇᛲᛲᛳ;
        int iHashCode3 = (iHashCode2 + (r4 == null ? 0 : r4.hashCode())) * 31;
        ᛶᛵᲇᛲ r5 = this.ᛸᛲᛵᲁ;
        return this.ᛴᛱᛲᛵ.hashCode() + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ((iHashCode3 + (r5 != null ? r5.hashCode() : 0)) * 961, 31, this.ᲇᛸᛵᛶ);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.ᛶᛴᛵᲁ + ", slide=" + this.ᲈᛵᲇᛶ + ", changeSize=" + this.ᲇᛲᛲᛳ + ", scale=" + this.ᛸᛲᛵᲁ + ", veil=null, hold=" + this.ᲇᛸᛵᛶ + ", effectsMap=" + this.ᛴᛱᛲᛵ + ')';
    }

    public ᲇᛱᛶᛸ(ᲀᛶᛴᛴ r1, ᛴᛳᛲᲈ r2, ᛱᛲᛱᛷ r3, ᛶᛵᲇᛲ r4, boolean z, Map map) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = z;
        this.ᛴᛱᛲᛵ = map;
    }
}

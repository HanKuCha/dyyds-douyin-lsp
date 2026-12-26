package yyds;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲈᲈᲇ {
    public static final ᛶᲈᲈᲇ ᲇᛲᛲᛳ = new ᛶᲈᲈᲇ(ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(new ArrayList()), null);
    public final Set ᛶᛴᛵᲁ;
    public final ᛶᛵᲈ ᲈᛵᲇᛶ;

    public ᛶᲈᲈᲇ(Set set, ᛶᛵᲈ r2) {
        this.ᛶᛴᛵᲁ = set;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛶᲈᲈᲇ)) {
            return false;
        }
        ᛶᲈᲈᲇ r3 = (ᛶᲈᲈᲇ) obj;
        return r3.ᛶᛴᛵᲁ.equals(this.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᲈᛵᲇᛶ, this.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode = (this.ᛶᛴᛵᲁ.hashCode() + 1517) * 41;
        ᛶᛵᲈ r1 = this.ᲈᛵᲇᛶ;
        return iHashCode + (r1 != null ? r1.hashCode() : 0);
    }
}

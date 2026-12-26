package yyds;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛷᛴᲈ {
    public final ᛶᲀᛸᛱ ᛶᛴᛵᲁ;
    public final Collection ᛸᛲᛵᲁ;
    public final Set ᲇᛲᛲᛳ;
    public final ᛶᛵᛶ ᲈᛵᲇᛶ;

    public ᛷᛷᛴᲈ(ᛶᲀᛸᛱ r2, ᛶᛵᛶ r3, EnumSet enumSet, ArrayList arrayList) {
        ᛵᛳᲁᲈ.ᛵᲇᛴᲇ(r2, "jsonProvider can not be null");
        ᛵᛳᲁᲈ.ᛵᲇᛴᲇ(r3, "mappingProvider can not be null");
        ᛵᛳᲁᲈ.ᛵᲇᛴᲇ(enumSet, "setOptions can not be null");
        ᛵᛳᲁᲈ.ᛵᲇᛴᲇ(arrayList, "evaluationListeners can not be null");
        this.ᛶᛴᛵᲁ = r2;
        this.ᲈᛵᲇᛶ = r3;
        this.ᲇᛲᛲᛳ = Collections.unmodifiableSet(enumSet);
        this.ᛸᛲᛵᲁ = Collections.unmodifiableCollection(arrayList);
    }

    public static ᛶᛴᛲᲀ ᛶᛴᛵᲁ() {
        ᛶᛴᛲᲀ r0 = new ᛶᛴᛲᲀ((byte) 4);
        r0.ᛸᛳᛱᛷ = EnumSet.noneOf(ᲀᲇᛷᛷ.class);
        r0.ᲀᛵᛵᲁ = new ArrayList();
        return r0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ᛷᛷᛴᲈ.class != obj.getClass()) {
            return false;
        }
        ᛷᛷᛴᲈ r3 = (ᛷᛷᛴᲈ) obj;
        return this.ᲈᛵᲇᛶ.getClass() == r3.ᲈᛵᲇᛶ.getClass() && Objects.equals(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ);
    }
}

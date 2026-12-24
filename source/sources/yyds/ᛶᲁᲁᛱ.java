package yyds;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲁᲁᛱ {
    public final Set ᛶᛴᛵᲁ;
    public final Set ᲈᛵᲇᛶ;

    public ᛶᲁᲁᛱ(Set set, Set set2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1417975407579136L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1418014062284800L);
        this.ᛶᛴᛵᲁ = set;
        this.ᲈᛵᲇᛶ = set2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᲁᲁᛱ)) {
            return false;
        }
        ᛶᲁᲁᛱ r3 = (ᛶᲁᲁᛱ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1418198745878528L) + this.ᛶᛴᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1418323299930112L) + this.ᲈᛵᲇᛶ + ')';
    }
}

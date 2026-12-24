package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᲈᲈᛴ {
    public final ArrayList ᛶᛴᛵᲁ;

    public ᲁᲈᲈᛴ(ArrayList arrayList) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-877836025466880L);
        this.ᛶᛴᛵᲁ = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᲁᲈᲈᛴ) && this.ᛶᛴᛵᲁ.equals(((ᲁᲈᲈᛴ) obj).ᛶᛴᛵᲁ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-877947694616576L) + this.ᛶᛴᛵᲁ + ')';
    }
}

package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛷᛱᛴ {
    public final List ᛶᛴᛵᲁ;
    public final boolean ᲈᛵᲇᛶ;

    public ᲀᛷᛱᛴ(List list, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-703735231156224L);
        this.ᛶᛴᛵᲁ = list;
        this.ᲈᛵᲇᛶ = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲀᛷᛱᛴ)) {
            return false;
        }
        ᲀᛷᛱᛴ r3 = (ᲀᛷᛱᛴ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᲈᛵᲇᛶ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-703778180829184L));
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-703868375142400L));
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}

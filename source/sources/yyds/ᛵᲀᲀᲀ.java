package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲀᲀᲀ {
    public final List ᛶᛴᛵᲁ;

    public ᛵᲀᲀᲀ(List list) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914661075062784L);
        this.ᛶᛴᛵᲁ = list;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᛵᲀᲀᲀ) && this.ᛶᛴᛵᲁ.equals(((ᛵᲀᲀᲀ) obj).ᛶᛴᛵᲁ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-914704024735744L) + this.ᛶᛴᛵᲁ + ')';
    }
}

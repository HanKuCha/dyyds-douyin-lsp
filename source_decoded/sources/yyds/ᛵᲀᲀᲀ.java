package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲀᲀᲀ {
    public final List ᛶᛴᛵᲁ;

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
        return "ArticleImage(urls=" + this.ᛶᛴᛵᲁ + ')';
    }

    public ᛵᲀᲀᲀ(List list) {
        this.ᛶᛴᛵᲁ = list;
    }
}

package yyds;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛸᛵᛴ {
    public final Locale ᛶᛴᛵᲁ;

    public ᛸᛸᛵᛴ(Locale locale) {
        this.ᛶᛴᛵᲁ = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ᛸᛸᛵᛴ)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ.toLanguageTag(), ((ᛸᛸᛵᛴ) obj).ᛶᛴᛵᲁ.toLanguageTag());
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.ᛶᛴᛵᲁ.toLanguageTag();
    }
}

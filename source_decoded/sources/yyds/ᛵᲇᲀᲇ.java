package yyds;

import android.view.DisplayCutout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲇᲀᲇ {
    public final DisplayCutout ᛶᛴᛵᲁ;

    public ᛵᲇᲀᲇ(DisplayCutout displayCutout) {
        this.ᛶᛴᛵᲁ = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ᛵᲇᲀᲇ.class != obj.getClass()) {
            return false;
        }
        return this.ᛶᛴᛵᲁ.equals(((ᛵᲇᲀᲇ) obj).ᛶᛴᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.ᛶᛴᛵᲁ + "}";
    }
}

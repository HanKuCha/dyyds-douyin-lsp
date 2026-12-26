package yyds;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲁᛳᛱ {
    public final String ᛶᛴᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛴᲁᛳᛱ(String str, int i, int i2) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛴᲁᛳᛱ)) {
            return false;
        }
        ᛴᲁᛳᛱ r4 = (ᛴᲁᛳᛱ) obj;
        return this.ᛶᛴᛵᲁ.equals(r4.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r4.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r4.ᲇᛲᛲᛳ;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.ᲈᛵᲇᛶ);
        Integer numValueOf2 = Integer.valueOf(this.ᲇᛲᛲᛳ);
        Float fValueOf = Float.valueOf(1.0f);
        return Objects.hash(this.ᛶᛴᛵᲁ, numValueOf, numValueOf2, fValueOf, 0, 0, 0, fValueOf);
    }

    public final String toString() {
        return "DisplayShapeCompat{ spec=" + Integer.valueOf(this.ᛶᛴᛵᲁ.hashCode()) + " displayWidth=" + this.ᲈᛵᲇᛶ + " displayHeight=" + this.ᲇᛲᛲᛳ + " physicalPixelDisplaySizeRatio=1.0 rotation=0 offsetX=0 offsetY=0 scale=1.0}";
    }
}

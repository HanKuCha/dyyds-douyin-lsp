package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛲᛴᛸ implements ᲀᛷᛱᛵ {
    public final float[] ᛶᛴᛵᲁ;
    public final float[] ᲈᛵᲇᛶ;

    public ᲇᛲᛴᛸ(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Array lengths must match and be nonzero");
            throw null;
        }
        this.ᛶᛴᛵᲁ = fArr;
        this.ᲈᛵᲇᛶ = fArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ᲇᛲᛴᛸ)) {
            return false;
        }
        ᲇᛲᛴᛸ r3 = (ᲇᛲᛴᛸ) obj;
        return Arrays.equals(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && Arrays.equals(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.ᲈᛵᲇᛶ) + (Arrays.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        return "FontScaleConverter{fromSpValues=" + Arrays.toString(this.ᛶᛴᛵᲁ) + ", toDpValues=" + Arrays.toString(this.ᲈᛵᲇᛶ) + '}';
    }

    @Override // yyds.ᲀᛷᛱᛵ
    public final float ᛶᛴᛵᲁ(float f) {
        return ᛲᲈᛴᛵ.ᛸᛳᛱᛷ(f, this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᲀᛷᛱᛵ
    public final float ᲈᛵᲇᛶ(float f) {
        return ᛲᲈᛴᛵ.ᛸᛳᛱᛷ(f, this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ);
    }
}

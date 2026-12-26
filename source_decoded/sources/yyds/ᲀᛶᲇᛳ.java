package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛶᲇᛳ extends ᛸᲁᛴᛵ {
    public final float ᲁᲈᛳᛸ;

    public ᲀᛶᲇᛳ(float f) {
        this.ᲁᲈᛳᛸ = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᲀᛶᲇᛳ) {
            return this.ᲁᲈᛳᛸ == ((ᲀᛶᲇᛳ) obj).ᲁᲈᛳᛸ;
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.hashCode(this.ᲁᲈᛳᛸ) * 31) + 1082130432) * 29791;
    }

    public final String toString() {
        return "Stroke(width=" + this.ᲁᲈᛳᛸ + ", miter=4.0, cap=Butt, join=Miter, pathEffect=null)";
    }
}

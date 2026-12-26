package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᛸ implements ᛸᲈᲈᛳ {
    public final float ᛶᛴᛵᲁ;

    public ᛴᛵᛸ(float f) {
        this.ᛶᛴᛵᲁ = f;
        if (f < 0.0f || f > 100.0f) {
            ᲁᲀᲀᲈ.ᛶᛴᛵᲁ("The percent should be in the range of [0, 100]");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ᛴᛵᛸ) && Float.compare(this.ᛶᛴᛵᲁ, ((ᛴᛵᛸ) obj).ᛶᛴᛵᲁ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return "CornerSize(size = " + this.ᛶᛴᛵᲁ + "%)";
    }

    @Override // yyds.ᛸᲈᲈᛳ
    public final float ᛶᛴᛵᲁ(long j, ᛵᲇᛳᲀ r3) {
        return (this.ᛶᛴᛵᲁ / 100.0f) * ᛶᲁᛲᛵ.ᛶᛴᛵᲁ(j);
    }
}

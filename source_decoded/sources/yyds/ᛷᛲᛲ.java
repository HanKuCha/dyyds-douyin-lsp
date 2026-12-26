package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᛲ implements ᛸᲈᲈᛳ {
    public final float ᛶᛴᛵᲁ;

    public ᛷᛲᛲ(float f) {
        this.ᛶᛴᛵᲁ = f;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᛷᛲᛲ) && ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᛶᛴᛵᲁ, ((ᛷᛲᛲ) obj).ᛶᛴᛵᲁ);
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return "CornerSize(size = " + this.ᛶᛴᛵᲁ + ".dp)";
    }

    @Override // yyds.ᛸᲈᲈᛳ
    public final float ᛶᛴᛵᲁ(long j, ᛵᲇᛳᲀ r3) {
        return r3.ᲁᛵᲀᛵ(this.ᛶᛴᛵᲁ);
    }
}

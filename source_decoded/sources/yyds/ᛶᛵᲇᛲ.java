package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵᲇᛲ {
    public final long ᛶᛴᛵᲁ;
    public final ᛷᛳᲇᲁ ᲈᛵᲇᛶ;

    public ᛶᛵᲇᛲ(long j, ᛷᛳᲇᲁ r3) {
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = r3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᛵᲇᛲ)) {
            return false;
        }
        ᛶᛵᲇᛲ r5 = (ᛶᛵᲇᛲ) obj;
        return ᛲᛵᛳᛸ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(-1437807405, 31, this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return "Scale(scale=0.8, transformOrigin=" + ((Object) ᛲᛵᛳᛸ.ᲈᛵᲇᛶ(this.ᛶᛴᛵᲁ)) + ", animationSpec=" + this.ᲈᛵᲇᛶ + ')';
    }
}

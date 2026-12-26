package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᲁ {
    public static final ᛵᛳᲁ ᲇᛲᛲᛳ = new ᛵᛳᲁ(0, 0);
    public final long ᛶᛴᛵᲁ;
    public final long ᲈᛵᲇᛶ;

    public ᛵᛳᲁ(long j, long j2) {
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛳᲁ)) {
            return false;
        }
        ᛵᛳᲁ r5 = (ᛵᛳᲁ) obj;
        return ᛸᲇᛵᛶ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᲈᛵᲇᛶ) + (Long.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }
}

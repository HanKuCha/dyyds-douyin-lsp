package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛳᛷᲈ {
    public static final ᲀᛳᛷᲈ ᲈᛵᲇᛶ = new ᲀᛳᛷᲈ(new ᛱᛷᛴᛶ());
    public final ᛱᛷᛴᛶ ᛶᛴᛵᲁ;

    public ᲀᛳᛷᲈ(ᛱᛷᛴᛶ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ᲀᛳᛷᲈ) && this.ᛶᛴᛵᲁ.equals(((ᲀᛳᛷᲈ) obj).ᛶᛴᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode() * 31;
    }

    public final String toString() {
        return "ProgressBarRangeInfo(current=0.0, range=" + this.ᛶᛴᛵᲁ + ", steps=0)";
    }
}

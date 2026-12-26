package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛴᲀᛲ {
    public final int ᛶᛴᛵᲁ;
    public final boolean ᲈᛵᲇᛶ;
    public static final ᲁᛴᲀᛲ ᲇᛲᛲᛳ = new ᲁᛴᲀᛲ(2, false);
    public static final ᲁᛴᲀᛲ ᛸᛲᛵᲁ = new ᲁᛴᲀᛲ(1, true);

    public ᲁᛴᲀᛲ(int i, boolean z) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲁᛴᲀᛲ)) {
            return false;
        }
        ᲁᛴᲀᛲ r5 = (ᲁᛴᲀᛲ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᲈᛵᲇᛶ) + (Integer.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        if (equals(ᲇᛲᛲᛳ)) {
            return "TextMotion.Static";
        }
        return equals(ᛸᛲᛵᲁ) ? "TextMotion.Animated" : "Invalid";
    }
}

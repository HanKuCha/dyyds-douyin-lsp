package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲀᛳ {
    public final float ᛶᛴᛵᲁ;
    public final float ᲈᛵᲇᛶ;

    public ᛲᲀᛳ(float f, float f2) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᲀᛳ)) {
            return false;
        }
        ᛲᲀᛳ r5 = (ᛲᲀᛳ) obj;
        return Float.compare(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) == 0 && Float.compare(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲈᛵᲇᛶ) + (Float.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineStats(darkRatio=");
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛶᛴᛵᲁ, -927996948516864L);
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}

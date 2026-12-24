package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛱᲇᛳ {
    public final boolean ᛶᛴᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public ᲁᛱᲇᛳ(Object obj, String str, boolean z) {
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = obj;
        this.ᲇᛲᛲᛳ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲁᛱᲇᛳ)) {
            return false;
        }
        ᲁᛱᲇᛳ r3 = (ᲁᛱᲇᛳ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.ᛶᛴᛵᲁ) * 31;
        Object obj = this.ᲈᛵᲇᛶ;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.ᲇᛲᛲᛳ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-693057942458368L));
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛶᛴᛵᲁ, -693148136771584L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-693186791477248L));
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᲇᛲᛲᛳ, ')');
    }
}

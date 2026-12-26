package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲇᲈᛳ {
    public final String ᛶᛴᛵᲁ;
    public final ᲁᛱᲀᲈ ᛸᛲᛵᲁ;
    public final ᲀᛶᛱᲀ ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛵᲇᲈᛳ) {
            ᛵᲇᲈᛳ r5 = (ᛵᲇᲈᛳ) obj;
            return this.ᛶᛴᛵᲁ.equals(r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r5.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r5.ᛸᛲᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛸᛲᛵᲁ.hashCode() + ((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConfigEntry(key=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -909799172083712L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", getValue=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", setValue=");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(')');
        return sb.toString();
    }

    public ᛵᲇᲈᛳ(String str, Object obj, ᲀᛶᛱᲀ r5, ᲁᛱᲀᲈ r6) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = obj;
        this.ᲇᛲᛲᛳ = r5;
        this.ᛸᛲᛵᲁ = r6;
    }
}

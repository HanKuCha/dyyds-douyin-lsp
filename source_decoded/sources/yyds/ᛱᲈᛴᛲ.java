package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᛴᛲ {
    public Class ᛶᛴᛵᲁ;
    public Class ᲇᛲᛲᛳ;
    public Class ᲈᛵᲇᛶ;

    public ᛱᲈᛴᛲ(Class cls, Class cls2, Class cls3) {
        this.ᛶᛴᛵᲁ = cls;
        this.ᲈᛵᲇᛶ = cls2;
        this.ᲇᛲᛲᛳ = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ᛱᲈᛴᛲ.class != obj.getClass()) {
            return false;
        }
        ᛱᲈᛴᛲ r5 = (ᛱᲈᛴᛲ) obj;
        return this.ᛶᛴᛵᲁ.equals(r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r5.ᲈᛵᲇᛶ) && ᲀᛵᛴᛶ.ᛲᛲᛸᲈ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        int iHashCode = (this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31;
        Class cls = this.ᲇᛲᛲᛳ;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.ᛶᛴᛵᲁ + ", second=" + this.ᲈᛵᲇᛶ + '}';
    }
}

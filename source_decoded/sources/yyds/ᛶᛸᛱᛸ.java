package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛸᛱᛸ {
    public float ᛶᛴᛵᲁ;
    public boolean ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᛸᛱᛸ)) {
            return false;
        }
        ᛶᛸᛱᛸ r3 = (ᛶᛸᛱᛸ) obj;
        return Float.compare(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) == 0 && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 961, this.ᲈᛵᲇᛶ);
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.ᛶᛴᛵᲁ + ", fill=" + this.ᲈᛵᲇᛶ + ", crossAxisAlignment=null, flowLayoutData=null)";
    }
}

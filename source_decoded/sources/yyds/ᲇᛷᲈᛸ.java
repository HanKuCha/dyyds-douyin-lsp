package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛷᲈᛸ extends ᲀᛲᛳᲈ {
    public final String ᛶᛴᛵᲁ;
    public final ᲈᲇᛱᛷ ᲈᛵᲇᛶ;

    public ᲇᛷᲈᛸ(String str, ᲈᲇᛱᛷ r2) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛷᲈᛸ)) {
            return false;
        }
        ᲇᛷᲈᛸ r5 = (ᲇᛷᲈᛸ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode = this.ᛶᛴᛵᲁ.hashCode() * 31;
        ᲈᲇᛱᛷ r1 = this.ᲈᛵᲇᛶ;
        return (iHashCode + (r1 != null ? r1.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(new StringBuilder("LinkAnnotation.Url(url="), this.ᛶᛴᛵᲁ, ')');
    }
}

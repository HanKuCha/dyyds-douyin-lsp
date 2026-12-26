package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛱᲁᛶ {
    public final String ᛶᛴᛵᲁ;
    public String ᲈᛵᲇᛶ;
    public boolean ᲇᛲᛲᛳ = false;
    public ᲈᲇᛱᛶ ᛸᛲᛵᲁ = null;

    public ᛸᛱᲁᛶ(String str, String str2) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᛱᲁᛶ)) {
            return false;
        }
        ᛸᛱᲁᛶ r5 = (ᛸᛱᲁᛶ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        int i = ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31), 31, this.ᲇᛲᛲᛳ);
        ᲈᲇᛱᛶ r3 = this.ᛸᛲᛵᲁ;
        return i + (r3 == null ? 0 : r3.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextSubstitution(layoutCache=");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(", isShowingSubstitution=");
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲇᛲᛲᛳ, ')');
    }
}

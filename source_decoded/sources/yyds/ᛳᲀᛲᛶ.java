package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲀᛲᛶ {
    public int ᛲᛲᛸᲈ;
    public float ᛴᛱᛲᛵ;
    public float ᛶᛴᛵᲁ;
    public float ᛸᛲᛵᲁ;
    public float ᲁᲈᲁᛶ;
    public float ᲇᛲᛲᛳ;
    public float ᲇᛸᛵᛶ;
    public float ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᲀᛲᛶ)) {
            return false;
        }
        ᛳᲀᛲᛶ r5 = (ᛳᲀᛲᛶ) obj;
        return Float.compare(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) == 0 && Float.compare(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) == 0 && Float.compare(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) == 0 && Float.compare(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) == 0 && Float.compare(this.ᲇᛸᛵᛶ, r5.ᲇᛸᛵᛶ) == 0 && Float.compare(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ) == 0 && this.ᛲᛲᛸᲈ == r5.ᛲᛲᛸᲈ && Float.compare(this.ᲁᲈᲁᛶ, r5.ᲁᲈᲁᛶ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲁᲈᲁᛶ) + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛲᛲᛸᲈ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛸᛵᛶ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AuroraBlob(cx=");
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛶᛴᛵᲁ, -1405142045298688L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲈᛵᲇᛶ, -1405167815102464L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲇᛲᛲᛳ, -1405210764775424L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛸᛲᛵᲁ, -1405279484252160L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲇᛸᛵᛶ, -1405305254055936L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛴᛱᛲᛵ, -1405331023859712L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛲᛲᛸᲈ, -1405369678565376L);
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᲁᲈᲁᛶ, ')');
    }
}

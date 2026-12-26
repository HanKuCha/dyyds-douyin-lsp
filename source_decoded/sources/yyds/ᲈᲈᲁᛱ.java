package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᲁᛱ {
    public final Boolean ᛶᛴᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᲈᲈᲁᛱ(Boolean bool, int i, int i2) {
        this.ᛶᛴᛵᲁ = bool;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲈᲈᲁᛱ)) {
            return false;
        }
        ᲈᲈᲁᛱ r5 = (ᲈᲈᲁᛱ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ;
    }

    public final int hashCode() {
        Boolean bool = this.ᛶᛴᛵᲁ;
        return Integer.hashCode(this.ᲇᛲᛲᛳ) + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, (bool == null ? 0 : bool.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContentLayoutState(decorFitsSystemWindows=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", systemUiVisibility=");
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲈᛵᲇᛶ, -924930341867520L);
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᲇᛲᛲᛳ, ')');
    }
}

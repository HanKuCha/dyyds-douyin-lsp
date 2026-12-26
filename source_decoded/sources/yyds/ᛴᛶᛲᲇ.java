package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛶᛲᲇ {
    public final String ᛶᛴᛵᲁ;
    public final int ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛴᛶᛲᲇ)) {
            return false;
        }
        ᛴᛶᛲᲇ r5 = (ᛴᛶᛲᲇ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᲈᛵᲇᛶ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CategoryStatsResult(category=");
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -1390680890413056L);
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᲈᛵᲇᛶ, ')');
    }

    public ᛴᛶᛲᲇ(String str, int i) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = i;
    }
}

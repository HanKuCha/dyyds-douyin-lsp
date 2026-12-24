package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᛶᛲᲇ {
    public final String ᛶᛴᛵᲁ;
    public final int ᲈᛵᲇᛶ;

    public ᛴᛶᛲᲇ(String str, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1390474731982848L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = i;
    }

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
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1390552041394176L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -1390680890413056L);
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}

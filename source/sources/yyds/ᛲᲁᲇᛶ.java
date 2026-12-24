package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛲᲁᲇᛶ {
    public final String ᛶᛴᛵᲁ;
    public final int ᲈᛵᲇᛶ;

    public ᛲᲁᲇᛶ(String str, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1403054691192832L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᲁᲇᛶ)) {
            return false;
        }
        ᛲᲁᲇᛶ r5 = (ᛲᲁᲇᛶ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᲈᛵᲇᛶ) + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1403132000604160L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -1403235079819264L);
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᲈᛵᲇᛶ, ')');
    }
}

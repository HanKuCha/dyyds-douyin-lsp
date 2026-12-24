package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛳᛳ {
    public final String ᛶᛴᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final String ᲈᛵᲇᛶ;

    public ᲇᛳᛳ(String str, int i, String str2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-683677733883904L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-683690618785792L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛳᛳ)) {
            return false;
        }
        ᲇᛳᛳ r3 = (ᲇᛳᛳ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᲇᛲᛲᛳ) + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-683746453360640L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -683823762771968L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -683858122510336L);
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᲇᛲᛲᛳ, ')');
    }
}

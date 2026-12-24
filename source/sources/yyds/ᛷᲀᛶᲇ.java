package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᲀᛶᲇ {
    public final String ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public ᛷᲀᛶᲇ(int i, String str, int i2, String str2, String str3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1405528592355328L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1405545772224512L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1405567247060992L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = str3;
        this.ᛸᛲᛵᲁ = i;
        this.ᲇᛸᛵᛶ = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᲀᛶᲇ)) {
            return false;
        }
        ᛷᲀᛶᲇ r3 = (ᛷᲀᛶᲇ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r3.ᲇᛸᛵᛶ;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᲇᛸᛵᛶ) + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1405648851439616L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -1405708980981760L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -1405743340720128L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -1405777700458496L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛸᛲᛵᲁ, -1405846419935232L);
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(sb, this.ᲇᛸᛵᛶ, ')');
    }
}

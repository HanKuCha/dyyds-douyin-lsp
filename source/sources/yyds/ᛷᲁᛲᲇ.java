package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᲁᛲᲇ {
    public final float ᛲᛲᛸᲈ;
    public final float ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public final float ᛸᛳᛱᛷ;
    public final float ᲀᛵᛵᲁ;
    public final float ᲁᲈᲁᛶ;
    public final float ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final float ᲈᛵᲇᛶ;

    public ᛷᲁᛲᲇ(String str, float f, float f2, float f3, int i, float f4, float f5, float f6, float f7, float f8) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1409845034487808L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = f;
        this.ᲇᛲᛲᛳ = f2;
        this.ᛸᛲᛵᲁ = f3;
        this.ᲇᛸᛵᛶ = i;
        this.ᛴᛱᛲᛵ = f4;
        this.ᛲᛲᛸᲈ = f5;
        this.ᲁᲈᲁᛶ = f6;
        this.ᛸᛳᛱᛷ = f7;
        this.ᲀᛵᛵᲁ = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᲁᛲᲇ)) {
            return false;
        }
        ᛷᲁᛲᲇ r5 = (ᛷᲁᛲᲇ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && Float.compare(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) == 0 && Float.compare(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) == 0 && Float.compare(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) == 0 && this.ᲇᛸᛵᛶ == r5.ᲇᛸᛵᛶ && Float.compare(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ) == 0 && Float.compare(this.ᛲᛲᛸᲈ, r5.ᛲᛲᛸᲈ) == 0 && Float.compare(this.ᲁᲈᲁᛶ, r5.ᲁᲈᲁᛶ) == 0 && Float.compare(this.ᛸᛳᛱᛷ, r5.ᛸᛳᛱᛷ) == 0 && Float.compare(this.ᲀᛵᛵᲁ, r5.ᲀᛵᛵᲁ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲀᛵᛵᲁ) + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛸᛳᛱᛷ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲁᲈᲁᛶ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛲᛲᛸᲈ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛸᛵᛶ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1409896574095360L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -1409965293572096L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲈᛵᲇᛶ, -1409986768408576L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲇᛲᛲᛳ, -1410008243245056L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛸᛲᛵᲁ, -1410051192918016L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛸᛵᛶ, -1410089847623680L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛴᛱᛲᛵ, -1410128502329344L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛲᛲᛸᲈ, -1410167157035008L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᲁᲈᲁᛶ, -1410201516773376L);
        ᲁᛴᛸᛱ.ᲈᛶᛱᛳ(sb, this.ᛸᛳᛱᛷ, -1410235876511744L);
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᲀᛵᛵᲁ, ')');
    }
}

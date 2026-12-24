package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛷᛵᛴ {
    public final boolean ᛲᛲᛸᲈ;
    public final ArrayList ᛴᛱᛲᛵ;
    public final boolean ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final int ᲈᛵᲇᛶ;

    public ᛳᛷᛵᛴ(boolean z, int i, int i2, int i3, int i4, ArrayList arrayList, boolean z2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1414423469625344L);
        this.ᛶᛴᛵᲁ = z;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = i2;
        this.ᛸᛲᛵᲁ = i3;
        this.ᲇᛸᛵᛶ = i4;
        this.ᛴᛱᛲᛵ = arrayList;
        this.ᛲᛲᛸᲈ = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᛷᛵᛴ)) {
            return false;
        }
        ᛳᛷᛵᛴ r3 = (ᛳᛷᛵᛴ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r3.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r3.ᲇᛸᛵᛶ && this.ᛴᛱᛲᛵ.equals(r3.ᛴᛱᛲᛵ) && this.ᛲᛲᛸᲈ == r3.ᛲᛲᛸᲈ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᛲᛲᛸᲈ) + ((this.ᛴᛱᛲᛵ.hashCode() + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛸᛵᛶ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, Boolean.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1414483599167488L));
        ᲁᛴᛸᛱ.ᛶᛱᛳᛸ(sb, this.ᛶᛴᛵᲁ, -1414573793480704L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲈᛵᲇᛶ, -1414638217990144L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛲᛲᛳ, -1414706937466880L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛸᛲᛵᲁ, -1414762772041728L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛸᛵᛶ, -1414844376420352L);
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1414887326093312L));
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᛲᛲᛸᲈ, ')');
    }
}

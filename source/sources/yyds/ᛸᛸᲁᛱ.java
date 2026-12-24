package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛸᲁᛱ {
    public final int ᛶᛴᛵᲁ;
    public final byte[] ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final Boolean ᲇᛸᛵᛶ;
    public final int ᲈᛵᲇᛶ;

    public ᛸᛸᲁᛱ(int i, int i2, int i3, byte[] bArr, Boolean bool) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416454989156352L);
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = i3;
        this.ᛸᛲᛵᲁ = bArr;
        this.ᲇᛸᛵᛶ = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᛸᲁᛱ)) {
            return false;
        }
        ᛸᛸᲁᛱ r5 = (ᛸᛸᲁᛱ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, r5.ᲇᛸᛵᛶ);
    }

    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.ᛸᛲᛵᲁ) + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, Integer.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31)) * 31;
        Boolean bool = this.ᲇᛸᛵᛶ;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416609607979008L));
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛶᛴᛵᲁ, -1416725572096000L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲈᛵᲇᛶ, -1416768521768960L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛲᛲᛳ, -1416841536212992L);
        sb.append(Arrays.toString(this.ᛸᛲᛵᲁ));
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1416931730526208L));
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(')');
        return sb.toString();
    }
}

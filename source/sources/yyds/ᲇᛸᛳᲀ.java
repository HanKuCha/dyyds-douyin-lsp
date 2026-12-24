package yyds;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛸᛳᲀ {
    public final Boolean ᛲᛲᛸᲈ;
    public final byte[] ᛴᛱᛲᛵ;
    public final int ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final ArrayList ᲈᛵᲇᛶ;

    public ᲇᛸᛳᲀ(int i, ArrayList arrayList, int i2, int i3, int i4, byte[] bArr, Boolean bool) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1417262443008000L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1417296802746368L);
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = arrayList;
        this.ᲇᛲᛲᛳ = i2;
        this.ᛸᛲᛵᲁ = i3;
        this.ᲇᛸᛵᛶ = i4;
        this.ᛴᛱᛲᛵ = bArr;
        this.ᛲᛲᛸᲈ = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲇᛸᛳᲀ)) {
            return false;
        }
        ᲇᛸᛳᲀ r3 = (ᲇᛸᛳᲀ) obj;
        return this.ᛶᛴᛵᲁ == r3.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r3.ᲇᛸᛵᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r3.ᛴᛱᛲᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r3.ᛲᛲᛸᲈ);
    }

    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.ᛴᛱᛲᛵ) + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛸᛵᛶ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ, (this.ᲈᛵᲇᛶ.hashCode() + (Integer.hashCode(this.ᛶᛴᛵᲁ) * 31)) * 31, 31), 31), 31)) * 31;
        Boolean bool = this.ᛲᛲᛸᲈ;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1417485781307392L));
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛶᛴᛵᲁ, -1417618925293568L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1417666169933824L));
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛲᛲᛳ, -1417704824639488L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛸᛲᛵᲁ, -1417747774312448L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛸᛵᛶ, -1417820788756480L);
        sb.append(Arrays.toString(this.ᛴᛱᛲᛵ));
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1417910983069696L));
        sb.append(this.ᛲᛲᛸᲈ);
        sb.append(')');
        return sb.toString();
    }
}

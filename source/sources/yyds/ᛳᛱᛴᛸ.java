package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛱᛴᛸ {
    public final String ᛶᛴᛵᲁ;
    public final List ᲈᛵᲇᛶ;

    public ᛳᛱᛴᛸ(String str, List list) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319872529076224L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319898298880000L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᛱᛴᛸ)) {
            return false;
        }
        ᛳᛱᛴᛸ r3 = (ᛳᛱᛴᛸ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319967018356736L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -320082982473728L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(')');
        return sb.toString();
    }
}

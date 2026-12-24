package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛵᛶᛱ {
    public final String ᛶᛴᛵᲁ;
    public final List ᲈᛵᲇᛶ;

    public ᛱᛵᛶᛱ(String str, List list) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705186930102272L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705221289840640L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛱᛵᛶᛱ)) {
            return false;
        }
        ᛱᛵᛶᛱ r5 = (ᛱᛵᛶᛱ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705307189186560L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -705375908663296L);
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ ᛱᛵᛶᛱ(String str) {
        this(str, ᛶᛳᛲᲇ.ᛴᛱᛲᛵ);
    }
}

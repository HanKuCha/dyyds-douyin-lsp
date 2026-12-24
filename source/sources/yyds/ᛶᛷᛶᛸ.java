package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛷᛶᛸ {
    public final String ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final List ᲇᛲᛲᛳ;
    public final String ᲈᛵᲇᛶ;

    public ᛶᛷᛶᛸ(String str, String str2, List list, String str3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87639352414208L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87665122217984L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87703776923648L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87742431629312L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = list;
        this.ᛸᛲᛵᲁ = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᛷᛶᛸ)) {
            return false;
        }
        ᛶᛷᛶᛸ r3 = (ᛶᛷᛶᛸ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        return this.ᛸᛲᛵᲁ.hashCode() + ((this.ᲇᛲᛲᛳ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-87952885026816L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -88073144111104L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -88124683718656L);
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-88176223326208L));
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛸᛲᛵᲁ, ')');
    }
}

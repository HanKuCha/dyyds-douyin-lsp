package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᲁᲀᲁ {
    public final String ᛲᛲᛸᲈ;
    public final String ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final List ᛷᲈᛸᲀ;
    public final int ᛸᛲᛵᲁ;
    public final List ᛸᛳᛱᛷ;
    public final String ᲀᛵᛵᲁ;
    public final String ᲁᲈᲁᛶ;
    public final int ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public ᲀᲁᲀᲁ(String str, String str2, int i, int i2, String str3, String str4, String str5, String str6, List list, String str7, List list2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-655897885413376L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-655910770315264L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-655962309922816L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-655979489792000L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-656031029399552L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-656086863974400L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-656129813647360L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-656177058287616L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-656224302927872L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = i2;
        this.ᲇᛸᛵᛶ = str3;
        this.ᛴᛱᛲᛵ = str4;
        this.ᛲᛲᛸᲈ = str5;
        this.ᲁᲈᲁᛶ = str6;
        this.ᛸᛳᛱᛷ = list;
        this.ᲀᛵᛵᲁ = str7;
        this.ᛷᲈᛸᲀ = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲀᲁᲀᲁ)) {
            return false;
        }
        ᲀᲁᲀᲁ r3 = (ᲀᲁᲀᲁ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ.equals(r3.ᲇᛸᛵᛶ) && this.ᛴᛱᛲᛵ.equals(r3.ᛴᛱᛲᛵ) && this.ᛲᛲᛸᲈ.equals(r3.ᛲᛲᛸᲈ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, r3.ᲁᲈᲁᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, r3.ᛸᛳᛱᛷ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ, r3.ᲀᛵᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ, r3.ᛷᲈᛸᲀ);
    }

    public final int hashCode() {
        return this.ᛷᲈᛸᲀ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲀᛵᛵᲁ, (this.ᛸᛳᛱᛷ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲁᲈᲁᛶ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛲᛲᛸᲈ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛴᛱᛲᛵ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛸᛵᛶ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-656726814101504L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -656821303382016L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -656885727891456L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛲᛲᛳ, -656924382597120L);
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᛸᛲᛵᲁ, -656967332270080L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛸᛵᛶ, -656997397041152L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛴᛱᛲᛵ, -657061821550592L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛲᛲᛸᲈ, -657130541027328L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲁᲈᲁᛶ, -657186375602176L);
        sb.append(this.ᛸᛳᛱᛷ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-657246505144320L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲀᛵᛵᲁ, -657306634686464L);
        sb.append(this.ᛷᲈᛸᲀ);
        sb.append(')');
        return sb.toString();
    }

    public final List ᛶᛴᛵᲁ() {
        ArrayList arrayList = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(this.ᛸᛳᛱᛷ, this.ᛷᲈᛸᲀ), ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(this.ᲁᲈᲁᛶ, this.ᲀᛵᛵᲁ));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-656275842535424L), false) || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-656310202273792L), false)) {
                arrayList2.add(obj);
            }
        }
        return ᲈᛴᛱᛵ.ᛳᛱᲈᛳ(arrayList2);
    }
}

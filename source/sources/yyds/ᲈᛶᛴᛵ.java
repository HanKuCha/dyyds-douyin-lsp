package yyds;

import android.graphics.drawable.Drawable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛶᛴᛵ {
    public final List ᛲᛲᛸᲈ;
    public final Drawable ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final String ᛸᛲᛵᲁ;
    public final boolean ᲁᲈᲁᛶ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public ᲈᛶᛴᛵ(String str, String str2, String str3, String str4, String str5, Drawable drawable, List list, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1388554881601536L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1388580651405312L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1388632191012864L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1388683730620416L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1388735270227968L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1388812579639296L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1388834054475776L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = str2;
        this.ᲇᛲᛲᛳ = str3;
        this.ᛸᛲᛵᲁ = str4;
        this.ᲇᛸᛵᛶ = str5;
        this.ᛴᛱᛲᛵ = drawable;
        this.ᛲᛲᛸᲈ = list;
        this.ᲁᲈᲁᛶ = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲈᛶᛴᛵ)) {
            return false;
        }
        ᲈᛶᛴᛵ r3 = (ᲈᛶᛴᛵ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ.equals(r3.ᲇᛸᛵᛶ) && this.ᛴᛱᛲᛵ.equals(r3.ᛴᛱᛲᛵ) && this.ᛲᛲᛸᲈ.equals(r3.ᛲᛲᛸᲈ) && this.ᲁᲈᲁᛶ == r3.ᲁᲈᲁᛶ;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ᲁᲈᲁᛶ) + ((this.ᛲᛲᛸᲈ.hashCode() + ((this.ᛴᛱᛲᛵ.hashCode() + ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛸᛵᛶ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᛸᛲᛵᲁ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲇᛲᛲᛳ, ᲁᛴᛸᛱ.ᲀᛵᛵᲁ(this.ᲈᛵᲇᛶ, this.ᛶᛴᛵᲁ.hashCode() * 31, 31), 31), 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1389336565649408L));
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛶᛴᛵᲁ, -1389452529766400L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲈᛵᲇᛶ, -1389516954275840L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛲᛲᛳ, -1389581378785280L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᛸᛲᛵᲁ, -1389645803294720L);
        ᲁᛴᛸᛱ.ᲈᛴᛱᲇ(sb, this.ᲇᛸᛵᛶ, -1389735997607936L);
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1389770357346304L));
        sb.append(this.ᛲᛲᛸᲈ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1389894911397888L));
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲁᲈᲁᛶ, ')');
    }
}

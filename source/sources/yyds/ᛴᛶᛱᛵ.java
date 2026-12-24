package yyds;

import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᛶᛱᛵ {
    public final ᲀᛸᲁᛱ ᛴᛱᛲᛵ;
    public final ArrayList ᛶᛴᛵᲁ;
    public final LinearLayout ᛸᛲᛵᲁ;
    public final TextView ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final ArrayList ᲈᛵᲇᛶ;

    public ᛴᛶᛱᛵ(ArrayList arrayList, ArrayList arrayList2, TextView textView, LinearLayout linearLayout, int i, ᲀᛸᲁᛱ r8) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-318343520718848L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-318390765359104L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-318416535162880L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-318455189868544L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-318485254639616L);
        this.ᛶᛴᛵᲁ = arrayList;
        this.ᲈᛵᲇᛶ = arrayList2;
        this.ᲇᛲᛲᛳ = textView;
        this.ᛸᛲᛵᲁ = linearLayout;
        this.ᲇᛸᛵᛶ = i;
        this.ᛴᛱᛲᛵ = r8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛴᛶᛱᛵ)) {
            return false;
        }
        ᛴᛶᛱᛵ r3 = (ᛴᛶᛱᛵ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ == r3.ᲇᛸᛵᛶ && this.ᛴᛱᛲᛵ.equals(r3.ᛴᛱᛲᛵ);
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode() + ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲇᛸᛵᛶ, (this.ᛸᛲᛵᲁ.hashCode() + ((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-318687118102528L));
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-318794492284928L));
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-318833146990592L));
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-318884686598144L));
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-318927636271104L));
        ᲁᛴᛸᛱ.ᛵᲇᛴᲇ(sb, this.ᲇᛸᛵᛶ, -318966290976768L);
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(')');
        return sb.toString();
    }
}

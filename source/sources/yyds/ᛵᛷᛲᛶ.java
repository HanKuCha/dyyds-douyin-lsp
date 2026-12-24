package yyds;

import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛷᛲᛶ {
    public String ᛴᛱᛲᛵ;
    public final EditText ᛶᛴᛵᲁ;
    public final TextView ᛸᛲᛵᲁ;
    public final TextView ᲇᛲᛲᛳ;
    public final TextView ᲇᛸᛵᛶ;
    public final TextView ᲈᛵᲇᛶ;

    public ᛵᛷᛲᛶ(EditText editText, TextView textView, TextView textView2, TextView textView3, TextView textView4, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-320821716848640L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-320868961488896L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-320924796063744L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-320967745736704L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-321019285344256L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-321066529984512L);
        this.ᛶᛴᛵᲁ = editText;
        this.ᲈᛵᲇᛶ = textView;
        this.ᲇᛲᛲᛳ = textView2;
        this.ᛸᛲᛵᲁ = textView3;
        this.ᲇᛸᛵᛶ = textView4;
        this.ᛴᛱᛲᛵ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛷᛲᛶ)) {
            return false;
        }
        ᛵᛷᛲᛶ r3 = (ᛵᛷᛲᛶ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ.equals(r3.ᲇᛸᛵᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r3.ᛴᛱᛲᛵ);
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode() + ((this.ᲇᛸᛵᛶ.hashCode() + ((this.ᛸᛲᛵᲁ.hashCode() + ((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-321487436779520L));
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-321642055602176L));
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-321710775078912L));
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-321766609653760L));
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-321831034163200L));
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-321891163705344L));
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛴᛱᛲᛵ, ')');
    }
}

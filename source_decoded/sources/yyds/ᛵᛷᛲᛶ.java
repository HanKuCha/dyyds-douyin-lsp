package yyds;

import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛷᛲᛶ {
    public String ᛴᛱᛲᛵ;
    public final EditText ᛶᛴᛵᲁ;
    public final TextView ᛸᛲᛵᲁ;
    public final TextView ᲇᛲᛲᛳ;
    public final TextView ᲇᛸᛵᛶ;
    public final TextView ᲈᛵᲇᛶ;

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
        StringBuilder sb = new StringBuilder("FansCountMockViewHolder(valueInput=");
        sb.append(this.ᛶᛴᛵᲁ);
        sb.append(", directButton=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", addButton=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", minusButton=");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(", plusButton=");
        sb.append(this.ᲇᛸᛵᛶ);
        sb.append(", selectedMode=");
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(sb, this.ᛴᛱᛲᛵ, ')');
    }

    public ᛵᛷᛲᛶ(EditText editText, TextView textView, TextView textView2, TextView textView3, TextView textView4, String str) {
        this.ᛶᛴᛵᲁ = editText;
        this.ᲈᛵᲇᛶ = textView;
        this.ᲇᛲᛲᛳ = textView2;
        this.ᛸᛲᛵᲁ = textView3;
        this.ᲇᛸᛵᛶ = textView4;
        this.ᛴᛱᛲᛵ = str;
    }
}

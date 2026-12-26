package yyds;

import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᛴᲈ {
    public final LinearLayout ᛶᛴᛵᲁ;
    public final ᛷᲀᛶᲇ ᲇᛲᛲᛳ;
    public final TextView ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᛴᛴᲈ)) {
            return false;
        }
        ᛸᛴᛴᲈ r3 = (ᛸᛴᛴᲈ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ThemeRowRefs(root=" + this.ᛶᛴᛵᲁ + ", ring=" + this.ᲈᛵᲇᛶ + ", theme=" + this.ᲇᛲᛲᛳ + ')';
    }

    public ᛸᛴᛴᲈ(LinearLayout linearLayout, TextView textView, ᛷᲀᛶᲇ r5) {
        this.ᛶᛴᛵᲁ = linearLayout;
        this.ᲈᛵᲇᛶ = textView;
        this.ᲇᛲᛲᛳ = r5;
    }
}

package yyds;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛵᛲᛱ {
    public final TextView ᛴᛱᛲᛵ;
    public final LinearLayout ᛶᛴᛵᲁ;
    public final TextView ᛸᛲᛵᲁ;
    public final TextView ᲇᛲᛲᛳ;
    public final TextView ᲇᛸᛵᛶ;
    public final ImageView ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᛵᛲᛱ)) {
            return false;
        }
        ᛶᛵᛲᛱ r3 = (ᛶᛵᛲᛱ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ.equals(r3.ᲇᛸᛵᛶ) && this.ᛴᛱᛲᛵ.equals(r3.ᛴᛱᛲᛵ);
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode() + ((this.ᲇᛸᛵᛶ.hashCode() + ((this.ᛸᛲᛵᲁ.hashCode() + ((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "StateViews(root=" + this.ᛶᛴᛵᲁ + ", preview=" + this.ᲈᛵᲇᛶ + ", placeholder=" + this.ᲇᛲᛲᛳ + ", status=" + this.ᛸᛲᛵᲁ + ", choose=" + this.ᲇᛸᛵᛶ + ", restore=" + this.ᛴᛱᛲᛵ + ')';
    }

    public ᛶᛵᛲᛱ(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.ᛶᛴᛵᲁ = linearLayout;
        this.ᲈᛵᲇᛶ = imageView;
        this.ᲇᛲᛲᛳ = textView;
        this.ᛸᛲᛵᲁ = textView2;
        this.ᲇᛸᛵᛶ = textView3;
        this.ᛴᛱᛲᛵ = textView4;
    }
}

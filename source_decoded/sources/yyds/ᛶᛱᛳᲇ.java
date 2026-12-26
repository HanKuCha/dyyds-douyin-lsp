package yyds;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱᛳᲇ {
    public final LinearLayout ᛶᛴᛵᲁ;
    public final TextView ᛸᛲᛵᲁ;
    public final TextView ᲇᛲᛲᛳ;
    public final TextView ᲇᛸᛵᛶ;
    public final ImageView ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛶᛱᛳᲇ)) {
            return false;
        }
        ᛶᛱᛳᲇ r3 = (ᛶᛱᛳᲇ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ.equals(r3.ᛸᛲᛵᲁ) && this.ᲇᛸᛵᛶ.equals(r3.ᲇᛸᛵᛶ);
    }

    public final int hashCode() {
        return this.ᲇᛸᛵᛶ.hashCode() + ((this.ᛸᛲᛵᲁ.hashCode() + ((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CardViews(card=" + this.ᛶᛴᛵᲁ + ", preview=" + this.ᲈᛵᲇᛶ + ", placeholder=" + this.ᲇᛲᛲᛳ + ", status=" + this.ᛸᛲᛵᲁ + ", restoreButton=" + this.ᲇᛸᛵᛶ + ')';
    }

    public ᛶᛱᛳᲇ(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.ᛶᛴᛵᲁ = linearLayout;
        this.ᲈᛵᲇᛶ = imageView;
        this.ᲇᛲᛲᛳ = textView;
        this.ᛸᛲᛵᲁ = textView2;
        this.ᲇᛸᛵᛶ = textView3;
    }
}

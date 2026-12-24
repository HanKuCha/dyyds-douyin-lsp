package yyds;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛵᛲᛱ {
    public final TextView ᛴᛱᛲᛵ;
    public final LinearLayout ᛶᛴᛵᲁ;
    public final TextView ᛸᛲᛵᲁ;
    public final TextView ᲇᛲᛲᛳ;
    public final TextView ᲇᛸᛵᛶ;
    public final ImageView ᲈᛵᲇᛶ;

    public ᛶᛵᛲᛱ(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369221703307264L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369243178143744L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369277537882112L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369329077489664L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369359142260736L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369389207031808L);
        this.ᛶᛴᛵᲁ = linearLayout;
        this.ᲈᛵᲇᛶ = imageView;
        this.ᲇᛲᛲᛳ = textView;
        this.ᛸᛲᛵᲁ = textView2;
        this.ᲇᛸᛵᛶ = textView3;
        this.ᛴᛱᛲᛵ = textView4;
    }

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
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369625430233088L) + this.ᛶᛴᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369698444677120L) + this.ᲈᛵᲇᛶ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369745689317376L) + this.ᲇᛲᛲᛳ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369810113826816L) + this.ᛸᛲᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369853063499776L) + this.ᲇᛸᛵᛶ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-369896013172736L) + this.ᛴᛱᛲᛵ + ')';
    }
}

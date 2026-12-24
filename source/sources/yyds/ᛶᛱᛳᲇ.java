package yyds;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛱᛳᲇ {
    public final LinearLayout ᛶᛴᛵᲁ;
    public final TextView ᛸᛲᛵᲁ;
    public final TextView ᲇᛲᛲᛳ;
    public final TextView ᲇᛸᛵᛶ;
    public final ImageView ᲈᛵᲇᛶ;

    public ᛶᛱᛳᲇ(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-95434718056448L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-95456192892928L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-95490552631296L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-95542092238848L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-95572157009920L);
        this.ᛶᛴᛵᲁ = linearLayout;
        this.ᲈᛵᲇᛶ = imageView;
        this.ᲇᛲᛲᛳ = textView;
        this.ᛸᛲᛵᲁ = textView2;
        this.ᲇᛸᛵᛶ = textView3;
    }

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
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-95829855047680L) + this.ᛶᛴᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-95898574524416L) + this.ᲈᛵᲇᛶ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-95945819164672L) + this.ᲇᛲᛲᛳ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-96010243674112L) + this.ᛸᛲᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-96053193347072L) + this.ᲇᛸᛵᛶ + ')';
    }
}

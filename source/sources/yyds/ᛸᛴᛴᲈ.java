package yyds;

import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᛴᛴᲈ {
    public final LinearLayout ᛶᛴᛵᲁ;
    public final ᛷᲀᛶᲇ ᲇᛲᛲᛳ;
    public final TextView ᲈᛵᲇᛶ;

    public ᛸᛴᛴᲈ(LinearLayout linearLayout, TextView textView, ᛷᲀᛶᲇ r5) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1404785563013120L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1404807037849600L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1404828512686080L);
        this.ᛶᛴᛵᲁ = linearLayout;
        this.ᲈᛵᲇᛶ = textView;
        this.ᲇᛲᛲᛳ = r5;
    }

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
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1404923001966592L) + this.ᛶᛴᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1405004606345216L) + this.ᲈᛵᲇᛶ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1405038966083584L) + this.ᲇᛲᛲᛳ + ')';
    }
}

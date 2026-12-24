package yyds;

import android.widget.LinearLayout;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᲇᛶᛸ {
    public final LinearLayout ᛶᛴᛵᲁ;
    public final LinkedHashMap ᲈᛵᲇᛶ;

    public ᛴᲇᛶᛸ(LinearLayout linearLayout, LinkedHashMap linkedHashMap) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-103109824614400L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-103131299450880L);
        this.ᛶᛴᛵᲁ = linearLayout;
        this.ᲈᛵᲇᛶ = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛴᲇᛶᛸ)) {
            return false;
        }
        ᛴᲇᛶᛸ r3 = (ᛴᲇᛶᛸ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-103212903829504L) + this.ᛶᛴᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-103277328338944L) + this.ᲈᛵᲇᛶ + ')';
    }
}

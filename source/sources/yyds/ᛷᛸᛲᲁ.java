package yyds;

import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᛸᛲᲁ {
    public final ᛶᲁᛷᲇ ᛶᛴᛵᲁ;
    public final ArrayList ᲇᛲᛲᛳ;
    public final ViewGroup ᲈᛵᲇᛶ;

    public ᛷᛸᛲᲁ(ᛶᲁᛷᲇ r3, ViewGroup viewGroup, ArrayList arrayList) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-90156203249664L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-90186268020736L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-90207742857216L);
        this.ᛶᛴᛵᲁ = r3;
        this.ᲈᛵᲇᛶ = viewGroup;
        this.ᲇᛲᛲᛳ = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᛸᛲᲁ)) {
            return false;
        }
        ᛷᛸᛲᲁ r3 = (ᛷᛸᛲᲁ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ.equals(r3.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        return this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-90302232137728L) + this.ᛶᛴᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-90388131483648L) + this.ᲈᛵᲇᛶ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-90422491222016L) + this.ᲇᛲᛲᛳ + ')';
    }
}

package yyds;

import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᛲᲁ {
    public final ᛶᲁᛷᲇ ᛶᛴᛵᲁ;
    public final ArrayList ᲇᛲᛲᛳ;
    public final ViewGroup ᲈᛵᲇᛶ;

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
        return "SearchGroup(config=" + this.ᛶᛴᛵᲁ + ", card=" + this.ᲈᛵᲇᛶ + ", rows=" + this.ᲇᛲᛲᛳ + ')';
    }

    public ᛷᛸᛲᲁ(ᛶᲁᛷᲇ r3, ViewGroup viewGroup, ArrayList arrayList) {
        this.ᛶᛴᛵᲁ = r3;
        this.ᲈᛵᲇᛶ = viewGroup;
        this.ᲇᛲᛲᛳ = arrayList;
    }
}

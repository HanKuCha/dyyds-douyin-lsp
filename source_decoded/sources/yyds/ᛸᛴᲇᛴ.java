package yyds;

import android.util.SparseArray;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᲇᛴ {
    public SparseArray ᛶᛴᛵᲁ;
    public Set ᲇᛲᛲᛳ;
    public int ᲈᛵᲇᛶ;

    public final ᛲᲈᛱᛶ ᛶᛴᛵᲁ(int i) {
        SparseArray sparseArray = this.ᛶᛴᛵᲁ;
        ᛲᲈᛱᛶ r0 = (ᛲᲈᛱᛶ) sparseArray.get(i);
        if (r0 != null) {
            return r0;
        }
        ᛲᲈᛱᛶ r1 = new ᛲᲈᛱᛶ();
        sparseArray.put(i, r1);
        return r1;
    }
}

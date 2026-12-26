package yyds;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲇᲀᛵ {
    public final SparseArray ᛶᛴᛵᲁ;
    public ᛵᛸᲇᲇ ᲈᛵᲇᛶ;

    public ᲁᲇᲀᛵ(int i) {
        this.ᛶᛴᛵᲁ = new SparseArray(i);
    }

    public final void ᛶᛴᛵᲁ(ᛵᛸᲇᲇ r4, int i, int i2) {
        int i3 = r4.ᛶᛴᛵᲁ(i);
        SparseArray sparseArray = this.ᛶᛴᛵᲁ;
        ᲁᲇᲀᛵ r0 = (ᲁᲇᲀᛵ) sparseArray.get(i3);
        if (r0 == null) {
            r0 = new ᲁᲇᲀᛵ(1);
            sparseArray.put(r4.ᛶᛴᛵᲁ(i), r0);
        }
        if (i2 > i) {
            r0.ᛶᛴᛵᲁ(r4, i + 1, i2);
        } else {
            r0.ᲈᛵᲇᛶ = r4;
        }
    }
}

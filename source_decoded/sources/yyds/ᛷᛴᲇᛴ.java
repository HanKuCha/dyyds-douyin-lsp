package yyds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛴᲇᛴ {
    public final ᛸᲀᲈᛷ ᛶᛴᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final List ᲈᛵᲇᛶ;

    public ᛷᛴᲇᛴ(Class cls, Class cls2, Class cls3, List list, ᛸᲀᲈᛷ r5) {
        this.ᛶᛴᛵᲁ = r5;
        if (list.isEmpty()) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Must not be empty.");
            throw null;
        }
        this.ᲈᛵᲇᛶ = list;
        this.ᲇᛲᛲᛳ = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.ᲈᛵᲇᛶ.toArray()) + '}';
    }

    public final ᛳᛶᛴᲁ ᛶᛴᛵᲁ(int i, int i2, ᛳᲇᲈᛲ r16, ᛷᛵᛳᲀ r17, ᛲᛷᛴᛶ r18) {
        ᛸᲀᲈᛷ r1 = this.ᛶᛴᛵᲁ;
        List list = (List) r1.ᛶᛴᛵᲁ();
        try {
            List list2 = this.ᲈᛵᲇᛶ;
            int size = list2.size();
            ᛳᛶᛴᲁ r5 = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    r5 = ((ᛴᛲᛷ) list2.get(i3)).ᛶᛴᛵᲁ(i, i2, r16, r17, r18);
                } catch (ᛳᲈᲇᛶ e) {
                    list.add(e);
                }
                if (r5 != null) {
                    break;
                }
            }
            if (r5 == null) {
                throw new ᛳᲈᲇᛶ(this.ᲇᛲᛲᛳ, new ArrayList(list));
            }
            r1.ᲇᛵᲀᛷ(list);
            return r5;
        } catch (Throwable th) {
            r1.ᲇᛵᲀᛷ(list);
            throw th;
        }
    }
}

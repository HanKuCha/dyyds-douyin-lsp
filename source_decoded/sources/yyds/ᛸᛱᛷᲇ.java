package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛱᛷᲇ implements Runnable {
    public final byte ᛲᛲᛸᲈ;
    public final ArrayList ᛴᛱᛲᛵ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛸᛱᛷᲇ(List list, int i, Throwable th) {
        ᛶᛱᛱᛸ.ᲇᛸᛵᛶ(list, "initCallbacks cannot be null");
        this.ᛴᛱᛲᛵ = new ArrayList(list);
        this.ᛲᛲᛸᲈ = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.ᛴᛱᛲᛵ;
        int size = arrayList.size();
        int i = 0;
        if (this.ᛲᛲᛸᲈ != 1) {
            while (i < size) {
                ((ᛱᛴᛵᛷ) arrayList.get(i)).ᛶᛴᛵᲁ();
                i++;
            }
        } else {
            while (i < size) {
                ((ᛱᛴᛵᛷ) arrayList.get(i)).ᲈᛵᲇᛶ();
                i++;
            }
        }
    }
}

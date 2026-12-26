package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᲁᛴᲁ {
    public final ᛲᛳ ᛶᛴᛵᲁ = new ᛲᛳ();

    public final void ᛶᛴᛵᲁ() {
        ᛲᛳ r0 = this.ᛶᛴᛵᲁ;
        if (!r0.ᛸᛲᛵᲁ) {
            r0.ᛸᛲᛵᲁ = true;
            synchronized (r0.ᛶᛴᛵᲁ) {
                Iterator it = r0.ᲈᛵᲇᛶ.values().iterator();
                while (it.hasNext()) {
                    ᛲᛳ.ᛶᛴᛵᲁ((AutoCloseable) it.next());
                }
                Iterator it2 = r0.ᲇᛲᛲᛳ.iterator();
                while (it2.hasNext()) {
                    ᛲᛳ.ᛶᛴᛵᲁ((AutoCloseable) it2.next());
                }
                r0.ᲇᛲᛲᛳ.clear();
            }
        }
        ᲈᛵᲇᛶ();
    }

    public void ᲈᛵᲇᛶ() {
    }
}

package yyds;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᛲᛴ implements ᲁᛸᛴᲀ {
    public final ᛶᛲᛲᛶ ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛵᛵᛱᲈ ᲈᛵᲇᛶ;

    public ᛱᲈᛲᛴ(ᛵᛵᛱᲈ r1, ᛶᛲᛲᛶ r2) {
        this.ᲈᛵᲇᛶ = r1;
        this.ᛶᛴᛵᲁ = r2;
    }

    @Override // yyds.ᲁᛸᛴᲀ
    public final void ᛶᛴᛵᲁ(boolean z) {
        if (z) {
            synchronized (this.ᲈᛵᲇᛶ) {
                ᛶᛲᛲᛶ r3 = this.ᛶᛴᛵᲁ;
                for (ᛸᛴᲁ r1 : ᲀᛵᛴᛶ.ᲁᛵᲀᛵ((Set) r3.ᲁᲈᲁᛶ)) {
                    if (!r1.ᲁᲈᲁᛶ() && !r1.ᲇᛲᛲᛳ()) {
                        r1.clear();
                        if (r3.ᛲᛲᛸᲈ) {
                            ((HashSet) r3.ᛸᛳᛱᛷ).add(r1);
                        } else {
                            r1.ᛴᛱᛲᛵ();
                        }
                    }
                }
            }
        }
    }
}

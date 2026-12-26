package yyds;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛵᛵᛱ extends WeakReference {
    public final ᲈᛲᲀ ᛶᛴᛵᲁ;
    public ᛳᛶᛴᲁ ᲇᛲᛲᛳ;
    public final boolean ᲈᛵᲇᛶ;

    public ᛵᛵᛵᛱ(ᲈᛲᲀ r1, ᛴᛸᛴᛴ r2, ReferenceQueue referenceQueue) {
        super(r2, referenceQueue);
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r1, "Argument must not be null");
        this.ᛶᛴᛵᲁ = r1;
        boolean z = r2.ᛴᛱᛲᛵ;
        this.ᲇᛲᛲᛳ = null;
        this.ᲈᛵᲇᛶ = z;
    }
}

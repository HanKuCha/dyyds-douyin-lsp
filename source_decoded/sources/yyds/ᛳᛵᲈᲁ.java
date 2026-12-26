package yyds;

import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛵᲈᲁ implements Choreographer.FrameCallback {
    public final /* synthetic */ ᲀᛸᲁᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᛴᛲᛵ ᛴᛱᛲᛵ;

    public ᛳᛵᲈᲁ(ᛶᛴᛲᛵ r1, ᛵᛸᛶᲁ r2, ᲀᛸᲁᛱ r3) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r3;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object obj;
        try {
            obj = this.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(Long.valueOf(j));
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        this.ᛴᛱᛲᛵ.ᛷᲈᛸᲀ(obj);
    }
}

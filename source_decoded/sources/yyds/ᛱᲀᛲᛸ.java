package yyds;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲀᛲᛸ implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ ᲁᛶᛸ ᛴᛱᛲᛵ;

    public ᛱᲀᛲᛸ(ᲁᛶᛸ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ.removeCallbacks(this);
        this.ᛴᛱᛲᛵ.ᛶᲈᛸ();
        ᲁᛶᛸ r4 = this.ᛴᛱᛲᛵ;
        synchronized (r4.ᛸᛳᛱᛷ) {
            if (r4.ᲁᛱᲇᛳ) {
                r4.ᲁᛱᲇᛳ = false;
                ArrayList arrayList = r4.ᛷᲈᛸᲀ;
                r4.ᛷᲈᛸᲀ = r4.ᲁᲈᛳᛸ;
                r4.ᲁᲈᛳᛸ = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.ᛴᛱᛲᛵ.ᛶᲈᛸ();
        ᲁᛶᛸ r0 = this.ᛴᛱᛲᛵ;
        synchronized (r0.ᛸᛳᛱᛷ) {
            if (r0.ᛷᲈᛸᲀ.isEmpty()) {
                r0.ᛲᛲᛸᲈ.removeFrameCallback(this);
                r0.ᲁᛱᲇᛳ = false;
            }
        }
    }
}

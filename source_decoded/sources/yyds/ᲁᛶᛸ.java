package yyds;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛶᛸ extends ᛴᛶᛲᛳ {
    public static final ᛷᲀᛲᛶ ᛵᛷᛶ = new ᛷᲀᛲᛶ(ᲈᲇᛷᛱ.ᲇᲈᛱᛵ);
    public static final ᛴᲇᛱ ᛸᛳᛶᲁ = new ᛴᲇᛱ((byte) 0);
    public final Choreographer ᛲᛲᛸᲈ;
    public boolean ᛶᛲᲁᲀ;
    public boolean ᲁᛱᲇᛳ;
    public final Handler ᲁᲈᲁᛶ;
    public final ᛵᛸᛶᲁ ᲇᲈᛱᛵ;
    public final Object ᛸᛳᛱᛷ = new Object();
    public final ᛴᛳᛸᛶ ᲀᛵᛵᲁ = new ᛴᛳᛸᛶ();
    public ArrayList ᛷᲈᛸᲀ = new ArrayList();
    public ArrayList ᲁᲈᛳᛸ = new ArrayList();
    public final ᛱᲀᛲᛸ ᛲᛴᲁᛷ = new ᛱᲀᛲᛸ(this);

    public ᲁᛶᛸ(Choreographer choreographer, Handler handler) {
        this.ᛲᛲᛸᲈ = choreographer;
        this.ᲁᲈᲁᛶ = handler;
        this.ᲇᲈᛱᛵ = new ᛵᛸᛶᲁ(choreographer, this);
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final void ᛱᛸᛷᛸ(ᲁᲇᛷᛱ r3, Runnable runnable) {
        synchronized (this.ᛸᛳᛱᛷ) {
            this.ᲀᛵᛵᲁ.addLast(runnable);
            if (!this.ᛶᛲᲁᲀ) {
                this.ᛶᛲᲁᲀ = true;
                this.ᲁᲈᲁᛶ.post(this.ᛲᛴᲁᛷ);
                if (!this.ᲁᛱᲇᛳ) {
                    this.ᲁᛱᲇᛳ = true;
                    this.ᛲᛲᛸᲈ.postFrameCallback(this.ᛲᛴᲁᛷ);
                }
            }
        }
    }

    public final void ᛶᲈᛸ() {
        Runnable runnable;
        boolean z;
        do {
            synchronized (this.ᛸᛳᛱᛷ) {
                ᛴᛳᛸᛶ r1 = this.ᲀᛵᛵᲁ;
                runnable = (Runnable) (r1.isEmpty() ? null : r1.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (this.ᛸᛳᛱᛷ) {
                    ᛴᛳᛸᛶ r2 = this.ᲀᛵᛵᲁ;
                    runnable = (Runnable) (r2.isEmpty() ? null : r2.removeFirst());
                }
            }
            synchronized (this.ᛸᛳᛱᛷ) {
                if (this.ᲀᛵᛵᲁ.isEmpty()) {
                    z = false;
                    this.ᛶᛲᲁᲀ = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }
}

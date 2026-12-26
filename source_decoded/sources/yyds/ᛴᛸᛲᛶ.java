package yyds;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛸᛲᛶ implements Executor {
    public final ArrayDeque ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final Object ᛸᛳᛱᛷ;
    public final Executor ᲀᛵᛵᲁ;
    public Runnable ᲁᲈᲁᛶ;

    public ᛴᛸᛲᛶ(Executor executor) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᲀᛵᛵᲁ = executor;
        this.ᛲᛲᛸᲈ = new ArrayDeque();
        this.ᛸᛳᛱᛷ = new Object();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                synchronized (this.ᛸᛳᛱᛷ) {
                    this.ᛲᛲᛸᲈ.add(new ᲈᲈᲁᲀ(this, runnable, (byte) 1));
                    if (this.ᲁᲈᲁᛶ == null) {
                        ᛶᛴᛵᲁ();
                    }
                    break;
                }
                return;
            default:
                synchronized (this.ᛸᛳᛱᛷ) {
                    this.ᛲᛲᛸᲈ.offer(new ᲈᲈᲁᲀ(runnable, this, (byte) 21));
                    if (this.ᲁᲈᲁᛶ == null) {
                        ᛶᛴᛵᲁ();
                    }
                    break;
                }
                return;
        }
    }

    public final void ᛶᛴᛵᲁ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                synchronized (this.ᛸᛳᛱᛷ) {
                    Runnable runnable = (Runnable) this.ᛲᛲᛸᲈ.poll();
                    this.ᲁᲈᲁᛶ = runnable;
                    if (runnable != null) {
                        ((ᲇᛵᛲᛴ) this.ᲀᛵᛵᲁ).execute(runnable);
                    }
                    break;
                }
                return;
            default:
                synchronized (this.ᛸᛳᛱᛷ) {
                    Object objPoll = this.ᛲᛲᛸᲈ.poll();
                    Runnable runnable2 = (Runnable) objPoll;
                    this.ᲁᲈᲁᛶ = runnable2;
                    if (objPoll != null) {
                        this.ᲀᛵᛵᲁ.execute(runnable2);
                    }
                    break;
                }
                return;
        }
    }

    public ᛴᛸᛲᛶ(ᲇᛵᛲᛴ r2) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛸᛳᛱᛷ = new Object();
        this.ᛲᛲᛸᲈ = new ArrayDeque();
        this.ᲀᛵᛵᲁ = r2;
    }
}

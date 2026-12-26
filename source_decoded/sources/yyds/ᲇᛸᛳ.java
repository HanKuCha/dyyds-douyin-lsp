package yyds;

import android.view.Choreographer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᛸᛳ implements Executor {
    public final /* synthetic */ Choreographer ᛴᛱᛲᛵ;

    public /* synthetic */ ᲇᛸᛳ(Choreographer choreographer) {
        this.ᛴᛱᛲᛵ = choreographer;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.ᛴᛱᛲᛵ.postFrameCallback(new ᛴᲇᛶᲀ(runnable));
    }
}

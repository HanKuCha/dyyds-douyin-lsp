package yyds;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛶᛱᛶ implements ᲇᛵᛵ {
    public final ᲈᛵᛱᛷ ᛲᛲᛸᲈ;
    public final Context ᛴᛱᛲᛵ;
    public ThreadPoolExecutor ᛷᲈᛸᲀ;
    public Handler ᛸᛳᛱᛷ;
    public ThreadPoolExecutor ᲀᛵᛵᲁ;
    public ᛲᛸᛸᛲ ᲁᲈᛳᛸ;
    public final Object ᲁᲈᲁᛶ = new Object();

    public ᛶᛶᛱᛶ(Context context, ᲈᛵᛱᛷ r3) {
        ᛶᛱᛱᛸ.ᲇᛸᛵᛶ(context, "Context cannot be null");
        this.ᛴᛱᛲᛵ = context.getApplicationContext();
        this.ᛲᛲᛸᲈ = r3;
    }

    public final void ᛶᛴᛵᲁ() {
        synchronized (this.ᲁᲈᲁᛶ) {
            this.ᲁᲈᛳᛸ = null;
            Handler handler = this.ᛸᛳᛱᛷ;
            if (handler != null) {
                handler.removeCallbacks(null);
            }
            this.ᛸᛳᛱᛷ = null;
            ThreadPoolExecutor threadPoolExecutor = this.ᛷᲈᛸᲀ;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdown();
            }
            this.ᲀᛵᛵᲁ = null;
            this.ᛷᲈᛸᲀ = null;
        }
    }

    public final ᛳᛳᛶ ᲇᛲᛲᛳ() {
        try {
            ᛷᛲᲈᛲ r3 = ᛳᲁᛴ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, List.of(this.ᛲᛲᛸᲈ));
            boolean z = r3.ᛶᛴᛵᲁ;
            if (z) {
                throw new RuntimeException(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("fetchFonts failed (", z ? 1 : 0, ")"));
            }
            ᛳᛳᛶ[] r4 = (ᛳᛳᛶ[]) ((List) r3.ᲈᛵᲇᛶ).get(0);
            if (r4 == null || r4.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return r4[0];
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }

    @Override // yyds.ᲇᛵᛵ
    public final void ᲈᛵᲇᛶ(ᛲᛸᛸᛲ r10) {
        synchronized (this.ᲁᲈᲁᛶ) {
            this.ᲁᲈᛳᛸ = r10;
        }
        synchronized (this.ᲁᲈᲁᛶ) {
            if (this.ᲁᲈᛳᛸ == null) {
                return;
            }
            ThreadPoolExecutor threadPoolExecutor = this.ᲀᛵᛵᲁ;
            if (threadPoolExecutor == null) {
                ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ᛲᲇᛲᛱ("emojiCompat"));
                threadPoolExecutor2.allowCoreThreadTimeOut(true);
                this.ᛷᲈᛸᲀ = threadPoolExecutor2;
                this.ᲀᛵᛵᲁ = threadPoolExecutor2;
                threadPoolExecutor = threadPoolExecutor2;
            }
            threadPoolExecutor.execute(new ᲀᛱᛶ(this, (byte) 10));
        }
    }
}

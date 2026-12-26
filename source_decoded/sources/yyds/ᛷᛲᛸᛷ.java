package yyds;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᛸᛷ extends ᛲᛸᛸᛲ {
    public final /* synthetic */ ThreadPoolExecutor ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛲᛸᛸᛲ ᲁᲈᲁᛶ;

    public ᛷᛲᛸᛷ(ᛲᛸᛸᛲ r1, ThreadPoolExecutor threadPoolExecutor) {
        this.ᲁᲈᲁᛶ = r1;
        this.ᛸᛳᛱᛷ = threadPoolExecutor;
    }

    @Override // yyds.ᛲᛸᛸᛲ
    public final void ᛲᛴᲁᛷ(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.ᛸᛳᛱᛷ;
        try {
            this.ᲁᲈᲁᛶ.ᛲᛴᲁᛷ(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // yyds.ᛲᛸᛸᛲ
    public final void ᲇᲈᛱᛵ(ᛶᛴᛲᲀ r2) {
        ThreadPoolExecutor threadPoolExecutor = this.ᛸᛳᛱᛷ;
        try {
            this.ᲁᲈᲁᛶ.ᲇᲈᛱᛵ(r2);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}

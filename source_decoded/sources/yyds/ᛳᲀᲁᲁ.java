package yyds;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᲀᲁᲁ implements ThreadFactory {
    public final /* synthetic */ String ᛶᛴᛵᲁ;
    public final /* synthetic */ boolean ᲈᛵᲇᛶ;

    public /* synthetic */ ᛳᲀᲁᲁ(String str, boolean z) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.ᛶᛴᛵᲁ);
        thread.setDaemon(this.ᲈᛵᲇᛶ);
        return thread;
    }
}

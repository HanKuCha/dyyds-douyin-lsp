package yyds;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᛴᛵᛷ implements ThreadFactory {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Thread thread = new Thread(runnable, "video-preload");
                thread.setDaemon(true);
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable, "video-url");
                thread2.setDaemon(true);
                return thread2;
            case 2:
                Thread thread3 = new Thread(runnable, "BackgroundBlur");
                thread3.setDaemon(true);
                return thread3;
            default:
                Thread thread4 = new Thread(runnable, "profile-id-resolver");
                thread4.setDaemon(true);
                return thread4;
        }
    }
}

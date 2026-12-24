package yyds;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲇᛴᛵᛷ implements ThreadFactory {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public /* synthetic */ ᲇᛴᛵᛷ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Thread thread = new Thread(runnable, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1085119737106432L));
                thread.setDaemon(true);
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328485468999680L));
                thread2.setDaemon(true);
                return thread2;
            case 2:
                Thread thread3 = new Thread(runnable, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-901402511020032L));
                thread3.setDaemon(true);
                return thread3;
            default:
                Thread thread4 = new Thread(runnable, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-721649539747840L));
                thread4.setDaemon(true);
                return thread4;
        }
    }
}

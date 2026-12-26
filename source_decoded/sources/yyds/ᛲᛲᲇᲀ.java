package yyds;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛲᲇᲀ extends Thread {
    public final byte ᛴᛱᛲᛵ;

    public ᛲᛲᲇᲀ(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.ᛴᛱᛲᛵ = (byte) 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.ᛴᛱᛲᛵ);
        super.run();
    }
}

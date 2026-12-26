package yyds;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲁᛳᛳ extends Thread {
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;

    public /* synthetic */ ᲁᲁᛳᛳ(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            default:
                Process.setThreadPriority(9);
                super.run();
                return;
        }
        while (true) {
            try {
                ReentrantLock reentrantLock = ᛷᛸᛷᲈ.ᲀᛵᛵᲁ;
                reentrantLock.lock();
                try {
                    ᛷᛸᛷᲈ r0 = ᛶᛸᛵᛶ.ᲇᛸᛵᛶ();
                    if (r0 == ᛷᛸᛷᲈ.ᛸᛳᛱᛷ) {
                        ᛷᛸᛷᲈ.ᛸᛳᛱᛷ = null;
                        reentrantLock.unlock();
                        return;
                    } else {
                        reentrantLock.unlock();
                        if (r0 != null) {
                            r0.ᲀᛵᛵᲁ();
                        }
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
            }
        }
    }

    public /* synthetic */ ᲁᲁᛳᛳ(String str) {
        super(str);
    }
}

package yyds;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛷᛸᛷᲈ extends ᛳᲀᲁᛲ {
    public static final long ᛶᛲᲁᲀ;
    public static final Condition ᛷᲈᛸᲀ;
    public static ᛷᛸᛷᲈ ᛸᛳᛱᛷ;
    public static final ReentrantLock ᲀᛵᛵᲁ;
    public static final char ᲁᲈᛳᛸ;
    public static final ᛳᲇᲈᛲ ᲁᲈᲁᛶ;
    public long ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ = -1;
    public byte ᲇᛸᛵᛶ;

    static {
        ᛳᲇᲈᛲ r0 = new ᛳᲇᲈᛲ((byte) 9);
        r0.ᲇᛲᛲᛳ = new ᛷᛸᛷᲈ[8];
        ᲁᲈᲁᛶ = r0;
        ReentrantLock reentrantLock = new ReentrantLock();
        ᲀᛵᛵᲁ = reentrantLock;
        ᛷᲈᛸᲀ = reentrantLock.newCondition();
        ᲁᲈᛳᛸ = (char) 60000;
        ᛶᛲᲁᲀ = 60000000000L;
    }

    public final boolean ᛸᛳᛱᛷ() {
        ReentrantLock reentrantLock = ᲀᛵᛵᲁ;
        reentrantLock.lock();
        try {
            byte b = this.ᲇᛸᛵᛶ;
            boolean z = false;
            this.ᲇᛸᛵᛶ = (byte) 0;
            if (b == 1) {
                ᲁᲈᲁᛶ.ᲁᲈᛳᛸ(this);
            } else if (b == 2) {
                z = true;
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void ᲀᛵᛵᲁ() {
    }

    public final void ᲁᲈᲁᛶ() {
        long j = this.ᲇᛲᛲᛳ;
        boolean z = this.ᛶᛴᛵᲁ;
        if (j != 0 || z) {
            ReentrantLock reentrantLock = ᲀᛵᛵᲁ;
            reentrantLock.lock();
            try {
                if (this.ᲇᛸᛵᛶ != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.ᲇᛸᛵᛶ = (byte) 1;
                ᛶᛸᛵᛶ.ᲈᛴᛱᲇ(this);
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }
}

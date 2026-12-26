package yyds;

import java.io.InterruptedIOException;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᲈᲀ implements ᛶᲇᲇᛲ {
    public final ᲀᛷᛴᛴ ᛲᛲᛸᲈ = new ᲀᛷᛴᛴ();
    public final boolean ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛸᛱᲇᛵ ᛸᛳᛱᛷ;
    public boolean ᲁᲈᲁᛶ;

    public ᛴᛴᲈᲀ(ᛸᛱᲇᛵ r1, boolean z) {
        this.ᛸᛳᛱᛷ = r1;
        this.ᛴᛱᛲᛵ = z;
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ᛸᛱᲇᛵ r1 = this.ᛸᛳᛱᛷ;
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        synchronized (r1) {
            if (this.ᲁᲈᲁᛶ) {
                return;
            }
            boolean z = r1.ᛴᛱᛲᛵ() == 0;
            ᛸᛱᲇᛵ r2 = this.ᛸᛳᛱᛷ;
            if (!r2.ᲁᛱᲇᛳ.ᛴᛱᛲᛵ) {
                if (this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ > 0) {
                    while (this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ > 0) {
                        ᲈᛵᲇᛶ(true);
                    }
                } else if (z) {
                    r2.ᛲᛲᛸᲈ.ᲀᛵᛵᲁ(r2.ᛴᛱᛲᛵ, true, null, 0L);
                }
            }
            ᛸᛱᲇᛵ r3 = this.ᛸᛳᛱᛷ;
            synchronized (r3) {
                this.ᲁᲈᲁᛶ = true;
                r3.notifyAll();
            }
            this.ᛸᛳᛱᛷ.ᛲᛲᛸᲈ.ᲁᛵᛵᛶ.flush();
            this.ᛸᛳᛱᛷ.ᛶᛴᛵᲁ();
        }
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Flushable
    public final void flush() {
        ᛸᛱᲇᛵ r0 = this.ᛸᛳᛱᛷ;
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        synchronized (r0) {
            r0.ᲈᛵᲇᛶ();
        }
        while (this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ > 0) {
            ᲈᛵᲇᛶ(false);
            this.ᛸᛳᛱᛷ.ᛲᛲᛸᲈ.ᲁᛵᛵᛶ.flush();
        }
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final void ᛶᛲᲁᲀ(long j, ᲀᛷᛴᛴ r6) {
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        ᲀᛷᛴᛴ r0 = this.ᛲᛲᛸᲈ;
        r0.ᛶᛲᲁᲀ(j, r6);
        while (r0.ᛲᛲᛸᲈ >= 16384) {
            ᲈᛵᲇᛶ(false);
        }
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛸᛳᛱᛷ.ᲇᲈᛱᛵ;
    }

    public final void ᲈᛵᲇᛶ(boolean z) {
        long jMin;
        boolean z2;
        ᛸᛱᲇᛵ r1 = this.ᛸᛳᛱᛷ;
        synchronized (r1) {
            r1.ᲇᲈᛱᛵ.ᲁᲈᲁᛶ();
            while (r1.ᛸᛳᛱᛷ >= r1.ᲀᛵᛵᲁ && !this.ᛴᛱᛲᛵ && !this.ᲁᲈᲁᛶ && r1.ᛴᛱᛲᛵ() == 0) {
                try {
                    try {
                        r1.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    r1.ᲇᲈᛱᛵ.ᛷᲈᛸᲀ();
                    throw th;
                }
            }
            r1.ᲇᲈᛱᛵ.ᛷᲈᛸᲀ();
            r1.ᲈᛵᲇᛶ();
            jMin = Math.min(r1.ᲀᛵᛵᲁ - r1.ᛸᛳᛱᛷ, this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ);
            r1.ᛸᛳᛱᛷ += jMin;
            z2 = z && jMin == this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ;
        }
        this.ᛸᛳᛱᛷ.ᲇᲈᛱᛵ.ᲁᲈᲁᛶ();
        try {
            ᛸᛱᲇᛵ r13 = this.ᛸᛳᛱᛷ;
            r13.ᛲᛲᛸᲈ.ᲀᛵᛵᲁ(r13.ᛴᛱᛲᛵ, z2, this.ᛲᛲᛸᲈ, jMin);
        } finally {
            this.ᛸᛳᛱᛷ.ᲇᲈᛱᛵ.ᛷᲈᛸᲀ();
        }
    }
}

package yyds;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛲᛴᛲ implements ᛳᛵᛳᲁ {
    public boolean ᛲᛲᛸᲈ;
    public final long ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛸᛱᲇᛵ ᛷᲈᛸᲀ;
    public boolean ᲀᛵᛵᲁ;
    public final ᲀᛷᛴᛴ ᲁᲈᲁᛶ = new ᲀᛷᛴᛴ();
    public final ᲀᛷᛴᛴ ᛸᛳᛱᛷ = new ᲀᛷᛴᛴ();

    public ᲇᛲᛴᛲ(ᛸᛱᲇᛵ r1, long j, boolean z) {
        this.ᛷᲈᛸᲀ = r1;
        this.ᛴᛱᛲᛵ = j;
        this.ᛲᛲᛸᲈ = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        ᛸᛱᲇᛵ r0 = this.ᛷᲈᛸᲀ;
        synchronized (r0) {
            this.ᲀᛵᛵᲁ = true;
            ᲀᛷᛴᛴ r1 = this.ᛸᛳᛱᛷ;
            j = r1.ᛲᛲᛸᲈ;
            r1.ᛸᛴᲈᛳ(j);
            r0.notifyAll();
        }
        if (j > 0) {
            ᛸᛱᲇᛵ r2 = this.ᛷᲈᛸᲀ;
            TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
            r2.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ(j);
        }
        this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛷᲈᛸᲀ.ᛲᛴᲁᛷ;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ac A[Catch: all -> 0x00d7, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x0012, B:12:0x001b, B:41:0x00ac, B:55:0x00d1, B:56:0x00d6, B:13:0x0020, B:15:0x0026, B:17:0x002a, B:19:0x002e, B:21:0x0039, B:23:0x003d, B:25:0x0047, B:27:0x0064, B:29:0x0075, B:32:0x008c, B:35:0x0094, B:37:0x009a, B:38:0x00a6, B:51:0x00c6, B:52:0x00cd), top: B:60:0x0005, inners: #2 }] */
    @Override // yyds.ᛳᛵᛳᲁ
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r24) throws Throwable {
        boolean z;
        Throwable th;
        long j2;
        long j3;
        do {
            ᛸᛱᲇᛵ r1 = this.ᛷᲈᛸᲀ;
            synchronized (r1) {
                r1.ᛲᛲᛸᲈ.getClass();
                ᛴᛴᲈᲀ r2 = r1.ᲁᛱᲇᛳ;
                z = true;
                boolean z2 = r2.ᲁᲈᲁᛶ || r2.ᛴᛱᛲᛵ;
                if (z2) {
                    r1.ᛲᛴᲁᛷ.ᲁᲈᲁᛶ();
                }
                try {
                    if (r1.ᛴᛱᛲᛵ() == 0 || this.ᛲᛲᛸᲈ) {
                        th = null;
                    } else {
                        th = r1.ᛸᛳᛶᲁ;
                        if (th == null) {
                            th = new ᛴᛴᛵᲀ(r1.ᛴᛱᛲᛵ());
                        }
                    }
                    if (this.ᲀᛵᛵᲁ) {
                        throw new IOException("stream closed");
                    }
                    ᲀᛷᛴᛴ r6 = this.ᛸᛳᛱᛷ;
                    long j4 = r6.ᛲᛲᛸᲈ;
                    if (j4 > 0) {
                        j3 = r6.ᲈᛶᛱᛳ(Math.min(8192L, j4), r24);
                        ᛳᛸᛶᛲ.ᲈᛵᲇᛶ(r1.ᲁᲈᲁᛶ, j3, 0L, 2);
                        long j5 = r1.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ();
                        if (th == null) {
                            j2 = -1;
                            if (j5 >= r1.ᛲᛲᛸᲈ.ᛸᛴᲈᛳ.ᛶᛴᛵᲁ() / 2) {
                                r1.ᛲᛲᛸᲈ.ᛲᛴᲁᛷ(r1.ᛴᛱᛲᛵ, j5);
                                ᛳᛸᛶᛲ.ᲈᛵᲇᛶ(r1.ᲁᲈᲁᛶ, 0L, j5, 1);
                            }
                        } else {
                            j2 = -1;
                        }
                    } else {
                        j2 = -1;
                        if (this.ᛲᛲᛸᲈ || th != null) {
                            j3 = -1;
                        } else {
                            try {
                                r1.wait();
                                j3 = -1;
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        }
                        if (z2) {
                            r1.ᛲᛴᲁᛷ.ᛷᲈᛸᲀ();
                        }
                    }
                    z = false;
                    if (z2) {
                        r1.ᛲᛴᲁᛷ.ᛷᲈᛸᲀ();
                    }
                } catch (Throwable th2) {
                    if (z2) {
                        r1.ᛲᛴᲁᛷ.ᛷᲈᛸᲀ();
                    }
                    throw th2;
                }
            }
            this.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ.ᛵᲇᛴᲇ.getClass();
        } while (z);
        if (j3 != j2) {
            return j3;
        }
        if (th == null) {
            return j2;
        }
        throw th;
    }
}

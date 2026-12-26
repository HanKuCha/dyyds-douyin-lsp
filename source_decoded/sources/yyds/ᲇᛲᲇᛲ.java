package yyds;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛲᲇᛲ implements ᛶᲇᲇᛲ {
    public final ᛸᲁᲁᛵ ᛲᛲᛸᲈ;
    public final OutputStream ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛶᛴᛲᲀ ᲁᲈᲁᛶ;

    public ᲇᛲᲇᛲ(ᛶᛴᛲᲀ r2) {
        this.ᲁᲈᲁᛶ = r2;
        Socket socket = (Socket) r2.ᛲᛲᛸᲈ;
        this.ᛴᛱᛲᛵ = socket.getOutputStream();
        this.ᛲᛲᛸᲈ = new ᛸᲁᲁᛵ(socket);
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
        OutputStream outputStream = this.ᛴᛱᛲᛵ;
        ᛶᛴᛲᲀ r1 = this.ᲁᲈᲁᛶ;
        ᛸᲁᲁᛵ r5 = this.ᛲᛲᛸᲈ;
        r5.ᲁᲈᲁᛶ();
        try {
            try {
                AtomicInteger atomicInteger = (AtomicInteger) r1.ᲁᲈᲁᛶ;
                Socket socket = (Socket) r1.ᛲᛲᛸᲈ;
                while (true) {
                    int i2 = atomicInteger.get();
                    if ((i2 & 1) != 0) {
                        i = 0;
                        break;
                    }
                    int i3 = i2 | 1;
                    if (atomicInteger.compareAndSet(i2, i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i != 0) {
                    if (i == 3) {
                        socket.close();
                    } else if (!socket.isClosed() && !socket.isOutputShutdown()) {
                        outputStream.flush();
                        try {
                            socket.shutdownOutput();
                        } catch (UnsupportedOperationException unused) {
                            outputStream.close();
                        }
                    }
                    if (r5.ᛸᛳᛱᛷ()) {
                        throw r5.ᛷᲈᛸᲀ(null);
                    }
                    return;
                }
                r5.ᛸᛳᛱᛷ();
            } catch (IOException e) {
                if (!r5.ᛸᛳᛱᛷ()) {
                    throw e;
                }
                throw r5.ᛷᲈᛸᲀ(e);
            }
        } catch (Throwable th) {
            r5.ᛸᛳᛱᛷ();
            throw th;
        }
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Flushable
    public final void flush() throws IOException {
        ᛸᲁᲁᛵ r0 = this.ᛲᛲᛸᲈ;
        r0.ᲁᲈᲁᛶ();
        try {
            try {
                this.ᛴᛱᛲᛵ.flush();
                if (r0.ᛸᛳᛱᛷ()) {
                    throw r0.ᛷᲈᛸᲀ(null);
                }
            } catch (IOException e) {
                if (!r0.ᛸᛳᛱᛷ()) {
                    throw e;
                }
                throw r0.ᛷᲈᛸᲀ(e);
            }
        } catch (Throwable th) {
            r0.ᛸᛳᛱᛷ();
            throw th;
        }
    }

    public final String toString() {
        return "sink(" + ((Socket) this.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ) + ')';
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final void ᛶᛲᲁᲀ(long j, ᲀᛷᛴᛴ r9) throws IOException {
        ᲁᛲᲇᛳ.ᛸᛲᛵᲁ(r9.ᛲᛲᛸᲈ, 0L, j);
        while (j > 0) {
            ᛸᲁᲁᛵ r1 = this.ᛲᛲᛸᲈ;
            r1.ᛴᛱᛲᛵ();
            ᛶᛳᲁ r0 = r9.ᛴᛱᛲᛵ;
            int iMin = (int) Math.min(j, r0.ᲇᛲᛲᛳ - r0.ᲈᛵᲇᛶ);
            r1.ᲁᲈᲁᛶ();
            try {
                try {
                    this.ᛴᛱᛲᛵ.write(r0.ᛶᛴᛵᲁ, r0.ᲈᛵᲇᛶ, iMin);
                    if (r1.ᛸᛳᛱᛷ()) {
                        throw r1.ᛷᲈᛸᲀ(null);
                    }
                    int i = r0.ᲈᛵᲇᛶ + iMin;
                    r0.ᲈᛵᲇᛶ = i;
                    long j2 = iMin;
                    j -= j2;
                    r9.ᛲᛲᛸᲈ -= j2;
                    if (i == r0.ᲇᛲᛲᛳ) {
                        r9.ᛴᛱᛲᛵ = r0.ᛶᛴᛵᲁ();
                        ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r0);
                    }
                } catch (IOException e) {
                    if (!r1.ᛸᛳᛱᛷ()) {
                        throw e;
                    }
                    throw r1.ᛷᲈᛸᲀ(e);
                }
            } catch (Throwable th) {
                r1.ᛸᛳᛱᛷ();
                throw th;
            }
        }
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }
}

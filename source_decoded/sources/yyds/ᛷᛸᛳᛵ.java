package yyds;

import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᛳᛵ implements ᛳᛵᛳᲁ {
    public final ᛸᲁᲁᛵ ᛲᛲᛸᲈ;
    public final InputStream ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛶᛴᛲᲀ ᲁᲈᲁᛶ;

    public ᛷᛸᛳᛵ(ᛶᛴᛲᲀ r2) {
        this.ᲁᲈᲁᛶ = r2;
        Socket socket = (Socket) r2.ᛲᛲᛸᲈ;
        this.ᛴᛱᛲᛵ = socket.getInputStream();
        this.ᛲᛲᛸᲈ = new ᛸᲁᲁᛵ(socket);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
        ᛶᛴᛲᲀ r0 = this.ᲁᲈᲁᛶ;
        ᛸᲁᲁᛵ r1 = this.ᛲᛲᛸᲈ;
        r1.ᲁᲈᲁᛶ();
        try {
            try {
                AtomicInteger atomicInteger = (AtomicInteger) r0.ᲁᲈᲁᛶ;
                Socket socket = (Socket) r0.ᛲᛲᛸᲈ;
                while (true) {
                    int i2 = atomicInteger.get();
                    if ((i2 & 2) != 0) {
                        i = 0;
                        break;
                    }
                    int i3 = i2 | 2;
                    if (atomicInteger.compareAndSet(i2, i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i != 0) {
                    if (i == 3) {
                        socket.close();
                    } else if (!socket.isClosed() && !socket.isInputShutdown()) {
                        try {
                            socket.shutdownInput();
                        } catch (UnsupportedOperationException unused) {
                            this.ᛴᛱᛲᛵ.close();
                        }
                    }
                    if (r1.ᛸᛳᛱᛷ()) {
                        throw r1.ᛷᲈᛸᲀ(null);
                    }
                    return;
                }
                r1.ᛸᛳᛱᛷ();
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

    public final String toString() {
        return "source(" + ((Socket) this.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ) + ')';
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r7) throws IOException {
        ᛸᲁᲁᛵ r5 = this.ᛲᛲᛸᲈ;
        r5.ᛴᛱᛲᛵ();
        ᛶᛳᲁ r6 = r7.ᛳᲈᲁᛲ(1);
        int iMin = (int) Math.min(8192L, 8192 - r6.ᲇᛲᛲᛳ);
        try {
            r5.ᲁᲈᲁᛶ();
            try {
                try {
                    int i = this.ᛴᛱᛲᛵ.read(r6.ᛶᛴᛵᲁ, r6.ᲇᛲᛲᛳ, iMin);
                    if (r5.ᛸᛳᛱᛷ()) {
                        throw r5.ᛷᲈᛸᲀ(null);
                    }
                    if (i != -1) {
                        r6.ᲇᛲᛲᛳ += i;
                        long j2 = i;
                        r7.ᛲᛲᛸᲈ += j2;
                        return j2;
                    }
                    if (r6.ᲈᛵᲇᛶ != r6.ᲇᛲᛲᛳ) {
                        return -1L;
                    }
                    r7.ᛴᛱᛲᛵ = r6.ᛶᛴᛵᲁ();
                    ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r6);
                    return -1L;
                } catch (IOException e) {
                    if (r5.ᛸᛳᛱᛷ()) {
                        throw r5.ᛷᲈᛸᲀ(e);
                    }
                    throw e;
                }
            } catch (Throwable th) {
                r5.ᛸᛳᛱᛷ();
                throw th;
            }
        } catch (AssertionError e2) {
            if (ᛷᲇᛵᛴ.ᛶᛴᛵᲁ(e2)) {
                throw new IOException(e2);
            }
            throw e2;
        }
    }
}

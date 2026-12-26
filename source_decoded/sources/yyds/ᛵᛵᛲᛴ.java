package yyds;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛵᛲᛴ implements ᛷᛱᲀᛱ {
    public final ᲀᛷᛴᛴ ᛲᛲᛸᲈ = new ᲀᛷᛴᛴ();
    public final ᛶᲇᲇᛲ ᛴᛱᛲᛵ;
    public boolean ᲁᲈᲁᛶ;

    public ᛵᛵᛲᛴ(ᛶᲇᲇᛲ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        ᛶᲇᲇᛲ r0 = this.ᛴᛱᛲᛵ;
        if (this.ᲁᲈᲁᛶ) {
            return;
        }
        ᲀᛷᛴᛴ r1 = this.ᛲᛲᛸᲈ;
        long j = r1.ᛲᛲᛸᲈ;
        if (j > 0) {
            r0.ᛶᛲᲁᲀ(j, r1);
        }
        th = null;
        try {
            r0.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.ᲁᲈᲁᛶ = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Flushable
    public final void flush() {
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return;
        }
        ᲀᛷᛴᛴ r0 = this.ᛲᛲᛸᲈ;
        long j = r0.ᛲᛲᛸᲈ;
        ᛶᲇᲇᛲ r5 = this.ᛴᛱᛲᛵ;
        if (j > 0) {
            r5.ᛶᛲᲁᲀ(j, r0);
        }
        r5.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.ᲁᲈᲁᛶ;
    }

    public final String toString() {
        return "buffer(" + this.ᛴᛱᛲᛵ + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return 0;
        }
        int iWrite = this.ᛲᛲᛸᲈ.write(byteBuffer);
        ᲈᛵᲇᛶ();
        return iWrite;
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final void ᛶᛲᲁᲀ(long j, ᲀᛷᛴᛴ r4) {
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
        } else {
            this.ᛲᛲᛸᲈ.ᛶᛲᲁᲀ(j, r4);
            ᲈᛵᲇᛶ();
        }
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
    }

    public final ᛷᛱᲀᛱ ᛸᛲᛵᲁ(int i) {
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return null;
        }
        this.ᛲᛲᛸᲈ.ᲀᲈᛳᲁ(i);
        ᲈᛵᲇᛶ();
        return this;
    }

    public final ᛷᛱᲀᛱ ᲇᛲᛲᛳ(ᲈᲇᛱᲈ r2) {
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return null;
        }
        this.ᛲᛲᛸᲈ.ᛱᛸᛷᛸ(r2);
        ᲈᛵᲇᛶ();
        return this;
    }

    public final ᛷᛱᲀᛱ ᲇᛸᛵᛶ(int i) {
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return null;
        }
        this.ᛲᛲᛸᲈ.ᲁᛱᲀᲈ(i);
        ᲈᛵᲇᛶ();
        return this;
    }

    @Override // yyds.ᛷᛱᲀᛱ
    public final ᛷᛱᲀᛱ ᲈᛴᛱᲇ(String str) {
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return null;
        }
        this.ᛲᛲᛸᲈ.ᛷᲀᛴᛱ(str);
        ᲈᛵᲇᛶ();
        return this;
    }

    public final ᛷᛱᲀᛱ ᲈᛵᲇᛶ() {
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return null;
        }
        ᲀᛷᛴᛴ r0 = this.ᛲᛲᛸᲈ;
        long j = r0.ᛲᛲᛸᲈ;
        if (j == 0) {
            j = 0;
        } else {
            ᛶᛳᲁ r5 = r0.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ;
            int i = r5.ᲇᛲᛲᛳ;
            if (i < 8192 && r5.ᲇᛸᛵᛶ) {
                j -= (long) (i - r5.ᲈᛵᲇᛶ);
            }
        }
        if (j > 0) {
            this.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ(j, r0);
        }
        return this;
    }
}

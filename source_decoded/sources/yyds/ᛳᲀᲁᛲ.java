package yyds;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛳᲀᲁᛲ {
    public static final ᲈᛸᛵᛳ ᛸᛲᛵᲁ = new ᲈᛸᛵᛳ();
    public boolean ᛶᛴᛵᲁ;
    public long ᲇᛲᛲᛳ;
    public long ᲈᛵᲇᛶ;

    public ᛳᲀᲁᛲ ᛲᛲᛸᲈ(long j) {
        if (j >= 0) {
            this.ᲇᛲᛲᛳ = TimeUnit.MILLISECONDS.toNanos(j);
            return this;
        }
        ᛱᛶᲁᛸ.ᛴᛱᛲᛵ(j, "timeout < 0: ");
        return null;
    }

    public void ᛴᛱᛲᛵ() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        this.ᛶᛴᛵᲁ = false;
        return this;
    }

    public ᛳᲀᲁᛲ ᛸᛲᛵᲁ(long j) {
        this.ᛶᛴᛵᲁ = true;
        this.ᲈᛵᲇᛶ = j;
        return this;
    }

    public long ᲇᛲᛲᛳ() {
        if (this.ᛶᛴᛵᲁ) {
            return this.ᲈᛵᲇᛶ;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("No deadline");
        return 0L;
    }

    public boolean ᲇᛸᛵᛶ() {
        return this.ᛶᛴᛵᲁ;
    }

    public ᛳᲀᲁᛲ ᲈᛵᲇᛶ() {
        this.ᲇᛲᛲᛳ = 0L;
        return this;
    }
}

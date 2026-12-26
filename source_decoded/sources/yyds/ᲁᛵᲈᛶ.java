package yyds;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛵᲈᛶ implements Closeable {
    public static final ᲁᛸᛲᲀ ᲇᛵᲀᛷ;
    public final LinkedHashSet ᛱᛸᛷᛸ;
    public final LinkedHashMap ᛲᛲᛸᲈ = new LinkedHashMap();
    public final ᛵᛲᛳᛵ ᛲᛴᲁᛷ;
    public final ᛸᲀᲈᛷ ᛲᲀᛳᛶ;
    public long ᛳᲈᲁᛲ;
    public final ᛶᲁᲈᛴ ᛴᛱᛲᛵ;
    public long ᛵᛷᛶ;
    public final ᛴᛳᲇᛶ ᛵᲇᛴᲇ;
    public final ᛳᛸᛶᛲ ᛶᛱᛳᛸ;
    public final ᛵᛲᛳᛵ ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public long ᛸᛳᛶᲁ;
    public final ᲁᛸᛲᲀ ᛸᛴᲈᛳ;
    public int ᲀᛵᛵᲁ;
    public final ᛵᛲᛳᛵ ᲁᛱᲇᛳ;
    public final ᛵᛸᲁᛲ ᲁᛵᛵᛶ;
    public long ᲁᛵᲀᛵ;
    public final ᛲᲇᲀᛲ ᲁᲈᛳᛸ;
    public final String ᲁᲈᲁᛶ;
    public final ᲈᲁᲇᲀ ᲇᲀᛴᛸ;
    public final ᛱᲇᛵ ᲇᲈᛱᛵ;
    public long ᲇᲈᛷᲈ;
    public ᲁᛸᛲᲀ ᲈᛴᛱᲇ;
    public long ᲈᛶᛱᛳ;

    static {
        ᲁᛸᛲᲀ r0 = new ᲁᛸᛲᲀ();
        r0.ᲈᛵᲇᛶ(4, 65535);
        r0.ᲈᛵᲇᛶ(5, 16384);
        ᲇᛵᲀᛷ = r0;
    }

    public ᲁᛵᲈᛶ(ᛲᛷᛷᲈ r5) {
        this.ᛴᛱᛲᛵ = (ᛶᲁᲈᛴ) r5.ᲀᛵᛵᲁ;
        String str = (String) r5.ᛸᛳᛱᛷ;
        this.ᲁᲈᲁᛶ = str == null ? null : str;
        this.ᲀᛵᛵᲁ = 3;
        ᛲᲇᲀᛲ r0 = (ᛲᲇᲀᛲ) r5.ᛲᛲᛸᲈ;
        this.ᲁᲈᛳᛸ = r0;
        this.ᛶᛲᲁᲀ = r0.ᛸᛲᛵᲁ();
        this.ᲁᛱᲇᛳ = r0.ᛸᛲᛵᲁ();
        this.ᛲᛴᲁᛷ = r0.ᛸᛲᛵᲁ();
        this.ᲇᲈᛱᛵ = ᛱᲇᛵ.ᛲᛴᲁᛷ;
        this.ᛵᲇᛴᲇ = (ᛴᛳᲇᛶ) r5.ᛷᲈᛸᲀ;
        ᲁᛸᛲᲀ r1 = new ᲁᛸᛲᲀ();
        r1.ᲈᛵᲇᛶ(4, 16777216);
        this.ᛸᛴᲈᛳ = r1;
        ᲁᛸᛲᲀ r2 = ᲇᛵᲀᛷ;
        this.ᲈᛴᛱᲇ = r2;
        this.ᛶᛱᛳᛸ = new ᛳᛸᛶᛲ(0);
        this.ᛳᲈᲁᛲ = r2.ᛶᛴᛵᲁ();
        ᛸᲀᲈᛷ r6 = (ᛸᲀᲈᛷ) r5.ᲁᲈᲁᛶ;
        ᛸᲀᲈᛷ r3 = r6 != null ? r6 : null;
        this.ᛲᲀᛳᛶ = r3;
        this.ᲁᛵᛵᛶ = new ᛵᛸᲁᛲ((ᛵᛵᛲᛴ) r3.ᛸᛳᛱᛷ);
        this.ᲇᲀᛴᛸ = new ᲈᲁᲇᲀ(this, new ᛶᛲᲀᲇ((ᲁᛴᛸᛳ) r3.ᛲᛲᛸᲈ));
        this.ᛱᛸᛷᛸ = new LinkedHashSet();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ᲈᛵᲇᛶ(1, 9, null);
    }

    public final void ᛲᛴᲁᛷ(final int i, final long j) {
        ᛵᛲᛳᛵ.ᲈᛵᲇᛶ(this.ᛶᛲᲁᲀ, this.ᲁᲈᲁᛶ + '[' + i + "] windowUpdate", new ᛷᛲᲁᛶ() { // from class: yyds.ᲁᛵᛶᛸ
            @Override // yyds.ᛷᛲᲁᛶ
            public final Object ᲈᛵᲇᛶ() {
                ᲁᛵᲈᛶ r0 = this.ᛴᛱᛲᛵ;
                try {
                    r0.ᲁᛵᛵᛶ.ᛲᛴᲁᛷ(i, j);
                } catch (IOException e) {
                    r0.ᲈᛵᲇᛶ(2, 2, e);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
        });
    }

    public final void ᛴᛱᛲᛵ(long j) {
        synchronized (this) {
            ᛳᛸᛶᛲ.ᲈᛵᲇᛶ(this.ᛶᛱᛳᛸ, j, 0L, 2);
            long j2 = this.ᛶᛱᛳᛸ.ᛶᛴᛵᲁ();
            if (j2 >= this.ᛸᛴᲈᛳ.ᛶᛴᛵᲁ() / 2) {
                ᛲᛴᲁᛷ(0, j2);
                ᛳᛸᛶᛲ.ᲈᛵᲇᛶ(this.ᛶᛱᛳᛸ, 0L, j2, 1);
            }
            this.ᛵᲇᛴᲇ.getClass();
        }
    }

    public final ᛸᛱᲇᛵ ᛸᛲᛵᲁ(int i) {
        ᛸᛱᲇᛵ r2;
        synchronized (this) {
            r2 = (ᛸᛱᲇᛵ) this.ᛲᛲᛸᲈ.remove(Integer.valueOf(i));
            notifyAll();
        }
        return r2;
    }

    public final void ᲀᛵᛵᲁ(int i, boolean z, ᲀᛷᛴᛴ r11, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.ᲁᛵᛵᛶ.ᲇᛲᛲᛳ(z, i, r11, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        j2 = this.ᲇᲈᛷᲈ;
                        j3 = this.ᛳᲈᲁᛲ;
                        if (j2 >= j3) {
                            if (!this.ᛲᛲᛸᲈ.containsKey(Integer.valueOf(i))) {
                                throw new IOException("stream closed");
                            }
                            wait();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.ᲁᛵᛵᛶ.ᲁᲈᲁᛶ);
                j4 = iMin;
                this.ᲇᲈᛷᲈ += j4;
            }
            j -= j4;
            this.ᲁᛵᛵᛶ.ᲇᛲᛲᛳ(z && j == 0, i, r11, iMin);
        }
    }

    public final void ᲁᛱᲇᛳ(int i, int i2) {
        ᛵᛲᛳᛵ.ᲈᛵᲇᛶ(this.ᛶᛲᲁᲀ, this.ᲁᲈᲁᛶ + '[' + i + "] writeSynReset", new ᛸᲁᛳ(this, i, i2, (byte) 0));
    }

    public final ᛸᛱᲇᛵ ᲇᛲᛲᛳ(int i) {
        ᛸᛱᲇᛵ r2;
        synchronized (this) {
            r2 = (ᛸᛱᲇᛵ) this.ᛲᛲᛸᲈ.get(Integer.valueOf(i));
        }
        return r2;
    }

    public final void ᲇᛸᛵᛶ(int i) {
        synchronized (this.ᲁᛵᛵᛶ) {
            synchronized (this) {
                if (!this.ᛷᲈᛸᲀ) {
                    this.ᛷᲈᛸᲀ = true;
                    this.ᲁᛵᛵᛶ.ᲇᛸᛵᛶ(ᛷᲇᛱᛳ.ᛶᛴᛵᲁ, this.ᛸᛳᛱᛷ, i);
                }
            }
        }
    }

    public final void ᲈᛵᲇᛶ(int i, int i2, IOException iOException) {
        int i3;
        Object[] array;
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        try {
            ᲇᛸᛵᛶ(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.ᛲᛲᛸᲈ.isEmpty()) {
                array = null;
            } else {
                array = this.ᛲᛲᛸᲈ.values().toArray(new ᛸᛱᲇᛵ[0]);
                this.ᛲᛲᛸᲈ.clear();
            }
        }
        ᛸᛱᲇᛵ[] r4 = (ᛸᛱᲇᛵ[]) array;
        if (r4 != null) {
            for (ᛸᛱᲇᛵ r0 : r4) {
                try {
                    r0.ᲇᛲᛲᛳ(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.ᲁᛵᛵᛶ.close();
        } catch (IOException unused3) {
        }
        try {
            ((Socket) ((ᛶᛴᛲᲀ) this.ᛲᲀᛳᛶ.ᲁᲈᲁᛶ).ᛲᛲᛸᲈ).close();
        } catch (IOException unused4) {
        }
        this.ᛶᛲᲁᲀ.ᲇᛸᛵᛶ();
        this.ᲁᛱᲇᛳ.ᲇᛸᛵᛶ();
        this.ᛲᛴᲁᛷ.ᲇᛸᛵᛶ();
    }
}

package yyds;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛸᲁᛲ implements Closeable {
    public static final Logger ᛷᲈᛸᲀ = Logger.getLogger(ᛴᛴᲁᛳ.class.getName());
    public final ᲀᛷᛴᛴ ᛲᛲᛸᲈ;
    public final ᛵᛵᛲᛴ ᛴᛱᛲᛵ;
    public boolean ᛸᛳᛱᛷ;
    public final ᛱᲁᛳᛲ ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    public ᛵᛸᲁᛲ(ᛵᛵᛲᛴ r2) {
        this.ᛴᛱᛲᛵ = r2;
        ᲀᛷᛴᛴ r3 = new ᲀᛷᛴᛴ();
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = 16384;
        this.ᲀᛵᛵᲁ = new ᛱᲁᛳᛲ(r3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            this.ᛸᛳᛱᛷ = true;
            this.ᛴᛱᛲᛵ.close();
        }
    }

    public final void flush() {
        synchronized (this) {
            if (this.ᛸᛳᛱᛷ) {
                throw new IOException("closed");
            }
            this.ᛴᛱᛲᛵ.flush();
        }
    }

    public final void ᛲᛴᲁᛷ(int i, long j) {
        synchronized (this) {
            if (this.ᛸᛳᛱᛷ) {
                throw new IOException("closed");
            }
            if (j == 0 || j > 2147483647L) {
                throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
            }
            Logger logger = ᛷᲈᛸᲀ;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(ᛴᛴᲁᛳ.ᲇᛲᛲᛳ(false, i, 4, j));
            }
            ᛸᛲᛵᲁ(i, 4, 8, 0);
            this.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ((int) j);
            this.ᛴᛱᛲᛵ.flush();
        }
    }

    public final void ᛴᛱᛲᛵ(boolean z, int i, ArrayList arrayList) {
        synchronized (this) {
            if (this.ᛸᛳᛱᛷ) {
                throw new IOException("closed");
            }
            this.ᲀᛵᛵᲁ.ᛸᛲᛵᲁ(arrayList);
            long j = this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ;
            long jMin = Math.min(this.ᲁᲈᲁᛶ, j);
            int i2 = j == jMin ? 4 : 0;
            if (z) {
                i2 |= 1;
            }
            ᛸᛲᛵᲁ(i, (int) jMin, 1, i2);
            this.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ(jMin, this.ᛲᛲᛸᲈ);
            if (j > jMin) {
                long j2 = j - jMin;
                while (j2 > 0) {
                    long jMin2 = Math.min(this.ᲁᲈᲁᛶ, j2);
                    j2 -= jMin2;
                    ᛸᛲᛵᲁ(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                    this.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ(jMin2, this.ᛲᛲᛸᲈ);
                }
            }
        }
    }

    public final void ᛸᛲᛵᲁ(int i, int i2, int i3, int i4) {
        if (i3 != 8) {
            Level level = Level.FINE;
            Logger logger = ᛷᲈᛸᲀ;
            if (logger.isLoggable(level)) {
                logger.fine(ᛴᛴᲁᛳ.ᲈᛵᲇᛶ(false, i, i2, i3, i4));
            }
        }
        if (i2 > this.ᲁᲈᲁᛶ) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.ᲁᲈᲁᛶ + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
        ᛵᛵᛲᛴ r2 = this.ᛴᛱᛲᛵ;
        r2.ᛸᛲᛵᲁ((i2 >>> 16) & 255);
        r2.ᛸᛲᛵᲁ((i2 >>> 8) & 255);
        r2.ᛸᛲᛵᲁ(i2 & 255);
        r2.ᛸᛲᛵᲁ(i3 & 255);
        r2.ᛸᛲᛵᲁ(i4 & 255);
        r2.ᲇᛸᛵᛶ(i & Integer.MAX_VALUE);
    }

    public final void ᲀᛵᛵᲁ(int i, int i2, boolean z) {
        synchronized (this) {
            if (this.ᛸᛳᛱᛷ) {
                throw new IOException("closed");
            }
            ᛸᛲᛵᲁ(0, 8, 6, z ? 1 : 0);
            this.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(i);
            this.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(i2);
            this.ᛴᛱᛲᛵ.flush();
        }
    }

    public final void ᲁᛱᲇᛳ(int i, int i2) {
        synchronized (this) {
            if (this.ᛸᛳᛱᛷ) {
                throw new IOException("closed");
            }
            if (ᲁᛴᛸᛱ.ᛴᛱᛲᛵ(i2) == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            ᛸᛲᛵᲁ(i, 4, 3, 0);
            this.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(ᲁᛴᛸᛱ.ᛴᛱᛲᛵ(i2));
            this.ᛴᛱᛲᛵ.flush();
        }
    }

    public final void ᲇᛲᛲᛳ(boolean z, int i, ᲀᛷᛴᛴ r5, int i2) {
        synchronized (this) {
            if (this.ᛸᛳᛱᛷ) {
                throw new IOException("closed");
            }
            ᛸᛲᛵᲁ(i, i2, 0, z ? 1 : 0);
            if (i2 > 0) {
                this.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ(i2, r5);
            }
        }
    }

    public final void ᲇᛸᛵᛶ(byte[] bArr, int i, int i2) {
        synchronized (this) {
            if (this.ᛸᛳᛱᛷ) {
                throw new IOException("closed");
            }
            if (ᲁᛴᛸᛱ.ᛴᛱᛲᛵ(i2) == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            ᛸᛲᛵᲁ(0, bArr.length + 8, 7, 0);
            this.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(i);
            this.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(ᲁᛴᛸᛱ.ᛴᛱᛲᛵ(i2));
            if (bArr.length != 0) {
                ᛵᛵᛲᛴ r5 = this.ᛴᛱᛲᛵ;
                if (r5.ᲁᲈᲁᛶ) {
                    throw new IllegalStateException("closed");
                }
                r5.ᛲᛲᛸᲈ.ᲇᲀᛴᛸ(bArr.length, bArr);
                r5.ᲈᛵᲇᛶ();
            }
            this.ᛴᛱᛲᛵ.flush();
        }
    }

    public final void ᲈᛵᲇᛶ(ᲁᛸᛲᲀ r6) {
        synchronized (this) {
            if (this.ᛸᛳᛱᛷ) {
                throw new IOException("closed");
            }
            int i = this.ᲁᲈᲁᛶ;
            int i2 = r6.ᛶᛴᛵᲁ;
            if ((i2 & 32) != 0) {
                i = r6.ᲈᛵᲇᛶ[5];
            }
            this.ᲁᲈᲁᛶ = i;
            if (((i2 & 2) != 0 ? r6.ᲈᛵᲇᛶ[1] : -1) != -1) {
                ᛱᲁᛳᛲ r0 = this.ᲀᛵᛵᲁ;
                int iMin = Math.min((i2 & 2) != 0 ? r6.ᲈᛵᲇᛶ[1] : -1, 16384);
                int i3 = r0.ᛸᛲᛵᲁ;
                if (i3 != iMin) {
                    if (iMin < i3) {
                        r0.ᲈᛵᲇᛶ = Math.min(r0.ᲈᛵᲇᛶ, iMin);
                    }
                    r0.ᲇᛲᛲᛳ = true;
                    r0.ᛸᛲᛵᲁ = iMin;
                    int i4 = r0.ᲁᲈᲁᛶ;
                    if (iMin < i4) {
                        if (iMin == 0) {
                            ᲁᲇᲁᲈ.ᛳᛱᲈᛳ(r0.ᲇᛸᛵᛶ);
                            r0.ᛴᛱᛲᛵ = r0.ᲇᛸᛵᛶ.length - 1;
                            r0.ᛲᛲᛸᲈ = 0;
                            r0.ᲁᲈᲁᛶ = 0;
                        } else {
                            r0.ᛶᛴᛵᲁ(i4 - iMin);
                        }
                    }
                }
            }
            ᛸᛲᛵᲁ(0, 0, 4, 1);
            this.ᛴᛱᛲᛵ.flush();
        }
    }
}

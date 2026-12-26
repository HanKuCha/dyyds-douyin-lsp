package yyds;

import android.media.MediaDataSource;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛷᛱᛶ extends MediaDataSource {
    public final /* synthetic */ ᛳᛸᛱᛲ ᛲᛲᛸᲈ;
    public long ᛴᛱᛲᛵ;

    public ᛱᛷᛱᛶ(ᛳᛸᛱᛲ r1) {
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        ᛳᛸᛱᛲ r0 = this.ᛲᛲᛸᲈ;
        DataInputStream dataInputStream = r0.ᛴᛱᛲᛵ;
        if (i2 == 0) {
            return 0;
        }
        if (j >= 0) {
            try {
                long j2 = this.ᛴᛱᛲᛵ;
                if (j2 != j) {
                    if (j2 < 0 || j < j2 + ((long) dataInputStream.available())) {
                        r0.ᲇᛲᛲᛳ(j);
                        this.ᛴᛱᛲᛵ = j;
                    }
                }
                if (i2 > dataInputStream.available()) {
                    i2 = dataInputStream.available();
                }
                int i3 = r0.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.ᛴᛱᛲᛵ += (long) i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.ᛴᛱᛲᛵ = -1L;
            return -1;
        }
        return -1;
    }
}

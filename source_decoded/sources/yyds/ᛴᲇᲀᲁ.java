package yyds;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲇᲀᲁ implements Closeable {
    public final Charset ᛲᛲᛸᲈ;
    public final FileInputStream ᛴᛱᛲᛵ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public byte[] ᲁᲈᲁᛶ;

    public ᛴᲇᲀᲁ(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(ᛷᲀᛷᛸ.ᛶᛴᛵᲁ)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Unsupported encoding");
            throw null;
        }
        this.ᛴᛱᛲᛵ = fileInputStream;
        this.ᛲᛲᛸᲈ = charset;
        this.ᲁᲈᲁᛶ = new byte[8192];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.ᛴᛱᛲᛵ) {
            if (this.ᲁᲈᲁᛶ != null) {
                this.ᲁᲈᲁᛶ = null;
                this.ᛴᛱᛲᛵ.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    public final String ᲈᛵᲇᛶ() {
        int i;
        synchronized (this.ᛴᛱᛲᛵ) {
            byte[] bArr = this.ᲁᲈᲁᛶ;
            if (bArr == null) {
                throw new IOException("LineReader is closed");
            }
            int i2 = this.ᛸᛳᛱᛷ;
            if (i2 >= this.ᲀᛵᛵᲁ) {
                int i3 = this.ᛴᛱᛲᛵ.read(bArr, 0, bArr.length);
                if (i3 == -1) {
                    throw new EOFException();
                }
                this.ᛸᛳᛱᛷ = 0;
                this.ᲀᛵᛵᲁ = i3;
                i2 = 0;
            }
            while (i2 != this.ᲀᛵᛵᲁ) {
                byte[] bArr2 = this.ᲁᲈᲁᛶ;
                if (bArr2[i2] == 10) {
                    int i4 = this.ᛸᛳᛱᛷ;
                    if (i2 != i4) {
                        i = i2 - 1;
                        if (bArr2[i] != 13) {
                            i = i2;
                        }
                    } else {
                        i = i2;
                    }
                    String str = new String(bArr2, i4, i - i4, this.ᛲᛲᛸᲈ.name());
                    this.ᛸᛳᛱᛷ = i2 + 1;
                    return str;
                }
                i2++;
            }
            ᛵᛴᛸᛷ r1 = new ᛵᛴᛸᛷ(this, (this.ᲀᛵᛵᲁ - this.ᛸᛳᛱᛷ) + 80);
            while (true) {
                byte[] bArr3 = this.ᲁᲈᲁᛶ;
                int i5 = this.ᛸᛳᛱᛷ;
                r1.write(bArr3, i5, this.ᲀᛵᛵᲁ - i5);
                this.ᲀᛵᛵᲁ = -1;
                FileInputStream fileInputStream = this.ᛴᛱᛲᛵ;
                byte[] bArr4 = this.ᲁᲈᲁᛶ;
                int i6 = fileInputStream.read(bArr4, 0, bArr4.length);
                if (i6 == -1) {
                    throw new EOFException();
                }
                this.ᛸᛳᛱᛷ = 0;
                this.ᲀᛵᛵᲁ = i6;
                for (int i7 = 0; i7 != this.ᲀᛵᛵᲁ; i7++) {
                    byte[] bArr5 = this.ᲁᲈᲁᛶ;
                    if (bArr5[i7] == 10) {
                        int i8 = this.ᛸᛳᛱᛷ;
                        if (i7 != i8) {
                            r1.write(bArr5, i8, i7 - i8);
                        }
                        this.ᛸᛳᛱᛷ = i7 + 1;
                        return r1.toString();
                    }
                }
            }
        }
    }
}

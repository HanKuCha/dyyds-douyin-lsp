package yyds;

import android.util.Log;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᛶᲈ extends Writer {
    public final StringBuilder ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final CharSequence ᲁᲈᲁᛶ;

    public ᛲᲁᛶᲈ() {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = new StringBuilder(128);
        this.ᲁᲈᲁᛶ = "FragmentManager";
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence) {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                this.ᛲᛲᛸᲈ.append(charSequence);
                return this;
            default:
                return super.append(charSequence);
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᛵᲇᛶ();
                break;
            default:
                CharSequence charSequence = this.ᛲᛲᛸᲈ;
                if (charSequence instanceof Closeable) {
                    ((Closeable) charSequence).close();
                }
                break;
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᛵᲇᛶ();
                break;
            default:
                CharSequence charSequence = this.ᛲᛲᛸᲈ;
                if (charSequence instanceof Flushable) {
                    ((Flushable) charSequence).flush();
                }
                break;
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        byte b = this.ᛴᛱᛲᛵ;
        StringBuilder sb = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                for (int i3 = 0; i3 < i2; i3++) {
                    char c = cArr[i + i3];
                    if (c == '\n') {
                        ᲈᛵᲇᛶ();
                    } else {
                        sb.append(c);
                    }
                }
                break;
            default:
                ᲇᛷᲀᲈ r4 = (ᲇᛷᲀᲈ) this.ᲁᲈᲁᛶ;
                r4.ᛴᛱᛲᛵ = cArr;
                r4.ᛲᛲᛸᲈ = null;
                sb.append((CharSequence) r4, i, i2 + i);
                break;
        }
    }

    public final void ᲈᛵᲇᛶ() {
        StringBuilder sb = this.ᛲᛲᛸᲈ;
        if (sb.length() > 0) {
            Log.d((String) this.ᲁᲈᲁᛶ, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                this.ᛲᛲᛸᲈ.append(charSequence);
                return this;
            default:
                return super.append(charSequence);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence, int i, int i2) {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                this.ᛲᛲᛸᲈ.append(charSequence, i, i2);
                return this;
            default:
                return super.append(charSequence, i, i2);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                this.ᛲᛲᛸᲈ.append(charSequence, i, i2);
                return this;
            default:
                return super.append(charSequence, i, i2);
        }
    }

    public ᛲᲁᛶᲈ(StringBuilder sb) {
        this.ᛴᛱᛲᛵ = (byte) 1;
        this.ᲁᲈᲁᛶ = new ᲇᛷᲀᲈ();
        this.ᛲᛲᛸᲈ = sb;
    }

    @Override // java.io.Writer
    public final void write(int i) throws IOException {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                this.ᛲᛲᛸᲈ.append((char) i);
                break;
            default:
                super.write(i);
                break;
        }
    }

    @Override // java.io.Writer
    public final void write(String str, int i, int i2) throws IOException {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                this.ᛲᛲᛸᲈ.append((CharSequence) str, i, i2 + i);
                break;
            default:
                super.write(str, i, i2);
                break;
        }
    }
}

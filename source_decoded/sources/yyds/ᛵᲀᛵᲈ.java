package yyds;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᲀᛵᲈ implements Closeable {
    public static final ᛴᛱᛳᛳ ᛴᛱᛲᛵ;

    static {
        ᲀᛷᛴᛴ r0 = new ᲀᛷᛴᛴ();
        ᲈᲇᛱᲈ r1 = ᲈᲇᛱᲈ.ᛸᛳᛱᛷ;
        r0.ᛱᛸᛷᛸ(r1);
        ᛴᛱᛲᛵ = new ᛴᛱᛳᛳ(r1.ᛴᛱᛲᛵ.length, r0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ᛷᲇᛱᛳ.ᲈᛵᲇᛶ(ᲇᛸᛵᛶ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final String ᛴᛱᛲᛵ() {
        Charset charset;
        ᲁᛱᲁᛴ r0 = ᲇᛸᛵᛶ();
        String th = null;
        try {
            ᛱᛷᲀᲇ r3 = ᛸᛲᛵᲁ();
            if (r3 == null || (charset = ᛱᛷᲀᲇ.ᛶᛴᛵᲁ(r3)) == null) {
                charset = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
            }
            String str = r0.ᛲᲀᛳᛶ(ᲀᛶᛱᛵ.ᛴᛱᛲᛵ(r0, charset));
            try {
                r0.close();
            } catch (Throwable th2) {
                th = th2;
            }
            String str2 = th;
            th = str;
            th = str2;
        } catch (Throwable th3) {
            th = th3;
            if (r0 != null) {
                try {
                    r0.close();
                } catch (Throwable th4) {
                    ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(th, th4);
                }
            }
        }
        if (th == 0) {
            return th;
        }
        throw th;
    }

    public ᛱᛷᲀᲇ ᛸᛲᛵᲁ() {
        return null;
    }

    public abstract long ᲇᛲᛲᛳ();

    public abstract ᲁᛱᲁᛴ ᲇᛸᛵᛶ();

    public final InputStream ᲈᛵᲇᛶ() {
        return ᲇᛸᛵᛶ().ᲁᛵᛵᛶ();
    }
}

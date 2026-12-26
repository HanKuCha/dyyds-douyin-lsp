package yyds;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛸᲈᲁ implements ᲁᛳᛱᲁ {
    public static final ᛱᛳᛸᲈ ᛴᛱᛲᛵ;
    public final ᛷᛳᛱᲁ ᛶᛴᛵᲁ;
    public byte ᛸᛲᛵᲁ;
    public final ᛸᲀᲈᛷ ᲇᛲᛲᛳ;
    public final ᛱᛴᛳᛴ ᲇᛸᛵᛶ;
    public final ᛸᛷᛵᛲ ᲈᛵᲇᛶ;

    static {
        String[] strArr = (String[]) Arrays.copyOf(new String[]{"OkHttp-Response-Body", "Truncated"}, 2);
        if (strArr.length % 2 != 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Expected alternating header names and values");
            return;
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (strArr2[i2] == null) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Headers cannot be null");
                return;
            }
            strArr2[i2] = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(strArr[i2]).toString();
        }
        int i3 = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(0, strArr2.length - 1, 2);
        if (i3 >= 0) {
            while (true) {
                String str = strArr2[i];
                String str2 = strArr2[i + 1];
                ᛸᲁᛴᛵ.ᛵᲇᛴᲇ(str);
                ᛸᲁᛴᛵ.ᛸᛴᲈᛳ(str2, str);
                if (i == i3) {
                    break;
                } else {
                    i += 2;
                }
            }
        }
        ᛴᛱᛲᛵ = new ᛱᛳᛸᲈ(strArr2);
    }

    public ᛲᛸᲈᲁ(ᛷᛳᛱᲁ r1, ᛸᛷᛵᛲ r2, ᛸᲀᲈᛷ r3) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᲇᛸᛵᛶ = new ᛱᛴᛳᛴ((ᲁᛴᛸᛳ) r3.ᛲᛲᛸᲈ);
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final void cancel() {
        this.ᲈᛵᲇᛶ.cancel();
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final ᛶᲇᲇᛲ ᛲᛲᛸᲈ(ᛵᛳᛴᛳ r7, long j) {
        if ("chunked".equalsIgnoreCase(r7.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ("Transfer-Encoding"))) {
            if (this.ᛸᛲᛵᲁ == 1) {
                this.ᛸᛲᛵᲁ = (byte) 2;
                return new ᛵᛶᛷᛷ(this);
            }
            ᛶᲀᲁᛲ.ᛸᛲᛵᲁ(this.ᛸᛲᛵᲁ, "state: ");
            return null;
        }
        if (j == -1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.ᛸᛲᛵᲁ == 1) {
            this.ᛸᛲᛵᲁ = (byte) 2;
            return new ᛴᛵᲁᛵ(this);
        }
        ᛶᲀᲁᛲ.ᛸᛲᛵᲁ(this.ᛸᛲᛵᲁ, "state: ");
        return null;
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final ᛸᛷᛵᛲ ᛴᛱᛲᛵ() {
        return this.ᲈᛵᲇᛶ;
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final void ᛶᛴᛵᲁ(ᛵᛳᛴᛳ r6) {
        Proxy.Type type = this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ().ᲈᛵᲇᛶ.type();
        StringBuilder sb = new StringBuilder();
        sb.append(r6.ᲈᛵᲇᛶ);
        sb.append(' ');
        ᲀᛳᛱᲈ r2 = r6.ᛶᛴᛵᲁ;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᛶᛴᛵᲁ, "https") || type != Proxy.Type.HTTP) {
            String str = r2.ᲈᛵᲇᛶ();
            String str2 = r2.ᛸᛲᛵᲁ();
            if (str2 != null) {
                str = str + '?' + str2;
            }
            sb.append(str);
        } else {
            sb.append(r2);
        }
        sb.append(" HTTP/1.1");
        ᲁᲈᛳᛸ(r6.ᲇᛲᛲᛳ, sb.toString());
    }

    public final ᛵᲈᲈᲀ ᛷᲈᛸᲀ(ᲀᛳᛱᲈ r3, long j) {
        if (this.ᛸᛲᛵᲁ == 4) {
            this.ᛸᛲᛵᲁ = (byte) 5;
            return new ᛵᲈᲈᲀ(this, r3, j);
        }
        ᛶᲀᲁᛲ.ᛸᛲᛵᲁ(this.ᛸᛲᛵᲁ, "state: ");
        return null;
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final void ᛸᛲᛵᲁ() {
        ((ᛵᛵᛲᛴ) this.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ).flush();
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final ᛳᛵᛳᲁ ᛸᛳᛱᛷ(ᛸᲈᛸᛷ r11) {
        ᛵᛳᛴᛳ r0 = r11.ᛴᛱᛲᛵ;
        if (!ᲇᲁᛷᲀ.ᛶᛴᛵᲁ(r11)) {
            return ᛷᲈᛸᲀ(r0.ᛶᛴᛵᲁ, 0L);
        }
        String str = r11.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ("Transfer-Encoding");
        if (str == null) {
            str = null;
        }
        if ("chunked".equalsIgnoreCase(str)) {
            ᲀᛳᛱᲈ r12 = r0.ᛶᛴᛵᲁ;
            if (this.ᛸᛲᛵᲁ == 4) {
                this.ᛸᛲᛵᲁ = (byte) 5;
                return new ᲁᲀᛱᛸ(this, r12);
            }
            ᛶᲀᲁᛲ.ᛸᛲᛵᲁ(this.ᛸᛲᛵᲁ, "state: ");
            return null;
        }
        long j = ᲀᛶᛱᛵ.ᲇᛸᛵᛶ(r11);
        if (j != -1) {
            return ᛷᲈᛸᲀ(r0.ᛶᛴᛵᲁ, j);
        }
        ᲀᛳᛱᲈ r13 = r0.ᛶᛴᛵᲁ;
        if (this.ᛸᛲᛵᲁ != 4) {
            ᛶᲀᲁᛲ.ᛸᛲᛵᲁ(this.ᛸᛲᛵᲁ, "state: ");
            return null;
        }
        this.ᛸᛲᛵᲁ = (byte) 5;
        this.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ();
        return new ᛶᛲᛲᛷ(this, r13);
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final ᛳᛱᛶ ᲀᛵᛵᲁ(boolean z) throws IOException {
        ᛱᛴᛳᛴ r0 = this.ᲇᛸᛵᛶ;
        byte b = this.ᛸᛲᛵᲁ;
        ᲁᛳᲇ r2 = null;
        if (b != 0 && b != 1 && b != 2 && b != 3) {
            ᛶᲀᲁᛲ.ᛸᛲᛵᲁ(this.ᛸᛲᛵᲁ, "state: ");
            return null;
        }
        try {
            String str = ((ᲁᛴᛸᛳ) r0.ᲇᛲᛲᛳ).ᛲᛴᲁᛷ(r0.ᲈᛵᲇᛶ);
            r0.ᲈᛵᲇᛶ -= (long) str.length();
            ᛲᛸᛱᲇ r1 = ᛱᲈᛳᛲ.ᛵᲇᛴᲇ(str);
            int i = r1.ᲈᛵᲇᛶ;
            ᛳᛱᛶ r5 = new ᛳᛱᛶ();
            r5.ᲈᛵᲇᛶ = (ᛳᛲᲈᛸ) r1.ᲇᛲᛲᛳ;
            r5.ᲇᛲᛲᛳ = i;
            r5.ᛸᛲᛵᲁ = (String) r1.ᛸᛲᛵᲁ;
            r5.ᛴᛱᛲᛵ = ᛸᲁᛴᛵ.ᲁᲈᲁᛶ(r0.ᛴᛱᛲᛵ());
            if (z && i == 100) {
                return null;
            }
            if (i == 100) {
                this.ᛸᛲᛵᲁ = (byte) 3;
                return r5;
            }
            if (102 > i || i >= 200) {
                this.ᛸᛲᛵᲁ = (byte) 4;
                return r5;
            }
            this.ᛸᛲᛵᲁ = (byte) 3;
            return r5;
        } catch (EOFException e) {
            ᲀᛳᛱᲈ r8 = this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ().ᛶᛴᛵᲁ.ᲁᲈᲁᛶ;
            try {
                ᲁᛳᲇ r3 = new ᲁᛳᲇ();
                r3.ᲇᛸᛵᛶ(r8, "/...");
                r2 = r3;
            } catch (IllegalArgumentException unused) {
            }
            r2.ᛸᛳᛱᛷ("");
            r2.ᛴᛱᛲᛵ("");
            throw new IOException("unexpected end of stream on ".concat(r2.ᲈᛵᲇᛶ().ᲁᲈᲁᛶ), e);
        }
    }

    public final void ᲁᲈᛳᛸ(ᛱᛳᛸᲈ r6, String str) {
        if (this.ᛸᛲᛵᲁ != 0) {
            ᛶᲀᲁᛲ.ᛸᛲᛵᲁ(this.ᛸᛲᛵᲁ, "state: ");
            return;
        }
        ᛸᲀᲈᛷ r0 = this.ᲇᛲᛲᛳ;
        ᛵᛵᛲᛴ r1 = (ᛵᛵᛲᛴ) r0.ᛸᛳᛱᛷ;
        r1.ᲈᛴᛱᲇ(str);
        r1.ᲈᛴᛱᲇ("\r\n");
        int size = r6.size();
        int i = 0;
        while (true) {
            ᛵᛵᛲᛴ r3 = (ᛵᛵᛲᛴ) r0.ᛸᛳᛱᛷ;
            if (i >= size) {
                r3.ᲈᛴᛱᲇ("\r\n");
                this.ᛸᛲᛵᲁ = (byte) 1;
                return;
            } else {
                r3.ᲈᛴᛱᲇ(ᛸᲁᛴᛵ.ᛲᛲᛸᲈ(r6, i));
                r3.ᲈᛴᛱᲇ(": ");
                r3.ᲈᛴᛱᲇ(ᛸᲁᛴᛵ.ᛸᛳᛱᛷ(r6, i));
                r3.ᲈᛴᛱᲇ("\r\n");
                i++;
            }
        }
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final long ᲁᲈᲁᛶ(ᛸᲈᛸᛷ r2) {
        if (!ᲇᲁᛷᲀ.ᛶᛴᛵᲁ(r2)) {
            return 0L;
        }
        String str = r2.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ("Transfer-Encoding");
        if (str == null) {
            str = null;
        }
        if ("chunked".equalsIgnoreCase(str)) {
            return -1L;
        }
        return ᲀᛶᛱᛵ.ᲇᛸᛵᛶ(r2);
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final boolean ᲇᛲᛲᛳ() {
        return this.ᛸᛲᛵᲁ == 6;
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final ᛱᛸᲇᛳ ᲇᛸᛵᛶ() {
        return this.ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final void ᲈᛵᲇᛶ() {
        ((ᛵᛵᛲᛴ) this.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ).flush();
    }
}

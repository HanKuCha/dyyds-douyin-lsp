package yyds;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᛵᛴ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public static final ᛴᛵᛵᛴ ᲈᛵᲇᛶ = new ᛴᛵᛵᛴ(0);
    public static final ᛴᛵᛵᛴ ᲇᛲᛲᛳ = new ᛴᛵᛵᛴ(1);

    public /* synthetic */ ᛴᛵᛵᛴ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00db  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x0102  */
    /* JADX WARN: Code duplicated, block: B:83:0x010a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0111  */
    /* JADX WARN: Code duplicated, block: B:92:0x0126  */
    /* JADX WARN: Code duplicated, block: B:93:0x013b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0148  */
    public static ᛵᛳᛴᛳ ᛶᛴᛵᲁ(ᛸᲈᛸᛷ r9, ᲀᲇᲈ r10, ᲁᛵᛴᛸ r11) throws ProtocolException {
        String str;
        ᛵᛳᛴᛳ r1;
        ᲁᛳᲇ r8;
        ᲀᛳᛱᲈ r12;
        ᛲᛷᛷᲈ r13;
        int i;
        ᛸᲈᛸᛷ r14;
        ᲁᲈᲁᲈ r2 = r10 != null ? r10.ᲇᛸᛵᛶ().ᲇᛲᛲᛳ : null;
        int i2 = r9.ᛸᛳᛱᛷ;
        String str2 = r9.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ;
        boolean z = false;
        if (i2 == 307 || i2 == 308) {
            if (r11.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ) {
                str = r9.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ("Location");
                if (str == null) {
                    str = null;
                }
                r1 = r9.ᛴᛱᛲᛵ;
                if (str != null) {
                    ᲀᛳᛱᲈ r3 = r1.ᛶᛴᛵᲁ;
                    r3.getClass();
                    try {
                        r8 = new ᲁᛳᲇ();
                        r8.ᲇᛸᛵᛶ(r3, str);
                    } catch (IllegalArgumentException unused) {
                        r8 = null;
                    }
                    if (r8 != null) {
                        r12 = r8.ᲈᛵᲇᛶ();
                    } else {
                        r12 = null;
                    }
                    if (r12 != null && (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12.ᛶᛴᛵᲁ, r1.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ) || r11.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ)) {
                        r13 = r1.ᛶᛴᛵᲁ();
                        if (ᛶᛵᲈ.ᛸᛴᲈᛳ(str2)) {
                            i = r9.ᛸᛳᛱᛷ;
                            if (i == 303) {
                                z = !str2.equals("PROPFIND");
                            } else if (i != 307 && i != 308 && !str2.equals("PROPFIND") && !str2.equals("QUERY")) {
                                z = true;
                            }
                            if (z) {
                                r13.ᛸᛳᛱᛷ("GET", null);
                                r13.ᲀᛵᛵᲁ("Transfer-Encoding");
                                r13.ᲀᛵᛵᲁ("Content-Length");
                                r13.ᲀᛵᛵᲁ("Content-Type");
                            } else {
                                r13.ᛸᛳᛱᛷ(str2, r1.ᛸᛲᛵᲁ);
                            }
                        }
                        if (!ᲀᛶᛱᛵ.ᛶᛴᛵᲁ(r1.ᛶᛴᛵᲁ, r12)) {
                            r13.ᲀᛵᛵᲁ("Authorization");
                        }
                        r13.ᛲᛲᛸᲈ = r12;
                        return new ᛵᛳᛴᛳ(r13);
                    }
                }
            }
        } else {
            if (i2 == 401) {
                return r11.ᛸᛳᛱᛷ.ᲇᛸᛵᛶ(r2, r9);
            }
            if (i2 != 421) {
                if (i2 == 503) {
                    ᛸᲈᛸᛷ r15 = r9.ᲇᲈᛱᛵ;
                    if ((r15 == null || r15.ᛸᛳᛱᛷ != 503) && ᲇᛲᛲᛳ(r9, Integer.MAX_VALUE) == 0) {
                        return r9.ᛴᛱᛲᛵ;
                    }
                } else {
                    if (i2 == 407) {
                        if (r2.ᲈᛵᲇᛶ.type() == Proxy.Type.HTTP) {
                            return r11.ᛲᛴᲁᛷ.ᲇᛸᛵᛶ(r2, r9);
                        }
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    if (i2 != 408) {
                        switch (i2) {
                            case 300:
                            case 301:
                            case 302:
                            case 303:
                                if (r11.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ) {
                                    str = r9.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ("Location");
                                    if (str == null) {
                                        str = null;
                                    }
                                    r1 = r9.ᛴᛱᛲᛵ;
                                    if (str != null) {
                                        ᲀᛳᛱᲈ r4 = r1.ᛶᛴᛵᲁ;
                                        r4.getClass();
                                        r8 = new ᲁᛳᲇ();
                                        r8.ᲇᛸᛵᛶ(r4, str);
                                        if (r8 != null) {
                                            r12 = r8.ᲈᛵᲇᛶ();
                                        } else {
                                            r12 = null;
                                        }
                                        if (r12 != null) {
                                            r13 = r1.ᛶᛴᛵᲁ();
                                            if (ᛶᛵᲈ.ᛸᛴᲈᛳ(str2)) {
                                                i = r9.ᛸᛳᛱᛷ;
                                                if (i == 303) {
                                                    z = !str2.equals("PROPFIND");
                                                } else if (i != 307) {
                                                    z = true;
                                                }
                                                if (z) {
                                                    r13.ᛸᛳᛱᛷ("GET", null);
                                                    r13.ᲀᛵᛵᲁ("Transfer-Encoding");
                                                    r13.ᲀᛵᛵᲁ("Content-Length");
                                                    r13.ᲀᛵᛵᲁ("Content-Type");
                                                } else {
                                                    r13.ᛸᛳᛱᛷ(str2, r1.ᛸᛲᛵᲁ);
                                                }
                                            }
                                            if (!ᲀᛶᛱᛵ.ᛶᛴᛵᲁ(r1.ᛶᛴᛵᲁ, r12)) {
                                                r13.ᲀᛵᛵᲁ("Authorization");
                                            }
                                            r13.ᛲᛲᛸᲈ = r12;
                                            return new ᛵᛳᛴᛳ(r13);
                                        }
                                    }
                                }
                            default:
                                return null;
                        }
                    } else if (r11.ᛵᛷᛶ && (((r14 = r9.ᲇᲈᛱᛵ) == null || r14.ᛸᛳᛱᛷ != 408) && ᲇᛲᛲᛳ(r9, 0) <= 0)) {
                        return r9.ᛴᛱᛲᛵ;
                    }
                }
            } else if (r10 != null && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᛷᲈᛳᲁ) r10.ᲇᛲᛲᛳ).ᲇᛲᛲᛳ().ᛸᛳᛱᛷ.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ, ((ᲁᛳᛱᲁ) r10.ᛸᛲᛵᲁ).ᛴᛱᛲᛵ().ᛴᛱᛲᛵ().ᛶᛴᛵᲁ.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ)) {
                ᛴᲈᲀᛳ r16 = r10.ᲇᛸᛵᛶ();
                synchronized (r16) {
                    r16.ᛷᲈᛸᲀ = true;
                }
                return r9.ᛴᛱᛲᛵ;
            }
        }
        return null;
    }

    public static int ᲇᛲᛲᛳ(ᛸᲈᛸᛷ r1, int i) {
        String str = r1.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ("Retry-After");
        if (str == null) {
            str = null;
        }
        if (str == null) {
            return i;
        }
        if (Pattern.compile("\\d+").matcher(str).matches()) {
            return Integer.valueOf(str).intValue();
        }
        return Integer.MAX_VALUE;
    }

    public static boolean ᲈᛵᲇᛶ(IOException iOException, ᛸᛸᲇᛴ r1, ᲁᛵᛴᛸ r2, ᛵᛳᛴᛳ r3) {
        boolean z = iOException instanceof ᛱᛶᲇᛸ;
        if (!r2.ᛵᛷᛶ) {
            return false;
        }
        if ((!z && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException)) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || !z) {
                return false;
            }
        } else if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        ᲀᲇᲈ r0 = r1.ᲈᛴᛱᲇ;
        if (r0 == null || !r0.ᛶᛴᛵᲁ) {
            return false;
        }
        ᲈᛱᛵᲁ r4 = r1.ᛶᛲᲁᲀ.ᲇᛲᛲᛳ();
        ᲀᲇᲈ r5 = r1.ᲈᛴᛱᲇ;
        return r4.ᛶᛴᛵᲁ(r5 != null ? r5.ᲇᛸᛵᛶ() : null);
    }
}

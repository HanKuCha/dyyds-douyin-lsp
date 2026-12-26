package yyds;

import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲈᲀᛳ extends ᛶᲁᲈᛴ implements ᛸᛷᛵᛲ {
    public final ᛳᛲᲈᛸ ᛲᛲᛸᲈ;
    public final ᛶᛴᛵᛸ ᛴᛱᛲᛵ;
    public int ᛶᛲᲁᲀ;
    public boolean ᛷᲈᛸᲀ;
    public final Socket ᛸᛲᛵᲁ;
    public ᲁᛵᲈᛶ ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public final ᛸᲀᲈᛷ ᲁᲈᲁᛶ;
    public final ᲁᲈᲁᲈ ᲇᛲᛲᛳ;
    public final Socket ᲇᛸᛵᛶ;
    public final ᛲᲇᲀᛲ ᲈᛵᲇᛶ;
    public int ᛲᛴᲁᛷ = 1;
    public final ArrayList ᲇᲈᛱᛵ = new ArrayList();
    public long ᛵᛷᛶ = Long.MAX_VALUE;

    public ᛴᲈᲀᛳ(ᛲᲇᲀᛲ r1, ᲁᲈᲁᲈ r2, Socket socket, Socket socket2, ᛶᛴᛵᛸ r5, ᛳᛲᲈᛸ r6, ᛸᲀᲈᛷ r7) {
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = r2;
        this.ᛸᛲᛵᲁ = socket;
        this.ᲇᛸᛵᛶ = socket2;
        this.ᛴᛱᛲᛵ = r5;
        this.ᛲᛲᛸᲈ = r6;
        this.ᲁᲈᲁᛶ = r7;
    }

    public static void ᲇᛲᛲᛳ(ᛷᛳᛱᲁ r3, ᲁᲈᲁᲈ r4, IOException iOException) {
        if (r4.ᲈᛵᲇᛶ.type() != Proxy.Type.DIRECT) {
            ᲈᛵᲇᛸ r0 = r4.ᛶᛴᛵᲁ;
            r0.ᛲᛲᛸᲈ.connectFailed(r0.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ(), r4.ᲈᛵᲇᛶ.address(), iOException);
        }
        ᛸᛴᲀᲈ r5 = r3.ᛲᲀᛳᛶ;
        synchronized (r5) {
            ((LinkedHashSet) r5.ᛲᛲᛸᲈ).add(r4);
        }
    }

    @Override // yyds.ᛸᛷᛵᛲ
    public final void cancel() {
        ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(this.ᛸᛲᛵᲁ);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        ᲁᲈᲁᲈ r1 = this.ᲇᛲᛲᛳ;
        sb.append(r1.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ);
        sb.append(':');
        sb.append(r1.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ.ᲇᛸᛵᛶ);
        sb.append(", proxy=");
        sb.append(r1.ᲈᛵᲇᛶ);
        sb.append(" hostAddress=");
        sb.append(r1.ᲇᛲᛲᛳ);
        sb.append(" cipherSuite=");
        ᛶᛴᛵᛸ r2 = this.ᛴᛱᛲᛵ;
        sb.append(r2 != null ? r2.ᲈᛵᲇᛶ : "none");
        sb.append(" protocol=");
        sb.append(this.ᛲᛲᛸᲈ);
        sb.append('}');
        return sb.toString();
    }

    public final boolean ᛲᛲᛸᲈ(boolean z) {
        long j;
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        long jNanoTime = System.nanoTime();
        if (this.ᛸᛲᛵᲁ.isClosed() || this.ᲇᛸᛵᛶ.isClosed() || this.ᲇᛸᛵᛶ.isInputShutdown() || this.ᲇᛸᛵᛶ.isOutputShutdown()) {
            return false;
        }
        ᲁᛵᲈᛶ r2 = this.ᛸᛳᛱᛷ;
        if (r2 != null) {
            synchronized (r2) {
                return !r2.ᛷᲈᛸᲀ && (r2.ᲁᛵᲀᛵ >= r2.ᛸᛳᛶᲁ || jNanoTime < r2.ᲈᛶᛱᛳ);
            }
        }
        synchronized (this) {
            j = jNanoTime - this.ᛵᛷᛶ;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        Socket socket = this.ᲇᛸᛵᛶ;
        ᲁᛴᛸᛳ r7 = (ᲁᛴᛸᛳ) this.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ;
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !r7.ᲈᛵᲇᛶ();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    @Override // yyds.ᛸᛷᛵᛲ
    public final ᲁᲈᲁᲈ ᛴᛱᛲᛵ() {
        return this.ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛶᲁᲈᛴ
    public final void ᛶᛴᛵᲁ(ᲁᛸᛲᲀ r2) {
        synchronized (this) {
            this.ᛲᛴᲁᛷ = (r2.ᛶᛴᛵᲁ & 8) != 0 ? r2.ᲈᛵᲇᛶ[3] : Integer.MAX_VALUE;
        }
    }

    @Override // yyds.ᛸᛷᛵᛲ
    public final void ᛸᛲᛵᲁ(ᛸᛸᲇᛴ r4, IOException iOException) {
        synchronized (this) {
            if (!(iOException instanceof ᛴᛴᛵᲀ)) {
                if (!(this.ᛸᛳᛱᛷ != null) || (iOException instanceof ᛱᛶᲇᛸ)) {
                    this.ᲀᛵᛵᲁ = true;
                    if (this.ᛶᛲᲁᲀ == 0) {
                        if (iOException != null) {
                            ᲇᛲᛲᛳ(r4.ᛴᛱᛲᛵ, this.ᲇᛲᛲᛳ, iOException);
                        }
                        this.ᲁᲈᛳᛸ++;
                    }
                }
            } else if (((ᛴᛴᛵᲀ) iOException).ᛴᛱᛲᛵ == 8) {
                int i = this.ᲁᛱᲇᛳ + 1;
                this.ᲁᛱᲇᛳ = i;
                if (i > 1) {
                    this.ᲀᛵᛵᲁ = true;
                    this.ᲁᲈᛳᛸ++;
                }
            } else if (((ᛴᛴᛵᲀ) iOException).ᛴᛱᛲᛵ != 9 || !r4.ᛸᛴᲈᛳ) {
                this.ᲀᛵᛵᲁ = true;
                this.ᲁᲈᛳᛸ++;
            }
        }
    }

    public final void ᛸᛳᛱᛷ() throws SocketException {
        this.ᛵᛷᛶ = System.nanoTime();
        ᛳᛲᲈᛸ r0 = this.ᛲᛲᛸᲈ;
        if (r0 == ᛳᛲᲈᛸ.ᲀᛵᛵᲁ || r0 == ᛳᛲᲈᛸ.ᛷᲈᛸᲀ) {
            this.ᲇᛸᛵᛶ.setSoTimeout(0);
            ᛶᲀᲇᛶ r1 = ᛶᲀᲇᛶ.ᛸᛴᲈᛳ;
            ᛴᛳᲇᛶ r2 = ᛴᛳᲇᛶ.ᛶᛴᛵᲁ;
            ᛲᛷᛷᲈ r3 = new ᛲᛷᛷᲈ(this.ᲈᛵᲇᛶ);
            ᛸᲀᲈᛷ r4 = this.ᲁᲈᲁᛶ;
            String str = this.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ;
            r3.ᲁᲈᲁᛶ = r4;
            r3.ᛸᛳᛱᛷ = ᲀᛶᛱᛵ.ᲈᛵᲇᛶ + ' ' + str;
            r3.ᲀᛵᛵᲁ = this;
            r3.ᛷᲈᛸᲀ = r2;
            ᲁᛵᲈᛶ r5 = new ᲁᛵᲈᛶ(r3);
            this.ᛸᛳᛱᛷ = r5;
            ᲁᛸᛲᲀ r6 = ᲁᛵᲈᛶ.ᲇᛵᲀᛷ;
            this.ᛲᛴᲁᛷ = (r6.ᛶᛴᛵᲁ & 8) != 0 ? r6.ᲈᛵᲇᛶ[3] : Integer.MAX_VALUE;
            ᛵᛸᲁᛲ r11 = r5.ᲁᛵᛵᛶ;
            synchronized (r11) {
                if (r11.ᛸᛳᛱᛷ) {
                    throw new IOException("closed");
                }
                Logger logger = ᛵᛸᲁᛲ.ᛷᲈᛸᲀ;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(ᲀᛶᛱᛵ.ᛸᛲᛵᲁ(">> CONNECTION " + ᛴᛴᲁᛳ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(), new Object[0]));
                }
                r11.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛴᛴᲁᛳ.ᛶᛴᛵᲁ);
                r11.ᛴᛱᛲᛵ.flush();
            }
            ᛵᛸᲁᛲ r12 = r5.ᲁᛵᛵᛶ;
            ᲁᛸᛲᲀ r7 = r5.ᛸᛴᲈᛳ;
            synchronized (r12) {
                if (r12.ᛸᛳᛱᛷ) {
                    throw new IOException("closed");
                }
                r12.ᛸᛲᛵᲁ(0, Integer.bitCount(r7.ᛶᛴᛵᲁ) * 6, 4, 0);
                for (int i = 0; i < 10; i++) {
                    if ((r7.ᛶᛴᛵᲁ & (1 << i)) != 0) {
                        ᛵᛵᛲᛴ r8 = r12.ᛴᛱᛲᛵ;
                        if (r8.ᲁᲈᲁᛶ) {
                            throw new IllegalStateException("closed");
                        }
                        ᲀᛷᛴᛴ r9 = r8.ᛲᛲᛸᲈ;
                        ᛶᛳᲁ r10 = r9.ᛳᲈᲁᛲ(2);
                        byte[] bArr = r10.ᛶᛴᛵᲁ;
                        int i2 = r10.ᲇᛲᛲᛳ;
                        bArr[i2] = (byte) ((i >>> 8) & 255);
                        bArr[i2 + 1] = (byte) (i & 255);
                        r10.ᲇᛲᛲᛳ = i2 + 2;
                        r9.ᛲᛲᛸᲈ += 2;
                        r8.ᲈᛵᲇᛶ();
                        r12.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(r7.ᲈᛵᲇᛶ[i]);
                    }
                }
                r12.ᛴᛱᛲᛵ.flush();
            }
            int i3 = r5.ᛸᛴᲈᛳ.ᛶᛴᛵᲁ();
            if (i3 != 65535) {
                r5.ᲁᛵᛵᛶ.ᛲᛴᲁᛷ(0, i3 - 65535);
            }
            ᛵᛲᛳᛵ.ᲈᛵᲇᛶ(r5.ᲁᲈᛳᛸ.ᛸᛲᛵᲁ(), r5.ᲁᲈᲁᛶ, r5.ᲇᲀᛴᛸ);
        }
    }

    @Override // yyds.ᛸᛷᛵᛲ
    public final void ᲁᲈᲁᛶ() {
        synchronized (this) {
            this.ᲀᛵᛵᲁ = true;
        }
    }

    public final boolean ᲇᛸᛵᛶ(ᲈᛵᲇᛸ r9, ArrayList arrayList) {
        ᲀᛳᛱᲈ r0 = r9.ᲁᲈᲁᛶ;
        String str = r0.ᛸᛲᛵᲁ;
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        if (this.ᲇᲈᛱᛵ.size() < this.ᛲᛴᲁᛷ && !this.ᲀᛵᛵᲁ) {
            ᲁᲈᲁᲈ r2 = this.ᲇᛲᛲᛳ;
            ᲈᛵᲇᛸ r3 = r2.ᛶᛴᛵᲁ;
            ᲈᛵᲇᛸ r5 = r2.ᛶᛴᛵᲁ;
            if (r3.ᛶᛴᛵᲁ(r9)) {
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, r5.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ)) {
                    if (this.ᛸᛳᛱᛷ != null && arrayList != null && !arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ᲁᲈᲁᲈ r4 = (ᲁᲈᲁᲈ) it.next();
                            Proxy.Type type = r4.ᲈᛵᲇᛶ.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && r2.ᲈᛵᲇᛶ.type() == type2 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2.ᲇᛲᛲᛳ, r4.ᲇᛲᛲᛳ)) {
                                if (r9.ᛸᛲᛵᲁ != ᛴᛵᛵᲈ.ᛶᛴᛵᲁ) {
                                    break;
                                }
                                TimeZone timeZone2 = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
                                ᲀᛳᛱᲈ r10 = r5.ᲁᲈᲁᛶ;
                                if (r0.ᲇᛸᛵᛶ != r10.ᲇᛸᛵᛶ) {
                                    break;
                                }
                                boolean z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, r10.ᛸᛲᛵᲁ);
                                ᛶᛴᛵᛸ r1 = this.ᛴᛱᛲᛵ;
                                if (!z) {
                                    if (!this.ᛷᲈᛸᲀ && r1 != null) {
                                        List list = r1.ᛶᛴᛵᲁ();
                                        if (list.isEmpty() || !ᛴᛵᛵᲈ.ᲇᛲᛲᛳ(str, (X509Certificate) list.get(0))) {
                                            break;
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    ᛶᲈᲈᲇ r8 = r9.ᲇᛸᛵᛶ;
                                    r1.ᛶᛴᛵᲁ();
                                    Iterator it2 = r8.ᛶᛴᛵᲁ.iterator();
                                    if (!it2.hasNext()) {
                                        return true;
                                    }
                                    ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(it2.next());
                                    throw null;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }
}

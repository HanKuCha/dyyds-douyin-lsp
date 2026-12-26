package yyds;

import android.net.ssl.EchConfigList;
import android.os.Build;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛸᲈᲀ implements ᛴᲁᛵᛱ, ᛸᛷᛵᛲ {
    public final boolean ᛲᛲᛸᲈ;
    public final boolean ᛲᛴᲁᛷ;
    public final int ᛴᛱᛲᛵ;
    public volatile boolean ᛵᛷᛶ;
    public ᛳᛲᲈᛸ ᛵᲇᛴᲇ;
    public final ᛵᛳᛴᛳ ᛶᛲᲁᲀ;
    public final ᛲᲇᲀᛲ ᛶᛴᛵᲁ;
    public final ArrayList ᛷᲈᛸᲀ;
    public final int ᛸᛲᛵᲁ;
    public final ᲈᛱᛵᲁ ᛸᛳᛱᛷ;
    public Socket ᛸᛳᛶᲁ;
    public ᛸᲀᲈᛷ ᛸᛴᲈᛳ;
    public final ᲁᲈᲁᲈ ᲀᛵᛵᲁ;
    public final int ᲁᛱᲇᛳ;
    public Socket ᲁᛵᲀᛵ;
    public final int ᲁᲈᛳᛸ;
    public final ᛸᛸᲇᛴ ᲁᲈᲁᛶ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final ᛴᛷᛴ ᲇᲈᛱᛵ;
    public ᛴᲈᲀᛳ ᲈᛴᛱᲇ;
    public final ᲈᛵᛱᲁ ᲈᛵᲇᛶ;
    public ᛶᛴᛵᛸ ᲈᛶᛱᛳ;

    public ᛷᛸᲈᲀ(ᛲᲇᲀᛲ r1, ᲈᛵᛱᲁ r2, int i, int i2, int i3, int i4, boolean z, ᛸᛸᲇᛴ r8, ᲈᛱᛵᲁ r9, ᲁᲈᲁᲈ r10, ArrayList arrayList, int i5, ᛵᛳᛴᛳ r13, int i6, boolean z2, ᛴᛷᛴ r16) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = i2;
        this.ᲇᛸᛵᛶ = i3;
        this.ᛴᛱᛲᛵ = i4;
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = r8;
        this.ᛸᛳᛱᛷ = r9;
        this.ᲀᛵᛵᲁ = r10;
        this.ᛷᲈᛸᲀ = arrayList;
        this.ᲁᲈᛳᛸ = i5;
        this.ᛶᛲᲁᲀ = r13;
        this.ᲁᛱᲇᛳ = i6;
        this.ᛲᛴᲁᛷ = z2;
        this.ᲇᲈᛱᛵ = r16;
    }

    public static ᛷᛸᲈᲀ ᲁᲈᛳᛸ(ᛷᛸᲈᲀ r19, ᲁᲈᲁᲈ r20, int i, ᛵᛳᛴᛳ r22, int i2, boolean z, ᛴᛷᛴ r25, int i3) {
        return new ᛷᛸᲈᲀ(r19.ᛶᛴᛵᲁ, r19.ᲈᛵᲇᛶ, r19.ᲇᛲᛲᛳ, r19.ᛸᛲᛵᲁ, r19.ᲇᛸᛵᛶ, r19.ᛴᛱᛲᛵ, r19.ᛲᛲᛸᲈ, r19.ᲁᲈᲁᛶ, r19.ᛸᛳᛱᛷ, (i3 & 1) != 0 ? r19.ᲀᛵᛵᲁ : r20, r19.ᛷᲈᛸᲀ, (i3 & 2) != 0 ? r19.ᲁᲈᛳᛸ : i, (i3 & 4) != 0 ? r19.ᛶᛲᲁᲀ : r22, (i3 & 8) != 0 ? r19.ᲁᛱᲇᛳ : i2, (i3 & 16) != 0 ? r19.ᛲᛴᲁᛷ : z, (i3 & 32) != 0 ? r19.ᲇᲈᛱᛵ : r25);
    }

    @Override // yyds.ᛴᲁᛵᛱ
    public final void cancel() {
        this.ᛵᛷᛶ = true;
        Socket socket = this.ᛸᛳᛶᲁ;
        if (socket != null) {
            ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket);
        }
    }

    @Override // yyds.ᛴᲁᛵᛱ
    public final ᛴᲀ ᛲᛲᛸᲈ() {
        Socket socket;
        Socket socket2;
        if (this.ᛸᛳᛶᲁ != null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("TCP already connected");
            return null;
        }
        this.ᲁᲈᲁᛶ.ᛶᛱᛳᛸ.add(this);
        boolean z = false;
        try {
            try {
                ᲁᛸᛲᲈ r2 = this.ᲁᲈᲁᛶ.ᛸᛳᛱᛷ;
                InetSocketAddress inetSocketAddress = this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ;
                r2.getClass();
                ᛸᛳᛱᛷ();
                z = true;
                ᛴᲀ r3 = new ᛴᲀ(this, null, null, 6);
                this.ᲁᲈᲁᛶ.ᛶᛱᛳᛸ.remove(this);
                return r3;
            } catch (IOException e) {
                ᲁᲈᲁᲈ r4 = this.ᲀᛵᛵᲁ;
                r4.ᛶᛴᛵᲁ.getClass();
                if (r4.ᲈᛵᲇᛶ.type() != Proxy.Type.DIRECT) {
                    ᲈᛵᲇᛸ r5 = this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ;
                    r5.ᛲᛲᛸᲈ.connectFailed(r5.ᲁᲈᲁᛶ.ᛲᛲᛸᲈ(), this.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ.address(), e);
                }
                ᲁᛸᛲᲈ r6 = this.ᲁᲈᲁᛶ.ᛸᛳᛱᛷ;
                InetSocketAddress inetSocketAddress2 = this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ;
                r6.getClass();
                ᛴᲀ r7 = new ᛴᲀ(this, null, e, 2);
                this.ᲁᲈᲁᛶ.ᛶᛱᛳᛸ.remove(this);
                if (!z && (socket2 = this.ᛸᛳᛶᲁ) != null) {
                    ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket2);
                }
                return r7;
            }
        } catch (Throwable th) {
            this.ᲁᲈᲁᛶ.ᛶᛱᛳᛸ.remove(this);
            if (!z && (socket = this.ᛸᛳᛶᲁ) != null) {
                ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket);
            }
            throw th;
        }
    }

    public final ᛷᛸᲈᲀ ᛲᛴᲁᛷ(List list, SSLSocket sSLSocket) throws UnknownServiceException {
        if (this.ᲁᛱᲇᛳ != -1) {
            return this;
        }
        ᛷᛸᲈᲀ r0 = ᛶᛲᲁᲀ(list, sSLSocket);
        if (r0 != null) {
            return r0;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.ᛲᛴᲁᛷ);
        sb.append(", modes=");
        sb.append(list);
        String string = Arrays.toString(sSLSocket.getEnabledProtocols());
        sb.append(", supported protocols=");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    @Override // yyds.ᛸᛷᛵᛲ
    public final ᲁᲈᲁᲈ ᛴᛱᛲᛵ() {
        return this.ᲀᛵᛵᲁ;
    }

    public final ᛷᛸᲈᲀ ᛶᛲᲁᲀ(List list, SSLSocket sSLSocket) {
        String[] strArr;
        String[] strArr2;
        int i = this.ᲁᛱᲇᛳ;
        int size = list.size();
        for (int i2 = i + 1; i2 < size; i2++) {
            ᛵᛱᲈᛶ r1 = (ᛵᛱᲈᛶ) list.get(i2);
            if (r1.ᛶᛴᛵᲁ && (((strArr = r1.ᛸᛲᛵᲁ) == null || ᛷᲇᛱᛳ.ᲇᛸᛵᛶ(strArr, sSLSocket.getEnabledProtocols(), ᛵᛸᲁᛸ.ᲈᛵᲇᛶ)) && ((strArr2 = r1.ᲇᛲᛲᛳ) == null || ᛷᲇᛱᛳ.ᲇᛸᛵᛶ(strArr2, sSLSocket.getEnabledCipherSuites(), ᛱᛴᲇᛲ.ᲇᛲᛲᛳ)))) {
                return ᲁᲈᛳᛸ(this, null, 0, null, i2, i != -1, null, 39);
            }
        }
        return null;
    }

    @Override // yyds.ᛴᲁᛵᛱ
    public final ᛴᲁᛵᛱ ᛶᛴᛵᲁ() {
        return new ᛷᛸᲈᲀ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ, this.ᛸᛲᛵᲁ, this.ᲇᛸᛵᛶ, this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ);
    }

    public final ᛴᲀ ᛷᲈᛸᲀ() throws IOException {
        ᛵᛳᛴᛳ r10;
        ᛵᛳᛴᛳ r0 = this.ᛶᛲᲁᲀ;
        ᲁᲈᲁᲈ r1 = this.ᲀᛵᛵᲁ;
        String str = "CONNECT " + ᲀᛶᛱᛵ.ᛸᛳᛱᛷ(r1.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ, true) + " HTTP/1.1";
        while (true) {
            ᛸᲀᲈᛷ r5 = this.ᛸᛴᲈᛳ;
            if (r5 == null) {
                r5 = null;
            }
            ᛲᛸᲈᲁ r3 = new ᛲᛸᲈᲁ(null, this, r5);
            ᛸᲀᲈᛷ r6 = this.ᛸᛴᲈᛳ;
            if (r6 == null) {
                r6 = null;
            }
            ((ᲁᛴᛸᛳ) r6.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ.ᛶᛴᛵᲁ().ᛲᛲᛸᲈ(this.ᲇᛲᛲᛳ);
            ᛸᲀᲈᛷ r7 = this.ᛸᛴᲈᛳ;
            if (r7 == null) {
                r7 = null;
            }
            ((ᛵᛵᛲᛴ) r7.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ.ᛶᛴᛵᲁ().ᛲᛲᛸᲈ(this.ᛸᛲᛵᲁ);
            r3.ᲁᲈᛳᛸ(r0.ᲇᛲᛲᛳ, str);
            r3.ᲈᛵᲇᛶ();
            ᛳᛱᛶ r8 = r3.ᲀᛵᛵᲁ(false);
            r8.ᛶᛴᛵᲁ = r0;
            ᛸᲈᛸᛷ r2 = r8.ᛶᛴᛵᲁ();
            int i = r2.ᛸᛳᛱᛷ;
            long j = ᲀᛶᛱᛵ.ᲇᛸᛵᛶ(r2);
            if (j != -1) {
                ᛵᲈᲈᲀ r4 = r3.ᛷᲈᛸᲀ(r2.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ, j);
                ᲀᛶᛱᛵ.ᛲᛲᛸᲈ(r4, Integer.MAX_VALUE);
                r4.close();
            }
            if (i == 200) {
                r10 = null;
                break;
            }
            if (i != 407) {
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Unexpected response code for CONNECT: "));
                return null;
            }
            ᛵᛳᛴᛳ r9 = r1.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(r1, r2);
            if (r9 == null) {
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("Failed to authenticate with proxy");
                return null;
            }
            String str2 = r2.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ("Connection");
            if (str2 == null) {
                str2 = null;
            }
            if ("close".equalsIgnoreCase(str2)) {
                r10 = r9;
                break;
            }
            r0 = r9;
        }
        if (r10 == null) {
            return new ᛴᲀ(this, null, null, 6);
        }
        Socket socket = this.ᛸᛳᛶᲁ;
        if (socket != null) {
            ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket);
        }
        int i2 = this.ᲁᲈᛳᛸ + 1;
        if (i2 < 21) {
            ᲁᛸᛲᲈ r11 = this.ᲁᲈᲁᛶ.ᛸᛳᛱᛷ;
            InetSocketAddress inetSocketAddress = this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ;
            r11.getClass();
            return new ᛴᲀ(this, ᲁᲈᛳᛸ(this, null, i2, r10, 0, false, null, 57), null, 4);
        }
        ProtocolException protocolException = new ProtocolException("Too many tunnel connections attempted: 21");
        ᲁᛸᛲᲈ r12 = this.ᲁᲈᲁᛶ.ᛸᛳᛱᛷ;
        InetSocketAddress inetSocketAddress2 = this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ;
        r12.getClass();
        return new ᛴᲀ(this, null, protocolException, 2);
    }

    @Override // yyds.ᛸᛷᛵᛲ
    public final void ᛸᛲᛵᲁ(ᛸᛸᲇᛴ r1, IOException iOException) {
    }

    public final void ᛸᛳᛱᛷ() throws IOException {
        Proxy.Type type = this.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ.type();
        int i = type == null ? -1 : ᲀᲇᲀᛱ.ᛶᛴᛵᲁ[type.ordinal()];
        Socket socketCreateSocket = (i == 1 || i == 2) ? this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ.createSocket() : new Socket(this.ᲀᛵᛵᲁ.ᲈᛵᲇᛶ);
        this.ᛸᛳᛶᲁ = socketCreateSocket;
        if (this.ᛵᛷᛶ) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("canceled");
            return;
        }
        socketCreateSocket.setSoTimeout(this.ᛴᛱᛲᛵ);
        try {
            ᛴᛸᲈᲀ r1 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
            ᛴᛸᲈᲀ r2 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
            InetSocketAddress inetSocketAddress = this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ;
            int i2 = this.ᲇᛸᛵᛶ;
            r2.getClass();
            socketCreateSocket.connect(inetSocketAddress, i2);
            try {
                this.ᛸᛴᲈᛳ = new ᛸᲀᲈᛷ(new ᛶᛴᛲᲀ(socketCreateSocket));
            } catch (NullPointerException e) {
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void ᲀᛵᛵᲁ(SSLSocket sSLSocket, ᛵᛱᲈᛶ r12) {
        Object next;
        Object next2;
        ᲈᛵᲇᛸ r0 = this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ;
        try {
            String str = null;
            if (r12.ᲈᛵᲇᛶ) {
                ᛴᛸᲈᲀ r1 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                ᛴᛸᲈᲀ r2 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                String str2 = r0.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ;
                List list = r0.ᛸᛳᛱᛷ;
                ᲈᲇᛱᲈ r5 = this.ᲀᛵᛵᲁ.ᛸᛲᛵᲁ;
                Iterator it = r2.ᲇᛲᛲᛳ.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!((ᛷᛴᛱᲈ) next2).ᲇᛲᛲᛳ(sSLSocket));
                ᛷᛴᛱᲈ r6 = (ᛷᛴᛱᲈ) next2;
                if (r6 != null) {
                    r6.ᛶᛴᛵᲁ(sSLSocket, str2, list, r5);
                }
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            ᛶᛴᛵᛸ r3 = ᛴᛵᲈᛷ.ᛴᛱᛲᛵ(session);
            if (!r0.ᛸᛲᛵᲁ.verify(r0.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ, session)) {
                List list2 = r3.ᛶᛴᛵᲁ();
                if (list2.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + r0.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ + " not verified (no certificates)");
                }
                X509Certificate x509Certificate = (X509Certificate) list2.get(0);
                StringBuilder sb = new StringBuilder();
                sb.append("\n            |Hostname ");
                sb.append(r0.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ);
                sb.append(" not verified:\n            |    certificate: ");
                ᛶᲈᲈᲇ r4 = ᛶᲈᲈᲇ.ᲇᛲᛲᛳ;
                sb.append("sha256/".concat(ᛷᛵᛷᛳ.ᲈᛴᛱᲇ(x509Certificate).ᛶᛴᛵᲁ()));
                sb.append("\n            |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n            |    subjectAltNames: ");
                sb.append(ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(ᛴᛵᛵᲈ.ᛶᛴᛵᲁ(x509Certificate, 7), ᛴᛵᛵᲈ.ᛶᛴᛵᲁ(x509Certificate, 2)));
                sb.append("\n            ");
                throw new SSLPeerUnverifiedException(ᲀᛳᲈ.ᲀᲈᛳᲁ(sb.toString()));
            }
            Set set = ᲀᛸᲁ.ᛶᛴᛵᲁ;
            List<Certificate> list3 = r3.ᛶᛴᛵᲁ();
            if (list3 == null || !list3.isEmpty()) {
                for (Certificate certificate : list3) {
                    ᛶᲈᲈᲇ r7 = ᛶᲈᲈᲇ.ᲇᛲᛲᛳ;
                    if (ᲀᛸᲁ.ᛶᛴᛵᲁ.contains(ᛷᛵᛷᛳ.ᲈᛴᛱᲇ((X509Certificate) certificate))) {
                        throw new SSLPeerUnverifiedException("Hostname " + r0.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ + " not verified (blocklisted by OkHttp)");
                    }
                }
            }
            ᛶᲈᲈᲇ r8 = r0.ᲇᛸᛵᛶ;
            this.ᲈᛶᛱᛳ = new ᛶᛴᛵᛸ(r3.ᛶᛴᛵᲁ, r3.ᲈᛵᲇᛶ, r3.ᲇᛲᛲᛳ, new ᛱᛴᛴᛵ(r8, r3, r0, (byte) 2));
            Iterator it2 = r8.ᛶᛴᛵᲁ.iterator();
            if (it2.hasNext()) {
                ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(it2.next());
                throw null;
            }
            if (r12.ᲈᛵᲇᛶ) {
                ᛴᛸᲈᲀ r13 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                Iterator it3 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!((ᛷᛴᛱᲈ) next).ᲇᛲᛲᛳ(sSLSocket));
                ᛷᛴᛱᲈ r9 = (ᛷᛴᛱᲈ) next;
                if (r9 != null) {
                    str = r9.ᲈᛵᲇᛶ(sSLSocket);
                }
            }
            this.ᲁᛵᲀᛵ = sSLSocket;
            this.ᛸᛴᲈᛳ = new ᛸᲀᲈᛷ(new ᛶᛴᛲᲀ(sSLSocket));
            this.ᛵᲇᛴᲇ = str != null ? ᛸᲁᲇᛱ.ᲁᲈᛳᛸ(str) : ᛳᛲᲈᛸ.ᲁᲈᲁᛶ;
            ᛴᛸᲈᲀ r10 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
            ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.getClass();
        } catch (Throwable th) {
            ᛴᛸᲈᲀ r14 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
            ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.getClass();
            ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(sSLSocket);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    public final ᛷᛸᲈᲀ ᲁᛱᲇᛳ(List list, SSLSocket sSLSocket, SSLException sSLException) throws ᛳᛶᛵᛳ {
        ᛴᛷᛴ r6;
        String publicHostname;
        ᲈᲇᛱᲈ r7;
        byte[] bytes;
        if (this.ᲇᲈᛱᛵ == null) {
            ᛴᛸᲈᲀ r2 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
            ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.getClass();
            if (Build.VERSION.SDK_INT < 37 || !ᛴᛲᛳᛲ.ᛴᛱᛲᛵ(sSLException) || (publicHostname = ᛴᛲᛳᛲ.ᲇᛲᛲᛳ(sSLException).getPublicHostname()) == null) {
                r6 = null;
            } else {
                ᛵᛶᛱᛱ r4 = ᛴᛷᛴ.ᲇᛲᛲᛳ;
                EchConfigList retryConfigList = ᛴᛲᛳᛲ.ᲇᛲᛲᛳ(sSLException).getRetryConfigList();
                if (retryConfigList == null || (bytes = retryConfigList.toBytes()) == null) {
                    r7 = null;
                } else {
                    int length = bytes.length;
                    ᲁᛲᲇᛳ.ᛸᛲᛵᲁ(bytes.length, 0L, length);
                    r7 = new ᲈᲇᛱᲈ(ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bytes, 0, length));
                }
                String str = ᛸᛶᲈᛳ.ᲈᛵᲇᛶ(publicHostname);
                if (str == null || ᛸᛶᲈᛳ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(str) || ᛴᛷᛴ.ᲇᛲᛲᛳ.ᲇᛲᛲᛳ(str)) {
                    r6 = null;
                } else {
                    r6 = new ᛴᛷᛴ(publicHostname, r7);
                }
            }
            if (r6 != null) {
                if (!this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ.verify(r6.ᛶᛴᛵᲁ, sSLSocket.getSession())) {
                    throw new ᛳᛶᛵᛳ(ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder("public_name '"), r6.ᛶᛴᛵᲁ, "' not verified"), sSLException);
                }
                ᲁᲈᲁᲈ r3 = this.ᲀᛵᛵᲁ;
                return ᲁᲈᛳᛸ(this, new ᲁᲈᲁᲈ(r3.ᛶᛴᛵᲁ, r3.ᲈᛵᲇᛶ, r3.ᲇᛲᛲᛳ, r6.ᲈᛵᲇᛶ), 0, null, 0, false, r6, 30);
            }
            if (this.ᛲᛲᛸᲈ && ((!(sSLException instanceof SSLHandshakeException) || !(sSLException.getCause() instanceof CertificateException)) && !(sSLException instanceof SSLPeerUnverifiedException))) {
                return ᛶᛲᲁᲀ(list, sSLSocket);
            }
        }
        return null;
    }

    @Override // yyds.ᛸᛷᛵᛲ
    public final void ᲁᲈᲁᛶ() {
    }

    @Override // yyds.ᛴᲁᛵᛱ
    public final ᛴᲈᲀᛳ ᲇᛲᛲᛳ() {
        ᛸᛴᲀᲈ r0 = this.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ.ᛲᲀᛳᛶ;
        ᲁᲈᲁᲈ r1 = this.ᲀᛵᛵᲁ;
        synchronized (r0) {
            ((LinkedHashSet) r0.ᛲᛲᛸᲈ).remove(r1);
        }
        ᛴᲈᲀᛳ r2 = this.ᲈᛴᛱᲇ;
        r2.getClass();
        ᛷᲀᲇᲁ r3 = this.ᛸᛳᛱᛷ.ᛸᛲᛵᲁ(this, this.ᛷᲈᛸᲀ);
        if (r3 != null) {
            return r3.ᛶᛴᛵᲁ;
        }
        synchronized (r2) {
            ᲈᛵᛱᲁ r4 = this.ᲈᛵᲇᛶ;
            TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
            r4.ᛸᛲᛵᲁ.add(r2);
            r4.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(r4.ᲇᛲᛲᛳ, 0L);
            this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ(r2);
        }
        this.ᲁᲈᲁᛶ.ᛸᛳᛱᛷ.getClass();
        return r2;
    }

    @Override // yyds.ᛴᲁᛵᛱ
    public final boolean ᲇᛸᛵᛶ() {
        return this.ᛵᲇᛴᲇ != null;
    }

    @Override // yyds.ᛴᲁᛵᛱ
    public final ᛴᲀ ᲈᛵᲇᛶ() throws Throwable {
        Socket socket = this.ᛸᛳᛶᲁ;
        if (socket == null) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("TCP not connected");
            return null;
        }
        if (ᲇᛸᛵᛶ()) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("already connected");
            return null;
        }
        List list = this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ;
        this.ᲁᲈᲁᛶ.ᛶᛱᛳᛸ.add(this);
        boolean z = false;
        try {
            try {
                if (this.ᛶᛲᲁᲀ != null) {
                    ᛴᲀ r0 = ᛷᲈᛸᲀ();
                    if (r0.ᲈᛵᲇᛶ != null || r0.ᲇᛲᛲᛳ != null) {
                        this.ᲁᲈᲁᛶ.ᛶᛱᛳᛸ.remove(this);
                        Socket socket2 = this.ᲁᛵᲀᛵ;
                        if (socket2 != null) {
                            ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket2);
                        }
                        ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket);
                        return r0;
                    }
                }
                ᲈᛵᲇᛸ r1 = this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ;
                if (r1.ᲇᛲᛲᛳ != null) {
                    ᛸᲀᲈᛷ r2 = this.ᛸᛴᲈᛳ;
                    if (r2 == null) {
                        r2 = null;
                    }
                    if (((ᲁᛴᛸᛳ) r2.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ.ᲈᛵᲇᛶ()) {
                        ᛸᲀᲈᛷ r3 = this.ᛸᛴᲈᛳ;
                        if (r3 == null) {
                            r3 = null;
                        }
                        if (((ᛵᛵᛲᛴ) r3.ᛸᛳᛱᛷ).ᛲᛲᛸᲈ.ᲈᛵᲇᛶ()) {
                            this.ᲁᲈᲁᛶ.ᛸᛳᛱᛷ.getClass();
                            ᲈᛵᲇᛸ r4 = this.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ;
                            SSLSocketFactory sSLSocketFactory = r4.ᲇᛲᛲᛳ;
                            ᲀᛳᛱᲈ r5 = r4.ᲁᲈᲁᛶ;
                            SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, r5.ᛸᛲᛵᲁ, r5.ᲇᛸᛵᛶ, true);
                            ᛷᛸᲈᲀ r6 = ᛲᛴᲁᛷ(list, sSLSocket);
                            ᛵᛱᲈᛶ r7 = (ᛵᛱᲈᛶ) list.get(r6.ᲁᛱᲇᛳ);
                            r7.ᛶᛴᛵᲁ(sSLSocket, r6.ᛲᛴᲁᛷ);
                            try {
                                ᲀᛵᛵᲁ(sSLSocket, r7);
                                this.ᲁᲈᲁᛶ.ᛸᛳᛱᛷ.getClass();
                            } catch (SSLException e) {
                                r6.ᲁᛱᲇᛳ(list, sSLSocket, e);
                                throw e;
                            }
                        }
                    }
                    throw new IOException("TLS tunnel buffered too many bytes!");
                }
                this.ᲁᛵᲀᛵ = socket;
                List list2 = r1.ᛸᛳᛱᛷ;
                ᛳᛲᲈᛸ r8 = ᛳᛲᲈᛸ.ᛷᲈᛸᲀ;
                if (!list2.contains(r8)) {
                    r8 = ᛳᛲᲈᛸ.ᲁᲈᲁᛶ;
                }
                this.ᛵᲇᛴᲇ = r8;
                ᛲᲇᲀᛲ r9 = this.ᛶᛴᛵᲁ;
                ᲁᲈᲁᲈ r10 = this.ᲀᛵᛵᲁ;
                Socket socket3 = this.ᲁᛵᲀᛵ;
                ᛶᛴᛵᛸ r11 = this.ᲈᛶᛱᛳ;
                ᛳᛲᲈᛸ r12 = this.ᛵᲇᛴᲇ;
                ᛸᲀᲈᛷ r13 = this.ᛸᛴᲈᛳ;
                if (r13 == null) {
                    r13 = null;
                }
                ᛴᲈᲀᛳ r14 = new ᛴᲈᲀᛳ(r9, r10, socket, socket3, r11, r12, r13);
                this.ᲈᛴᛱᲇ = r14;
                r14.ᛸᛳᛱᛷ();
                ᲁᛸᛲᲈ r15 = this.ᲁᲈᲁᛶ.ᛸᛳᛱᛷ;
                InetSocketAddress inetSocketAddress = this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ;
                r15.getClass();
                try {
                    ᛴᲀ r16 = new ᛴᲀ(this, null, null, 6);
                    this.ᲁᲈᲁᛶ.ᛶᛱᛳᛸ.remove(this);
                    return r16;
                } catch (IOException e2) {
                    e = e2;
                    z = true;
                    ᲁᛸᛲᲈ r17 = this.ᲁᲈᲁᛶ.ᛸᛳᛱᛷ;
                    InetSocketAddress inetSocketAddress2 = this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ;
                    r17.getClass();
                    ᛴᲀ r18 = new ᛴᲀ(this, null, e);
                    this.ᲁᲈᲁᛶ.ᛶᛱᛳᛸ.remove(this);
                    if (!z) {
                        Socket socket4 = this.ᲁᛵᲀᛵ;
                        if (socket4 != null) {
                            ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket4);
                        }
                        ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket);
                    }
                    return r18;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    this.ᲁᲈᲁᛶ.ᛶᛱᛳᛸ.remove(this);
                    if (!z) {
                        Socket socket5 = this.ᲁᛵᲀᛵ;
                        if (socket5 != null) {
                            ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket5);
                        }
                        ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
        }
    }
}

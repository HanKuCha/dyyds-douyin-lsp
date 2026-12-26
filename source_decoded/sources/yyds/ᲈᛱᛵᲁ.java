package yyds;

import android.security.NetworkSecurityPolicy;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛱᛵᲁ {
    public final boolean ᛲᛲᛸᲈ;
    public ᲁᲈᲁᲈ ᛲᛴᲁᛷ;
    public final int ᛴᛱᛲᛵ;
    public ᛳᲇᲈᛲ ᛶᛲᲁᲀ;
    public final ᛲᲇᲀᛲ ᛶᛴᛵᲁ;
    public final ᛸᛸᲇᛴ ᛷᲈᛸᲀ;
    public final int ᛸᛲᛵᲁ;
    public final ᲈᛵᲇᛸ ᛸᛳᛱᛷ;
    public final ᛸᛴᲀᲈ ᲀᛵᛵᲁ;
    public ᛳᲁᛲ ᲁᛱᲇᛳ;
    public final boolean ᲁᲈᛳᛸ;
    public final boolean ᲁᲈᲁᛶ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final ᛴᛳᛸᛶ ᲇᲈᛱᛵ = new ᛴᛳᛸᛶ();
    public final ᲈᛵᛱᲁ ᲈᛵᲇᛶ;

    public ᲈᛱᛵᲁ(ᛲᲇᲀᛲ r1, ᲈᛵᛱᲁ r2, int i, int i2, int i3, int i4, boolean z, boolean z2, ᲈᛵᲇᛸ r9, ᛸᛴᲀᲈ r10, ᛸᛸᲇᛴ r11, ᛵᛳᛴᛳ r12) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = i;
        this.ᛸᛲᛵᲁ = i2;
        this.ᲇᛸᛵᛶ = i3;
        this.ᛴᛱᛲᛵ = i4;
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᲁᛶ = z2;
        this.ᛸᛳᛱᛷ = r9;
        this.ᲀᛵᛵᲁ = r10;
        this.ᛷᲈᛸᲀ = r11;
        this.ᲁᲈᛳᛸ = !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12.ᲈᛵᲇᛶ, "GET");
    }

    public final boolean ᛶᛴᛵᲁ(ᛴᲈᲀᛳ r5) {
        ᛳᲁᛲ r4;
        ᲁᲈᲁᲈ r2;
        if (this.ᲇᲈᛱᛵ.isEmpty() && this.ᛲᛴᲁᛷ == null) {
            if (r5 != null) {
                synchronized (r5) {
                    r2 = null;
                    if (r5.ᲁᲈᛳᛸ == 0 && r5.ᲀᛵᛵᲁ && ᲀᛶᛱᛵ.ᛶᛴᛵᲁ(r5.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ)) {
                        r2 = r5.ᲇᛲᛲᛳ;
                    }
                }
                if (r2 != null) {
                    this.ᛲᛴᲁᛷ = r2;
                    return true;
                }
            }
            ᛳᲇᲈᛲ r6 = this.ᛶᛲᲁᲀ;
            if ((r6 == null || r6.ᲈᛵᲇᛶ >= ((ArrayList) r6.ᲇᛲᛲᛳ).size()) && (r4 = this.ᲁᛱᲇᛳ) != null) {
                return r4.ᛶᛴᛵᲁ();
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0034 A[Catch: all -> 0x005a, TryCatch #1 {, blocks: (B:14:0x002b, B:19:0x0034, B:22:0x003c), top: B:50:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    /* JADX WARN: Code duplicated, block: B:22:0x003c A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #1 {, blocks: (B:14:0x002b, B:19:0x0034, B:22:0x003c), top: B:50:0x002b }] */
    public final ᛷᲀᲇᲁ ᛸᛲᛵᲁ(ᛷᛸᲈᲀ r11, ArrayList arrayList) {
        ᛴᲈᲀᛳ r7;
        boolean z;
        Socket socket;
        ᲈᛵᛱᲁ r0 = this.ᲈᛵᲇᛶ;
        boolean z2 = this.ᲁᲈᛳᛸ;
        ᲈᛵᲇᛸ r2 = this.ᛸᛳᛱᛷ;
        ᛸᛸᲇᛴ r3 = this.ᛷᲈᛸᲀ;
        boolean z3 = r11 != null && r11.ᲇᛸᛵᛶ();
        Iterator it = r0.ᛸᛲᛵᲁ.iterator();
        while (true) {
            if (!it.hasNext()) {
                r7 = null;
                break;
            }
            r7 = (ᛴᲈᲀᛳ) it.next();
            synchronized (r7) {
                if (z3) {
                    if (!(r7.ᛸᛳᛱᛷ != null)) {
                        z = false;
                    } else if (r7.ᲇᛸᛵᛶ(r2, arrayList)) {
                        r3.ᛶᛴᛵᲁ(r7);
                        z = true;
                    } else {
                        z = false;
                    }
                } else if (r7.ᲇᛸᛵᛶ(r2, arrayList)) {
                    z = false;
                } else {
                    r3.ᛶᛴᛵᲁ(r7);
                    z = true;
                }
            }
            if (z) {
                if (r7.ᛲᛲᛸᲈ(z2)) {
                    break;
                }
                synchronized (r7) {
                    r7.ᲀᛵᛵᲁ = true;
                    socket = r3.ᛸᛳᛱᛷ();
                }
                if (socket != null) {
                    ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket);
                }
            }
        }
        if (r7 == null) {
            return null;
        }
        if (r11 != null) {
            this.ᛲᛴᲁᛷ = r11.ᲀᛵᛵᲁ;
            Socket socket2 = r11.ᲁᛵᲀᛵ;
            if (socket2 != null) {
                ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket2);
            }
        }
        this.ᛷᲈᛸᲀ.ᛸᛳᛱᛷ.getClass();
        return new ᛷᲀᲇᲁ(r7);
    }

    public final ᛷᛸᲈᲀ ᲇᛲᛲᛳ(ᲁᲈᲁᲈ r30, ArrayList arrayList) throws UnknownServiceException {
        ᛳᛲᲈᛸ r0 = ᛳᛲᲈᛸ.ᛷᲈᛸᲀ;
        ᲈᛵᲇᛸ r1 = r30.ᛶᛴᛵᲁ;
        if (r1.ᲇᛲᛲᛳ == null) {
            if (!r1.ᲀᛵᛵᲁ.contains(ᛵᛱᲈᛶ.ᛴᛱᛲᛵ)) {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
            String str = r30.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ;
            ᛴᛸᲈᲀ r2 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
            ᲀᛲᲁᲈ.ᛶᛴᛵᲁ.getClass();
            if (!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str)) {
                throw new UnknownServiceException(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("CLEARTEXT communication to ", str, " not permitted by network security policy"));
            }
        } else if (r1.ᛸᛳᛱᛷ.contains(r0)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        ᛵᛳᛴᛳ r3 = null;
        if (r30.ᲈᛵᲇᛶ.type() == Proxy.Type.HTTP) {
            ᲈᛵᲇᛸ r4 = r30.ᛶᛴᛵᲁ;
            if (r4.ᲇᛲᛲᛳ != null || r4.ᛸᛳᛱᛷ.contains(r0)) {
                ᛲᛷᛷᲈ r5 = new ᛲᛷᛷᲈ((byte) 8);
                r5.ᛲᛲᛸᲈ = r30.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ;
                r5.ᛸᛳᛱᛷ("CONNECT", null);
                ᲈᛵᲇᛸ r6 = r30.ᛶᛴᛵᲁ;
                ((ᲇᛳᛵᛶ) r5.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ("Host", ᲀᛶᛱᛵ.ᛸᛳᛱᛷ(r6.ᲁᲈᲁᛶ, true));
                ((ᲇᛳᛵᛶ) r5.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ("Proxy-Connection", "Keep-Alive");
                ((ᲇᛳᛵᛶ) r5.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ("User-Agent", "okhttp/5.5.1");
                ᛵᛳᛴᛳ r12 = new ᛵᛳᛴᛳ(r5);
                ᛴᛱᛳᛳ r18 = ᛵᲀᛵᲈ.ᛴᛱᛲᛵ;
                ᲁᛳᲀᛸ r28 = ᛷᲇᛷᲈ.ᲇᛸᛵᛶ;
                ᲇᛳᛵᛶ r7 = new ᲇᛳᛵᛶ((byte) 3);
                ᛳᛲᲈᛸ r13 = ᛳᛲᲈᛸ.ᲁᲈᲁᛶ;
                r7.ᛴᛱᛲᛵ("Proxy-Authenticate", "OkHttp-Preemptive");
                ᛵᛳᛴᛳ r8 = r6.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(r30, new ᛸᲈᛸᛷ(r12, r13, "Preemptive Authenticate", 407, null, ᛸᲁᛴᛵ.ᛴᛱᛲᛵ(r7), r18, null, null, null, null, -1L, -1L, null, r28));
                r3 = r8 == null ? r12 : r8;
            }
        }
        return new ᛷᛸᲈᲀ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ, this.ᛸᛲᛵᲁ, this.ᲇᛸᛵᛶ, this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᛷᲈᛸᲀ, this, r30, arrayList, 0, r3, -1, false, null);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[Catch: all -> 0x03ac, TRY_LEAVE, TryCatch #1 {, blocks: (B:7:0x0011, B:9:0x0015, B:11:0x0020, B:13:0x0030, B:19:0x0041), top: B:186:0x0011 }] */
    public final ᛴᲁᛵᛱ ᲈᛵᲇᛶ() {
        Socket socket;
        ᛷᲀᲇᲁ r3;
        ᛷᛸᲈᲀ r0;
        String hostName;
        int port;
        List<ᲁᲈᲁᲈ> listSingletonList;
        boolean zContains;
        ᛴᲈᲀᛳ r1 = this.ᛷᲈᛸᲀ.ᲁᛱᲇᛳ;
        if (r1 == null) {
            r3 = null;
        } else {
            boolean z = r1.ᛲᛲᛸᲈ(this.ᲁᲈᛳᛸ);
            synchronized (r1) {
                boolean z2 = r1.ᲀᛵᛵᲁ;
                if (!z) {
                    r1.ᲀᛵᛵᲁ = true;
                    socket = this.ᛷᲈᛸᲀ.ᛸᛳᛱᛷ();
                } else if (z2) {
                    socket = this.ᛷᲈᛸᲀ.ᛸᛳᛱᛷ();
                } else {
                    ᲀᛳᛱᲈ r4 = r1.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ;
                    ᲀᛳᛱᲈ r5 = this.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ;
                    if (r4.ᲇᛸᛵᛶ == r5.ᲇᛸᛵᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ)) {
                        socket = null;
                    } else {
                        socket = this.ᛷᲈᛸᲀ.ᛸᛳᛱᛷ();
                    }
                }
            }
            if (this.ᛷᲈᛸᲀ.ᲁᛱᲇᛳ == null) {
                if (socket != null) {
                    ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(socket);
                }
                this.ᛷᲈᛸᲀ.ᛸᛳᛱᛷ.getClass();
                r3 = null;
            } else {
                if (socket != null) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
                    return null;
                }
                r3 = new ᛷᲀᲇᲁ(r1);
            }
        }
        if (r3 != null) {
            return r3;
        }
        ᛷᲀᲇᲁ r2 = ᛸᛲᛵᲁ(null, null);
        if (r2 != null) {
            return r2;
        }
        if (!this.ᲇᲈᛱᛵ.isEmpty()) {
            return (ᛴᲁᛵᛱ) this.ᲇᲈᛱᛵ.removeFirst();
        }
        ᲁᲈᲁᲈ r6 = this.ᛲᛴᲁᛷ;
        if (r6 != null) {
            this.ᛲᛴᲁᛷ = null;
            r0 = ᲇᛲᛲᛳ(r6, null);
        } else {
            ᛳᲇᲈᛲ r7 = this.ᛶᛲᲁᲀ;
            if (r7 == null || r7.ᲈᛵᲇᛶ >= ((ArrayList) r7.ᲇᛲᛲᛳ).size()) {
                ᛳᲁᛲ r8 = this.ᲁᛱᲇᛳ;
                if (r8 == null) {
                    r8 = new ᛳᲁᛲ(this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᲁᛶ);
                    this.ᲁᛱᲇᛳ = r8;
                }
                if (!r8.ᛶᛴᛵᲁ()) {
                    ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("exhausted all routes");
                    return null;
                }
                if (!r8.ᛶᛴᛵᲁ()) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                while (r8.ᛴᛱᛲᛵ < r8.ᲇᛸᛵᛶ.size()) {
                    if (r8.ᛴᛱᛲᛵ >= r8.ᲇᛸᛵᛶ.size()) {
                        throw new SocketException("No route to " + r8.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ + "; exhausted proxy configurations: " + r8.ᲇᛸᛵᛶ);
                    }
                    List list = r8.ᲇᛸᛵᛶ;
                    int i = r8.ᛴᛱᛲᛵ;
                    r8.ᛴᛱᛲᛵ = i + 1;
                    Proxy proxy = (Proxy) list.get(i);
                    if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                        ᲀᛳᛱᲈ r9 = r8.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ;
                        hostName = r9.ᛸᛲᛵᲁ;
                        port = r9.ᲇᛸᛵᛶ;
                    } else {
                        SocketAddress socketAddressAddress = proxy.address();
                        if (!(socketAddressAddress instanceof InetSocketAddress)) {
                            throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
                        }
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                        InetAddress address = inetSocketAddress.getAddress();
                        hostName = address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
                        port = inetSocketAddress.getPort();
                    }
                    if (1 > port || port >= 65536) {
                        throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                    }
                    if (proxy.type() == Proxy.Type.SOCKS) {
                        listSingletonList = Collections.singletonList(new ᲁᲈᲁᲈ(r8.ᛶᛴᛵᲁ, proxy, InetSocketAddress.createUnresolved(hostName, port), null));
                    } else if (ᛸᛶᲈᛳ.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(hostName)) {
                        listSingletonList = Collections.singletonList(new ᲁᲈᲁᲈ(r8.ᛶᛴᛵᲁ, proxy, new InetSocketAddress(InetAddress.getByName(hostName), port), null));
                    } else {
                        r8.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ.getClass();
                        r8.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(new ᛱᛲᲈᛲ(hostName, (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r8.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ, "https") || port != 80) ? port : -1));
                        List list2 = r8.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(hostName);
                        ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new ᲁᲈᲁᲈ(r8.ᛶᛴᛵᲁ, proxy, new InetSocketAddress((InetAddress) it.next(), port), null));
                        }
                        if (arrayList2.isEmpty()) {
                            throw new UnknownHostException(r8.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ + " returned no addresses for " + hostName);
                        }
                        ᲁᛸᛲᲈ r10 = r8.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ;
                        ArrayList arrayList3 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList2, 10));
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(((ᲁᲈᲁᲈ) it2.next()).ᲇᛲᛲᛳ.getAddress());
                        }
                        r10.getClass();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj : arrayList2) {
                            if (((ᲁᲈᲁᲈ) obj).ᛸᛲᛵᲁ != null) {
                                arrayList4.add(obj);
                            }
                        }
                        boolean zIsEmpty = arrayList4.isEmpty();
                        ArrayList arrayList5 = arrayList4;
                        if (zIsEmpty) {
                            arrayList5 = arrayList2;
                        }
                        listSingletonList = arrayList5;
                        if (r8.ᛸᛲᛵᲁ) {
                            int size = arrayList5.size();
                            listSingletonList = arrayList5;
                            if (size >= 2) {
                                ArrayList arrayList6 = new ArrayList();
                                ArrayList arrayList7 = new ArrayList();
                                for (Object obj2 : arrayList5) {
                                    if (((ᲁᲈᲁᲈ) obj2).ᲇᛲᛲᛳ.getAddress() instanceof Inet6Address) {
                                        arrayList6.add(obj2);
                                    } else {
                                        arrayList7.add(obj2);
                                    }
                                }
                                listSingletonList = arrayList5;
                                if (!arrayList6.isEmpty()) {
                                    listSingletonList = arrayList5;
                                    if (!arrayList7.isEmpty()) {
                                        byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
                                        Iterator it3 = arrayList6.iterator();
                                        Iterator it4 = arrayList7.iterator();
                                        ᛸᛴᛵᲈ r11 = ᛸᲁᛴᛵ.ᲁᲈᛳᛸ();
                                        while (true) {
                                            if (!it3.hasNext() && !it4.hasNext()) {
                                                break;
                                            }
                                            if (it3.hasNext()) {
                                                r11.add(it3.next());
                                            }
                                            if (it4.hasNext()) {
                                                r11.add(it4.next());
                                            }
                                        }
                                        listSingletonList = ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r11);
                                    }
                                }
                            }
                        }
                    }
                    for (ᲁᲈᲁᲈ r12 : listSingletonList) {
                        ᛸᛴᲀᲈ r13 = r8.ᲈᛵᲇᛶ;
                        synchronized (r13) {
                            zContains = ((LinkedHashSet) r13.ᛲᛲᛸᲈ).contains(r12);
                        }
                        if (zContains) {
                            r8.ᛲᛲᛸᲈ.add(r12);
                        } else {
                            arrayList.add(r12);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        break;
                    }
                }
                if (arrayList.isEmpty()) {
                    ᲁᛱᛶᛶ.ᛳᲁᲇ(r8.ᛲᛲᛸᲈ, arrayList);
                    r8.ᛲᛲᛸᲈ.clear();
                }
                ᛳᲇᲈᛲ r14 = new ᛳᲇᲈᛲ(arrayList);
                this.ᛶᛲᲁᲀ = r14;
                if (this.ᛷᲈᛸᲀ.ᛸᛴᲈᛳ) {
                    ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("Canceled");
                    return null;
                }
                if (r14.ᲈᛵᲇᛶ >= arrayList.size()) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                int i2 = r14.ᲈᛵᲇᛶ;
                r14.ᲈᛵᲇᛶ = i2 + 1;
                r0 = ᲇᛲᛲᛳ((ᲁᲈᲁᲈ) arrayList.get(i2), arrayList);
            } else {
                int i3 = r7.ᲈᛵᲇᛶ;
                ArrayList arrayList8 = (ArrayList) r7.ᲇᛲᛲᛳ;
                if (i3 >= arrayList8.size()) {
                    ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                    return null;
                }
                int i4 = r7.ᲈᛵᲇᛶ;
                r7.ᲈᛵᲇᛶ = i4 + 1;
                r0 = ᲇᛲᛲᛳ((ᲁᲈᲁᲈ) arrayList8.get(i4), null);
            }
        }
        ᛷᲀᲇᲁ r15 = ᛸᛲᛵᲁ(r0, r0.ᛷᲈᛸᲀ);
        return r15 != null ? r15 : r0;
    }
}

package yyds;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛴᛳᛴ implements ᲁᛳᛱᲁ {
    public static final List ᛲᛲᛸᲈ = ᲀᛶᛱᛵ.ᛷᲈᛸᲀ(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});
    public static final List ᲁᲈᲁᛶ = ᲀᛶᛱᛵ.ᛷᲈᛸᲀ(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});
    public volatile boolean ᛴᛱᛲᛵ;
    public final ᛴᲈᲀᛳ ᛶᛴᛵᲁ;
    public volatile ᛸᛱᲇᛵ ᛸᛲᛵᲁ;
    public final ᲁᛵᲈᛶ ᲇᛲᛲᛳ;
    public final ᛳᛲᲈᛸ ᲇᛸᛵᛶ;
    public final ᲁᛵᛴᛸ ᲈᛵᲇᛶ;

    public ᲈᛴᛳᛴ(ᛷᛳᛱᲁ r1, ᛴᲈᲀᛳ r2, ᲁᛵᛴᛸ r3, ᲁᛵᲈᛶ r4) {
        this.ᛶᛴᛵᲁ = r2;
        this.ᲈᛵᲇᛶ = r3;
        this.ᲇᛲᛲᛳ = r4;
        List list = r1.ᛸᛳᛶᲁ;
        ᛳᛲᲈᛸ r5 = ᛳᛲᲈᛸ.ᛷᲈᛸᲀ;
        this.ᲇᛸᛵᛶ = list.contains(r5) ? r5 : ᛳᛲᲈᛸ.ᲀᛵᛵᲁ;
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final void cancel() {
        this.ᛴᛱᛲᛵ = true;
        ᛸᛱᲇᛵ r1 = this.ᛸᛲᛵᲁ;
        if (r1 != null) {
            r1.ᲇᛸᛵᛶ(9);
        }
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final ᛶᲇᲇᛲ ᛲᛲᛸᲈ(ᛵᛳᛴᛳ r1, long j) {
        return this.ᛸᛲᛵᲁ.ᲁᛱᲇᛳ;
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final ᛸᛷᛵᛲ ᛴᛱᛲᛵ() {
        return this.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final void ᛶᛴᛵᲁ(ᛵᛳᛴᛳ r15) throws IOException {
        int i;
        ᛸᛱᲇᛵ r6;
        boolean z;
        if (this.ᛸᛲᛵᲁ != null) {
            return;
        }
        boolean z2 = r15.ᛸᛲᛵᲁ != null;
        ᛱᛳᛸᲈ r3 = r15.ᲇᛲᛲᛳ;
        ArrayList arrayList = new ArrayList(r3.size() + 4);
        arrayList.add(new ᲇᛷᲇᛸ(r15.ᲈᛵᲇᛶ, ᲇᛷᲇᛸ.ᛴᛱᛲᛵ));
        ᲈᲇᛱᲈ r7 = ᲇᛷᲇᛸ.ᛲᛲᛸᲈ;
        ᲀᛳᛱᲈ r16 = r15.ᛶᛴᛵᲁ;
        String str = r16.ᲈᛵᲇᛶ();
        String str2 = r16.ᛸᛲᛵᲁ();
        if (str2 != null) {
            str = str + '?' + str2;
        }
        arrayList.add(new ᲇᛷᲇᛸ(str, r7));
        String str3 = r3.ᛶᛴᛵᲁ("Host");
        if (str3 != null) {
            arrayList.add(new ᲇᛷᲇᛸ(str3, ᲇᛷᲇᛸ.ᛸᛳᛱᛷ));
        }
        arrayList.add(new ᲇᛷᲇᛸ(r16.ᛶᛴᛵᲁ, ᲇᛷᲇᛸ.ᲁᲈᲁᛶ));
        int size = r3.size();
        for (int i2 = 0; i2 < size; i2++) {
            String lowerCase = ᛸᲁᛴᛵ.ᛲᛲᛸᲈ(r3, i2).toLowerCase(Locale.US);
            if (!ᛲᛲᛸᲈ.contains(lowerCase) || (lowerCase.equals("te") && ᛸᲁᛴᛵ.ᛸᛳᛱᛷ(r3, i2).equals("trailers"))) {
                arrayList.add(new ᲇᛷᲇᛸ(lowerCase, ᛸᲁᛴᛵ.ᛸᛳᛱᛷ(r3, i2)));
            }
        }
        ᲁᛵᲈᛶ r8 = this.ᲇᛲᛲᛳ;
        boolean z3 = !z2;
        synchronized (r8.ᲁᛵᛵᛶ) {
            synchronized (r8) {
                if (r8.ᲀᛵᛵᲁ > 1073741823) {
                    r8.ᲇᛸᛵᛶ(8);
                }
                if (r8.ᛷᲈᛸᲀ) {
                    throw new ᛱᛶᲇᛸ();
                }
                i = r8.ᲀᛵᛵᲁ;
                r8.ᲀᛵᛵᲁ = i + 2;
                r6 = new ᛸᛱᲇᛵ(i, r8, z3, false, null);
                z = !z2 || r8.ᲇᲈᛷᲈ >= r8.ᛳᲈᲁᛲ || r6.ᛸᛳᛱᛷ >= r6.ᲀᛵᛵᲁ;
                if (r6.ᲁᲈᲁᛶ()) {
                    r8.ᛲᛲᛸᲈ.put(Integer.valueOf(i), r6);
                }
            }
            r8.ᲁᛵᛵᛶ.ᛴᛱᛲᛵ(z3, i, arrayList);
        }
        if (z) {
            r8.ᲁᛵᛵᛶ.flush();
        }
        this.ᛸᛲᛵᲁ = r6;
        boolean z4 = this.ᛴᛱᛲᛵ;
        ᛸᛱᲇᛵ r0 = this.ᛸᛲᛵᲁ;
        if (z4) {
            r0.ᲇᛸᛵᛶ(9);
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("Canceled");
        } else {
            r0.ᛲᛴᲁᛷ.ᛲᛲᛸᲈ(this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ);
            this.ᛸᛲᛵᲁ.ᲇᲈᛱᛵ.ᛲᛲᛸᲈ(this.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ);
        }
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final void ᛸᛲᛵᲁ() {
        this.ᲇᛲᛲᛳ.ᲁᛵᛵᛶ.flush();
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final ᛳᛵᛳᲁ ᛸᛳᛱᛷ(ᛸᲈᛸᛷ r1) {
        return this.ᛸᛲᛵᲁ.ᛶᛲᲁᲀ;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002c  */
    @Override // yyds.ᲁᛳᛱᲁ
    public final ᛳᛱᛶ ᲀᛵᛵᲁ(boolean z) throws IOException {
        ᛱᛳᛸᲈ r2;
        boolean z2;
        ᛸᛱᲇᛵ r0 = this.ᛸᛲᛵᲁ;
        if (r0 == null) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("stream wasn't created");
            return null;
        }
        synchronized (r0) {
            while (true) {
                if (!r0.ᛷᲈᛸᲀ.isEmpty() || r0.ᛴᛱᛲᛵ() != 0) {
                    break;
                }
                if (!z) {
                    r0.ᛲᛲᛸᲈ.getClass();
                    ᛴᛴᲈᲀ r4 = r0.ᲁᛱᲇᛳ;
                    z2 = r4.ᲁᲈᲁᛶ || r4.ᛴᛱᛲᛵ;
                }
                if (z2) {
                    r0.ᛲᛴᲁᛷ.ᲁᲈᲁᛶ();
                }
                try {
                    try {
                        r0.wait();
                        if (z2) {
                            r0.ᛲᛴᲁᛷ.ᛷᲈᛸᲀ();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    if (z2) {
                        r0.ᛲᛴᲁᛷ.ᛷᲈᛸᲀ();
                    }
                    throw th;
                }
            }
            if (r0.ᛷᲈᛸᲀ.isEmpty()) {
                IOException iOException = r0.ᛸᛳᛶᲁ;
                if (iOException == null) {
                    throw new ᛴᛴᛵᲀ(r0.ᛴᛱᛲᛵ());
                }
                throw iOException;
            }
            r2 = (ᛱᛳᛸᲈ) r0.ᛷᲈᛸᲀ.removeFirst();
        }
        ᛳᛲᲈᛸ r10 = this.ᲇᛸᛵᛶ;
        ArrayList arrayList = new ArrayList(20);
        int size = r2.size();
        ᛲᛸᛱᲇ r6 = null;
        for (int i = 0; i < size; i++) {
            String str = ᛸᲁᛴᛵ.ᛲᛲᛸᲈ(r2, i);
            String str2 = ᛸᲁᛴᛵ.ᛸᛳᛱᛷ(r2, i);
            if (str.equals(":status")) {
                r6 = ᛱᲈᛳᛲ.ᛵᲇᛴᲇ("HTTP/1.1 ".concat(str2));
            } else if (!ᲁᲈᲁᛶ.contains(str)) {
                arrayList.add(str);
                arrayList.add(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str2).toString());
            }
        }
        if (r6 == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        ᛳᛱᛶ r3 = new ᛳᛱᛶ();
        r3.ᲈᛵᲇᛶ = r10;
        r3.ᲇᛲᛲᛳ = r6.ᲈᛵᲇᛶ;
        r3.ᛸᛲᛵᲁ = (String) r6.ᛸᛲᛵᲁ;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        ᲇᛳᛵᛶ r1 = new ᲇᛳᛵᛶ((byte) 3);
        ᲁᛱᛶᛶ.ᛶᛱᛸᛲ(r1.ᛶᛴᛵᲁ, strArr);
        r3.ᛴᛱᛲᛵ = r1;
        if (z && r3.ᲇᛲᛲᛳ == 100) {
            return null;
        }
        return r3;
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final long ᲁᲈᲁᛶ(ᛸᲈᛸᛷ r1) {
        if (ᲇᲁᛷᲀ.ᛶᛴᛵᲁ(r1)) {
            return ᲀᛶᛱᛵ.ᲇᛸᛵᛶ(r1);
        }
        return 0L;
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final boolean ᲇᛲᛲᛳ() {
        boolean z;
        ᛸᛱᲇᛵ r4 = this.ᛸᛲᛵᲁ;
        if (r4 != null) {
            synchronized (r4) {
                ᲇᛲᛴᛲ r1 = r4.ᛶᛲᲁᲀ;
                z = r1.ᛲᛲᛸᲈ && r1.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ();
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final ᛱᛸᲇᛳ ᲇᛸᛵᛶ() {
        return this.ᛸᛲᛵᲁ;
    }

    @Override // yyds.ᲁᛳᛱᲁ
    public final void ᲈᛵᲇᛶ() {
        this.ᛸᛲᛵᲁ.ᲁᛱᲇᛳ.close();
    }
}

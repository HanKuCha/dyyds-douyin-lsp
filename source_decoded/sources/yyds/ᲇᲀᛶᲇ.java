package yyds;

import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲀᛶᲇ implements ᛷᲈᛳᲁ {
    public final ᛲᲇᲀᛲ ᛲᛲᛸᲈ;
    public final ᲈᛱᛵᲁ ᛴᛱᛲᛵ;
    public long ᲁᲈᲁᛶ = Long.MIN_VALUE;
    public final CopyOnWriteArrayList ᛸᛳᛱᛷ = new CopyOnWriteArrayList();
    public final LinkedBlockingDeque ᲀᛵᛵᲁ = new LinkedBlockingDeque();

    public ᲇᲀᛶᲇ(ᲈᛱᛵᲁ r1, ᛲᲇᲀᛲ r2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
    }

    public final void ᛶᛴᛵᲁ() {
        CopyOnWriteArrayList<ᛴᲁᛵᛱ> copyOnWriteArrayList = this.ᛸᛳᛱᛷ;
        for (ᛴᲁᛵᛱ r2 : copyOnWriteArrayList) {
            r2.cancel();
            ᛴᲁᛵᛱ r3 = r2.ᛶᛴᛵᲁ();
            if (r3 != null) {
                this.ᛴᛱᛲᛵ.ᲇᲈᛱᛵ.addLast(r3);
            }
        }
        copyOnWriteArrayList.clear();
    }

    public final ᛴᲀ ᛸᛲᛵᲁ() {
        ᛴᲁᛵᛱ r2;
        ᲁᛳᲇ r5;
        ᲈᛱᛵᲁ r0 = this.ᛴᛱᛲᛵ;
        if (r0.ᛶᛴᛵᲁ(null)) {
            try {
                r2 = r0.ᲈᛵᲇᛶ();
            } catch (Throwable th) {
                r2 = new ᛷᛱᲇᛷ(th);
            }
            if (r2.ᲇᛸᛵᛶ()) {
                return new ᛴᲀ(r2, null, null, 6);
            }
            if (r2 instanceof ᛷᛱᲇᛷ) {
                return ((ᛷᛱᲇᛷ) r2).ᛶᛴᛵᲁ;
            }
            this.ᛸᛳᛱᛷ.add(r2);
            StringBuilder sb = new StringBuilder();
            sb.append(ᲀᛶᛱᛵ.ᲈᛵᲇᛶ);
            sb.append(" connect ");
            ᲀᛳᛱᲈ r1 = r0.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ;
            try {
                r5 = new ᲁᛳᲇ();
                r5.ᲇᛸᛵᛶ(r1, "/...");
            } catch (IllegalArgumentException unused) {
                r5 = null;
            }
            r5.ᛸᛳᛱᛷ("");
            r5.ᛴᛱᛲᛵ("");
            sb.append(r5.ᲈᛵᲇᛶ().ᲁᲈᲁᛶ);
            this.ᛲᛲᛸᲈ.ᛸᛲᛵᲁ().ᲇᛲᛲᛳ(new ᛵᛸᲇᛲ(sb.toString(), r2, this), 0L);
        }
        return null;
    }

    @Override // yyds.ᛷᲈᛳᲁ
    public final ᲈᛱᛵᲁ ᲇᛲᛲᛳ() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛷᲈᛳᲁ
    public final ᛴᲈᲀᛳ ᲈᛵᲇᛶ() throws IOException {
        ᛴᲀ r4;
        long j;
        ᛴᲀ r2;
        IOException iOException = null;
        while (true) {
            try {
                if (this.ᛸᛳᛱᛷ.isEmpty() && !this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ(null)) {
                    break;
                }
                if (this.ᛴᛱᛲᛵ.ᛷᲈᛸᲀ.ᛸᛴᲈᛳ) {
                    throw new IOException("Canceled");
                }
                long jNanoTime = System.nanoTime();
                long j2 = this.ᲁᲈᲁᛶ - jNanoTime;
                if (this.ᛸᛳᛱᛷ.isEmpty() || j2 <= 0) {
                    r4 = ᛸᛲᛵᲁ();
                    j = 250000000;
                    this.ᲁᲈᲁᛶ = jNanoTime + 250000000;
                } else {
                    j = j2;
                    r4 = null;
                }
                if (r4 == null) {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.ᛸᛳᛱᛷ;
                    if (copyOnWriteArrayList.isEmpty() || (r2 = (ᛴᲀ) this.ᲀᛵᛵᲁ.poll(j, timeUnit)) == null) {
                        r4 = null;
                    } else {
                        copyOnWriteArrayList.remove(r2.ᛶᛴᛵᲁ);
                        r4 = r2;
                    }
                    if (r4 == null) {
                        continue;
                    }
                }
                boolean z = false;
                if (r4.ᲈᛵᲇᛶ == null && r4.ᲇᛲᛲᛳ == null) {
                    ᛶᛴᛵᲁ();
                    if (!r4.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ()) {
                        r4 = r4.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ();
                    }
                    if (r4.ᲈᛵᲇᛶ == null && r4.ᲇᛲᛲᛳ == null) {
                        z = true;
                    }
                    if (z) {
                        ᛴᲈᲀᛳ r0 = r4.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ();
                        ᛶᛴᛵᲁ();
                        return r0;
                    }
                }
                Throwable th = r4.ᲇᛲᛲᛳ;
                if (th != null) {
                    if (!(th instanceof IOException)) {
                        throw th;
                    }
                    if (iOException == null) {
                        iOException = (IOException) th;
                    } else {
                        ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(iOException, th);
                    }
                    if (((IOException) th) instanceof ᛳᛶᛵᛳ) {
                        break;
                    }
                }
                ᛴᲁᛵᛱ r3 = r4.ᲈᛵᲇᛶ;
                if (r3 != null) {
                    this.ᛴᛱᛲᛵ.ᲇᲈᛱᛵ.addFirst(r3);
                }
            } catch (Throwable th2) {
                ᛶᛴᛵᲁ();
                throw th2;
            }
        }
        ᛶᛴᛵᲁ();
        throw iOException;
    }
}

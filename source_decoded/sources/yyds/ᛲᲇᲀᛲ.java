package yyds;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲇᲀᛲ {
    public static final Logger ᛷᲈᛸᲀ = Logger.getLogger(ᛲᲇᲀᛲ.class.getName());
    public static final ᛲᲇᲀᛲ ᲁᲈᛳᛸ = new ᛲᲇᲀᛲ(new ᛸᛴᲀᲈ(new ᛳᲀᲁᲁ(ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(), ᲀᛶᛱᛵ.ᲈᛵᲇᛶ, " TaskRunner"), true)));
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public final ᛸᛴᲀᲈ ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public long ᲇᛸᛵᛶ;
    public final Logger ᲈᛵᲇᛶ = ᛷᲈᛸᲀ;
    public int ᲇᛲᛲᛳ = 10000;
    public final ArrayList ᲁᲈᲁᛶ = new ArrayList();
    public final ArrayList ᛸᛳᛱᛷ = new ArrayList();
    public final ᛵᲁᲈᲁ ᲀᛵᛵᲁ = new ᛵᲁᲈᲁ(this, 18);

    public ᛲᲇᲀᛲ(ᛸᛴᲀᲈ r2) {
        this.ᛶᛴᛵᲁ = r2;
    }

    public final void ᛶᛴᛵᲁ(ᲁᛱᛷᛸ r5, long j, boolean z) {
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        ᛵᛲᛳᛵ r0 = r5.ᲇᛲᛲᛳ;
        if (r0.ᛸᛲᛵᲁ != r5) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
            return;
        }
        boolean z2 = r0.ᛴᛱᛲᛵ;
        r0.ᛴᛱᛲᛵ = false;
        r0.ᛸᛲᛵᲁ = null;
        this.ᲁᲈᲁᛶ.remove(r0);
        if (j != -1 && !z2 && !r0.ᲇᛲᛲᛳ) {
            r0.ᛸᛲᛵᲁ(r5, j, true);
        }
        if (r0.ᲇᛸᛵᛶ.isEmpty()) {
            return;
        }
        this.ᛸᛳᛱᛷ.add(r0);
        if (z) {
            return;
        }
        ᲇᛸᛵᛶ();
    }

    public final ᛵᛲᛳᛵ ᛸᛲᛵᲁ() {
        int i;
        synchronized (this) {
            i = this.ᲇᛲᛲᛳ;
            this.ᲇᛲᛲᛳ = i + 1;
        }
        return new ᛵᛲᛳᛵ(this, ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Q"));
    }

    public final void ᲇᛲᛲᛳ(ᛵᛲᛳᛵ r3) {
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        if (r3.ᛸᛲᛵᲁ == null) {
            boolean zIsEmpty = r3.ᲇᛸᛵᛶ.isEmpty();
            ArrayList arrayList = this.ᛸᛳᛱᛷ;
            if (zIsEmpty) {
                arrayList.remove(r3);
            } else {
                byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
                if (!arrayList.contains(r3)) {
                    arrayList.add(r3);
                }
            }
        }
        if (this.ᛸᛲᛵᲁ) {
            notify();
        } else {
            ᲇᛸᛵᛶ();
        }
    }

    public final void ᲇᛸᛵᛶ() {
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        int i = this.ᛴᛱᛲᛵ;
        if (i > this.ᛲᛲᛸᲈ) {
            return;
        }
        this.ᛴᛱᛲᛵ = i + 1;
        ((ThreadPoolExecutor) this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ).execute(this.ᲀᛵᛵᲁ);
    }

    public final ᲁᛱᛷᛸ ᲈᛵᲇᛶ() {
        boolean z;
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        while (true) {
            ArrayList arrayList = this.ᛸᛳᛱᛷ;
            if (arrayList.isEmpty()) {
                break;
            }
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            ᲁᛱᛷᛸ r8 = null;
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                ᲁᛱᛷᛸ r9 = (ᲁᛱᛷᛸ) ((ᛵᛲᛳᛵ) it.next()).ᲇᛸᛵᛶ.get(0);
                long jMax = Math.max(0L, r9.ᛸᛲᛵᲁ - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (r8 != null) {
                        z = true;
                        break;
                    }
                    r8 = r9;
                }
            }
            ArrayList arrayList2 = this.ᲁᲈᲁᛶ;
            if (r8 != null) {
                TimeZone timeZone2 = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
                r8.ᛸᛲᛵᲁ = -1L;
                ᛵᛲᛳᛵ r3 = r8.ᲇᛲᛲᛳ;
                r3.ᲇᛸᛵᛶ.remove(r8);
                arrayList.remove(r3);
                r3.ᛸᛲᛵᲁ = r8;
                arrayList2.add(r3);
                if (z || (!this.ᛸᛲᛵᲁ && !arrayList.isEmpty())) {
                    ᲇᛸᛵᛶ();
                }
                return r8;
            }
            if (this.ᛸᛲᛵᲁ) {
                if (jMin >= this.ᲇᛸᛵᛶ - jNanoTime) {
                    break;
                }
                notify();
                break;
            }
            this.ᛸᛲᛵᲁ = true;
            this.ᲇᛸᛵᛶ = jNanoTime + jMin;
            try {
                try {
                    TimeZone timeZone3 = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
                    if (jMin > 0) {
                        long j = jMin / 1000000;
                        long j2 = jMin - (1000000 * j);
                        if (j > 0 || jMin > 0) {
                            wait(j, (int) j2);
                        }
                    }
                } catch (InterruptedException unused) {
                    TimeZone timeZone4 = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((ᛵᛲᛳᛵ) arrayList2.get(size)).ᛶᛴᛵᲁ();
                    }
                    for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
                        ᛵᛲᛳᛵ r4 = (ᛵᛲᛳᛵ) arrayList.get(size2);
                        r4.ᛶᛴᛵᲁ();
                        if (r4.ᲇᛸᛵᛶ.isEmpty()) {
                            arrayList.remove(size2);
                        }
                    }
                }
                this.ᛸᛲᛵᲁ = false;
            } catch (Throwable th) {
                this.ᛸᛲᛵᲁ = false;
                throw th;
            }
        }
        return null;
    }
}

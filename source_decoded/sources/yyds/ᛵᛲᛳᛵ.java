package yyds;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛲᛳᛵ {
    public boolean ᛴᛱᛲᛵ;
    public final ᛲᲇᲀᛲ ᛶᛴᛵᲁ;
    public ᲁᛱᛷᛸ ᛸᛲᛵᲁ;
    public boolean ᲇᛲᛲᛳ;
    public final ArrayList ᲇᛸᛵᛶ = new ArrayList();
    public final String ᲈᛵᲇᛶ;

    public ᛵᛲᛳᛵ(ᛲᲇᲀᛲ r1, String str) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = str;
    }

    public static void ᲈᛵᲇᛶ(ᛵᛲᛳᛵ r1, String str, ᛷᛲᲁᛶ r3) {
        r1.getClass();
        r1.ᲇᛲᛲᛳ(new ᛲᛸᲈᲇ(str, r3), 0L);
    }

    public final String toString() {
        return this.ᲈᛵᲇᛶ;
    }

    public final boolean ᛶᛴᛵᲁ() {
        ᲁᛱᛷᛸ r0 = this.ᛸᛲᛵᲁ;
        if (r0 != null && r0.ᲈᛵᲇᛶ) {
            this.ᛴᛱᛲᛵ = true;
        }
        ArrayList arrayList = this.ᲇᛸᛵᛶ;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((ᲁᛱᛷᛸ) arrayList.get(size)).ᲈᛵᲇᛶ) {
                Logger logger = this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ;
                ᲁᛱᛷᛸ r4 = (ᲁᛱᛷᛸ) arrayList.get(size);
                if (logger.isLoggable(Level.FINE)) {
                    ᛵᛳᲁᲈ.ᛸᛳᛶᲁ(logger, r4, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070 A[LOOP:0: B:23:0x005d->B:27:0x0070, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0074 A[EDGE_INSN: B:39:0x0074->B:29:0x0074 BREAK  A[LOOP:0: B:23:0x005d->B:27:0x0070], SYNTHETIC] */
    public final boolean ᛸᛲᛵᲁ(ᲁᛱᛷᛸ r12, long j, boolean z) {
        Iterator it;
        int size;
        long j2;
        String strConcat;
        Logger logger = this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ;
        ᛵᛲᛳᛵ r1 = r12.ᲇᛲᛲᛳ;
        if (r1 != this) {
            if (r1 != null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("task is in multiple queues");
                return false;
            }
            r12.ᲇᛲᛲᛳ = this;
        }
        long jNanoTime = System.nanoTime();
        long j3 = jNanoTime + j;
        ArrayList arrayList = this.ᲇᛸᛵᛶ;
        int iIndexOf = arrayList.indexOf(r12);
        if (iIndexOf == -1) {
            r12.ᛸᛲᛵᲁ = j3;
            if (logger.isLoggable(Level.FINE)) {
                j2 = j3 - jNanoTime;
                if (z) {
                    strConcat = "run again after ".concat(ᛵᛳᲁᲈ.ᲁᲈᛳᛸ(j2));
                } else {
                    strConcat = "scheduled after ".concat(ᛵᛳᲁᲈ.ᲁᲈᛳᛸ(j2));
                }
                ᛵᛳᲁᲈ.ᛸᛳᛶᲁ(logger, r12, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((ᲁᛱᛷᛸ) it.next()).ᛸᛲᛵᲁ - jNanoTime <= j) {
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, r12);
            if (size == 0) {
                return true;
            }
        } else if (r12.ᛸᛲᛵᲁ > j3) {
            arrayList.remove(iIndexOf);
            r12.ᛸᛲᛵᲁ = j3;
            if (logger.isLoggable(Level.FINE)) {
                j2 = j3 - jNanoTime;
                if (z) {
                    strConcat = "run again after ".concat(ᛵᛳᲁᲈ.ᲁᲈᛳᛸ(j2));
                } else {
                    strConcat = "scheduled after ".concat(ᛵᛳᲁᲈ.ᲁᲈᛳᛸ(j2));
                }
                ᛵᛳᲁᲈ.ᛸᛳᛶᲁ(logger, r12, this, strConcat);
            }
            it = arrayList.iterator();
            size = 0;
            while (true) {
                if (it.hasNext()) {
                    size = -1;
                    break;
                }
                if (((ᲁᛱᛷᛸ) it.next()).ᛸᛲᛵᲁ - jNanoTime <= j) {
                    break;
                    break;
                }
                size++;
            }
            if (size == -1) {
                size = arrayList.size();
            }
            arrayList.add(size, r12);
            if (size == 0) {
                return true;
            }
        } else if (logger.isLoggable(Level.FINE)) {
            ᛵᛳᲁᲈ.ᛸᛳᛶᲁ(logger, r12, this, "already scheduled");
            return false;
        }
        return false;
    }

    public final void ᲇᛲᛲᛳ(ᲁᛱᛷᛸ r3, long j) {
        synchronized (this.ᛶᛴᛵᲁ) {
            if (this.ᲇᛲᛲᛳ) {
                boolean z = r3.ᲈᛵᲇᛶ;
                Logger logger = this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ;
                if (!z) {
                    if (logger.isLoggable(Level.FINE)) {
                        ᛵᛳᲁᲈ.ᛸᛳᛶᲁ(logger, r3, this, "schedule failed (queue is shutdown)");
                    }
                    throw new RejectedExecutionException();
                }
                if (logger.isLoggable(Level.FINE)) {
                    ᛵᛳᲁᲈ.ᛸᛳᛶᲁ(logger, r3, this, "schedule canceled (queue is shutdown)");
                }
            } else if (ᛸᛲᛵᲁ(r3, j, false)) {
                this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(this);
            }
        }
    }

    public final void ᲇᛸᛵᛶ() {
        ᛲᲇᲀᛲ r0 = this.ᛶᛴᛵᲁ;
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        synchronized (r0) {
            this.ᲇᛲᛲᛳ = true;
            if (ᛶᛴᛵᲁ()) {
                this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(this);
            }
        }
    }
}

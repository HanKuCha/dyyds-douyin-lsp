package yyds;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛱᛱᛳ implements Runnable {
    public long ᛲᛲᛸᲈ;
    public final ArrayList ᛴᛱᛲᛵ = new ArrayList();
    public final ArrayList ᛸᛳᛱᛷ = new ArrayList();
    public long ᲁᲈᲁᛶ;
    public static final ThreadLocal ᲀᛵᛵᲁ = new ThreadLocal();
    public static final ᲁᛶᛳᲈ ᛷᲈᛸᲀ = new ᲁᛶᛳᲈ((byte) 23);

    public static ᛳᛵᲁᲈ ᲇᛲᛲᛳ(ᛶᲇᛸᛵ r5, int i, long j) {
        int i2 = r5.ᛷᲈᛸᲀ.ᲁᲈᲁᛶ();
        for (int i3 = 0; i3 < i2; i3++) {
            ᛳᛵᲁᲈ r3 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(r5.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ(i3));
            if (r3.ᲇᛲᛲᛳ == i && !r3.ᛲᛲᛸᲈ()) {
                return null;
            }
        }
        ᛴᲁᛲᛱ r0 = r5.ᲁᲈᲁᛶ;
        if (j == Long.MAX_VALUE) {
            try {
                if (Trace.isEnabled()) {
                    Trace.beginSection("RV Prefetch forced - needed next frame");
                }
            } finally {
                r5.ᲀᛱᛶ(false);
                Trace.endSection();
            }
        }
        r5.ᛶᛷᛷᛶ();
        ᛳᛵᲁᲈ r6 = r0.ᛷᲈᛸᲀ(i, j);
        if (r6 != null) {
            if (!r6.ᛴᛱᛲᛵ() || r6.ᛲᛲᛸᲈ()) {
                r0.ᛶᛴᛵᲁ(r6, false);
            } else {
                r0.ᲁᲈᲁᛶ(r6.ᛶᛴᛵᲁ);
            }
        }
        return r6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.ᛴᛱᛲᛵ;
        try {
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i = 0; i < size; i++) {
                    ᛶᲇᛸᛵ r7 = (ᛶᲇᛸᛵ) arrayList.get(i);
                    if (r7.getWindowVisibility() == 0) {
                        jMax = Math.max(r7.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    ᲈᛵᲇᛶ(TimeUnit.MILLISECONDS.toNanos(jMax) + this.ᲁᲈᲁᛶ);
                }
            }
        } finally {
            this.ᛲᛲᛸᲈ = 0L;
            Trace.endSection();
        }
    }

    public final void ᛶᛴᛵᲁ(ᛶᲇᛸᛵ r5, int i, int i2) {
        if (r5.ᛶᛱᛳᛸ) {
            if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ && !this.ᛴᛱᛲᛵ.contains(r5)) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("attempting to post unregistered view!");
                return;
            } else if (this.ᛲᛲᛸᲈ == 0) {
                this.ᛲᛲᛸᲈ = r5.getNanoTime();
                r5.post(this);
            }
        }
        ᲇᛱᲀᲇ r4 = r5.ᛳᛵᲀᛶ;
        r4.ᛶᛴᛵᲁ = i;
        r4.ᲇᛲᛲᛳ = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    public final void ᲈᛵᲇᛶ(long j) {
        ᛱᲁᛳᛳ r4;
        ᛶᲇᛸᛵ r5;
        ᛶᲇᛸᛵ r6;
        ᛱᲁᛳᛳ r13;
        ArrayList arrayList = this.ᛴᛱᛲᛵ;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            ᛶᲇᛸᛵ r8 = (ᛶᲇᛸᛵ) arrayList.get(i2);
            int windowVisibility = r8.getWindowVisibility();
            ᲇᛱᲀᲇ r10 = r8.ᛳᛵᲀᛶ;
            if (windowVisibility == 0) {
                r10.ᲈᛵᲇᛶ(r8, false);
                i += r10.ᛸᛲᛵᲁ;
            }
        }
        ArrayList arrayList2 = this.ᛸᛳᛱᛷ;
        arrayList2.ensureCapacity(i);
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            ᛶᲇᛸᛵ r9 = (ᛶᲇᛸᛵ) arrayList.get(i3);
            if (r9.getWindowVisibility() == 0) {
                ᲇᛱᲀᲇ r11 = r9.ᛳᛵᲀᛶ;
                int iAbs = Math.abs(r11.ᲇᛲᛲᛳ) + Math.abs(r11.ᛶᛴᛵᲁ);
                for (?? r12 = z; r12 < (r11.ᛸᛲᛵᲁ << 1); r12 += 2) {
                    if (i4 >= arrayList2.size()) {
                        r13 = new ᛱᲁᛳᛳ();
                        arrayList2.add(r13);
                    } else {
                        r13 = (ᛱᲁᛳᛳ) arrayList2.get(i4);
                    }
                    int[] iArr = (int[]) r11.ᲈᛵᲇᛶ;
                    int i5 = iArr[r12 + 1];
                    if (i5 <= iAbs) {
                        z = true;
                    }
                    r13.ᛶᛴᛵᲁ = z;
                    r13.ᲈᛵᲇᛶ = iAbs;
                    r13.ᲇᛲᛲᛳ = i5;
                    r13.ᛸᛲᛵᲁ = r9;
                    r13.ᲇᛸᛵᛶ = iArr[r12];
                    i4++;
                    z = false;
                }
            }
            i3++;
            z = false;
        }
        Collections.sort(arrayList2, ᛷᲈᛸᲀ);
        for (int i6 = 0; i6 < arrayList2.size() && (r5 = (r4 = (ᛱᲁᛳᛳ) arrayList2.get(i6)).ᛸᛲᛵᲁ) != null; i6++) {
            ᛳᛵᲁᲈ r7 = ᲇᛲᛲᛳ(r5, r4.ᲇᛸᛵᛶ, r4.ᛶᛴᛵᲁ ? Long.MAX_VALUE : j);
            if (r7 != null && r7.ᲈᛵᲇᛶ != null && r7.ᛴᛱᛲᛵ() && !r7.ᛲᛲᛸᲈ() && (r6 = (ᛶᲇᛸᛵ) r7.ᲈᛵᲇᛶ.get()) != null) {
                if (r6.ᲁᛱᲀᲈ && r6.ᛷᲈᛸᲀ.ᲁᲈᲁᛶ() != 0) {
                    ᛴᲁᛲᛱ r14 = r6.ᲁᲈᲁᛶ;
                    ᛸᛲᛸᲈ r15 = r6.ᛶᛱᛸᛲ;
                    if (r15 != null) {
                        r15.ᲇᛸᛵᛶ();
                    }
                    ᛵᛷᲇᛶ r16 = r6.ᲁᛵᲀᛵ;
                    if (r16 != null) {
                        r16.ᛵᛵᛴ(r14);
                        r6.ᲁᛵᲀᛵ.ᲈᛵᛷᛶ(r14);
                    }
                    r14.ᛶᛴᛵᲁ.clear();
                    r14.ᛴᛱᛲᛵ();
                }
                ᲇᛱᲀᲇ r17 = r6.ᛳᛵᲀᛶ;
                r17.ᲈᛵᲇᛶ(r6, true);
                if (r17.ᛸᛲᛵᲁ != 0) {
                    try {
                        Trace.beginSection(j == Long.MAX_VALUE ? "RV Nested Prefetch" : "RV Nested Prefetch forced - needed next frame");
                        ᲈᛱᲁᛵ r18 = r6.ᛱᲀᛲᲀ;
                        ᛱᛶᛴᛷ r19 = r6.ᛸᛳᛶᲁ;
                        r18.ᛸᛲᛵᲁ = (byte) 1;
                        r18.ᲇᛸᛵᛶ = r19.ᛶᛴᛵᲁ();
                        r18.ᛲᛲᛸᲈ = false;
                        r18.ᲁᲈᲁᛶ = false;
                        r18.ᛸᛳᛱᛷ = false;
                        for (int i7 = 0; i7 < (r17.ᛸᛲᛵᲁ << 1); i7 += 2) {
                            ᲇᛲᛲᛳ(r6, ((int[]) r17.ᲈᛵᲇᛶ)[i7], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            r4.ᛶᛴᛵᲁ = false;
            r4.ᲈᛵᲇᛶ = 0;
            r4.ᲇᛲᛲᛳ = 0;
            r4.ᛸᛲᛵᲁ = null;
            r4.ᲇᛸᛵᛶ = 0;
        }
    }
}

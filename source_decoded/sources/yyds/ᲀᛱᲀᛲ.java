package yyds;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲀᛱᲀᛲ {
    public static final ᛶᛳᲁ ᛶᛴᛵᲁ = new ᛶᛳᲁ(new byte[0], 0, 0, false);
    public static final AtomicReference[] ᲇᛲᛲᛳ;
    public static final int ᲈᛵᲇᛶ;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() << 1) - 1);
        ᲈᛵᲇᛶ = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        ᲇᛲᛲᛳ = atomicReferenceArr;
    }

    public static final void ᛶᛴᛵᲁ(ᛶᛳᲁ r6) {
        if (r6.ᛴᛱᛲᛵ != null || r6.ᛲᛲᛸᲈ != null) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Failed requirement.");
            return;
        }
        if (r6.ᛸᛲᛵᲁ) {
            return;
        }
        AtomicReference atomicReference = ᲇᛲᛲᛳ[(int) (Thread.currentThread().getId() & (((long) ᲈᛵᲇᛶ) - 1))];
        ᛶᛳᲁ r1 = ᛶᛴᛵᲁ;
        ᛶᛳᲁ r2 = (ᛶᛳᲁ) atomicReference.getAndSet(r1);
        if (r2 == r1) {
            return;
        }
        int i = r2 != null ? r2.ᲇᛲᛲᛳ : 0;
        if (i >= 65536) {
            atomicReference.set(r2);
            return;
        }
        r6.ᛴᛱᛲᛵ = r2;
        r6.ᲈᛵᲇᛶ = 0;
        r6.ᲇᛲᛲᛳ = i + 8192;
        atomicReference.set(r6);
    }

    public static final ᛶᛳᲁ ᲈᛵᲇᛶ() {
        AtomicReference atomicReference = ᲇᛲᛲᛳ[(int) (Thread.currentThread().getId() & (((long) ᲈᛵᲇᛶ) - 1))];
        ᛶᛳᲁ r1 = ᛶᛴᛵᲁ;
        ᛶᛳᲁ r2 = (ᛶᛳᲁ) atomicReference.getAndSet(r1);
        if (r2 == r1) {
            return new ᛶᛳᲁ();
        }
        if (r2 == null) {
            atomicReference.set(null);
            return new ᛶᛳᲁ();
        }
        atomicReference.set(r2.ᛴᛱᛲᛵ);
        r2.ᛴᛱᛲᛵ = null;
        r2.ᲇᛲᛲᛳ = 0;
        return r2;
    }
}

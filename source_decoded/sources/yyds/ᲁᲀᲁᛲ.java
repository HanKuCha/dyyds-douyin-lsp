package yyds;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲀᲁᛲ {
    private volatile AtomicReferenceArray<Object> array;

    public ᲁᲀᲁᛲ(int i) {
        this.array = new AtomicReferenceArray<>(i);
    }

    public final int ᛶᛴᛵᲁ() {
        return this.array.length();
    }

    public final void ᲇᛲᛲᛳ(int i, ᛴᲁᛷᲀ r7) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i < length) {
            atomicReferenceArray.set(i, r7);
            return;
        }
        int i2 = i + 1;
        int i3 = length << 1;
        if (i2 < i3) {
            i2 = i3;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(i2);
        for (int i4 = 0; i4 < length; i4++) {
            atomicReferenceArray2.set(i4, atomicReferenceArray.get(i4));
        }
        atomicReferenceArray2.set(i, r7);
        this.array = atomicReferenceArray2;
    }

    public final Object ᲈᛵᲇᛶ(int i) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        if (i < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i);
        }
        return null;
    }
}

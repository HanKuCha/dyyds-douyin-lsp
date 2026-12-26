package yyds;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛱᛴᛳᲈ extends ᛲᲁᛵᲈ {
    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r4, Object obj) throws IOException {
        AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
        r4.ᲇᛲᛲᛳ();
        int length = atomicIntegerArray.length();
        for (int i = 0; i < length; i++) {
            r4.ᛶᛱᛳᛸ(atomicIntegerArray.get(i));
        }
        r4.ᛴᛱᛲᛵ();
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r4) throws IOException {
        ArrayList arrayList = new ArrayList();
        r4.ᲈᛵᲇᛶ();
        while (r4.ᲇᲈᛱᛵ()) {
            try {
                arrayList.add(Integer.valueOf(r4.ᛳᲈᲁᛲ()));
            } catch (NumberFormatException e) {
                throw new ᲁᛶᲇᛲ(e);
            }
        }
        r4.ᛴᛱᛲᛵ();
        int size = arrayList.size();
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
        for (int i = 0; i < size; i++) {
            atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
        }
        return atomicIntegerArray;
    }
}

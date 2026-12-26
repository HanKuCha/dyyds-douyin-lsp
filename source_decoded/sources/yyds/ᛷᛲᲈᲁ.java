package yyds;

import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᲈᲁ extends ᛲᲁᛵᲈ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛵᛵᲀᲀ ᲈᛵᲇᛶ;

    public /* synthetic */ ᛷᛲᲈᲁ(ᛵᛵᲀᲀ r1, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r5, Object obj) throws IOException {
        byte b = this.ᛶᛴᛵᲁ;
        ᛵᛵᲀᲀ r4 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                r5.ᲇᛲᛲᛳ();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    r4.ᲇᛲᛲᛳ(r5, Long.valueOf(atomicLongArray.get(i)));
                }
                r5.ᛴᛱᛲᛵ();
                break;
            default:
                r4.ᲇᛲᛲᛳ(r5, Long.valueOf(((AtomicLong) obj).get()));
                break;
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r5) throws IOException {
        byte b = this.ᛶᛴᛵᲁ;
        ᛵᛵᲀᲀ r4 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ArrayList arrayList = new ArrayList();
                r5.ᲈᛵᲇᛶ();
                while (r5.ᲇᲈᛱᛵ()) {
                    arrayList.add(Long.valueOf(((Number) r4.ᲈᛵᲇᛶ(r5)).longValue()));
                }
                r5.ᛴᛱᛲᛵ();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            default:
                return new AtomicLong(((Number) r4.ᲈᛵᲇᛶ(r5)).longValue());
        }
    }
}

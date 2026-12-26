package yyds;

import android.util.CloseGuard;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᛱᲁ {
    public final ᛵᛲᛳᛵ ᲈᛵᲇᛶ;
    public final long ᛶᛴᛵᲁ = 300000000000L;
    public final ᛲᛸᲈᲇ ᲇᛲᛲᛳ = new ᛲᛸᲈᲇ(this, ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(), ᲀᛶᛱᛵ.ᲈᛵᲇᛶ, " ConnectionPool connection closer"));
    public final ConcurrentLinkedQueue ᛸᛲᛵᲁ = new ConcurrentLinkedQueue();

    public ᲈᛵᛱᲁ(ᛲᲇᲀᛲ r3) {
        this.ᲈᛵᲇᛶ = r3.ᛸᛲᛵᲁ();
    }

    public final int ᛶᛴᛵᲁ(ᛴᲈᲀᛳ r6, long j) {
        TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
        ArrayList arrayList = r6.ᲇᲈᛱᛵ;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                ᲀᛳᛱᲈ r4 = r6.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ;
                ᛴᛸᲈᲀ r5 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                ᛴᛸᲈᲀ r7 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
                CloseGuard closeGuard = ((ᲁᛷᛴᲈ) reference).ᛶᛴᛵᲁ;
                r7.getClass();
                closeGuard.warnIfOpen();
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    r6.ᛵᛷᛶ = j - this.ᛶᛴᛵᲁ;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}

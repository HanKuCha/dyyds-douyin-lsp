package yyds;

import android.os.Process;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛵᛲᛵ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public boolean ᛷᲈᛸᲀ;
    public short ᲀᛵᛵᲁ;
    public /* synthetic */ Object ᲁᲈᛳᛸ;

    /* JADX WARN: Type inference failed for: r12v5, types: [int, short] */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        long j;
        ᛷᲈᛱᲈ r0 = (ᛷᲈᛱᲈ) this.ᲁᲈᛳᛸ;
        boolean z = this.ᛷᲈᛸᲀ;
        if (!z) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            j = 5000;
        } else {
            if (!z) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-824775999492096L));
                return null;
            }
            j = this.ᲀᛵᛵᲁ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        while (ᲀᛷᛷᛱ.ᛲᲀᛳᛶ(r0)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - ᲈᲈᛵᛸ.ᛶᛴᛵᲁ.get();
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            long j2 = ᛷᛸᛵᛴ.ᛷᲇᛲᛷ() * 60000;
            if (1 <= j2 && j2 <= jCurrentTimeMillis) {
                StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-824492531650560L));
                ᲁᛴᛸᛱ.ᛸᛴᲈᛳ(sb, jCurrentTimeMillis, -824556956160000L);
                sb.append(j2);
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-824591315898368L));
                sb.append(ᛷᛸᛵᛴ.ᛷᲇᛲᛷ());
                String string = sb.toString();
                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, string, -940568317792256L) != 0) {
                    int length = string.length();
                    int i = 0;
                    while (i < length) {
                        int i2 = i + 2000;
                        if (i2 > length) {
                            i2 = length;
                        }
                        String strSubstring = string.substring(i, i2);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i2;
                    }
                }
                AtomicLong atomicLong = ᲈᲈᛵᛸ.ᛶᛴᛵᲁ;
                Process.killProcess(Process.myPid());
                break;
            }
            this.ᲁᲈᛳᛸ = r0;
            this.ᲀᛵᛵᲁ = (int) j;
            this.ᛷᲈᛸᲀ = true;
            Object obj2 = ᛱᲈᛳᛲ.ᛸᛳᛱᛷ(j, this);
            ᛱᲇᛶ r1 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj2 == r1) {
                return r1;
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᲀᛵᛲᛵ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        ᲀᛵᛲᛵ r1 = new ᲀᛵᛲᛵ(2, r3);
        r1.ᲁᲈᛳᛸ = obj;
        return r1;
    }
}

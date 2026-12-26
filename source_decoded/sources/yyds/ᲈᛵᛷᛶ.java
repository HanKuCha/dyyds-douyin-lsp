package yyds;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛵᛷᛶ extends ᛵᲈᲈᛵ {
    public final int ᛲᛲᛸᲈ(int i) {
        return ᛴᛱᛲᛵ().nextInt(i);
    }

    public Random ᛴᛱᛲᛵ() {
        return ThreadLocalRandom.current();
    }

    @Override // yyds.ᛵᲈᲈᛵ
    public final int ᛶᛴᛵᲁ(int i) {
        return (ᛴᛱᛲᛵ().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // yyds.ᛵᲈᲈᛵ
    public final long ᛸᛲᛵᲁ() {
        return ᛴᛱᛲᛵ().nextLong();
    }

    @Override // yyds.ᛵᲈᲈᛵ
    public final int ᲈᛵᲇᛶ() {
        return ᛴᛱᛲᛵ().nextInt();
    }
}

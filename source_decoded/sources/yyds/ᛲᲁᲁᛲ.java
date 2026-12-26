package yyds;

import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᲁᛲ extends ᲈᛵᛷᛶ {
    @Override // yyds.ᛵᲈᲈᛵ
    public final int ᲇᛲᛲᛳ(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // yyds.ᛵᲈᲈᛵ
    public final long ᲇᛸᛵᛶ(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }
}

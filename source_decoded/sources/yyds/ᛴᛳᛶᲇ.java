package yyds;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᛶᲇ implements ThreadFactory {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public /* synthetic */ ᛴᛳᛶᲇ(byte b) {
        this.ᛶᛴᛵᲁ = b;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new Thread(new ᛵᲁᲈᲁ(runnable, (byte) 0), "glide-active-resources");
            case 1:
                return new ᲁᲁᛳᛳ(runnable);
            default:
                return new ᛲᛲᲇᲀ(runnable);
        }
    }
}

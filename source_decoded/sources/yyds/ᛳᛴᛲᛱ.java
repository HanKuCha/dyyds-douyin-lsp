package yyds;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛴᛲᛱ {
    public static final ᛲᛷᛷᲈ ᛶᛴᛵᲁ;
    public static final ᛷᲀᛲᛶ ᛸᛲᛵᲁ;
    public static final ᛷᲀᛲᛶ ᲇᛲᛲᛳ;
    public static final ᛷᲀᛲᛶ ᲇᛸᛵᛶ;
    public static final ᛷᲀᛲᛶ ᲈᛵᲇᛶ;

    static {
        ᛳᛴᛲᛱ r2 = new ᛳᛴᛲᛱ();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(2), new ᲇᛴᛵᛷ((byte) 0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        ᛶᛴᛵᲁ = new ᛲᛷᛷᲈ(threadPoolExecutor, new ᛴᛲᛴᛲ(4, r2, ᛳᛴᛲᛱ.class, "submit", "submit(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Z", 0, (byte) 1));
        ᲈᛵᲇᛶ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 17));
        ᲇᛲᛲᛳ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 18));
        ᛸᛲᛵᲁ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 19));
        ᲇᛸᛵᛶ = new ᛷᲀᛲᛶ(new ᲁᛲᛷᲁ((byte) 20));
    }
}

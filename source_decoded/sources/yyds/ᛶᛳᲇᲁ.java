package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛳᲇᲁ {
    public static final ThreadLocal ᛶᛴᛵᲁ = new ThreadLocal();

    public static ᛵᛵᛱᲁ ᛶᛴᛵᲁ() {
        ThreadLocal threadLocal = ᛶᛴᛵᲁ;
        ᛵᛵᛱᲁ r1 = (ᛵᛵᛱᲁ) threadLocal.get();
        if (r1 != null) {
            return r1;
        }
        ᲁᛴᲀ r2 = new ᲁᛴᲀ(Thread.currentThread());
        threadLocal.set(r2);
        return r2;
    }
}

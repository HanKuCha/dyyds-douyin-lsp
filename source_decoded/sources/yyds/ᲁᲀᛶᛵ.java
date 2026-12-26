package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲀᛶᛵ implements ᛱᛶᛸᲀ {
    public final ThreadLocal ᛴᛱᛲᛵ;

    public ᲁᲀᛶᛵ(ThreadLocal threadLocal) {
        this.ᛴᛱᛲᛵ = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ᲁᲀᛶᛵ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, ((ᲁᲀᛶᛵ) obj).ᛴᛱᛲᛵ);
    }

    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.ᛴᛱᛲᛵ + ')';
    }
}

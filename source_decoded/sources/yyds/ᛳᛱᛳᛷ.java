package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛱᛳᛷ implements Iterable, ᛸᛱᛳᛸ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᛱᛳᛷ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛱᛷᲀᛵ(((Iterable) ((ᛷᲀᛴᛱ) obj).ᛲᛲᛸᲈ).iterator());
            default:
                return new ᛴᛴᲁᲁ((ᛴᲀᲈᲁ) obj);
        }
    }
}

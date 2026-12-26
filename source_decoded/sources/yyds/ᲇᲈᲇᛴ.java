package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲈᲇᛴ implements ᲁᛳᛷᛲ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final Object ᲇᛲᛲᛳ;
    public final ᲀᛸᲁᛱ ᲈᛵᲇᛶ;

    public /* synthetic */ ᲇᲈᲇᛴ(Object obj, ᲀᛸᲁᛱ r2, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲇᛲᛲᛳ = obj;
        this.ᲈᛵᲇᛶ = r2;
    }

    @Override // yyds.ᲁᛳᛷᛲ
    public final Iterator iterator() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛷᲁᲁᛷ(new ᛵᛱᲇᲇ((ᲈᛶᛴᲁ) this.ᲇᛲᛲᛳ), this.ᲈᛵᲇᛶ);
            case 1:
                return new ᛳᛲᛶᛴ(this);
            default:
                return new ᛵᛱᲇᲇ(this);
        }
    }
}

package yyds;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱᲁᛲ implements ᲁᛴᲀᛳ {
    public ᛲᲁᲇᛱ ᛲᛲᛸᲈ;
    public final Context ᛴᛱᛲᛵ;
    public ᛲᛶᛵᛴ ᛸᛳᛱᛷ;
    public final ᛳᛵᛱᛷ ᲁᲈᲁᛶ = new ᛳᛵᛱᛷ(1.0f);

    public ᛶᛱᲁᛲ(Context context) {
        this.ᛴᛱᛲᛵ = context;
    }

    @Override // yyds.ᲁᛴᲀᛳ
    public final ᛱᛶᛸᲀ getKey() {
        return ᛴᛳᛳᛵ.ᲁᛱᲇᛳ;
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᛴᲀᛳ ᛳᲈᲁᛲ(ᛱᛶᛸᲀ r1) {
        return ᛷᛴᛱᲀ.ᲁᛱᲇᛳ(this, r1);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲁᛱᲇᛳ(ᛱᛶᛸᲀ r1) {
        return ᛷᛴᛱᲀ.ᲇᲈᛷᲈ(this, r1);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final Object ᲇᛸᛵᛶ(Object obj, ᛶᲀᲇᲁ r2) {
        return r2.ᛴᛱᛲᛵ(obj, this);
    }

    @Override // yyds.ᲁᲇᛷᛱ
    public final ᲁᲇᛷᛱ ᲇᲀᛴᛸ(ᲁᲇᛷᛱ r1) {
        return ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(this, r1);
    }
}

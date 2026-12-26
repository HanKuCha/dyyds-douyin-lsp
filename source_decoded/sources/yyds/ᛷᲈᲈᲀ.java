package yyds;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲈᲈᲀ extends ᛴᛱᛲᛷ implements ᛵᛱᲈᲀ {
    public ᛶᲀᛸᛱ ᲇᛵᲀᛷ;

    @Override // yyds.ᛵᛱᲈᲀ
    public final void ᛲᛴᲁᛷ(ᛳᛱᛶᲈ r1, ᛷᛲᛱ r2) {
        ᛶᲀᛸᛱ r0 = this.ᲇᛵᲀᛷ;
        if (r0 != null) {
            r0.ᛲᛴᲁᛷ(r1, r2);
        }
    }

    @Override // yyds.ᛴᛱᛲᛷ
    public final ᲀᛳᛴᛷ ᲁᛱᲇᛳ(Context context, boolean z) {
        ᲈᲁᛸᛲ r0 = new ᲈᲁᛸᛲ(context, z);
        r0.setHoverListener(this);
        return r0;
    }

    @Override // yyds.ᛵᛱᲈᲀ
    public final void ᲇᲈᛱᛵ(ᛳᛱᛶᲈ r1, ᛷᛲᛱ r2) {
        ᛶᲀᛸᛱ r0 = this.ᲇᛵᲀᛷ;
        if (r0 != null) {
            r0.ᲇᲈᛱᛵ(r1, r2);
        }
    }
}

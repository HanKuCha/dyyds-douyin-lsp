package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᛸᛸ extends ᲀᛱᲈᛴ {
    public final /* synthetic */ ᛷᲈᲁᛱ ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛶᲀᲇᲁ ᲈᛵᲇᛶ;

    public ᛴᲀᛸᛸ(ᛷᲈᲁᛱ r1, ᛶᲀᲇᲁ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
    }

    @Override // yyds.ᲁᛱᲈᛷ
    public final ᛸᛳᛸᛷ ᛴᛱᛲᛵ(ᛱ r7, List list, long j) {
        ᛷᲈᲁᛱ r2 = this.ᛶᛴᛵᲁ;
        ᛶᛸᲁᛶ r8 = r2.ᲁᲈᛳᛸ;
        r8.ᛴᛱᛲᛵ = r7.getLayoutDirection();
        r8.ᛲᛲᛸᲈ = r7.ᲈᛵᲇᛶ();
        r8.ᲁᲈᲁᛶ = r7.ᲀᛵᛵᲁ();
        boolean z = r7.ᲁᛱᲇᛳ();
        ᛶᲀᲇᲁ r6 = this.ᲈᛵᲇᛶ;
        if (z || r2.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ == null) {
            r2.ᲁᲈᲁᛶ = 0;
            ᛸᛳᛸᛷ r1 = (ᛸᛳᛸᛷ) r6.ᛴᛱᛲᛵ(r8, new ᛴᲁᛸᛵ(j));
            return new ᲁᛷᲇᛸ(r1, r2, r2.ᲁᲈᲁᛶ, r1, (byte) 1);
        }
        r2.ᛸᛳᛱᛷ = 0;
        ᛸᛳᛸᛷ r3 = (ᛸᛳᛸᛷ) r6.ᛴᛱᛲᛵ(r2.ᛶᛲᲁᲀ, new ᛴᲁᛸᛵ(j));
        return new ᲁᛷᲇᛸ(r3, r2, r2.ᛸᛳᛱᛷ, r3, (byte) 0);
    }
}

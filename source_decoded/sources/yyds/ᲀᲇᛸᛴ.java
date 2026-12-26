package yyds;

import android.view.ViewStructure;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲇᛸᛴ extends ᛵᲁᛴᛳ implements ᛴᲇᛷᲁ {
    public final /* synthetic */ ViewStructure ᛲᛲᛸᲈ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲀᲇᛸᛴ(ViewStructure viewStructure) {
        super(4);
        this.ᛲᛲᛸᲈ = viewStructure;
    }

    @Override // yyds.ᛴᲇᛷᲁ
    public final Object ᲀᛵᛵᲁ(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        int iIntValue4 = ((Number) obj4).intValue() - iIntValue2;
        this.ᛲᛲᛸᲈ.setDimens(iIntValue, iIntValue2, 0, 0, iIntValue3 - iIntValue, iIntValue4);
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}

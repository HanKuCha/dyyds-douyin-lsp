package yyds;

import android.graphics.Rect;
import android.view.autofill.AutofillManager;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛳᛷᛳ extends ᛵᲁᛴᛳ implements ᛴᲇᛷᲁ {
    public final /* synthetic */ ᲈᛵᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ int ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛸᛳᛷᛳ(ᲈᛵᛲ r1, int i) {
        super(4);
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = i;
    }

    @Override // yyds.ᛴᲇᛷᲁ
    public final Object ᲀᛵᛵᲁ(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        int iIntValue4 = ((Number) obj4).intValue();
        ᲈᛵᛲ r0 = this.ᛲᛲᛸᲈ;
        ᲁᲀᛵᲀ r1 = r0.ᛴᛱᛲᛵ;
        ((AutofillManager) r1.ᛴᛱᛲᛵ).notifyViewEntered(r0.ᲁᲈᲁᛶ, this.ᲁᲈᲁᛶ, new Rect(iIntValue, iIntValue2, iIntValue3, iIntValue4));
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}

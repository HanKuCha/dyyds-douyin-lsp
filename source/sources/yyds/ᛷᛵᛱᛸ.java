package yyds;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛷᛵᛱᛸ implements ᛱᲀᛶᲁ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛷᛵᛱᛸ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    @Override // yyds.ᛱᲀᛶᲁ
    public final Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛴᛶᛲᲀ r1 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᲁᲀᲁ r0 = (ᛶᲁᲀᲁ) obj2;
                ((Integer) obj3).getClass();
                ᛵᛲᲁᲈ r4 = ᛷᛴᛱᲀ.ᲇᛸᛵᛶ;
                Object obj4 = r0.ᛶᛲᲈᲈ();
                if (obj4 == r1) {
                    obj4 = ᲁᛷᲇ.ᛸᛲᛵᲁ;
                    r0.ᲇᛴᲈᲈ(obj4);
                }
                ᛵᲀᲇᲇ.ᛶᛴᛵᲁ(ᛵᛵᲈᛲ.ᛶᛴᛵᲁ(r4, (PointerInputEventHandler) obj4), r0, 0);
                break;
            case 1:
                ᛶᲁᲀᲁ r3 = (ᛶᲁᲀᲁ) obj2;
                ((Integer) obj3).getClass();
                ᛵᛲᲁᲈ r5 = ᛷᛴᛱᲀ.ᲇᛸᛵᛶ;
                Object obj5 = r3.ᛶᛲᲈᲈ();
                if (obj5 == r1) {
                    obj5 = ᲁᛷᲇ.ᲇᛲᛲᛳ;
                    r3.ᲇᛴᲈᲈ(obj5);
                }
                ᛵᲀᲇᲇ.ᛶᛴᛵᲁ(ᲀᛷᛷᛱ.ᛸᛳᛱᛷ(ᛵᛵᲈᛲ.ᛶᛴᛵᲁ(r5, (PointerInputEventHandler) obj5), ((ᲀᛷᛳᲇ) ((ᛶᛱᛱᲈ) r3.ᲀᛵᛵᲁ(ᛶᛶᛷᛶ.ᛶᛴᛵᲁ)).ᲇᛳᛸᛱ.getValue()).ᛶᛴᛵᲁ), r3, 0);
                break;
            case 2:
                ᛶᲁᲀᲁ r6 = (ᛶᲁᲀᲁ) obj2;
                ((Integer) obj3).getClass();
                ᛵᛲᲁᲈ r7 = ᛷᛴᛱᲀ.ᲇᛸᛵᛶ;
                Object obj6 = r6.ᛶᛲᲈᲈ();
                if (obj6 == r1) {
                    obj6 = ᲁᛷᲇ.ᲈᛵᲇᛶ;
                    r6.ᲇᛴᲈᲈ(obj6);
                }
                ᛵᲀᲇᲇ.ᛶᛴᛵᲁ(ᛵᛵᲈᛲ.ᛶᛴᛵᲁ(r7, (PointerInputEventHandler) obj6), r6, 0);
                break;
            default:
                ᛶᲁᲀᲁ r8 = (ᛶᲁᲀᲁ) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-230820677160960L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-230876511735808L);
                if (!r8.ᛶᛵ(iIntValue & 1, (iIntValue & 17) != 16)) {
                    r8.ᛶᛱᛸᛲ();
                } else {
                    ᲀᛵᛴᛶ.ᛸᛲᛵᲁ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-231696850489344L), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, r8, 6, 262142);
                }
                break;
        }
        return r2;
    }
}

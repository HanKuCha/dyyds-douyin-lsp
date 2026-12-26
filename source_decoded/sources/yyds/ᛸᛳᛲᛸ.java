package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛳᛲᛸ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ ArrayList ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛸᛳᛲᛸ(ArrayList arrayList, byte b) {
        super(1);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = arrayList;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ArrayList arrayList = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᲈᛸᛶ r6 = (ᛵᲈᛸᛶ) obj;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ᛵᲈᛸᛶ.ᛷᲈᛸᲀ(r6, (ᛳᛱ) arrayList.get(i), 0, 0);
                }
                break;
            case 1:
                ᛵᲈᛸᛶ r7 = (ᛵᲈᛸᛶ) obj;
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ᛵᲈᛸᛶ.ᛲᛲᛸᲈ(r7, (ᛳᛱ) arrayList.get(i2), 0, 0);
                }
                break;
            default:
                ᛵᲈᛸᛶ r8 = (ᛵᲈᛸᛶ) obj;
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ᛵᲈᛸᛶ.ᛶᛲᲁᲀ(r8, (ᛳᛱ) arrayList.get(i3), 0, 0);
                }
                break;
        }
        return r1;
    }
}

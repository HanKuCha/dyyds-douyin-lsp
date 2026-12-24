package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᲈᲀᲀ extends ᲇᲀᛱᲁ {
    public final /* synthetic */ ᲁᛲᛵᛲ ᛸᛳᛱᛷ;

    public ᛴᲈᲀᲀ(ᲁᛲᛵᛲ r1) {
        this.ᛸᛳᛱᛷ = r1;
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final void ᛶᛴᛵᲁ(ᛶᲇᛸᛵ r7, ᛳᛵᲁᲈ r8) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-360623178780672L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-360679013355520L);
        super.ᛶᛴᛵᲁ(r7, r8);
        List list = ᲁᲇᲇᛴ.ᛶᛴᛵᲁ;
        ArrayList arrayList = this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-673150769041408L);
        ᛷᛸᛵᛴ r6 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
        String str = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-673176538845184L), null, null, new ᛴᲈᛶᛱ((byte) 17), 30);
        r6.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-15556916285440L);
        ᛷᛸᛵᛴ.ᛲᛸᲇᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[132], str);
        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-348627335122944L));
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final boolean ᲁᲈᲁᛶ(ᛶᲇᛸᛵ r3, ᛳᛵᲁᲈ r4, ᛳᛵᲁᲈ r5) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-360442790154240L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-360498624729088L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-360545869369344L);
        int i = r4.ᲇᛲᛲᛳ();
        int i2 = r5.ᲇᛲᛲᛳ();
        ᲁᛲᛵᛲ r2 = this.ᛸᛳᛱᛷ;
        ArrayList arrayList = r2.ᲈᛵᲇᛶ;
        if (i == -1 || i2 == -1 || i < 0 || i >= arrayList.size() || i2 < 0 || i2 >= arrayList.size()) {
            return false;
        }
        arrayList.add(i2, (ᲀᛲᲇᛸ) arrayList.remove(i));
        r2.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(i, i2);
        return true;
    }
}

package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲈᲀᲀ extends ᲇᲀᛱᲁ {
    public final /* synthetic */ ᲁᛲᛵᛲ ᛸᛳᛱᛷ;

    public ᛴᲈᲀᲀ(ᲁᛲᛵᛲ r1) {
        this.ᛸᛳᛱᛷ = r1;
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final void ᛶᛴᛵᲁ(ᛶᲇᛸᛵ r7, ᛳᛵᲁᲈ r8) {
        super.ᛶᛴᛵᲁ(r7, r8);
        List list = ᲁᲇᲇᛴ.ᛶᛴᛵᲁ;
        ArrayList arrayList = this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ;
        ᛷᛸᛵᛴ r6 = ᛷᛸᛵᛴ.ᛶᛴᛵᲁ;
        String str = ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(arrayList, "|", null, null, new ᛴᲈᛶᛱ((byte) 17), 30);
        r6.getClass();
        ᛷᛸᛵᛴ.ᛲᛸᲇᲇ.ᲇᛲᛲᛳ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[132], str);
        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ("排序已保存");
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final boolean ᲁᲈᲁᛶ(ᛶᲇᛸᛵ r3, ᛳᛵᲁᲈ r4, ᛳᛵᲁᲈ r5) {
        int i = r4.ᲇᛲᛲᛳ();
        int i2 = r5.ᲇᛲᛲᛳ();
        ᲁᛲᛵᛲ r2 = this.ᛸᛳᛱᛷ;
        ArrayList arrayList = r2.ᲈᛵᲇᛶ;
        if (i != -1 && i2 != -1 && i >= 0 && i < arrayList.size() && i2 >= 0 && i2 < arrayList.size()) {
            arrayList.add(i2, (ᲀᛲᲇᛸ) arrayList.remove(i));
            r2.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(i, i2);
            return true;
        }
        return false;
    }
}

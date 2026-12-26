package yyds;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛳᛷᲁᲇ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ List ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᛷᲁᲇ(List list, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = list;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        List<String> list = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return list;
            default:
                for (String str : list) {
                    Iterator it = ᲈᛱᛱᛱ.ᲇᛸᛵᛶ.iterator();
                    while (it.hasNext()) {
                        ((ᲀᛸᲁᛱ) it.next()).ᲁᲈᲁᛶ(str);
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }
}

package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᲇᲇ implements ᲇᛵᛶᲁ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛴᛳᲇᲇ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // yyds.ᲇᛵᛶᲁ
    public final void accept(Object obj) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᛶᲈᛲ r4 = (ᛸᛶᲈᛲ) obj;
                if (r4 == null) {
                    r4 = new ᛸᛶᲈᛲ(-3);
                }
                ((ᛸᛴᲇ) this.ᲈᛵᲇᛶ).ᛵᛸᛵᛴ(r4);
                return;
            default:
                ᛸᛶᲈᛲ r5 = (ᛸᛶᲈᛲ) obj;
                synchronized (ᛱᛵᛴᛳ.ᲇᛲᛲᛳ) {
                    ᛶᲀᲈᛳ r1 = ᛱᛵᛴᛳ.ᛸᛲᛵᲁ;
                    ArrayList arrayList = (ArrayList) r1.get((String) this.ᲈᛵᲇᛶ);
                    if (arrayList == null) {
                        return;
                    }
                    r1.remove((String) this.ᲈᛵᲇᛶ);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((ᲇᛵᛶᲁ) arrayList.get(i)).accept(r5);
                    }
                    return;
                }
        }
    }
}

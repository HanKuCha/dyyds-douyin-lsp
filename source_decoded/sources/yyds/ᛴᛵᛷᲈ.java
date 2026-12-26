package yyds;

import java.util.HashMap;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛴᛵᛷᲈ implements Consumer {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛴᛵᛷᲈ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((HashMap) obj2).remove((String) obj);
                break;
            default:
                ᛶᲇᛴᛸ r2 = (ᛶᲇᛴᛸ) obj2;
                r2.ᛲᛲᛸᲈ.post(new ᛸᲀᛷᛱ(r2, (byte) 3));
                break;
        }
    }
}

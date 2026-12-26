package yyds;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛸᲈᲀ extends ᲀᛲᲁᲈ {
    public final ArrayList ᲇᛲᛲᛳ;
    public Context ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛴᛸᲈᲀ() {
        ᛷᛴᛱᲈ[] r8 = {Build.VERSION.SDK_INT >= 37 ? new ᛸᛲᲇᛵ((byte) 1) : null, new ᛸᛲᲇᛵ(0 == true ? 1 : 0), new ᛱᛱᲁᛵ(ᛴᛳᲇᛱ.ᲇᛸᛵᛶ), new ᛱᛱᲁᛵ(ᛸᛷᛱᛴ.ᛶᛴᛵᲁ), new ᛱᛱᲁᛵ(ᛸᲀᛷ.ᛶᛴᛵᲁ)};
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 5; i++) {
            ᛷᛴᛱᲈ r1 = r8[i];
            if (r1 != null) {
                arrayList.add(r1);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((ᛷᛴᛱᲈ) obj).ᛸᛲᛵᲁ()) {
                arrayList2.add(obj);
            }
        }
        this.ᲇᛲᛲᛳ = arrayList2;
    }
}

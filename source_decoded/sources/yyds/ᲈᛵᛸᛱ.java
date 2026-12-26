package yyds;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᛸᛱ implements ᛲᲈᛶᲁ {
    public final ᲇᛱᛳᛶ ᛶᛴᛵᲁ;
    public final ᛷᲀᛲᛶ ᛸᛲᛵᲁ;
    public Bundle ᲇᛲᛲᛳ;
    public boolean ᲈᛵᲇᛶ;

    public ᲈᛵᛸᛱ(ᲇᛱᛳᛶ r2, ᛷᛵᲇᲁ r3) {
        this.ᛶᛴᛵᲁ = r2;
        this.ᛸᛲᛵᲁ = new ᛷᲀᛲᛶ(new ᛷᲀᛴᛱ(r3, (byte) 22));
    }

    @Override // yyds.ᛲᲈᛶᲁ
    public final Bundle ᛶᛴᛵᲁ() {
        Bundle bundle = ᛸᛴᛷᛷ.ᛲᛲᛸᲈ((ᲇᲀᛶᛲ[]) Arrays.copyOf(new ᲇᲀᛶᛲ[0], 0));
        Bundle bundle2 = this.ᲇᛲᛲᛳ;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        Iterator it = ((ᲁᲀᲇᛴ) this.ᛸᛲᛵᲁ.getValue()).ᲈᛵᲇᛶ.entrySet().iterator();
        if (!it.hasNext()) {
            this.ᲈᛵᲇᛶ = false;
            return bundle;
        }
        Map.Entry entry = (Map.Entry) it.next();
        ((ᛲᛳᛸᛷ) entry.getValue()).getClass();
        throw null;
    }
}

package yyds;

import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲁᛲ {
    public final ArrayList ᛲᛲᛸᲈ = new ArrayList();
    public int ᛴᛱᛲᛵ;
    public final ᲈᛵᲇᛸ ᛶᛴᛵᲁ;
    public final boolean ᛸᛲᛵᲁ;
    public final ᛸᛸᲇᛴ ᲇᛲᛲᛳ;
    public final List ᲇᛸᛵᛶ;
    public final ᛸᛴᲀᲈ ᲈᛵᲇᛶ;

    public ᛳᲁᛲ(ᲈᛵᲇᛸ r1, ᛸᛴᲀᲈ r2, ᛸᛸᲇᛴ r3, boolean z) {
        List<Proxy> listSelect;
        List list;
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = z;
        this.ᲇᛸᛵᛶ = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        ᲀᛳᛱᲈ r4 = r1.ᲁᲈᲁᛶ;
        r3.ᛸᛳᛱᛷ.getClass();
        URI uri = r4.ᛲᛲᛸᲈ();
        if (uri.getHost() == null) {
            list = ᲀᛶᛱᛵ.ᛷᲈᛸᲀ(new Proxy[]{Proxy.NO_PROXY});
        } else {
            try {
                listSelect = r1.ᛲᛲᛸᲈ.select(uri);
            } catch (IllegalArgumentException unused) {
                listSelect = null;
            }
            list = (listSelect == null || listSelect.isEmpty()) ? ᲀᛶᛱᛵ.ᛷᲈᛸᲀ(new Proxy[]{Proxy.NO_PROXY}) : ᲀᛶᛱᛵ.ᲀᛵᛵᲁ(listSelect);
        }
        this.ᲇᛸᛵᛶ = list;
        this.ᛴᛱᛲᛵ = 0;
        this.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ.getClass();
    }

    public final boolean ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ < this.ᲇᛸᛵᛶ.size() || !this.ᛲᛲᛸᲈ.isEmpty();
    }
}

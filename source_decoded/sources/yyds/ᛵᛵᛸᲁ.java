package yyds;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛵᛸᲁ extends ᲇᲁᛸᛶ {
    public final void ᛴᛱᛲᛵ() {
        ᲇᛸᛵᛶ(1);
    }

    @Override // yyds.ᲇᲈᲈᛸ
    public final List ᛶᛴᛵᲁ() throws NoSuchFieldException, NoSuchMethodException {
        ᛷᛵᲁᛶ r0 = this.ᛶᛴᛵᲁ;
        if (r0 == null) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You must provide a configuration to resolve the member use build(configuration).");
            return null;
        }
        List list = ᛵᛸᲁᲇ.ᛴᛱᛲᛵ(this, r0);
        if (!list.isEmpty()) {
            return list;
        }
        ᛵᛸᲁᲇ.ᲁᛵᲀᛵ(this, r0);
        return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᲇᲁᛸᛶ, yyds.ᲇᲈᲈᛸ
    public final Map ᲇᛲᛲᛳ() {
        return super.ᲇᛲᛲᛳ();
    }
}

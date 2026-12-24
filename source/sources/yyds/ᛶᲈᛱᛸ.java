package yyds;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲈᛱᛸ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ String ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᛴᛲᛵ ᛴᛱᛲᛵ;

    public ᛶᲈᛱᛸ(ᛶᛴᛲᛵ r1, String str) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = str;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654240028037120L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654287272677376L);
        ᛶᛴᛲᛵ r0 = this.ᛴᛱᛲᛵ;
        if (r0.ᛸᛴᲈᛳ() instanceof ᛶᛸᛶᛴ) {
            String str3 = this.ᛲᛲᛸᲈ;
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3) && !ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(str2, ".".concat(str3), true)) {
                str2 = str2 + '.' + str3;
            }
            r0.ᛷᲈᛸᲀ(new File(str, str2).getAbsolutePath());
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}

package yyds;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛱᲇᲈ implements ᛲᲇᛶᛲ {
    public final Context ᛶᛴᛵᲁ;
    public final Class ᛸᛲᛵᲁ;
    public final ᛲᲇᛶᛲ ᲇᛲᛲᛳ;
    public final ᛲᲇᛶᛲ ᲈᛵᲇᛶ;

    public ᲀᛱᲇᲈ(Context context, ᛲᲇᛶᛲ r2, ᛲᲇᛶᛲ r3, Class cls) {
        this.ᛶᛴᛵᲁ = context.getApplicationContext();
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = cls;
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final ᲀᛱᛸᛷ ᛶᛴᛵᲁ(Object obj, int i, int i2, ᛲᛷᛴᛶ r14) {
        Uri uri = (Uri) obj;
        return new ᲀᛱᛸᛷ(new ᲇᛸᛷᛳ(uri), new ᛵᛸᛶᲈ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ, uri, i, i2, r14, this.ᛸᛲᛵᲁ));
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final boolean ᲈᛵᲇᛶ(Object obj) {
        return ᛱᲈᛳᛲ.ᲈᛶᛱᛳ((Uri) obj);
    }
}

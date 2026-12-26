package okhttp3.internal.platform;

import android.content.Context;
import java.util.List;
import yyds.ᛴᛸᲈᲀ;
import yyds.ᛶᛳᛲᲇ;
import yyds.ᛶᛸᲇᲈ;
import yyds.ᲀᛲᲁᲈ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class PlatformInitializer implements ᛶᛸᲇᲈ {
    @Override // yyds.ᛶᛸᲇᲈ
    public final List ᛶᛴᛵᲁ() {
        return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛶᛸᲇᲈ
    public final Object ᲈᛵᲇᛶ(Context context) {
        ᛴᛸᲈᲀ r0 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
        ᛴᛸᲈᲀ r1 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
        if (r1 == null) {
            r1 = null;
        }
        if (r1 != null) {
            r1.ᲈᛵᲇᛶ = context;
        }
        return ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
    }
}

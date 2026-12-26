package yyds;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᲁ implements ᛲᲇᛶᛲ {
    public static final Set ᲈᛵᲇᛶ = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    public final ᛲᲇᛶᛲ ᛶᛴᛵᲁ;

    public ᛵᛶᲁ(ᛲᲇᛶᛲ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final ᲀᛱᛸᛷ ᛶᛴᛵᲁ(Object obj, int i, int i2, ᛲᛷᛴᛶ r5) {
        return this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(new ᲀᲈᛷᲇ(((Uri) obj).toString()), i, i2, r5);
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final boolean ᲈᛵᲇᛶ(Object obj) {
        return ᲈᛵᲇᛶ.contains(((Uri) obj).getScheme());
    }
}

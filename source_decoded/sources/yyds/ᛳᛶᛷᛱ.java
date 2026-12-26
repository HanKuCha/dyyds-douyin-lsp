package yyds;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᛷᛱ implements ᛲᲇᛶᛲ {
    public static final Set ᲈᛵᲇᛶ = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));
    public final ᛵᛵᲈ ᛶᛴᛵᲁ;

    public ᛳᛶᛷᛱ(ᛵᛵᲈ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final ᲀᛱᛸᛷ ᛶᛴᛵᲁ(Object obj, int i, int i2, ᛲᛷᛴᛶ r6) {
        ᛴᛴᲁᛲ r7;
        Uri uri = (Uri) obj;
        ᲇᛸᛷᛳ r5 = new ᲇᛸᛷᛳ(uri);
        ᛵᛵᲈ r2 = this.ᛶᛴᛵᲁ;
        switch (r2.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r7 = new ᛳᛶᲁᛷ(r2.ᛲᛲᛸᲈ, uri, r2.ᲁᲈᲁᛶ, (byte) 0);
                break;
            case 1:
                r7 = new ᛳᛶᲁᛷ(r2.ᛲᛲᛸᲈ, uri, r2.ᲁᲈᲁᛶ, (byte) 1);
                break;
            default:
                r7 = new ᲀᛱᲈᛳ(r2.ᛲᛲᛸᲈ, uri, r2.ᲁᲈᲁᛶ);
                break;
        }
        return new ᲀᛱᛸᛷ(r5, r7);
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final boolean ᲈᛵᲇᛶ(Object obj) {
        return ᲈᛵᲇᛶ.contains(((Uri) obj).getScheme());
    }
}

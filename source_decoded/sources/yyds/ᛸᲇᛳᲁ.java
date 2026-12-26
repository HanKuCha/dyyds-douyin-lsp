package yyds;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲇᛳᲁ implements ᛵᛷᛱᛲ {
    public final List ᲈᛵᲇᛶ;

    public ᛸᲇᛳᲁ(ᛵᛷᛱᛲ... r2) {
        if (r2.length != 0) {
            this.ᲈᛵᲇᛶ = Arrays.asList(r2);
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("MultiTransformation must contain at least one Transformation");
            throw null;
        }
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final boolean equals(Object obj) {
        if (obj instanceof ᛸᲇᛳᲁ) {
            return this.ᲈᛵᲇᛶ.equals(((ᛸᲇᛳᲁ) obj).ᲈᛵᲇᛶ);
        }
        return false;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode();
    }

    @Override // yyds.ᛵᛷᛱᛲ
    public final ᛳᛶᛴᲁ ᛶᛴᛵᲁ(Context context, ᛳᛶᛴᲁ r5, int i, int i2) {
        Iterator it = this.ᲈᛵᲇᛶ.iterator();
        ᛳᛶᛴᲁ r0 = r5;
        while (it.hasNext()) {
            ᛳᛶᛴᲁ r1 = ((ᛵᛷᛱᛲ) it.next()).ᛶᛴᛵᲁ(context, r0, i, i2);
            if (r0 != null && !r0.equals(r5) && !r0.equals(r1)) {
                r0.ᲇᛸᛵᛶ();
            }
            r0 = r1;
        }
        return r0;
    }

    @Override // yyds.ᲀᛱᲀᲀ
    public final void ᲈᛵᲇᛶ(MessageDigest messageDigest) {
        Iterator it = this.ᲈᛵᲇᛶ.iterator();
        while (it.hasNext()) {
            ((ᛵᛷᛱᛲ) it.next()).ᲈᛵᲇᛶ(messageDigest);
        }
    }
}

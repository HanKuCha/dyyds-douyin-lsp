package yyds;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲈᲁᛶ implements ᛲᲈᛶᲁ {
    public final LinkedHashSet ᛶᛴᛵᲁ = new LinkedHashSet();

    public ᛶᲈᲁᛶ(ᲇᛱᛳᛶ r2) {
        r2.ᛶᛱᛸᛲ("androidx.savedstate.Restarter", this);
    }

    @Override // yyds.ᛲᲈᛶᲁ
    public final Bundle ᛶᛴᛵᲁ() {
        Bundle bundle = ᛸᛴᛷᛷ.ᛲᛲᛸᲈ((ᲇᲀᛶᛲ[]) Arrays.copyOf(new ᲇᲀᛶᛲ[0], 0));
        List list = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(this.ᛶᛴᛵᲁ);
        bundle.putStringArrayList("classes_to_restore", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
        return bundle;
    }
}

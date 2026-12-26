package yyds;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛶᛲᛴ {
    public static final Pattern ᲈᛵᲇᛶ = Pattern.compile("\\s*,\\s*");
    public final List ᛶᛴᛵᲁ;

    public ᲈᛶᛲᛴ(ArrayList arrayList) {
        this.ᛶᛴᛵᲁ = Collections.unmodifiableList(arrayList);
    }

    public final String toString() {
        return "[" + ᛵᛳᲁᲈ.ᲇᲈᛱᛵ(",", "", this.ᛶᛴᛵᲁ) + "]";
    }
}

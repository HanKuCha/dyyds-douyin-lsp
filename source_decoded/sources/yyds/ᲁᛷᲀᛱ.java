package yyds;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᛷᲀᛱ {
    public static final List ᛶᛴᛵᲁ;

    static {
        boolean z;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        if (!z) {
            ᛶᛴᛵᲁ = Collections.EMPTY_LIST;
            return;
        }
        new ᛳᛸᲇᛲ(Date.class, (byte) 0);
        new ᛳᛸᲇᛲ(Timestamp.class, (byte) 1);
        ᛶᛴᛵᲁ = Collections.unmodifiableList(Arrays.asList(ᛴᛲᛶᲇ.ᲈᛵᲇᛶ, ᲁᲈᛶᲀ.ᲈᛵᲇᛶ, ᛶᛷᛷᲁ.ᲈᛵᲇᛶ));
    }
}

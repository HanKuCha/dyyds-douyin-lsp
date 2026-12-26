package yyds;

import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲀᛲᲁᲈ {
    public static volatile ᛴᛸᲈᲀ ᛶᛴᛵᲁ;

    static {
        try {
            for (Map.Entry entry : ᛸᛴᲈᛶ.ᲈᛵᲇᛶ.entrySet()) {
                ᛸᛴᲈᛶ.ᛶᛴᛵᲁ((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (RuntimeException e) {
            System.err.println("Possibly running android unit test without robolectric");
            e.printStackTrace();
        } catch (UnsatisfiedLinkError e2) {
            System.err.println("Possibly running android unit test without robolectric");
            e2.printStackTrace();
        }
        ᛶᛴᛵᲁ = new ᛴᛸᲈᲀ();
        Logger.getLogger(ᛷᛳᛱᲁ.class.getName());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}

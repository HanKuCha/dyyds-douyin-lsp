package yyds;

import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᲇᛵᛴ {
    public static final Logger ᛶᛴᛵᲁ = Logger.getLogger("okio.Okio");

    public static final boolean ᛶᛴᛵᲁ(AssertionError assertionError) {
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }
}

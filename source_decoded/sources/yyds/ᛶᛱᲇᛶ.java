package yyds;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱᲇᛶ {
    public static final ᛶᛱᲇᛶ ᲇᛲᛲᛳ;
    public static final ᛶᛱᲇᛶ ᲈᛵᲇᛶ;
    public final CancellationException ᛶᛴᛵᲁ;

    static {
        if (ᲇᲀᛵᛴ.ᛸᛳᛱᛷ) {
            ᲇᛲᛲᛳ = null;
            ᲈᛵᲇᛶ = null;
        } else {
            ᲇᛲᛲᛳ = new ᛶᛱᲇᛶ(false, null);
            ᲈᛵᲇᛶ = new ᛶᛱᲇᛶ(true, null);
        }
    }

    public ᛶᛱᲇᛶ(boolean z, CancellationException cancellationException) {
        this.ᛶᛴᛵᲁ = cancellationException;
    }
}

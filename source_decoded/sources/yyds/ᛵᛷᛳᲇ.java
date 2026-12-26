package yyds;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛷᛳᲇ extends IOException {
    public final String ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;

    public ᛵᛷᛳᲇ(String str, int i, String str2) {
        super(str);
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = str2;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        Locale locale = Locale.US;
        return super.getMessage() + " (" + this.ᛴᛱᛲᛵ + " " + this.ᛲᛲᛸᲈ + ")";
    }
}

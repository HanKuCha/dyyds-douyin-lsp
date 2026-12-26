package yyds;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᛶᛵᛷ {
    public static volatile Charset ᛲᛲᛸᲈ;
    public static volatile Charset ᛴᛱᛲᛵ;
    public static final Charset ᛶᛴᛵᲁ = Charset.forName("UTF-8");
    public static final Charset ᛸᛲᛵᲁ;
    public static final Charset ᲇᛲᛲᛳ;
    public static final Charset ᲇᛸᛵᛶ;
    public static final Charset ᲈᛵᲇᛶ;

    static {
        Charset.forName("UTF-16");
        ᲈᛵᲇᛶ = Charset.forName("UTF-16BE");
        ᲇᛲᛲᛳ = Charset.forName("UTF-16LE");
        ᛸᛲᛵᲁ = Charset.forName("US-ASCII");
        ᲇᛸᛵᛶ = Charset.forName("ISO-8859-1");
    }
}

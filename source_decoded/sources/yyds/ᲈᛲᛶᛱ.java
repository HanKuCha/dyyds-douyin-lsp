package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public interface ᲈᛲᛶᛱ {
    String getName();

    void ᛲᛲᛸᲈ(String str);

    void ᛴᛱᛲᛵ(String str, Object... objArr);

    void ᛶᛲᲁᲀ(String str);

    void ᛶᛴᛵᲁ(ᛳᛷᲈᛵ r1, Boolean bool);

    boolean ᛷᲈᛸᲀ();

    boolean ᛸᛲᛵᲁ();

    boolean ᛸᛳᛱᛷ();

    default boolean ᲀᛵᛵᲁ(int i) {
        char c;
        String str;
        if (i == 1) {
            c = '(';
        } else if (i == 2) {
            c = 30;
        } else if (i == 3) {
            c = 20;
        } else if (i == 4) {
            c = '\n';
        } else {
            if (i != 5) {
                throw null;
            }
            c = 0;
        }
        if (c == 0) {
            return ᲁᛱᲇᛳ();
        }
        if (c == '\n') {
            return ᛸᛲᛵᲁ();
        }
        if (c == 20) {
            return ᛷᲈᛸᲀ();
        }
        if (c == 30) {
            return ᲇᛲᛲᛳ();
        }
        if (c == '(') {
            return ᛸᛳᛱᛷ();
        }
        if (i == 1) {
            str = "ERROR";
        } else if (i == 2) {
            str = "WARN";
        } else if (i == 3) {
            str = "INFO";
        } else if (i != 4) {
            str = i != 5 ? "null" : "TRACE";
        } else {
            str = "DEBUG";
        }
        throw new IllegalArgumentException("Level [" + str + "] not recognized.");
    }

    boolean ᲁᛱᲇᛳ();

    void ᲁᲈᛳᛸ(String str);

    void ᲁᲈᲁᛶ(String str);

    boolean ᲇᛲᛲᛳ();

    void ᲇᛸᛵᛶ(String str, Throwable th);

    void ᲈᛵᲇᛶ(String str, Object... objArr);
}

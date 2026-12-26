package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲁᛵᛶᛵ {
    public static final ᛵᛳᛲᛵ ᛶᛴᛵᲁ = new ᛵᛳᛲᛵ(151);

    public static ᲁᛱᛴᛵ ᛶᛴᛵᲁ(String str) {
        return (ᲁᛱᛴᛵ) ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(str);
    }

    public static ᲁᛱᛴᛵ ᲇᛲᛲᛳ() {
        ᲁᛱᛴᛵ r1 = ᛶᛴᛵᲁ("android.permission.READ_MEDIA_AUDIO");
        if (r1 != null) {
            return r1;
        }
        ᛱᛲᛷᛶ r2 = new ᛱᛲᛷᛶ();
        ᛶᛴᛵᲁ.ᲇᛲᛲᛳ("android.permission.READ_MEDIA_AUDIO", r2);
        return r2;
    }

    public static ᲁᛱᛴᛵ ᲈᛵᲇᛶ() {
        ᲁᛱᛴᛵ r1 = ᛶᛴᛵᲁ("android.permission.READ_EXTERNAL_STORAGE");
        if (r1 != null) {
            return r1;
        }
        ᲁᛳᛵᛳ r2 = new ᲁᛳᛵᛳ();
        ᛶᛴᛵᲁ.ᲇᛲᛲᛳ("android.permission.READ_EXTERNAL_STORAGE", r2);
        return r2;
    }
}

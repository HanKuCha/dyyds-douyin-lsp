package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲈᛲᛳ {
    public static final ᛴᲈᛲᛳ ᛲᛲᛸᲈ;
    public static final ᛴᲈᛲᛳ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᛴᲈᛲᛳ[] ᛸᛳᛱᛷ;
    public static final ᛴᲈᛲᛳ ᲁᲈᲁᛶ;

    static {
        ᛴᲈᛲᛳ r0 = new ᛴᲈᛲᛳ("PREFER_ARGB_8888", 0);
        ᛴᛱᛲᛵ = r0;
        ᛴᲈᛲᛳ r1 = new ᛴᲈᛲᛳ("PREFER_RGB_565", 1);
        ᛲᛲᛸᲈ = r1;
        ᛸᛳᛱᛷ = new ᛴᲈᛲᛳ[]{r0, r1};
        ᲁᲈᲁᛶ = r0;
    }

    public static ᛴᲈᛲᛳ valueOf(String str) {
        return (ᛴᲈᛲᛳ) Enum.valueOf(ᛴᲈᛲᛳ.class, str);
    }

    public static ᛴᲈᛲᛳ[] values() {
        return (ᛴᲈᛲᛳ[]) ᛸᛳᛱᛷ.clone();
    }
}

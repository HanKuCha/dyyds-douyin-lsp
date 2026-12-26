package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᛵᛸ {
    public static final ᛱᛳᛵᛸ ᛲᛲᛸᲈ;
    public static final ᛱᛳᛵᛸ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᛱᛳᛵᛸ[] ᲁᲈᲁᛶ;

    static {
        ᛱᛳᛵᛸ r0 = new ᛱᛳᛵᛸ("On", 0);
        ᛴᛱᛲᛵ = r0;
        ᛱᛳᛵᛸ r1 = new ᛱᛳᛵᛸ("Off", 1);
        ᛲᛲᛸᲈ = r1;
        ᲁᲈᲁᛶ = new ᛱᛳᛵᛸ[]{r0, r1, new ᛱᛳᛵᛸ("Indeterminate", 2)};
    }

    public static ᛱᛳᛵᛸ valueOf(String str) {
        return (ᛱᛳᛵᛸ) Enum.valueOf(ᛱᛳᛵᛸ.class, str);
    }

    public static ᛱᛳᛵᛸ[] values() {
        return (ᛱᛳᛵᛸ[]) ᲁᲈᲁᛶ.clone();
    }
}

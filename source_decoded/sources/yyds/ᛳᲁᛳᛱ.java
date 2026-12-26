package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲁᛳᛱ {
    public static final /* synthetic */ ᛳᲁᛳᛱ[] ᛲᛲᛸᲈ;
    public static final ᛳᲁᛳᛱ ᛴᛱᛲᛵ;

    /* JADX INFO: Fake field, exist only in values array */
    ᛳᲁᛳᛱ EF0;

    static {
        ᛳᲁᛳᛱ r0 = new ᛳᲁᛳᛱ("SRGB", 0);
        ᛳᲁᛳᛱ r1 = new ᛳᲁᛳᛱ("DISPLAY_P3", 1);
        ᛴᛱᛲᛵ = r1;
        ᛲᛲᛸᲈ = new ᛳᲁᛳᛱ[]{r0, r1};
    }

    public static ᛳᲁᛳᛱ valueOf(String str) {
        return (ᛳᲁᛳᛱ) Enum.valueOf(ᛳᲁᛳᛱ.class, str);
    }

    public static ᛳᲁᛳᛱ[] values() {
        return (ᛳᲁᛳᛱ[]) ᛲᛲᛸᲈ.clone();
    }
}

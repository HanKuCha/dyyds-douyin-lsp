package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᲁᛸ {
    public static final ᛴᛳᲁᛸ ᛲᛲᛸᲈ;
    public static final ᛴᛳᲁᛸ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᛴᛳᲁᛸ[] ᛸᛳᛱᛷ;
    public static final ᛴᛳᲁᛸ ᲁᲈᲁᛶ;

    static {
        ᛴᛳᲁᛸ r0 = new ᛴᛳᲁᛸ("Initial", 0);
        ᛴᛱᛲᛵ = r0;
        ᛴᛳᲁᛸ r1 = new ᛴᛳᲁᛸ("Main", 1);
        ᛲᛲᛸᲈ = r1;
        ᛴᛳᲁᛸ r2 = new ᛴᛳᲁᛸ("Final", 2);
        ᲁᲈᲁᛶ = r2;
        ᛸᛳᛱᛷ = new ᛴᛳᲁᛸ[]{r0, r1, r2};
    }

    public static ᛴᛳᲁᛸ valueOf(String str) {
        return (ᛴᛳᲁᛸ) Enum.valueOf(ᛴᛳᲁᛸ.class, str);
    }

    public static ᛴᛳᲁᛸ[] values() {
        return (ᛴᛳᲁᛸ[]) ᛸᛳᛱᛷ.clone();
    }
}

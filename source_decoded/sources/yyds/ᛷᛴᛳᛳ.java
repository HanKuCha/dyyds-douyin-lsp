package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛴᛳᛳ {
    public static final ᛷᛴᛳᛳ ᛲᛲᛸᲈ;
    public static final ᛷᛴᛳᛳ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᛷᛴᛳᛳ[] ᛸᛳᛱᛷ;
    public static final ᛷᛴᛳᛳ ᲁᲈᲁᛶ;

    static {
        ᛷᛴᛳᛳ r0 = new ᛷᛴᛳᛳ("NOT_ALPHA", 0);
        ᛴᛱᛲᛵ = r0;
        ᛷᛴᛳᛳ r1 = new ᛷᛴᛳᛳ("SUPPORTED", 1);
        ᛲᛲᛸᲈ = r1;
        ᛷᛴᛳᛳ r2 = new ᛷᛴᛳᛳ("UNSUPPORTED", 2);
        ᲁᲈᲁᛶ = r2;
        ᛸᛳᛱᛷ = new ᛷᛴᛳᛳ[]{r0, r1, r2};
    }

    public static ᛷᛴᛳᛳ valueOf(String str) {
        return (ᛷᛴᛳᛳ) Enum.valueOf(ᛷᛴᛳᛳ.class, str);
    }

    public static ᛷᛴᛳᛳ[] values() {
        return (ᛷᛴᛳᛳ[]) ᛸᛳᛱᛷ.clone();
    }
}

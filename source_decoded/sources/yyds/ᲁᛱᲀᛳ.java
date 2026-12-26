package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛱᲀᛳ {
    public static final ᲁᛱᲀᛳ ᛲᛲᛸᲈ;
    public static final ᲁᛱᲀᛳ ᛴᛱᛲᛵ;
    public static final ᲁᛱᲀᛳ ᛸᛳᛱᛷ;
    public static final /* synthetic */ ᲁᛱᲀᛳ[] ᲀᛵᛵᲁ;
    public static final ᲁᛱᲀᛳ ᲁᲈᲁᛶ;

    static {
        ᲁᛱᲀᛳ r0 = new ᲁᛱᲀᛳ("IMMEDIATE", 0);
        ᛴᛱᛲᛵ = r0;
        ᲁᛱᲀᛳ r1 = new ᲁᛱᲀᛳ("HIGH", 1);
        ᛲᛲᛸᲈ = r1;
        ᲁᛱᲀᛳ r2 = new ᲁᛱᲀᛳ("NORMAL", 2);
        ᲁᲈᲁᛶ = r2;
        ᲁᛱᲀᛳ r3 = new ᲁᛱᲀᛳ("LOW", 3);
        ᛸᛳᛱᛷ = r3;
        ᲀᛵᛵᲁ = new ᲁᛱᲀᛳ[]{r0, r1, r2, r3};
    }

    public static ᲁᛱᲀᛳ valueOf(String str) {
        return (ᲁᛱᲀᛳ) Enum.valueOf(ᲁᛱᲀᛳ.class, str);
    }

    public static ᲁᛱᲀᛳ[] values() {
        return (ᲁᛱᲀᛳ[]) ᲀᛵᛵᲁ.clone();
    }
}

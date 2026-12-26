package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᛳᛷ {
    public static final ᛴᲀᛳᛷ ᛲᛲᛸᲈ;
    public static final ᛴᲀᛳᛷ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᛴᲀᛳᛷ[] ᲁᲈᲁᛶ;

    static {
        ᛴᲀᛳᛷ r0 = new ᛴᲀᛳᛷ("DEFERRED", 0);
        ᛴᛱᛲᛵ = r0;
        ᛴᲀᛳᛷ r1 = new ᛴᲀᛳᛷ("IMMEDIATE", 1);
        ᛲᛲᛸᲈ = r1;
        ᲁᲈᲁᛶ = new ᛴᲀᛳᛷ[]{r0, r1, new ᛴᲀᛳᛷ("EXCLUSIVE", 2)};
    }

    public static ᛴᲀᛳᛷ valueOf(String str) {
        return (ᛴᲀᛳᛷ) Enum.valueOf(ᛴᲀᛳᛷ.class, str);
    }

    public static ᛴᲀᛳᛷ[] values() {
        return (ᛴᲀᛳᛷ[]) ᲁᲈᲁᛶ.clone();
    }
}

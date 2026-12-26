package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲀᛴᛷ {
    public static final ᛳᲀᛴᛷ ᛲᛲᛸᲈ;
    public static final ᛳᲀᛴᛷ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᛳᲀᛴᛷ[] ᛸᛳᛱᛷ;
    public static final ᛳᲀᛴᛷ ᲁᲈᲁᛶ;

    static {
        ᛳᲀᛴᛷ r0 = new ᛳᲀᛴᛷ("NO_OP", 0);
        ᛴᛱᛲᛵ = r0;
        ᛳᲀᛴᛷ r1 = new ᛳᲀᛴᛷ("ADD", 1);
        ᛲᛲᛸᲈ = r1;
        ᛳᲀᛴᛷ r2 = new ᛳᲀᛴᛷ("REMOVE", 2);
        ᲁᲈᲁᛶ = r2;
        ᛸᛳᛱᛷ = new ᛳᲀᛴᛷ[]{r0, r1, r2};
    }

    public static ᛳᲀᛴᛷ valueOf(String str) {
        return (ᛳᲀᛴᛷ) Enum.valueOf(ᛳᲀᛴᛷ.class, str);
    }

    public static ᛳᲀᛴᛷ[] values() {
        return (ᛳᲀᛴᛷ[]) ᛸᛳᛱᛷ.clone();
    }
}

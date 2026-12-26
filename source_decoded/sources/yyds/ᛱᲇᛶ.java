package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲇᛶ {
    public static final ᛱᲇᛶ ᛲᛲᛸᲈ;
    public static final ᛱᲇᛶ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᛱᲇᛶ[] ᛸᛳᛱᛷ;
    public static final ᛱᲇᛶ ᲁᲈᲁᛶ;

    static {
        ᛱᲇᛶ r0 = new ᛱᲇᛶ("COROUTINE_SUSPENDED", 0);
        ᛴᛱᛲᛵ = r0;
        ᛱᲇᛶ r1 = new ᛱᲇᛶ("UNDECIDED", 1);
        ᛲᛲᛸᲈ = r1;
        ᛱᲇᛶ r2 = new ᛱᲇᛶ("RESUMED", 2);
        ᲁᲈᲁᛶ = r2;
        ᛸᛳᛱᛷ = new ᛱᲇᛶ[]{r0, r1, r2};
    }

    public static ᛱᲇᛶ valueOf(String str) {
        return (ᛱᲇᛶ) Enum.valueOf(ᛱᲇᛶ.class, str);
    }

    public static ᛱᲇᛶ[] values() {
        return (ᛱᲇᛶ[]) ᛸᛳᛱᛷ.clone();
    }
}

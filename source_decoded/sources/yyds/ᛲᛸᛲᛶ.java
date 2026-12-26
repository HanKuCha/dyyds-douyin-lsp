package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛸᛲᛶ {
    public static final ᛲᛸᛲᛶ ᛲᛲᛸᲈ;
    public static final ᛲᛸᛲᛶ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᛲᛸᛲᛶ[] ᛸᛳᛱᛷ;
    public static final ᛲᛸᛲᛶ ᲁᲈᲁᛶ;

    static {
        ᛲᛸᛲᛶ r0 = new ᛲᛸᛲᛶ("ContinueTraversal", 0);
        ᛴᛱᛲᛵ = r0;
        ᛲᛸᛲᛶ r1 = new ᛲᛸᛲᛶ("SkipSubtreeAndContinueTraversal", 1);
        ᛲᛲᛸᲈ = r1;
        ᛲᛸᛲᛶ r2 = new ᛲᛸᛲᛶ("CancelTraversal", 2);
        ᲁᲈᲁᛶ = r2;
        ᛸᛳᛱᛷ = new ᛲᛸᛲᛶ[]{r0, r1, r2};
    }

    public static ᛲᛸᛲᛶ valueOf(String str) {
        return (ᛲᛸᛲᛶ) Enum.valueOf(ᛲᛸᛲᛶ.class, str);
    }

    public static ᛲᛸᛲᛶ[] values() {
        return (ᛲᛸᛲᛶ[]) ᛸᛳᛱᛷ.clone();
    }
}

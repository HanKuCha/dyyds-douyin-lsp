package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲀᲀᛶ {
    public static final ᛱᲀᲀᛶ ᛲᛲᛸᲈ;
    public static final ᛱᲀᲀᛶ ᛴᛱᛲᛵ;
    public static final ᛱᲀᲀᛶ ᛸᛳᛱᛷ;
    public static final /* synthetic */ ᛱᲀᲀᛶ[] ᲀᛵᛵᲁ;
    public static final ᛱᲀᲀᛶ ᲁᲈᲁᛶ;

    /* JADX INFO: Fake field, exist only in values array */
    ᛱᲀᲀᛶ EF0;

    static {
        ᛱᲀᲀᛶ r0 = new ᛱᲀᲀᛶ("Invalid", 0);
        ᛱᲀᲀᛶ r1 = new ᛱᲀᲀᛶ("Cancelled", 1);
        ᛴᛱᛲᛵ = r1;
        ᛱᲀᲀᛶ r2 = new ᛱᲀᲀᛶ("InitialPending", 2);
        ᛱᲀᲀᛶ r3 = new ᛱᲀᲀᛶ("RecomposePending", 3);
        ᛲᛲᛸᲈ = r3;
        ᛱᲀᲀᛶ r4 = new ᛱᲀᲀᛶ("Recomposing", 4);
        ᲁᲈᲁᛶ = r4;
        ᛱᲀᲀᛶ r5 = new ᛱᲀᲀᛶ("ApplyPending", 5);
        ᛸᛳᛱᛷ = r5;
        ᲀᛵᛵᲁ = new ᛱᲀᲀᛶ[]{r0, r1, r2, r3, r4, r5, new ᛱᲀᲀᛶ("Applied", 6)};
    }

    public static ᛱᲀᲀᛶ valueOf(String str) {
        return (ᛱᲀᲀᛶ) Enum.valueOf(ᛱᲀᲀᛶ.class, str);
    }

    public static ᛱᲀᲀᛶ[] values() {
        return (ᛱᲀᲀᛶ[]) ᲀᛵᛵᲁ.clone();
    }
}

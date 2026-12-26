package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛱᲇᲇ {
    public static final ᲀᛱᲇᲇ ᛲᛲᛸᲈ;
    public static final ᲀᛱᲇᲇ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᲀᛱᲇᲇ[] ᛸᛳᛱᛷ;
    public static final ᲀᛱᲇᲇ ᲁᲈᲁᛶ;

    static {
        ᲀᛱᲇᲇ r0 = new ᲀᛱᲇᲇ("PreEnter", 0);
        ᛴᛱᛲᛵ = r0;
        ᲀᛱᲇᲇ r1 = new ᲀᛱᲇᲇ("Visible", 1);
        ᛲᛲᛸᲈ = r1;
        ᲀᛱᲇᲇ r2 = new ᲀᛱᲇᲇ("PostExit", 2);
        ᲁᲈᲁᛶ = r2;
        ᛸᛳᛱᛷ = new ᲀᛱᲇᲇ[]{r0, r1, r2};
    }

    public static ᲀᛱᲇᲇ valueOf(String str) {
        return (ᲀᛱᲇᲇ) Enum.valueOf(ᲀᛱᲇᲇ.class, str);
    }

    public static ᲀᛱᲇᲇ[] values() {
        return (ᲀᛱᲇᲇ[]) ᛸᛳᛱᛷ.clone();
    }
}

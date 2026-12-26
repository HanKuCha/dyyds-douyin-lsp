package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᲇᲈ {
    public static final ᲈᛵᲇᲈ ᛲᛲᛸᲈ;
    public static final ᲈᛵᲇᲈ ᛴᛱᛲᛵ;
    public static final ᲈᛵᲇᲈ ᛸᛳᛱᛷ;
    public static final /* synthetic */ ᲈᛵᲇᲈ[] ᲀᛵᛵᲁ;
    public static final ᲈᛵᲇᲈ ᲁᲈᲁᛶ;

    static {
        ᲈᛵᲇᲈ r0 = new ᲈᛵᲇᲈ("WRITTEN", 0);
        ᛴᛱᛲᛵ = r0;
        ᲈᛵᲇᲈ r1 = new ᲈᛵᲇᲈ("UNSUPPORTED", 1);
        ᛲᛲᛸᲈ = r1;
        ᲈᛵᲇᲈ r2 = new ᲈᛵᲇᲈ("REJECTED", 2);
        ᲁᲈᲁᛶ = r2;
        ᲈᛵᲇᲈ r3 = new ᲈᛵᲇᲈ("FAILED", 3);
        ᛸᛳᛱᛷ = r3;
        ᲀᛵᛵᲁ = new ᲈᛵᲇᲈ[]{r0, r1, r2, r3};
    }

    public static ᲈᛵᲇᲈ valueOf(String str) {
        return (ᲈᛵᲇᲈ) Enum.valueOf(ᲈᛵᲇᲈ.class, str);
    }

    public static ᲈᛵᲇᲈ[] values() {
        return (ᲈᛵᲇᲈ[]) ᲀᛵᛵᲁ.clone();
    }
}

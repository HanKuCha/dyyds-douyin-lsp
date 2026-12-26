package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛸᲇᲁ {
    public static final ᲇᛸᲇᲁ ᛲᛲᛸᲈ;
    public static final ᲇᛸᲇᲁ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᲇᛸᲇᲁ[] ᛸᛳᛱᛷ;
    public static final ᲇᛸᲇᲁ ᲁᲈᲁᛶ;

    static {
        ᲇᛸᲇᲁ r0 = new ᲇᛸᲇᲁ("Active", 0);
        ᛴᛱᛲᛵ = r0;
        ᲇᛸᲇᲁ r1 = new ᲇᛸᲇᲁ("ActiveParent", 1);
        ᛲᛲᛸᲈ = r1;
        ᲇᛸᲇᲁ r2 = new ᲇᛸᲇᲁ("Captured", 2);
        ᲇᛸᲇᲁ r3 = new ᲇᛸᲇᲁ("Inactive", 3);
        ᲁᲈᲁᛶ = r3;
        ᛸᛳᛱᛷ = new ᲇᛸᲇᲁ[]{r0, r1, r2, r3};
    }

    public static ᲇᛸᲇᲁ valueOf(String str) {
        return (ᲇᛸᲇᲁ) Enum.valueOf(ᲇᛸᲇᲁ.class, str);
    }

    public static ᲇᛸᲇᲁ[] values() {
        return (ᲇᛸᲇᲁ[]) ᛸᛳᛱᛷ.clone();
    }

    public final boolean ᛶᛴᛵᲁ() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return false;
            }
        }
        return true;
    }
}

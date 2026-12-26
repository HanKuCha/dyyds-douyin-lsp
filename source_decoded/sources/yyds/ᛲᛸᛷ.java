package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛸᛷ {
    public static final ᛲᛸᛷ ᛲᛲᛸᲈ;
    public static final ᛲᛸᛷ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᛲᛸᛷ[] ᛸᛳᛱᛷ;
    public static final ᛲᛸᛷ ᲁᲈᲁᛶ;

    static {
        ᛲᛸᛷ r0 = new ᛲᛸᛷ("START", 0);
        ᛴᛱᛲᛵ = r0;
        ᛲᛸᛷ r1 = new ᛲᛸᛷ("STOP", 1);
        ᛲᛲᛸᲈ = r1;
        ᛲᛸᛷ r2 = new ᛲᛸᛷ("STOP_AND_RESET_REPLAY_CACHE", 2);
        ᲁᲈᲁᛶ = r2;
        ᛸᛳᛱᛷ = new ᛲᛸᛷ[]{r0, r1, r2};
    }

    public static ᛲᛸᛷ valueOf(String str) {
        return (ᛲᛸᛷ) Enum.valueOf(ᛲᛸᛷ.class, str);
    }

    public static ᛲᛸᛷ[] values() {
        return (ᛲᛸᛷ[]) ᛸᛳᛱᛷ.clone();
    }
}

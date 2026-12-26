package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛸᛵᛷ {
    public static final /* synthetic */ ᛶᛸᛵᛷ[] ᛲᛲᛸᲈ;
    public static final ᛶᛸᛵᛷ ᛴᛱᛲᛵ;

    static {
        ᛶᛸᛵᛷ r0 = new ᛶᛸᛵᛷ("System", 0);
        ᛴᛱᛲᛵ = r0;
        ᛲᛲᛸᲈ = new ᛶᛸᛵᛷ[]{r0, new ᛶᛸᛵᛷ("Light", 1), new ᛶᛸᛵᛷ("Dark", 2), new ᛶᛸᛵᛷ("MonetSystem", 3), new ᛶᛸᛵᛷ("MonetLight", 4), new ᛶᛸᛵᛷ("MonetDark", 5)};
    }

    public static ᛶᛸᛵᛷ valueOf(String str) {
        return (ᛶᛸᛵᛷ) Enum.valueOf(ᛶᛸᛵᛷ.class, str);
    }

    public static ᛶᛸᛵᛷ[] values() {
        return (ᛶᛸᛵᛷ[]) ᛲᛲᛸᲈ.clone();
    }
}

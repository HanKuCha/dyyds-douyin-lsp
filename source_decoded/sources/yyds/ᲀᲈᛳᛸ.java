package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᛳᛸ {
    public static final ᲀᲈᛳᛸ ᛲᛲᛸᲈ;
    public static final ᲀᲈᛳᛸ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᲀᲈᛳᛸ[] ᛷᲈᛸᲀ;
    public static final ᲀᲈᛳᛸ ᛸᛳᛱᛷ;
    public static final ᲀᲈᛳᛸ ᲀᛵᛵᲁ;
    public static final ᲀᲈᛳᛸ ᲁᲈᲁᛶ;

    static {
        ᲀᲈᛳᛸ r0 = new ᲀᲈᛳᛸ("DESTROYED", 0);
        ᛴᛱᛲᛵ = r0;
        ᲀᲈᛳᛸ r1 = new ᲀᲈᛳᛸ("INITIALIZED", 1);
        ᛲᛲᛸᲈ = r1;
        ᲀᲈᛳᛸ r2 = new ᲀᲈᛳᛸ("CREATED", 2);
        ᲁᲈᲁᛶ = r2;
        ᲀᲈᛳᛸ r3 = new ᲀᲈᛳᛸ("STARTED", 3);
        ᛸᛳᛱᛷ = r3;
        ᲀᲈᛳᛸ r4 = new ᲀᲈᛳᛸ("RESUMED", 4);
        ᲀᛵᛵᲁ = r4;
        ᛷᲈᛸᲀ = new ᲀᲈᛳᛸ[]{r0, r1, r2, r3, r4};
    }

    public static ᲀᲈᛳᛸ valueOf(String str) {
        return (ᲀᲈᛳᛸ) Enum.valueOf(ᲀᲈᛳᛸ.class, str);
    }

    public static ᲀᲈᛳᛸ[] values() {
        return (ᲀᲈᛳᛸ[]) ᛷᲈᛸᲀ.clone();
    }

    public final boolean ᛶᛴᛵᲁ(ᲀᲈᛳᛸ r1) {
        return compareTo(r1) >= 0;
    }
}

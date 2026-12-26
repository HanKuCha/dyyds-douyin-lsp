package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᲀᛵ {
    public static final ᛱᲈᲀᛵ ᛲᛲᛸᲈ;
    public static final ᛱᲈᲀᛵ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᛱᲈᲀᛵ[] ᲁᲈᲁᛶ;

    static {
        ᛱᲈᲀᛵ r0 = new ᛱᲈᲀᛵ("OnErrorDiscard", 0);
        ᛴᛱᛲᛵ = r0;
        ᛱᲈᲀᛵ r1 = new ᛱᲈᲀᛵ("OnErrorRecover", 1);
        ᛲᛲᛸᲈ = r1;
        ᲁᲈᲁᛶ = new ᛱᲈᲀᛵ[]{r0, r1};
    }

    public static ᛱᲈᲀᛵ valueOf(String str) {
        return (ᛱᲈᲀᛵ) Enum.valueOf(ᛱᲈᲀᛵ.class, str);
    }

    public static ᛱᲈᲀᛵ[] values() {
        return (ᛱᲈᲀᛵ[]) ᲁᲈᲁᛶ.clone();
    }
}

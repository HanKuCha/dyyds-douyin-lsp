package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᲀᛶ {
    public static final ᲈᲀᲀᛶ ᛲᛲᛸᲈ;
    public static final ᲈᲀᲀᛶ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᲈᲀᲀᛶ[] ᲁᲈᲁᛶ;

    /* JADX INFO: Fake field, exist only in values array */
    ᲈᲀᲀᛶ EF0;

    static {
        ᲈᲀᲀᛶ r0 = new ᲈᲀᲀᛶ("StartInput", 0);
        ᲈᲀᲀᛶ r1 = new ᲈᲀᲀᛶ("StopInput", 1);
        ᲈᲀᲀᛶ r2 = new ᲈᲀᲀᛶ("ShowKeyboard", 2);
        ᛴᛱᛲᛵ = r2;
        ᲈᲀᲀᛶ r3 = new ᲈᲀᲀᛶ("HideKeyboard", 3);
        ᛲᛲᛸᲈ = r3;
        ᲁᲈᲁᛶ = new ᲈᲀᲀᛶ[]{r0, r1, r2, r3};
    }

    public static ᲈᲀᲀᛶ valueOf(String str) {
        return (ᲈᲀᲀᛶ) Enum.valueOf(ᲈᲀᲀᛶ.class, str);
    }

    public static ᲈᲀᲀᛶ[] values() {
        return (ᲈᲀᲀᛶ[]) ᲁᲈᲁᛶ.clone();
    }
}

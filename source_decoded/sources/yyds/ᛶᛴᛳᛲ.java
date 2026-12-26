package yyds;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᛳᛲ {
    private static final /* synthetic */ ᛵᲁᲁᛷ $ENTRIES;
    private static final /* synthetic */ ᛶᛴᛳᛲ[] $VALUES;
    public static final ᛶᛶᲀᛴ Companion;
    public static final ᛶᛴᛳᛲ ON_ANY;
    public static final ᛶᛴᛳᛲ ON_CREATE;
    public static final ᛶᛴᛳᛲ ON_DESTROY;
    public static final ᛶᛴᛳᛲ ON_PAUSE;
    public static final ᛶᛴᛳᛲ ON_RESUME;
    public static final ᛶᛴᛳᛲ ON_START;
    public static final ᛶᛴᛳᛲ ON_STOP;

    static {
        ᛶᛴᛳᛲ r0 = new ᛶᛴᛳᛲ("ON_CREATE", 0);
        ON_CREATE = r0;
        ᛶᛴᛳᛲ r1 = new ᛶᛴᛳᛲ("ON_START", 1);
        ON_START = r1;
        ᛶᛴᛳᛲ r2 = new ᛶᛴᛳᛲ("ON_RESUME", 2);
        ON_RESUME = r2;
        ᛶᛴᛳᛲ r3 = new ᛶᛴᛳᛲ("ON_PAUSE", 3);
        ON_PAUSE = r3;
        ᛶᛴᛳᛲ r4 = new ᛶᛴᛳᛲ("ON_STOP", 4);
        ON_STOP = r4;
        ᛶᛴᛳᛲ r5 = new ᛶᛴᛳᛲ("ON_DESTROY", 5);
        ON_DESTROY = r5;
        ᛶᛴᛳᛲ r6 = new ᛶᛴᛳᛲ("ON_ANY", 6);
        ON_ANY = r6;
        ᛶᛴᛳᛲ[] r7 = {r0, r1, r2, r3, r4, r5, r6};
        $VALUES = r7;
        $ENTRIES = new ᛴᛱᛳᲁ(r7);
        Companion = new ᛶᛶᲀᛴ();
    }

    public static ᛶᛴᛳᛲ valueOf(String str) {
        return (ᛶᛴᛳᛲ) Enum.valueOf(ᛶᛴᛳᛲ.class, str);
    }

    public static ᛶᛴᛳᛲ[] values() {
        return (ᛶᛴᛳᛲ[]) $VALUES.clone();
    }

    public final ᲀᲈᛳᛸ ᛶᛴᛵᲁ() {
        switch (ᛵᛸᛱᲇ.ᛶᛴᛵᲁ[ordinal()]) {
            case 1:
            case 2:
                return ᲀᲈᛳᛸ.ᲁᲈᲁᛶ;
            case 3:
            case 4:
                return ᲀᲈᛳᛸ.ᛸᛳᛱᛷ;
            case 5:
                return ᲀᲈᛳᛸ.ᲀᛵᛵᲁ;
            case 6:
                return ᲀᲈᛳᛸ.ᛴᛱᛲᛵ;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return null;
        }
    }
}

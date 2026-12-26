package yyds;

import com.android.NativeUtil;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛲᲈᛸ {
    public static final ᲈᛲᲈᛸ ᛲᛲᛸᲈ;
    public static final ᲈᛲᲈᛸ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᲈᛲᲈᛸ[] ᛷᲈᛸᲀ;
    public static final ᲈᛲᲈᛸ ᛸᛳᛱᛷ;
    public static final ᲈᛲᲈᛸ ᲀᛵᛵᲁ;
    public static final ᲈᛲᲈᛸ ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(215);
        ᲈᛲᲈᛸ r0 = new ᲈᛲᲈᛸ("IDLE", 0);
        ᛴᛱᛲᛵ = r0;
        ᲈᛲᲈᛸ r1 = new ᲈᛲᲈᛸ("SCROLLING", 1);
        ᛲᛲᛸᲈ = r1;
        ᲈᛲᲈᛸ r2 = new ᲈᛲᲈᛸ("LOADING", 2);
        ᲁᲈᲁᛶ = r2;
        ᲈᛲᲈᛸ r3 = new ᲈᛲᲈᛸ("SUCCESS", 3);
        ᛸᛳᛱᛷ = r3;
        ᲈᛲᲈᛸ r4 = new ᲈᛲᲈᛸ("ERROR", 4);
        ᲀᛵᛵᲁ = r4;
        ᛷᲈᛸᲀ = new ᲈᛲᲈᛸ[]{r0, r1, r2, r3, r4};
    }

    public static native ᲈᛲᲈᛸ valueOf(String str);

    public static native ᲈᛲᲈᛸ[] values();
}

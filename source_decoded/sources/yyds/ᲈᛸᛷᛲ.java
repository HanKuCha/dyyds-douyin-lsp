package yyds;

import com.android.NativeUtil;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛸᛷᛲ {
    public static final ᲈᛸᛷᛲ ᛲᛲᛸᲈ;
    public static final ᲈᛸᛷᛲ ᛴᛱᛲᛵ;
    public static final ᲈᛸᛷᛲ ᛸᛳᛱᛷ;
    public static final /* synthetic */ ᲈᛸᛷᛲ[] ᲀᛵᛵᲁ;
    public static final ᲈᛸᛷᛲ ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(224);
        ᲈᛸᛷᛲ r0 = new ᲈᛸᛷᛲ("BOUND", 0);
        ᛴᛱᛲᛵ = r0;
        ᲈᛸᛷᛲ r1 = new ᲈᛸᛷᛲ("WAITING_FOR_IMAGE", 1);
        ᛲᛲᛸᲈ = r1;
        ᲈᛸᛷᛲ r2 = new ᲈᛸᛷᛲ("DISABLED", 2);
        ᲁᲈᲁᛶ = r2;
        ᲈᛸᛷᛲ r3 = new ᲈᛸᛷᛲ("UNAVAILABLE", 3);
        ᛸᛳᛱᛷ = r3;
        ᲀᛵᛵᲁ = new ᲈᛸᛷᛲ[]{r0, r1, r2, r3};
    }

    public static native ᲈᛸᛷᛲ valueOf(String str);

    public static native ᲈᛸᛷᛲ[] values();
}

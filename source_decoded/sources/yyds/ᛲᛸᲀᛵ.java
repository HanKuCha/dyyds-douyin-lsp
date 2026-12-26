package yyds;

import com.android.NativeUtil;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛸᲀᛵ {
    public static final ᛲᛸᲀᛵ ᛲᛲᛸᲈ;
    public static final ᛲᛸᲀᛵ ᛴᛱᛲᛵ;
    public static final /* synthetic */ ᛲᛸᲀᛵ[] ᛸᛳᛱᛷ;
    public static final ᛲᛸᲀᛵ ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(123);
        ᛲᛸᲀᛵ r0 = new ᛲᛸᲀᛵ("SKIPPED", 0);
        ᛴᛱᛲᛵ = r0;
        ᛲᛸᲀᛵ r1 = new ᛲᛸᲀᛵ("REQUESTED", 1);
        ᛲᛲᛸᲈ = r1;
        ᛲᛸᲀᛵ r2 = new ᛲᛸᲀᛵ("FAILED", 2);
        ᲁᲈᲁᛶ = r2;
        ᛸᛳᛱᛷ = new ᛲᛸᲀᛵ[]{r0, r1, r2};
    }

    public static native ᛲᛸᲀᛵ valueOf(String str);

    public static native ᛲᛸᲀᛵ[] values();
}

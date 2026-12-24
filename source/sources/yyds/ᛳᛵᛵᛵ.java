package yyds;

import android.content.Context;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.android.NativeUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛵᛵᛵ extends ᛳᛲᛴᲀ {
    public static final ᛳᛵᛵᛵ ᛲᛲᛸᲈ;
    public static final ᛷᲀᛲᛶ ᛶᛲᲁᲀ;
    public static final Map ᛷᲈᛸᲀ;
    public static ᛲᛶᛵᛴ ᛸᛳᛱᛷ;
    public static final List ᲀᛵᛵᲁ;
    public static final ᛷᲀᛲᛶ ᲁᛱᲇᛳ;
    public static final Map ᲁᲈᛳᛸ;
    public static ᛶᛴᛲᲀ ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(256);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1018856981663744L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019003010551808L);
        ᛲᛲᛸᲈ = new ᛳᛵᛵᛵ();
        List list = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(new ᲇᲀᛶᛲ(2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019097499832320L)), new ᲇᲀᛶᛲ(3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019118974668800L)), new ᲇᲀᛶᛲ(5, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019140449505280L)), new ᲇᲀᛶᛲ(8, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019161924341760L)), new ᲇᲀᛶᛲ(9, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019191989112832L)), new ᲇᲀᛶᛲ(12, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019213463949312L)), new ᲇᲀᛶᛲ(13, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019234938785792L)), new ᲇᲀᛶᛲ(14, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019256413622272L)), new ᲇᲀᛶᛲ(15, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019299363295232L)), new ᲇᲀᛶᛲ(16, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019316543164416L)), new ᲇᲀᛶᛲ(111, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1019342312968192L)));
        ᲀᛵᛵᲁ = list;
        ᛲᲈᛴᛵ.ᲈᛴᛱᲇ(list);
        ᛷᲈᛸᲀ = Collections.synchronizedMap(new WeakHashMap());
        ᲁᲈᛳᛸ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛶᛲᲁᲀ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ((byte) 22));
        ᲁᛱᲇᛳ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ((byte) 23));
    }

    public static native void ᛵᛱᛲᛴ();

    public static native ᲈᛶᛴᲁ ᛵᛸᛵᛴ(PopupWindow popupWindow);

    public static native void ᛶᛲᲈᲈ(Context context, Object obj, Object obj2, File file);

    public static native TextView ᛶᲈᛸ(TextView textView, CharSequence charSequence, ᲀᛸᲁᛱ r2);

    public static native void ᛷᲀᛴᛱ();

    public static native ArrayList ᲀᲈᛳᲁ(Long l);

    public static native int ᲁᛱᲀᲈ();

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();
}

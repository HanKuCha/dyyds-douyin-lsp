package yyds;

import com.android.NativeUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛱᛱᛶ {
    public static final ᲀᛱᛱᛶ ᛶᛴᛵᲁ;
    public static final WeakHashMap ᲇᛲᛲᛳ;
    public static final Map ᲈᛵᲇᛶ;

    public static native Long ᛶᛴᛵᲁ(long j, String str);

    public static native void ᲇᛲᛲᛳ(LinkedHashMap linkedHashMap);

    public static native Long ᲈᛵᲇᛶ(String str, String str2, Long l);

    static {
        NativeUtil.classesInit0(214);
        ᛶᛴᛵᲁ = new ᲀᛱᛱᛶ();
        ᲈᛵᲇᛶ = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(new ᲇᲀᛶᛲ("关注", "following"), new ᲇᲀᛶᛲ("粉丝", "fans"), new ᲇᲀᛶᛲ("获赞", "digg"), new ᲇᲀᛶᛲ("互关", "mutual"));
        ᲇᛲᛲᛳ = new WeakHashMap();
    }
}

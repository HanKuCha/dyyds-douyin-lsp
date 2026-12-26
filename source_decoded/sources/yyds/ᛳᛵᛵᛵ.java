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

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛵᛵᛵ extends ᛳᛲᛴᲀ {
    public static final ᛳᛵᛵᛵ ᛲᛲᛸᲈ;
    public static final ᛷᲀᛲᛶ ᛶᛲᲁᲀ;
    public static final Map ᛷᲈᛸᲀ;
    public static ᛲᛶᛵᛴ ᛸᛳᛱᛷ;
    public static final List ᲀᛵᛵᲁ;
    public static final ᛷᲀᛲᛶ ᲁᛱᲇᛳ;
    public static final Map ᲁᲈᛳᛸ;
    public static ᛶᛴᛲᲀ ᲁᲈᲁᛶ;

    public static native void ᛵᛱᛲᛴ();

    public static native ᲈᛶᛴᲁ ᛵᛸᛵᛴ(PopupWindow popupWindow);

    public static native void ᛶᛲᲈᲈ(Context context, Object obj, Object obj2, File file);

    public static native TextView ᛶᲈᛸ(TextView textView, CharSequence charSequence, ᲀᛸᲁᛱ r2);

    public static native void ᛷᲀᛴᛱ();

    public static native ArrayList ᲀᲈᛳᲁ(Long l);

    public static native int ᲁᛱᲀᲈ();

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    static {
        NativeUtil.classesInit0(256);
        ᛲᛲᛸᲈ = new ᛳᛵᛵᛵ();
        List list = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(new ᲇᲀᛶᛲ(2, "浏览记录"), new ᲇᲀᛶᛲ(3, "点赞用户"), new ᲇᲀᛶᛲ(5, "商品评价"), new ᲇᲀᛶᛲ(8, "本地生活评价"), new ᲇᲀᛶᛲ(9, "广告评论"), new ᲇᲀᛶᛲ(12, "收藏信息"), new ᲇᲀᛶᛲ(13, "服务评价"), new ᲇᲀᛶᛲ(14, "游戏评价/玩家讨论"), new ᲇᲀᛶᛲ(15, "送火苗"), new ᲇᲀᛶᛲ(16, "AI 解析"), new ᲇᲀᛶᛲ(111, "回复树"));
        ᲀᛵᛵᲁ = list;
        ᛲᲈᛴᛵ.ᲈᛴᛱᲇ(list);
        ᛷᲈᛸᲀ = Collections.synchronizedMap(new WeakHashMap());
        ᲁᲈᛳᛸ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛶᛲᲁᲀ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ((byte) 22));
        ᲁᛱᲇᛳ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ((byte) 23));
    }
}

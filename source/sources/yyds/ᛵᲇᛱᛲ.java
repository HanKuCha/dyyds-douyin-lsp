package yyds;

import android.content.Context;
import com.android.NativeUtil;
import com.bytedance.im.core.model.Message;
import java.lang.reflect.Field;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲇᛱᛲ extends ᛳᛲᛴᲀ {
    public static final ᛵᲇᛱᛲ ᛲᛲᛸᲈ;
    public static final ᲀᛳᲈᲈ ᛲᛴᲁᛷ;
    public static final ᲀᛳᲈᲈ ᛵᛷᛶ;
    public static final ᲀᛳᲈᲈ ᛶᛲᲁᲀ;
    public static final ᲀᛳᲈᲈ ᛷᲈᛸᲀ;
    public static volatile boolean ᛸᛳᛱᛷ;
    public static final ᲀᛳᲈᲈ ᛸᛳᛶᲁ;
    public static final ᲀᛳᲈᲈ ᲀᛵᛵᲁ;
    public static final ᲀᛳᲈᲈ ᲁᛱᲇᛳ;
    public static final ᲀᛳᲈᲈ ᲁᛵᲀᛵ;
    public static final ᲀᛳᲈᲈ ᲁᲈᛳᛸ;
    public static final WeakHashMap ᲁᲈᲁᛶ;
    public static final ᲀᛳᲈᲈ ᲇᲈᛱᛵ;

    static {
        NativeUtil.classesInit0(209);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1294615356903424L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1294881644875776L);
        ᛲᛲᛸᲈ = new ᛵᲇᛱᛲ();
        ᲁᲈᲁᛶ = new WeakHashMap();
        ᲀᛵᛵᲁ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛶᲇᲁᲇ((byte) 11));
        ᛷᲈᛸᲀ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛶᲇᲁᲇ((byte) 12));
        ᲁᲈᛳᛸ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛶᲇᲁᲇ((byte) 13));
        ᛶᛲᲁᲀ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛶᲇᲁᲇ((byte) 14));
        ᲁᛱᲇᛳ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛶᲇᲁᲇ((byte) 15));
        ᛲᛴᲁᛷ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛶᲇᲁᲇ((byte) 16));
        ᲇᲈᛱᛵ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛶᲇᲁᲇ((byte) 17));
        ᛵᛷᛶ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛶᲇᲁᲇ((byte) 18));
        ᛸᛳᛶᲁ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛶᲇᲁᲇ((byte) 19));
        ᲁᛵᲀᛵ = ᲈᲀᛳᛷ.ᲈᛶᛱᛳ(3, new ᛶᲇᲁᲇ((byte) 20));
    }

    public static native Field ᛵᛸᛵᛴ(Object obj);

    public static native Message ᛶᲈᛸ(Object obj, Object obj2);

    public static native Object ᲀᲈᛳᲁ(Context context, Object obj, Message message);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();
}

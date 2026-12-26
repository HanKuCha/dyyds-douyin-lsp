package yyds;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.android.NativeUtil;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲁᛶᛴ extends ᛳᛲᛴᲀ {
    public static final ᛶᲁᛶᛴ ᛲᛲᛸᲈ;
    public static final ᛷᲀᛲᛶ ᛲᛴᲁᛷ;
    public static final Handler ᛶᛲᲁᲀ;
    public static final Map ᛷᲈᛸᲀ;
    public static final Set ᛸᛳᛱᛷ;
    public static final Map ᲀᛵᛵᲁ;
    public static final ᛷᲀᛲᛶ ᲁᛱᲇᛳ;
    public static final Set ᲁᲈᛳᛸ;
    public static final Map ᲁᲈᲁᛶ;

    public static native void ᛵᛸᛵᛴ(List list, ᛴᲈᛵᛷ r1, ᛵᛴᛶᛲ r2, ClassLoader classLoader, String str);

    public static native void ᛶᲈᛸ(ClassLoader classLoader, String str);

    public static native void ᛷᲀᛴᛱ(ᛷᛲᲁᛶ r0);

    public static native View ᲀᲈᛳᲁ(Object obj);

    @Override // yyds.ᛳᛲᛴᲀ
    public final native void ᛴᛱᛲᛵ();

    public final native void ᲁᛱᲀᲈ();

    static {
        NativeUtil.classesInit0(268);
        ᛲᛲᛸᲈ = new ᛶᲁᛶᛴ();
        ᛵᛴᛶᛲ r1 = ᛵᛴᛶᛲ.ᛴᛱᛲᛵ;
        ᲇᲀᛶᛲ r2 = new ᲇᲀᛶᛲ("com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget", r1);
        ᲇᲀᛶᛲ r3 = new ᲇᲀᛶᛲ("com.bytedance.android.livesdk.gift.vs.tray.view.VSGiftTrayWidget", r1);
        ᲇᲀᛶᛲ r4 = new ᲇᲀᛶᛲ("com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget", ᛵᛴᛶᛲ.ᛲᛲᛸᲈ);
        ᲇᲀᛶᛲ r5 = new ᲇᲀᛶᛲ("com.bytedance.android.livesdk.interactivity.publicscreen.framework.PublicScreenBaseWidget", ᛵᛴᛶᛲ.ᲁᲈᲁᛶ);
        ᛵᛴᛶᛲ r6 = ᛵᛴᛶᛲ.ᛸᛳᛱᛷ;
        ᲁᲈᲁᛶ = ᛲᲈᛴᛵ.ᲁᲈᛳᛸ(r2, r3, r4, r5, new ᲇᲀᛶᛲ("com.bytedance.android.livesdk.chatroom.widget.FansRankListAnimationWidget", r6), new ᲇᲀᛶᛲ("com.bytedance.android.livesdk.rank.widget.LynxRankEntrancePlaceholderWidget", r6), new ᲇᲀᛶᛲ("com.bytedance.android.livesdk.chatroom.viewmodule.LiveCommerceTipsWidget", ᛵᛴᛶᛲ.ᲀᛵᛵᲁ));
        ᛸᛳᛱᛷ = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ("com.bytedance.android.livesdk.room.placeholder.behavior.AudienceCommerceWrapper", "com.bytedance.android.livesdk.room.placeholder.behavior.AnchorCommerceWrapper", "com.bytedance.android.livesdk.room.placeholder.behavior.AudienceLiveAdWrapper");
        ᲀᛵᛵᲁ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᛷᲈᛸᲀ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
        ᲁᲈᛳᛸ = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        ᛶᛲᲁᲀ = new Handler(Looper.getMainLooper());
        ᲁᛱᲇᛳ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 25));
        ᛲᛴᲁᛷ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 26));
    }
}

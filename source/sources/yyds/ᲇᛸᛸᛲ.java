package yyds;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.NativeUtil;
import com.bytedance.im.core.model.Message;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛸᛸᛲ {
    public static final ᲇᛸᛸᛲ ᛶᛴᛵᲁ;
    public static final ᛷᲀᛲᛶ ᛸᛲᛵᲁ;
    public static final WeakHashMap ᲇᛲᛲᛳ;
    public static final ᛷᲀᛲᛶ ᲇᛸᛵᛶ;
    public static final ᲁᲀᛵᲀ ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1179312664875008L);
        ᛶᛴᛵᲁ = new ᲇᛸᛸᛲ();
        ᲈᛵᲇᛶ = new ᲁᲀᛵᲀ((byte) 3);
        ᲇᛲᛲᛳ = new WeakHashMap();
        ᛸᛲᛵᲁ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ((byte) 9));
        ᲇᛸᛵᛶ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ((byte) 10));
    }

    public static void ᛶᛴᛵᲁ(ViewGroup viewGroup, Message message, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178324822396928L);
        ᛷᛷᛲᲁ r0 = message != null ? ᲈᛵᲇᛶ(message) : null;
        boolean z2 = false;
        if (message != null && message.isSelf()) {
            z2 = true;
        }
        WeakHashMap weakHashMap = ᲇᛲᛲᛳ;
        if (r0 == null) {
            weakHashMap.remove(viewGroup);
        } else {
            weakHashMap.put(viewGroup, new ᛵᛷᛱᛱ(r0, z2, z));
        }
        if (z) {
            return;
        }
        ᲇᛲᛲᛳ(viewGroup, ᛸᛲᛵᲁ(viewGroup, message), z2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    public static boolean ᛸᛲᛵᲁ(ViewGroup viewGroup, Message message) {
        Map map;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178346297233408L);
        if (message == null) {
            return false;
        }
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        if (!ᛷᛸᛵᛴ.ᛵᲈᛲᛴ()) {
            return false;
        }
        ᛵᛷᛱᛱ r4 = (ᛵᛷᛱᛱ) ᲇᛲᛲᛳ.get(viewGroup);
        if (r4 == null) {
            ᛴᲁᲀᛱ r5 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178367772069888L);
            r5.getClass();
            map = (Map) ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(message, str);
            return map != null ? false : false;
        }
        ᛷᛷᛲᲁ r6 = r4.ᛶᛴᛵᲁ;
        ᲁᲀᛵᲀ r1 = ᲈᛵᲇᛶ;
        r1.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-958907828146176L);
        if (!((LinkedHashSet) r1.ᛴᛱᛲᛵ).contains(r6)) {
            ᛴᲁᲀᛱ r7 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178367772069888L);
            r7.getClass();
            map = (Map) ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(message, str2);
            if (map != null || !map.containsKey(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178384951939072L))) {
            }
        }
        return true;
    }

    public static void ᲇᛲᛲᛳ(ViewGroup viewGroup, boolean z, boolean z2) {
        LinearLayout linearLayout = (LinearLayout) viewGroup.findViewWithTag(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178466556317696L));
        if (linearLayout == null) {
            if (!z) {
                return;
            }
            final ᛶᲀᛳᛲ r0 = new ᛶᲀᛳᛲ();
            final byte b = 1;
            ᛴᛵᛲᲈ.ᲁᲈᲁᛶ(viewGroup, new ᲀᛸᲁᛱ() { // from class: yyds.ᲀᲁᛷᛸ
                static {
                    NativeUtil.classesInit0(139);
                }

                @Override // yyds.ᲀᛸᲁᛱ
                public final native Object ᲁᲈᲁᛶ(Object obj);
            });
            ViewGroup viewGroup2 = (ViewGroup) r0.ᛴᛱᛲᛵ;
            if (viewGroup2 == null) {
                linearLayout = null;
            } else {
                Context context = viewGroup2.getContext();
                View viewInflate = ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context, context).inflate(1712062620, viewGroup2, false);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178689894617088L);
                linearLayout = (LinearLayout) viewInflate;
                viewGroup2.addView(linearLayout);
            }
            if (linearLayout == null) {
                return;
            }
        }
        linearLayout.setVisibility(z ? 0 : 8);
        if (z) {
            LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewWithTag(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178526685859840L));
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            TextView textView = (TextView) linearLayout.findViewWithTag(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178612585205760L));
            if (textView != null) {
                textView.setVisibility(0);
            }
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                int i = z2 ? 8388613 : 8388611;
                if (layoutParams2.gravity != i) {
                    layoutParams2.gravity = i;
                    linearLayout.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public static ᛷᛷᛲᲁ ᲈᛵᲇᛶ(Message message) {
        String conversationId = message.getConversationId();
        String uuid = message.getUuid();
        if (conversationId == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(conversationId) || uuid == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(uuid)) {
            return null;
        }
        return new ᛷᛷᛲᲁ(conversationId, uuid);
    }
}

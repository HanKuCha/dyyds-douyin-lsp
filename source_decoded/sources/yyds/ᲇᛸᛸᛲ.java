package yyds;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.NativeUtil;
import com.bytedance.im.core.model.Message;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛸᛸᛲ {
    public static final ᲇᛸᛸᛲ ᛶᛴᛵᲁ = new ᲇᛸᛸᛲ();
    public static final ᲁᲀᛵᲀ ᲈᛵᲇᛶ = new ᲁᲀᛵᲀ((byte) 3);
    public static final WeakHashMap ᲇᛲᛲᛳ = new WeakHashMap();
    public static final ᛷᲀᛲᛶ ᛸᛲᛵᲁ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ((byte) 9));
    public static final ᛷᲀᛲᛶ ᲇᛸᛵᛶ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ((byte) 10));

    public static ᛷᛷᛲᲁ ᲈᛵᲇᛶ(Message message) {
        String conversationId = message.getConversationId();
        String uuid = message.getUuid();
        if (conversationId == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(conversationId) || uuid == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(uuid)) {
            return null;
        }
        return new ᛷᛷᛲᲁ(conversationId, uuid);
    }

    public static void ᛶᛴᛵᲁ(ViewGroup viewGroup, Message message, boolean z) {
        ᛷᛷᛲᲁ r0;
        if (message != null) {
            r0 = ᲈᛵᲇᛶ(message);
        } else {
            r0 = null;
        }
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
        if (!z) {
            ᲇᛲᛲᛳ(viewGroup, ᛸᛲᛵᲁ(viewGroup, message), z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    public static boolean ᛸᛲᛵᲁ(ViewGroup viewGroup, Message message) {
        Map map;
        if (message != null) {
            ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
            if (ᛷᛸᛵᛴ.ᛵᲈᛲᛴ()) {
                ᛵᛷᛱᛱ r4 = (ᛵᛷᛱᛱ) ᲇᛲᛲᛳ.get(viewGroup);
                if (r4 != null) {
                    ᛷᛷᛲᲁ r5 = r4.ᛶᛴᛵᲁ;
                    ᲁᲀᛵᲀ r1 = ᲈᛵᲇᛶ;
                    r1.getClass();
                    if (!((LinkedHashSet) r1.ᛴᛱᛲᛵ).contains(r5)) {
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        map = (Map) ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(message, "ext");
                        if (map != null || !map.containsKey("f:prevent_recalled")) {
                        }
                    }
                } else {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    map = (Map) ᛴᲁᲀᛱ.ᲇᲈᛱᛵ(message, "ext");
                    return map != null ? false : false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public static void ᲇᛲᛲᛳ(ViewGroup viewGroup, boolean z, boolean z2) {
        int i;
        int i2;
        LinearLayout linearLayout = (LinearLayout) viewGroup.findViewWithTag("msgItemLayout");
        LinearLayout.LayoutParams layoutParams = null;
        if (linearLayout == null) {
            if (z) {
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
                    linearLayout = (LinearLayout) ᲁᛸᛵᛴ.ᛸᛲᛵᲁ(ᛴᲁᲀᛱ.ᛶᛴᛵᲁ, context, context).inflate(1712062620, viewGroup2, false);
                    viewGroup2.addView(linearLayout);
                }
                if (linearLayout == null) {
                    return;
                }
            } else {
                return;
            }
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        if (z) {
            LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewWithTag("recallMsgItemLayout");
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            TextView textView = (TextView) linearLayout.findViewWithTag("recallMsgItemView");
            if (textView != null) {
                textView.setVisibility(0);
            }
            ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
            if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                layoutParams = (LinearLayout.LayoutParams) layoutParams2;
            }
            if (layoutParams != null) {
                if (z2) {
                    i2 = 8388613;
                } else {
                    i2 = 8388611;
                }
                if (layoutParams.gravity != i2) {
                    layoutParams.gravity = i2;
                    linearLayout.setLayoutParams(layoutParams);
                }
            }
        }
    }
}

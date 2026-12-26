package yyds;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᲀᛸ implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object obj;
        ViewGroup viewGroup;
        ᛶᛲᛷ r5;
        ᲀᛱᛷᛸ r6;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return;
            case 1:
                viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    Map map = ᛵᲈᲁᛴ.ᲇᲈᛱᛵ;
                    synchronized (map) {
                        r6 = (ᲀᛱᛷᛸ) map.get(viewGroup);
                    }
                    if (r6 != null) {
                        ᛵᲈᲁᛴ.ᛲᛲᛸᲈ.ᲀᲈᛳᲁ(viewGroup, r6, false, true);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                try {
                    viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                    if (viewGroup != null) {
                        Map map2 = ᛸᲀᲇᲁ.ᛷᲈᛸᲀ;
                        synchronized (map2) {
                            r5 = (ᛶᛲᛷ) map2.get(viewGroup);
                        }
                        if (r5 != null && r5.ᲇᛸᛵᛶ) {
                            ᛸᲀᲇᲁ.ᛲᛲᛸᲈ.getClass();
                            ᛸᲀᲇᲁ.ᲀᲈᛳᲁ(viewGroup, r5, false);
                        }
                    }
                    obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("恢复视频右侧自定义图标失败", th2);
                    return;
                }
                return;
            case 3:
                ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ(view);
                return;
            default:
                ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ(view);
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object obj;
        ᛶᛲᛷ r7;
        boolean z;
        ᲈᲈᛲᛱ r3 = null;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    viewGroup.removeOnAttachStateChangeListener(this);
                    Map map = ᛵᛷᛲᛵ.ᲈᛵᲇᛶ;
                    synchronized (map) {
                    }
                    Map map2 = ᛵᛷᛲᛵ.ᛶᛴᛵᲁ;
                    synchronized (map2) {
                        z = map2.remove(viewGroup) != null;
                    }
                    if (z) {
                        ᛵᛷᛲᛵ.ᲈᛵᲇᛶ(viewGroup);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ᛶᛴᛵᲁ(view);
                return;
            case 2:
                try {
                    ViewGroup viewGroup2 = view instanceof ViewGroup ? (ViewGroup) view : null;
                    if (viewGroup2 != null) {
                        Map map3 = ᛸᲀᲇᲁ.ᛷᲈᛸᲀ;
                        synchronized (map3) {
                            r7 = (ᛶᛲᛷ) map3.get(viewGroup2);
                        }
                        if (r7 != null) {
                            ᛸᲀᲇᲁ.ᛲᛲᛸᲈ.getClass();
                            r7.ᛴᛱᛲᛵ++;
                            r7.ᛲᛲᛸᲈ = false;
                            ArrayList arrayList = new ArrayList();
                            ᛸᲀᲇᲁ.ᲁᛱᲀᲈ(viewGroup2, arrayList);
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ᛸᲀᲇᲁ.ᛶᛱᛸᛲ((ᛷᛱᛱᛵ) it.next());
                            }
                        }
                    }
                    obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("清理已离屏的视频右侧自定义图标失败", th2);
                    return;
                }
                return;
            case 3:
                ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
                ᛲᛲᛸᛴ.ᛵᛷᛶ(view);
                return;
            default:
                ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
                synchronized (ᛲᛲᛸᛴ.ᲇᛲᛲᛳ) {
                    ᛲᛳᲇᛶ r0 = (ᛲᛳᲇᛶ) ᛲᛲᛸᛴ.ᛴᛱᛲᛵ.get(view);
                    if (r0 != null) {
                        r0.ᲀᛵᛵᲁ++;
                        r3 = ᛲᛲᛸᛴ.ᲈᛶᛱᛳ(r0, false);
                    }
                    break;
                }
                if (r3 != null) {
                    ᛲᛲᛸᛴ.ᲈᛵᲇᛶ(view, r3);
                    return;
                }
                return;
        }
    }

    private final void ᛶᛴᛵᲁ(View view) {
        ViewGroup viewGroup;
        Map map = ᛵᲈᲁᛴ.ᛵᛷᛶ;
        synchronized (map) {
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
            } else {
                viewGroup = null;
            }
            ᛵᛳᛸᲇ r3 = (ᛵᛳᛸᲇ) map.get(viewGroup);
            if (r3 != null) {
                synchronized (r3) {
                    r3.ᲇᛸᛵᛶ = false;
                    r3.ᛸᛲᛵᲁ = 0;
                }
            }
        }
    }
}

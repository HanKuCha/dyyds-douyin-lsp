package yyds;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᛷᲀᛸ implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    private final void ᛶᛴᛵᲁ(View view) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1097081221025792L);
        Map map = ᛵᲈᲁᛴ.ᛵᛷᛶ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1097102695862272L);
        synchronized (map) {
            ᛵᛳᛸᲇ r3 = (ᛵᛳᛸᲇ) map.get(view instanceof ViewGroup ? (ViewGroup) view : null);
            if (r3 != null) {
                synchronized (r3) {
                    r3.ᲇᛸᛵᛶ = false;
                    r3.ᛸᛲᛵᲁ = 0;
                }
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ViewGroup viewGroup;
        ᲀᛱᛷᛸ r5;
        Object obj;
        ᛶᛲᛷ r6;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-828121779015680L);
                return;
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1096939487105024L);
                viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    Map map = ᛵᲈᲁᛴ.ᲇᲈᛱᛵ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1096960961941504L);
                    synchronized (map) {
                        r5 = (ᲀᛱᛷᛸ) map.get(viewGroup);
                    }
                    if (r5 != null) {
                        ᛵᲈᲁᛴ.ᛲᛲᛸᲈ.ᲀᲈᛳᲁ(viewGroup, r5, false, true);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1322949256155136L);
                try {
                    viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                    if (viewGroup != null) {
                        Map map2 = ᛸᲀᲇᲁ.ᛷᲈᛸᲀ;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1322970730991616L);
                        synchronized (map2) {
                            r6 = (ᛶᛲᛷ) map2.get(viewGroup);
                        }
                        if (r6 != null && r6.ᲇᛸᛵᛶ) {
                            ᛸᲀᲇᲁ.ᛲᛲᛸᲈ.getClass();
                            ᛸᲀᲇᲁ.ᲀᲈᛳᲁ(viewGroup, r6, false);
                        }
                    }
                    obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1323069515239424L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
                    return;
                }
                return;
            case 3:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1162699731374080L);
                ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ(view);
                return;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905396830605312L);
                ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ(view);
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z;
        Object obj;
        ᛶᛲᛷ r7;
        ᲈᲈᛲᛱ r3 = null;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-828143253852160L);
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    viewGroup.removeOnAttachStateChangeListener(this);
                    Map map = ᛵᛷᛲᛵ.ᲈᛵᲇᛶ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-828164728688640L);
                    synchronized (map) {
                    }
                    Map map2 = ᛵᛷᛲᛵ.ᛶᛴᛵᲁ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738099264491520L);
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1323129644781568L);
                try {
                    ViewGroup viewGroup2 = view instanceof ViewGroup ? (ViewGroup) view : null;
                    if (viewGroup2 != null) {
                        Map map3 = ᛸᲀᲇᲁ.ᛷᲈᛸᲀ;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1323151119618048L);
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
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1323249903865856L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
                    return;
                }
                return;
            case 3:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1162708321308672L);
                ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
                ᛲᛲᛸᛴ.ᛵᛷᛶ(view);
                return;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-905405420539904L);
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
}

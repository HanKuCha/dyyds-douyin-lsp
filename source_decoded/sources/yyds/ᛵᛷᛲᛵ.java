package yyds;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛷᛲᛵ {
    public static long ᲇᛸᛵᛶ;
    public static final Map ᛶᛴᛵᲁ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
    public static final Map ᲈᛵᲇᛶ = ᲁᛲᲀᛸ.ᛴᛱᛲᛵ();
    public static final CopyOnWriteArraySet ᲇᛲᛲᛳ = new CopyOnWriteArraySet();
    public static final ᛳᛷᲀᛸ ᛸᛲᛵᲁ = new ᛳᛷᲀᛸ((byte) 0);

    public static void ᲈᛵᲇᛶ(ViewGroup viewGroup) {
        ᲁᲁᛸᛳ r0 = new ᲁᲁᛸᛳ((byte) 2);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper())) {
            r0.run();
        } else {
            viewGroup.post(r0);
        }
    }

    public static ᛵᛶᛱᲇ ᛶᛴᛵᲁ(ViewGroup viewGroup) throws Throwable {
        IBinder windowToken;
        Map map;
        IBinder iBinder;
        boolean z;
        int i;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper()) || (windowToken = viewGroup.getWindowToken()) == null) {
            return null;
        }
        View rootView = viewGroup.getRootView();
        Rect rect = new Rect();
        int[] iArr = new int[2];
        rootView.getLocationOnScreen(iArr);
        boolean z2 = false;
        int width = (rootView.getWidth() / 2) + iArr[0];
        boolean z3 = true;
        int height = (rootView.getHeight() / 2) + iArr[1];
        Map map2 = ᛶᛴᛵᲁ;
        synchronized (map2) {
            try {
                Iterator it = map2.entrySet().iterator();
                long j = Long.MIN_VALUE;
                ᛷᛳᲇᛷ r13 = null;
                ViewGroup viewGroup2 = null;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    ViewGroup viewGroup3 = (ViewGroup) entry.getKey();
                    ᛷᛳᲇᛷ r15 = (ᛷᛳᲇᛷ) entry.getValue();
                    z2 = z2;
                    Bitmap bitmap = (Bitmap) r15.ᲇᛲᛲᛳ.get();
                    if (bitmap != null && !bitmap.isRecycled()) {
                        if (viewGroup3.isAttachedToWindow() && viewGroup3.isShown() && viewGroup3.getAlpha() > 0.0f && viewGroup3.getWindowToken() == windowToken && viewGroup3.getRootView() == rootView && viewGroup3.getGlobalVisibleRect(rect)) {
                            z = z3;
                            i = width;
                            map = map2;
                            try {
                                iBinder = windowToken;
                                long jWidth = ((((long) rect.width()) * ((long) rect.height())) * 10000) - (((long) Math.abs(rect.centerX() - i)) + ((long) Math.abs(rect.centerY() - height)));
                                if (jWidth > j) {
                                    j = jWidth;
                                    r13 = r15;
                                    width = i;
                                    z3 = z;
                                    map2 = map;
                                    windowToken = iBinder;
                                    viewGroup2 = viewGroup3;
                                } else {
                                    width = i;
                                    z3 = z;
                                    map2 = map;
                                    windowToken = iBinder;
                                }
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } else {
                            iBinder = windowToken;
                            map = map2;
                            z = z3;
                            i = width;
                            width = i;
                            z3 = z;
                            map2 = map;
                            windowToken = iBinder;
                        }
                    } else {
                        iBinder = windowToken;
                        map = map2;
                        z = z3;
                        i = width;
                        it.remove();
                        width = i;
                        z3 = z;
                        map2 = map;
                        windowToken = iBinder;
                    }
                }
                boolean z4 = z2;
                boolean z5 = z3;
                if (r13 == null || viewGroup2 == null || viewGroup2.getWidth() <= 0 || viewGroup2.getHeight() <= 0 || viewGroup.getWidth() <= 0 || viewGroup.getHeight() <= 0) {
                    return null;
                }
                int[] iArr2 = new int[2];
                int[] iArr3 = new int[2];
                viewGroup2.getLocationOnScreen(iArr2);
                viewGroup.getLocationOnScreen(iArr3);
                int i2 = iArr2[z4 ? 1 : 0];
                Rect rect2 = new Rect(i2, iArr2[z5 ? 1 : 0], viewGroup2.getWidth() + i2, viewGroup2.getHeight() + iArr2[z5 ? 1 : 0]);
                int i3 = iArr3[z4 ? 1 : 0];
                Rect rect3 = new Rect(i3, iArr3[z5 ? 1 : 0], viewGroup.getWidth() + i3, viewGroup.getHeight() + iArr3[z5 ? 1 : 0]);
                return new ᛵᛶᛱᲇ(r13.ᲈᛵᲇᛶ + ':' + r13.ᛶᛴᛵᲁ + ':' + rect2.flattenToString() + ':' + rect3.flattenToString(), r13.ᲇᛲᛲᛳ, rect2, rect3);
            } catch (Throwable th2) {
                th = th2;
                map = map2;
            }
        }
    }
}

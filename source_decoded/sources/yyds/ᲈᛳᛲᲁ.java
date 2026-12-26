package yyds;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᛲᲁ {
    public static final ᲈᛳᛲᲁ ᛶᛴᛵᲁ = new ᲈᛳᛲᲁ();

    public static void ᛶᛴᛵᲁ(Context context, final int i, final ᲀᛸᲁᛱ r9) {
        Activity activity;
        boolean z;
        Object objValueOf;
        ᛶᛴᛶᛳ r0 = ᛶᛴᛶᛳ.ᛶᛴᛵᲁ;
        ᛷᲀᛴᛱ r2 = new ᛷᲀᛴᛱ(r9, (byte) 17);
        ᲁᛷᛷᛴ r8 = new ᲁᛷᛷᛴ(-572427765, true, new ᛱᲀᛶᲁ() { // from class: yyds.ᛷᛱᛷᛵ
            @Override // yyds.ᛱᲀᛶᲁ
            public final Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) {
                ᛸᛱᛵᛲ r3 = (ᛸᛱᛵᛲ) obj;
                ᛶᲁᲀᲁ r10 = (ᛶᲁᲀᲁ) obj2;
                ((Integer) obj3).getClass();
                boolean z2 = r10.ᲁᲈᲁᛶ(r3);
                Object obj4 = r10.ᛶᛲᲈᲈ();
                if (z2 || obj4 == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                    ᛵᛷᲈᲇ r1 = new ᛵᛷᲈᲇ(0, r3, ᛸᛱᛵᛲ.class, "dispose", "dispose()V", 0, (byte) 6);
                    r10.ᲇᛴᲈᲈ(r1);
                    obj4 = r1;
                }
                ᛶᛵᲈ.ᛶᛴᛵᲁ(i, r9, (ᛷᛲᲁᛶ) ((ᛵᛴᲇ) obj4), r10, 0);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
        });
        r0.getClass();
        while (true) {
            if (context instanceof Activity) {
                activity = (Activity) context;
                break;
            } else if (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                activity = null;
                break;
            }
        }
        if (activity == null) {
            ᛶᛴᛶᛳ.ᲈᛵᲇᛶ(r2);
            return;
        }
        if (activity.isFinishing()) {
            z = false;
        } else {
            z = !activity.isDestroyed();
        }
        if (!z) {
            ᛶᛴᛶᛳ.ᲈᛵᲇᛶ(r2);
            return;
        }
        ᲁᛵᛶᛲ r10 = new ᲁᛵᛶᛲ(activity, "color_picker", r8, r2);
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.myLooper(), Looper.getMainLooper())) {
            r10.ᲈᛵᲇᛶ();
            return;
        }
        try {
            objValueOf = Boolean.valueOf(new Handler(Looper.getMainLooper()).post(new ᲀᛱᛶ(r10, (byte) 12)));
        } catch (Throwable th) {
            objValueOf = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objValueOf);
        if (th2 != null) {
            Log.e("UiHost", "failed to schedule UI installation", th2);
            objValueOf = Boolean.FALSE;
        }
        if (!((Boolean) objValueOf).booleanValue()) {
            ᛶᛴᛶᛳ.ᲈᛵᲇᛶ(r2);
        }
    }
}

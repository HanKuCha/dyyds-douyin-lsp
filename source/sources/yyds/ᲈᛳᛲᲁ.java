package yyds;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛳᛲᲁ {
    public static final ᲈᛳᛲᲁ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-243980456955904L);
        ᛶᛴᛵᲁ = new ᲈᛳᛲᲁ();
    }

    public static void ᛶᛴᛵᲁ(Context context, final int i, final ᲀᛸᲁᛱ r9) {
        Activity activity;
        Object objValueOf;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-242846585589760L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-242880945328128L);
        ᛶᛴᛶᛳ r0 = ᛶᛴᛶᛳ.ᛶᛴᛵᲁ;
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-242949664804864L);
        ᛷᲀᛴᛱ r2 = new ᛷᲀᛴᛱ(r9, (byte) 17);
        ᲁᛷᛷᛴ r8 = new ᲁᛷᛷᛴ(-572427765, true, new ᛱᲀᛶᲁ() { // from class: yyds.ᛷᛱᛷᛵ
            @Override // yyds.ᛱᲀᛶᲁ
            public final Object ᲇᛸᛵᛶ(Object obj, Object obj2, Object obj3) {
                ᛸᛱᛵᛲ r3 = (ᛸᛱᛵᛲ) obj;
                ᛶᲁᲀᲁ r10 = (ᛶᲁᲀᲁ) obj2;
                ((Integer) obj3).getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-243005499379712L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-243078513823744L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-243782888460288L);
                boolean z = r10.ᲁᲈᲁᛶ(r3);
                Object obj4 = r10.ᛶᛲᲈᲈ();
                if (z || obj4 == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
                    ᛵᛷᲈᲇ r1 = new ᛵᛷᲈᲇ(0, r3, ᛸᛱᛵᛲ.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-244036291530752L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-244070651269120L), 0, (byte) 6);
                    r10.ᲇᛴᲈᲈ(r1);
                    obj4 = r1;
                }
                ᛶᛵᲈ.ᛶᛴᛵᲁ(i, r9, (ᛷᛲᲁᛶ) ((ᛵᛴᲇ) obj4), r10, 0);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
        });
        r0.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-171142106583040L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-171176466321408L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-171193646190592L);
        while (true) {
            if (!(context instanceof Activity)) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-173087726768128L);
                }
            } else {
                activity = (Activity) context;
                break;
            }
        }
        if (activity == null) {
            ᛶᛴᛶᛳ.ᲈᛵᲇᛶ(r2);
            return;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-171051912269824L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-171090566975488L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-171107746844672L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-171687567429632L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-171726222135296L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-171743402004480L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-171777761742848L);
        if (!(activity.isFinishing() ? false : !activity.isDestroyed())) {
            ᛶᛴᛶᛳ.ᲈᛵᲇᛶ(r2);
            return;
        }
        ᲁᛵᛶᛲ r10 = new ᲁᛵᛶᛲ(activity, str, r8, r2);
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
            Log.e(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-171812121481216L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-171842186252288L), th2);
            objValueOf = Boolean.FALSE;
        }
        if (((Boolean) objValueOf).booleanValue()) {
            return;
        }
        ᛶᛴᛶᛳ.ᲈᛵᲇᛶ(r2);
    }
}

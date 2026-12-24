package yyds;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛷᛶᛲᛲ implements View.OnClickListener {
    public final /* synthetic */ int ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 1;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᛷᛶᛲᛲ(int i, List list, ᛷᛷᛳᛸ r4) {
        this.ᲁᲈᲁᛶ = r4;
        this.ᛲᛲᛸᲈ = i;
        this.ᛸᛳᛱᛷ = list;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object objInvoke;
        byte b = this.ᛴᛱᛲᛵ;
        int i = 0;
        int i2 = this.ᛲᛲᛸᲈ;
        Object obj = this.ᛸᛳᛱᛷ;
        Object obj2 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᛵᲁᲇ r7 = (ᛳᛵᲁᲇ) obj2;
                ᲈᛱᲇᛲ r4 = (ᲈᛱᲇᛲ) obj;
                ArrayList arrayList = r4.ᲈᛵᲇᛶ;
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-352325301964800L) + i2;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                if (str.length() != 0) {
                    int length = str.length();
                    while (i < length) {
                        int i3 = i + 2000;
                        if (i3 > length) {
                            i3 = length;
                        }
                        String strSubstring = str.substring(i, i3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i = i3;
                    }
                }
                int i4 = r7.ᲇᛲᛲᛳ();
                if (i4 == -1 || i4 >= arrayList.size()) {
                    return;
                }
                r4.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ(Integer.valueOf(i4), ((ᛵᛶᛷᲁ) arrayList.get(i4)).ᛶᛴᛵᲁ);
                return;
            case 1:
                ᛷᛷᛳᛸ r8 = (ᛷᛷᛳᛸ) obj2;
                r8.ᛴᛱᛲᛵ = i2;
                for (Object obj3 : (List) obj) {
                    int i5 = i + 1;
                    if (i < 0) {
                        ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                        throw null;
                    }
                    LinearLayout linearLayout = (LinearLayout) obj3;
                    if (i == r8.ᛴᛱᛲᛵ) {
                        linearLayout.setAlpha(1.0f);
                        linearLayout.setBackgroundResource(1711800430);
                        linearLayout.setElevation(8.0f);
                    } else {
                        linearLayout.setAlpha(0.5f);
                        linearLayout.setBackgroundResource(1711800431);
                        linearLayout.setElevation(0.0f);
                    }
                    i = i5;
                }
                return;
            case 2:
                Method method = (Method) obj;
                Object obj4 = ((WeakReference) obj2).get();
                if (obj4 != null) {
                    try {
                        objInvoke = method.invoke(obj4, Integer.valueOf(i2));
                        break;
                    } catch (Throwable th) {
                        objInvoke = new ᛴᲇᛴᛶ(th);
                    }
                    Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                    if (th2 != null) {
                        String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-987770008375296L) + i2;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, th2);
                        return;
                    }
                    return;
                }
                return;
            default:
                ᛶᲀᛳᛲ r9 = (ᛶᲀᛳᛲ) obj2;
                ᲈᲁᛴᛳ r5 = (ᲈᲁᛴᛳ) obj;
                Object tag = view.getTag();
                ᛱᛱᛷᲀ r2 = tag instanceof ᛱᛱᛷᲀ ? (ᛱᛱᛷᲀ) tag : null;
                if (r2 != null) {
                    ᲇᛱᛳᛶ.ᛷᲀᛴᛱ(r9, r5, i2, r2);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ᛷᛶᛲᛲ(int i, ᛳᛵᲁᲇ r3, ᲈᛱᲇᛲ r4) {
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = r4;
    }

    public /* synthetic */ ᛷᛶᛲᛲ(WeakReference weakReference, Method method, int i) {
        this.ᲁᲈᲁᛶ = weakReference;
        this.ᛸᛳᛱᛷ = method;
        this.ᛲᛲᛸᲈ = i;
    }

    public /* synthetic */ ᛷᛶᛲᛲ(ᛶᲀᛳᛲ r1, ᲈᲁᛴᛳ r2, Context context, int i) {
        this.ᲁᲈᲁᛶ = r1;
        this.ᛸᛳᛱᛷ = r2;
        this.ᛲᛲᛸᲈ = i;
    }
}

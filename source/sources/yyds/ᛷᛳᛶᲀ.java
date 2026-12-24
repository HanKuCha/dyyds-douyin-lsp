package yyds;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛷᛳᛶᲀ implements Runnable {
    public final /* synthetic */ TextView ᛱᛸᛷᛸ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ LinkedHashMap ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᲀᛳᛶ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛳᲈᲁᛲ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛵᛷᛶ;
    public final /* synthetic */ TextView ᛵᛸᛵᛴ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛵᲇᛴᲇ;
    public final /* synthetic */ TextView ᛶᛱᛳᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛶᛲᲁᲀ;
    public final /* synthetic */ TextView ᛶᲈᛸ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᛸᛳᛱᛷ;
    public final /* synthetic */ TextView ᛸᛳᛶᲁ;
    public final /* synthetic */ TextView ᛸᛴᲈᛳ;
    public final /* synthetic */ Dialog ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲀᲈᛳᲁ;
    public final /* synthetic */ Object ᲁᛱᲀᲈ;
    public final /* synthetic */ Context ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛶᲇᛸᛵ ᲁᛵᛵᛶ;
    public final /* synthetic */ TextView ᲁᛵᲀᛵ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᲈᛳᛸ;
    public final /* synthetic */ int ᲁᲈᲁᛶ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲇᛵᲀᛷ;
    public final /* synthetic */ View ᲇᲀᛴᛸ;
    public final /* synthetic */ ᛱᛴᛱᲇ ᲇᲈᛱᛵ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲇᲈᛷᲈ;
    public final /* synthetic */ TextView ᲈᛴᛱᲇ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲈᛶᛱᛳ;

    public /* synthetic */ ᛷᛳᛶᲀ(Handler handler, ᲇᲇᛱᛱ r3, int i, ᛷᛷᛳᛸ r5, Dialog dialog, ᲇᲇᛱᛱ r7, ᲇᲇᛱᛱ r8, ᛶᲀᛳᛲ r9, Context context, LinkedHashMap linkedHashMap, ᛱᛴᛱᲇ r12, ᛶᲀᛳᛲ r13, TextView textView, TextView textView2, ᛶᲀᛳᛲ r16, ᛶᲀᛳᛲ r17, TextView textView3, TextView textView4, TextView textView5, ᛶᲀᛳᛲ r21, ᲇᲇᛱᛱ r22, ᛶᲀᛳᛲ r23, ᛶᲇᛸᛵ r24, View view, TextView textView6, ᛶᲀᛳᛲ r27, ᛶᲀᛳᛲ r28, TextView textView7, TextView textView8) {
        this.ᲁᛱᲀᲈ = handler;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = i;
        this.ᛸᛳᛱᛷ = r5;
        this.ᲀᛵᛵᲁ = dialog;
        this.ᛷᲈᛸᲀ = r7;
        this.ᲁᲈᛳᛸ = r8;
        this.ᛶᛲᲁᲀ = r9;
        this.ᲁᛱᲇᛳ = context;
        this.ᛲᛴᲁᛷ = linkedHashMap;
        this.ᲇᲈᛱᛵ = r12;
        this.ᛵᛷᛶ = r13;
        this.ᛸᛳᛶᲁ = textView;
        this.ᲁᛵᲀᛵ = textView2;
        this.ᲈᛶᛱᛳ = r16;
        this.ᛵᲇᛴᲇ = r17;
        this.ᛸᛴᲈᛳ = textView3;
        this.ᲈᛴᛱᲇ = textView4;
        this.ᛶᛱᛳᛸ = textView5;
        this.ᲇᲈᛷᲈ = r21;
        this.ᛳᲈᲁᛲ = r22;
        this.ᛲᲀᛳᛶ = r23;
        this.ᲁᛵᛵᛶ = r24;
        this.ᲇᲀᛴᛸ = view;
        this.ᛱᛸᛷᛸ = textView6;
        this.ᲇᛵᲀᛷ = r27;
        this.ᲀᲈᛳᲁ = r28;
        this.ᛶᲈᛸ = textView7;
        this.ᛵᛸᛵᛴ = textView8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        ᛶᲀᛳᛲ r16;
        List listSingletonList;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj2 = this.ᲁᛱᲀᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Handler handler = (Handler) obj2;
                try {
                    ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
                    obj = ᛵᛸᛶᛳ.ᛸᛳᛱᛷ();
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                handler.post(new ᛷᛳᛶᲀ(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ, this.ᛸᛳᛱᛷ, this.ᲀᛵᛵᲁ, this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, obj, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, this.ᲈᛴᛱᲇ, this.ᛶᛱᛳᛸ, this.ᲇᲈᛷᲈ, this.ᛳᲈᲁᛲ, this.ᛲᲀᛳᛶ, this.ᲁᛵᛵᛶ, this.ᲇᲀᛴᛸ, this.ᛱᛸᛷᛸ, this.ᲇᛵᲀᛷ, this.ᲀᲈᛳᲁ, this.ᛶᲈᛸ, this.ᛵᛸᛵᛴ));
                break;
            default:
                if (!this.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ) {
                    if (this.ᲁᲈᲁᛶ == this.ᛸᛳᛱᛷ.ᛴᛱᛲᛵ && this.ᲀᛵᛵᲁ.isShowing()) {
                        ᲇᲇᛱᛱ r12 = this.ᛷᲈᛸᲀ;
                        r12.ᛴᛱᛲᛵ = false;
                        ᲇᲇᛱᛱ r6 = this.ᲁᲈᛳᛸ;
                        r6.ᛴᛱᛲᛵ = true;
                        boolean z = obj2 instanceof ᛴᲇᛴᛶ;
                        ᛶᲀᛳᛲ r7 = this.ᛶᛲᲁᲀ;
                        Context context = this.ᲁᛱᲇᛳ;
                        ᛶᲀᛳᛲ r11 = this.ᛵᛷᛶ;
                        if (z) {
                            r16 = r11;
                        } else {
                            ᛷᲁᲁᛷ r4 = new ᛷᲁᲁᛷ(new ᛵᛱᲇᲇ(ᲇᛸᛴᲇ.ᲁᛳᛵᲀ(new ᛵᛴᛲᛷ((List) obj2, (byte) 1), new ᲈᲁᛲᛵ((byte) 8))), new ᲈᲁᛲᛵ((byte) 9));
                            if (r4.hasNext()) {
                                Object next = r4.next();
                                if (r4.hasNext()) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(next);
                                    while (r4.hasNext()) {
                                        arrayList.add(r4.next());
                                    }
                                    listSingletonList = arrayList;
                                } else {
                                    listSingletonList = Collections.singletonList(next);
                                }
                            } else {
                                listSingletonList = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                            }
                            r7.ᛴᛱᛲᛵ = listSingletonList;
                            r16 = r11;
                            ᛴᛳᛳᛵ.ᲀᛷᛲᲈ(context, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, r16, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, listSingletonList);
                        }
                        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                        ᛶᲀᛳᛲ r14 = this.ᲈᛶᛱᛳ;
                        if (th2 != null) {
                            String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-303968265179136L) + th2.getMessage();
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
                            String message = th2.getMessage();
                            if (message == null) {
                                message = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-304079934328832L);
                            }
                            r14.ᛴᛱᛲᛵ = message;
                        }
                        ᛴᛳᛳᛵ.ᲇᛳᛸᛱ(this.ᛵᲇᛴᲇ, this.ᛸᛴᲈᛳ, this.ᲈᛴᛱᲇ, r6, r7, this.ᛶᛱᛳᛸ, context, this.ᲇᲈᛷᲈ, r16, r12, this.ᛳᲈᲁᛲ, r14, this.ᛲᲀᛳᛶ, this.ᲁᛵᛵᛶ, this.ᲇᲀᛴᛸ, this.ᛱᛸᛷᛸ, this.ᲇᛵᲀᛷ, this.ᲀᲈᛳᲁ, this.ᛶᲈᛸ, this.ᛵᛸᛵᛴ, false);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ᛷᛳᛶᲀ(ᲇᲇᛱᛱ r2, int i, ᛷᛷᛳᛸ r4, Dialog dialog, ᲇᲇᛱᛱ r6, ᲇᲇᛱᛱ r7, Object obj, ᛶᲀᛳᛲ r9, Context context, LinkedHashMap linkedHashMap, ᛱᛴᛱᲇ r12, ᛶᲀᛳᛲ r13, TextView textView, TextView textView2, ᛶᲀᛳᛲ r16, ᛶᲀᛳᛲ r17, TextView textView3, TextView textView4, TextView textView5, ᛶᲀᛳᛲ r21, ᲇᲇᛱᛱ r22, ᛶᲀᛳᛲ r23, ᛶᲇᛸᛵ r24, View view, TextView textView6, ᛶᲀᛳᛲ r27, ᛶᲀᛳᛲ r28, TextView textView7, TextView textView8) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = i;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = dialog;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = r7;
        this.ᲁᛱᲀᲈ = obj;
        this.ᛶᛲᲁᲀ = r9;
        this.ᲁᛱᲇᛳ = context;
        this.ᛲᛴᲁᛷ = linkedHashMap;
        this.ᲇᲈᛱᛵ = r12;
        this.ᛵᛷᛶ = r13;
        this.ᛸᛳᛶᲁ = textView;
        this.ᲁᛵᲀᛵ = textView2;
        this.ᲈᛶᛱᛳ = r16;
        this.ᛵᲇᛴᲇ = r17;
        this.ᛸᛴᲈᛳ = textView3;
        this.ᲈᛴᛱᲇ = textView4;
        this.ᛶᛱᛳᛸ = textView5;
        this.ᲇᲈᛷᲈ = r21;
        this.ᛳᲈᲁᛲ = r22;
        this.ᛲᲀᛳᛶ = r23;
        this.ᲁᛵᛵᛶ = r24;
        this.ᲇᲀᛴᛸ = view;
        this.ᛱᛸᛷᛸ = textView6;
        this.ᲇᛵᲀᛷ = r27;
        this.ᲀᲈᛳᲁ = r28;
        this.ᛶᲈᛸ = textView7;
        this.ᛵᛸᛵᛴ = textView8;
    }
}

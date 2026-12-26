package yyds;

import android.app.Activity;
import android.content.Context;
import com.android.NativeUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᛵᲇᛸ implements Runnable {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    static {
        NativeUtil.classesInit0(287);
    }

    public /* synthetic */ ᛶᛵᲇᛸ(Activity activity, String str, ᲀᛲᲁᛸ r4, Field field, Object obj, Method method, Object obj2, ArrayList arrayList) {
        this.ᛲᛲᛸᲈ = activity;
        this.ᲁᲈᲁᛶ = str;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = field;
        this.ᛷᲈᛸᲀ = obj;
        this.ᛶᛲᲁᲀ = method;
        this.ᲁᲈᛳᛸ = obj2;
        this.ᲁᛱᲇᛳ = arrayList;
    }

    @Override // java.lang.Runnable
    public final native void run();

    public /* synthetic */ ᛶᛵᲇᛸ(ᛱᛴᛱᛱ r2, Context context, ᛶᲀᛳᛲ r4, ᛶᲀᛳᛲ r5, ᛶᲀᛳᛲ r6, ᛶᲀᛳᛲ r7, ᛶᲀᛳᛲ r8, ᛵᲈᛸᛸ r9) {
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = context;
        this.ᛸᛳᛱᛷ = r4;
        this.ᲀᛵᛵᲁ = r5;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = r7;
        this.ᛶᛲᲁᲀ = r8;
        this.ᲁᛱᲇᛳ = r9;
    }
}

package yyds;

import android.view.View;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲈᛶᛱᛱ implements Runnable {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲈᛶᛱᛱ(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = obj3;
        this.ᲀᛵᛵᲁ = obj4;
        this.ᛷᲈᛸᲀ = obj5;
        this.ᲁᲈᛳᛸ = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        Object obj;
        Object objInvoke;
        int i;
        View view;
        Object obj2;
        Object obj3;
        Object objInvoke2;
        Object obj4;
        Object objInvoke3;
        long j2 = -940770181255168L;
        boolean z = true;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᲀᲈᲀ r1 = (ᛳᲀᲈᲀ) this.ᛲᛲᛸᲈ;
                ᛴᛲᛸᛶ r8 = (ᛴᛲᛸᛶ) this.ᲁᲈᲁᛶ;
                Object obj5 = this.ᛸᛳᛱᛷ;
                Object obj6 = this.ᲀᛵᛵᲁ;
                String str = (String) this.ᛷᲈᛸᲀ;
                Long l = (Long) this.ᲁᲈᛳᛸ;
                ᛴᛲᲁᛳ r12 = ᛴᛲᲁᛳ.ᛶᛴᛵᲁ;
                ᛳᲀᲈᲀ r13 = ᛴᛲᲁᛳ.ᲇᛲᛲᛳ();
                int i2 = 0;
                if (!r13.ᛶᛴᛵᲁ() || !r13.equals(r1)) {
                    ᛴᛲᲁᛳ.ᛲᛴᲁᛷ(r8, false);
                    return;
                }
                if (!ᛴᛲᲁᛳ.ᲁᲈᲁᛶ(obj5, r8, obj6, str)) {
                    ᛴᛲᲁᛳ.ᛲᛴᲁᛷ(r8, false);
                    return;
                }
                Method method = ᛴᛲᲁᛳ.ᛲᛴᲁᛷ;
                if (method == null) {
                    ᛴᛲᲁᛳ.ᛲᛴᲁᛷ(r8, false);
                    return;
                }
                Class<?>[] parameterTypes = method.getParameterTypes();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-947874057162752L);
                Class cls = (Class) ᲁᲇᲁᲈ.ᲇᛳᛸᛱ(1, parameterTypes);
                if (cls == null) {
                    ᛴᛲᲁᛳ.ᛲᛴᲁᛷ(r8, false);
                    return;
                }
                Object[] enumConstants = cls.getEnumConstants();
                if (enumConstants != null) {
                    int length = enumConstants.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            Object obj7 = enumConstants[i3];
                            Enum r2 = obj7 instanceof Enum ? (Enum) obj7 : null;
                            j = j2;
                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2 != null ? r2.name() : null, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-947972841410560L)) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(obj7.toString(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-948002906181632L))) {
                                obj = obj7;
                            } else {
                                i3++;
                                j2 = j;
                            }
                        } else {
                            j = j2;
                            obj = null;
                        }
                    }
                    if (obj != null) {
                        synchronized (r8) {
                            if (r8.ᲀᛵᛵᲁ == l.longValue() && r8.ᛲᛲᛸᲈ && !r8.ᲁᲈᲁᛶ && (i = r8.ᛴᛱᛲᛵ) > 0) {
                                r8.ᛲᛲᛸᲈ = false;
                                r8.ᲁᲈᲁᛶ = true;
                                r8.ᛴᛱᛲᛵ = i - 1;
                            } else {
                                z = false;
                            }
                            break;
                        }
                        if (z) {
                            try {
                                objInvoke = method.invoke(obj5, obj6, obj);
                                break;
                            } catch (Throwable th) {
                                objInvoke = new ᛴᲇᛴᛶ(th);
                            }
                            Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                            if (th2 != null) {
                                ᛴᛲᲁᛳ r3 = ᛴᛲᲁᛳ.ᛶᛴᛵᲁ;
                                ᛴᛲᲁᛳ.ᛲᛴᲁᛷ(r8, false);
                                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-948243424350208L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, th2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                ᛴᛲᲁᛳ r0 = ᛴᛲᲁᛳ.ᛶᛴᛵᲁ;
                ᛴᛲᲁᛳ.ᛲᛴᲁᛷ(r8, false);
                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-948032970952704L);
                if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str3, -940568317792256L) != 0) {
                    int length2 = str3.length();
                    while (i2 < length2) {
                        int i4 = i2 + 2000;
                        if (i4 > length2) {
                            i4 = length2;
                        }
                        String strSubstring = str3.substring(i2, i4);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                        i2 = i4;
                    }
                    return;
                }
                return;
            default:
                ArrayList<ᛵᛳᛸ> arrayList = (ArrayList) this.ᛲᛲᛸᲈ;
                ArrayList<ᲇᲀᛶᛲ> arrayList2 = (ArrayList) this.ᲁᲈᲁᛶ;
                ArrayList<ᲇᲀᛶᛲ> arrayList3 = (ArrayList) this.ᛸᛳᛱᛷ;
                Method method2 = (Method) this.ᲀᛵᛵᲁ;
                Method method3 = (Method) this.ᛷᲈᛸᲀ;
                ᛸᲀᛷᛶ r15 = (ᛸᲀᛷᛶ) this.ᲁᲈᛳᛸ;
                for (ᛵᛳᛸ r4 : arrayList) {
                    ImageView imageView = r4.ᲇᛲᛲᛳ;
                    if (imageView == null || imageView.isAttachedToWindow()) {
                        if (method2 != null) {
                            try {
                                objInvoke3 = method2.invoke(r4.ᛶᛴᛵᲁ, r4.ᲈᛵᲇᛶ);
                            } catch (Throwable th3) {
                                obj4 = new ᛴᲇᛴᛶ(th3);
                            }
                        } else {
                            objInvoke3 = null;
                        }
                        obj4 = objInvoke3;
                        Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj4);
                        if (th4 != null) {
                            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-973862904270848L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, th4);
                        }
                        break;
                    }
                }
                for (ᲇᲀᛶᛲ r5 : arrayList2) {
                    Object obj8 = r5.ᛴᛱᛲᛵ;
                    View view2 = (View) r5.ᛲᛲᛸᲈ;
                    if (view2 != null && view2.isAttachedToWindow()) {
                        if (method3 != null) {
                            try {
                                objInvoke2 = method3.invoke(obj8, null);
                            } catch (Throwable th5) {
                                obj3 = new ᛴᲇᛴᛶ(th5);
                            }
                        } else {
                            objInvoke2 = null;
                        }
                        obj3 = objInvoke2;
                        Throwable th6 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj3);
                        if (th6 != null) {
                            String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-973914443878400L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, th6);
                        }
                        break;
                    }
                }
                for (ᲇᲀᛶᛲ r6 : arrayList3) {
                    Object obj9 = r6.ᛴᛱᛲᛵ;
                    ᛷᲈᛳᛸ r14 = (ᛷᲈᛳᛸ) r6.ᛲᛲᛸᲈ;
                    WeakReference weakReference = r14.ᛸᛲᛵᲁ;
                    if (weakReference != null && (view = (View) weakReference.get()) != null && view.isAttachedToWindow()) {
                        ᲁᛷᛸᲀ r16 = ᲁᛷᛸᲀ.ᛲᛲᛸᲈ;
                        try {
                            r16.getClass();
                            if (ᲁᛷᛸᲀ.ᛴᛸᲁᛷ() == 0) {
                                ᲁᛷᛸᲀ.ᛶᛲᲈᲈ(r14);
                            } else if (r15 != null) {
                                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-973965983485952L);
                                WeakReference weakReference2 = r14.ᲇᛲᛲᛳ;
                                ᲁᛷᛸᲀ.ᲀᲈᛳᲁ(r16, obj9, r14, r15, str6, null, weakReference2 != null ? weakReference2.get() : null, 16);
                            }
                            obj2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                        } catch (Throwable th7) {
                            obj2 = new ᛴᲇᛴᛶ(th7);
                        }
                        Throwable th8 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                        if (th8 != null) {
                            String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-973991753289728L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str7, th8);
                        }
                    }
                }
                return;
        }
    }
}

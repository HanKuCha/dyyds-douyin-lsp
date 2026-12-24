package yyds;

import android.app.Activity;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲈᲇᛶᲁ implements Runnable {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ Object ᛲᛴᲁᛷ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛵᛷᛶ;
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᛸᛳᛶᲁ;
    public final /* synthetic */ Object ᲀᛵᛵᲁ;
    public final /* synthetic */ Object ᲁᛱᲇᛳ;
    public final /* synthetic */ Object ᲁᲈᛳᛸ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;
    public final /* synthetic */ Object ᲇᲈᛱᛵ;

    public /* synthetic */ ᲈᲇᛶᲁ(ᛶᲀᛳᛲ r2, ᲇᲇᛱᛱ r3, ᛶᲀᛳᛲ r4, ᛲᲁᲇᛱ r5, ᛶᲀᛳᛲ r6, ᲇᲇᛱᛱ r7, ᛳᲇᲁᛱ r8, TextView textView, CustomRecyclerView customRecyclerView, TextView textView2, List list, LinkedHashSet linkedHashSet) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲀᛵᛵᲁ = r3;
        this.ᲁᲈᲁᛶ = r4;
        this.ᲁᲈᛳᛸ = r5;
        this.ᛸᛳᛱᛷ = r6;
        this.ᛷᲈᛸᲀ = r7;
        this.ᛶᛲᲁᲀ = r8;
        this.ᲁᛱᲇᛳ = textView;
        this.ᲇᲈᛱᛵ = customRecyclerView;
        this.ᛲᛴᲁᛷ = textView2;
        this.ᛵᛷᛶ = list;
        this.ᛸᛳᛶᲁ = linkedHashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objInvoke;
        Object objInvoke2;
        Object objInvoke3;
        Method method;
        int i;
        Activity activity;
        Method method2;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj2 = this.ᛸᛳᛶᲁ;
        Object obj3 = this.ᛵᛷᛶ;
        Object obj4 = this.ᲇᲈᛱᛵ;
        Object obj5 = this.ᛲᛴᲁᛷ;
        Object obj6 = this.ᲁᛱᲇᛳ;
        Object obj7 = this.ᛶᛲᲁᲀ;
        Object obj8 = this.ᲁᲈᛳᛸ;
        Object obj9 = this.ᛷᲈᛸᲀ;
        Object obj10 = this.ᲀᛵᛵᲁ;
        Object obj11 = this.ᛸᛳᛱᛷ;
        Object obj12 = this.ᲁᲈᲁᛶ;
        Object obj13 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲇᲇᛱᛱ r10 = (ᲇᲇᛱᛱ) obj10;
                ᛶᲀᛳᛲ r16 = (ᛶᲀᛳᛲ) obj12;
                ᛲᲁᲇᛱ r17 = (ᛲᲁᲇᛱ) obj8;
                ᛶᲀᛳᛲ r19 = (ᛶᲀᛳᛲ) obj11;
                ᲇᲇᛱᛱ r20 = (ᲇᲇᛱᛱ) obj9;
                ᛳᲇᲁᛱ r21 = (ᛳᲇᲁᛱ) obj7;
                TextView textView = (TextView) obj6;
                CustomRecyclerView customRecyclerView = (CustomRecyclerView) obj4;
                TextView textView2 = (TextView) obj5;
                List list = (List) obj3;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj2;
                ((ᛶᲀᛳᛲ) obj13).ᛴᛱᛲᛵ = null;
                if (!r10.ᛴᛱᛲᛵ) {
                    ᛳᛷᲁᲈ.ᲀᛵᛵᲁ(r16, r17, r10, r19, r20, r21, textView, customRecyclerView, textView2, list, linkedHashSet, true);
                }
                break;
            case 1:
                String str = (String) obj12;
                Method method3 = (Method) obj11;
                Method method4 = (Method) obj10;
                Method method5 = (Method) obj9;
                Method method6 = (Method) obj8;
                Method method7 = (Method) obj7;
                Method method8 = (Method) obj6;
                Method method9 = (Method) obj5;
                Method method10 = (Method) obj4;
                Method method11 = (Method) obj3;
                Method method12 = (Method) obj2;
                ᛵᲁᛴᛶ.ᛲᛲᛸᲈ.getClass();
                try {
                    if (ᛵᲁᛴᛶ.ᛵᛸᛵᛴ().ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method3.invoke(obj13, null), Boolean.TRUE) && (objInvoke = method5.invoke(obj13, null)) != null && (objInvoke2 = method6.invoke(objInvoke, null)) != null && (objInvoke3 = method4.invoke(obj13, str)) != null) {
                        if (objInvoke3 != objInvoke2) {
                            String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1071513280712704L).concat(str);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                            if (strConcat.length() != 0) {
                                int length = strConcat.length();
                                int i2 = 0;
                                while (i2 < length) {
                                    int i3 = i2 + 2000;
                                    if (i3 > length) {
                                        i3 = length;
                                    }
                                    String strSubstring = strConcat.substring(i2, i3);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                    i2 = i3;
                                }
                            }
                        } else {
                            Object objInvoke4 = method7.invoke(objInvoke, null);
                            if (objInvoke4 != null && (method = ᛵᲁᛴᛶ.ᲇᛱᲈᛵ(method11, method12)) != null) {
                                ᛵᲁᛴᛶ.ᛷᲀᛴᛱ(str, objInvoke4, method8, method9, method10, method, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1071633539796992L));
                            }
                        }
                    }
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1071646424698880L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, th2);
                }
                break;
            default:
                ᛷᛱᲇᛶ r0 = (ᛷᛱᲇᛶ) obj13;
                String str3 = r0.ᛸᛲᛵᲁ;
                Method method13 = (Method) obj12;
                Method method14 = (Method) obj11;
                Method method15 = (Method) obj10;
                Method method16 = (Method) obj9;
                Method method17 = (Method) obj8;
                Method method18 = (Method) obj7;
                Method method19 = (Method) obj6;
                Method method20 = (Method) obj5;
                Method method21 = (Method) obj4;
                Method method22 = (Method) obj3;
                Method method23 = (Method) obj2;
                ᛵᲁᛴᛶ.ᛲᛲᛸᲈ.getClass();
                try {
                    ᛴᲀᛷᛱ r3 = ᛴᲀᛷᛱ.ᛶᛴᛵᲁ;
                    boolean z = ᛵᲁᛴᛶ.ᛵᛸᛵᛴ().ᛶᛴᛵᲁ;
                    boolean z2 = r0.ᛲᛲᛸᲈ;
                    Object obj14 = r0.ᛶᛴᛵᲁ;
                    boolean z3 = r3.ᛸᛲᛵᲁ();
                    if (!z || !z2 || !z3) {
                        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1071693669339136L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (str4.length() != 0) {
                            int length2 = str4.length();
                            int i4 = 0;
                            while (i4 < length2) {
                                int i5 = i4 + 2000;
                                if (i5 > length2) {
                                    i5 = length2;
                                }
                                String strSubstring2 = str4.substring(i4, i5);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                i4 = i5;
                            }
                        }
                    } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method16.invoke(obj14, null), Boolean.TRUE)) {
                        Object objInvoke5 = method13.invoke(obj14, null);
                        Aweme aweme = objInvoke5 instanceof Aweme ? (Aweme) objInvoke5 : null;
                        if (aweme != null) {
                            if (aweme == r0.ᲈᛵᲇᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(aweme.aid, str3)) {
                                Object objInvoke6 = method14.invoke(obj14, null);
                                if (objInvoke6 != null) {
                                    if (objInvoke6 != r0.ᲇᛲᛲᛳ) {
                                        String strConcat2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072148935872512L).concat(str3);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                        if (strConcat2.length() != 0) {
                                            int length3 = strConcat2.length();
                                            int i6 = 0;
                                            while (i6 < length3) {
                                                int i7 = i6 + 2000;
                                                if (i7 > length3) {
                                                    i7 = length3;
                                                }
                                                String strSubstring3 = strConcat2.substring(i6, i7);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                                                i6 = i7;
                                            }
                                        }
                                    } else {
                                        Integer num = ᛵᲁᛴᛶ.ᲁᛱᲀᲈ(objInvoke6);
                                        if (num != null) {
                                            int iIntValue = num.intValue();
                                            int i8 = r0.ᛴᛱᛲᛵ;
                                            if (i8 > 0 && (i = r0.ᲇᛸᛵᛶ) == i8 - 1 && iIntValue == i) {
                                                Object objInvoke7 = method15.invoke(obj14, null);
                                                if (objInvoke7 != null && (activity = ᛵᲁᛴᛶ.ᛶᲈᛸ()) != null) {
                                                    if (method17.invoke(objInvoke7, null) != activity) {
                                                        String strConcat3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072509713125376L).concat(str3);
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                        if (strConcat3.length() != 0) {
                                                            int length4 = strConcat3.length();
                                                            int i9 = 0;
                                                            while (i9 < length4) {
                                                                int i10 = i9 + 2000;
                                                                if (i10 > length4) {
                                                                    i10 = length4;
                                                                }
                                                                String strSubstring4 = strConcat3.substring(i9, i10);
                                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                                                                i9 = i10;
                                                            }
                                                        }
                                                    } else {
                                                        Object objInvoke8 = method18.invoke(objInvoke7, null);
                                                        if (objInvoke8 != null && (method2 = ᛵᲁᛴᛶ.ᲇᛱᲈᛵ(method22, method23)) != null) {
                                                            ᛵᲁᛴᛶ.ᛷᲀᛴᛱ(str3, objInvoke8, method19, method20, method21, method2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072720166522880L));
                                                        }
                                                    }
                                                }
                                            } else {
                                                String strConcat4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072333619466240L).concat(str3);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                                if (strConcat4.length() != 0) {
                                                    int length5 = strConcat4.length();
                                                    int i11 = 0;
                                                    while (i11 < length5) {
                                                        int i12 = i11 + 2000;
                                                        if (i12 > length5) {
                                                            i12 = length5;
                                                        }
                                                        String strSubstring5 = strConcat4.substring(i11, i12);
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring5);
                                                        i11 = i12;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1071951367376896L) + str3 + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072080216395776L) + aweme.aid;
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                                if (str5.length() != 0) {
                                    int length6 = str5.length();
                                    int i13 = 0;
                                    while (i13 < length6) {
                                        int i14 = i13 + 2000;
                                        if (i14 > length6) {
                                            i14 = length6;
                                        }
                                        String strSubstring6 = str5.substring(i13, i14);
                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring6);
                                        i13 = i14;
                                    }
                                }
                            }
                        }
                    } else {
                        String strConcat5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1071801043521536L).concat(str3);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                        if (strConcat5.length() != 0) {
                            int length7 = strConcat5.length();
                            int i15 = 0;
                            while (i15 < length7) {
                                int i16 = i15 + 2000;
                                if (i16 > length7) {
                                    i16 = length7;
                                }
                                String strSubstring7 = strConcat5.substring(i15, i16);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring7);
                                i15 = i16;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    obj = new ᛴᲇᛴᛶ(th3);
                }
                Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th4 != null) {
                    String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072733051424768L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str6, th4);
                }
                break;
        }
    }

    public /* synthetic */ ᲈᲇᛶᲁ(Object obj, Object obj2, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
        this.ᲁᲈᲁᛶ = obj2;
        this.ᛸᛳᛱᛷ = method;
        this.ᲀᛵᛵᲁ = method2;
        this.ᛷᲈᛸᲀ = method3;
        this.ᲁᲈᛳᛸ = method4;
        this.ᛶᛲᲁᲀ = method5;
        this.ᲁᛱᲇᛳ = method6;
        this.ᛲᛴᲁᛷ = method7;
        this.ᲇᲈᛱᛵ = method8;
        this.ᛵᛷᛶ = method9;
        this.ᛸᛳᛶᲁ = method10;
    }
}

package yyds;

import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛸᛴᛴᲁ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛸᛴᛴᲁ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        Class<?> returnType;
        Object obj;
        Object obj2;
        ArrayList<ᲇᲀᛶᛲ> arrayList;
        Object objInvoke;
        Object obj3;
        int i = 0;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                return ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().getInvoker(Object.class.getDeclaredConstructor(null));
            case 1:
                return ᲀᲈᛶᛵ.ᲁᲈᲁᛶ;
            case 2:
                return ᲀᲈᛶᛵ.ᲁᲈᲁᛶ;
            case 3:
                return null;
            case 4:
                return new ᛷᛷᛶᛶ();
            case 5:
                try {
                    ᲁᛷᲁᛳ r11 = ᛸᛳᛱ.ᲁᲈᲁᛶ(ᛸᛳᛱ.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-797013330890752L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-797172244680704L), 2);
                    if (r11 != null) {
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        obj = r11.ᲈᛵᲇᛶ(ᛴᲁᲀᛱ.ᲁᛱᲇᛳ(), null);
                    } else {
                        obj = null;
                    }
                    break;
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
                if (th2 != null) {
                    String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-853951712333824L).concat(th2.getClass().getSimpleName());
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940667102040064L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
                    if (strConcat.length() != 0) {
                        int length = strConcat.length();
                        while (i < length) {
                            int i2 = i + 2000;
                            if (i2 > length) {
                                i2 = length;
                            }
                            String strSubstring = strConcat.substring(i, i2);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                            i = i2;
                        }
                    }
                }
                return (Method) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
            case 6:
                ᛵᲈᲁᛴ r12 = ᛵᲈᲁᛴ.ᛲᛲᛸᲈ;
                try {
                    ᲁᛷᲁᛳ r4 = ᛸᛳᛱ.ᲁᲈᲁᛶ(ᛸᛳᛱ.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-764242730422272L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-764337219702784L), 2);
                    if (r4 != null) {
                        Method method = r4.ᲈᛵᲇᛶ(r12.ᛶᛴᛵᲁ(), null);
                        method.setAccessible(true);
                        obj2 = method;
                    } else {
                        obj2 = null;
                    }
                    break;
                } catch (Throwable th3) {
                    obj2 = new ᛴᲇᛴᛶ(th3);
                }
                Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th4 != null) {
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1206620066942976L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th4);
                }
                return (Method) (obj2 instanceof ᛴᲇᛴᛶ ? null : obj2);
            case 7:
                ᲁᛷᛸᲀ.ᛲᛲᛸᲈ.getClass();
                if (ᲁᛷᛸᲀ.ᛴᛸᲁᛷ() == 5) {
                    ᲁᛷᛸᲀ.ᛸᲀᲇᛲ();
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 8:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 9:
                try {
                    Method method2 = (Method) ᛶᲁᲁᲁ.ᲁᲈᲁᛶ.getValue();
                    if (method2 == null || (returnType = method2.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 10:
                return Resources.getSystem();
            case 11:
                WeakHashMap weakHashMap = ᛲᛷᲇᛸ.ᛸᛳᛱᛷ;
                synchronized (weakHashMap) {
                    Set setEntrySet = weakHashMap.entrySet();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1217653837926400L);
                    Set<Map.Entry> set = setEntrySet;
                    arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(set, 10));
                    for (Map.Entry entry : set) {
                        arrayList.add(new ᲇᲀᛶᛲ(entry.getKey(), entry.getValue()));
                    }
                }
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (!ᛷᛸᛵᛴ.ᛳᲁᲇ()) {
                    for (ᲇᲀᛶᛲ r5 : arrayList) {
                        Object obj4 = r5.ᛴᛱᛲᛵ;
                        ᲇᛲᛴᛶ r6 = (ᲇᛲᛴᛶ) r5.ᛲᛲᛸᲈ;
                        try {
                            Method method3 = r6.ᛶᛴᛵᲁ;
                            Object[] objArr = r6.ᲈᛵᲇᛶ;
                            objInvoke = method3.invoke(obj4, Arrays.copyOf(objArr, objArr.length));
                        } catch (Throwable th5) {
                            objInvoke = new ᛴᲇᛴᛶ(th5);
                        }
                        Throwable th6 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(objInvoke);
                        if (th6 != null) {
                            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1217735442305024L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, th6);
                        }
                        break;
                    }
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object obj5 = ((ᲇᲀᛶᛲ) it.next()).ᛴᛱᛲᛵ;
                        ᛲᛷᲇᛸ.ᛲᛲᛸᲈ.getClass();
                        ᛲᛷᲇᛸ.ᛵᛸᛵᛴ(obj5);
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 12:
                ᲇᛱᛲᛵ r13 = new ᲇᛱᛲᛵ();
                r13.ᲇᛸᛵᛶ = ᲈᛵᛷᛳ.ᲇᛸᛵᛶ;
                return new ᛷᛷᛶᛶ(r13);
            case 13:
                ᛳᛶᲈᲇ r14 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                return ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(ᛸᲁᛴᛵ.ᲇᛵᲀᛷ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, ᲈᛳᛷᛷ.ᛸᛲᛵᲁ()));
            case 14:
                return ᲀᛷᛷᛱ.ᛸᛲᛵᲁ();
            case 15:
                return ᲀᛷᛷᛱ.ᛸᛲᛵᲁ();
            case 16:
                return new ᛸᲇᛳᛵ();
            case 17:
                throw new IllegalStateException("CompositionLocal LocalHostDefaultProvider not present");
            case 18:
                ᛸᛴᛶᲇ r15 = new ᛸᛴᛶᲇ();
                r15.ᲈᛴᛱᲇ = ᲀᛶᛱᛵ.ᲈᛵᲇᛶ(10L);
                r15.ᛶᛱᛳᛸ = ᲀᛶᛱᛵ.ᲈᛵᲇᛶ(30L);
                r15.ᲇᲈᛷᲈ = ᲀᛶᛱᛵ.ᲈᛵᲇᛶ(30L);
                r15.ᛴᛱᛲᛵ = true;
                return new ᛷᛳᛱᲁ(r15);
            case 19:
                ᲈᲈᲀ r16 = ᛲᛶᲁᛳ.ᛶᛴᛵᲁ;
                return ᛸᛸᛴᛲ.ᛶᛴᛵᲁ;
            case 20:
                return null;
            case 21:
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 22:
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 23:
                return ᛸᛵᛱᛶ.ᲇᛲᛲᛳ("KavaRef");
            case 24:
                ClassLoader classLoader = ᛲᛴᛶᛷ.class.getClassLoader();
                int i3 = ᲈᛱᛳᛳ.ᛶᛴᛵᲁ;
                try {
                    Class<?> clsLoadClass = classLoader.loadClass("android.os.Build");
                    obj3 = clsLoadClass;
                    if (clsLoadClass == null) {
                        obj3 = null;
                    }
                } catch (Throwable th7) {
                    obj3 = new ᛴᲇᛴᛶ(th7);
                }
                return Boolean.valueOf(((Class) (obj3 instanceof ᛴᲇᛴᛶ ? null : obj3)) != null);
            case 25:
                ᛸᛳᛱ r17 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                return ᛶᲀᲇᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-794943156654080L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-795076300640256L), true);
            case 26:
                ᛸᛳᛱ r18 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                return ᛶᲀᲇᛶ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-795110660378624L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-795218034561024L), true);
            case 27:
                return ᛸᛳᛱ.ᲁᲈᲁᛶ(ᛸᛳᛱ.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-793031896207360L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-793156450258944L), 2);
            case 28:
                return ᛸᛳᛱ.ᲁᲈᲁᛶ(ᛸᛳᛱ.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-793895184633856L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-793998263848960L), 2);
            default:
                ᛸᛳᛱ r19 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᛱᛳᛳᛵ r110 = (ᛱᛳᛳᛵ) ᛶᲀᲇᛶ.ᛲᛴᲁᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-794028328620032L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-794135702802432L), true);
                if (r110 != null) {
                    return r110.ᛶᛴᛵᲁ;
                }
                return null;
        }
    }
}

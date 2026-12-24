package yyds;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.tencent.mmkv.MMKV;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛶᲇᲁᲇ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛶᲇᲁᲇ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() throws NoSuchMethodException, ClassNotFoundException {
        Class<?> declaringClass;
        Constructor<?>[] declaredConstructors;
        Object obj;
        Object obj2;
        Object obj3;
        int i = 0;
        ApplicationInfo applicationInfo = null;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 1:
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛳᛳᲁᛲ r9 = ᛴᲁᲀᛱ.ᛴᛱᛲᛵ;
                if (r9 != null) {
                    return r9;
                }
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-881125970415616L);
                return null;
            case 2:
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                return Long.valueOf(ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().getFrameworkVersionCode());
            case 3:
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                return ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().getFrameworkVersion();
            case 4:
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ApplicationInfo applicationInfo2 = ᛴᲁᲀᛱ.ᲇᛲᛲᛳ;
                if (applicationInfo2 != null) {
                    applicationInfo = applicationInfo2;
                } else {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-880765193162752L);
                }
                return applicationInfo.sourceDir;
            case 5:
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                SharedPreferences remotePreferences = ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().getRemotePreferences(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1188598384168960L));
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1188611269070848L);
                return remotePreferences;
            case 6:
                return null;
            case 7:
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1025119043981312L);
                Class cls = Integer.TYPE;
                Method declaredMethod = View.class.getDeclaredMethod(str, cls, cls);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            case 8:
                ᛸᛳᛱ r10 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᲁᛷᲁᛳ r11 = ᛸᛳᛱ.ᛲᛲᛸᲈ(ᛴᲈᛵᛷ.ᛴᛳᛷᛶ);
                if (r11 == null) {
                    return null;
                }
                Method method = r11.ᲈᛵᲇᛶ(ᛴᛴᲀᛱ.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(), null);
                method.setAccessible(true);
                return method;
            case 9:
                return new Handler(Looper.getMainLooper());
            case 10:
                ᛸᛳᛱ r12 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᛱᛳᛳᛵ r13 = ᛸᛳᛱ.ᛴᛱᛲᛵ(ᛴᲈᛵᛷ.ᛴᛱᛴᲇ);
                return r13 != null ? r13.ᛶᛴᛵᲁ : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1178969067491328L);
            case 11:
                ᛸᛳᛱ r14 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᛱᛳᛳᛵ r15 = ᛸᛳᛱ.ᛴᛱᛲᛵ(ᛴᲈᛵᛷ.ᛷᛲᲈᛲ);
                if (r15 != null) {
                    return r15.ᛶᛴᛵᲁ;
                }
                return null;
            case 12:
                ᛸᛳᛱ r16 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᛱᛳᛳᛵ r17 = ᛸᛳᛱ.ᛴᛱᛲᛵ(ᛴᲈᛵᛷ.ᛴᛱᛴᲇ);
                if (r17 != null) {
                    return r17.ᛶᛴᛵᲁ;
                }
                return null;
            case 13:
                ᛸᛳᛱ r18 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᲁᛷᲁᛳ r19 = ᛸᛳᛱ.ᛲᛲᛸᲈ(ᛴᲈᛵᛷ.ᛵᛵᛴᛳ);
                if (r19 == null) {
                    return null;
                }
                Method method2 = r19.ᲈᛵᲇᛶ(ᛵᲇᛱᛲ.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(), null);
                method2.setAccessible(true);
                return method2;
            case 14:
                ᛸᛳᛱ r20 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᲁᛷᲁᛳ r21 = ᛸᛳᛱ.ᛲᛲᛸᲈ(ᛴᲈᛵᛷ.ᛸᛴᛶᲀ);
                if (r21 == null) {
                    return null;
                }
                Method method3 = r21.ᲈᛵᲇᛶ(ᛵᲇᛱᛲ.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(), null);
                method3.setAccessible(true);
                return method3;
            case 15:
                Class<?> cls2 = Class.forName(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1293975406776320L), false, ᛵᲇᛱᛲ.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ());
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1294211629977600L);
                return new ᛱᛲᛶᛲ(cls2);
            case 16:
                ᛸᛳᛱ r22 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᲁᛷᲁᛳ r23 = ᛸᛳᛱ.ᛲᛲᛸᲈ(ᛴᲈᛵᛷ.ᛶᛵᛲᛳ);
                ᛵᲇᛱᛲ r1 = ᛵᲇᛱᛲ.ᛲᛲᛸᲈ;
                if (r23 != null) {
                    return r23.ᛶᛴᛵᲁ(r1.ᛶᛴᛵᲁ());
                }
                r1.getClass();
                Method method4 = (Method) ᛵᲇᛱᛲ.ᲁᲈᛳᛸ.getValue();
                if (method4 == null || (declaringClass = method4.getDeclaringClass()) == null || (declaredConstructors = declaringClass.getDeclaredConstructors()) == null) {
                    return null;
                }
                int length = declaredConstructors.length;
                boolean z = false;
                Constructor<?> constructor = null;
                while (i < length) {
                    Constructor<?> constructor2 = declaredConstructors[i];
                    if (constructor2.getParameterTypes().length == 3 && ((ᛱᛲᛶᛲ) ᛵᲇᛱᛲ.ᲁᛱᲇᛳ.getValue()).ᛶᛴᛵᲁ(constructor2)) {
                        if (z) {
                            return null;
                        }
                        z = true;
                        constructor = constructor2;
                    }
                    i++;
                    z = z;
                }
                if (z) {
                    return constructor;
                }
                return null;
            case 17:
                ᛸᛳᛱ r24 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᲁᛷᲁᛳ r25 = ᛸᛳᛱ.ᛲᛲᛸᲈ(ᛴᲈᛵᛷ.ᛸᛸᛶᛸ);
                if (r25 == null) {
                    return null;
                }
                Method method5 = r25.ᲈᛵᲇᛶ(ᛵᲇᛱᛲ.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(), null);
                method5.setAccessible(true);
                return method5;
            case 18:
                ᛵᲇᛱᛲ r26 = ᛵᲇᛱᛲ.ᛲᛲᛸᲈ;
                r26.getClass();
                if (((Method) ᛵᲇᛱᛲ.ᲇᲈᛱᛵ.getValue()) != null) {
                    return null;
                }
                ᛸᛳᛱ r0 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᛴᲈᛵᛷ r2 = ᛴᲈᛵᛷ.ᛱᛶᛴᛳ;
                ᛱᲀᛳᲀ r3 = (ᛱᲀᛳᲀ) ᛶᲀᲇᛶ.ᛲᛴᲁᛷ(r2.ᛴᛱᛲᛵ, r2.ᛲᛲᛸᲈ, r2.ᲁᲈᲁᛶ);
                if (r3 == null) {
                    return null;
                }
                Field field = ᛱᲀᛳᲀ.ᛶᛴᛵᲁ(r3, r26.ᛶᛴᛵᲁ());
                field.setAccessible(true);
                return field;
            case 19:
                ᛵᲇᛱᛲ r27 = ᛵᲇᛱᛲ.ᛲᛲᛸᲈ;
                try {
                    ᛸᛳᛱ r4 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                    ᲁᛷᲁᛳ r5 = ᛸᛳᛱ.ᛲᛲᛸᲈ(ᛴᲈᛵᛷ.ᛷᛳᲈᲇ);
                    if (r5 != null) {
                        Method method6 = r5.ᲈᛵᲇᛶ(r27.ᛶᛴᛵᲁ(), null);
                        method6.setAccessible(true);
                        obj = method6;
                    } else {
                        obj = null;
                    }
                    break;
                } catch (Throwable th) {
                    obj = new ᛴᲇᛴᛶ(th);
                }
                return (Method) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
            case 20:
                ᛸᛳᛱ r28 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᛴᲈᛵᛷ r29 = ᛴᲈᛵᛷ.ᛸᲁᛴᛵ;
                List list = ᛶᲀᲇᛶ.ᲁᲈᛳᛸ(r29.ᛴᛱᛲᛵ, r29.ᛲᛲᛸᲈ, r29.ᲁᲈᲁᛶ);
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        Field field2 = ᛱᲀᛳᲀ.ᛶᛴᛵᲁ((ᛱᲀᛳᲀ) it.next(), ᛵᲇᛱᛲ.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ());
                        field2.setAccessible(true);
                        obj2 = field2;
                    } catch (Throwable th2) {
                        obj2 = new ᛴᲇᛴᛶ(th2);
                    }
                    boolean z2 = obj2 instanceof ᛴᲇᛴᛶ;
                    Object obj4 = obj2;
                    if (z2) {
                        obj4 = null;
                    }
                    Field field3 = (Field) obj4;
                    if (field3 != null) {
                        arrayList.add(field3);
                    }
                    break;
                }
                return arrayList;
            case 21:
                return ᛶᛶᛷᛶ.ᛶᛴᛵᲁ();
            case 22:
                ᛸᛳᛱ r30 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᛴᲈᛵᛷ r31 = ᛴᲈᛵᛷ.ᲇᛳᛷ;
                ᛱᲀᛳᲀ r32 = (ᛱᲀᛳᲀ) ᛶᲀᲇᛶ.ᛲᛴᲁᛷ(r31.ᛴᛱᛲᛵ, r31.ᛲᛲᛸᲈ, r31.ᲁᲈᲁᛶ);
                if (r32 == null) {
                    return null;
                }
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                Field field4 = ᛱᲀᛳᲀ.ᛶᛴᛵᲁ(r32, ᛴᲁᲀᛱ.ᲁᛱᲇᛳ());
                field4.setAccessible(true);
                return field4;
            case 23:
                ᛸᛳᛱ r33 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                ᛴᲈᛵᛷ r34 = ᛴᲈᛵᛷ.ᲁᲁᲁᛷ;
                ᛱᲀᛳᲀ r35 = (ᛱᲀᛳᲀ) ᛶᲀᲇᛶ.ᛲᛴᲁᛷ(r34.ᛴᛱᛲᛵ, r34.ᛲᛲᛸᲈ, r34.ᲁᲈᲁᛶ);
                if (r35 == null) {
                    return null;
                }
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                Field field5 = ᛱᲀᛳᲀ.ᛶᛴᛵᲁ(r35, ᛴᲁᲀᛱ.ᲁᛱᲇᛳ());
                field5.setAccessible(true);
                return field5;
            case 24:
                return null;
            case 25:
                ᛱᛶᛲᛵ.ᲈᛵᲇᛶ("Unexpected call to default provider");
                throw new ᲀᛸᛳᲀ();
            case 26:
                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-889179034095616L);
                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-889200508932096L);
                EnumMap enumMap = MMKV.ᛶᛴᛵᲁ;
                ᛱᛴᲇᛶ r6 = new ᛱᛴᲇᛶ();
                r6.ᛶᛴᛵᲁ = (byte) 2;
                r6.ᲈᛵᲇᛶ = str3;
                MMKV mmkv = MMKV.ᲈᛵᲇᛶ(str2, r6);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-889307883114496L);
                return mmkv;
            case 27:
                String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-889376602591232L);
                String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-889406667362304L);
                EnumMap enumMap2 = MMKV.ᛶᛴᛵᲁ;
                ᛱᛴᲇᛶ r7 = new ᛱᛴᲇᛶ();
                r7.ᛶᛴᛵᲁ = (byte) 2;
                r7.ᲈᛵᲇᛶ = str5;
                MMKV mmkv2 = MMKV.ᲈᛵᲇᛶ(str4, r7);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-889479681806336L);
                return mmkv2;
            case 28:
                String str6 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-889548401283072L);
                String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-889578466054144L);
                EnumMap enumMap3 = MMKV.ᛶᛴᛵᲁ;
                ᛱᛴᲇᛶ r8 = new ᛱᛴᲇᛶ();
                r8.ᛶᛴᛵᲁ = (byte) 2;
                r8.ᲈᛵᲇᛶ = str7;
                MMKV mmkv3 = MMKV.ᲈᛵᲇᛶ(str6, r8);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-889720199974912L);
                return mmkv3;
            default:
                ᛶᲇᲈᛴ r36 = ᛶᲇᲈᛴ.ᛲᛲᛸᲈ;
                try {
                    ᛸᛳᛱ r37 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                    ᛴᲈᛵᛷ r38 = ᛴᲈᛵᛷ.ᛴᛴᛷᛸ;
                    ᛱᲀᛳᲀ r39 = (ᛱᲀᛳᲀ) ᛶᲀᲇᛶ.ᛲᛴᲁᛷ(r38.ᛴᛱᛲᛵ, r38.ᛲᛲᛸᲈ, r38.ᲁᲈᲁᛶ);
                    if (r39 != null) {
                        Field field6 = ᛱᲀᛳᲀ.ᛶᛴᛵᲁ(r39, r36.ᛶᛴᛵᲁ());
                        field6.setAccessible(true);
                        obj3 = field6;
                    } else {
                        obj3 = null;
                    }
                    break;
                } catch (Throwable th3) {
                    obj3 = new ᛴᲇᛴᛶ(th3);
                }
                return (Field) (obj3 instanceof ᛴᲇᛴᛶ ? null : obj3);
        }
    }
}

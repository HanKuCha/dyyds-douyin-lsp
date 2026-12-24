package yyds;

import android.app.Activity;
import android.os.Handler;
import android.view.View;
import com.android.NativeUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.github.libxposed.api.XposedInterface;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲁᛴᛶ extends ᛳᛲᛴᲀ {
    public static final ᛵᲁᛴᛶ ᛲᛲᛸᲈ;
    public static volatile long ᛲᛴᲁᛷ;
    public static volatile ᲇᛵᲈᛱ ᛶᛲᲁᲀ;
    public static final Object ᛷᲈᛸᲀ;
    public static final WeakHashMap ᛸᛳᛱᛷ;
    public static final WeakHashMap ᲀᛵᛵᲁ;
    public static volatile long ᲁᛱᲇᛳ;
    public static volatile WeakReference ᲁᲈᛳᛸ;
    public static final ᛷᲀᛲᛶ ᲁᲈᲁᛶ;
    public static final ThreadLocal ᲇᲈᛱᛵ;

    static {
        NativeUtil.classesInit0(218);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1082242109018112L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1082302238560256L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1082366663069696L);
        ᛲᛲᛸᲈ = new ᛵᲁᛴᛶ();
        ᲁᲈᲁᛶ = new ᛷᲀᛲᛶ(new ᲈᲇᲀᛶ((byte) 0));
        ᛸᛳᛱᛷ = new WeakHashMap();
        ᲀᛵᛵᲁ = new WeakHashMap();
        ᛷᲈᛸᲀ = new Object();
        ᛶᛲᲁᲀ = new ᲇᛵᲈᛱ(1, 1, false);
        ᛲᛴᲁᛷ = Long.MIN_VALUE;
        ᲇᲈᛱᛵ = new ThreadLocal();
    }

    public static native String ᛵᛱᛲᛴ(String str, String str2, String str3);

    public static native ᲇᛵᲈᛱ ᛵᛸᛵᛴ();

    public static native Object ᛶᛲᲈᲈ(Object obj, Method method, Method method2);

    public static native void ᛶᛵ(Object obj, Method method, boolean z);

    public static native Activity ᛶᲈᛸ();

    public static native void ᛷᲀᛴᛱ(String str, Object obj, Method method, Method method2, Method method3, Method method4, String str2);

    public static native View ᲀᲈᛳᲁ(View view);

    public static native Integer ᲁᛱᲀᲈ(Object obj);

    public static native boolean ᲁᛳᛵᲀ(Object obj, String str);

    public static native Method ᲇᛱᲈᛵ(Method method, Method method2);

    @Override // yyds.ᛳᛲᛴᲀ
    public final void ᛴᛱᛲᛵ() throws NoSuchMethodException {
        Method method;
        Method method2;
        Object obj;
        Boolean bool;
        Method method3;
        ClassLoader classLoader;
        long j;
        Method method4;
        final Method method5;
        final Method method6;
        final Method method7;
        final Method method8;
        final Method method9;
        final Method method10;
        ᛴᲈᛵᛷ r13;
        Member member;
        ᛴᲈᛵᛷ r14;
        Member member2;
        Object cls;
        ᲀᛸᲁᛱ r0;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Class cls2 = Integer.TYPE;
        ᲀᛴᛷᛲ r4 = ᲀᛴᛷᛲ.ᛲᛲᛸᲈ;
        ᲁᛷᲁᛳ r5 = ᛸᛳᛱ.ᲁᲈᲁᛶ(ᛸᛳᛱ.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-777136222244864L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-777222121590784L), 2);
        if (r5 != null) {
            try {
                obj4 = r5.ᲈᛵᲇᛶ(ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(), null);
            } catch (Throwable th) {
                obj4 = new ᛴᲇᛴᛶ(th);
            }
            if (obj4 instanceof ᛴᲇᛴᛶ) {
                obj4 = null;
            }
            method = (Method) obj4;
        } else {
            method = null;
        }
        Class cls3 = Void.TYPE;
        if (r5 != null) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method != null ? method.getReturnType() : null, cls3)) {
                ᲈᛴᛱᲇ(r5, null, new ᛳᛳᲀᲀ((byte) 17));
            }
        }
        ᲁᛷᲁᛳ r6 = ᛸᛳᛱ.ᲁᲈᲁᛶ(ᛸᛳᛱ.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-777256481329152L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-777346675642368L), 2);
        if (r6 != null) {
            try {
                obj3 = r6.ᲈᛵᲇᛶ(ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(), null);
            } catch (Throwable th2) {
                obj3 = new ᛴᲇᛴᛶ(th2);
            }
            if (obj3 instanceof ᛴᲇᛴᛶ) {
                obj3 = null;
            }
            method2 = (Method) obj3;
        } else {
            method2 = null;
        }
        Class cls4 = Boolean.TYPE;
        if (method2 != null && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method2.getReturnType(), cls4) && !method2.equals(method)) {
            ᲁᛱᲇᛳ(r6, null, new ᛳᛳᲀᲀ((byte) 8));
        }
        ᛸᛳᛱ r1 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        ᲈᛴᛱᲇ(ᛸᛳᛱ.ᲁᲈᲁᛶ(r1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-777376740413440L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-777505589432320L), 2), ᛴᲈᛵᛷ.ᛴᛶᛱᲁ, new ᛳᛳᲀᲀ((byte) 13));
        ᲈᛴᛱᲇ(ᛸᛳᛱ.ᲁᲈᲁᛶ(r1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-777565718974464L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-777698862960640L), 2), ᛴᲈᛵᛷ.ᲈᛵᲇᛸ, new ᛳᛳᲀᲀ((byte) 14));
        ᲈᛴᛱᲇ(ᛸᛳᛱ.ᲁᲈᲁᛶ(r1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-777758992502784L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-777866366685184L), 2), ᛴᲈᛵᛷ.ᲀᛶᲀᛶ, new ᛳᛳᲀᲀ((byte) 15));
        ᲈᛴᛱᲇ(ᛸᛳᛱ.ᲁᲈᲁᛶ(r1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-777913611325440L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-778020985507840L), 2), ᛴᲈᛵᛷ.ᛱᛳᛶᛳ, new ᛳᛳᲀᲀ((byte) 16));
        try {
            ᲁᛷᲁᛳ r2 = ᛸᛳᛱ.ᲁᲈᲁᛶ(r1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-778085410017280L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-778214259036160L), 2);
            obj = r2 != null ? r2.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null) : null;
        } catch (Throwable th3) {
            obj = new ᛴᲇᛴᛶ(th3);
        }
        if (obj instanceof ᛴᲇᛴᛶ) {
            obj = null;
        }
        Method method11 = (Method) obj;
        boolean z = true;
        if (method11 != null) {
            try {
                cls = Class.forName(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1073209792794624L), false, method11.getDeclaringClass().getClassLoader());
            } catch (Throwable th4) {
                cls = new ᛴᲇᛴᛶ(th4);
            }
            if (cls instanceof ᛴᲇᛴᛶ) {
                cls = null;
            }
            Class<?> cls5 = (Class) cls;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-958108964229120L);
            Class<?>[] parameterTypes = method11.getParameterTypes();
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-958139029000192L);
            Class cls6 = (Class) ᲁᲇᲁᲈ.ᛸᛲᛱᲀ(parameterTypes);
            if (cls6 == null) {
                r0 = new ᛱᛵᛳᲇ((byte) 25);
            } else if (cls6.equals(String.class) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method11.getReturnType(), cls3)) {
                r0 = new ᛱᛵᛳᲇ((byte) 26);
            } else if (cls5 == null || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method11.getReturnType(), Object.class) || Modifier.isStatic(method11.getModifiers())) {
                r0 = new ᛱᛵᛳᲇ((byte) 25);
            } else {
                Field[] declaredFields = method11.getDeclaringClass().getDeclaredFields();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-958237813248000L);
                ArrayList arrayList = new ArrayList();
                int length = declaredFields.length;
                int i = 0;
                while (i < length) {
                    Field field = declaredFields[i];
                    if (!Modifier.isStatic(field.getModifiers()) && field.getType().isAssignableFrom(cls5)) {
                        try {
                            field.setAccessible(z);
                            obj2 = obj5;
                        } catch (Throwable th5) {
                            obj2 = new ᛴᲇᛴᛶ(th5);
                        }
                        if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
                            arrayList.add(field);
                        }
                    }
                    i++;
                    z = true;
                }
                r0 = new ᲁᛱᲀᲈ(arrayList, cls5, (byte) 16);
            }
            ᛵᲇᛴᲇ(method11, ᛴᲈᛵᛷ.ᲀᛴᛶᛶ, new ᲇᲁᲁᲀ(r0, (byte) 6));
        }
        ᛸᛳᛱ r3 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        ᲈᛴᛱᲇ(ᛸᛳᛱ.ᲁᲈᲁᛶ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-778274388578304L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-778394647662592L), 2), ᛴᲈᛵᛷ.ᲀᛷᲇᛷ, new ᛳᛳᲀᲀ((byte) 18));
        Class cls7 = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1073540505276416L), null, 3);
        if (cls7 != null) {
            int i2 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r7 = ᛱᛵᲀᛸ.ᲇᲀᛴᛸ(cls7);
            ((ᛷᛵᲁᛶ) r7.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛵᲁᛴᛶ r8 = ᛲᛲᛸᲈ;
            ᛱᛱᛷᛲ r9 = r7.ᛳᲈᲁᛲ();
            ((ᛷᛵᲁᛶ) r7.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            r9.ᛲᛲᛸᲈ(r4);
            r9.ᲇᛸᛵᛶ(1);
            r9.ᲁᲈᲁᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1073909872463872L));
            r9.ᲇᲀᛴᛸ = ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls4);
            r8.ᲁᲈᛳᛸ((ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r9.ᛶᛴᛵᲁ()), new ᛳᛳᲀᲀ((byte) 19));
        }
        ᲁᛷᲁᛳ r10 = ᛸᛳᛱ.ᲁᲈᲁᛶ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-761133174099968L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-761206188544000L), 2);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1184526755172352L);
        ᛸᛳᛱ r11 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        if (r10 != null) {
            ᲇᲀᛲᛲ r12 = ᲁᛸᛵᛴ.ᛲᛴᲁᛷ(-1078801840214016L);
            r12.ᛶᛴᛵᲁ(new ᛳᛳᲀᲀ((byte) 26));
            if (r10.ᛸᛲᛵᲁ()) {
                member2 = r10.ᛶᛴᛵᲁ(ᛶᛴᛵᲁ());
                r14 = null;
            } else {
                r14 = null;
                member2 = r10.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null);
            }
            ᛲᛲᛸᲈ(member2, r14, new ᛷᛲᛴᛵ(r12, (byte) 20));
        }
        ᲁᛷᲁᛳ r15 = ᛸᛳᛱ.ᲁᲈᲁᛶ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-761365102333952L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-761433821810688L), 2);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1184526755172352L);
        ᛸᛳᛱ r16 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        if (r15 != null) {
            ᲇᲀᛲᛲ r17 = ᲁᛸᛵᛴ.ᛲᛴᲁᛷ(-1078999408709632L);
            r17.ᛶᛴᛵᲁ(new ᛳᛳᲀᲀ((byte) 28));
            if (r15.ᛸᛲᛵᲁ()) {
                member = r15.ᛶᛴᛵᲁ(ᛶᛴᛵᲁ());
                r13 = null;
            } else {
                r13 = null;
                member = r15.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null);
            }
            ᛲᛲᛸᲈ(member, r13, new ᛷᛲᛴᛵ(r17, (byte) 20));
        }
        ᛷᲈᛸᲀ(ᛴᲈᛵᛷ.ᲀᛱᛷᛵ, new ᛳᛳᲀᲀ((byte) 23));
        ᛷᲈᛸᲀ(ᛴᲈᛵᛷ.ᲀᛵᛵᛳ, new ᛳᛳᲀᲀ((byte) 29));
        ᛷᲈᛸᲀ(ᛴᲈᛵᛷ.ᛱᲇᛸᛶ, new ᛳᛱᲈᛴ((byte) 0));
        boolean z2 = ᲈᛵᛵᲇ.ᛶᛴᛵᲁ;
        ᲈᛵᛵᲇ.ᲇᛸᛵᛶ = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᲀᛶᛵᲈ);
        ᛵᛷᛶ(ᛴᲈᛵᛷ.ᛵᛲᛱ, new ᛳᛱᲈᛴ((byte) 1));
        ᲁᛷᲁᛳ r18 = ᛸᛳᛱ.ᲁᲈᲁᛶ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-797210899386368L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-797365518209024L), 2);
        if (r18 != null) {
            bool = null;
            method3 = r18.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null);
        } else {
            bool = null;
            method3 = null;
        }
        ᲈᛵᛵᲇ.ᛵᛵᛴ = method3;
        ᲁᛷᲁᛳ r19 = ᛸᛳᛱ.ᲁᲈᲁᛶ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-797386993045504L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-797468597424128L), 2);
        ᲈᛵᛵᲇ.ᲈᛵᛷᛶ = r19 != null ? r19.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), bool) : null;
        final Method method12 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᛱᛸᛷᲁ);
        ᛴᲀᛷᛱ r20 = ᛴᲀᛷᛱ.ᛶᛴᛵᲁ;
        ᛴᲀᛷᛱ.ᲇᛲᛲᛳ = new ᛳᛱᲈᛴ((byte) 2);
        final byte b = 10;
        ᛵᛷᛶ(ᛴᲈᛵᛷ.ᛲᲈᛳᲀ, new ᲀᛸᲁᛱ() { // from class: yyds.ᲀᛵᛵᲁ
            static {
                NativeUtil.classesInit0(15);
            }

            @Override // yyds.ᲀᛸᲁᛱ
            public final native Object ᲁᲈᲁᛶ(Object obj6);
        });
        final Method method13 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᲈᛲᛵᛶ);
        final Method method14 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᛲᛵᛱᛲ);
        final Method method15 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᛳᛷᲀᛵ);
        final Method method16 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᲇᛷᛴᛴ);
        ᲈᛵᛵᲇ.ᛲᛲᛸᲈ = method16;
        final Method method17 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᲀᲇᛲᛱ);
        final Method method18 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᲇᛶᲀᛶ);
        final Method method19 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᛸᛳᛶ);
        final Method method20 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᛱᛳᛷᛶ);
        final Method method21 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᲀᛴᛴᲀ);
        final Method method22 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᛲᲀᛱᲁ);
        final byte b2 = 1;
        ᲀᛵᛵᲁ(ᛸᛳᛱ.ᲁᲈᲁᛶ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-767270682365952L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-767365171646464L), 2), null, new ᲀᛸᲁᛱ() { // from class: yyds.ᛶᲇᲀᛴ
            static {
                NativeUtil.classesInit0(239);
            }

            @Override // yyds.ᲀᛸᲁᛱ
            public final native Object ᲁᲈᲁᛶ(Object obj6);
        });
        Method method23 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᲁᛵᛷᛳ);
        if (method23 != null && (method4 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᲈᲇᛳᛴ)) != null && (method5 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᛲᛸᛱᲀ)) != null && (method6 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᛷᛴᲀᲈ)) != null && (method7 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᲁᛲᲈᛶ)) != null && (method8 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᛶᲈᛴ)) != null && (method9 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᛲᲈᛷᛳ)) != null && (method10 = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᲁᲀᲈᛳ)) != null && method18 != null && method19 != null && method20 != null) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            XposedInterface.HookHandle hookHandleIntercept = ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().hook(method23).intercept(new ᛲᲀᛳᲁ((byte) 2));
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072788885999616L);
            ᛴᛲᲈᲁ.ᛶᛴᛵᲁ.getClass();
            ᛴᛲᲈᲁ.ᛶᛴᛵᲁ(hookHandleIntercept);
            XposedInterface.HookHandle hookHandleIntercept2 = ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().hook(method4).intercept(new XposedInterface.Hooker() { // from class: yyds.ᛱᛲᛸᛳ
                /* JADX WARN: Code duplicated, block: B:30:0x0073  */
                /* JADX WARN: Multi-variable type inference failed */
                public final Object intercept(XposedInterface.Chain chain) {
                    Object obj6;
                    String str;
                    Object objInvoke;
                    Integer num;
                    ᛵᲁᛴᛶ r21 = ᛵᲁᛴᛶ.ᛲᛲᛸᲈ;
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076035881275392L);
                    ArrayDeque arrayDeque = (ArrayDeque) ᛵᲁᛴᛶ.ᲇᲈᛱᛵ.get();
                    Object obj7 = null;
                    Object objPeekLast = arrayDeque != null ? arrayDeque.peekLast() : null;
                    boolean z3 = ᛴᲀᛷᛱ.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ();
                    r21.getClass();
                    boolean z4 = ᛵᲁᛴᛶ.ᛵᛸᛵᛴ().ᛶᛴᛵᲁ;
                    Method method24 = method5;
                    Method method25 = method6;
                    if (z4 && z3 && objPeekLast != null) {
                        try {
                            Object objInvoke2 = method24.invoke(objPeekLast, null);
                            Aweme aweme = objInvoke2 instanceof Aweme ? (Aweme) objInvoke2 : null;
                            if (aweme == null || (str = aweme.aid) == null) {
                                obj6 = null;
                            } else {
                                String str2 = !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) ? str : null;
                                if (str2 == null || (objInvoke = method25.invoke(objPeekLast, null)) == null || (num = ᛵᲁᛴᛶ.ᲁᛱᲀᲈ(objInvoke)) == null) {
                                    obj6 = null;
                                } else {
                                    int iIntValue = num.intValue();
                                    List list = aweme.images;
                                    if (list != null) {
                                        obj6 = new ᛷᛱᲇᛶ(objPeekLast, aweme, objInvoke, str2, iIntValue, list.size(), z3);
                                    } else {
                                        obj6 = null;
                                    }
                                }
                            }
                        } catch (Throwable th6) {
                            obj6 = new ᛴᲇᛴᛶ(th6);
                        }
                        Throwable th7 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj6);
                        if (th7 != null) {
                            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076061651079168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, th7);
                        }
                        obj7 = (ᛷᛱᲇᛶ) (obj6 instanceof ᛴᲇᛴᛶ ? null : obj6);
                    }
                    ᛷᛱᲇᛶ r110 = obj7;
                    List args = chain.getArgs();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1076126075588608L);
                    Object objProceed = chain.proceed(args.toArray(new Object[0]));
                    if (r110 != 0 && ᛵᲁᛴᛶ.ᲁᛳᛵᲀ(r110.ᛶᛴᛵᲁ, r110.ᛸᛲᛵᲁ)) {
                        ((Handler) ᛵᲁᛴᛶ.ᲁᲈᲁᛶ.getValue()).post(new ᲈᲇᛶᲁ(r110, method24, method25, method7, method8, method9, method10, method18, method19, method20, method21, method22, (byte) 2));
                    }
                    return objProceed;
                }
            });
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1072853310509056L);
            ᛴᛲᲈᲁ.ᛶᛴᛵᲁ(hookHandleIntercept2);
        }
        ᲀᛴᛷᲀ.ᛲᛲᛸᲈ.ᲇᛵᲀᛷ();
        ᲈᛵᛵᲇ.ᛴᛱᛲᛵ = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(ᛴᲈᛵᛷ.ᛱᲀᲀᛸ);
        final ᲁᛷᲁᛳ r21 = ᛸᛳᛱ.ᲁᲈᲁᛶ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-772566377041920L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-772673751224320L), 2);
        if (r21 != null) {
            final byte b3 = 5;
            classLoader = null;
            ᛲᛲᛸᲈ.ᲈᛴᛱᲇ(ᛸᛳᛱ.ᲁᲈᲁᛶ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-805551725875200L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-805650510123008L), 2), null, new ᲀᛸᲁᛱ() { // from class: yyds.ᛳᲁᛱᛲ
                static {
                    NativeUtil.classesInit0(238);
                }

                @Override // yyds.ᲀᛸᲁᛱ
                public final native Object ᲁᲈᲁᛶ(Object obj6);
            });
        } else {
            classLoader = null;
        }
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1074094556057600L);
        try {
            Class cls8 = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ(str, classLoader, 3);
            if (cls8 == null) {
                ᛳᛲᛴᲀ.ᲇᲀᛴᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1074244879912960L) + str);
                j = -940804540993536L;
            } else {
                int i3 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r22 = ᛱᛵᲀᛸ.ᲇᲀᛴᛸ(cls8);
                ((ᛷᛵᲁᛶ) r22.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛵᲁᛴᛶ r110 = ᛲᛲᛸᲈ;
                ᛱᛱᛷᛲ r23 = r22.ᛳᲈᲁᛲ();
                r23.ᛲᛲᛸᲈ(r4);
                r23.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1074322189324288L);
                j = -940804540993536L;
                try {
                    r23.ᲁᲈᲁᛶ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls4), ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(String.class), ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls2), ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls2));
                    r23.ᲇᲀᛴᛸ = ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls2);
                    r110.ᲁᲈᛳᛸ((ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲀᛷᛲᲈ(r23.ᛶᛴᛵᲁ()), new ᛳᛳᲀᲀ((byte) 7));
                } catch (Exception e) {
                    e = e;
                    String str2 = ᲁᛴᛸᛱ.ᲇᲈᛱᛵ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1074373728931840L)), str, -1074412383637504L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, e);
                    r3 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
                    ᲁᛸᛵᛴ.ᛵᛷᛶ(str, str, ᛸᛳᛱ.ᲈᛵᲇᛶ);
                }
            }
        } catch (Exception e2) {
            e = e2;
            j = -940804540993536L;
        }
        ᛵᛷᛶ(ᛴᲈᛵᛷ.ᛳᛵᲇᲈ, new ᛳᛳᲀᲀ((byte) 9));
        ᛶᛱᛳᛸ(ᛴᲈᛵᛷ.ᛷᛴᛱᲀ, new ᛳᛳᲀᲀ((byte) 10));
        ᲁᛱᲇᛳ(ᛸᛳᛱ.ᲁᲈᲁᛶ(r3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-755773054914560L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-755871839162368L), 2), null, new ᛳᛳᲀᲀ((byte) 11));
        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1074442448408576L);
        try {
            Class cls9 = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ(str3, null, 3);
            if (cls9 == null) {
                ᛳᛲᛴᲀ.ᲇᲀᛴᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1074743096119296L) + str3);
            } else {
                int i4 = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
                ᛷᛲᛴᛵ r24 = ᛱᛵᲀᛸ.ᲇᲀᛴᛸ(cls9);
                ((ᛷᛵᲁᛶ) r24.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                ᛵᲁᛴᛶ r25 = ᛲᛲᛸᲈ;
                ᛱᛱᛷᛲ r26 = r24.ᛳᲈᲁᛲ();
                ((ᛷᛵᲁᛶ) r24.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
                r26.ᛲᛲᛸᲈ(ᲀᛴᛷᛲ.ᲁᲈᲁᛶ, ᲀᛴᛷᛲ.ᲀᛵᛵᲁ);
                r26.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1074820405530624L);
                r26.ᲁᲈᲁᛶ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls2), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1074884830040064L), ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls4), ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(String.class), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1075065218666496L), ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls4));
                r26.ᲇᲀᛴᛸ = ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(cls4);
                r25.ᲁᲈᛳᛸ((ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r26.ᛶᛴᛵᲁ()), new ᛳᛳᲀᲀ((byte) 12));
            }
        } catch (Exception e3) {
            String str4 = ᲁᛴᛸᛱ.ᲇᲈᛱᛵ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1075245607292928L)), str3, -1075284261998592L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, e3);
            ᲁᛸᛵᛴ.ᛵᛷᛶ(str3, str3, ᛸᛳᛱ.ᲈᛵᲇᛶ);
        }
    }
}

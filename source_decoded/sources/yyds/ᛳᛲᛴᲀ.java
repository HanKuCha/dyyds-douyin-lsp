package yyds;

import android.graphics.Canvas;
import android.view.ViewGroup;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᛲᛴᲀ {
    public final ᛷᲀᛲᛶ ᛶᛴᛵᲁ = new ᛷᲀᛲᛶ(new ᛷᲀᛴᛱ(this, 2));
    public final ᛷᲀᛲᛶ ᲈᛵᲇᛶ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ(1));
    public final ᛷᲀᛲᛶ ᲇᛲᛲᛳ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ(2));
    public final ᛷᲀᛲᛶ ᛸᛲᛵᲁ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ(3));
    public final ᛷᲀᛲᛶ ᲇᛸᛵᛶ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ(4));
    public final ᛷᲀᛲᛶ ᛴᛱᛲᛵ = new ᛷᲀᛲᛶ(new ᛶᲇᲁᲇ(5));

    public static Object ᛸᛲᛵᲁ(Object obj, String str) {
        if (str != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) && obj != null) {
            int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r3 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
            ((ᛷᛵᲁᛶ) r3.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᲈᛳᛳᛲ r4 = r3.ᛵᲇᛴᲇ();
            r4.ᛸᛲᛵᲁ();
            r4.ᲁᲈᲁᛶ = str;
            ᲀᛱᲀᲈ r5 = (ᲀᛱᲀᲈ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r4.ᛶᛴᛵᲁ());
            Object obj2 = r5 != null ? r5.ᛶᲈᛸ() : null;
            if (obj2 != null) {
                return obj2;
            }
        }
        return null;
    }

    public void ᛴᛱᛲᛵ() throws NoSuchMethodException {
        ᛸᛳᛱ r0 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        ᲁᛷᲁᛳ r1 = ᛸᛳᛱ.ᛲᛲᛸᲈ(ᛴᲈᛵᛷ.ᛳᲁᛶᛴ);
        if (r1 != null) {
            Method method = r1.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null);
            Constructor<?>[] declaredConstructors = method.getDeclaringClass().getDeclaredConstructors();
            ArrayList arrayList = new ArrayList(declaredConstructors.length);
            for (Constructor<?> constructor : declaredConstructors) {
                arrayList.add(constructor.getParameterTypes());
            }
            Iterator it = arrayList.iterator();
            Object obj = null;
            boolean z = false;
            while (true) {
                if (!it.hasNext()) {
                    if (z) {
                        break;
                    } else {
                        break;
                    }
                }
                Object next = it.next();
                Class[] clsArr = (Class[]) next;
                if (clsArr.length == 2 && ViewGroup.class.isAssignableFrom(clsArr[0]) && clsArr[1].getName().equals("androidx.lifecycle.ViewModelStoreOwner")) {
                    if (!z) {
                        obj = next;
                        z = true;
                    }
                }
                obj = null;
                break;
            }
            Class[] clsArr2 = (Class[]) obj;
            if (clsArr2 != null) {
                if (clsArr2.length == 0) {
                    ᛶᲀᲁᛲ.ᲁᛵᲀᛵ("Array is empty.");
                    return;
                }
                Class cls = clsArr2[0];
                if (cls != null) {
                    Class cls2 = Integer.TYPE;
                    Method declaredMethod = cls.getDeclaredMethod("onMeasure", cls2, cls2);
                    Member declaredMethod2 = cls.getDeclaredMethod("dispatchDraw", Canvas.class);
                    ᲁᲈᲁᛶ(declaredMethod, null, new ᛱᲇᲇᲀ((byte) 13), new ᛱᲇᲇᲀ((byte) 14));
                    ᛲᛴᲁᛷ(declaredMethod2, null, new ᛱᲇᲇᲀ((byte) 15));
                    ᛵᲇᛴᲇ(method, ᛴᲈᛵᛷ.ᛳᲁᛶᛴ, new ᛱᲇᲇᲀ((byte) 16));
                    ᛲᛱᛳᛴ.ᲁᲈᲁᛶ = cls;
                }
            }
        }
    }

    public final ClassLoader ᛶᛴᛵᲁ() {
        return (ClassLoader) this.ᛶᛴᛵᲁ.getValue();
    }

    public final ᛲᛱᛴᲀ ᲁᛱᲇᛳ(ᲁᛷᲁᛳ r4, ᛴᲈᛵᛷ r5, ᲀᛸᲁᛱ r6) {
        Object obj;
        ᛲᛱᛴᲀ r0 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        if (r4 == null) {
            return null;
        }
        ᛸᛳᛱ r2 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        try {
            ᛲᛴᲁᛷ(r4.ᛸᛲᛵᲁ() ? r4.ᛶᛴᛵᲁ(ᛶᛴᛵᲁ()) : r4.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null), r5, r6);
            obj = r0;
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th2 != null) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("DexMethod?.hookAfter error", th2);
        }
        return r0;
    }

    public final void ᲇᛵᲀᛷ() {
        Object obj;
        try {
            ᛴᛱᛲᛵ();
            obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th2 != null) {
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("run " + this + " hook error", th2);
        }
    }

    public static ᛱᲀᛳᲀ ᲇᛲᛲᛳ(ᛴᲈᛵᛷ r2) {
        return (ᛱᲀᛳᲀ) ᛶᲀᲇᛶ.ᛲᛴᲁᛷ(r2.ᛴᛱᛲᛵ, null, true);
    }

    public static Method ᲇᛸᛵᛶ(ᛴᲈᛵᛷ r2) {
        ᲁᛷᲁᛳ r3 = ᛶᲀᲇᛶ.ᛸᛳᛶᲁ(r2.ᛴᛱᛲᛵ);
        if (r3 == null) {
            return null;
        }
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        return r3.ᲈᛵᲇᛶ(ᛴᲁᲀᛱ.ᲁᛱᲇᛳ(), null);
    }

    public static void ᲇᲀᛴᛸ(String str) {
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(str);
    }

    public static ᛱᛳᛳᛵ ᲈᛵᲇᛶ(ᛴᲈᛵᛷ r2) {
        return (ᛱᛳᛳᛵ) ᛶᲀᲇᛶ.ᛲᛴᲁᛷ(r2.ᛴᛱᛲᛵ, null, true);
    }

    public final void ᛲᛴᲁᛷ(Member member, ᛴᲈᛵᛷ r4, ᲀᛸᲁᛱ r5) {
        ᛸᛳᛱ r0 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        if (member != null) {
            ᛲᛲᛸᲈ(member, r4, new ᛶᲀᛸᛱ(r5, this));
        }
    }

    public final void ᛵᲇᛴᲇ(Member member, ᛴᲈᛵᛷ r4, ᲀᛸᲁᛱ r5) {
        ᛸᛳᛱ r0 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        if (member != null) {
            ᛵᛲᛱ r1 = new ᛵᛲᛱ();
            r1.ᛴᛱᛲᛵ = r5;
            ᛲᛲᛸᲈ(member, r4, r1);
        }
    }

    public final void ᛸᛳᛱᛷ(List list, ᛴᲈᛵᛷ r4, ᲈᲈᛶᛱ r5) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ᲀᛵᛵᲁ((ᲁᛷᲁᛳ) it.next(), r4, r5);
            }
        }
    }

    public final void ᛸᛳᛶᲁ(ᛴᛳᲁᛳ r3, ᲀᛸᲁᛱ r4) {
        Method method;
        if (r3 != null && (method = r3.ᲇᛸᛵᛶ) != null) {
            ᛲᛴᲁᛷ(method, null, r4);
        }
    }

    public final void ᛸᛴᲈᛳ(List list, ᛴᲈᛵᛷ r4, ᲀᛸᲁᛱ r5) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ᲈᛴᛱᲇ((ᲁᛷᲁᛳ) it.next(), r4, r5);
            }
        }
    }

    public final void ᲀᛵᛵᲁ(ᲁᛷᲁᛳ r3, ᛴᲈᛵᛷ r4, ᲀᛸᲁᛱ r5) {
        Member member;
        ᛸᛳᛱ r0 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        if (r3 == null) {
            return;
        }
        ᲇᲀᛲᛲ r1 = new ᲇᲀᛲᛲ();
        r5.ᲁᲈᲁᛶ(r1);
        if (r3.ᛸᛲᛵᲁ()) {
            member = r3.ᛶᛴᛵᲁ(ᛶᛴᛵᲁ());
        } else {
            member = r3.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null);
        }
        ᛲᛲᛸᲈ(member, r4, new ᛷᛲᛴᛵ((Object) r1, (byte) 20));
    }

    public final void ᲁᲈᛳᛸ(ᛳᲁᛲᲁ r3, ᲀᛸᲁᛱ r4) {
        if (r3 == null) {
            Throwable th = new Throwable();
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("resolver hook is null", th);
        } else {
            ᲇᲀᛲᛲ r0 = new ᲇᲀᛲᛲ();
            r4.ᲁᲈᲁᛶ(r0);
            ᛲᛲᛸᲈ(r3.ᲇᲈᛱᛵ(), null, new ᛷᛲᛴᛵ((Object) r0, (byte) 20));
        }
    }

    public final void ᲇᲈᛱᛵ(List list, ᛴᲈᛵᛷ r4, ᲀᛸᲁᛱ r5) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ᲁᛱᲇᛳ((ᲁᛷᲁᛳ) it.next(), r4, r5);
            }
        }
    }

    public final void ᲇᲈᛷᲈ(ᛴᛳᲁᛳ r3, ᲀᛸᲁᛱ r4) {
        Method method;
        if (r3 != null && (method = r3.ᲇᛸᛵᛶ) != null) {
            ᛵᲇᛴᲇ(method, null, r4);
        }
    }

    public final void ᲈᛴᛱᲇ(ᲁᛷᲁᛳ r3, ᛴᲈᛵᛷ r4, ᲀᛸᲁᛱ r5) {
        Object obj;
        if (r3 != null) {
            try {
                if (r3.ᛸᛲᛵᲁ()) {
                    ᛵᲇᛴᲇ(r3.ᛶᛴᛵᲁ(ᛶᛴᛵᲁ()), r4, r5);
                } else {
                    ᛵᲇᛴᲇ(r3.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null), r4, r5);
                }
                obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            } catch (Throwable th) {
                obj = new ᛴᲇᛴᛶ(th);
            }
            Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
            if (th2 != null) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("DexMethod?.hookBefore error", th2);
            }
        }
    }

    public static void ᛱᛸᛷᛸ(String str, Throwable th) {
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th);
    }

    public static Object ᲁᛵᛵᛶ(Object obj, String str, Object... objArr) {
        if (obj != null) {
            int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r2 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(obj);
            ((ᛷᛵᲁᛶ) r2.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛱᛱᛷᛲ r3 = r2.ᛳᲈᲁᛲ();
            r3.ᛸᛲᛵᲁ();
            r3.ᲈᛵᲇᛶ = str;
            ᛴᛳᲁᛳ r4 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r3.ᛶᛴᛵᲁ());
            if (r4 != null) {
                return r4.ᛵᛸᛵᛴ(Arrays.copyOf(objArr, objArr.length));
            }
            return null;
        }
        return null;
    }

    public final void ᛲᛲᛸᲈ(Member member, ᛴᲈᛵᛷ r5, ᛵᲀᛷᛸ r6) {
        ᛸᛳᛱ r0 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        ᛲᲀᛳᛶ(member, r5, null, new ᛸᲀᲈᛷ(r6, this, member.getDeclaringClass(), member.getName()));
    }

    public final void ᛲᲀᛳᛶ(Member member, ᛴᲈᛵᛷ r4, String str, final ᛵᲀᛷᛸ r6) {
        ᛸᛳᛱ r5 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        if (!(member instanceof Method) && !(member instanceof Constructor)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Unsupported member type: ".concat(member.getClass().getName()));
            return;
        }
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        XposedInterface.HookBuilder hookBuilderHook = ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().hook((Executable) member);
        if (str == null) {
            str = null;
        }
        if (str != null && !ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) && ᛴᲁᲀᛱ.ᛲᛴᲁᛷ().getApiVersion() >= 102) {
            ᛴᛲᲈᲁ.ᛶᛴᛵᲁ.getClass();
            hookBuilderHook.setId("hot_reload:".concat(str));
        }
        XposedInterface.HookHandle hookHandleIntercept = hookBuilderHook.intercept(new XposedInterface.Hooker(this) { // from class: yyds.ᛸᛸᛷᛶ
            public final Object intercept(XposedInterface.Chain chain) {
                List args = chain.getArgs();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(args);
                ᲀᛲᲁᛸ r2 = new ᲀᛲᲁᛸ(chain.getThisObject(), arrayList, args, chain);
                ᛵᲀᛷᛸ r7 = r6;
                r7.ᛸᛲᛵᲁ(r2);
                if (r2.ᲇᛸᛵᛶ) {
                    return r2.ᛴᛱᛲᛵ;
                }
                ᲀᛶᲀᛶ r3 = new ᲀᛶᲀᛶ(chain.getThisObject(), arrayList, chain.proceed(arrayList.toArray(new Object[0])));
                r7.ᲁᲈᛳᛸ(r3);
                return r3.ᲇᛲᛲᛳ;
            }
        });
        ᛴᛲᲈᲁ.ᛶᛴᛵᲁ.getClass();
        ᛴᛲᲈᲁ.ᛶᛴᛵᲁ(hookHandleIntercept);
    }

    public final void ᛵᛷᛶ(ᛴᲈᛵᛷ r3, ᲀᛸᲁᛱ r4) {
        ᲁᛱᲇᛳ(ᛶᲀᲇᛶ.ᛸᛳᛶᲁ(r3.ᛴᛱᛲᛵ), r3, r4);
    }

    public final void ᛶᛱᛳᛸ(ᛴᲈᛵᛷ r3, ᲀᛸᲁᛱ r4) {
        ᲈᛴᛱᲇ(ᛶᲀᲇᛶ.ᛸᛳᛶᲁ(r3.ᛴᛱᛲᛵ), r3, r4);
    }

    public final void ᛷᲈᛸᲀ(ᛴᲈᛵᛷ r3, ᲀᛸᲁᛱ r4) {
        ᲀᛵᛵᲁ(ᛶᲀᲇᛶ.ᛸᛳᛶᲁ(r3.ᛴᛱᛲᛵ), r3, r4);
    }

    public final void ᲁᲈᲁᛶ(Method method, ᛴᲈᛵᛷ r4, ᲀᛸᲁᛱ r5, ᲀᛸᲁᛱ r6) {
        ᛸᛳᛱ r0 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        if (method != null) {
            ᛲᛲᛸᲈ(method, r4, new ᲀᛶᛵᲈ(r5, r6));
        }
    }
}

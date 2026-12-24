package yyds;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import com.android.NativeUtil;
import com.bytedance.im.core.model.Message;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛳᛲᛴ implements InvocationHandler {
    public Rect ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public Message ᛴᛱᛲᛵ;
    public ᲈᲁᛴᲈ ᛵᛷᛶ;
    public boolean ᛶᛲᲁᲀ;
    public final ᛱᛸᛱᛲ ᛶᛴᛵᲁ;
    public int ᛷᲈᛸᲀ;
    public final Method ᛸᛲᛵᲁ;
    public float ᛸᛳᛱᛷ;
    public ᲈᲁᛴᲈ ᛸᛳᛶᲁ;
    public int ᲀᛵᛵᲁ;
    public boolean ᲁᛱᲇᛳ;
    public ValueAnimator ᲁᛵᲀᛵ;
    public int ᲁᲈᛳᛸ;
    public float ᲁᲈᲁᛶ;
    public final Method ᲇᛲᛲᛳ;
    public View ᲇᛸᛵᛶ;
    public boolean ᲇᲈᛱᛵ;
    public final View ᲈᛵᲇᛶ;
    public View ᲈᛶᛱᛳ;

    static {
        NativeUtil.classesInit0(232);
    }

    public ᲀᛳᛲᛴ(Object obj, ᛱᛸᛱᛲ r18) {
        byte b;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1299004813479936L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1299060648054784L);
        this.ᛶᛴᛵᲁ = r18;
        this.ᲈᛵᲇᛶ = (View) obj;
        Method[] methods = obj.getClass().getMethods();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1299095007793152L);
        int length = methods.length;
        Method method = null;
        int i = 0;
        boolean z = false;
        while (true) {
            b = 2;
            if (i >= length) {
                if (!z) {
                    break;
                } else {
                    break;
                }
            }
            Method method2 = methods[i];
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method2.getName(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1299163727269888L)) && method2.getParameterTypes().length == 2) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1299245331648512L);
                int length2 = parameterTypes.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length2) {
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(parameterTypes[i2], Float.TYPE)) {
                            i2++;
                        }
                    } else if (!z) {
                        z = true;
                        method = method2;
                    }
                }
            }
            i++;
            method = null;
            break;
        }
        if (method == null) {
            ᛶᲀᲁᛲ.ᛲᛴᲁᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1299344115896320L));
            throw null;
        }
        method.setAccessible(true);
        this.ᲇᛲᛲᛳ = method;
        Method[] methods2 = obj.getClass().getMethods();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1299468669947904L);
        int length3 = methods2.length;
        Method method3 = null;
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            if (i3 >= length3) {
                if (!z2) {
                    break;
                } else {
                    break;
                }
            }
            Method method4 = methods2[i3];
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method4.getName(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1299537389424640L)) && method4.getParameterTypes().length == 1 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(method4.getParameterTypes()[0], View.class)) {
                if (!z2) {
                    z2 = true;
                    method3 = method4;
                }
            }
            i3++;
            method3 = null;
            break;
        }
        if (method3 == null) {
            ᛶᲀᲁᛲ.ᛲᛴᲁᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1299618993803264L));
            throw null;
        }
        method3.setAccessible(true);
        this.ᛸᛲᛵᲁ = method3;
        this.ᛷᲈᛸᲀ = -1;
        this.ᲈᛵᲇᛶ.addOnAttachStateChangeListener(new ᛴᛸᛳᛸ(this, b));
    }

    public static native Rect ᲇᛸᛵᛶ(View view);

    @Override // java.lang.reflect.InvocationHandler
    public final native Object invoke(Object obj, Method method, Object[] objArr);

    public final native void ᛲᛲᛸᲈ(float f);

    public final native void ᛴᛱᛲᛵ(ᲈᲁᛴᲈ r1);

    public final native Object ᛶᛴᛵᲁ(View view, Message message);

    public final native void ᛸᛲᛵᲁ(boolean z);

    public final native void ᲇᛲᛲᛳ();

    public final native void ᲈᛵᲇᛶ(boolean z);
}

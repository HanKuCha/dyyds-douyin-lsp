package yyds;

import io.github.libxposed.api.XposedInterface;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᲀᛳᲁ implements XposedInterface.Hooker {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public final Object intercept(XposedInterface.Chain chain) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ThreadLocal threadLocal = ᛲᛴᛷᛶ.ᲁᲈᲁᛶ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (!ᛷᛸᛵᛴ.ᛴᲀᛵᲈ()) {
                    return chain.proceed(chain.getArgs().toArray(new Object[0]));
                }
                Integer num = (Integer) threadLocal.get();
                threadLocal.set(Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                try {
                    return chain.proceed(chain.getArgs().toArray(new Object[0]));
                } finally {
                    Integer num2 = (Integer) threadLocal.get();
                    int iIntValue = (num2 != null ? num2.intValue() : 1) - 1;
                    if (iIntValue <= 0) {
                        threadLocal.remove();
                    } else {
                        threadLocal.set(Integer.valueOf(iIntValue));
                    }
                }
            case 1:
                ThreadLocal threadLocal2 = ᲀᲀᲀᲇ.ᲁᲈᲁᛶ;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (!ᛷᛸᛵᛴ.ᲈᛳᲇᛸ()) {
                    return chain.proceed(chain.getArgs().toArray(new Object[0]));
                }
                Integer num3 = (Integer) threadLocal2.get();
                threadLocal2.set(Integer.valueOf((num3 != null ? num3.intValue() : 0) + 1));
                try {
                    return chain.proceed(chain.getArgs().toArray(new Object[0]));
                } finally {
                    Integer num4 = (Integer) threadLocal2.get();
                    int iIntValue2 = (num4 != null ? num4.intValue() : 1) - 1;
                    if (iIntValue2 <= 0) {
                        threadLocal2.remove();
                    } else {
                        threadLocal2.set(Integer.valueOf(iIntValue2));
                    }
                }
            default:
                ThreadLocal threadLocal3 = ᛵᲁᛴᛶ.ᲇᲈᛱᛵ;
                Object obj = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(chain.getArgs());
                if (obj == null) {
                    return chain.proceed(chain.getArgs().toArray(new Object[0]));
                }
                ArrayDeque arrayDeque = (ArrayDeque) threadLocal3.get();
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    threadLocal3.set(arrayDeque);
                }
                arrayDeque.addLast(obj);
                try {
                    return chain.proceed(chain.getArgs().toArray(new Object[0]));
                } finally {
                    if (!arrayDeque.isEmpty()) {
                        arrayDeque.removeLast();
                    }
                    if (arrayDeque.isEmpty()) {
                        threadLocal3.remove();
                    }
                }
        }
    }
}

package yyds;

import io.github.libxposed.api.XposedInterface;
import java.util.ArrayDeque;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᲀᛳᲁ implements XposedInterface.Hooker {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    public final Object intercept(XposedInterface.Chain chain) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ThreadLocal threadLocal = ᛲᛴᛷᛶ.ᲁᲈᲁᛶ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1136530495639552L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (!ᛷᛸᛵᛴ.ᛴᲀᛵᲈ()) {
                    List args = chain.getArgs();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1136556265443328L);
                    return chain.proceed(args.toArray(new Object[0]));
                }
                Integer num = (Integer) threadLocal.get();
                threadLocal.set(Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                try {
                    List args2 = chain.getArgs();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1136612100018176L);
                    return chain.proceed(args2.toArray(new Object[0]));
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1166354748542976L);
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                if (!ᛷᛸᛵᛴ.ᲈᛳᲇᛸ()) {
                    List args3 = chain.getArgs();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1166380518346752L);
                    return chain.proceed(args3.toArray(new Object[0]));
                }
                Integer num3 = (Integer) threadLocal2.get();
                threadLocal2.set(Integer.valueOf((num3 != null ? num3.intValue() : 0) + 1));
                try {
                    List args4 = chain.getArgs();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1166436352921600L);
                    return chain.proceed(args4.toArray(new Object[0]));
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
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1075842607747072L);
                List args5 = chain.getArgs();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1075868377550848L);
                Object obj = ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(args5);
                if (obj == null) {
                    List args6 = chain.getArgs();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1075924212125696L);
                    return chain.proceed(args6.toArray(new Object[0]));
                }
                ArrayDeque arrayDeque = (ArrayDeque) threadLocal3.get();
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    threadLocal3.set(arrayDeque);
                }
                arrayDeque.addLast(obj);
                try {
                    List args7 = chain.getArgs();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1075980046700544L);
                    return chain.proceed(args7.toArray(new Object[0]));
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

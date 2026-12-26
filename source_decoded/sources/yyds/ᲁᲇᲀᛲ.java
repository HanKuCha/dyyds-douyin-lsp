package yyds;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲁᲇᲀᛲ implements InvocationHandler {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᲁᲇᲀᛲ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛷᛲᲁᛶ r6 = (ᛷᛲᲁᛶ) obj2;
                String name = method.getName();
                if (name != null) {
                    int iHashCode = name.hashCode();
                    if (iHashCode != -1776922004) {
                        if (iHashCode != -1295482945) {
                            if (iHashCode == 147696667 && name.equals("hashCode")) {
                                return Integer.valueOf(System.identityHashCode(obj));
                            }
                        } else if (name.equals("equals")) {
                            return Boolean.valueOf(obj == (objArr != null ? ᲁᲇᲁᲈ.ᛷᲀᛸᛶ(objArr) : null));
                        }
                    } else if (name.equals("toString")) {
                        return "DyydsSelfEmojiObserver";
                    }
                }
                r6.ᲈᛵᲇᛶ();
                return null;
            default:
                ᛶᲈᲈᛴ r7 = (ᛶᲈᲈᛴ) obj2;
                String name2 = method.getName();
                if (name2 == null) {
                    return null;
                }
                switch (name2.hashCode()) {
                    case -1776922004:
                        if (name2.equals("toString")) {
                            return "消息结果回调";
                        }
                        return null;
                    case -1295482945:
                        if (name2.equals("equals")) {
                            return Boolean.valueOf(obj == (objArr != null ? ᲁᲇᲁᲈ.ᛷᲀᛸᛶ(objArr) : null));
                        }
                        return null;
                    case -1183693704:
                        if (!name2.equals("invoke")) {
                            return null;
                        }
                        r7.ᛸᛲᲁᲀ(Boolean.valueOf(objArr != null && objArr.length == 1 && objArr[0] == null));
                        return null;
                    case 147696667:
                        if (name2.equals("hashCode")) {
                            return Integer.valueOf(System.identityHashCode(obj));
                        }
                        return null;
                    default:
                        return null;
                }
        }
    }
}

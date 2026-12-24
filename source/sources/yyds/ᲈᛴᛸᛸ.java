package yyds;

import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛴᛸᛸ extends ᛳᛲᛴᲀ {
    public static final ᲈᛴᛸᛸ ᛲᛲᛸᲈ = new ᲈᛴᛸᛸ();
    public static final WeakHashMap ᲁᲈᲁᛶ = new WeakHashMap();

    public static final Long ᲀᲈᛳᲁ(Method method, User user, String str) throws IllegalAccessException, InvocationTargetException {
        int iHashCode = str.hashCode();
        if (iHashCode != 3083301) {
            if (iHashCode != 3135424) {
                if (iHashCode == 765915793 && str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1039580198866944L))) {
                    return Long.valueOf(user.followingCount);
                }
            } else if (str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1039644623376384L))) {
                Object objInvoke = method.invoke(null, user);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1039666098212864L);
                return Long.valueOf(((Number) objInvoke).longValue());
            }
        } else if (str.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1039623148539904L))) {
            return Long.valueOf(user.totalFavorited);
        }
        return null;
    }

    @Override // yyds.ᛳᛲᛴᲀ
    public final void ᛴᛱᛲᛵ() {
        ᛴᲈᛵᛷ r0 = ᛴᲈᛵᛷ.ᛱᲁᛶᛸ;
        Method method = ᛳᛲᛴᲀ.ᲇᛸᛵᛶ(r0);
        if (method == null) {
            return;
        }
        if (method.getParameterCount() == 2) {
            ᛸᛳᛱ r2 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
            ᲁᛷᲁᛳ r3 = ᛸᛳᛱ.ᛲᛲᛸᲈ(ᛴᲈᛵᛷ.ᛶᛲᛴᲈ);
            if (r3 != null) {
                Member member = r3.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null);
                ᛴᲈᛵᛷ r4 = ᛴᲈᛵᛷ.ᛵᛴᛳᛶ;
                ᛱᲀᛳᲀ r5 = (ᛱᲀᛳᲀ) ᛶᲀᲇᛶ.ᛲᛴᲁᛷ(r4.ᛴᛱᛲᛵ, r4.ᛲᛲᛸᲈ, r4.ᲁᲈᲁᛶ);
                if (r5 != null) {
                    Field field = ᛱᲀᛳᲀ.ᛶᛴᛵᲁ(r5, ᛶᛴᛵᲁ());
                    ᛴᲈᛵᛷ r6 = ᛴᲈᛵᛷ.ᛳᲁᛶᲁ;
                    ᛱᲀᛳᲀ r7 = (ᛱᲀᛳᲀ) ᛶᲀᲇᛶ.ᛲᛴᲁᛷ(r6.ᛴᛱᛲᛵ, r6.ᛲᛲᛸᲈ, r6.ᲁᲈᲁᛶ);
                    if (r7 != null) {
                        Field field2 = ᛱᲀᛳᲀ.ᛶᛴᛵᲁ(r7, ᛶᛴᛵᲁ());
                        ᲁᛷᲁᛳ r8 = ᛸᛳᛱ.ᛲᛲᛸᲈ(ᛴᲈᛵᛷ.ᲇᛸᛲᛴ);
                        if (r8 != null) {
                            Method method2 = r8.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null);
                            ᲁᛷᲁᛳ r9 = ᛸᛳᛱ.ᛲᛲᛸᲈ(ᛴᲈᛵᛷ.ᛸᛲᛷᛳ);
                            if (r9 != null) {
                                Method method3 = r9.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null);
                                ᲁᛷᲁᛳ r10 = ᛸᛳᛱ.ᛲᛲᛸᲈ(ᛴᲈᛵᛷ.ᛸᛱᲀᛵ);
                                if (r10 != null) {
                                    Method method4 = r10.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null);
                                    ᲁᛷᲁᛳ r11 = ᛸᛳᛱ.ᛲᛲᛸᲈ(ᛴᲈᛵᛷ.ᛴᲈᲁᛸ);
                                    if (r11 != null) {
                                        Method method5 = r11.ᲈᛵᲇᛶ(ᛶᛴᛵᲁ(), null);
                                        Iterator it = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(field, field2, method2, method3, method4, method5).iterator();
                                        while (it.hasNext()) {
                                            ((AccessibleObject) it.next()).setAccessible(true);
                                        }
                                        ᛲᛴᲁᛷ(method, ᛴᲈᛵᛷ.ᛱᲁᛶᛸ, new ᛴᲁᛱᛳ(field2, method3, method2, method4, method5, (byte) 0));
                                        ᛵᲇᛴᲇ(member, null, new ᛳᲈᲁᛲ(field2, field, method5, (byte) 9));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ᛲᛴᲁᛷ(method, r0, new ᛵᲈᛵᛷ((byte) 0));
    }
}

package yyds;

import android.view.KeyEvent;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲁᛷᛶ extends ᛵᲁᛴᛳ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲁᲁᛷᛶ(Object obj, Object obj2, byte b) {
        super(0);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v11 */
    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛱᛴᲀ r3 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        Object obj = this.ᛸᛳᛱᛷ;
        Object obj2 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) obj));
            case 1:
                ((ᲀᲀᛵᛵ) obj2).ᛸᛴᲈᛳ.ᲁᲈᲁᛶ((ᲀᛴᲀᲈ) obj);
                return r3;
            case 2:
                ((ᛶᲀᛳᛲ) obj2).ᛴᛱᛲᛵ = ((ᛴᛵᛳᛷ) obj).ᛲᛶᲀᲀ();
                return r3;
            case 3:
                ((ᛶᛱᛵᲀ) obj2).ᛸᛲᛵᲁ((ᲁᛱᛵᲁ) obj);
                return r3;
            case 4:
                String strSubstring = (String) obj2;
                int i = 0;
                while (ᲇᛱᛴᛱ.ᲁᛱᲀᲈ(strSubstring, "[]", false)) {
                    i++;
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                }
                Class<?> clsLoadClass = (Class) ᲇᲀᲀᛲ.ᲈᛵᲇᛶ.get(strSubstring);
                if (clsLoadClass == null) {
                    clsLoadClass = ((ClassLoader) obj).loadClass(strSubstring);
                }
                for (int i2 = 0; i2 < i; i2++) {
                    clsLoadClass = Array.newInstance(clsLoadClass, 0).getClass();
                }
                return clsLoadClass;
            case 5:
                ᛶᛸᲁᛳ r10 = ((ᲀᛷᲈᲁ) obj2).ᛶᲈᛸ;
                ᛶᲀᛳᛲ r4 = (ᛶᲀᛳᛲ) obj;
                if ((((ᲁᛱᛵᲁ) r10.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 8) != 0) {
                    for (ᲁᛱᛵᲁ r11 = (ᛸᲈᛸᛶ) r10.ᲀᛵᛵᲁ; r11 != null; r11 = r11.ᲀᛵᛵᲁ) {
                        if ((r11.ᲁᲈᲁᛶ & 8) != 0) {
                            ?? r5 = r11;
                            ?? r6 = 0;
                            while (r5 != 0) {
                                if (r5 instanceof ᲇᛲᛳᛷ) {
                                    ᲇᛲᛳᛷ r7 = (ᲇᛲᛳᛷ) r5;
                                    if (r7.ᲇᛱᲈᛵ()) {
                                        ᛵᲁᛲᲇ r8 = new ᛵᲁᛲᲇ();
                                        r4.ᛴᛱᛲᛵ = r8;
                                        r8.ᛸᛳᛱᛷ = true;
                                    }
                                    if (r7.ᛶᛵ()) {
                                        ((ᛵᲁᛲᲇ) r4.ᛴᛱᛲᛵ).ᲁᲈᲁᛶ = true;
                                    }
                                    r7.ᛶᲈᛸ((ᛳᛷᛴᛱ) r4.ᛴᛱᛲᛵ);
                                } else if ((r5.ᲁᲈᲁᛶ & 8) != 0 && (r5 instanceof ᛵᛶᛴ)) {
                                    ᲁᛱᛵᲁ r9 = ((ᛵᛶᛴ) r5).ᛵᲇᛴᲇ;
                                    int i3 = 0;
                                    r5 = r5;
                                    r6 = r6;
                                    while (r9 != null) {
                                        if ((r9.ᲁᲈᲁᛶ & 8) != 0) {
                                            i3++;
                                            r6 = r6;
                                            if (i3 == 1) {
                                                r5 = r9;
                                            } else {
                                                if (r6 == 0) {
                                                    r6 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                }
                                                if (r5 != 0) {
                                                    r6.ᲈᛵᲇᛶ(r5);
                                                    r5 = 0;
                                                }
                                                r6.ᲈᛵᲇᛶ(r9);
                                            }
                                        }
                                        r9 = r9.ᛷᲈᛸᲀ;
                                        r5 = r5;
                                        r6 = r6;
                                    }
                                    if (i3 != 1) {
                                    }
                                }
                                r5 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r6);
                            }
                        }
                    }
                }
                return r3;
            case 6:
                ᛱᲇᛶᛲ r0 = ᛴᛶᛴᲀ.ᛳᲁᲇ;
                ((ᲀᛸᲁᛱ) obj2).ᲁᲈᲁᛶ(r0);
                ᛴᛶᛴᲀ r12 = (ᛴᛶᛴᲀ) obj;
                boolean z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12.ᛵᛸᛵᛴ, r0.ᲇᲈᛱᛵ);
                boolean z2 = r12.ᲁᛱᲀᲈ;
                boolean z3 = r0.ᛵᛷᛶ;
                boolean z4 = z2 != z3;
                if (!z || z4) {
                    r12.ᛵᛸᛵᛴ = r0.ᲇᲈᛱᛵ;
                    r12.ᲁᛱᲀᲈ = z3;
                    if (r12.ᛷᲀᛴᛱ && (z4 || (z3 && !z))) {
                        r12.ᲁᛵᲀᛵ.ᲇᲀᛴᛸ();
                    }
                }
                r12.ᛷᲀᛴᛱ = true;
                r0.ᛸᛴᲈᛳ = r0.ᲇᲈᛱᛵ.ᛶᛴᛵᲁ(r0.ᛸᛳᛶᲁ, r0.ᲈᛶᛱᛳ, r0.ᲁᛵᲀᛵ);
                return r3;
            default:
                ((ᛷᲀᛸᛶ) obj2).removeOnAttachStateChangeListener((ᛸᲈᛱᛸ) obj);
                return r3;
        }
    }
}

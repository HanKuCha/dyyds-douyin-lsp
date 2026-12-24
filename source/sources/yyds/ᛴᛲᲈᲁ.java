package yyds;

import io.github.libxposed.api.XposedInterface;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛴᛲᲈᲁ {
    public static final ᛴᛲᲈᲁ ᛶᛴᛵᲁ;
    public static final ᛷᲀᛲᛶ ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1083290081038336L);
        ᛶᛴᛵᲁ = new ᛴᛲᲈᲁ();
        ᲈᛵᲇᛶ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 16));
    }

    public static void ᛶᛴᛵᲁ(XposedInterface.HookHandle hookHandle) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1083169821954048L);
        ((ᛸᲇᛳᛵ) ᲈᛵᲇᛶ.getValue()).ᲈᛵᲇᛶ.add(hookHandle);
    }

    public static void ᲈᛵᲇᛶ() {
        ᛷᲀᛲᛶ r0 = ᲈᛵᲇᛶ;
        ((ᛸᲇᛳᛵ) r0.getValue()).ᛶᛴᛵᲁ.clear();
        Iterator it = ((ᛸᲇᛳᛵ) r0.getValue()).ᲈᛵᲇᛶ.iterator();
        while (it.hasNext()) {
            try {
                ((XposedInterface.HookHandle) it.next()).unhook();
            } catch (Exception e) {
                String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1083234246463488L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, e);
            }
        }
    }
}

package yyds;

import io.github.libxposed.api.XposedInterface;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛲᲈᲁ {
    public static final ᛴᛲᲈᲁ ᛶᛴᛵᲁ = new ᛴᛲᲈᲁ();
    public static final ᛷᲀᛲᛶ ᲈᛵᲇᛶ = new ᛷᲀᛲᛶ(new ᛸᛴᛴᲁ((byte) 16));

    public static void ᲈᛵᲇᛶ() {
        ᛷᲀᛲᛶ r0 = ᲈᛵᲇᛶ;
        ((ᛸᲇᛳᛵ) r0.getValue()).ᛶᛴᛵᲁ.clear();
        Iterator it = ((ᛸᲇᛳᛵ) r0.getValue()).ᲈᛵᲇᛶ.iterator();
        while (it.hasNext()) {
            try {
                ((XposedInterface.HookHandle) it.next()).unhook();
            } catch (Exception e) {
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᲈᛴᛱᲇ("unhook error", e);
            }
        }
    }

    public static void ᛶᛴᛵᲁ(XposedInterface.HookHandle hookHandle) {
        ((ᛸᲇᛳᛵ) ᲈᛵᲇᛶ.getValue()).ᲈᛵᲇᛶ.add(hookHandle);
    }
}

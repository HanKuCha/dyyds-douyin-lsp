package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import yyds.ᛲᲁᲁᲁ;
import yyds.ᛳᛷᛵᛶ;
import yyds.ᛴᛶᛲᛲ;
import yyds.ᛵᲁᛲᛱ;
import yyds.ᛶᛸᲇᲈ;
import yyds.ᛸᛳᲈᲁ;
import yyds.ᛸᲀᲈᛷ;
import yyds.ᲀᲇᛷᛶ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class EmojiCompatInitializer implements ᛶᛸᲇᲈ {
    @Override // yyds.ᛶᛸᲇᲈ
    public final List ᛶᛴᛵᲁ() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // yyds.ᛶᛸᲇᲈ
    public final Object ᲈᛵᲇᛶ(Context context) {
        Object obj;
        ᛲᲁᲁᲁ r0 = new ᛲᲁᲁᲁ(new ᛳᛷᛵᛶ(context));
        r0.ᲈᛵᲇᛶ = true;
        if (ᛵᲁᛲᛱ.ᛷᲈᛸᲀ == null) {
            synchronized (ᛵᲁᛲᛱ.ᲀᛵᛵᲁ) {
                if (ᛵᲁᛲᛱ.ᛷᲈᛸᲀ == null) {
                    ᛵᲁᛲᛱ.ᛷᲈᛸᲀ = new ᛵᲁᛲᛱ(r0);
                }
            }
        }
        ᛸᲀᲈᛷ r4 = ᛸᲀᲈᛷ.ᲈᛶᛱᛳ(context);
        r4.getClass();
        synchronized (ᛸᲀᲈᛷ.ᛷᲈᛸᲀ) {
            obj = ((HashMap) r4.ᲁᲈᲁᛶ).get(ProcessLifecycleInitializer.class);
            if (obj == null) {
                obj = r4.ᲇᲈᛱᛵ(ProcessLifecycleInitializer.class, new HashSet());
            }
        }
        ᲀᲇᛷᛶ r5 = ((ᛴᛶᛲᛲ) obj).ᲇᛸᛵᛶ();
        r5.ᛶᛴᛵᲁ(new ᛸᛳᲈᲁ(this, r5));
        return Boolean.TRUE;
    }
}

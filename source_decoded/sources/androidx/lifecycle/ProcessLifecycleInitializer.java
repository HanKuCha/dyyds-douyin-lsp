package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛶᛳᛲᲇ;
import yyds.ᛶᛴᛳᛲ;
import yyds.ᛶᛸᲇᲈ;
import yyds.ᛷᲈᲇᛶ;
import yyds.ᛸᲀᲈᛷ;
import yyds.ᲁᲁᲀᲇ;
import yyds.ᲁᲇᲀᛱ;
import yyds.ᲇᛷᛲᛶ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ProcessLifecycleInitializer implements ᛶᛸᲇᲈ {
    @Override // yyds.ᛶᛸᲇᲈ
    public final List ᛶᛴᛵᲁ() {
        return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛶᛸᲇᲈ
    public final Object ᲈᛵᲇᛶ(Context context) {
        if (!((HashSet) ᛸᲀᲈᛷ.ᲈᛶᛱᛳ(context).ᛲᛲᛸᲈ).contains(ProcessLifecycleInitializer.class)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!ᲁᲁᲀᲇ.ᛶᛴᛵᲁ.getAndSet(true)) {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new ᛷᲈᲇᛶ());
        }
        ᲇᛷᛲᛶ r2 = ᲇᛷᛲᛶ.ᛶᛲᲁᲀ;
        r2.getClass();
        r2.ᲀᛵᛵᲁ = new Handler();
        r2.ᛷᲈᛸᲀ.ᛸᛲᛵᲁ(ᛶᛴᛳᛲ.ON_CREATE);
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new ᲁᲇᲀᛱ(r2));
        return r2;
    }
}

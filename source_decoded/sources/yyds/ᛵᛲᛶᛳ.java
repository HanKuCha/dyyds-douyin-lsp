package yyds;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛲᛶᛳ implements ComponentCallbacks2, ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ ᛵᲀᛴᲁ ᛴᛱᛲᛵ;

    public ᛵᛲᛶᛳ(ᛵᲀᛴᲁ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        ᛵᲀᛴᲁ r1 = this.ᛴᛱᛲᛵ;
        r1.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.clear();
        ᛸᛴᲀᲈ r2 = r1.ᛲᛲᛸᲈ;
        synchronized (r2) {
            ((ᛱᛲᛱᲀ) r2.ᛲᛲᛸᲈ).ᲇᛲᛲᛳ();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        ᛵᲀᛴᲁ r0 = this.ᛴᛱᛲᛵ;
        r0.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.clear();
        ᛸᛴᲀᲈ r1 = r0.ᛲᛲᛸᲈ;
        synchronized (r1) {
            ((ᛱᛲᛱᲀ) r1.ᛲᛲᛸᲈ).ᲇᛲᛲᛳ();
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ.ᲇᛲᛲᛳ.setValue(Boolean.valueOf(z));
    }
}

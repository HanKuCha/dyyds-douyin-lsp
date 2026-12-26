package yyds;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲁᲈᲀ {
    public static final Handler ᲁᲈᲁᛶ = new Handler(Looper.getMainLooper());
    public final ᛸᛶᛴᛲ ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final ᲀᛲᲀᲈ ᲈᛵᲇᛶ;
    public final ᲀᲁᲇᲀ ᛴᛱᛲᛵ = new ᲀᲁᲇᲀ(this, 0);
    public final ᲀᲁᲇᲀ ᛲᛲᛸᲈ = new ᲀᲁᲇᲀ(this, 1);
    public final boolean ᲇᛸᛵᛶ = false;

    public ᲈᲁᲈᲀ(Activity activity, ᛸᛶᛴᛲ r5) {
        this.ᛶᛴᛵᲁ = r5;
        this.ᲇᛲᛲᛳ = activity.getPackageName();
        ᲀᛲᲀᲈ r6 = new ᲀᛲᲀᲈ();
        r6.ᛶᛴᛵᲁ = activity;
        this.ᲈᛵᲇᛶ = r6;
    }

    public static void ᲈᛵᲇᛶ(View view) {
        Context context = view.getContext();
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEvent = new AccessibilityEvent();
            accessibilityEvent.setEventType(64);
            accessibilityEvent.setClassName(Toast.class.getName());
            accessibilityEvent.setPackageName(context.getPackageName());
            view.dispatchPopulateAccessibilityEvent(accessibilityEvent);
            accessibilityManager.sendAccessibilityEvent(accessibilityEvent);
        }
    }

    public final void ᛶᛴᛵᲁ() {
        if (this.ᛸᛲᛵᲁ) {
            ᲀᲁᲇᲀ r0 = this.ᛴᛱᛲᛵ;
            Handler handler = ᲁᲈᲁᛶ;
            handler.removeCallbacks(r0);
            Looper looperMyLooper = Looper.myLooper();
            Looper mainLooper = Looper.getMainLooper();
            ᲀᲁᲇᲀ r3 = this.ᛲᛲᛸᲈ;
            if (looperMyLooper == mainLooper) {
                r3.run();
            } else {
                handler.removeCallbacks(r3);
                handler.post(r3);
            }
        }
    }

    public ᲈᲁᲈᲀ(Application application, ᛸᛶᛴᛲ r4) {
        this.ᛶᛴᛵᲁ = r4;
        this.ᲇᛲᛲᛳ = application.getPackageName();
        ᲀᛲᲀᲈ r5 = new ᲀᛲᲀᲈ();
        r5.ᲈᛵᲇᛶ = application;
        this.ᲈᛵᲇᛶ = r5;
    }
}

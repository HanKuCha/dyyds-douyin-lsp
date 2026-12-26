package yyds;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.view.View;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲁᲇᲀ implements Runnable {
    public final /* synthetic */ ᲈᲁᲈᲀ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲀᲁᲇᲀ(ᲈᲁᲈᲀ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    @Override // java.lang.Runnable
    public final void run() {
        WindowManager windowManager;
        Activity activity;
        byte b = this.ᛴᛱᛲᛵ;
        ᲈᲁᲈᲀ r2 = this.ᛲᛲᛸᲈ;
        WindowManager windowManager2 = null;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲀᛲᲀᲈ r0 = r2.ᲈᛵᲇᛶ;
                ᛸᛶᛴᛲ r5 = r2.ᛶᛴᛵᲁ;
                View view = r5.ᲈᛵᲇᛶ;
                if (view != null) {
                    Activity activity2 = r0.ᛶᛴᛵᲁ;
                    if (activity2 == null) {
                        Application application = r0.ᲈᛵᲇᛶ;
                        if (application != null) {
                            windowManager2 = (WindowManager) application.getSystemService("window");
                        }
                    } else if (!activity2.isDestroyed()) {
                        windowManager2 = r0.ᛶᛴᛵᲁ.getWindowManager();
                    }
                    if (windowManager2 != null) {
                        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                        layoutParams.height = -2;
                        layoutParams.width = -2;
                        layoutParams.format = -3;
                        layoutParams.flags = 152;
                        layoutParams.packageName = r2.ᲇᛲᛲᛳ;
                        layoutParams.gravity = r5.ᛸᛲᛵᲁ;
                        layoutParams.x = 0;
                        layoutParams.y = 0;
                        layoutParams.verticalMargin = 0.0f;
                        layoutParams.horizontalMargin = 0.0f;
                        layoutParams.windowAnimations = R.style.Animation.Toast;
                        layoutParams.setTitle("Toast");
                        layoutParams.layoutInDisplayCutoutMode = 1;
                        if (r2.ᲇᛸᛵᛶ) {
                            layoutParams.type = 2038;
                            layoutParams.flags &= -17;
                        }
                        try {
                            windowManager2.addView(view, layoutParams);
                            ᲈᲁᲈᲀ.ᲁᲈᲁᛶ.postDelayed(new ᲀᛱᛶ(this, (byte) 22), r5.ᲇᛸᛵᛶ == 1 ? 3500L : 2000L);
                            r0.ᲇᛲᛲᛳ = r2;
                            Activity activity3 = r0.ᛶᛴᛵᲁ;
                            if (activity3 != null) {
                                activity3.registerActivityLifecycleCallbacks(r0);
                            }
                            r2.ᛸᛲᛵᲁ = true;
                            ᲈᲁᲈᲀ.ᲈᛵᲇᛶ(view);
                            return;
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                ᲀᛲᲀᲈ r9 = r2.ᲈᛵᲇᛶ;
                View view2 = r2.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ;
                if (view2 != null) {
                    Activity activity4 = r9.ᛶᛴᛵᲁ;
                    if (activity4 == null) {
                        Application application2 = r9.ᲈᛵᲇᛶ;
                        if (application2 != null) {
                            windowManager = (WindowManager) application2.getSystemService("window");
                        } else {
                            windowManager = null;
                        }
                    } else if (activity4.isDestroyed()) {
                        windowManager = null;
                    } else {
                        windowManager = r9.ᛶᛴᛵᲁ.getWindowManager();
                    }
                    if (windowManager != null) {
                        try {
                            windowManager.removeViewImmediate(view2);
                            r9.ᲇᛲᛲᛳ = null;
                            activity = r9.ᛶᛴᛵᲁ;
                            if (activity != null) {
                                activity.unregisterActivityLifecycleCallbacks(r9);
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            r9.ᲇᛲᛲᛳ = null;
                            activity = r9.ᛶᛴᛵᲁ;
                            if (activity != null) {
                            }
                        } finally {
                            r9.ᲇᛲᛲᛳ = null;
                            Activity activity5 = r9.ᛶᛴᛵᲁ;
                            if (activity5 != null) {
                                activity5.unregisterActivityLifecycleCallbacks(r9);
                            }
                            r2.ᛸᛲᛵᲁ = false;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}

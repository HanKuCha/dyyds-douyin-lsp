package yyds;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛷᲈᛸ {
    public String ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ;
    public final ᲀᛳᛸᛸ ᛶᛲᲁᲀ;
    public final WeakReference ᛶᛴᛵᲁ;
    public ᲁᲁᛷᲈ ᛷᲈᛸᲀ;
    public final WindowManager ᛸᛲᛵᲁ;
    public ᛴᲀᲁᛴ ᛸᛳᛱᛷ;
    public ᛲᛲᛱᛶ ᲀᛵᛵᲁ;
    public final Object ᲁᲈᛳᛸ;
    public ᛸᛴᲁᲈ ᲁᲈᲁᛶ;
    public ᛲᛸᲀᲁ ᲇᛲᛲᛳ;
    public final WindowManager.LayoutParams ᲇᛸᛵᛶ;
    public Activity ᲈᛵᲇᛶ;

    /* JADX WARN: Type inference failed for: r1v2, types: [yyds.ᲀᛳᛸᛸ] */
    public ᛷᛷᲈᛸ(Activity activity) {
        WeakReference weakReference = new WeakReference(this);
        this.ᛶᛴᛵᲁ = weakReference;
        this.ᲁᲈᛳᛸ = new Object();
        final byte b = 0;
        new Runnable(this) { // from class: yyds.ᲀᛳᛸᛸ
            public final /* synthetic */ ᛷᛷᲈᛸ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                ᛷᛷᲈᛸ r1 = this.ᛲᛲᛸᲈ;
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        r1.ᛶᛴᛵᲁ();
                        break;
                    default:
                        r1.ᲁᲈᛳᛸ();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.ᛶᛲᲁᲀ = new Runnable(this) { // from class: yyds.ᲀᛳᛸᛸ
            public final /* synthetic */ ᛷᛷᲈᛸ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                ᛷᛷᲈᛸ r1 = this.ᛲᛲᛸᲈ;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        r1.ᛶᛴᛵᲁ();
                        break;
                    default:
                        r1.ᲁᲈᛳᛸ();
                        break;
                }
            }
        };
        this.ᲈᛵᲇᛶ = activity;
        this.ᲇᛲᛲᛳ = new ᛲᛸᲀᲁ(activity);
        this.ᛸᛲᛵᲁ = (WindowManager) activity.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.ᲇᛸᛵᛶ = layoutParams;
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation.Toast;
        layoutParams.packageName = activity.getPackageName();
        this.ᲇᛸᛵᛶ.flags = 40;
        ArrayList arrayList = ᛵᛱᛶᲀ.ᛶᛴᛵᲁ;
        synchronized (ᛵᛱᛶᲀ.class) {
            if (((ᛷᛷᲈᛸ) weakReference.get()) != null) {
                ᛵᛱᛶᲀ.ᛶᛴᛵᲁ.add(weakReference);
            }
        }
        View decorView = activity.getWindow().getDecorView();
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        if ((attributes.flags & 1024) != 0 || (decorView.getSystemUiVisibility() & 4) != 0) {
            this.ᲇᛸᛵᛶ.flags |= 1024;
            ᲈᛵᲇᛶ();
        }
        this.ᲇᛸᛵᛶ.layoutInDisplayCutoutMode = attributes.layoutInDisplayCutoutMode;
        ᲈᛵᲇᛶ();
        int i = attributes.systemUiVisibility;
        if (i != 0) {
            this.ᲇᛸᛵᛶ.systemUiVisibility = i;
            ᲈᛵᲇᛶ();
        }
        if (decorView.getSystemUiVisibility() != 0) {
            this.ᲇᛲᛲᛳ.setSystemUiVisibility(decorView.getSystemUiVisibility());
        }
        ᛸᛴᲁᲈ r1 = new ᛸᛴᲁᲈ();
        r1.ᛶᛴᛵᲁ = activity;
        r1.ᲈᛵᲇᛶ = weakReference;
        this.ᲁᲈᲁᛶ = r1;
        activity.registerActivityLifecycleCallbacks(r1);
    }

    public final void ᛲᛲᛸᲈ() {
        WindowManager.LayoutParams layoutParams = this.ᲇᛸᛵᛶ;
        layoutParams.softInputMode = 32;
        layoutParams.flags &= -9;
        ᲈᛵᲇᛶ();
        ᲈᛵᲇᛶ();
    }

    public final void ᛴᛱᛲᛵ(ViewGroup viewGroup) {
        int i;
        ᛲᛸᲀᲁ r0 = this.ᲇᛲᛲᛳ;
        if (r0 == null) {
            return;
        }
        if (r0.getChildCount() > 0) {
            this.ᲇᛲᛲᛳ.removeAllViews();
        }
        this.ᲇᛲᛲᛳ.addView(viewGroup);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
        }
        WindowManager.LayoutParams layoutParams2 = this.ᲇᛸᛵᛶ;
        int i2 = layoutParams2.gravity;
        if (i2 == 0) {
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                i = ((FrameLayout.LayoutParams) layoutParams).gravity;
                if (i != -1) {
                    layoutParams2.gravity = i;
                    i2 = i;
                }
            } else if ((layoutParams instanceof LinearLayout.LayoutParams) && (i = ((LinearLayout.LayoutParams) layoutParams).gravity) != -1) {
                layoutParams2.gravity = i;
                i2 = i;
            }
            if (i2 == 0) {
                layoutParams2.gravity = 17;
            }
        }
        if (layoutParams != null) {
            int i3 = layoutParams2.width;
            if (i3 == -2 && layoutParams2.height == -2) {
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
            } else {
                layoutParams.width = i3;
                layoutParams.height = layoutParams2.height;
            }
        }
        ᲈᛵᲇᛶ();
    }

    public final void ᛶᛴᛵᲁ() {
        if (this.ᛴᛱᛲᛵ) {
            try {
                try {
                    this.ᛸᛲᛵᲁ.removeViewImmediate(this.ᲇᛲᛲᛳ);
                    ᛲᛲᛱᛶ r1 = this.ᲀᛵᛵᲁ;
                    if (r1 != null) {
                        r1.ᲇᛸᛵᛶ();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                this.ᛴᛱᛲᛵ = false;
            }
        }
    }

    public final void ᛷᲈᛸᲀ() {
        ᛲᛸᲀᲁ r0 = this.ᲇᛲᛲᛳ;
        if (r0 != null) {
            if (r0.getChildCount() == 0) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("WindowParams and view cannot be empty");
                return;
            }
            if (this.ᛴᛱᛲᛵ) {
                ᲁᲈᛳᛸ();
                return;
            }
            Activity activity = this.ᲈᛵᲇᛶ;
            if (activity == null || !(activity.isFinishing() || activity.isDestroyed())) {
                try {
                    ViewParent parent = this.ᲇᛲᛲᛳ.getParent();
                    WindowManager windowManager = this.ᛸᛲᛵᲁ;
                    if (parent != null) {
                        windowManager.removeViewImmediate(this.ᲇᛲᛲᛳ);
                    }
                    windowManager.addView(this.ᲇᛲᛲᛳ, this.ᲇᛸᛵᛶ);
                    this.ᛴᛱᛲᛵ = true;
                    ᛴᲀᲁᛴ r1 = this.ᛸᛳᛱᛷ;
                    if (r1 != null) {
                        r1.ᛴᛱᛲᛵ = this;
                        ᛲᛸᲀᲁ r2 = this.ᲇᛲᛲᛳ;
                        r1.ᛲᛲᛸᲈ = r2;
                        if (r2 != null) {
                            r2.setOnTouchListener(r1);
                            r1.ᛴᛱᛲᛵ();
                            r1.ᲇᛸᛵᛶ();
                        }
                    }
                    ᛲᛲᛱᛶ r3 = this.ᲀᛵᛵᲁ;
                    if (r3 != null) {
                        r3.ᛷᲈᛸᲀ(this);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public final void ᛸᛲᛵᲁ() {
        ᲀᲀᛷᛳ.ᛶᛴᛵᲁ.removeCallbacksAndMessages(this.ᲁᲈᛳᛸ);
        if (this.ᛴᛱᛲᛵ) {
            ᛶᛴᛵᲁ();
        }
        ᲁᲁᛷᲈ r0 = this.ᛷᲈᛸᲀ;
        if (r0 != null) {
            Activity activity = this.ᲈᛵᲇᛶ;
            if (activity != null) {
                Context applicationContext = activity.getApplicationContext();
                if (applicationContext != null) {
                    applicationContext.unregisterComponentCallbacks(r0);
                }
                WeakReference weakReference = r0.ᛲᛲᛸᲈ;
                if (weakReference != null) {
                    weakReference.clear();
                }
                r0.ᛲᛲᛸᲈ = null;
            }
            this.ᛷᲈᛸᲀ = null;
        }
        ᛲᛲᛱᛶ r1 = this.ᲀᛵᛵᲁ;
        if (r1 != null) {
            r1.ᲁᲈᛳᛸ(this);
            this.ᲀᛵᛵᲁ = null;
        }
        ᛸᛴᲁᲈ r2 = this.ᲁᲈᲁᛶ;
        if (r2 != null) {
            Activity activity2 = r2.ᛶᛴᛵᲁ;
            if (activity2 != null) {
                activity2.unregisterActivityLifecycleCallbacks(r2);
            }
            this.ᲁᲈᲁᛶ = null;
        }
        ᛴᲀᲁᛴ r3 = this.ᛸᛳᛱᛷ;
        if (r3 != null) {
            r3.ᛴᛱᛲᛵ = null;
            ᛲᛸᲀᲁ r4 = r3.ᛲᛲᛸᲈ;
            if (r4 != null) {
                r4.setOnTouchListener(null);
                r3.ᛲᛲᛸᲈ = null;
            }
            this.ᛸᛳᛱᛷ = null;
        }
        this.ᲈᛵᲇᛶ = null;
        this.ᲇᛲᛲᛳ = null;
        WeakReference weakReference2 = this.ᛶᛴᛵᲁ;
        ArrayList arrayList = ᛵᛱᛶᲀ.ᛶᛴᛵᲁ;
        synchronized (ᛵᛱᛶᲀ.class) {
            weakReference2.clear();
            ᛵᛱᛶᲀ.ᛶᛴᛵᲁ.remove(weakReference2);
        }
    }

    public final void ᛸᛳᛱᛷ(ᛴᲀᲁᛴ r3) {
        this.ᛸᛳᛱᛷ = r3;
        WindowManager.LayoutParams layoutParams = this.ᲇᛸᛵᛶ;
        layoutParams.flags &= -17;
        ᲈᛵᲇᛶ();
        layoutParams.flags &= -513;
        ᲈᛵᲇᛶ();
        if (this.ᛴᛱᛲᛵ) {
            ᲁᲈᛳᛸ();
            r3.ᛴᛱᛲᛵ = this;
            ᛲᛸᲀᲁ r0 = this.ᲇᛲᛲᛳ;
            r3.ᛲᛲᛸᲈ = r0;
            if (r0 != null) {
                r0.setOnTouchListener(r3);
                r3.ᛴᛱᛲᛵ();
                r3.ᲇᛸᛵᛶ();
            }
        }
        Activity activity = this.ᲈᛵᲇᛶ;
        Resources resources = activity != null ? activity.getResources() : null;
        Configuration configuration = resources != null ? resources.getConfiguration() : null;
        if (configuration != null) {
            ᲁᲁᛷᲈ r4 = this.ᛷᲈᛸᲀ;
            if (r4 == null) {
                int i = configuration.orientation;
                r4 = new ᲁᲁᛷᲈ();
                r4.ᛴᛱᛲᛵ = i;
                this.ᛷᲈᛸᲀ = r4;
            }
            Activity activity2 = this.ᲈᛵᲇᛶ;
            if (activity2 != null) {
                Context applicationContext = activity2.getApplicationContext();
                if (applicationContext != null) {
                    applicationContext.registerComponentCallbacks(r4);
                }
                r4.ᛲᛲᛸᲈ = new WeakReference(this);
            }
        }
    }

    public final void ᲀᛵᛵᲁ(int i, int i2) {
        WindowManager.LayoutParams layoutParams = this.ᲇᛸᛵᛶ;
        layoutParams.gravity = 51;
        layoutParams.x = i;
        layoutParams.y = i2;
        ᲈᛵᲇᛶ();
    }

    public final void ᲁᲈᛳᛸ() {
        if (this.ᛴᛱᛲᛵ) {
            try {
                this.ᛸᛲᛵᲁ.updateViewLayout(this.ᲇᛲᛲᛳ, this.ᲇᛸᛵᛶ);
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
        }
    }

    public final void ᲁᲈᲁᛶ() {
        this.ᲇᛸᛵᛶ.windowAnimations = R.style.Animation.Translucent;
        ᲈᛵᲇᛶ();
    }

    public final View ᲇᛲᛲᛳ() {
        ᛲᛸᲀᲁ r0 = this.ᲇᛲᛲᛳ;
        if (r0 == null || r0.getChildCount() == 0) {
            return null;
        }
        return this.ᲇᛲᛲᛳ.getChildAt(0);
    }

    public final void ᲇᛸᛵᛶ(long j, Runnable runnable) {
        Handler handler = ᲀᲀᛷᛳ.ᛶᛴᛵᲁ;
        if (j < 0) {
            j = 0;
        }
        ᲀᲀᛷᛳ.ᛶᛴᛵᲁ.postAtTime(runnable, this.ᲁᲈᛳᛸ, SystemClock.uptimeMillis() + j);
    }

    public final void ᲈᛵᲇᛶ() {
        if (this.ᛴᛱᛲᛵ) {
            Handler handler = ᲀᲀᛷᛳ.ᛶᛴᛵᲁ;
            ᲀᛳᛸᛸ r1 = this.ᛶᛲᲁᲀ;
            handler.removeCallbacks(r1);
            ᲇᛸᛵᛶ(0L, r1);
        }
    }
}

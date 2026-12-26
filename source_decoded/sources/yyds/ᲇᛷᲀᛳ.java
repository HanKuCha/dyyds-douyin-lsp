package yyds;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛷᲀᛳ extends ᛸᲈᛷ implements ᲇᛷᛱᛸ, LayoutInflater.Factory2 {
    public ᛸᛷᲁᛲ ᛱᲀᛲᲀ;
    public boolean ᛲᛲᛱᲀ;
    public final Object ᛲᛴᲁᛷ;
    public PopupWindow ᛲᲀᛳᛶ;
    public int ᛲᲁᛷᛶ;
    public boolean ᛳᛱᲈᛳ;
    public Rect ᛳᛵᲀᛶ;
    public ᛳᛳᛲᲈ[] ᛳᲁᲇ;
    public ActionBarContextView ᛳᲈᲁᛲ;
    public boolean ᛴᛸᲁᛷ;
    public boolean ᛵᛱᛲᛴ;
    public OnBackInvokedDispatcher ᛵᛵᛴ;
    public Window ᛵᛷᛶ;
    public View ᛵᛸᛵᛴ;
    public CharSequence ᛵᲇᛴᲇ;
    public ᛴᛲᲁ ᛶᛱᛳᛸ;
    public ᛳᛳᛲᲈ ᛶᛱᛸᛲ;
    public boolean ᛶᛲᲈᲈ;
    public boolean ᛶᛵ;
    public Rect ᛶᛵᛵᛷ;
    public boolean ᛶᛷᛷᛶ;
    public TextView ᛶᲈᛸ;
    public boolean ᛷᲀᛴᛱ;
    public Configuration ᛷᲀᛸᛶ;
    public int ᛷᲇᛲᛷ;
    public boolean ᛸᛲᛱᲀ;
    public boolean ᛸᛲᲁᲀ;
    public ᛶᲈᲀᲁ ᛸᛳᛶᲁ;
    public ActionBarOverlayLayout ᛸᛴᲈᛳ;
    public int ᛸᲀᲇᛲ;
    public ᛸᛴᛶᛱ ᛸᲁᲈᲀ;
    public boolean ᲀᛱᛶ;
    public boolean ᲀᛷᛲᲈ;
    public ViewGroup ᲀᲈᛳᲁ;
    public boolean ᲁᛱᲀᲈ;
    public boolean ᲁᛳᛵᲀ;
    public ᲁᛵᛲᛳ ᲁᛵᛵᛶ;
    public ᲇᲀᛱᲇ ᲁᛵᲀᛵ;
    public boolean ᲇᛱᲈᛵ;
    public final int ᲇᛳᛸᛱ;
    public boolean ᲇᛵᲀᛷ;
    public final Context ᲇᲈᛱᛵ;
    public ᲇᛲᛳᲀ ᲇᲈᛷᲈ;
    public ᛴᛶᛲᲁ ᲈᛴᛱᲇ;
    public ᛸᛴᛶᛱ ᲈᛴᛸᲀ;
    public OnBackInvokedCallback ᲈᛵᛷᛶ;
    public ᛸᲈᲁᛸ ᲈᛶᛱᛳ;
    public static final ᛶᲀᲈᛳ ᛶᛱᲇᛶ = new ᛶᲀᲈᛳ(0);
    public static final int[] ᛸᛷᛶᛳ = {R.attr.windowBackground};
    public static final boolean ᛳᛶᲇᛵ = !"robolectric".equals(Build.FINGERPRINT);
    public static final boolean ᛸᛸᛶᲈ = true;
    public ᲀᲀᛴᛱ ᲇᲀᛴᛸ = null;
    public final boolean ᛱᛸᛷᛸ = true;
    public final ᲁᛵᛲᛳ ᲇᛴᲈᲈ = new ᲁᛵᛲᛳ(this, 0);

    public ᲇᛷᲀᛳ(Context context, Window window, ᲇᲀᛷᛴ r6, Object obj) {
        AppCompatActivity appCompatActivity;
        this.ᲇᛳᛸᛱ = -100;
        this.ᲇᲈᛱᛵ = context;
        this.ᛲᛴᲁᛷ = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof AppCompatActivity) {
                        appCompatActivity = (AppCompatActivity) context;
                        break;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                appCompatActivity = null;
                break;
            }
            if (appCompatActivity != null) {
                throw null;
            }
        }
        if (this.ᲇᛳᛸᛱ == -100) {
            String name = this.ᛲᛴᲁᛷ.getClass().getName();
            ᛶᲀᲈᛳ r7 = ᛶᛱᲇᛶ;
            Integer num = (Integer) r7.get(name);
            if (num != null) {
                this.ᲇᛳᛸᛱ = num.intValue();
                r7.remove(this.ᛲᛴᲁᛷ.getClass().getName());
            }
        }
        if (window != null) {
            ᲁᲈᛳᛸ(window);
        }
        ᛲᲈᛲᲇ.ᲇᛲᛲᛳ();
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        ᛸᛷᲁᛲ r0 = this.ᛱᲀᛲᲀ;
        if (r0 == null) {
            int[] iArr = ᛵᛸᛸᛵ.ᲀᛵᛵᲁ;
            Context context2 = this.ᲇᲈᛱᛵ;
            String string = context2.obtainStyledAttributes(iArr).getString(116);
            if (string == null) {
                r0 = new ᛸᛷᲁᛲ();
                this.ᛱᲀᛲᲀ = r0;
            } else {
                try {
                    r0 = (ᛸᛷᲁᛲ) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.ᛱᲀᛲᲀ = r0;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    r0 = new ᛸᛷᲁᛲ();
                    this.ᛱᲀᛲᲀ = r0;
                }
            }
        }
        ᛸᛷᲁᛲ r1 = r0;
        int i = ᛷᲁᛷᛱ.ᛶᛴᛵᲁ;
        return r1.createView(view, str, context, attributeSet, false, false, true, false);
    }

    @Override // yyds.ᛸᲈᛷ
    public final void ᛲᛲᛸᲈ(int i) {
        ᛸᛳᛶᲁ();
        ViewGroup viewGroup = (ViewGroup) this.ᲀᲈᛳᲁ.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.ᲇᲈᛱᛵ).inflate(i, viewGroup);
        this.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ(this.ᛵᛷᛶ.getCallback());
    }

    public final void ᛲᛴᲁᛷ(ᛳᛳᛲᲈ r4, boolean z) {
        ᲁᛷᛳᛳ r2;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ᛱᛳᲀᛳ r0;
        if (z && r4.ᛶᛴᛵᲁ == 0 && (actionBarOverlayLayout = this.ᛸᛴᲈᛳ) != null) {
            actionBarOverlayLayout.ᛷᲈᛸᲀ();
            ActionMenuView actionMenuView = ((ᛸᲁᲀᛲ) actionBarOverlayLayout.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
            if (actionMenuView != null && (r0 = actionMenuView.ᲇᲈᛷᲈ) != null && r0.ᛷᲈᛸᲀ()) {
                ᲁᛱᲇᛳ(r4.ᲁᲈᲁᛶ);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.ᲇᲈᛱᛵ.getSystemService("window");
        if (windowManager != null && r4.ᛶᛲᲁᲀ && (r2 = r4.ᲇᛸᛵᛶ) != null) {
            windowManager.removeView(r2);
            if (z) {
                ᛶᛲᲁᲀ(r4.ᛶᛴᛵᲁ, r4, null);
            }
        }
        r4.ᛷᲈᛸᲀ = false;
        r4.ᲁᲈᛳᛸ = false;
        r4.ᛶᛲᲁᲀ = false;
        r4.ᛴᛱᛲᛵ = null;
        r4.ᲁᛱᲇᛳ = true;
        if (this.ᛶᛱᛸᛲ == r4) {
            this.ᛶᛱᛸᛲ = null;
        }
        if (r4.ᛶᛴᛵᲁ == 0) {
            ᲇᲀᛴᛸ();
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x010e  */
    /* JADX WARN: Code duplicated, block: B:80:0x011f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0132  */
    /* JADX WARN: Code duplicated, block: B:88:0x0137  */
    /* JADX WARN: Code duplicated, block: B:91:0x0142  */
    /* JADX WARN: Code duplicated, block: B:92:0x0144  */
    public final boolean ᛲᲀᛳᛶ(ᛳᛳᛲᲈ r13, KeyEvent keyEvent) {
        Resources.Theme themeNewTheme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        Bundle bundle;
        int deviceId;
        boolean z;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.ᛳᛱᲈᛳ) {
            boolean z2 = r13.ᛷᲈᛸᲀ;
            int i = r13.ᛶᛴᛵᲁ;
            if (z2) {
                return true;
            }
            ᛳᛳᛲᲈ r0 = this.ᛶᛱᛸᛲ;
            if (r0 != null && r0 != r13) {
                ᛲᛴᲁᛷ(r0, false);
            }
            Window.Callback callback = this.ᛵᛷᛶ.getCallback();
            if (callback != null) {
                r13.ᛲᛲᛸᲈ = callback.onCreatePanelView(i);
            }
            boolean z3 = i == 0 || i == 108;
            if (z3 && (actionBarOverlayLayout4 = this.ᛸᛴᲈᛳ) != null) {
                actionBarOverlayLayout4.ᛷᲈᛸᲀ();
                ((ᛸᲁᲀᛲ) actionBarOverlayLayout4.ᲀᛵᛵᲁ).ᲁᲈᛳᛸ = true;
            }
            if (r13.ᛲᛲᛸᲈ == null) {
                ᛳᛱᛶᲈ r6 = r13.ᲁᲈᲁᛶ;
                if (r6 != null) {
                    if (r13.ᛲᛴᲁᛷ) {
                    }
                    r13.ᲁᲈᲁᛶ.ᲈᛴᛱᲇ();
                    bundle = r13.ᲇᲈᛱᛵ;
                    if (bundle != null) {
                        r13.ᲁᲈᲁᛶ.ᲁᛵᲀᛵ(bundle);
                        r13.ᲇᲈᛱᛵ = null;
                    }
                    if (!callback.onPreparePanel(0, r13.ᛲᛲᛸᲈ, r13.ᲁᲈᲁᛶ)) {
                        if (z3 && (actionBarOverlayLayout3 = this.ᛸᛴᲈᛳ) != null) {
                            actionBarOverlayLayout3.ᲁᲈᛳᛸ(null, this.ᲈᛴᛱᲇ);
                        }
                        r13.ᲁᲈᲁᛶ.ᛸᛴᲈᛳ();
                        return false;
                    }
                    if (keyEvent != null) {
                        deviceId = keyEvent.getDeviceId();
                    } else {
                        deviceId = -1;
                    }
                    if (KeyCharacterMap.load(deviceId).getKeyboardType() != 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r13.ᲁᲈᲁᛶ.setQwertyMode(z);
                    r13.ᲁᲈᲁᛶ.ᛸᛴᲈᛳ();
                } else {
                    Context context = this.ᲇᲈᛱᛵ;
                    if ((i == 0 || i == 108) && this.ᛸᛴᲈᛳ != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(1711538187, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(1711538188, typedValue, true);
                        } else {
                            theme.resolveAttribute(1711538188, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            ᲁᲈᲈᲈ r4 = new ᲁᲈᲈᲈ(context, 0);
                            r4.getTheme().setTo(themeNewTheme);
                            context = r4;
                        }
                    }
                    ᛳᛱᛶᲈ r5 = new ᛳᛱᛶᲈ(context);
                    r5.ᲀᛵᛵᲁ = this;
                    ᛳᛱᛶᲈ r7 = r13.ᲁᲈᲁᛶ;
                    if (r5 != r7) {
                        if (r7 != null) {
                            r7.ᛸᛳᛶᲁ(r13.ᛸᛳᛱᛷ);
                        }
                        r13.ᲁᲈᲁᛶ = r5;
                        ᲈᛸᛸᛸ r8 = r13.ᛸᛳᛱᛷ;
                        if (r8 != null) {
                            r5.ᲈᛵᲇᛶ(r8, r5.ᛴᛱᛲᛵ);
                        }
                    }
                    r6 = r13.ᲁᲈᲁᛶ;
                    if (r6 != null) {
                    }
                }
                if (z3 && (actionBarOverlayLayout2 = this.ᛸᛴᲈᛳ) != null) {
                    ᛴᛶᛲᲁ r9 = this.ᲈᛴᛱᲇ;
                    if (r9 == null) {
                        r9 = new ᛴᛶᛲᲁ(this);
                        this.ᲈᛴᛱᲇ = r9;
                    }
                    actionBarOverlayLayout2.ᲁᲈᛳᛸ(r6, r9);
                }
                r13.ᲁᲈᲁᛶ.ᲈᛴᛱᲇ();
                if (callback.onCreatePanelMenu(i, r13.ᲁᲈᲁᛶ)) {
                    r13.ᛲᛴᲁᛷ = false;
                    r13.ᲁᲈᲁᛶ.ᲈᛴᛱᲇ();
                    bundle = r13.ᲇᲈᛱᛵ;
                    if (bundle != null) {
                        r13.ᲁᲈᲁᛶ.ᲁᛵᲀᛵ(bundle);
                        r13.ᲇᲈᛱᛵ = null;
                    }
                    if (!callback.onPreparePanel(0, r13.ᛲᛲᛸᲈ, r13.ᲁᲈᲁᛶ)) {
                        if (z3) {
                            actionBarOverlayLayout3.ᲁᲈᛳᛸ(null, this.ᲈᛴᛱᲇ);
                        }
                        r13.ᲁᲈᲁᛶ.ᛸᛴᲈᛳ();
                        return false;
                    }
                    if (keyEvent != null) {
                        deviceId = keyEvent.getDeviceId();
                    } else {
                        deviceId = -1;
                    }
                    if (KeyCharacterMap.load(deviceId).getKeyboardType() != 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r13.ᲁᲈᲁᛶ.setQwertyMode(z);
                    r13.ᲁᲈᲁᛶ.ᛸᛴᲈᛳ();
                } else {
                    ᛳᛱᛶᲈ r14 = r13.ᲁᲈᲁᛶ;
                    if (r14 != null) {
                        if (r14 != null) {
                            r14.ᛸᛳᛶᲁ(r13.ᛸᛳᛱᛷ);
                        }
                        r13.ᲁᲈᲁᛶ = null;
                    }
                    if (z3 && (actionBarOverlayLayout = this.ᛸᛴᲈᛳ) != null) {
                        actionBarOverlayLayout.ᲁᲈᛳᛸ(null, this.ᲈᛴᛱᲇ);
                    }
                }
            }
            r13.ᛷᲈᛸᲀ = true;
            r13.ᲁᲈᛳᛸ = false;
            this.ᛶᛱᛸᛲ = r13;
            return true;
        }
        return false;
    }

    public final boolean ᛳᲈᲁᛲ(ᛳᛳᛲᲈ r3, int i, KeyEvent keyEvent) {
        ᛳᛱᛶᲈ r2;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((r3.ᛷᲈᛸᲀ || ᛲᲀᛳᛶ(r3, keyEvent)) && (r2 = r3.ᲁᲈᲁᛶ) != null) {
            return r2.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0029  */
    @Override // yyds.ᲇᛷᛱᛸ
    public final boolean ᛴᛱᛲᛵ(ᛳᛱᛶᲈ r7, MenuItem menuItem) {
        ᛳᛳᛲᲈ r4;
        Window.Callback callback = this.ᛵᛷᛶ.getCallback();
        if (callback != null && !this.ᛳᛱᲈᛳ) {
            ᛳᛱᛶᲈ r8 = r7.ᛷᲈᛸᲀ();
            ᛳᛳᛲᲈ[] r6 = this.ᛳᲁᲇ;
            int length = r6 != null ? r6.length : 0;
            for (int i = 0; i < length; i++) {
                r4 = r6[i];
                if (r4 != null && r4.ᲁᲈᲁᛶ == r8) {
                    if (r4 != null) {
                        return callback.onMenuItemSelected(r4.ᛶᛴᛵᲁ, menuItem);
                    }
                }
            }
            r4 = null;
            if (r4 != null) {
                return callback.onMenuItemSelected(r4.ᛶᛴᛵᲁ, menuItem);
            }
        }
        return false;
    }

    public final void ᛵᛷᛶ(int i) {
        ᛳᛳᛲᲈ r0 = ᛵᲇᛴᲇ(i);
        if (r0.ᲁᲈᲁᛶ != null) {
            Bundle bundle = new Bundle();
            r0.ᲁᲈᲁᛶ.ᲈᛶᛱᛳ(bundle);
            if (bundle.size() > 0) {
                r0.ᲇᲈᛱᛵ = bundle;
            }
            r0.ᲁᲈᲁᛶ.ᲈᛴᛱᲇ();
            r0.ᲁᲈᲁᛶ.clear();
        }
        r0.ᛲᛴᲁᛷ = true;
        r0.ᲁᛱᲇᛳ = true;
        if ((i == 108 || i == 0) && this.ᛸᛴᲈᛳ != null) {
            ᛳᛳᛲᲈ r1 = ᛵᲇᛴᲇ(0);
            r1.ᛷᲈᛸᲀ = false;
            ᛲᲀᛳᛶ(r1, null);
        }
    }

    public final ᛳᛳᛲᲈ ᛵᲇᛴᲇ(int i) {
        ᛳᛳᛲᲈ[] r0 = this.ᛳᲁᲇ;
        if (r0 == null || r0.length <= i) {
            ᛳᛳᛲᲈ[] r2 = new ᛳᛳᛲᲈ[i + 1];
            if (r0 != null) {
                System.arraycopy(r0, 0, r2, 0, r0.length);
            }
            this.ᛳᲁᲇ = r2;
            r0 = r2;
        }
        ᛳᛳᛲᲈ r4 = r0[i];
        if (r4 != null) {
            return r4;
        }
        ᛳᛳᛲᲈ r5 = new ᛳᛳᛲᲈ();
        r5.ᛶᛴᛵᲁ = i;
        r5.ᲁᛱᲇᛳ = false;
        r0[i] = r5;
        return r5;
    }

    public final boolean ᛶᛱᛳᛸ() {
        ᛴᛵᲇᛶ r5;
        ᛲᛲᛷᛸ r0;
        boolean z = this.ᛸᛲᲁᲀ;
        this.ᛸᛲᲁᲀ = false;
        ᛳᛳᛲᲈ r2 = ᛵᲇᛴᲇ(0);
        if (!r2.ᛶᛲᲁᲀ) {
            ᲇᛲᛳᲀ r1 = this.ᲇᲈᛷᲈ;
            if (r1 != null) {
                r1.ᲈᛵᲇᛶ();
                return true;
            }
            ᛸᛴᲈᛳ();
            ᲇᲀᛱᲇ r6 = this.ᲁᛵᲀᛵ;
            if (r6 == null || (r5 = r6.ᲇᛸᛵᛶ) == null || (r0 = ((ᛸᲁᲀᛲ) r5).ᛶᛴᛵᲁ.ᛳᲁᲇ) == null || r0.ᛲᛲᛸᲈ == null) {
                return false;
            }
            ᛲᛲᛷᛸ r7 = ((ᛸᲁᲀᛲ) r5).ᛶᛴᛵᲁ.ᛳᲁᲇ;
            ᛷᛲᛱ r8 = r7 == null ? null : r7.ᛲᛲᛸᲈ;
            if (r8 != null) {
                r8.collapseActionView();
            }
        } else if (!z) {
            ᛲᛴᲁᛷ(r2, true);
            return true;
        }
        return true;
    }

    public final void ᛶᛲᲁᲀ(int i, ᛳᛳᛲᲈ r4, ᛳᛱᛶᲈ r5) {
        if (r5 == null) {
            if (r4 == null && i >= 0) {
                ᛳᛳᛲᲈ[] r0 = this.ᛳᲁᲇ;
                if (i < r0.length) {
                    r4 = r0[i];
                }
            }
            if (r4 != null) {
                r5 = r4.ᲁᲈᲁᛶ;
            }
        }
        if ((r4 == null || r4.ᛶᛲᲁᲀ) && !this.ᛳᛱᲈᛳ) {
            ᛶᲈᲀᲁ r6 = this.ᛸᛳᛶᲁ;
            Window.Callback callback = this.ᛵᛷᛶ.getCallback();
            r6.getClass();
            try {
                r6.ᛸᛳᛱᛷ = true;
                callback.onPanelClosed(i, r5);
            } finally {
                r6.ᛸᛳᛱᛷ = false;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r6.ᛷᲈᛸᲀ() != false) goto L20;
     */
    @Override // yyds.ᲇᛷᛱᛸ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ᛶᛴᛵᲁ(ᛳᛱᛶᲈ r6) {
        ActionMenuView actionMenuView;
        ᛱᛳᲀᛳ r5;
        ᛱᛳᲀᛳ r2;
        ᛱᛳᲀᛳ r0;
        ActionBarOverlayLayout actionBarOverlayLayout = this.ᛸᛴᲈᛳ;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.ᛷᲈᛸᲀ();
            Toolbar toolbar = ((ᛸᲁᲀᛲ) actionBarOverlayLayout.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.ᛴᛱᛲᛵ) != null && actionMenuView.ᛶᛱᛳᛸ) {
                if (ViewConfiguration.get(this.ᲇᲈᛱᛵ).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.ᛸᛴᲈᛳ;
                    actionBarOverlayLayout2.ᛷᲈᛸᲀ();
                    ActionMenuView actionMenuView2 = ((ᛸᲁᲀᛲ) actionBarOverlayLayout2.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
                    if (actionMenuView2 != null) {
                        ᛱᛳᲀᛳ r7 = actionMenuView2.ᲇᲈᛷᲈ;
                        if (r7 != null) {
                            if (r7.ᛳᲈᲁᛲ == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.ᛵᛷᛶ.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = this.ᛸᛴᲈᛳ;
                actionBarOverlayLayout3.ᛷᲈᛸᲀ();
                ActionMenuView actionMenuView3 = ((ᛸᲁᲀᛲ) actionBarOverlayLayout3.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
                if (actionMenuView3 != null && (r2 = actionMenuView3.ᲇᲈᛷᲈ) != null && r2.ᛷᲈᛸᲀ()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.ᛸᛴᲈᛳ;
                    actionBarOverlayLayout4.ᛷᲈᛸᲀ();
                    ActionMenuView actionMenuView4 = ((ᛸᲁᲀᛲ) actionBarOverlayLayout4.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
                    if (actionMenuView4 != null && (r0 = actionMenuView4.ᲇᲈᛷᲈ) != null) {
                        r0.ᛴᛱᛲᛵ();
                    }
                    if (this.ᛳᛱᲈᛳ) {
                        return;
                    }
                    callback.onPanelClosed(108, ᛵᲇᛴᲇ(0).ᲁᲈᲁᛶ);
                    return;
                }
                if (callback == null || this.ᛳᛱᲈᛳ) {
                    return;
                }
                if (this.ᛸᛲᛱᲀ && (this.ᛸᲀᲇᛲ & 1) != 0) {
                    View decorView = this.ᛵᛷᛶ.getDecorView();
                    ᲁᛵᛲᛳ r3 = this.ᲇᛴᲈᲈ;
                    decorView.removeCallbacks(r3);
                    r3.run();
                }
                ᛳᛳᛲᲈ r1 = ᛵᲇᛴᲇ(0);
                ᛳᛱᛶᲈ r4 = r1.ᲁᲈᲁᛶ;
                if (r4 == null || r1.ᛲᛴᲁᛷ || !callback.onPreparePanel(0, r1.ᛲᛲᛸᲈ, r4)) {
                    return;
                }
                callback.onMenuOpened(108, r1.ᲁᲈᲁᛶ);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.ᛸᛴᲈᛳ;
                actionBarOverlayLayout5.ᛷᲈᛸᲀ();
                ActionMenuView actionMenuView5 = ((ᛸᲁᲀᛲ) actionBarOverlayLayout5.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
                if (actionMenuView5 == null || (r5 = actionMenuView5.ᲇᲈᛷᲈ) == null) {
                    return;
                }
                r5.ᲁᲈᛳᛸ();
                return;
            }
        }
        ᛳᛳᛲᲈ r8 = ᛵᲇᛴᲇ(0);
        r8.ᲁᛱᲇᛳ = true;
        ᛲᛴᲁᛷ(r8, false);
        ᲇᲈᛷᲈ(r8, null);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01af  */
    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ᛷᲈᛸᲀ(boolean z, boolean z2) {
        ᲁᛶᛳᲀ r8;
        int i;
        int i2;
        boolean z3;
        ᲁᛶᛳᲀ r0;
        ᲁᛶᛳᲀ r1;
        if (this.ᛳᛱᲈᛳ) {
            return false;
        }
        int i3 = this.ᲇᛳᛸᛱ;
        if (i3 == -100) {
            i3 = ᛸᲈᛷ.ᛲᛲᛸᲈ;
        }
        boolean z4 = true;
        Context context = this.ᲇᲈᛱᛵ;
        int i4 = -1;
        if (i3 != -100) {
            if (i3 == -1) {
                i4 = i3;
            } else if (i3 != 0) {
                if (i3 == 1 || i3 == 2) {
                    i4 = i3;
                } else if (i3 == 3) {
                    ᛸᛴᛶᛱ r2 = this.ᲈᛴᛸᲀ;
                    if (r2 == null) {
                        r2 = new ᛸᛴᛶᛱ(this, context);
                        this.ᲈᛴᛸᲀ = r2;
                    }
                    i4 = r2.ᛴᛱᛲᛵ();
                } else {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    i4 = 0;
                }
            } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                i4 = ᲈᛶᛱᛳ(context).ᛴᛱᛲᛵ();
            }
        }
        if (Build.VERSION.SDK_INT >= 33 || Build.VERSION.SDK_INT >= 33 || (r0 = ᛸᲈᛷ.ᲁᲈᲁᛶ) == null) {
            r8 = null;
        } else {
            ᲈᛸᛴᛷ r3 = r0.ᛶᛴᛵᲁ;
            r8 = ᛲᛸᛲ.ᲈᛵᲇᛶ(context.getApplicationContext().getResources().getConfiguration());
            if (r3.ᛶᛴᛵᲁ.isEmpty()) {
                r1 = ᲁᛶᛳᲀ.ᲈᛵᲇᛶ;
            } else {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int i5 = 0;
                while (i5 < r8.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.size() + r3.ᛶᛴᛵᲁ.size()) {
                    Locale locale = i5 < r3.ᛶᛴᛵᲁ.size() ? r3.ᛶᛴᛵᲁ.get(i5) : r8.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.get(i5 - r3.ᛶᛴᛵᲁ.size());
                    if (locale != null) {
                        linkedHashSet.add(locale);
                    }
                    i5++;
                }
                r1 = new ᲁᛶᛳᲀ(new ᲈᛸᛴᛷ(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
            }
            if (!r1.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.isEmpty()) {
                r8 = r1;
            }
        }
        if (!z2 && r8 != null) {
            r8 = ᛲᛸᛲ.ᲈᛵᲇᛶ(context.getResources().getConfiguration());
        }
        if (i4 != 1) {
            i = i4 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i = 16;
        }
        Configuration configuration = new Configuration();
        configuration.fontScale = 0.0f;
        configuration.uiMode = i | (configuration.uiMode & (-49));
        if (r8 != null) {
            ᛲᛸᛲ.ᛸᛲᛵᲁ(configuration, r8);
        }
        boolean z5 = this.ᲀᛷᛲᲈ;
        Object obj = this.ᛲᛴᲁᛷ;
        if (z5 || !(obj instanceof Activity)) {
            this.ᲀᛷᛲᲈ = true;
            i2 = this.ᛲᲁᛷᛶ;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i2 = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), 269221888);
                    if (activityInfo != null) {
                        this.ᛲᲁᛷᛶ = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                    this.ᛲᲁᛷᛶ = 0;
                }
                this.ᲀᛷᛲᲈ = true;
                i2 = this.ᛲᲁᛷᛶ;
            }
        }
        Configuration configuration2 = this.ᛷᲀᛸᛶ;
        if (configuration2 == null) {
            configuration2 = context.getResources().getConfiguration();
        }
        int i6 = configuration2.uiMode & 48;
        int i7 = configuration.uiMode & 48;
        ᲁᛶᛳᲀ r10 = ᛲᛸᛲ.ᲈᛵᲇᛶ(configuration2);
        ᲁᛶᛳᲀ r4 = r8 == null ? null : ᛲᛸᛲ.ᲈᛵᲇᛶ(configuration);
        int i8 = i6 != i7 ? 512 : 0;
        if (r4 != null && !r10.equals(r4)) {
            i8 |= 8196;
        }
        if (((~i2) & i8) != 0 && z && this.ᛶᛷᛷᛶ && ((ᛳᛶᲇᛵ || this.ᲀᛱᛶ) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z3 = false;
            } else {
                activity.recreate();
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i8 == 0) {
            z4 = z3;
        } else {
            boolean z6 = (i2 & i8) == i8;
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i7 | (resources.getConfiguration().uiMode & (-49));
            if (r4 != null) {
                ᛲᛸᛲ.ᛸᛲᛵᲁ(configuration3, r4);
            }
            resources.updateConfiguration(configuration3, null);
            int i9 = this.ᛷᲇᛲᛷ;
            if (i9 != 0) {
                context.setTheme(i9);
                context.getTheme().applyStyle(this.ᛷᲇᛲᛷ, true);
            }
            if (z6 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof ᛴᛶᛲᛲ) {
                    if (((ᛴᛶᛲᛲ) activity2).ᲇᛸᛵᛶ().ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(ᲀᲈᛳᛸ.ᲁᲈᲁᛶ)) {
                        activity2.onConfigurationChanged(configuration3);
                    }
                } else if (this.ᲀᛱᛶ && !this.ᛳᛱᲈᛳ) {
                    activity2.onConfigurationChanged(configuration3);
                }
            }
        }
        if (z4 && r4 != null) {
            ᛲᛸᛲ.ᲇᛲᛲᛳ(ᛲᛸᛲ.ᲈᛵᲇᛶ(context.getResources().getConfiguration()));
        }
        if (i3 == 0) {
            ᲈᛶᛱᛳ(context).ᛷᲈᛸᲀ();
        } else {
            ᛸᛴᛶᛱ r15 = this.ᛸᲁᲈᲀ;
            if (r15 != null) {
                r15.ᲇᛲᛲᛳ();
            }
        }
        ᛸᛴᛶᛱ r16 = this.ᲈᛴᛸᲀ;
        if (i3 == 3) {
            if (r16 == null) {
                r16 = new ᛸᛴᛶᛱ(this, context);
                this.ᲈᛴᛸᲀ = r16;
            }
            r16.ᛷᲈᛸᲀ();
        } else if (r16 != null) {
            r16.ᲇᛲᛲᛳ();
        }
        return z4;
    }

    @Override // yyds.ᛸᲈᛷ
    public final void ᛸᛳᛱᛷ(View view, ViewGroup.LayoutParams layoutParams) {
        ᛸᛳᛶᲁ();
        ViewGroup viewGroup = (ViewGroup) this.ᲀᲈᛳᲁ.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ(this.ᛵᛷᛶ.getCallback());
    }

    public final void ᛸᛳᛶᲁ() {
        ViewGroup viewGroup;
        if (this.ᲇᛵᲀᛷ) {
            return;
        }
        Context context = this.ᲇᲈᛱᛵ;
        int[] iArr = ᛵᛸᛸᛵ.ᲀᛵᛵᲁ;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            ᲇᛸᛵᛶ(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            ᲇᛸᛵᛶ(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            ᲇᛸᛵᛶ(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            ᲇᛸᛵᛶ(10);
        }
        this.ᲁᛳᛵᲀ = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        ᲁᛵᲀᛵ();
        this.ᛵᛷᛶ.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.ᛶᛵ) {
            viewGroup = this.ᲇᛱᲈᛵ ? (ViewGroup) layoutInflaterFrom.inflate(1712062486, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(1712062485, (ViewGroup) null);
        } else if (this.ᲁᛳᛵᲀ) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(1712062476, (ViewGroup) null);
            this.ᛶᛲᲈᲈ = false;
            this.ᛵᛱᛲᛴ = false;
        } else if (this.ᛵᛱᛲᛴ) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(1711538187, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new ᲁᲈᲈᲈ(context, typedValue.resourceId) : context).inflate(1712062487, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(1711866283);
            this.ᛸᛴᲈᛳ = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.ᛵᛷᛶ.getCallback());
            if (this.ᛶᛲᲈᲈ) {
                this.ᛸᛴᲈᛳ.ᲀᛵᛵᲁ(109);
            }
            if (this.ᲁᛱᲀᲈ) {
                this.ᛸᛴᲈᛳ.ᲀᛵᛵᲁ(2);
            }
            if (this.ᛷᲀᛴᛱ) {
                this.ᛸᛴᲈᛳ.ᲀᛵᛵᲁ(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.ᛵᛱᛲᛴ + ", windowActionBarOverlay: " + this.ᛶᛲᲈᲈ + ", android:windowIsFloating: " + this.ᲁᛳᛵᲀ + ", windowActionModeOverlay: " + this.ᲇᛱᲈᛵ + ", windowNoTitle: " + this.ᛶᛵ + " }");
        }
        ᛴᛶᛲᲁ r3 = new ᛴᛶᛲᲁ(this);
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(viewGroup, r3);
        if (this.ᛸᛴᲈᛳ == null) {
            this.ᛶᲈᛸ = (TextView) viewGroup.findViewById(1711867124);
        }
        Method method = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(1711865932);
        ViewGroup viewGroup2 = (ViewGroup) this.ᛵᛷᛶ.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.ᛵᛷᛶ.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new ᛴᛲᲁ(this));
        this.ᲀᲈᛳᲁ = viewGroup;
        Object obj = this.ᛲᛴᲁᛷ;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.ᛵᲇᛴᲇ;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.ᛸᛴᲈᛳ;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                ᲇᲀᛱᲇ r4 = this.ᲁᛵᲀᛵ;
                if (r4 != null) {
                    ᛸᲁᲀᛲ r5 = (ᛸᲁᲀᛲ) r4.ᲇᛸᛵᛶ;
                    if (!r5.ᛲᛲᛸᲈ) {
                        Toolbar toolbar = r5.ᛶᛴᛵᲁ;
                        r5.ᲁᲈᲁᛶ = title;
                        if ((r5.ᲈᛵᲇᛶ & 8) != 0) {
                            toolbar.setTitle(title);
                            if (r5.ᛲᛲᛸᲈ) {
                                ᛶᛷᛶᛵ.ᲇᛸᛵᛶ(toolbar.getRootView(), title);
                            }
                        }
                    }
                } else {
                    TextView textView = this.ᛶᲈᛸ;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.ᲀᲈᛳᲁ.findViewById(R.id.content);
        View decorView = this.ᛵᛷᛶ.getDecorView();
        contentFrameLayout2.ᲁᲈᛳᛸ.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.ᲇᛵᲀᛷ = true;
        ᛳᛳᛲᲈ r0 = ᛵᲇᛴᲇ(0);
        if (this.ᛳᛱᲈᛳ || r0.ᲁᲈᲁᛶ != null) {
            return;
        }
        ᲈᛴᛱᲇ(108);
    }

    public final void ᛸᛴᲈᛳ() {
        ᲇᲀᛱᲇ r0;
        ᛸᛳᛶᲁ();
        if (this.ᛵᛱᛲᛴ && (r0 = this.ᲁᛵᲀᛵ) == null) {
            Object obj = this.ᛲᛴᲁᛷ;
            if (obj instanceof Activity) {
                r0 = new ᲇᲀᛱᲇ((Activity) obj, this.ᛶᛲᲈᲈ);
                this.ᲁᛵᲀᛵ = r0;
            } else if (obj instanceof Dialog) {
                r0 = new ᲇᲀᛱᲇ((Dialog) obj);
                this.ᲁᛵᲀᛵ = r0;
            }
            if (r0 != null) {
                r0.ᛸᛲᛵᲁ(this.ᛲᛲᛱᲀ);
            }
        }
    }

    @Override // yyds.ᛸᲈᛷ
    public final void ᲀᛵᛵᲁ(CharSequence charSequence) {
        this.ᛵᲇᛴᲇ = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.ᛸᛴᲈᛳ;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        ᲇᲀᛱᲇ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null) {
            TextView textView = this.ᛶᲈᛸ;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        ᛸᲁᲀᛲ r2 = (ᛸᲁᲀᛲ) r0.ᲇᛸᛵᛶ;
        if (r2.ᛲᛲᛸᲈ) {
            return;
        }
        Toolbar toolbar = r2.ᛶᛴᛵᲁ;
        r2.ᲁᲈᲁᛶ = charSequence;
        if ((r2.ᲈᛵᲇᛶ & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (r2.ᛲᛲᛸᲈ) {
                ᛶᛷᛶᛵ.ᲇᛸᛵᛶ(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final void ᲁᛱᲇᛳ(ᛳᛱᛶᲈ r3) {
        ᛱᛳᲀᛳ r0;
        if (this.ᛴᛸᲁᛷ) {
            return;
        }
        this.ᛴᛸᲁᛷ = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.ᛸᛴᲈᛳ;
        actionBarOverlayLayout.ᛷᲈᛸᲀ();
        ActionMenuView actionMenuView = ((ᛸᲁᲀᛲ) actionBarOverlayLayout.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
        if (actionMenuView != null && (r0 = actionMenuView.ᲇᲈᛷᲈ) != null) {
            r0.ᛴᛱᛲᛵ();
            ᛱᛳᛷᛶ r1 = r0.ᲇᲈᛷᲈ;
            if (r1 != null && r1.ᲈᛵᲇᛶ()) {
                r1.ᛸᛳᛱᛷ.dismiss();
            }
        }
        Window.Callback callback = this.ᛵᛷᛶ.getCallback();
        if (callback != null && !this.ᛳᛱᲈᛳ) {
            callback.onPanelClosed(108, r3);
        }
        this.ᛴᛸᲁᛷ = false;
    }

    public final void ᲁᛵᛵᛶ() {
        if (this.ᲇᛵᲀᛷ) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void ᲁᛵᲀᛵ() {
        if (this.ᛵᛷᛶ == null) {
            Object obj = this.ᛲᛴᲁᛷ;
            if (obj instanceof Activity) {
                ᲁᲈᛳᛸ(((Activity) obj).getWindow());
            }
        }
        if (this.ᛵᛷᛶ != null) {
            return;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("We have not been given a Window");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    public final void ᲁᲈᛳᛸ(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.ᛵᛷᛶ != null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof ᛶᲈᲀᲁ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("AppCompat has already installed itself into the Window");
            return;
        }
        ᛶᲈᲀᲁ r0 = new ᛶᲈᲀᲁ(this, callback);
        this.ᛸᛳᛶᲁ = r0;
        window.setCallback(r0);
        Context context = this.ᲇᲈᛱᛵ;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, ᛸᛷᛶᛳ);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            ᛲᲈᛲᲇ r4 = ᛲᲈᛲᲇ.ᛶᛴᛵᲁ();
            synchronized (r4) {
                drawable = r4.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(context, resourceId, true);
            }
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.ᛵᛷᛶ = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.ᛵᛵᛴ) != null) {
            return;
        }
        Object obj = this.ᛲᛴᲁᛷ;
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.ᲈᛵᛷᛶ) != null) {
            ᛸᛶᛲᛴ.ᲇᛲᛲᛳ(onBackInvokedDispatcher, onBackInvokedCallback);
            this.ᲈᛵᛷᛶ = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.ᛵᛵᛴ = ᛸᛶᛲᛴ.ᛶᛴᛵᲁ(activity);
            } else {
                this.ᛵᛵᛴ = null;
            }
        } else {
            this.ᛵᛵᛴ = null;
        }
        ᲇᲀᛴᛸ();
    }

    @Override // yyds.ᛸᲈᛷ
    public final void ᲁᲈᲁᛶ(View view) {
        ᛸᛳᛶᲁ();
        ViewGroup viewGroup = (ViewGroup) this.ᲀᲈᛳᲁ.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ(this.ᛵᛷᛶ.getCallback());
    }

    @Override // yyds.ᛸᲈᛷ
    public final void ᲇᛲᛲᛳ() {
        String str;
        this.ᛶᛷᛷᛶ = true;
        ᛷᲈᛸᲀ(false, true);
        ᲁᛵᲀᛵ();
        Object obj = this.ᛲᛴᲁᛷ;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = ᛶᛱᛱᛸ.ᛲᛴᲁᛷ(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                ᲇᲀᛱᲇ r1 = this.ᲁᛵᲀᛵ;
                if (r1 == null) {
                    this.ᛲᛲᛱᲀ = true;
                } else {
                    r1.ᛸᛲᛵᲁ(true);
                }
            }
            synchronized (ᛸᲈᛷ.ᛶᛲᲁᲀ) {
                ᛸᲈᛷ.ᛸᛲᛵᲁ(this);
                ᛸᲈᛷ.ᲁᲈᛳᛸ.add(new WeakReference(this));
            }
        }
        this.ᛷᲀᛸᛶ = new Configuration(this.ᲇᲈᛱᛵ.getResources().getConfiguration());
        this.ᲀᛱᛶ = true;
    }

    @Override // yyds.ᛸᲈᛷ
    public final boolean ᲇᛸᛵᛶ(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.ᛶᛵ && i == 108) {
            return false;
        }
        if (this.ᛵᛱᛲᛴ && i == 1) {
            this.ᛵᛱᛲᛴ = false;
        }
        if (i == 1) {
            ᲁᛵᛵᛶ();
            this.ᛶᛵ = true;
            return true;
        }
        if (i == 2) {
            ᲁᛵᛵᛶ();
            this.ᲁᛱᲀᲈ = true;
            return true;
        }
        if (i == 5) {
            ᲁᛵᛵᛶ();
            this.ᛷᲀᛴᛱ = true;
            return true;
        }
        if (i == 10) {
            ᲁᛵᛵᛶ();
            this.ᲇᛱᲈᛵ = true;
            return true;
        }
        if (i == 108) {
            ᲁᛵᛵᛶ();
            this.ᛵᛱᛲᛴ = true;
            return true;
        }
        if (i != 109) {
            return this.ᛵᛷᛶ.requestFeature(i);
        }
        ᲁᛵᛵᛶ();
        this.ᛶᛲᲈᲈ = true;
        return true;
    }

    public final void ᲇᲀᛴᛸ() {
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.ᛵᛵᛴ != null && (ᛵᲇᛴᲇ(0).ᛶᛲᲁᲀ || this.ᲇᲈᛷᲈ != null)) {
                z = true;
            }
            OnBackInvokedCallback onBackInvokedCallback = this.ᲈᛵᛷᛶ;
            if (z) {
                if (onBackInvokedCallback == null) {
                    this.ᲈᛵᛷᛶ = ᛸᛶᛲᛴ.ᲈᛵᲇᛶ(this.ᛵᛵᛴ, this);
                }
            } else if (onBackInvokedCallback != null) {
                ᛸᛶᛲᛴ.ᲇᛲᛲᛳ(this.ᛵᛵᛴ, onBackInvokedCallback);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x010d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0117  */
    /* JADX WARN: Code duplicated, block: B:90:0x0125  */
    /* JADX WARN: Code duplicated, block: B:92:0x0129  */
    /* JADX WARN: Code duplicated, block: B:94:0x0131  */
    /* JADX WARN: Code duplicated, block: B:97:0x0138 A[RETURN] */
    public final boolean ᲇᲈᛱᛵ(KeyEvent keyEvent) {
        int keyCode;
        ᛳᛳᛲᲈ r0;
        ActionBarOverlayLayout actionBarOverlayLayout;
        Context context;
        boolean z;
        boolean z2;
        boolean z3;
        AudioManager audioManager;
        Toolbar toolbar;
        ActionMenuView actionMenuView;
        ᛱᛳᲀᛳ r6;
        ᛱᛳᲀᛳ r2;
        ᛱᛳᲀᛳ r7;
        ᛳᛳᛲᲈ r1;
        Object obj = this.ᛲᛴᲁᛷ;
        if (((obj instanceof ᛴᲀᛴᲀ) || (obj instanceof ᛶᲇᛳᲀ)) && this.ᛵᛷᛶ.getDecorView() != null) {
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        }
        if (keyEvent.getKeyCode() == 82) {
            ᛶᲈᲀᲁ r3 = this.ᛸᛳᛶᲁ;
            Window.Callback callback = this.ᛵᛷᛶ.getCallback();
            r3.getClass();
            try {
                r3.ᲁᲈᲁᛶ = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                r3.ᲁᲈᲁᛶ = false;
                if (!zDispatchKeyEvent) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyEvent.getAction() == 0) {
                        if (keyCode != 4) {
                            this.ᛸᛲᲁᲀ = (keyEvent.getFlags() & 128) != 0;
                            return false;
                        }
                        if (keyCode == 82) {
                            if (keyEvent.getRepeatCount() == 0) {
                                r1 = ᛵᲇᛴᲇ(0);
                                if (!r1.ᛶᛲᲁᲀ) {
                                    ᛲᲀᛳᛶ(r1, keyEvent);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (keyCode != 4) {
                        if (keyCode == 82) {
                            if (this.ᲇᲈᛷᲈ == null) {
                                r0 = ᛵᲇᛴᲇ(0);
                                actionBarOverlayLayout = this.ᛸᛴᲈᛳ;
                                context = this.ᲇᲈᛱᛵ;
                                if (actionBarOverlayLayout != null) {
                                    actionBarOverlayLayout.ᛷᲈᛸᲀ();
                                    toolbar = ((ᛸᲁᲀᛲ) actionBarOverlayLayout.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ;
                                    if (toolbar.getVisibility() == 0 || (actionMenuView = toolbar.ᛴᛱᛲᛵ) == null || !actionMenuView.ᛶᛱᛳᛸ || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                        z = r0.ᛶᛲᲁᲀ;
                                        if (!z || r0.ᲁᲈᛳᛸ) {
                                            ᛲᛴᲁᛷ(r0, true);
                                            z2 = z;
                                        } else {
                                            if (r0.ᛷᲈᛸᲀ) {
                                                if (r0.ᛲᛴᲁᛷ) {
                                                    r0.ᛷᲈᛸᲀ = false;
                                                    z3 = ᛲᲀᛳᛶ(r0, keyEvent);
                                                } else {
                                                    z3 = true;
                                                }
                                                if (z3) {
                                                    ᲇᲈᛷᲈ(r0, keyEvent);
                                                    z2 = true;
                                                }
                                            }
                                            z2 = false;
                                        }
                                    } else {
                                        ActionBarOverlayLayout actionBarOverlayLayout2 = this.ᛸᛴᲈᛳ;
                                        actionBarOverlayLayout2.ᛷᲈᛸᲀ();
                                        ActionMenuView actionMenuView2 = ((ᛸᲁᲀᛲ) actionBarOverlayLayout2.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
                                        if (actionMenuView2 == null || (r2 = actionMenuView2.ᲇᲈᛷᲈ) == null || !r2.ᛷᲈᛸᲀ()) {
                                            if (!this.ᛳᛱᲈᛳ && ᛲᲀᛳᛶ(r0, keyEvent)) {
                                                ActionBarOverlayLayout actionBarOverlayLayout3 = this.ᛸᛴᲈᛳ;
                                                actionBarOverlayLayout3.ᛷᲈᛸᲀ();
                                                ActionMenuView actionMenuView3 = ((ᛸᲁᲀᛲ) actionBarOverlayLayout3.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
                                                if (actionMenuView3 != null && (r6 = actionMenuView3.ᲇᲈᛷᲈ) != null && r6.ᲁᲈᛳᛸ()) {
                                                    z2 = true;
                                                }
                                            }
                                            z2 = false;
                                        } else {
                                            ActionBarOverlayLayout actionBarOverlayLayout4 = this.ᛸᛴᲈᛳ;
                                            actionBarOverlayLayout4.ᛷᲈᛸᲀ();
                                            ActionMenuView actionMenuView4 = ((ᛸᲁᲀᛲ) actionBarOverlayLayout4.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
                                            if (actionMenuView4 == null || (r7 = actionMenuView4.ᲇᲈᛷᲈ) == null || !r7.ᛴᛱᛲᛵ()) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    z = r0.ᛶᛲᲁᲀ;
                                    if (z) {
                                    }
                                    ᛲᛴᲁᛷ(r0, true);
                                    z2 = z;
                                }
                                if (z2) {
                                    audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (ᛶᛱᛳᛸ()) {
                        return false;
                    }
                }
            } catch (Throwable th) {
                r3.ᲁᲈᲁᛶ = false;
                throw th;
            }
        } else {
            keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    this.ᛸᛲᲁᲀ = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        r1 = ᛵᲇᛴᲇ(0);
                        if (!r1.ᛶᛲᲁᲀ) {
                            ᛲᲀᛳᛶ(r1, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.ᲇᲈᛷᲈ == null) {
                        r0 = ᛵᲇᛴᲇ(0);
                        actionBarOverlayLayout = this.ᛸᛴᲈᛳ;
                        context = this.ᲇᲈᛱᛵ;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.ᛷᲈᛸᲀ();
                            toolbar = ((ᛸᲁᲀᛲ) actionBarOverlayLayout.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ;
                            if (toolbar.getVisibility() == 0) {
                                z = r0.ᛶᛲᲁᲀ;
                                if (z) {
                                }
                                ᛲᛴᲁᛷ(r0, true);
                                z2 = z;
                            } else {
                                z = r0.ᛶᛲᲁᲀ;
                                if (z) {
                                }
                                ᛲᛴᲁᛷ(r0, true);
                                z2 = z;
                            }
                        } else {
                            z = r0.ᛶᛲᲁᲀ;
                            if (z) {
                            }
                            ᛲᛴᲁᛷ(r0, true);
                            z2 = z;
                        }
                        if (z2) {
                            audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                            if (audioManager != null) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                            Log.w("AppCompatDelegate", "Couldn't get audio manager");
                            return true;
                        }
                    }
                }
                return false;
            }
            if (ᛶᛱᛳᛸ()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x015d, code lost:
    
        if (r6.getCount() > 0) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ᲇᲈᛷᲈ(ᛳᛳᛲᲈ r18, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = r18.ᛶᛲᲁᲀ;
        int i2 = r18.ᛶᛴᛵᲁ;
        if (z || this.ᛳᛱᲈᛳ) {
            return;
        }
        Context context = this.ᲇᲈᛱᛵ;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.ᛵᛷᛶ.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, r18.ᲁᲈᲁᛶ)) {
            ᛲᛴᲁᛷ(r18, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !ᛲᲀᛳᛶ(r18, keyEvent)) {
            return;
        }
        ᲁᛷᛳᛳ r6 = r18.ᲇᛸᛵᛶ;
        if (r6 != null) {
            boolean z2 = r18.ᲁᛱᲇᛳ;
            if (!z2) {
                View view = r18.ᛲᛲᛸᲈ;
                i = (view == null || (layoutParams = view.getLayoutParams()) == null || layoutParams.width != -1) ? -2 : -1;
            } else if (z2 && r6.getChildCount() > 0) {
                r18.ᲇᛸᛵᛶ.removeAllViews();
            }
            r18.ᲁᲈᛳᛸ = false;
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams2.gravity = r18.ᲇᛲᛲᛳ;
            layoutParams2.windowAnimations = r18.ᛸᛲᛵᲁ;
            windowManager.addView(r18.ᲇᛸᛵᛶ, layoutParams2);
            r18.ᛶᛲᲁᲀ = true;
            if (i2 == 0) {
                ᲇᲀᛴᛸ();
                return;
            }
            return;
        }
        ᛸᛴᲈᛳ();
        ᲇᲀᛱᲇ r7 = this.ᲁᛵᲀᛵ;
        Context context2 = r7 != null ? r7.ᲈᛵᲇᛶ() : null;
        if (context2 != null) {
            context = context2;
        }
        TypedValue typedValue = new TypedValue();
        Resources.Theme themeNewTheme = context.getResources().newTheme();
        themeNewTheme.setTo(context.getTheme());
        themeNewTheme.resolveAttribute(1711538180, typedValue, true);
        int i3 = typedValue.resourceId;
        if (i3 != 0) {
            themeNewTheme.applyStyle(i3, true);
        }
        themeNewTheme.resolveAttribute(1711538743, typedValue, true);
        int i4 = typedValue.resourceId;
        if (i4 != 0) {
            themeNewTheme.applyStyle(i4, true);
        } else {
            themeNewTheme.applyStyle(1712259394, true);
        }
        ᲁᲈᲈᲈ r8 = new ᲁᲈᲈᲈ(context, 0);
        r8.getTheme().setTo(themeNewTheme);
        r18.ᲀᛵᛵᲁ = r8;
        TypedArray typedArrayObtainStyledAttributes = r8.obtainStyledAttributes(ᛵᛸᛸᛵ.ᲀᛵᛵᲁ);
        r18.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes.getResourceId(86, 0);
        r18.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        r18.ᲇᛸᛵᛶ = new ᲁᛷᛳᛳ(this, r18.ᲀᛵᛵᲁ);
        r18.ᲇᛲᛲᛳ = (byte) 81;
        View view2 = r18.ᛲᛲᛸᲈ;
        if (view2 == null) {
            if (r18.ᲁᲈᲁᛶ != null) {
                ᛴᛲᲁ r2 = this.ᛶᛱᛳᛸ;
                if (r2 == null) {
                    r2 = new ᛴᛲᲁ(this);
                    this.ᛶᛱᛳᛸ = r2;
                }
                if (r18.ᛸᛳᛱᛷ == null) {
                    ᲈᛸᛸᛸ r9 = new ᲈᛸᛸᛸ(r18.ᲀᛵᛵᲁ);
                    r18.ᛸᛳᛱᛷ = r9;
                    r9.ᲀᛵᛵᲁ = r2;
                    ᛳᛱᛶᲈ r3 = r18.ᲁᲈᲁᛶ;
                    r3.ᲈᛵᲇᛶ(r9, r3.ᛴᛱᛲᛵ);
                }
                ᲈᛸᛸᛸ r4 = r18.ᛸᛳᛱᛷ;
                ᲁᛷᛳᛳ r10 = r18.ᲇᛸᛵᛶ;
                if (r4.ᛸᛳᛱᛷ == null) {
                    r4.ᛸᛳᛱᛷ = (ExpandedMenuView) r4.ᛲᛲᛸᲈ.inflate(1712062477, (ViewGroup) r10, false);
                    ᛸᛷᲇᲈ r11 = r4.ᛷᲈᛸᲀ;
                    if (r11 == null) {
                        r11 = new ᛸᛷᲇᲈ(r4);
                        r4.ᛷᲈᛸᲀ = r11;
                    }
                    r4.ᛸᛳᛱᛷ.setAdapter((ListAdapter) r11);
                    r4.ᛸᛳᛱᛷ.setOnItemClickListener(r4);
                }
                ExpandedMenuView expandedMenuView = r4.ᛸᛳᛱᛷ;
                r18.ᛴᛱᛲᛵ = expandedMenuView;
                if (expandedMenuView != null) {
                }
            }
            r18.ᲁᛱᲇᛳ = true;
        }
        r18.ᛴᛱᛲᛵ = view2;
        if (r18.ᛴᛱᛲᛵ != null) {
            if (r18.ᛲᛲᛸᲈ == null) {
                ᲈᛸᛸᛸ r5 = r18.ᛸᛳᛱᛷ;
                ᛸᛷᲇᲈ r12 = r5.ᛷᲈᛸᲀ;
                if (r12 == null) {
                    r12 = new ᛸᛷᲇᲈ(r5);
                    r5.ᛷᲈᛸᲀ = r12;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = r18.ᛴᛱᛲᛵ.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            r18.ᲇᛸᛵᛶ.setBackgroundResource(r18.ᲈᛵᲇᛶ);
            ViewParent parent = r18.ᛴᛱᛲᛵ.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(r18.ᛴᛱᛲᛵ);
            }
            r18.ᲇᛸᛵᛶ.addView(r18.ᛴᛱᛲᛵ, layoutParams3);
            if (!r18.ᛴᛱᛲᛵ.hasFocus()) {
                r18.ᛴᛱᛲᛵ.requestFocus();
            }
            r18.ᲁᲈᛳᛸ = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = r18.ᲇᛲᛲᛳ;
            layoutParams4.windowAnimations = r18.ᛸᛲᛵᲁ;
            windowManager.addView(r18.ᲇᛸᛵᛶ, layoutParams4);
            r18.ᛶᛲᲁᲀ = true;
            if (i2 == 0) {
                ᲇᲀᛴᛸ();
                return;
            }
            return;
        }
        r18.ᲁᛱᲇᛳ = true;
    }

    public final void ᲈᛴᛱᲇ(int i) {
        this.ᛸᲀᲇᛲ |= 1 << i;
        if (this.ᛸᛲᛱᲀ) {
            return;
        }
        View decorView = this.ᛵᛷᛶ.getDecorView();
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        decorView.postOnAnimation(this.ᲇᛴᲈᲈ);
        this.ᛸᛲᛱᲀ = true;
    }

    public final ᛱᛸᛷᲁ ᲈᛶᛱᛳ(Context context) {
        ᛸᛴᛶᛱ r0 = this.ᛸᲁᲈᲀ;
        if (r0 == null) {
            ᲁᛴᛱᛵ r1 = ᲁᛴᛱᛵ.ᛸᛳᛱᛷ;
            if (r1 == null) {
                Context applicationContext = context.getApplicationContext();
                r1 = new ᲁᛴᛱᛵ(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                ᲁᛴᛱᛵ.ᛸᛳᛱᛷ = r1;
            }
            r0 = new ᛸᛴᛶᛱ(this, r1);
            this.ᛸᲁᲈᲀ = r0;
        }
        return r0;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

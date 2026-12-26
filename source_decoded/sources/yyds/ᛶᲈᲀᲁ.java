package yyds;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲈᲀᲁ implements Window.Callback {
    public boolean ᛲᛲᛸᲈ;
    public final Window.Callback ᛴᛱᛲᛵ;
    public boolean ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲇᛷᲀᛳ ᲀᛵᛵᲁ;
    public boolean ᲁᲈᲁᛶ;

    public ᛶᲈᲀᲁ(ᲇᛷᲀᛳ r1, Window.Callback callback) {
        this.ᲀᛵᛵᲁ = r1;
        if (callback != null) {
            this.ᛴᛱᛲᛵ = callback;
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Window callback may not be null");
            throw null;
        }
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.ᛴᛱᛲᛵ.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.ᲁᲈᲁᛶ;
        Window.Callback callback = this.ᛴᛱᛲᛵ;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.ᲀᛵᛵᲁ.ᲇᲈᛱᛵ(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        ᛳᛳᛲᲈ r0;
        boolean z;
        boolean zPerformShortcut;
        ᛳᛱᛶᲈ r2;
        if (!this.ᛴᛱᛲᛵ.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            ᲇᛷᲀᛳ r5 = this.ᲀᛵᛵᲁ;
            r5.ᛸᛴᲈᛳ();
            ᲇᲀᛱᲇ r3 = r5.ᲁᛵᲀᛵ;
            if (r3 == null) {
                r0 = r5.ᛶᛱᛸᛲ;
                if (r0 != null || !r5.ᛳᲈᲁᛲ(r0, keyEvent.getKeyCode(), keyEvent)) {
                    if (r5.ᛶᛱᛸᛲ == null) {
                        ᛳᛳᛲᲈ r1 = r5.ᛵᲇᛴᲇ(0);
                        r5.ᛲᲀᛳᛶ(r1, keyEvent);
                        z = r5.ᛳᲈᲁᛲ(r1, keyEvent.getKeyCode(), keyEvent);
                        r1.ᛷᲈᛸᲀ = false;
                        if (!z) {
                        }
                    }
                    return false;
                }
                ᛳᛳᛲᲈ r6 = r5.ᛶᛱᛸᛲ;
                if (r6 != null) {
                    r6.ᲁᲈᛳᛸ = true;
                    return true;
                }
            } else {
                ᛱᛱᲁᛱ r4 = r3.ᛸᛳᛱᛷ;
                if (r4 == null || (r2 = r4.ᛸᛳᛱᛷ) == null) {
                    zPerformShortcut = false;
                } else {
                    r2.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    zPerformShortcut = r2.performShortcut(keyCode, keyEvent, 0);
                }
                if (!zPerformShortcut) {
                    r0 = r5.ᛶᛱᛸᛲ;
                    if (r0 != null) {
                        if (r5.ᛶᛱᛸᛲ == null) {
                            ᛳᛳᛲᲈ r7 = r5.ᛵᲇᛴᲇ(0);
                            r5.ᛲᲀᛳᛶ(r7, keyEvent);
                            z = r5.ᛳᲈᲁᛲ(r7, keyEvent.getKeyCode(), keyEvent);
                            r7.ᛷᲈᛸᲀ = false;
                            if (!z) {
                            }
                        }
                        return false;
                    }
                    if (r5.ᛶᛱᛸᛲ == null) {
                        ᛳᛳᛲᲈ r8 = r5.ᛵᲇᛴᲇ(0);
                        r5.ᛲᲀᛳᛶ(r8, keyEvent);
                        z = r5.ᛳᲈᲁᛲ(r8, keyEvent.getKeyCode(), keyEvent);
                        r8.ᛷᲈᛸᲀ = false;
                        if (!z) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.ᛴᛱᛲᛵ.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.ᛴᛱᛲᛵ.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.ᛴᛱᛲᛵ.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.ᛴᛱᛲᛵ.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.ᛴᛱᛲᛵ.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.ᛴᛱᛲᛵ.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.ᛲᛲᛸᲈ) {
            this.ᛴᛱᛲᛵ.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof ᛳᛱᛶᲈ)) {
            return this.ᛴᛱᛲᛵ.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.ᛴᛱᛲᛵ.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.ᛴᛱᛲᛵ.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.ᛴᛱᛲᛵ.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        ᲈᛵᲇᛶ(i, menu);
        if (i == 108) {
            ᲇᛷᲀᛳ r1 = this.ᲀᛵᛵᲁ;
            r1.ᛸᛴᲈᛳ();
            ᲇᲀᛱᲇ r2 = r1.ᲁᛵᲀᛵ;
            if (r2 != null) {
                ArrayList arrayList = r2.ᛶᛲᲁᲀ;
                if (true != r2.ᲁᲈᛳᛸ) {
                    r2.ᲁᲈᛳᛸ = true;
                    if (arrayList.size() > 0) {
                        arrayList.get(0).getClass();
                        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.ᛸᛳᛱᛷ) {
            this.ᛴᛱᛲᛵ.onPanelClosed(i, menu);
            return;
        }
        ᲇᛲᛲᛳ(i, menu);
        ᲇᛷᲀᛳ r1 = this.ᲀᛵᛵᲁ;
        if (i != 108) {
            if (i == 0) {
                ᛳᛳᛲᲈ r2 = r1.ᛵᲇᛴᲇ(i);
                if (r2.ᛶᛲᲁᲀ) {
                    r1.ᛲᛴᲁᛷ(r2, false);
                    return;
                }
                return;
            }
            return;
        }
        r1.ᛸᛴᲈᛳ();
        ᲇᲀᛱᲇ r3 = r1.ᲁᛵᲀᛵ;
        if (r3 != null) {
            ArrayList arrayList = r3.ᛶᛲᲁᲀ;
            if (r3.ᲁᲈᛳᛸ) {
                r3.ᲁᲈᛳᛸ = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        ᛱᛱᛳᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        ᛳᛱᛶᲈ r0 = menu instanceof ᛳᛱᛶᲈ ? (ᛳᛱᛶᲈ) menu : null;
        if (i == 0 && r0 == null) {
            return false;
        }
        if (r0 != null) {
            r0.ᲇᲀᛴᛸ = true;
        }
        boolean zOnPreparePanel = this.ᛴᛱᛲᛵ.onPreparePanel(i, view, menu);
        if (r0 != null) {
            r0.ᲇᲀᛴᛸ = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        ᛳᛱᛶᲈ r0 = this.ᲀᛵᛵᲁ.ᛵᲇᛴᲇ(0).ᲁᲈᲁᛶ;
        if (r0 != null) {
            ᛸᛲᛵᲁ(list, r0, i);
        } else {
            ᛸᛲᛵᲁ(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return ᲇᛴᛶᛴ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.ᛴᛱᛲᛵ.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.ᛴᛱᛲᛵ.onWindowFocusChanged(z);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0187  */
    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        boolean z;
        ViewGroup viewGroup;
        ᲇᛷᲀᛳ r0 = this.ᲀᛵᛵᲁ;
        Context context = r0.ᲇᲈᛱᛵ;
        if (!r0.ᛱᛸᛷᛸ || i != 0) {
            return ᲇᛴᛶᛴ.ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ, callback, i);
        }
        ᛶᛴᛲᲀ r8 = new ᛶᛴᛲᲀ(context, callback);
        ᲇᛲᛳᲀ r9 = r0.ᲇᲈᛷᲈ;
        if (r9 != null) {
            r9.ᲈᛵᲇᛶ();
        }
        ᛸᛴᲇ r10 = new ᛸᛴᲇ(r0, r8);
        r0.ᛸᛴᲈᛳ();
        ᲇᲀᛱᲇ r11 = r0.ᲁᛵᲀᛵ;
        byte b = 1;
        if (r11 != null) {
            ᛱᛱᲁᛱ r5 = r11.ᛸᛳᛱᛷ;
            if (r5 != null) {
                r5.ᲈᛵᲇᛶ();
            }
            r11.ᲇᛲᛲᛳ.setHideOnContentScrollEnabled(false);
            r11.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ();
            ᛱᛱᲁᛱ r6 = new ᛱᛱᲁᛱ(r11, r11.ᛴᛱᛲᛵ.getContext(), r10);
            ᛳᛱᛶᲈ r7 = r6.ᛸᛳᛱᛷ;
            r7.ᲈᛴᛱᲇ();
            try {
                boolean z2 = ((ᛶᛴᛲᲀ) r6.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ).ᛸᛳᛶᲁ(r6, r7);
                r7.ᛸᛴᲈᛳ();
                if (z2) {
                    r11.ᛸᛳᛱᛷ = r6;
                    r6.ᛸᛳᛱᛷ();
                    r11.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(r6);
                    r11.ᛶᛴᛵᲁ(true);
                } else {
                    r6 = null;
                }
                r0.ᲇᲈᛷᲈ = r6;
            } catch (Throwable th) {
                r7.ᛸᛴᲈᛳ();
                throw th;
            }
        }
        if (r0.ᲇᲈᛷᲈ == null) {
            ᲀᲀᛴᛱ r12 = r0.ᲇᲀᛴᛸ;
            if (r12 != null) {
                r12.ᲈᛵᲇᛶ();
            }
            ᲇᛲᛳᲀ r13 = r0.ᲇᲈᛷᲈ;
            if (r13 != null) {
                r13.ᲈᛵᲇᛶ();
            }
            if (r0.ᛳᲈᲁᛲ == null) {
                if (r0.ᲁᛳᛵᲀ) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(1711538187, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        ᲁᲈᲈᲈ r14 = new ᲁᲈᲈᲈ(context, 0);
                        r14.getTheme().setTo(themeNewTheme);
                        context = r14;
                    }
                    r0.ᛳᲈᲁᛲ = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, 1711538202);
                    r0.ᛲᲀᛳᛶ = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    r0.ᛲᲀᛳᛶ.setContentView(r0.ᛳᲈᲁᛲ);
                    r0.ᛲᲀᛳᛶ.setWidth(-1);
                    context.getTheme().resolveAttribute(1711538181, typedValue, true);
                    r0.ᛳᲈᲁᛲ.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    r0.ᛲᲀᛳᛶ.setHeight(-2);
                    r0.ᲁᛵᛵᛶ = new ᲁᛵᛲᛳ(r0, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) r0.ᲀᲈᛳᲁ.findViewById(1711865945);
                    if (viewStubCompat != null) {
                        r0.ᛸᛴᲈᛳ();
                        ᲇᲀᛱᲇ r15 = r0.ᲁᛵᲀᛵ;
                        Context context2 = r15 != null ? r15.ᲈᛵᲇᛶ() : null;
                        if (context2 != null) {
                            context = context2;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        r0.ᛳᲈᲁᛲ = (ActionBarContextView) viewStubCompat.ᛶᛴᛵᲁ();
                    }
                }
            }
            if (r0.ᛳᲈᲁᛲ != null) {
                ᲀᲀᛴᛱ r16 = r0.ᲇᲀᛴᛸ;
                if (r16 != null) {
                    r16.ᲈᛵᲇᛶ();
                }
                r0.ᛳᲈᲁᛲ.ᲇᛸᛵᛶ();
                Context context3 = r0.ᛳᲈᲁᛲ.getContext();
                ActionBarContextView actionBarContextView = r0.ᛳᲈᲁᛲ;
                ᛱᛵᛱ r17 = new ᛱᛵᛱ();
                r17.ᲁᲈᲁᛶ = context3;
                r17.ᛸᛳᛱᛷ = actionBarContextView;
                r17.ᲀᛵᛵᲁ = r10;
                ᛳᛱᛶᲈ r1 = new ᛳᛱᛶᲈ(actionBarContextView.getContext());
                r1.ᛵᛷᛶ = true;
                r17.ᛶᛲᲁᲀ = r1;
                r1.ᲀᛵᛵᲁ = r17;
                if (((ᛶᛴᛲᲀ) r10.ᛲᛲᛸᲈ).ᛸᛳᛶᲁ(r17, r1)) {
                    r17.ᛸᛳᛱᛷ();
                    r0.ᛳᲈᲁᛲ.ᲇᛲᛲᛳ(r17);
                    r0.ᲇᲈᛷᲈ = r17;
                    if (!r0.ᲇᛵᲀᛷ || (viewGroup = r0.ᲀᲈᛳᲁ) == null) {
                        z = false;
                    } else {
                        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    ActionBarContextView actionBarContextView2 = r0.ᛳᲈᲁᛲ;
                    if (z) {
                        actionBarContextView2.setAlpha(0.0f);
                        ᲀᲀᛴᛱ r18 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ(r0.ᛳᲈᲁᛲ);
                        r18.ᛶᛴᛵᲁ(1.0f);
                        r0.ᲇᲀᛴᛸ = r18;
                        r18.ᛸᛲᛵᲁ(new ᛶᛷ(r0, b));
                    } else {
                        actionBarContextView2.setAlpha(1.0f);
                        r0.ᛳᲈᲁᛲ.setVisibility(0);
                        if (r0.ᛳᲈᲁᛲ.getParent() instanceof View) {
                            View view = (View) r0.ᛳᲈᲁᛲ.getParent();
                            WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                            view.requestApplyInsets();
                        }
                    }
                    if (r0.ᛲᲀᛳᛶ != null) {
                        r0.ᛵᛷᛶ.getDecorView().post(r0.ᲁᛵᛵᛶ);
                    }
                } else {
                    r0.ᲇᲈᛷᲈ = null;
                }
            }
            r0.ᲇᲀᛴᛸ();
            r0.ᲇᲈᛷᲈ = r0.ᲇᲈᛷᲈ;
        }
        r0.ᲇᲀᛴᛸ();
        ᲇᛲᛳᲀ r19 = r0.ᲇᲈᛷᲈ;
        if (r19 != null) {
            return r8.ᲁᛱᲇᛳ(r19);
        }
        return null;
    }

    public final void ᛶᛴᛵᲁ(Window.Callback callback) {
        try {
            this.ᛲᛲᛸᲈ = true;
            callback.onContentChanged();
        } finally {
            this.ᛲᛲᛸᲈ = false;
        }
    }

    public final void ᛸᛲᛵᲁ(List list, Menu menu, int i) {
        ᛱᲀᛴᛲ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, list, menu, i);
    }

    public final void ᲇᛲᛲᛳ(int i, Menu menu) {
        this.ᛴᛱᛲᛵ.onPanelClosed(i, menu);
    }

    public final boolean ᲈᛵᲇᛶ(int i, Menu menu) {
        return this.ᛴᛱᛲᛵ.onMenuOpened(i, menu);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.ᛴᛱᛲᛵ.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}

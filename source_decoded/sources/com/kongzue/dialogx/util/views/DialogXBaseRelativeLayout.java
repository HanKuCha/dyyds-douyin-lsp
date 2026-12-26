package com.kongzue.dialogx.util.views;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import yyds.ᛱᛲᛱᛴ;
import yyds.ᛱᛴᲀᲁ;
import yyds.ᛱᛷᲇᛸ;
import yyds.ᛱᲀᛲᛶ;
import yyds.ᛱᲇᲇᲈ;
import yyds.ᛳᲇᛶᛳ;
import yyds.ᛵᛵᛶᛷ;
import yyds.ᛵᛵᲁᲁ;
import yyds.ᛶᛷᛶᛵ;
import yyds.ᛶᲈᲈᛶ;
import yyds.ᛷᛲᛴᛵ;
import yyds.ᛷᲈᛵᛲ;
import yyds.ᛸᛴᲀᲈ;
import yyds.ᛸᛸᲈᲀ;
import yyds.ᛸᲈᛲᲀ;
import yyds.ᲀᛱᲀ;
import yyds.ᲀᛸᲈᛶ;
import yyds.ᲀᲇᲈᲇ;
import yyds.ᲁᛸᛳᲁ;
import yyds.ᲁᲁᛴᛸ;
import yyds.ᲇᛸᛲᛷ;
import yyds.ᲇᛸᛴᲇ;
import yyds.ᲈᛳᛷᛷ;
import yyds.ᲈᲀᲈᲁ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class DialogXBaseRelativeLayout extends RelativeLayout {
    public static final /* synthetic */ int ᲇᲈᛷᲈ = 0;
    public boolean ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public WeakReference ᛴᛱᛲᛵ;
    public float ᛵᛷᛶ;
    public Rect ᛵᲇᛴᲇ;
    public final int[] ᛶᛱᛳᛸ;
    public ᲁᲁᛴᛸ ᛶᛲᲁᲀ;
    public final Rect ᛷᲈᛸᲀ;
    public boolean ᛸᛳᛱᛷ;
    public float ᛸᛳᛶᲁ;
    public boolean ᛸᛴᲈᛳ;
    public boolean ᲀᛵᛵᲁ;
    public ᛷᲈᛵᛲ ᲁᛱᲇᛳ;
    public ᲀᛸᲈᛶ ᲁᛵᲀᛵ;
    public ᲈᛳᛷᛷ ᲁᲈᛳᛸ;
    public boolean ᲁᲈᲁᛶ;
    public boolean ᲇᲈᛱᛵ;
    public float ᲈᛴᛱᲇ;
    public WeakReference ᲈᛶᛱᛳ;

    public DialogXBaseRelativeLayout(Context context) {
        super(context);
        this.ᛲᛲᛸᲈ = true;
        this.ᲁᲈᲁᛶ = true;
        this.ᛸᛳᛱᛷ = true;
        this.ᛷᲈᛸᲀ = new Rect();
        this.ᛲᛴᲁᛷ = false;
        this.ᛵᲇᛴᲇ = new Rect();
        this.ᛸᛴᲈᛳ = true;
        this.ᛶᛱᛳᛸ = new int[4];
        ᲈᛵᲇᛶ(null);
    }

    private void setBackPressedDispatcher(boolean z) {
        if (!z) {
            ᲀᛸᲈᛶ r2 = this.ᲁᛵᲀᛵ;
            if (r2 != null) {
                Iterator it = r2.ᲈᛵᲇᛶ.iterator();
                while (it.hasNext()) {
                    ((ᛳᲇᛶᛳ) it.next()).cancel();
                }
                return;
            }
            return;
        }
        ᛱᲀᛲᛶ r3 = (ᛱᲀᛲᛶ) ᲇᛸᛴᲇ.ᛳᲁᲇ(ᲇᛸᛴᲇ.ᲀᛱᛶ(ᲇᛸᛴᲇ.ᛸᛲᲁᲀ(this, ᛵᛵᲁᲁ.ᲁᛱᲇᛳ), ᛵᛵᲁᲁ.ᛲᛴᲁᛷ));
        if (r3 != null) {
            ᲇᛸᛲᛷ r0 = r3.ᛶᛴᛵᲁ();
            ᲀᛸᲈᛶ r1 = new ᲀᛸᲈᛶ(this, r3);
            this.ᲁᛵᲀᛵ = r1;
            r0.ᛶᛴᛵᲁ(r3, r1);
        }
    }

    @Override // android.view.View
    public final boolean callOnClick() {
        if (isEnabled()) {
            return super.callOnClick();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        if (isAttachedToWindow() && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 4 && this.ᛸᛳᛱᛷ) {
            if (ᛶᛴᛵᲁ()) {
                return true;
            }
            ᛱᛴᲀᲁ parentDialog = getParentDialog();
            ᲁᲁᛴᛸ r2 = this.ᛶᛲᲁᲀ;
            if (r2 != null && parentDialog != null) {
                r2.ᛲᛲᛸᲈ();
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public ᛷᲈᛵᛲ getFitSystemBarUtils() {
        return this.ᲁᛱᲇᛳ;
    }

    public ᲈᲀᲈᲁ getOnSafeInsetsChangeListener() {
        return null;
    }

    public ᛱᛴᲀᲁ getParentDialog() {
        WeakReference weakReference = this.ᛴᛱᛲᛵ;
        if (weakReference == null) {
            return null;
        }
        return (ᛱᛴᲀᲁ) weakReference.get();
    }

    public int getRootPaddingBottom() {
        return this.ᛶᛱᛳᛸ[3];
    }

    public int getRootPaddingLeft() {
        return this.ᛶᛱᛳᛸ[0];
    }

    public int getRootPaddingRight() {
        return this.ᛶᛱᛳᛸ[2];
    }

    public int getRootPaddingTop() {
        return this.ᛶᛱᛳᛸ[1];
    }

    public float getSafeHeight() {
        int measuredHeight = getMeasuredHeight();
        Rect rect = this.ᛵᲇᛴᲇ;
        return (measuredHeight - rect.bottom) - rect.top;
    }

    public Rect getUnsafePlace() {
        return this.ᛵᲇᛴᲇ;
    }

    public int getUseAreaHeight() {
        return getHeight() - getRootPaddingBottom();
    }

    public int getUseAreaWidth() {
        return getWidth() - getRootPaddingRight();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setBackPressedDispatcher(true);
        if (isInEditMode() || getParentDialog() == null || getParentDialog().ᛵᛷᛶ() == null) {
            return;
        }
        ᲈᛳᛷᛷ r1 = this.ᲁᲈᛳᛸ;
        if (r1 != null) {
            r1.ᛳᲈᲁᛲ();
        }
        this.ᛸᛴᲈᛳ = (getResources().getConfiguration().uiMode & 48) == 16;
        if (this.ᲁᲈᲁᛶ) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.ᛸᛴᲈᛳ == ((configuration.uiMode & 48) == 16) || ᛱᲇᲇᲈ.ᛷᲈᛸᲀ != 3 || getParentDialog() == null) {
            return;
        }
        getParentDialog().ᲀᲈᛳᲁ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ᲈᛳᛷᛷ r0 = this.ᲁᲈᛳᛸ;
        if (r0 != null) {
            r0.ᲇᲈᛷᲈ();
        }
        ᛷᲈᛵᛲ r1 = this.ᲁᛱᲇᛳ;
        if (r1 != null) {
            View view = r1.ᲇᛲᛲᛳ();
            if (view != null && r1.ᛸᛳᛱᛷ != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(r1.ᛸᛳᛱᛷ);
            }
            r1.ᛸᛳᛱᛷ = null;
            r1.ᲇᛲᛲᛳ = null;
            r1.ᲈᛵᲇᛶ = null;
            r1.ᛸᛲᛵᲁ = null;
        }
        setBackPressedDispatcher(false);
        this.ᲁᛱᲇᛳ = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.ᲇᲈᛱᛵ = true;
            this.ᛵᛷᛶ = motionEvent.getX();
            this.ᛸᛳᛶᲁ = motionEvent.getY();
        } else if (action == 1 && this.ᲇᲈᛱᛵ && findFocus() != this && getParentDialog() != null) {
            float f = getParentDialog().ᲁᲈᲁᛶ(5.0f);
            if (Math.abs(motionEvent.getX() - this.ᛵᛷᛶ) <= f && Math.abs(motionEvent.getY() - this.ᛸᛳᛶᲁ) <= f) {
                callOnClick();
            }
        }
        getParentDialog();
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 2);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (isEnabled()) {
            return super.performClick();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        WeakReference weakReference;
        if (getParentDialog() != null) {
            getParentDialog();
        }
        if (i == 130 && (weakReference = this.ᲈᛶᛱᛳ) != null && weakReference.get() != null && this.ᲈᛶᛱᛳ.get() != this) {
            return ((View) this.ᲈᛶᛱᛳ.get()).requestFocus();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || viewFindFocus == this) {
            return super.requestFocus(i, rect);
        }
        viewFindFocus.requestFocus();
        return true;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        drawable.setAlpha((int) (this.ᲈᛴᛱᲇ * 255.0f));
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        setBackground(new ColorDrawable(i));
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 8 && getAlpha() == 0.0f) {
            setAlpha(0.01f);
        }
        super.setVisibility(i);
    }

    public final void ᛴᛱᛲᛵ(int i, int i2, int i3, int i4) {
        Objects.toString(getParentDialog());
        WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        getParentDialog();
        if ((getParentDialog() instanceof ᛱᛷᲇᛸ) || (findViewWithTag("DialogXSafetyArea") instanceof MaxRelativeLayout)) {
            View viewFindViewWithTag = findViewWithTag("DialogXSafetyArea");
            if (viewFindViewWithTag instanceof MaxRelativeLayout) {
                int dialogXSafetyMode = ((MaxRelativeLayout) viewFindViewWithTag).getDialogXSafetyMode();
                boolean z = (dialogXSafetyMode & 1) != 0;
                boolean z2 = (dialogXSafetyMode & 2) != 0;
                boolean z3 = (dialogXSafetyMode & 4) != 0;
                boolean z4 = (dialogXSafetyMode & 8) != 0;
                viewFindViewWithTag.toString();
                viewFindViewWithTag.setPadding(z2 ? i : 0, z ? i2 : 0, z4 ? i3 : 0, z3 ? i4 : 0);
                if (z) {
                    i2 = 0;
                }
                if (z2) {
                    i = 0;
                }
                if (z4) {
                    i3 = 0;
                }
                if (z3) {
                }
            } else {
                ViewGroup viewGroup = (ViewGroup) findViewById(1711866006);
                ((ᛱᛷᲇᛸ) getParentDialog()).getClass();
                if (viewGroup != null) {
                    viewGroup.setPadding(0, 0, 0, i4);
                }
            }
            i4 = 0;
        }
        if (this.ᛲᛲᛸᲈ) {
            setPadding(i, i2, i3, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (ᲇᛲᛲᛳ() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        if (ᲇᛲᛲᛳ() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ᛶᛴᛵᲁ() {
        View viewFindFocus;
        View rootView;
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout;
        InputMethodManager inputMethodManager;
        getParentDialog();
        if (getRootWindowInsets() == null) {
            if (!this.ᲀᛵᛵᲁ) {
            }
            viewFindFocus = findFocus();
            viewFindFocus = viewFindFocus != null ? rootView.findFocus() : rootView.findFocus();
            if (viewFindFocus == null) {
                dialogXBaseRelativeLayout = this;
            } else {
                dialogXBaseRelativeLayout = viewFindFocus;
            }
            inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(dialogXBaseRelativeLayout.getWindowToken(), 2);
            }
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            if (this.ᲁᲈᲁᛶ) {
                requestFocus();
            }
            this.ᲀᛵᛵᲁ = false;
            return true;
        }
        ᛱᛲᛱᛴ r0 = ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(null, getRootWindowInsets()).ᛶᛴᛵᲁ;
        boolean z = r0.ᛵᛷᛶ(8) && r0.ᲁᲈᲁᛶ(8).ᛸᛲᛵᲁ > 0;
        this.ᲀᛵᛵᲁ = z;
        if (!z) {
        }
        viewFindFocus = findFocus();
        if ((viewFindFocus != null || viewFindFocus == this) && (rootView = getRootView()) != null) {
        }
        if (viewFindFocus == null) {
            dialogXBaseRelativeLayout = this;
        } else {
            dialogXBaseRelativeLayout = viewFindFocus;
        }
        inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(dialogXBaseRelativeLayout.getWindowToken(), 2);
        }
        if (viewFindFocus != null && viewFindFocus != this) {
            viewFindFocus.clearFocus();
        }
        if (this.ᲁᲈᲁᛶ) {
            requestFocus();
        }
        this.ᲀᛵᛵᲁ = false;
        return true;
    }

    public final void ᛸᛲᛵᲁ(float f) {
        this.ᲈᛴᛱᲇ = f;
        if (getBackground() != null) {
            getBackground().mutate().setAlpha((int) (f * 255.0f));
        }
    }

    public final boolean ᲇᛲᛲᛳ() {
        View rootView = getRootView();
        if (rootView == null) {
            return false;
        }
        Rect rect = this.ᛷᲈᛸᲀ;
        rootView.getWindowVisibleDisplayFrame(rect);
        int height = rootView.getHeight();
        return height > 0 && height - rect.height() > Math.max((int) (((float) height) * 0.15f), (int) (getResources().getDisplayMetrics().density * 80.0f));
    }

    public final void ᲇᛸᛵᛶ(ᛱᛴᲀᲁ r4) {
        this.ᛴᛱᛲᛵ = new WeakReference(r4);
        if (r4 != null && r4.ᛸᛴᲈᛳ != 1) {
            setFitsSystemWindows(true);
        }
        if (this.ᛵᲇᛴᲇ != null) {
            Objects.toString(getParentDialog());
            Rect rect = this.ᛵᲇᛴᲇ;
            ᛴᛱᛲᛵ(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    public final void ᲈᛵᲇᛶ(AttributeSet attributeSet) {
        setForceDarkAllowed(false);
        if (this.ᛲᛴᲁᛷ) {
            return;
        }
        byte b = 1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, ᛸᛸᲈᲀ.ᛶᛴᛵᲁ);
            this.ᲁᲈᲁᛶ = typedArrayObtainStyledAttributes.getBoolean(1, true);
            this.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes.getBoolean(0, true);
            this.ᛸᛳᛱᛷ = typedArrayObtainStyledAttributes.getBoolean(2, true);
            typedArrayObtainStyledAttributes.recycle();
            this.ᛲᛴᲁᛷ = true;
        }
        if (this.ᲁᲈᲁᛶ) {
            setFocusable(true);
            setFocusableInTouchMode(true);
        }
        ᛸᛲᛵᲁ(0.0f);
        if (getParentDialog() != null && getParentDialog().ᛸᛴᲈᛳ != 1) {
            setFitsSystemWindows(true);
        }
        setClipChildren(false);
        setClipToPadding(false);
        setDefaultFocusHighlightEnabled(false);
        ᛷᛲᛴᛵ r7 = new ᛷᛲᛴᛵ((Object) this, (byte) 10);
        ᛷᲈᛵᛲ r2 = new ᛷᲈᛵᛲ();
        r2.ᛶᛴᛵᲁ = false;
        r2.ᲈᛵᲇᛶ = this;
        r2.ᲇᛲᛲᛳ = r7;
        r2.ᛸᛲᛵᲁ = getParentDialog();
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = r2.ᲈᛵᲇᛶ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        int paddingStart = dialogXBaseRelativeLayout.getPaddingStart();
        int paddingTop = r2.ᲈᛵᲇᛶ.getPaddingTop();
        int paddingEnd = r2.ᲈᛵᲇᛶ.getPaddingEnd();
        int paddingBottom = r2.ᲈᛵᲇᛶ.getPaddingBottom();
        ᛶᲈᲈᛶ r8 = new ᛶᲈᲈᛶ();
        r8.ᛶᛴᛵᲁ = paddingStart;
        r8.ᲈᛵᲇᛶ = paddingTop;
        r8.ᲇᛲᛲᛳ = paddingEnd;
        r8.ᛸᛲᛵᲁ = paddingBottom;
        ᛸᲈᛲᲀ.ᲈᛵᲇᛶ(r2.ᲈᛵᲇᛶ, new ᲀᛱᲀ(r2, r8, (byte) 3));
        ᛸᛴᲀᲈ.ᲁᲈᛳᛸ(r2.ᲈᛵᲇᛶ, new ᛵᛵᛶᛷ(r2, r8));
        boolean zIsAttachedToWindow = r2.ᲈᛵᲇᛶ.isAttachedToWindow();
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout2 = r2.ᲈᛵᲇᛶ;
        if (zIsAttachedToWindow) {
            dialogXBaseRelativeLayout2.requestApplyInsets();
        } else {
            dialogXBaseRelativeLayout2.addOnAttachStateChangeListener(new ᲁᛸᛳᲁ(r2, r8, b));
        }
        this.ᲁᛱᲇᛳ = r2;
    }

    public DialogXBaseRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ᛲᛲᛸᲈ = true;
        this.ᲁᲈᲁᛶ = true;
        this.ᛸᛳᛱᛷ = true;
        this.ᛷᲈᛸᲀ = new Rect();
        this.ᛲᛴᲁᛷ = false;
        this.ᛵᲇᛴᲇ = new Rect();
        this.ᛸᛴᲈᛳ = true;
        this.ᛶᛱᛳᛸ = new int[4];
        ᲈᛵᲇᛶ(attributeSet);
    }
}

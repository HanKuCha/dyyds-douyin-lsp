package yyds;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲀᛱᲇ implements ᛲᲈᛷᛳ {
    public final View ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public ActionBarContextView ᛴᛱᛲᛵ;
    public boolean ᛵᛷᛶ;
    public boolean ᛵᲇᛴᲇ;
    public final ᲁᲀᛵᲀ ᛶᛱᛳᛸ;
    public final ArrayList ᛶᛲᲁᲀ;
    public Context ᛶᛴᛵᲁ;
    public ᛸᛴᲇ ᛷᲈᛸᲀ;
    public ActionBarContainer ᛸᛲᛵᲁ;
    public ᛱᛱᲁᛱ ᛸᛳᛱᛷ;
    public boolean ᛸᛳᛶᲁ;
    public final ᛱᛷᛸᛸ ᛸᛴᲈᛳ;
    public ᛱᛱᲁᛱ ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public ᛴᲀᛱᛵ ᲁᛵᲀᛵ;
    public boolean ᲁᲈᛳᛸ;
    public boolean ᲁᲈᲁᛶ;
    public ActionBarOverlayLayout ᲇᛲᛲᛳ;
    public ᛴᛵᲇᛶ ᲇᛸᛵᛶ;
    public boolean ᲇᲈᛱᛵ;
    public final ᛱᛷᛸᛸ ᲈᛴᛱᲇ;
    public Context ᲈᛵᲇᛶ;
    public boolean ᲈᛶᛱᛳ;
    public static final AccelerateInterpolator ᲇᲈᛷᲈ = new AccelerateInterpolator();
    public static final DecelerateInterpolator ᛳᲈᲁᛲ = new DecelerateInterpolator();

    /* JADX WARN: Multi-variable type inference failed */
    public ᲇᲀᛱᲇ(Activity activity, boolean z) {
        this.ᛶᛲᲁᲀ = new ArrayList();
        this.ᲁᛱᲇᛳ = 0;
        this.ᛲᛴᲁᛷ = true;
        this.ᛸᛳᛶᲁ = true;
        this.ᛸᛴᲈᛳ = new ᛱᛷᛸᛸ(this, (byte) 0);
        this.ᲈᛴᛱᲇ = new ᛱᛷᛸᛸ(this, (byte) 1);
        this.ᛶᛱᛳᛸ = new ᲁᲀᛵᲀ(this, 0 == true ? 1 : 0);
        View decorView = activity.getWindow().getDecorView();
        ᲇᛲᛲᛳ(decorView);
        if (z) {
            return;
        }
        this.ᛲᛲᛸᲈ = decorView.findViewById(R.id.content);
    }

    public final void ᛶᛴᛵᲁ(boolean z) {
        ᲀᲀᛴᛱ r11;
        ᲀᲀᛴᛱ r10;
        boolean z2 = this.ᛵᛷᛶ;
        if (z) {
            if (!z2) {
                this.ᛵᛷᛶ = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.ᲇᛲᛲᛳ;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                ᲇᛸᛵᛶ(false);
            }
        } else if (z2) {
            this.ᛵᛷᛶ = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.ᲇᛲᛲᛳ;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            ᲇᛸᛵᛶ(false);
        }
        ActionBarContainer actionBarContainer = this.ᛸᛲᛵᲁ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        boolean zIsLaidOut = actionBarContainer.isLaidOut();
        ᛴᛵᲇᛶ r2 = this.ᲇᛸᛵᛶ;
        if (!zIsLaidOut) {
            if (z) {
                ((ᛸᲁᲀᛲ) r2).ᛶᛴᛵᲁ.setVisibility(4);
                this.ᛴᛱᛲᛵ.setVisibility(0);
                return;
            } else {
                ((ᛸᲁᲀᛲ) r2).ᛶᛴᛵᲁ.setVisibility(0);
                this.ᛴᛱᛲᛵ.setVisibility(8);
                return;
            }
        }
        if (z) {
            ᛸᲁᲀᛲ r3 = (ᛸᲁᲀᛲ) r2;
            r11 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ(r3.ᛶᛴᛵᲁ);
            r11.ᛶᛴᛵᲁ(0.0f);
            r11.ᲇᛲᛲᛳ(100L);
            r11.ᛸᛲᛵᲁ(new ᲇᛸᛴᲀ(r3, 4));
            r10 = this.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ(0, 200L);
        } else {
            ᛸᲁᲀᛲ r4 = (ᛸᲁᲀᛲ) r2;
            ᲀᲀᛴᛱ r12 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ(r4.ᛶᛴᛵᲁ);
            r12.ᛶᛴᛵᲁ(1.0f);
            r12.ᲇᛲᛲᛳ(200L);
            r12.ᛸᛲᛵᲁ(new ᲇᛸᛴᲀ(r4, 0));
            r11 = this.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ(8, 100L);
            r10 = r12;
        }
        ᛴᲀᛱᛵ r0 = new ᛴᲀᛱᛵ();
        ArrayList arrayList = r0.ᛶᛴᛵᲁ;
        arrayList.add(r11);
        View view = (View) r11.ᛶᛴᛵᲁ.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) r10.ᛶᛴᛵᲁ.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(r10);
        r0.ᲈᛵᲇᛶ();
    }

    public final void ᛸᛲᛵᲁ(boolean z) {
        if (this.ᲁᲈᲁᛶ) {
            return;
        }
        int i = z ? 4 : 0;
        ᛸᲁᲀᛲ r1 = (ᛸᲁᲀᛲ) this.ᲇᛸᛵᛶ;
        int i2 = r1.ᲈᛵᲇᛶ;
        this.ᲁᲈᲁᛶ = true;
        r1.ᛶᛴᛵᲁ((i & 4) | (i2 & (-5)));
    }

    public final void ᲇᛲᛲᛳ(View view) {
        ᛴᛵᲇᛶ wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(1711866283);
        this.ᲇᛲᛲᛳ = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(1711865931);
        if (callbackFindViewById instanceof ᛴᛵᲇᛶ) {
            wrapper = (ᛴᛵᲇᛶ) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.ᲇᛸᛵᛶ = wrapper;
        this.ᛴᛱᛲᛵ = (ActionBarContextView) view.findViewById(1711865939);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(1711865933);
        this.ᛸᛲᛵᲁ = actionBarContainer;
        ᛴᛵᲇᛶ r0 = this.ᲇᛸᛵᛶ;
        if (r0 == null || this.ᛴᛱᛲᛵ == null || actionBarContainer == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲇᲀᛱᲇ.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((ᛸᲁᲀᛲ) r0).ᛶᛴᛵᲁ.getContext();
        this.ᛶᛴᛵᲁ = context;
        if ((((ᛸᲁᲀᛲ) this.ᲇᛸᛵᛶ).ᲈᛵᲇᛶ & 4) != 0) {
            this.ᲁᲈᲁᛶ = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.ᲇᛸᛵᛶ.getClass();
        if (context.getResources().getBoolean(1711603712)) {
            this.ᛸᛲᛵᲁ.setTabContainer(null);
            ((ᛸᲁᲀᛲ) this.ᲇᛸᛵᛶ).getClass();
        } else {
            ((ᛸᲁᲀᛲ) this.ᲇᛸᛵᛶ).getClass();
            this.ᛸᛲᛵᲁ.setTabContainer(null);
        }
        this.ᲇᛸᛵᛶ.getClass();
        ((ᛸᲁᲀᛲ) this.ᲇᛸᛵᛶ).ᛶᛴᛵᲁ.setCollapsible(false);
        this.ᲇᛲᛲᛳ.setHasNonEmbeddedTabs(false);
        TypedArray typedArrayObtainStyledAttributes = this.ᛶᛴᛵᲁ.obtainStyledAttributes(null, ᛵᛸᛸᛵ.ᛶᛴᛵᲁ, 1711538183, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.ᲇᛲᛲᛳ;
            if (!actionBarOverlayLayout2.ᛶᛲᲁᲀ) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.ᛵᲇᛴᲇ = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.ᛸᛲᛵᲁ;
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void ᲇᛸᛵᛶ(boolean z) {
        boolean z2 = this.ᛵᛷᛶ || !this.ᲇᲈᛱᛵ;
        boolean z3 = this.ᛸᛳᛶᲁ;
        ᲁᲀᛵᲀ r8 = this.ᛶᛱᛳᛸ;
        View view = this.ᛲᛲᛸᲈ;
        if (!z2) {
            if (z3) {
                this.ᛸᛳᛶᲁ = false;
                ᛴᲀᛱᛵ r0 = this.ᲁᛵᲀᛵ;
                if (r0 != null) {
                    r0.ᛶᛴᛵᲁ();
                }
                int i = this.ᲁᛱᲇᛳ;
                ᛱᛷᛸᛸ r1 = this.ᛸᛴᲈᛳ;
                if (i != 0 || (!this.ᲈᛶᛱᛳ && !z)) {
                    r1.ᛶᛴᛵᲁ();
                    return;
                }
                this.ᛸᛲᛵᲁ.setAlpha(1.0f);
                this.ᛸᛲᛵᲁ.setTransitioning(true);
                ᛴᲀᛱᛵ r2 = new ᛴᲀᛱᛵ();
                float f = -this.ᛸᛲᛵᲁ.getHeight();
                if (z) {
                    int[] iArr = {0, 0};
                    this.ᛸᛲᛵᲁ.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                ᲀᲀᛴᛱ r12 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ);
                r12.ᲇᛸᛵᛶ(f);
                View view2 = (View) r12.ᛶᛴᛵᲁ.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(r8 != null ? new ᲇᛶᛲ(r8, view2) : null);
                }
                boolean z4 = r2.ᲇᛸᛵᛶ;
                ArrayList arrayList = r2.ᛶᛴᛵᲁ;
                if (!z4) {
                    arrayList.add(r12);
                }
                if (this.ᛲᛴᲁᛷ && view != null) {
                    ᲀᲀᛴᛱ r13 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ(view);
                    r13.ᲇᛸᛵᛶ(f);
                    if (!r2.ᲇᛸᛵᛶ) {
                        arrayList.add(r13);
                    }
                }
                boolean z5 = r2.ᲇᛸᛵᛶ;
                if (!z5) {
                    r2.ᲇᛲᛲᛳ = ᲇᲈᛷᲈ;
                }
                if (!z5) {
                    r2.ᲈᛵᲇᛶ = 250L;
                }
                if (!z5) {
                    r2.ᛸᛲᛵᲁ = r1;
                }
                this.ᲁᛵᲀᛵ = r2;
                r2.ᲈᛵᲇᛶ();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.ᛸᛳᛶᲁ = true;
        ᛴᲀᛱᛵ r3 = this.ᲁᛵᲀᛵ;
        if (r3 != null) {
            r3.ᛶᛴᛵᲁ();
        }
        this.ᛸᛲᛵᲁ.setVisibility(0);
        int i2 = this.ᲁᛱᲇᛳ;
        ᛱᛷᛸᛸ r4 = this.ᲈᛴᛱᲇ;
        if (i2 == 0 && (this.ᲈᛶᛱᛳ || z)) {
            this.ᛸᛲᛵᲁ.setTranslationY(0.0f);
            float f2 = -this.ᛸᛲᛵᲁ.getHeight();
            if (z) {
                int[] iArr2 = {0, 0};
                this.ᛸᛲᛵᲁ.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.ᛸᛲᛵᲁ.setTranslationY(f2);
            ᛴᲀᛱᛵ r14 = new ᛴᲀᛱᛵ();
            ᲀᲀᛴᛱ r5 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ);
            r5.ᲇᛸᛵᛶ(0.0f);
            View view3 = (View) r5.ᛶᛴᛵᲁ.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(r8 != null ? new ᲇᛶᛲ(r8, view3) : null);
            }
            boolean z6 = r14.ᲇᛸᛵᛶ;
            ArrayList arrayList2 = r14.ᛶᛴᛵᲁ;
            if (!z6) {
                arrayList2.add(r5);
            }
            if (this.ᛲᛴᲁᛷ && view != null) {
                view.setTranslationY(f2);
                ᲀᲀᛴᛱ r6 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ(view);
                r6.ᲇᛸᛵᛶ(0.0f);
                if (!r14.ᲇᛸᛵᛶ) {
                    arrayList2.add(r6);
                }
            }
            boolean z7 = r14.ᲇᛸᛵᛶ;
            if (!z7) {
                r14.ᲇᛲᛲᛳ = ᛳᲈᲁᛲ;
            }
            if (!z7) {
                r14.ᲈᛵᲇᛶ = 250L;
            }
            if (!z7) {
                r14.ᛸᛲᛵᲁ = r4;
            }
            this.ᲁᛵᲀᛵ = r14;
            r14.ᲈᛵᲇᛶ();
        } else {
            this.ᛸᛲᛵᲁ.setAlpha(1.0f);
            this.ᛸᛲᛵᲁ.setTranslationY(0.0f);
            if (this.ᛲᛴᲁᛷ && view != null) {
                view.setTranslationY(0.0f);
            }
            r4.ᛶᛴᛵᲁ();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.ᲇᛲᛲᛳ;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    public final Context ᲈᛵᲇᛶ() {
        if (this.ᲈᛵᲇᛶ == null) {
            TypedValue typedValue = new TypedValue();
            this.ᛶᛴᛵᲁ.getTheme().resolveAttribute(1711538188, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.ᲈᛵᲇᛶ = new ContextThemeWrapper(this.ᛶᛴᛵᲁ, i);
            } else {
                this.ᲈᛵᲇᛶ = this.ᛶᛴᛵᲁ;
            }
        }
        return this.ᲈᛵᲇᛶ;
    }

    public ᲇᲀᛱᲇ(Dialog dialog) {
        this.ᛶᛲᲁᲀ = new ArrayList();
        this.ᲁᛱᲇᛳ = 0;
        this.ᛲᛴᲁᛷ = true;
        this.ᛸᛳᛶᲁ = true;
        this.ᛸᛴᲈᛳ = new ᛱᛷᛸᛸ(this, (byte) 0);
        this.ᲈᛴᛱᲇ = new ᛱᛷᛸᛸ(this, (byte) 1);
        this.ᛶᛱᛳᛸ = new ᲁᲀᛵᲀ(this, false);
        ᲇᛲᛲᛳ(dialog.getWindow().getDecorView());
    }
}

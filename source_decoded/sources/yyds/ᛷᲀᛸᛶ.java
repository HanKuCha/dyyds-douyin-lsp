package yyds;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᲀᛸᛶ extends ViewGroup {
    public IBinder ᛲᛲᛸᲈ;
    public WeakReference ᛴᛱᛲᛵ;
    public boolean ᛶᛲᲁᲀ;
    public ᛷᛲᲁᛶ ᛷᲈᛸᲀ;
    public ᛸᲈᛸᲀ ᛸᛳᛱᛷ;
    public ᛵᲀᛴᲁ ᲀᛵᛵᲁ;
    public boolean ᲁᛱᲇᛳ;
    public boolean ᲁᲈᛳᛸ;
    public ᛸᛴᲈᲀ ᲁᲈᲁᛶ;

    public ᛷᲀᛸᛶ(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        ᛸᲈᛱᛸ r0 = new ᛸᲈᛱᛸ(this, (byte) 1);
        addOnAttachStateChangeListener(r0);
        ᲈᲈᲀᲁ r3 = new ᲈᲈᲀᲁ(this);
        ᛵᛳᲁᲈ.ᛶᛲᲁᲀ(this).ᛶᛴᛵᲁ.add(r3);
        this.ᛷᲈᛸᲀ = new ᛱᛸᛴᛴ(this, r0, r3);
    }

    public static /* synthetic */ void getComposeViewContext$ui$annotations() {
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final void setParentContext(ᛸᲈᛸᲀ r2) {
        if (this.ᛸᛳᛱᛷ != r2) {
            this.ᛸᛳᛱᛷ = r2;
            if (r2 != null) {
                this.ᛴᛱᛲᛵ = null;
            }
            ᛸᛴᲈᲀ r3 = this.ᲁᲈᲁᛶ;
            if (r3 != null) {
                r3.ᛶᛴᛵᲁ();
                this.ᲁᲈᲁᛶ = null;
                if (isAttachedToWindow()) {
                    ᛲᛲᛸᲈ();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.ᛲᛲᛸᲈ != iBinder) {
            this.ᛲᛲᛸᲈ = iBinder;
            this.ᛴᛱᛲᛵ = null;
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        ᛸᛲᛵᲁ();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        ᛸᛲᛵᲁ();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final int getAutoClearFocusBehavior-4UtRPd4() {
        Object tag = getTag(1711865991);
        ᲇᛸᛲᛴ r1 = tag instanceof ᲇᛸᛲᛴ ? (ᲇᛸᛲᛴ) tag : null;
        if (r1 != null) {
            return r1.ᛶᛴᛵᲁ;
        }
        return 1;
    }

    public final ᛵᲀᛴᲁ getComposeViewContext$ui() {
        return this.ᲀᛵᛵᲁ;
    }

    public final boolean getHasComposition() {
        return this.ᲁᲈᲁᛶ != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.ᲁᲈᛳᛸ;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.ᲁᛱᲇᛳ || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ᛴᲀᛶᛷ r0 = ᛱᛷᲇᛱ.ᛶᛴᛵᲁ;
        Object parent = ᛴᛵᲈᛷ.ᲁᲈᲁᛶ(this);
        View view = this;
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
            view = view2;
            parent = view2.getParent();
        }
        if (view.getParent() == null) {
            getHandler().postAtFrontOfQueue(new ᲀᛱᛶ(this, (byte) 0));
        } else {
            ᲈᛵᲇᛶ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ᲁᲈᲁᛶ(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ᛲᛲᛸᲈ();
        ᛸᛳᛱᛷ(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    public final void setAutoClearFocusBehavior-17tfJxM(int i) {
        setTag(1711865991, new ᲇᛸᛲᛴ(i));
    }

    public final void setComposeViewContext$ui(ᛵᲀᛴᲁ r4) {
        if (this.ᲀᛵᛵᲁ != r4) {
            if (r4 == null) {
                ᛴᛱᛲᛵ();
            } else if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                ᲈᛲᛵᛷ r0 = childAt instanceof ᲈᛲᛵᛷ ? (ᲈᛲᛵᛷ) childAt : null;
                if (r0 != null) {
                    if (r0.getCoroutineContext() != r4.ᲈᛵᲇᛶ.ᛸᛳᛱᛷ()) {
                        ᛴᛱᛲᛵ();
                    }
                    r0.setComposeViewContext(r4);
                }
            }
            this.ᲀᛵᛵᲁ = r4;
        }
    }

    public final void setParentCompositionContext(ᛸᲈᛸᲀ r1) {
        setParentContext(r1);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.ᲁᲈᛳᛸ = z;
        View childAt = getChildAt(0);
        if (childAt != null) {
            ((ᲈᛲᛵᛷ) childAt).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.ᲁᛱᲇᛳ = true;
    }

    public final void setViewCompositionStrategy(ᛶᛵᛵᛶ r2) {
        ᛷᛲᲁᛶ r0 = this.ᛷᲈᛸᲀ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ();
        }
        this.ᛷᲈᛸᲀ = r2.ᲇᛲᛲᛳ(this);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void ᛲᛲᛸᲈ() {
        if (this.ᲁᲈᲁᛶ == null) {
            byte b = 0;
            try {
                this.ᛶᛲᲁᲀ = true;
                Trace.beginSection("Compose:initializeView");
                try {
                    ᛵᲀᛴᲁ r2 = this.ᲀᛵᛵᲁ;
                    if (r2 == null) {
                        r2 = ᲀᛵᛵᲁ();
                    }
                    this.ᲁᲈᲁᛶ = ᲁᲇᲁᛶ.ᛶᛴᛵᲁ(this, r2, new ᲁᛷᛷᛴ(1003123809, true, new ᛳᛱᲈᛳ(this, b)));
                    Trace.endSection();
                    this.ᛶᛲᲁᲀ = false;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                this.ᛶᛲᲁᲀ = false;
                throw th2;
            }
        }
    }

    public final void ᛴᛱᛲᛵ() {
        View childAt = getChildAt(0);
        ᲈᛲᛵᛷ r1 = childAt instanceof ᲈᛲᛵᛷ ? (ᲈᛲᛵᛷ) childAt : null;
        if (r1 != null && r1.ᛵᛸᲈᲀ) {
            r1.getComposeViewContext().ᲈᛵᲇᛶ();
            r1.ᛵᛸᲈᲀ = false;
        }
        ᛸᛴᲈᲀ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ();
        }
        this.ᲁᲈᲁᛶ = null;
        requestLayout();
    }

    public abstract void ᛶᛴᛵᲁ(ᛶᲁᲀᲁ r1, int i);

    public final ᛸᲈᛸᲀ ᛷᲈᛸᲀ() {
        ᛴᛸᛸᛱ r3;
        ᲁᲇᛷᛱ r4;
        ᛵᛸᛶᲁ r6;
        ᛸᲈᛸᲀ r0 = this.ᛸᛳᛱᛷ;
        if (r0 == null) {
            r0 = ᛱᛷᲇᛱ.ᛶᛴᛵᲁ(this);
            if (r0 == null) {
                Object parent = getParent();
                while (r0 == null && (parent instanceof View)) {
                    View view = (View) parent;
                    r0 = ᛱᛷᲇᛱ.ᛶᛴᛵᲁ(view);
                    parent = ᛴᛵᲈᛷ.ᲁᲈᲁᛶ(view);
                }
            }
            boolean z = false;
            if (r0 != null) {
                ᛸᲈᛸᲀ r2 = (!(r0 instanceof ᛴᛸᛸᛱ) || ((ᛵᛱᲀᛱ) ((ᛴᛸᛸᛱ) r0).ᛵᲇᛴᲇ.getValue()).compareTo(ᛵᛱᲀᛱ.ᛲᛲᛸᲈ) > 0) ? r0 : null;
                if (r2 != null) {
                    this.ᛴᛱᛲᛵ = new WeakReference(r2);
                }
            } else {
                r0 = null;
            }
            if (r0 == null) {
                WeakReference weakReference = this.ᛴᛱᛲᛵ;
                if (weakReference == null || (r0 = (ᛸᲈᛸᲀ) weakReference.get()) == null || ((r0 instanceof ᛴᛸᛸᛱ) && ((ᛵᛱᲀᛱ) ((ᛴᛸᛸᛱ) r0).ᛵᲇᛴᲇ.getValue()).compareTo(ᛵᛱᲀᛱ.ᛲᛲᛸᲈ) <= 0)) {
                    r0 = null;
                }
                if (r0 == null) {
                    if (!isAttachedToWindow()) {
                        ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                    }
                    View view2 = this;
                    Object parent2 = ᛴᛵᲈᛷ.ᲁᲈᲁᛶ(this);
                    while (parent2 instanceof View) {
                        View view3 = (View) parent2;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        parent2 = view3.getParent();
                    }
                    ᛸᲈᛸᲀ r1 = ᛱᛷᲇᛱ.ᛶᛴᛵᲁ(view2);
                    if (r1 == null) {
                        ((ᲁᛷᛷᛲ) ᛱᲁᲈᛱ.ᛶᛴᛵᲁ.get()).getClass();
                        ᲁᲇᛷᛱ r5 = ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
                        ᛷᲀᛲᛶ r7 = ᲁᛶᛸ.ᛵᛷᛶ;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            r4 = (ᲁᲇᛷᛱ) ᲁᛶᛸ.ᛵᛷᛶ.getValue();
                        } else {
                            r4 = (ᲁᲇᛷᛱ) ᲁᛶᛸ.ᛸᛳᛶᲁ.get();
                            if (r4 == null) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("no AndroidUiDispatcher for this thread");
                                return null;
                            }
                        }
                        ᲁᲇᛷᛱ r8 = r4.ᲇᲀᛴᛸ(r5);
                        ᛵᛸᛶᲁ r9 = (ᛵᛸᛶᲁ) r8.ᛳᲈᲁᛲ(ᛶᲀᲇᛶ.ᛲᲀᛳᛶ);
                        if (r9 != null) {
                            r6 = new ᛵᛸᛶᲁ(r9);
                            ᲀᲇᲈ r10 = (ᲀᲇᲈ) r6.ᲁᲈᲁᛶ;
                            synchronized (r10.ᲇᛲᛲᛳ) {
                                r10.ᛶᛴᛵᲁ = false;
                            }
                        } else {
                            r6 = null;
                        }
                        ᛶᲀᛳᛲ r11 = new ᛶᲀᛳᛲ();
                        ᛶᛱᲁᛲ r12 = (ᛶᛱᲁᛲ) r8.ᛳᲈᲁᛲ(ᛴᛳᛳᛵ.ᲁᛱᲇᛳ);
                        if (r12 == null) {
                            r12 = new ᛶᛱᲁᛲ(view2.getContext().getApplicationContext());
                            r11.ᛴᛱᛲᛵ = r12;
                        }
                        if (r6 != null) {
                            r5 = r6;
                        }
                        ᲁᲇᛷᛱ r13 = r8.ᲇᲀᛴᛸ(r5).ᲇᲀᛴᛸ(r12);
                        r3 = new ᛴᛸᛸᛱ(r13);
                        synchronized (r3.ᲇᛲᛲᛳ) {
                            r3.ᲈᛶᛱᛳ = true;
                        }
                        ᛲᲁᲇᛱ r14 = ᲀᛷᛷᛱ.ᛶᛴᛵᲁ(r13);
                        ᛴᛶᛲᛲ r15 = ᛳᲁᛲᲁ.ᛶᛲᲁᲀ(view2);
                        ᲀᲇᛷᛶ r16 = r15 != null ? r15.ᲇᛸᛵᛶ() : null;
                        if (r16 == null) {
                            ᛶᛵᲈᛵ.ᲇᛲᛲᛳ("ViewTreeLifecycleOwner not found from " + view2);
                            throw new ᲀᛸᛳᲀ();
                        }
                        view2.addOnAttachStateChangeListener(new ᲁᛸᛳᲁ(view2, (Object) r3, (byte) 4));
                        r16.ᛶᛴᛵᲁ(new ᛶᛳᛴ(r14, r6, r3, r11));
                        view2.setTag(1711865965, r3);
                        ᲀᛸᛵᲁ r17 = ᲀᛸᛵᲁ.ᛴᛱᛲᛵ;
                        Handler handler = view2.getHandler();
                        int i = ᲈᛵᛲᛷ.ᛶᛴᛵᲁ;
                        view2.addOnAttachStateChangeListener(new ᛴᛸᛳᛸ(ᛸᲁᲇᛱ.ᛵᛷᛶ(2, new ᛶᛴᛴᲇ(handler, "windowRecomposer cleanup", false).ᲀᛵᛵᲁ, r17, new ᛵᛱᛲᛴ(r3, view2, z ? 1 : 0, (byte) 19)), (byte) 5));
                    } else {
                        if (!(r1 instanceof ᛴᛸᛸᛱ)) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("root viewTreeParentCompositionContext is not a Recomposer");
                            return null;
                        }
                        r3 = (ᛴᛸᛸᛱ) r1;
                    }
                    ᛴᛸᛸᛱ r18 = ((ᛵᛱᲀᛱ) r3.ᛵᲇᛴᲇ.getValue()).compareTo(ᛵᛱᲀᛱ.ᛲᛲᛸᲈ) > 0 ? r3 : null;
                    if (r18 != null) {
                        this.ᛴᛱᛲᛵ = new WeakReference(r18);
                    }
                    return r3;
                }
            }
        }
        return r0;
    }

    public final void ᛸᛲᛵᲁ() {
        if (this.ᛶᛲᲁᲀ) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public void ᛸᛳᛱᛷ(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    public final ᛵᲀᛴᲁ ᲀᛵᛵᲁ() {
        ᛵᲀᛴᲁ composeViewContext;
        ᛷᛵᲇᲁ r8;
        if (getChildCount() != 0) {
            View childAt = getChildAt(0);
            ᲈᛲᛵᛷ r0 = childAt instanceof ᲈᛲᛵᛷ ? (ᲈᛲᛵᛷ) childAt : null;
            if (r0 != null) {
                composeViewContext = r0.getComposeViewContext();
            } else {
                composeViewContext = null;
            }
        } else {
            composeViewContext = null;
        }
        View view = ᲈᛳᛷᛷ.ᛲᛴᲁᛷ(this);
        ᛵᲀᛴᲁ r2 = ᲈᛳᛷᛷ.ᲁᛵᲀᛵ(view);
        if (r2 != null) {
            return ᲁᲈᛳᛸ(view, r2);
        }
        ᛸᲈᛸᲀ r5 = ᛷᲈᛸᲀ();
        ᛴᛶᛲᛲ r9 = ᛳᲁᛲᲁ.ᛶᛲᲁᲀ(view);
        if (r9 == null) {
            r9 = composeViewContext != null ? composeViewContext.ᲇᛲᛲᛳ : null;
            if (r9 == null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return null;
            }
        }
        ᛴᛶᛲᛲ r6 = r9;
        ᲇᲇᲈᲀ r10 = ᲈᛳᛷᛷ.ᛸᛳᛶᲁ(view);
        if (r10 == null) {
            r10 = composeViewContext != null ? composeViewContext.ᛸᛲᛵᲁ : null;
            if (r10 == null) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return null;
            }
        }
        ᲇᲇᲈᲀ r7 = r10;
        ᛷᛵᲇᲁ r11 = ᛳᛴᛱᛸ.ᛸᛳᛱᛷ(view);
        if (r11 == null) {
            r8 = composeViewContext != null ? composeViewContext.ᲇᛸᛵᛶ : null;
        } else {
            r8 = r11;
        }
        ᛵᲀᛴᲁ r3 = new ᛵᲀᛴᲁ(ᲈᛳᛷᛷ.ᲁᛵᲀᛵ(ᲈᛳᛷᛷ.ᛲᛴᲁᛷ(view)), view, r5, r6, r7, r8);
        view.setTag(1711865964, new WeakReference(r3));
        return r3;
    }

    public final ᛵᲀᛴᲁ ᲁᲈᛳᛸ(View view, ᛵᲀᛴᲁ r10) {
        ᛸᲈᛸᲀ r3 = ᛷᲈᛸᲀ();
        ᛴᛶᛲᛲ r0 = ᛳᲁᛲᲁ.ᛶᛲᲁᲀ(view);
        ᛷᛵᲇᲁ r6 = ᛳᛴᛱᛸ.ᛸᛳᛱᛷ(view);
        ᲇᲇᲈᲀ r1 = ᲈᛳᛷᛷ.ᛸᛳᛶᲁ(view);
        ᛸᲈᛸᲀ r2 = r10.ᲈᛵᲇᛶ;
        ᲇᲇᲈᲀ r4 = r10.ᛸᛲᛵᲁ;
        ᛴᛶᛲᛲ r5 = r10.ᲇᛲᛲᛳ;
        if (r3 == r2 && r0 == r5 && r6 == r10.ᲇᛸᛵᛶ && r1 == r4) {
            return r10;
        }
        if (r3.ᛸᛳᛱᛷ() != r10.ᲈᛵᲇᛶ.ᛸᛳᛱᛷ()) {
            ᛴᛱᛲᛵ();
        }
        if (r0 == null) {
            r0 = r5;
        }
        ᛵᲀᛴᲁ r7 = new ᛵᲀᛴᲁ(r10, view, r3, r0, r1 == null ? r4 : r1, r6);
        view.setTag(1711865964, new WeakReference(r7));
        return r7;
    }

    public void ᲁᲈᲁᛶ(int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public final void ᲇᛸᛵᛶ() {
        ᛵᲀᛴᲁ r0;
        if (this.ᛸᛳᛱᛷ != null || isAttachedToWindow() || ((r0 = this.ᲀᛵᛵᲁ) != null && r0.ᛶᛴᛵᲁ.isAttachedToWindow())) {
            ᛲᛲᛸᲈ();
        } else {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
        }
    }

    public final void ᲈᛵᲇᛶ() {
        if (isAttachedToWindow()) {
            setPreviousAttachedWindowToken(getWindowToken());
            if (this.ᲀᛵᛵᲁ == null) {
                ᲈᛲᛵᛷ r1 = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof ᲈᛲᛵᛷ) {
                        r1 = (ᲈᛲᛵᛷ) childAt;
                    }
                }
                if (r1 != null) {
                    r1.setComposeViewContext(ᲁᲈᛳᛸ(ᲈᛳᛷᛷ.ᛲᛴᲁᛷ(this), r1.getComposeViewContext()));
                }
            }
            if (getShouldCreateCompositionOnAttachedToWindow()) {
                ᛲᛲᛸᲈ();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        ᛸᛲᛵᲁ();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        ᛸᛲᛵᲁ();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ᛸᛲᛵᲁ();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        ᛸᛲᛵᲁ();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        ᛸᛲᛵᲁ();
        super.addView(view, i, layoutParams);
    }
}

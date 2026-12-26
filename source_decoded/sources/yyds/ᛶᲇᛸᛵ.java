package yyds;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛶᲇᛸᛵ extends ViewGroup implements ᛶᲈᛳᛱ {
    public static final Class[] ᛴᛴᛷᛸ;
    public static boolean ᛴᲀᛵᲈ;
    public static final ᛱᲁᛲᲇ ᛵᛸᲈᲀ;
    public static final ᛵᛸᛶᛴ ᛶᛴᛵᛷ;
    public static final int[] ᲇᛸᛶᲈ = {R.attr.nestedScrollingEnabled};
    public static boolean ᲈᛳᲇᛸ;
    public boolean ᛱᛸᛷᛸ;
    public final boolean ᛱᛸᛷᲁ;
    public final ᲈᛱᲁᛵ ᛱᲀᛲᲀ;
    public final ᛷᲇᛷᛵ ᛲᛲᛱᲀ;
    public final ᲁᛵᲁᛶ ᛲᛲᛸᲈ;
    public final Rect ᛲᛴᲁᛷ;
    public boolean ᛲᛵᛱᛲ;
    public final int[] ᛲᛶᲀᲀ;
    public ᲀᛴᛵᛳ ᛲᛸᛱᛷ;
    public int ᛲᲀᛳᛶ;
    public int ᛲᲁᛷᛶ;
    public final ᲁᛱᛱᛲ ᛲᲈᛳᲀ;
    public int ᛳᛱᲈᛳ;
    public final ᲇᛱᲀᲇ ᛳᛵᲀᛶ;
    public final ᲁᛱᛱᛲ ᛳᛶᲇᛵ;
    public int ᛳᛷᲀᛵ;
    public EdgeEffect ᛳᲁᲇ;
    public boolean ᛳᲈᲁᛲ;
    public final float ᛴᛱᛲᛵ;
    public EdgeEffect ᛴᛸᲁᛷ;
    public int ᛵᛱᛲᛴ;
    public final ᲀᲇᛲᲁ ᛵᛳᛲᛴ;
    public ᛳᲀᛳᛲ ᛵᛵᛴ;
    public final RectF ᛵᛷᛶ;
    public ArrayList ᛵᛸᛵᛴ;
    public final ArrayList ᛵᲇᛴᲇ;
    public final ArrayList ᛵᲈᛲᛴ;
    public boolean ᛶᛱᛳᛸ;
    public ᛸᛲᛸᲈ ᛶᛱᛸᛲ;
    public boolean ᛶᛱᲇᛶ;
    public boolean ᛶᛲᲁᲀ;
    public int ᛶᛲᲈᲈ;
    public EdgeEffect ᛶᛵ;
    public ᛴᛱᛱᛳ ᛶᛵᛵᛷ;
    public int ᛶᛷᛷᛶ;
    public final AccessibilityManager ᛶᲈᛸ;
    public final int[] ᛷᛵᲈᛱ;
    public boolean ᛷᲀᛴᛱ;
    public int ᛷᲀᛸᛶ;
    public int ᛷᲇᛲᛷ;
    public final ᛷᛴᛸ ᛷᲈᛸᲀ;
    public final float ᛸᛲᛱᲀ;
    public int ᛸᛲᲁᲀ;
    public ᛳᲀᛸᛲ ᛸᛳᛱᛷ;
    public ᛱᛶᛴᛷ ᛸᛳᛶᲁ;
    public final ArrayList ᛸᛴᲈᛳ;
    public boolean ᛸᛷᛶᛳ;
    public boolean ᛸᛸᛶᲈ;
    public final float ᛸᲀᲇᛲ;
    public final int ᛸᲁᲈᲀ;
    public VelocityTracker ᲀᛱᛶ;
    public final ᛲᲁᛴᲁ ᲀᛵᛵᲁ;
    public ᛸᲀᲁᛴ ᲀᛷᛲᲈ;
    public boolean ᲀᲈᛳᲁ;
    public boolean ᲁᛱᲀᲈ;
    public final ᛸᛵᲈᛵ ᲁᛱᲇᛳ;
    public EdgeEffect ᲁᛳᛵᲀ;
    public boolean ᲁᛵᛵᛶ;
    public ᛵᛷᲇᛶ ᲁᛵᲀᛵ;
    public final ᲇᛱᛳᛶ ᲁᲈᛳᛸ;
    public final ᛴᲁᛲᛱ ᲁᲈᲁᛶ;
    public ᲇᛸᛲᲇ ᲇᛱᲈᛵ;
    public int ᲇᛳᛸᛱ;
    public boolean ᲇᛴᲈᲈ;
    public int ᲇᛵᲀᛷ;
    public boolean ᲇᲀᛴᛸ;
    public ᛳᲀᛸᛸ ᲇᲀᛵᛴ;
    public final Rect ᲇᲈᛱᛵ;
    public boolean ᲇᲈᛷᲈ;
    public final ᛸᛵᲈᛵ ᲈᛲᛵᛶ;
    public ᲇᲁᛶᛴ ᲈᛴᛱᲇ;
    public final int ᲈᛴᛸᲀ;
    public ArrayList ᲈᛵᛷᛶ;
    public final ArrayList ᲈᛶᛱᛳ;
    public int ᲈᛷᛵᛱ;
    public final int[] ᲈᛸᲇᛴ;
    public final int[] ᲈᲇᛱᲀ;

    static {
        Class cls = Integer.TYPE;
        ᛴᛴᛷᛸ = new Class[]{Context.class, AttributeSet.class, cls, cls};
        ᛵᛸᲈᲀ = new ᛱᲁᛲᲇ((byte) 2);
        ᛶᛴᛵᛷ = new ᛵᛸᛶᛴ();
    }

    public ᛶᲇᛸᛵ(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, 1711538789);
        this.ᛲᛲᛸᲈ = new ᲁᛵᲁᛶ(this);
        this.ᲁᲈᲁᛶ = new ᛴᲁᛲᛱ(this);
        this.ᲁᲈᛳᛸ = new ᲇᛱᛳᛶ((byte) 27);
        this.ᲁᛱᲇᛳ = new ᛸᛵᲈᛵ(this, (byte) 0);
        this.ᛲᛴᲁᛷ = new Rect();
        this.ᲇᲈᛱᛵ = new Rect();
        this.ᛵᛷᛶ = new RectF();
        this.ᲈᛶᛱᛳ = new ArrayList();
        this.ᛵᲇᛴᲇ = new ArrayList();
        this.ᛸᛴᲈᛳ = new ArrayList();
        this.ᛲᲀᛳᛶ = 0;
        this.ᲁᛱᲀᲈ = false;
        this.ᛷᲀᛴᛱ = false;
        this.ᛵᛱᛲᛴ = 0;
        this.ᛶᛲᲈᲈ = 0;
        this.ᲇᛱᲈᛵ = ᛶᛴᛵᛷ;
        ᛸᲇᲀᛲ r0 = new ᛸᲇᲀᛲ();
        r0.ᛶᛴᛵᲁ = null;
        r0.ᲈᛵᲇᛶ = new ArrayList();
        r0.ᲇᛲᛲᛳ = (byte) 120;
        r0.ᛸᛲᛵᲁ = (byte) 120;
        r0.ᲇᛸᛵᛶ = (short) 250;
        r0.ᛴᛱᛲᛵ = (short) 250;
        r0.ᛲᛲᛸᲈ = true;
        r0.ᲁᲈᲁᛶ = new ArrayList();
        r0.ᛸᛳᛱᛷ = new ArrayList();
        r0.ᲀᛵᛵᲁ = new ArrayList();
        r0.ᛷᲈᛸᲀ = new ArrayList();
        r0.ᲁᲈᛳᛸ = new ArrayList();
        r0.ᛶᛲᲁᲀ = new ArrayList();
        r0.ᲁᛱᲇᛳ = new ArrayList();
        r0.ᛲᛴᲁᛷ = new ArrayList();
        r0.ᲇᲈᛱᛵ = new ArrayList();
        r0.ᛵᛷᛶ = new ArrayList();
        r0.ᛸᛳᛶᲁ = new ArrayList();
        this.ᛶᛱᛸᛲ = r0;
        this.ᛸᛲᲁᲀ = 0;
        this.ᛶᛷᛷᛶ = -1;
        this.ᛸᛲᛱᲀ = Float.MIN_VALUE;
        this.ᛸᲀᲇᛲ = Float.MIN_VALUE;
        this.ᲇᛴᲈᲈ = true;
        this.ᛲᛲᛱᲀ = new ᛷᲇᛷᛵ(this);
        this.ᛳᛵᲀᛶ = new ᲇᛱᲀᲇ();
        ᲈᛱᲁᛵ r3 = new ᲈᛱᲁᛵ();
        r3.ᛶᛴᛵᲁ = -1;
        r3.ᲈᛵᲇᛶ = 0;
        r3.ᲇᛲᛲᛳ = 0;
        r3.ᛸᛲᛵᲁ = (byte) 1;
        r3.ᲇᛸᛵᛶ = 0;
        r3.ᛴᛱᛲᛵ = false;
        r3.ᛲᛲᛸᲈ = false;
        r3.ᲁᲈᲁᛶ = false;
        r3.ᛸᛳᛱᛷ = false;
        r3.ᲀᛵᛵᲁ = false;
        r3.ᛷᲈᛸᲀ = false;
        this.ᛱᲀᛲᲀ = r3;
        this.ᛶᛱᲇᛶ = false;
        this.ᛸᛷᛶᛳ = false;
        ᲁᛱᛱᛲ r4 = new ᲁᛱᛱᛲ(this);
        this.ᛳᛶᲇᛵ = r4;
        this.ᛸᛸᛶᲈ = false;
        this.ᛲᛶᲀᲀ = new int[2];
        this.ᛷᛵᲈᛱ = new int[2];
        this.ᲈᲇᛱᲀ = new int[2];
        this.ᲈᛸᲇᛴ = new int[2];
        this.ᛵᲈᛲᛴ = new ArrayList();
        this.ᲈᛲᛵᛶ = new ᛸᛵᲈᛵ(this, (byte) 1);
        this.ᛳᛷᲀᛵ = 0;
        this.ᲈᛷᛵᛱ = 0;
        this.ᛲᲈᛳᲀ = new ᲁᛱᛱᛲ(this);
        this.ᛵᛳᛲᛴ = new ᲀᲇᛲᲁ(getContext(), new ᛳᛷᛳᛸ(this));
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.ᛲᲁᛷᛶ = viewConfiguration.getScaledTouchSlop();
        this.ᛸᛲᛱᲀ = viewConfiguration.getScaledHorizontalScrollFactor();
        this.ᛸᲀᲇᛲ = viewConfiguration.getScaledVerticalScrollFactor();
        this.ᛸᲁᲈᲀ = viewConfiguration.getScaledMinimumFlingVelocity();
        this.ᲈᛴᛸᲀ = viewConfiguration.getScaledMaximumFlingVelocity();
        this.ᛴᛱᛲᛵ = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.ᛶᛱᛸᛲ.ᛶᛴᛵᲁ = r4;
        ᛳᛷᛳᛸ r5 = new ᛳᛷᛳᛸ(this);
        ᛲᲁᛴᲁ r6 = new ᛲᲁᛴᲁ();
        r6.ᲈᛵᲇᛶ = new ᛴᛸᛴᛸ(30);
        r6.ᲇᛲᛲᛳ = new ArrayList();
        r6.ᛸᛲᛵᲁ = new ArrayList();
        r6.ᛶᛴᛵᲁ = 0;
        r6.ᲇᛸᛵᛶ = r5;
        r6.ᛴᛱᛲᛵ = new ᛶᲀᛸᛱ((Object) r6, (byte) 29);
        this.ᲀᛵᛵᲁ = r6;
        this.ᛷᲈᛸᲀ = new ᛷᛴᛸ(new ᲁᛱᛱᛲ(this));
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        if (ᛶᲈᛴᛲ.ᛶᛴᛵᲁ(this) == 0) {
            ᛶᲈᛴᛲ.ᲈᛵᲇᛶ(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.ᛶᲈᛸ = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new ᲀᛴᛵᛳ(this));
        int[] iArr = ᛸᛳᛳᲇ.ᛶᛴᛵᲁ;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 1711538789, 0);
        ᛷᛷᲁ.ᲈᛵᲇᛶ(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 1711538789, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.ᛶᛲᲁᲀ = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Trying to set fast scroller without both required drawables.".concat(ᲁᛵᛵᛶ()));
                throw null;
            }
            Resources resources = getContext().getResources();
            i2 = 4;
            i = 1711538789;
            new ᲀᲈᛱᲇ(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(1711734932), resources.getDimensionPixelSize(1711734934), resources.getDimensionPixelOffset(1711734933));
        } else {
            i = 1711538789;
            i2 = 4;
        }
        typedArrayObtainStyledAttributes.recycle();
        this.ᛱᛸᛷᲁ = context.getPackageManager().hasSystemFeature("android.hardware.rotaryencoder.lowres");
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = ᛶᲇᛸᛵ.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(ᛵᛷᲇᛶ.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(ᛴᛴᛷᛸ);
                        objArr = new Object[i2];
                        objArr[0] = context;
                        objArr[1] = attributeSet;
                        objArr[2] = Integer.valueOf(i);
                        objArr[3] = 0;
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                            objArr = null;
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e2);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((ᛵᛷᲇᛶ) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    ᛶᲀᲁᛲ.ᛲᛲᛸᲈ(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", str, e3);
                    throw null;
                } catch (ClassNotFoundException e4) {
                    ᛶᲀᲁᛲ.ᛲᛲᛸᲈ(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", str, e4);
                    throw null;
                } catch (IllegalAccessException e5) {
                    ᛶᲀᲁᛲ.ᛲᛲᛸᲈ(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", str, e5);
                    throw null;
                } catch (InstantiationException e6) {
                    ᛶᲀᲁᛲ.ᛲᛲᛸᲈ(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e6);
                    throw null;
                } catch (InvocationTargetException e7) {
                    ᛶᲀᲁᛲ.ᛲᛲᛸᲈ(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e7);
                    throw null;
                }
            }
        }
        int[] iArr2 = ᲇᛸᛶᲈ;
        int i3 = i;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i3, 0);
        ᛷᛷᲁ.ᲈᛵᲇᛶ(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i3, 0);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z);
        setTag(1711866541, Boolean.TRUE);
    }

    private ᛳᲀᛸᛸ getScrollingChildHelper() {
        ᛳᲀᛸᛸ r0 = this.ᲇᲀᛵᛴ;
        if (r0 != null) {
            return r0;
        }
        ᛳᲀᛸᛸ r1 = new ᛳᲀᛸᛸ(this);
        this.ᲇᲀᛵᛴ = r1;
        return r1;
    }

    public static void setDebugAssertionsEnabled(boolean z) {
        ᛴᲀᛵᲈ = z;
    }

    public static void setVerboseLoggingEnabled(boolean z) {
        ᲈᛳᲇᛸ = z;
    }

    public static ᛳᛵᲁᲈ ᛶᛲᲈᲈ(View view) {
        if (view == null) {
            return null;
        }
        return ((ᲈᲁᲀᲀ) view.getLayoutParams()).ᛶᛴᛵᲁ;
    }

    public static ᛶᲇᛸᛵ ᛶᲈᛸ(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof ᛶᲇᛸᛵ) {
            return (ᛶᲇᛸᛵ) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ᛶᲇᛸᛵ r3 = ᛶᲈᛸ(viewGroup.getChildAt(i));
            if (r3 != null) {
                return r3;
            }
        }
        return null;
    }

    public static void ᛷᲈᛸᲀ(ᛳᛵᲁᲈ r3) {
        WeakReference weakReference = r3.ᲈᛵᲇᛶ;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == r3.ᛶᛴᛵᲁ) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            r3.ᲈᛵᲇᛶ = null;
        }
    }

    public static int ᲁᛱᲇᛳ(int i, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i2) {
        if (i > 0 && edgeEffect != null && ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect) != 0.0f) {
            int iRound = Math.round(ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect, ((-i) * 4.0f) / i2, 0.5f) * ((-i2) / 4.0f));
            if (iRound != i) {
                edgeEffect.finish();
            }
            return i - iRound;
        }
        if (i >= 0 || edgeEffect2 == null || ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect2) == 0.0f) {
            return i;
        }
        float f = i2;
        int iRound2 = Math.round(ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect2, (i * 4.0f) / f, 0.5f) * (f / 4.0f));
        if (iRound2 != i) {
            edgeEffect2.finish();
        }
        return i - iRound2;
    }

    public static void ᲇᛱᲈᛵ(Rect rect, View view) {
        ᲈᲁᲀᲀ r0 = (ᲈᲁᲀᲀ) view.getLayoutParams();
        Rect rect2 = r0.ᲈᛵᲇᛶ;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) r0).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) r0).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) r0).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) r0).bottomMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 != null) {
            r0.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof ᲈᲁᲀᲀ) && this.ᲁᛵᲀᛵ.ᛴᛱᛲᛵ((ᲈᲁᲀᲀ) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null || !r0.ᛸᛲᛵᲁ()) {
            return 0;
        }
        return this.ᲁᛵᲀᛵ.ᲀᛵᛵᲁ(this.ᛱᲀᛲᲀ);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null || !r0.ᛸᛲᛵᲁ()) {
            return 0;
        }
        return this.ᲁᛵᲀᛵ.ᛷᲈᛸᲀ(this.ᛱᲀᛲᲀ);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null || !r0.ᛸᛲᛵᲁ()) {
            return 0;
        }
        return this.ᲁᛵᲀᛵ.ᲁᲈᛳᛸ(this.ᛱᲀᛲᲀ);
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null || !r0.ᲇᛸᛵᛶ()) {
            return 0;
        }
        return this.ᲁᛵᲀᛵ.ᛶᛲᲁᲀ(this.ᛱᲀᛲᲀ);
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null || !r0.ᲇᛸᛵᛶ()) {
            return 0;
        }
        return this.ᲁᛵᲀᛵ.ᲁᛱᲇᛳ(this.ᛱᲀᛲᲀ);
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null || !r0.ᲇᛸᛵᛶ()) {
            return 0;
        }
        return this.ᲁᛵᲀᛵ.ᛲᛴᲁᛷ(this.ᛱᲀᛲᲀ);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        ᛵᛷᲇᛶ layoutManager = getLayoutManager();
        int i = 0;
        if (layoutManager != null) {
            if (layoutManager.ᲇᛸᛵᛶ()) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 92 || keyCode == 93) {
                    int measuredHeight = getMeasuredHeight();
                    if (keyCode == 93) {
                        ᛱᲀᛲᲀ(0, measuredHeight, null, Integer.MIN_VALUE, false);
                        return true;
                    }
                    ᛱᲀᛲᲀ(0, -measuredHeight, null, Integer.MIN_VALUE, false);
                    return true;
                }
                if (keyCode == 122 || keyCode == 123) {
                    boolean z = layoutManager.ᲁᛳᛵᲀ();
                    if (keyCode == 122) {
                        if (z) {
                            i = getAdapter().ᛶᛴᛵᲁ();
                        }
                    } else if (!z) {
                        i = getAdapter().ᛶᛴᛵᲁ();
                    }
                    ᛵᛵᛴ(i);
                    return true;
                }
            } else if (layoutManager.ᛸᛲᛵᲁ()) {
                int keyCode2 = keyEvent.getKeyCode();
                if (keyCode2 == 92 || keyCode2 == 93) {
                    int measuredWidth = getMeasuredWidth();
                    if (keyCode2 == 93) {
                        ᛱᲀᛲᲀ(measuredWidth, 0, null, Integer.MIN_VALUE, false);
                        return true;
                    }
                    ᛱᲀᛲᲀ(-measuredWidth, 0, null, Integer.MIN_VALUE, false);
                    return true;
                }
                if (keyCode2 == 122 || keyCode2 == 123) {
                    boolean z2 = layoutManager.ᲁᛳᛵᲀ();
                    if (keyCode2 == 122) {
                        if (z2) {
                            i = getAdapter().ᛶᛴᛵᲁ();
                        }
                    } else if (!z2) {
                        i = getAdapter().ᛶᛴᛵᲁ();
                    }
                    ᛵᛵᛴ(i);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().ᛶᛴᛵᲁ(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().ᲈᛵᲇᛶ(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().ᲇᛲᛲᛳ(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().ᛸᛲᛵᲁ(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.ᛵᲇᛴᲇ;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((ᛱᛶᛶᛳ) arrayList.get(i)).ᛴᛱᛲᛵ(canvas, this);
        }
        EdgeEffect edgeEffect = this.ᲁᛳᛵᲀ;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.ᛶᛲᲁᲀ ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.ᲁᛳᛵᲀ;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.ᛶᛵ;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.ᛶᛲᲁᲀ) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.ᛶᛵ;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.ᛴᛸᲁᛷ;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.ᛶᛲᲁᲀ ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.ᛴᛸᲁᛷ;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.ᛳᲁᲇ;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.ᛶᛲᲁᲀ) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.ᛳᲁᲇ;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.ᛶᛱᛸᛲ == null || arrayList.size() <= 0 || !this.ᛶᛱᛸᛲ.ᛴᛱᛲᛵ()) ? z : true) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0154  */
    /* JADX WARN: Code duplicated, block: B:110:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x015b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x017f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0181  */
    /* JADX WARN: Code duplicated, block: B:122:0x0183  */
    /* JADX WARN: Code duplicated, block: B:125:0x0187  */
    /* JADX WARN: Code duplicated, block: B:126:0x0189  */
    /* JADX WARN: Code duplicated, block: B:127:0x018b  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:75:0x010a  */
    /* JADX WARN: Code duplicated, block: B:76:0x010c  */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0158, code lost:
    
        if (r16 > 0) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0176, code lost:
    
        if (r5 > 0) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0179, code lost:
    
        if (r16 < 0) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x017c, code lost:
    
        if (r5 < 0) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0184, code lost:
    
        if ((r5 * r6) <= 0) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x018c, code lost:
    
        if ((r5 * r6) >= 0) goto L130;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x015b, please report this as an issue */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i) {
        View viewFindNextFocus;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b;
        boolean z;
        this.ᲁᛵᲀᛵ.getClass();
        boolean z2 = (this.ᛸᛳᛶᲁ == null || this.ᲁᛵᲀᛵ == null || ᛴᛸᲁᛷ() || this.ᲇᲀᛴᛸ) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        ᲈᛱᲁᛵ r7 = this.ᛱᲀᛲᲀ;
        ᛴᲁᛲᛱ r8 = this.ᲁᲈᲁᛶ;
        if (z2 && (i == 2 || i == 1)) {
            if (this.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ()) {
                if (focusFinder.findNextFocus(this, view, i == 2 ? 130 : 33) == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z && this.ᲁᛵᲀᛵ.ᛸᛲᛵᲁ()) {
                z = focusFinder.findNextFocus(this, view, (i == 2) ^ (this.ᲁᛵᲀᛵ.ᲈᛵᲇᛶ.getLayoutDirection() == 1) ? 66 : 17) == null;
            }
            if (z) {
                ᛲᛴᲁᛷ();
                if (ᛱᛸᛷᛸ(view) != null) {
                    ᲈᛵᛷᛶ();
                    this.ᲁᛵᲀᛵ.ᲀᛱᛶ(view, i, r8, r7);
                    ᛸᛷᛶᛳ(false);
                }
                return null;
            }
            viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
            if (viewFindNextFocus == null) {
            }
            if (viewFindNextFocus != null) {
                if (view != null) {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    Rect rect = this.ᛲᛴᲁᛷ;
                    rect.set(0, 0, width, height);
                    int width2 = viewFindNextFocus.getWidth();
                    int height2 = viewFindNextFocus.getHeight();
                    Rect rect2 = this.ᲇᲈᛱᛵ;
                    rect2.set(0, 0, width2, height2);
                    offsetDescendantRectToMyCoords(view, rect);
                    offsetDescendantRectToMyCoords(viewFindNextFocus, rect2);
                    if (this.ᲁᛵᲀᛵ.ᲈᛵᲇᛶ.getLayoutDirection() == 1) {
                        i2 = -1;
                    } else {
                        i2 = 1;
                    }
                    i3 = rect.left;
                    i4 = rect2.left;
                    int i9 = i3 < i4 ? 1 : 1;
                    i6 = rect.top;
                    i7 = rect2.top;
                    b = i6 < i7 ? (byte) 1 : (byte) 1;
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 17) {
                                if (i != 33) {
                                    if (i != 66) {
                                        if (i == 130) {
                                            throw new IllegalArgumentException("Invalid direction: " + i + ᲁᛵᛵᛶ());
                                        }
                                    }
                                }
                            }
                        } else if (b <= 0) {
                            if (b == 0) {
                            }
                        }
                    } else if (b >= 0) {
                        if (b == 0) {
                        }
                    }
                }
                return viewFindNextFocus;
            }
            return super.focusSearch(view, i);
        }
        View viewFindNextFocus2 = focusFinder.findNextFocus(this, view, i);
        if (viewFindNextFocus2 == null && z2) {
            ᛲᛴᲁᛷ();
            if (ᛱᛸᛷᛸ(view) != null) {
                ᲈᛵᛷᛶ();
                viewFindNextFocus = this.ᲁᛵᲀᛵ.ᲀᛱᛶ(view, i, r8, r7);
                ᛸᛷᛶᛳ(false);
            }
            return null;
        }
        viewFindNextFocus = viewFindNextFocus2;
        if (viewFindNextFocus == null && !viewFindNextFocus.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i);
            }
            ᛸᲀᲇᛲ(viewFindNextFocus, null);
            return view;
        }
        if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus != view && ᛱᛸᛷᛸ(viewFindNextFocus) != null) {
            if (view != null && ᛱᛸᛷᛸ(view) != null) {
                int width3 = view.getWidth();
                int height3 = view.getHeight();
                Rect rect3 = this.ᛲᛴᲁᛷ;
                rect3.set(0, 0, width3, height3);
                int width4 = viewFindNextFocus.getWidth();
                int height4 = viewFindNextFocus.getHeight();
                Rect rect4 = this.ᲇᲈᛱᛵ;
                rect4.set(0, 0, width4, height4);
                offsetDescendantRectToMyCoords(view, rect3);
                offsetDescendantRectToMyCoords(viewFindNextFocus, rect4);
                if (this.ᲁᛵᲀᛵ.ᲈᛵᲇᛶ.getLayoutDirection() == 1) {
                    i2 = -1;
                } else {
                    i2 = 1;
                }
                i3 = rect3.left;
                i4 = rect4.left;
                if ((i3 < i4 && (i5 = rect3.right) > i4) || (i5 = rect3.right) >= rect4.right) {
                    int i10 = rect4.right;
                    i9 = ((i5 > i10 || i3 >= i10) && i3 > i4) ? -1 : 0;
                }
                i6 = rect3.top;
                i7 = rect4.top;
                if ((i6 < i7 && (i8 = rect3.bottom) > i7) || (i8 = rect3.bottom) >= rect4.bottom) {
                    int i11 = rect4.bottom;
                    b = ((i8 > i11 || i6 >= i11) && i6 > i7) ? (byte) -1 : (byte) 0;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 17) {
                            if (i != 33) {
                                if (i != 66) {
                                    if (i == 130) {
                                        throw new IllegalArgumentException("Invalid direction: " + i + ᲁᛵᛵᛶ());
                                    }
                                }
                            }
                        }
                    } else if (b <= 0) {
                        if (b == 0) {
                        }
                    }
                } else if (b >= 0) {
                    if (b == 0) {
                    }
                }
            }
            return viewFindNextFocus;
        }
        return super.focusSearch(view, i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 != null) {
            return r0.ᛸᛳᛶᲁ();
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("RecyclerView has no LayoutManager".concat(ᲁᛵᛵᛶ()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 != null) {
            return r0.ᲁᛵᲀᛵ(getContext(), attributeSet);
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("RecyclerView has no LayoutManager".concat(ᲁᛵᛵᛶ()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public ᛱᛶᛴᛷ getAdapter() {
        return this.ᛸᛳᛶᲁ;
    }

    @Override // android.view.View
    public int getBaseline() {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null) {
            return super.getBaseline();
        }
        r0.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.ᛶᛲᲁᲀ;
    }

    public ᲀᛴᛵᛳ getCompatAccessibilityDelegate() {
        return this.ᛲᛸᛱᛷ;
    }

    public ᲇᛸᛲᲇ getEdgeEffectFactory() {
        return this.ᲇᛱᲈᛵ;
    }

    public ᛸᛲᛸᲈ getItemAnimator() {
        return this.ᛶᛱᛸᛲ;
    }

    public int getItemDecorationCount() {
        return this.ᛵᲇᛴᲇ.size();
    }

    public ᛵᛷᲇᛶ getLayoutManager() {
        return this.ᲁᛵᲀᛵ;
    }

    public int getMaxFlingVelocity() {
        return this.ᲈᛴᛸᲀ;
    }

    public int getMinFlingVelocity() {
        return this.ᛸᲁᲈᲀ;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public ᛸᲀᲁᛴ getOnFlingListener() {
        return this.ᲀᛷᛲᲈ;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.ᲇᛴᲈᲈ;
    }

    public ᛸᛴᲇᛴ getRecycledViewPool() {
        return this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ();
    }

    public int getScrollState() {
        return this.ᛸᛲᲁᲀ;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().ᛴᛱᛲᛵ(0);
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.ᛶᛱᛳᛸ;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.ᲇᲀᛴᛸ;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().ᛸᛲᛵᲁ;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.ᛵᛱᛲᛴ = 0;
        this.ᛶᛱᛳᛸ = true;
        this.ᛳᲈᲁᛲ = this.ᛳᲈᲁᛲ && !isLayoutRequested();
        this.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ();
        ᛵᛷᲇᛶ r2 = this.ᲁᛵᲀᛵ;
        if (r2 != null) {
            r2.ᛲᛲᛸᲈ = true;
        }
        this.ᛸᛸᛶᲈ = false;
        ThreadLocal threadLocal = ᛴᛱᛱᛳ.ᲀᛵᛵᲁ;
        ᛴᛱᛱᛳ r1 = (ᛴᛱᛱᛳ) threadLocal.get();
        this.ᛶᛵᛵᛷ = r1;
        if (r1 == null) {
            this.ᛶᛵᛵᛷ = new ᛴᛱᛱᛳ();
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            Display display = getDisplay();
            if (isInEditMode() || display == null) {
                refreshRate = 60.0f;
            } else {
                refreshRate = display.getRefreshRate();
                if (refreshRate < 30.0f) {
                    refreshRate = 60.0f;
                }
            }
            ᛴᛱᛱᛳ r3 = this.ᛶᛵᛵᛷ;
            r3.ᲁᲈᲁᛶ = (long) (1.0E9f / refreshRate);
            threadLocal.set(r3);
        }
        ArrayList arrayList = this.ᛶᛵᛵᛷ.ᛴᛱᛲᛵ;
        if (ᛴᲀᛵᲈ && arrayList.contains(this)) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("RecyclerView already present in worker list!");
        } else {
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ᛸᛲᛸᲈ r0 = this.ᛶᛱᛸᛲ;
        if (r0 != null) {
            r0.ᲇᛸᛵᛶ();
        }
        ᛸᛸᛶᲈ();
        int i = 0;
        this.ᛶᛱᛳᛸ = false;
        ᛵᛷᲇᛶ r1 = this.ᲁᛵᲀᛵ;
        if (r1 != null) {
            r1.ᛲᛲᛸᲈ = false;
            r1.ᛶᛷᛷᛶ(this);
        }
        this.ᛵᲈᛲᛴ.clear();
        removeCallbacks(this.ᲈᛲᛵᛶ);
        this.ᲁᲈᛳᛸ.getClass();
        while (ᛷᛱᲀᛷ.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ() != null) {
        }
        ᛴᲁᛲᛱ r2 = this.ᲁᲈᲁᛶ;
        ArrayList arrayList = r2.ᲇᛲᛲᛳ;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ᛵᛳᲁᲈ.ᲇᛲᛲᛳ(((ᛳᛵᲁᲈ) arrayList.get(i2)).ᛶᛴᛵᲁ);
        }
        r2.ᲇᛸᛵᛶ(r2.ᲁᲈᲁᛶ.ᛸᛳᛶᲁ, false);
        while (i < getChildCount()) {
            int i3 = i + 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ArrayList arrayList2 = ᛵᛳᲁᲈ.ᛶᛲᲁᲀ(childAt).ᛶᛴᛵᲁ;
            for (int i4 = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList2); -1 < i4; i4--) {
                ((ᲈᲈᲀᲁ) arrayList2.get(i4)).ᛶᛴᛵᲁ.ᛴᛱᛲᛵ();
            }
            i = i3;
        }
        ᛴᛱᛱᛳ r3 = this.ᛶᛵᛵᛷ;
        if (r3 != null) {
            boolean zRemove = r3.ᛴᛱᛲᛵ.remove(this);
            if (!ᛴᲀᛵᲈ || zRemove) {
                this.ᛶᛵᛵᛷ = null;
            } else {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("RecyclerView removal failed!");
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.ᛵᲇᛴᲇ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ᛱᛶᛶᛳ) arrayList.get(i)).ᲇᛸᛵᛶ(canvas, this);
        }
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        int i;
        boolean z;
        if (this.ᲁᛵᲀᛵ != null && !this.ᲇᲀᛴᛸ && motionEvent.getAction() == 8) {
            float f = 0.0f;
            if ((motionEvent.getSource() & 2) != 0) {
                float f2 = this.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.ᲁᛵᲀᛵ.ᛸᛲᛵᲁ() ? motionEvent.getAxisValue(10) : 0.0f;
                i = 0;
                z = false;
                f = f2;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                axisValue = motionEvent.getAxisValue(26);
                if (this.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ()) {
                    float f3 = -axisValue;
                    axisValue = 0.0f;
                    f = f3;
                } else if (!this.ᲁᛵᲀᛵ.ᛸᛲᛵᲁ()) {
                    axisValue = 0.0f;
                }
                i = 26;
                z = this.ᛱᛸᛷᲁ;
            } else {
                axisValue = 0.0f;
                i = 0;
                z = false;
            }
            int i2 = (int) (f * this.ᛸᲀᲇᛲ);
            int i3 = (int) (axisValue * this.ᛸᛲᛱᲀ);
            if (z) {
                OverScroller overScroller = this.ᛲᛲᛱᲀ.ᲁᲈᲁᛶ;
                ᛱᲀᛲᲀ((overScroller.getFinalX() - overScroller.getCurrX()) + i3, (overScroller.getFinalY() - overScroller.getCurrY()) + i2, null, Integer.MIN_VALUE, true);
            } else {
                ᛵᛷᲇᛶ r3 = this.ᲁᛵᲀᛵ;
                if (r3 == null) {
                    Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                } else if (!this.ᲇᲀᛴᛸ) {
                    int[] iArr = this.ᲈᛸᲇᛴ;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    boolean z2 = r3.ᛸᛲᛵᲁ();
                    boolean z3 = this.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ();
                    int i4 = z3 ? (z2 ? 1 : 0) | 2 : z2 ? 1 : 0;
                    float y = motionEvent.getY();
                    float x = motionEvent.getX();
                    int i5 = i3 - ᛸᲁᲈᲀ(i3, y);
                    int i6 = i2 - ᲈᛴᛸᲀ(i2, x);
                    getScrollingChildHelper().ᛲᛲᛸᲈ(i4, 1);
                    if (ᛵᲇᛴᲇ(z2 ? i5 : 0, z3 ? i6 : 0, 1, this.ᲈᛸᲇᛴ, this.ᛷᛵᲈᛱ)) {
                        i5 -= iArr[0];
                        i6 -= iArr[1];
                    }
                    ᲇᛴᲈᲈ(z2 ? i5 : 0, z3 ? i6 : 0, motionEvent, 1);
                    ᛴᛱᛱᛳ r1 = this.ᛶᛵᛵᛷ;
                    if (r1 != null && (i5 != 0 || i6 != 0)) {
                        r1.ᛶᛴᛵᲁ(this, i5, i6);
                    }
                    ᛳᛶᲇᛵ(1);
                }
            }
            if (i != 0 && !z) {
                this.ᛵᛳᛲᛴ.ᛶᛴᛵᲁ(motionEvent, i);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (!this.ᲇᲀᛴᛸ) {
            this.ᲈᛴᛱᲇ = null;
            if (ᲇᛵᲀᛷ(motionEvent)) {
                VelocityTracker velocityTracker = this.ᲀᛱᛶ;
                if (velocityTracker != null) {
                    velocityTracker.clear();
                }
                ᛳᛶᲇᛵ(0);
                ᲀᛷᛲᲈ();
                setScrollState(0);
                return true;
            }
            ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
            if (r0 != null) {
                boolean z3 = r0.ᛸᛲᛵᲁ();
                boolean z4 = this.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ();
                VelocityTracker velocityTrackerObtain = this.ᲀᛱᛶ;
                if (velocityTrackerObtain == null) {
                    velocityTrackerObtain = VelocityTracker.obtain();
                    this.ᲀᛱᛶ = velocityTrackerObtain;
                }
                velocityTrackerObtain.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.ᛱᛸᛷᛸ) {
                        this.ᛱᛸᛷᛸ = false;
                    }
                    this.ᛶᛷᛷᛶ = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.ᲇᛳᛸᛱ = x;
                    this.ᛳᛱᲈᛳ = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.ᛷᲇᛲᛷ = y;
                    this.ᛷᲀᛸᛶ = y;
                    EdgeEffect edgeEffect = this.ᲁᛳᛵᲀ;
                    if (edgeEffect == null || ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                        z = false;
                    } else {
                        ᛸᛴᛷᛷ.ᛵᛷᛶ(this.ᲁᛳᛵᲀ, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                        z = true;
                    }
                    EdgeEffect edgeEffect2 = this.ᛴᛸᲁᛷ;
                    if (edgeEffect2 != null && ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
                        ᛸᛴᛷᛷ.ᛵᛷᛶ(this.ᛴᛸᲁᛷ, 0.0f, motionEvent.getY() / getHeight());
                        z = true;
                    }
                    EdgeEffect edgeEffect3 = this.ᛶᛵ;
                    if (edgeEffect3 != null && ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
                        ᛸᛴᛷᛷ.ᛵᛷᛶ(this.ᛶᛵ, 0.0f, motionEvent.getX() / getWidth());
                        z = true;
                    }
                    EdgeEffect edgeEffect4 = this.ᛳᲁᲇ;
                    if (edgeEffect4 != null && ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect4) != 0.0f && !canScrollVertically(1)) {
                        ᛸᛴᛷᛷ.ᛵᛷᛶ(this.ᛳᲁᲇ, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                        z = true;
                    }
                    if (z || this.ᛸᛲᲁᲀ == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        ᛳᛶᲇᛵ(1);
                    }
                    int[] iArr = this.ᲈᲇᛱᲀ;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    ᛶᛱᲇᛶ(0);
                } else if (actionMasked == 1) {
                    this.ᲀᛱᛶ.clear();
                    ᛳᛶᲇᛵ(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.ᛶᛷᛷᛶ);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.ᛶᛷᛷᛶ + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.ᛸᛲᲁᲀ != 1) {
                        int i = x2 - this.ᛳᛱᲈᛳ;
                        int i2 = y2 - this.ᛷᲀᛸᛶ;
                        if (!z3 || Math.abs(i) <= this.ᛲᲁᛷᛶ) {
                            z2 = false;
                        } else {
                            this.ᲇᛳᛸᛱ = x2;
                            z2 = true;
                        }
                        if (z4 && Math.abs(i2) > this.ᛲᲁᛷᛶ) {
                            this.ᛷᲇᛲᛷ = y2;
                            z2 = true;
                        }
                        if (z2) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    VelocityTracker velocityTracker2 = this.ᲀᛱᛶ;
                    if (velocityTracker2 != null) {
                        velocityTracker2.clear();
                    }
                    ᛳᛶᲇᛵ(0);
                    ᲀᛷᛲᲈ();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.ᛶᛷᛷᛶ = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.ᲇᛳᛸᛱ = x3;
                    this.ᛳᛱᲈᛳ = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.ᛷᲇᛲᛷ = y3;
                    this.ᛷᲀᛸᛶ = y3;
                } else if (actionMasked == 6) {
                    ᛳᛱᲈᛳ(motionEvent);
                }
                if (this.ᛸᛲᲁᲀ == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("RV OnLayout");
        ᛸᛳᛶᲁ();
        Trace.endSection();
        this.ᛳᲈᲁᛲ = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null) {
            ᲇᲈᛱᛵ(i, i2);
            return;
        }
        boolean z = r0.ᲇᛱᲈᛵ();
        boolean z2 = false;
        ᲈᛱᲁᛵ r3 = this.ᛱᲀᛲᲀ;
        if (z) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.ᲁᛵᲀᛵ.ᲈᛵᲇᛶ.ᲇᲈᛱᛵ(i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z2 = true;
            }
            this.ᛲᛵᛱᛲ = z2;
            if (z2 || this.ᛸᛳᛶᲁ == null) {
                return;
            }
            if (r3.ᛸᛲᛵᲁ == 1) {
                ᲁᛵᲀᛵ();
            }
            this.ᲁᛵᲀᛵ.ᲈᲇᛱᲀ(i, i2);
            r3.ᛸᛳᛱᛷ = true;
            ᲈᛶᛱᛳ();
            this.ᲁᛵᲀᛵ.ᛵᲈᛲᛴ(i, i2);
            if (this.ᲁᛵᲀᛵ.ᛳᛷᲀᛵ()) {
                this.ᲁᛵᲀᛵ.ᲈᲇᛱᲀ(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                r3.ᛸᛳᛱᛷ = true;
                ᲈᛶᛱᛳ();
                this.ᲁᛵᲀᛵ.ᛵᲈᛲᛴ(i, i2);
            }
            this.ᛳᛷᲀᛵ = getMeasuredWidth();
            this.ᲈᛷᛵᛱ = getMeasuredHeight();
            return;
        }
        if (this.ᲇᲈᛷᲈ) {
            this.ᲁᛵᲀᛵ.ᲈᛵᲇᛶ.ᲇᲈᛱᛵ(i, i2);
            return;
        }
        if (this.ᲀᲈᛳᲁ) {
            ᲈᛵᛷᛶ();
            ᛶᛷᛷᛶ();
            ᲇᛳᛸᛱ();
            ᲀᛱᛶ(true);
            if (r3.ᛷᲈᛸᲀ) {
                r3.ᛲᛲᛸᲈ = true;
            } else {
                this.ᲀᛵᛵᲁ.ᛸᛲᛵᲁ();
                r3.ᛲᛲᛸᲈ = false;
            }
            this.ᲀᲈᛳᲁ = false;
            ᛸᛷᛶᛳ(false);
        } else if (r3.ᛷᲈᛸᲀ) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        ᛱᛶᛴᛷ r1 = this.ᛸᛳᛶᲁ;
        if (r1 != null) {
            r3.ᲇᛸᛵᛶ = r1.ᛶᛴᛵᲁ();
        } else {
            r3.ᲇᛸᛵᛶ = 0;
        }
        ᲈᛵᛷᛶ();
        this.ᲁᛵᲀᛵ.ᲈᛵᲇᛶ.ᲇᲈᛱᛵ(i, i2);
        ᛸᛷᛶᛳ(false);
        r3.ᛲᛲᛸᲈ = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (ᛴᛸᲁᛷ()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ᛳᲀᛸᛲ)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ᛳᲀᛸᛲ r2 = (ᛳᲀᛸᛲ) parcelable;
        this.ᛸᛳᛱᛷ = r2;
        super.onRestoreInstanceState(r2.ᛴᛱᛲᛵ);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ᛳᲀᛸᛲ r0 = new ᛳᲀᛸᛲ(super.onSaveInstanceState());
        ᛳᲀᛸᛲ r1 = this.ᛸᛳᛱᛷ;
        if (r1 != null) {
            r0.ᲁᲈᲁᛶ = r1.ᲁᲈᲁᛶ;
            return r0;
        }
        ᛵᛷᲇᛶ r2 = this.ᲁᛵᲀᛵ;
        if (r2 != null) {
            r0.ᲁᲈᲁᛶ = r2.ᛶᛵᛵᛷ();
            return r0;
        }
        r0.ᲁᲈᲁᛶ = null;
        return r0;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.ᛳᲁᲇ = null;
        this.ᛶᛵ = null;
        this.ᛴᛸᲁᛷ = null;
        this.ᲁᛳᛵᲀ = null;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0109 A[PHI: r1
  0x0109: PHI (r1v46 int) = (r1v30 int), (r1v50 int) binds: [B:53:0x00f4, B:58:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (!this.ᲇᲀᛴᛸ && !this.ᛱᛸᛷᛸ) {
            ᲇᲁᛶᛴ r1 = this.ᲈᛴᛱᲇ;
            if (r1 == null) {
                z = motionEvent.getAction() == 0 ? false : ᲇᛵᲀᛷ(motionEvent);
            } else {
                r1.ᛶᛴᛵᲁ(motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.ᲈᛴᛱᲇ = null;
                }
                z = true;
            }
            if (z) {
                VelocityTracker velocityTracker = this.ᲀᛱᛶ;
                if (velocityTracker != null) {
                    velocityTracker.clear();
                }
                ᛳᛶᲇᛵ(0);
                ᲀᛷᛲᲈ();
                setScrollState(0);
                return true;
            }
            ᛵᛷᲇᛶ r2 = this.ᲁᛵᲀᛵ;
            if (r2 != null) {
                boolean z3 = r2.ᛸᛲᛵᲁ();
                boolean z4 = this.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ();
                if (this.ᲀᛱᛶ == null) {
                    this.ᲀᛱᛶ = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr = this.ᲈᲇᛱᲀ;
                if (actionMasked == 0) {
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(iArr[0], iArr[1]);
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        this.ᲀᛱᛶ.addMovement(motionEventObtain);
                        VelocityTracker velocityTracker2 = this.ᲀᛱᛶ;
                        int i = this.ᲈᛴᛸᲀ;
                        velocityTracker2.computeCurrentVelocity(1000, i);
                        float f = z3 ? -this.ᲀᛱᛶ.getXVelocity(this.ᛶᛷᛷᛶ) : 0.0f;
                        float f2 = z4 ? -this.ᲀᛱᛶ.getYVelocity(this.ᛶᛷᛷᛶ) : 0.0f;
                        if ((f == 0.0f && f2 == 0.0f) || !ᲁᛱᲀᲈ((int) f, (int) f2, this.ᛸᲁᲈᲀ, i)) {
                            setScrollState(0);
                        }
                        VelocityTracker velocityTracker3 = this.ᲀᛱᛶ;
                        if (velocityTracker3 != null) {
                            velocityTracker3.clear();
                        }
                        ᛳᛶᲇᛵ(0);
                        ᲀᛷᛲᲈ();
                    } else if (actionMasked == 2) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.ᛶᛷᛷᛶ);
                        if (iFindPointerIndex < 0) {
                            Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.ᛶᛷᛷᛶ + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        int iMax = this.ᲇᛳᛸᛱ - x;
                        int iMax2 = this.ᛷᲇᛲᛷ - y;
                        if (this.ᛸᛲᲁᲀ != 1) {
                            if (z3) {
                                int i2 = this.ᛲᲁᛷᛶ;
                                iMax = iMax > 0 ? Math.max(0, iMax - i2) : Math.min(0, iMax + i2);
                                if (iMax != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            } else {
                                z2 = false;
                            }
                            if (z4) {
                                int i3 = this.ᛲᲁᛷᛶ;
                                iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - i3) : Math.min(0, iMax2 + i3);
                                if (iMax2 != 0) {
                                    z2 = true;
                                }
                            }
                            if (z2) {
                                setScrollState(1);
                            }
                        }
                        if (this.ᛸᛲᲁᲀ == 1) {
                            int[] iArr2 = this.ᲈᛸᲇᛴ;
                            iArr2[0] = 0;
                            iArr2[1] = 0;
                            int i4 = iMax - ᛸᲁᲈᲀ(iMax, motionEvent.getY());
                            int i5 = iMax2 - ᲈᛴᛸᲀ(iMax2, motionEvent.getX());
                            boolean z5 = ᛵᲇᛴᲇ(z3 ? i4 : 0, z4 ? i5 : 0, 0, this.ᲈᛸᲇᛴ, this.ᛷᛵᲈᛱ);
                            int[] iArr3 = this.ᛷᛵᲈᛱ;
                            if (z5) {
                                i4 -= iArr2[0];
                                i5 -= iArr2[1];
                                iArr[0] = iArr[0] + iArr3[0];
                                iArr[1] = iArr[1] + iArr3[1];
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            int i6 = i4;
                            int i7 = i5;
                            this.ᲇᛳᛸᛱ = x - iArr3[0];
                            this.ᛷᲇᛲᛷ = y - iArr3[1];
                            if (ᲇᛴᲈᲈ(z3 ? i6 : 0, z4 ? i7 : 0, motionEvent, 0)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            ᛴᛱᛱᛳ r3 = this.ᛶᛵᛵᛷ;
                            if (r3 != null && (i6 != 0 || i7 != 0)) {
                                r3.ᛶᛴᛵᲁ(this, i6, i7);
                            }
                        }
                    } else if (actionMasked == 3) {
                        VelocityTracker velocityTracker4 = this.ᲀᛱᛶ;
                        if (velocityTracker4 != null) {
                            velocityTracker4.clear();
                        }
                        ᛳᛶᲇᛵ(0);
                        ᲀᛷᛲᲈ();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.ᛶᛷᛷᛶ = motionEvent.getPointerId(actionIndex);
                        int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.ᲇᛳᛸᛱ = x2;
                        this.ᛳᛱᲈᛳ = x2;
                        int y2 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.ᛷᲇᛲᛷ = y2;
                        this.ᛷᲀᛸᛶ = y2;
                    } else if (actionMasked == 6) {
                        ᛳᛱᲈᛳ(motionEvent);
                    }
                    motionEventObtain.recycle();
                    return true;
                }
                this.ᛶᛷᛷᛶ = motionEvent.getPointerId(0);
                int x3 = (int) (motionEvent.getX() + 0.5f);
                this.ᲇᛳᛸᛱ = x3;
                this.ᛳᛱᲈᛳ = x3;
                int y3 = (int) (motionEvent.getY() + 0.5f);
                this.ᛷᲇᛲᛷ = y3;
                this.ᛷᲀᛸᛶ = y3;
                ᛶᛱᲇᛶ(0);
                this.ᲀᛱᛶ.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        ᛳᛵᲁᲈ r0 = ᛶᛲᲈᲈ(view);
        if (r0 != null) {
            if (r0.ᛷᲈᛸᲀ()) {
                r0.ᛸᛳᛱᛷ &= -257;
            } else if (!r0.ᲇᲈᛱᛵ()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(r0);
                ᛱᛶᲁᛸ.ᲀᛵᛵᲁ(sb, ᲁᛵᛵᛶ());
                return;
            }
        } else if (ᛴᲀᛵᲈ) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            ᛱᛶᲁᛸ.ᲀᛵᛵᲁ(sb2, ᲁᛵᛵᛶ());
            return;
        }
        view.clearAnimation();
        ᛵᛷᛶ(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        ᛸᛲᛷᲈ r0 = this.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ;
        if ((r0 == null || !r0.ᲇᛸᛵᛶ) && !ᛴᛸᲁᛷ() && view2 != null) {
            ᛸᲀᲇᛲ(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.ᲁᛵᲀᛵ.ᛳᛶᲇᛵ(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.ᛸᛴᲈᛳ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ᲇᲁᛶᛴ) arrayList.get(i)).ᲇᛲᛲᛳ(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.ᛲᲀᛳᛶ != 0 || this.ᲇᲀᛴᛸ) {
            this.ᲁᛵᛵᛶ = true;
        } else {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.ᲇᲀᛴᛸ) {
            return;
        }
        boolean z = r0.ᛸᛲᛵᲁ();
        boolean z2 = this.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ();
        if (!z) {
            if (!z2) {
                return;
            } else {
                i = 0;
            }
        }
        if (!z2) {
            i2 = 0;
        }
        ᲇᛴᲈᲈ(i, i2, null, 0);
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!ᛴᛸᲁᛷ()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.ᲇᛵᲀᛷ |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(ᲀᛴᛵᛳ r1) {
        this.ᛲᛸᛱᛷ = r1;
        ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(this, r1);
    }

    public void setAdapter(ᛱᛶᛴᛷ r10) {
        setLayoutFrozen(false);
        ᛱᛶᛴᛷ r1 = this.ᛸᛳᛶᲁ;
        ᲁᛵᲁᛶ r2 = this.ᛲᛲᛸᲈ;
        if (r1 != null) {
            r1.ᛶᛴᛵᲁ.unregisterObserver(r2);
            this.ᛸᛳᛶᲁ.getClass();
        }
        ᛸᛲᛸᲈ r3 = this.ᛶᛱᛸᛲ;
        if (r3 != null) {
            r3.ᲇᛸᛵᛶ();
        }
        ᛵᛷᲇᛶ r4 = this.ᲁᛵᲀᛵ;
        ᛴᲁᛲᛱ r5 = this.ᲁᲈᲁᛶ;
        if (r4 != null) {
            r4.ᛵᛵᛴ(r5);
            this.ᲁᛵᲀᛵ.ᲈᛵᛷᛶ(r5);
        }
        r5.ᛶᛴᛵᲁ.clear();
        r5.ᛴᛱᛲᛵ();
        ᛲᲁᛴᲁ r6 = this.ᲀᛵᛵᲁ;
        r6.ᛵᛷᛶ((ArrayList) r6.ᲇᛲᛲᛳ);
        r6.ᛵᛷᛶ((ArrayList) r6.ᛸᛲᛵᲁ);
        r6.ᛶᛴᛵᲁ = 0;
        ᛱᛶᛴᛷ r7 = this.ᛸᛳᛶᲁ;
        this.ᛸᛳᛶᲁ = r10;
        if (r10 != null) {
            r10.ᛶᛴᛵᲁ.registerObserver(r2);
        }
        ᛵᛷᲇᛶ r11 = this.ᲁᛵᲀᛵ;
        if (r11 != null) {
            r11.ᛸᛲᲁᲀ();
        }
        ᛱᛶᛴᛷ r12 = this.ᛸᛳᛶᲁ;
        r5.ᛶᛴᛵᲁ.clear();
        r5.ᛴᛱᛲᛵ();
        r5.ᲇᛸᛵᛶ(r7, true);
        ᛸᛴᲇᛴ r8 = r5.ᲇᛲᛲᛳ();
        if (r7 != null) {
            r8.ᲈᛵᲇᛶ--;
        }
        if (r8.ᲈᛵᲇᛶ == 0) {
            SparseArray sparseArray = r8.ᛶᛴᛵᲁ;
            for (int i = 0; i < sparseArray.size(); i++) {
                ᛲᲈᛱᛶ r9 = (ᛲᲈᛱᛶ) sparseArray.valueAt(i);
                Iterator it = r9.ᛶᛴᛵᲁ.iterator();
                while (it.hasNext()) {
                    ᛵᛳᲁᲈ.ᲇᛲᛲᛳ(((ᛳᛵᲁᲈ) it.next()).ᛶᛴᛵᲁ);
                }
                r9.ᛶᛴᛵᲁ.clear();
            }
        }
        if (r12 != null) {
            r8.ᲈᛵᲇᛶ++;
        }
        r5.ᛸᛲᛵᲁ();
        this.ᛱᲀᛲᲀ.ᛴᛱᛲᛵ = true;
        ᛷᲇᛲᛷ(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(ᛷᛴᛱᲁ r1) {
        if (r1 == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.ᛶᛲᲁᲀ) {
            this.ᛳᲁᲇ = null;
            this.ᛶᛵ = null;
            this.ᛴᛸᲁᛷ = null;
            this.ᲁᛳᛵᲀ = null;
        }
        this.ᛶᛲᲁᲀ = z;
        super.setClipToPadding(z);
        if (this.ᛳᲈᲁᛲ) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(ᲇᛸᛲᲇ r1) {
        r1.getClass();
        this.ᲇᛱᲈᛵ = r1;
        this.ᛳᲁᲇ = null;
        this.ᛶᛵ = null;
        this.ᛴᛸᲁᛷ = null;
        this.ᲁᛳᛵᲀ = null;
    }

    public void setHasFixedSize(boolean z) {
        this.ᲇᲈᛷᲈ = z;
    }

    public void setItemAnimator(ᛸᛲᛸᲈ r3) {
        ᛸᛲᛸᲈ r0 = this.ᛶᛱᛸᛲ;
        if (r0 != null) {
            r0.ᲇᛸᛵᛶ();
            this.ᛶᛱᛸᛲ.ᛶᛴᛵᲁ = null;
        }
        this.ᛶᛱᛸᛲ = r3;
        if (r3 != null) {
            r3.ᛶᛴᛵᲁ = this.ᛳᛶᲇᛵ;
        }
    }

    public void setItemViewCacheSize(int i) {
        ᛴᲁᛲᛱ r0 = this.ᲁᲈᲁᛶ;
        r0.ᲇᛸᛵᛶ = i;
        r0.ᛶᛲᲁᲀ();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(ᛵᛷᲇᛶ r11) {
        ᛶᲇᛸᛵ r6;
        if (r11 == this.ᲁᛵᲀᛵ) {
            return;
        }
        ᛸᛸᛶᲈ();
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        ᛴᲁᛲᛱ r2 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            ᛸᛲᛸᲈ r1 = this.ᛶᛱᛸᛲ;
            if (r1 != null) {
                r1.ᲇᛸᛵᛶ();
            }
            this.ᲁᛵᲀᛵ.ᛵᛵᛴ(r2);
            this.ᲁᛵᲀᛵ.ᲈᛵᛷᛶ(r2);
            r2.ᛶᛴᛵᲁ.clear();
            r2.ᛴᛱᛲᛵ();
            if (this.ᛶᛱᛳᛸ) {
                ᛵᛷᲇᛶ r3 = this.ᲁᛵᲀᛵ;
                r3.ᛲᛲᛸᲈ = false;
                r3.ᛶᛷᛷᛶ(this);
            }
            this.ᲁᛵᲀᛵ.ᲈᛲᛵᛶ(null);
            this.ᲁᛵᲀᛵ = null;
        } else {
            r2.ᛶᛴᛵᲁ.clear();
            r2.ᛴᛱᛲᛵ();
        }
        ᛷᛴᛸ r4 = this.ᛷᲈᛸᲀ;
        r4.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ();
        ArrayList arrayList = r4.ᲇᛲᛲᛳ;
        int size = arrayList.size() - 1;
        while (true) {
            r6 = r4.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
            if (size < 0) {
                break;
            }
            ᛳᛵᲁᲈ r7 = ᛶᛲᲈᲈ((View) arrayList.get(size));
            if (r7 != null) {
                int i = r7.ᛲᛴᲁᛷ;
                if (r6.ᛴᛸᲁᛷ()) {
                    r7.ᲇᲈᛱᛵ = i;
                    r6.ᛵᲈᛲᛴ.add(r7);
                } else {
                    r7.ᛶᛴᛵᲁ.setImportantForAccessibility(i);
                }
                r7.ᛲᛴᲁᛷ = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = r6.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = r6.getChildAt(i2);
            r6.ᛵᛷᛶ(childAt);
            childAt.clearAnimation();
        }
        r6.removeAllViews();
        this.ᲁᛵᲀᛵ = r11;
        if (r11 != null) {
            if (r11.ᲈᛵᲇᛶ != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(r11);
                String str = r11.ᲈᛵᲇᛶ.ᲁᛵᛵᛶ();
                sb.append(" is already attached to a RecyclerView:");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString());
            }
            r11.ᲈᛲᛵᛶ(this);
            if (this.ᛶᛱᛳᛸ) {
                this.ᲁᛵᲀᛵ.ᛲᛲᛸᲈ = true;
            }
        }
        r2.ᛶᛲᲁᲀ();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        ᛳᲀᛸᛸ scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.ᛸᛲᛵᲁ) {
            ViewGroup viewGroup = scrollingChildHelper.ᲇᛲᛲᛳ;
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            viewGroup.stopNestedScroll();
        }
        scrollingChildHelper.ᛸᛲᛵᲁ = z;
    }

    public void setOnFlingListener(ᛸᲀᲁᛴ r1) {
        this.ᲀᛷᛲᲈ = r1;
    }

    @Deprecated
    public void setOnScrollListener(ᛳᲀᛳᛲ r1) {
        this.ᛵᛵᛴ = r1;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.ᲇᛴᲈᲈ = z;
    }

    public void setRecycledViewPool(ᛸᛴᲇᛴ r4) {
        ᛴᲁᛲᛱ r3 = this.ᲁᲈᲁᛶ;
        ᛶᲇᛸᛵ r0 = r3.ᲁᲈᲁᛶ;
        r3.ᲇᛸᛵᛶ(r0.ᛸᛳᛶᲁ, false);
        ᛸᛴᲇᛴ r1 = r3.ᛲᛲᛸᲈ;
        if (r1 != null) {
            r1.ᲈᛵᲇᛶ--;
        }
        r3.ᛲᛲᛸᲈ = r4;
        if (r4 != null && r0.getAdapter() != null) {
            r3.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ++;
        }
        r3.ᛸᛲᛵᲁ();
    }

    @Deprecated
    public void setRecyclerListener(ᛵᛸᛲᛵ r1) {
    }

    public void setScrollState(int i) {
        ᛸᛲᛷᲈ r0;
        if (i != this.ᛸᛲᲁᲀ) {
            if (ᲈᛳᲇᛸ) {
                StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("setting scroll state to ", i, " from ");
                sb.append(this.ᛸᛲᲁᲀ);
                Log.d("RecyclerView", sb.toString(), new Exception());
            }
            this.ᛸᛲᲁᲀ = i;
            if (i != 2) {
                ᛷᲇᛷᛵ r1 = this.ᛲᛲᛱᲀ;
                r1.ᲁᲈᛳᛸ.removeCallbacks(r1);
                r1.ᲁᲈᲁᛶ.abortAnimation();
                ᛵᛷᲇᛶ r2 = this.ᲁᛵᲀᛵ;
                if (r2 != null && (r0 = r2.ᲇᛸᛵᛶ) != null) {
                    r0.ᛲᛲᛸᲈ();
                }
            }
            ᛵᛷᲇᛶ r3 = this.ᲁᛵᲀᛵ;
            if (r3 != null) {
                r3.ᛳᛵᲀᛶ(i);
            }
            ᛳᲀᛳᛲ r4 = this.ᛵᛵᛴ;
            if (r4 != null) {
                r4.ᛶᛴᛵᲁ(i);
            }
            ArrayList arrayList = this.ᲈᛵᛷᛶ;
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((ᛳᲀᛳᛲ) this.ᲈᛵᛷᛶ.get(size)).ᛶᛴᛵᲁ(i);
                }
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.ᛲᲁᛷᛶ = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.ᛲᲁᛷᛶ = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(ᲈᛶᛷᛵ r1) {
        this.ᲁᲈᲁᛶ.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().ᛲᛲᛸᲈ(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().ᲁᲈᲁᛶ(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.ᲇᲀᛴᛸ) {
            ᲀᛵᛵᲁ("Do not suppressLayout in layout or scroll");
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.ᲇᲀᛴᛸ = true;
                this.ᛱᛸᛷᛸ = true;
                ᛸᛸᛶᲈ();
                return;
            }
            this.ᲇᲀᛴᛸ = false;
            if (this.ᲁᛵᛵᛶ && this.ᲁᛵᲀᛵ != null && this.ᛸᛳᛶᲁ != null) {
                requestLayout();
            }
            this.ᲁᛵᛵᛶ = false;
        }
    }

    public final View ᛱᛸᛷᛸ(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final void ᛱᲀᛲᲀ(int i, int i2, PathInterpolator pathInterpolator, int i3, boolean z) {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.ᲇᲀᛴᛸ) {
            return;
        }
        if (!r0.ᛸᛲᛵᲁ()) {
            i = 0;
        }
        if (!this.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (i3 != Integer.MIN_VALUE && i3 <= 0) {
            scrollBy(i, i2);
            return;
        }
        if (z) {
            int i4 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i4 |= 2;
            }
            getScrollingChildHelper().ᛲᛲᛸᲈ(i4, 1);
        }
        this.ᛲᛲᛱᲀ.ᲇᛲᛲᛳ(i, i2, i3, pathInterpolator);
    }

    public final void ᛲᛲᛱᲀ(int i, int i2, int[] iArr) {
        ᛳᛵᲁᲈ r5;
        ᲈᛵᛷᛶ();
        ᛶᛷᛷᛶ();
        Trace.beginSection("RV Scroll");
        ᲈᛱᲁᛵ r0 = this.ᛱᲀᛲᲀ;
        ᲇᲀᛴᛸ(r0);
        ᛴᲁᛲᛱ r1 = this.ᲁᲈᲁᛶ;
        int i3 = i != 0 ? this.ᲁᛵᲀᛵ.ᛲᛸᛱᛷ(i, r1, r0) : 0;
        int i4 = i2 != 0 ? this.ᲁᛵᲀᛵ.ᲇᲀᛵᛴ(i2, r1, r0) : 0;
        Trace.endSection();
        ᛷᛴᛸ r2 = this.ᛷᲈᛸᲀ;
        int i5 = r2.ᲇᛸᛵᛶ();
        for (int i6 = 0; i6 < i5; i6++) {
            View view = r2.ᛸᛲᛵᲁ(i6);
            ᛳᛵᲁᲈ r6 = ᛵᛱᛲᛴ(view);
            if (r6 != null && (r5 = r6.ᲁᲈᲁᛶ) != null) {
                View view2 = r5.ᛶᛴᛵᲁ;
                int left = view.getLeft();
                int top = view.getTop();
                if (left != view2.getLeft() || top != view2.getTop()) {
                    view2.layout(left, top, view2.getWidth() + left, view2.getHeight() + top);
                }
            }
        }
        ᲀᛱᛶ(true);
        ᛸᛷᛶᛳ(false);
        if (iArr != null) {
            iArr[0] = i3;
            iArr[1] = i4;
        }
    }

    public final void ᛲᛲᛸᲈ(ᛳᛵᲁᲈ r6) {
        View view = r6.ᛶᛴᛵᲁ;
        boolean z = view.getParent() == this;
        this.ᲁᲈᲁᛶ.ᲁᲈᛳᛸ(ᛵᛱᛲᛴ(view));
        boolean z2 = r6.ᛷᲈᛸᲀ();
        ᛷᛴᛸ r5 = this.ᛷᲈᛸᲀ;
        if (z2) {
            r5.ᲈᛵᲇᛶ(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            r5.ᛶᛴᛵᲁ(view, -1, true);
            return;
        }
        int iIndexOfChild = r5.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.indexOfChild(view);
        if (iIndexOfChild < 0) {
            ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(view, "view is not a child, cannot hide ");
        } else {
            r5.ᲈᛵᲇᛶ.ᛸᛳᛱᛷ(iIndexOfChild);
            r5.ᛸᛳᛱᛷ(view);
        }
    }

    public final void ᛲᛴᲁᛷ() {
        if (!this.ᛳᲈᲁᛲ || this.ᲁᛱᲀᲈ) {
            Trace.beginSection("RV FullInvalidate");
            ᛸᛳᛶᲁ();
            Trace.endSection();
            return;
        }
        ᛲᲁᛴᲁ r0 = this.ᲀᛵᛵᲁ;
        if (r0.ᲀᛵᛵᲁ()) {
            int i = r0.ᛶᛴᛵᲁ;
            if ((i & 4) == 0 || (i & 11) != 0) {
                if (r0.ᲀᛵᛵᲁ()) {
                    Trace.beginSection("RV FullInvalidate");
                    ᛸᛳᛶᲁ();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection("RV PartialInvalidate");
            ᲈᛵᛷᛶ();
            ᛶᛷᛷᛶ();
            r0.ᲇᲈᛱᛵ();
            if (!this.ᲁᛵᛵᛶ) {
                ᛷᛴᛸ r1 = this.ᛷᲈᛸᲀ;
                int i2 = r1.ᲇᛸᛵᛶ();
                for (int i3 = 0; i3 < i2; i3++) {
                    ᛳᛵᲁᲈ r4 = ᛶᛲᲈᲈ(r1.ᛸᛲᛵᲁ(i3));
                    if (r4 != null && !r4.ᲇᲈᛱᛵ() && r4.ᲁᲈᛳᛸ()) {
                        ᛸᛳᛶᲁ();
                    }
                }
                r0.ᲇᛲᛲᛳ();
            }
            ᛸᛷᛶᛳ(true);
            ᲀᛱᛶ(true);
            Trace.endSection();
        }
    }

    public final void ᛲᲀᛳᛶ() {
        if (this.ᛶᛵ != null) {
            return;
        }
        ((ᛵᛸᛶᛴ) this.ᲇᛱᲈᛵ).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.ᛶᛵ = edgeEffect;
        if (this.ᛶᛲᲁᲀ) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void ᛲᲁᛷᛶ(ᛳᛵᲁᲈ r5, ᛸᛸᛳᛶ r6) {
        r5.ᛸᛳᛱᛷ &= -8193;
        boolean z = this.ᛱᲀᛲᲀ.ᲁᲈᲁᛶ;
        ᲇᛱᛳᛶ r1 = this.ᲁᲈᛳᛸ;
        if (z && r5.ᲁᲈᛳᛸ() && !r5.ᛸᛳᛱᛷ() && !r5.ᲇᲈᛱᛵ()) {
            this.ᛸᛳᛶᲁ.getClass();
            ((ᛴᛳᛵᛵ) r1.ᲁᲈᲁᛶ).ᛸᛲᛵᲁ(r5.ᲇᛲᛲᛳ, r5);
        }
        ᛶᲀᲈᛳ r4 = (ᛶᲀᲈᛳ) r1.ᛲᛲᛸᲈ;
        ᛷᛱᲀᛷ r0 = (ᛷᛱᲀᛷ) r4.get(r5);
        if (r0 == null) {
            r0 = ᛷᛱᲀᛷ.ᛶᛴᛵᲁ();
            r4.put(r5, r0);
        }
        r0.ᲈᛵᲇᛶ = r6;
        r0.ᛶᛴᛵᲁ |= 4;
    }

    public final void ᛳᛱᲈᛳ(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.ᛶᛷᛷᛶ) {
            int i = actionIndex == 0 ? 1 : 0;
            this.ᛶᛷᛷᛶ = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.ᲇᛳᛸᛱ = x;
            this.ᛳᛱᲈᛳ = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.ᛷᲇᛲᛷ = y;
            this.ᛷᲀᛸᛶ = y;
        }
    }

    public final boolean ᛳᛵᲀᛶ(EdgeEffect edgeEffect, int i, int i2) {
        if (i > 0) {
            return true;
        }
        float f = ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect) * i2;
        float fAbs = Math.abs(-i) * 0.35f;
        float f2 = this.ᛴᛱᛲᛵ * 0.015f;
        return ((float) (Math.exp(1.7362676463664735d * Math.log((double) (fAbs / f2))) * ((double) f2))) < f;
    }

    public final void ᛳᛶᲇᛵ(int i) {
        getScrollingChildHelper().ᲁᲈᲁᛶ(i);
    }

    public final void ᛳᲁᲇ(int i) {
        if (this.ᲁᛵᲀᛵ == null) {
            return;
        }
        setScrollState(2);
        this.ᲁᛵᲀᛵ.ᛲᛶᲀᲀ(i);
        awakenScrollBars();
    }

    public final void ᛳᲈᲁᛲ() {
        if (this.ᛴᛸᲁᛷ != null) {
            return;
        }
        ((ᛵᛸᛶᛴ) this.ᲇᛱᲈᛵ).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.ᛴᛸᲁᛷ = edgeEffect;
        if (this.ᛶᛲᲁᲀ) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final boolean ᛴᛸᲁᛷ() {
        return this.ᛵᛱᛲᛴ > 0;
    }

    public final ᛳᛵᲁᲈ ᛵᛱᛲᛴ(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return ᛶᛲᲈᲈ(view);
        }
        ᛶᲀᲁᛲ.ᛷᲈᛸᲀ("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final void ᛵᛵᛴ(int i) {
        if (this.ᲇᲀᛴᛸ) {
            return;
        }
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            r0.ᛱᛸᛷᲁ(this, i);
        }
    }

    public final void ᛵᛷᛶ(View view) {
        ᛶᛲᲈᲈ(view);
        ArrayList arrayList = this.ᛵᛸᛵᛴ;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ᲇᛷᛱᛴ r1 = (ᲇᛷᛱᛴ) this.ᛵᛸᛵᛴ.get(size);
                if (view == r1.ᲈᛴᛱᲇ) {
                    r1.ᲈᛴᛱᲇ = null;
                }
                ᛳᛵᲁᲈ r2 = r1.ᛸᛳᛶᲁ.ᛵᛱᛲᛴ(view);
                if (r2 != null) {
                    ᛳᛵᲁᲈ r4 = r1.ᲇᛲᛲᛳ;
                    if (r4 == null || r2 != r4) {
                        r1.ᛷᲈᛸᲀ(r2, false);
                        if (r1.ᛶᛴᛵᲁ.remove(r2.ᛶᛴᛵᲁ)) {
                            r1.ᛶᛲᲁᲀ.ᛶᛴᛵᲁ(r1.ᛸᛳᛶᲁ, r2);
                        }
                    } else {
                        r1.ᲇᲈᛱᛵ(null, 0);
                    }
                }
            }
        }
    }

    public final ᛳᛵᲁᲈ ᛵᛸᛵᛴ(int i) {
        ᛳᛵᲁᲈ r1 = null;
        if (this.ᲁᛱᲀᲈ) {
            return null;
        }
        ᛷᛴᛸ r0 = this.ᛷᲈᛸᲀ;
        int i2 = r0.ᲁᲈᲁᛶ();
        for (int i3 = 0; i3 < i2; i3++) {
            ᛳᛵᲁᲈ r4 = ᛶᛲᲈᲈ(r0.ᛲᛲᛸᲈ(i3));
            if (r4 != null && !r4.ᛸᛳᛱᛷ() && ᛷᲀᛴᛱ(r4) == i) {
                if (!r0.ᲇᛲᛲᛳ.contains(r4.ᛶᛴᛵᲁ)) {
                    return r4;
                }
                r1 = r4;
            }
        }
        return r1;
    }

    public final boolean ᛵᲇᛴᲇ(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().ᲇᛲᛲᛳ(i, i2, i3, iArr, iArr2);
    }

    public final void ᛶᛱᛳᛸ() {
        if (this.ᛳᲁᲇ != null) {
            return;
        }
        ((ᛵᛸᛶᛴ) this.ᲇᛱᲈᛵ).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.ᛳᲁᲇ = edgeEffect;
        if (this.ᛶᛲᲁᲀ) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void ᛶᛱᛸᛲ() {
        ᛷᛴᛸ r0 = this.ᛷᲈᛸᲀ;
        int i = r0.ᲁᲈᲁᛶ();
        for (int i2 = 0; i2 < i; i2++) {
            ((ᲈᲁᲀᲀ) r0.ᛲᛲᛸᲈ(i2).getLayoutParams()).ᲇᛲᛲᛳ = true;
        }
        ArrayList arrayList = this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ᲈᲁᲀᲀ r1 = (ᲈᲁᲀᲀ) ((ᛳᛵᲁᲈ) arrayList.get(i3)).ᛶᛴᛵᲁ.getLayoutParams();
            if (r1 != null) {
                r1.ᲇᛲᛲᛳ = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᛶᛱᲇᛶ(int i) {
        boolean z = this.ᲁᛵᲀᛵ.ᛸᛲᛵᲁ();
        int i2 = z;
        if (this.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ()) {
            i2 = (z ? 1 : 0) | 2;
        }
        getScrollingChildHelper().ᛲᛲᛸᲈ(i2, i);
    }

    public final void ᛶᛲᲁᲀ(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.ᲁᛳᛵᲀ;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.ᲁᛳᛵᲀ.onRelease();
            zIsFinished = this.ᲁᛳᛵᲀ.isFinished();
        }
        EdgeEffect edgeEffect2 = this.ᛴᛸᲁᛷ;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.ᛴᛸᲁᛷ.onRelease();
            zIsFinished |= this.ᛴᛸᲁᛷ.isFinished();
        }
        EdgeEffect edgeEffect3 = this.ᛶᛵ;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.ᛶᛵ.onRelease();
            zIsFinished |= this.ᛶᛵ.isFinished();
        }
        EdgeEffect edgeEffect4 = this.ᛳᲁᲇ;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.ᛳᲁᲇ.onRelease();
            zIsFinished |= this.ᛳᲁᲇ.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    public final boolean ᛶᛵ() {
        return !this.ᛳᲈᲁᛲ || this.ᲁᛱᲀᲈ || this.ᲀᛵᛵᲁ.ᲀᛵᛵᲁ();
    }

    public final void ᛶᛵᛵᛷ(int i) {
        if (this.ᲇᲀᛴᛸ) {
            return;
        }
        ᛸᛸᛶᲈ();
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            r0.ᛲᛶᲀᲀ(i);
            awakenScrollBars();
        }
    }

    public final void ᛶᛷᛷᛶ() {
        this.ᛵᛱᛲᛴ++;
    }

    public final int ᛷᲀᛴᛱ(ᛳᛵᲁᲈ r7) {
        if ((r7.ᛸᛳᛱᛷ & 524) == 0 && r7.ᛴᛱᛲᛵ()) {
            int i = r7.ᲇᛲᛲᛳ;
            ArrayList arrayList = (ArrayList) this.ᲀᛵᛵᲁ.ᲇᛲᛲᛳ;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ᲀᛴᛴᛷ r3 = (ᲀᛴᛴᛷ) arrayList.get(i2);
                byte b = r3.ᛶᛴᛵᲁ;
                if (b != 1) {
                    if (b == 2) {
                        int i3 = r3.ᲈᛵᲇᛶ;
                        if (i3 <= i) {
                            int i4 = r3.ᛸᛲᛵᲁ;
                            if (i3 + i4 <= i) {
                                i -= i4;
                            }
                        } else {
                            continue;
                        }
                    } else if (b == 8) {
                        int i5 = r3.ᲈᛵᲇᛶ;
                        if (i5 == i) {
                            i = r3.ᛸᛲᛵᲁ;
                        } else {
                            if (i5 < i) {
                                i--;
                            }
                            if (r3.ᛸᛲᛵᲁ <= i) {
                                i++;
                            }
                        }
                    }
                } else if (r3.ᲈᛵᲇᛶ <= i) {
                    i += r3.ᛸᛲᛵᲁ;
                }
            }
            return i;
        }
        return -1;
    }

    public final void ᛷᲀᛸᛶ() {
        if (this.ᛸᛸᛶᲈ || !this.ᛶᛱᛳᛸ) {
            return;
        }
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        postOnAnimation(this.ᲈᛲᛵᛶ);
        this.ᛸᛸᛶᲈ = true;
    }

    public final void ᛷᲇᛲᛷ(boolean z) {
        this.ᛷᲀᛴᛱ |= z;
        this.ᲁᛱᲀᲈ = true;
        ᛷᛴᛸ r7 = this.ᛷᲈᛸᲀ;
        int i = r7.ᲁᲈᲁᛶ();
        for (int i2 = 0; i2 < i; i2++) {
            ᛳᛵᲁᲈ r4 = ᛶᛲᲈᲈ(r7.ᛲᛲᛸᲈ(i2));
            if (r4 != null && !r4.ᲇᲈᛱᛵ()) {
                r4.ᛶᛴᛵᲁ(6);
            }
        }
        ᛶᛱᛸᛲ();
        ᛴᲁᛲᛱ r6 = this.ᲁᲈᲁᛶ;
        ArrayList arrayList = r6.ᲇᛲᛲᛳ;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ᛳᛵᲁᲈ r2 = (ᛳᛵᲁᲈ) arrayList.get(i3);
            if (r2 != null) {
                r2.ᛶᛴᛵᲁ(6);
                r2.ᛶᛴᛵᲁ(1024);
            }
        }
        r6.ᛴᛱᛲᛵ();
    }

    public final void ᛸᛲᛱᲀ(ᛱᛶᛶᛳ r3) {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 != null) {
            r0.ᲇᛲᛲᛳ("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.ᛵᲇᛴᲇ;
        arrayList.remove(r3);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        ᛶᛱᛸᛲ();
        requestLayout();
    }

    public final void ᛸᛲᲁᲀ(int i, int i2, boolean z) {
        int i3 = i + i2;
        ᛷᛴᛸ r5 = this.ᛷᲈᛸᲀ;
        int i4 = r5.ᲁᲈᲁᛶ();
        for (int i5 = 0; i5 < i4; i5++) {
            ᛳᛵᲁᲈ r13 = ᛶᛲᲈᲈ(r5.ᛲᛲᛸᲈ(i5));
            if (r13 != null && !r13.ᲇᲈᛱᛵ()) {
                int i6 = r13.ᲇᛲᛲᛳ;
                ᲈᛱᲁᛵ r15 = this.ᛱᲀᛲᲀ;
                if (i6 >= i3) {
                    if (ᲈᛳᲇᛸ) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i5 + " holder " + r13 + " now at position " + (r13.ᲇᛲᛲᛳ - i2));
                    }
                    r13.ᛶᛲᲁᲀ(-i2, z);
                    r15.ᛴᛱᛲᛵ = true;
                } else if (i6 >= i) {
                    if (ᲈᛳᲇᛸ) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i5 + " holder " + r13 + " now REMOVED");
                    }
                    r13.ᛶᛴᛵᲁ(8);
                    r13.ᛶᛲᲁᲀ(-i2, z);
                    r13.ᲇᛲᛲᛳ = i - 1;
                    r15.ᛴᛱᛲᛵ = true;
                }
            }
        }
        ᛴᲁᛲᛱ r6 = this.ᲁᲈᲁᛶ;
        ArrayList arrayList = r6.ᲇᛲᛲᛳ;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ᛳᛵᲁᲈ r8 = (ᛳᛵᲁᲈ) arrayList.get(size);
            if (r8 != null) {
                int i7 = r8.ᲇᛲᛲᛳ;
                if (i7 >= i3) {
                    if (ᲈᛳᲇᛸ) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove cached " + size + " holder " + r8 + " now at position " + (r8.ᲇᛲᛲᛳ - i2));
                    }
                    r8.ᛶᛲᲁᲀ(-i2, z);
                } else if (i7 >= i) {
                    r8.ᛶᛴᛵᲁ(8);
                    r6.ᛲᛲᛸᲈ(size);
                }
            }
        }
        requestLayout();
    }

    public final void ᛸᛳᛱᛷ(ᛳᲀᛳᛲ r2) {
        ArrayList arrayList = this.ᲈᛵᛷᛶ;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.ᲈᛵᛷᛶ = arrayList;
        }
        arrayList.add(r2);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x026a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0332  */
    /* JADX WARN: Code duplicated, block: B:154:0x0338  */
    /* JADX WARN: Code duplicated, block: B:157:0x0343  */
    /* JADX WARN: Code duplicated, block: B:159:0x0347  */
    /* JADX WARN: Code duplicated, block: B:162:0x034f  */
    /* JADX WARN: Code duplicated, block: B:164:0x0355  */
    /* JADX WARN: Code duplicated, block: B:167:0x035f A[LOOP:3: B:161:0x034d->B:167:0x035f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:170:0x036c  */
    /* JADX WARN: Code duplicated, block: B:172:0x0372  */
    /* JADX WARN: Code duplicated, block: B:175:0x037c A[LOOP:4: B:169:0x036a->B:175:0x037c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x0381  */
    /* JADX WARN: Code duplicated, block: B:201:0x0362 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0362 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x035d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x037f A[EDGE_INSN: B:205:0x037f->B:176:0x037f BREAK  A[LOOP:4: B:169:0x036a->B:175:0x037c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x037a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ᛸᛳᛶᲁ() {
        boolean z;
        int i;
        View viewFindViewById;
        int i2;
        int i3;
        int i4;
        int iMin;
        ᛳᛵᲁᲈ r4;
        View view;
        ᛳᛵᲁᲈ r9;
        View view2;
        ᛶᲀᲈᛳ r24;
        ᛸᛸᛳᛶ r8;
        int i5;
        boolean z2;
        boolean z3;
        if (this.ᛸᛳᛶᲁ == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.ᲁᛵᲀᛵ == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        ᲈᛱᲁᛵ r1 = this.ᛱᲀᛲᲀ;
        boolean z4 = false;
        r1.ᛸᛳᛱᛷ = false;
        boolean z5 = true;
        Object[] objArr = this.ᛲᛵᛱᛲ && !(this.ᛳᛷᲀᛵ == getWidth() && this.ᲈᛷᛵᛱ == getHeight());
        this.ᛳᛷᲀᛵ = 0;
        this.ᲈᛷᛵᛱ = 0;
        this.ᛲᛵᛱᛲ = false;
        if (r1.ᛸᛲᛵᲁ == 1) {
            ᲁᛵᲀᛵ();
            this.ᲁᛵᲀᛵ.ᛷᛵᲈᛱ(this);
            ᲈᛶᛱᛳ();
        } else {
            ᛲᲁᛴᲁ r6 = this.ᲀᛵᛵᲁ;
            if ((((ArrayList) r6.ᛸᛲᛵᲁ).isEmpty() || ((ArrayList) r6.ᲇᛲᛲᛳ).isEmpty()) && !objArr == true && this.ᲁᛵᲀᛵ.ᲁᛱᲇᛳ == getWidth() && this.ᲁᛵᲀᛵ.ᛲᛴᲁᛷ == getHeight()) {
                this.ᲁᛵᲀᛵ.ᛷᛵᲈᛱ(this);
            } else {
                this.ᲁᛵᲀᛵ.ᛷᛵᲈᛱ(this);
                ᲈᛶᛱᛳ();
            }
        }
        int i6 = 4;
        r1.ᛶᛴᛵᲁ(4);
        ᲈᛵᛷᛶ();
        ᛶᛷᛷᛶ();
        r1.ᛸᛲᛵᲁ = (byte) 1;
        boolean z6 = r1.ᲀᛵᛵᲁ;
        ᛷᛴᛸ r7 = this.ᛷᲈᛸᲀ;
        ᛴᲁᛲᛱ r10 = this.ᲁᲈᲁᛶ;
        ᲇᛱᛳᛶ r11 = this.ᲁᲈᛳᛸ;
        if (z6) {
            int i7 = r7.ᲇᛸᛵᛶ() - 1;
            while (i7 >= 0) {
                ᛳᛵᲁᲈ r12 = ᛶᛲᲈᲈ(r7.ᛸᛲᛵᲁ(i7));
                if (r12.ᲇᲈᛱᛵ()) {
                    z3 = z5;
                } else {
                    this.ᛸᛳᛶᲁ.getClass();
                    long j = r12.ᲇᛲᛲᛳ;
                    this.ᛶᛱᛸᛲ.getClass();
                    ᛸᛸᛳᛶ r14 = new ᛸᛸᛳᛶ();
                    r14.ᛶᛴᛵᲁ(r12);
                    ᛴᛳᛵᛵ r15 = (ᛴᛳᛵᛵ) r11.ᲁᲈᲁᛶ;
                    z3 = z5;
                    ᛶᲀᲈᛳ r5 = (ᛶᲀᲈᛳ) r11.ᛲᛲᛸᲈ;
                    ᛳᛵᲁᲈ r16 = (ᛳᛵᲁᲈ) r15.ᲈᛵᲇᛶ(j);
                    if (r16 == null || r16.ᲇᲈᛱᛵ()) {
                        r11.ᲈᛵᲇᛶ(r12, r14);
                    } else {
                        ᛷᛱᲀᛷ r13 = (ᛷᛱᲀᛷ) r5.get(r16);
                        boolean z7 = (r13 == null || (r13.ᛶᛴᛵᲁ & 1) == 0) ? z4 : z3;
                        ᛷᛱᲀᛷ r17 = (ᛷᛱᲀᛷ) r5.get(r12);
                        boolean z8 = (r17 == null || (r17.ᛶᛴᛵᲁ & 1) == 0) ? z4 : z3;
                        if (z7 && r16 == r12) {
                            r11.ᲈᛵᲇᛶ(r12, r14);
                        } else {
                            ᛸᛸᛳᛶ r3 = r11.ᛶᛵ(r16, i6);
                            r11.ᲈᛵᲇᛶ(r12, r14);
                            ᛸᛸᛳᛶ r18 = r11.ᛶᛵ(r12, 8);
                            if (r3 == null) {
                                int i8 = r7.ᲇᛸᛵᛶ();
                                for (int i9 = 0; i9 < i8; i9++) {
                                    ᛳᛵᲁᲈ r19 = ᛶᛲᲈᲈ(r7.ᛸᛲᛵᲁ(i9));
                                    if (r19 != r12) {
                                        this.ᛸᛳᛶᲁ.getClass();
                                        if (r19.ᲇᛲᛲᛳ == j) {
                                            throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + r19 + " \n View Holder 2:" + r12 + ᲁᛵᛵᛶ());
                                        }
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + r16 + " cannot be found but it is necessary for " + r12 + ᲁᛵᛵᛶ());
                            } else {
                                r16.ᛲᛴᲁᛷ(false);
                                if (z7) {
                                    ᛲᛲᛸᲈ(r16);
                                }
                                if (r16 != r12) {
                                    if (z8) {
                                        ᛲᛲᛸᲈ(r12);
                                    }
                                    r16.ᛲᛲᛸᲈ = r12;
                                    ᛲᛲᛸᲈ(r16);
                                    r10.ᲁᲈᛳᛸ(r16);
                                    r12.ᛲᛴᲁᛷ(false);
                                    r12.ᲁᲈᲁᛶ = r16;
                                }
                                if (this.ᛶᛱᛸᛲ.ᛶᛴᛵᲁ(r16, r12, r3, r18)) {
                                    ᛷᲀᛸᛶ();
                                }
                            }
                        }
                    }
                }
                i7--;
                z5 = z3;
                z4 = false;
                i6 = 4;
            }
            z = z5;
            ᛶᲀᲈᛳ r2 = (ᛶᲀᲈᛳ) r11.ᛲᛲᛸᲈ;
            int i10 = r2.ᲁᲈᲁᛶ - 1;
            while (i10 >= 0) {
                ᛳᛵᲁᲈ r20 = (ᛳᛵᲁᲈ) r2.ᛴᛱᛲᛵ(i10);
                ᛷᛱᲀᛷ r21 = (ᛷᛱᲀᛷ) r2.ᲁᲈᲁᛶ(i10);
                int i11 = r21.ᛶᛴᛵᲁ;
                int i12 = i11 & 3;
                ᲁᛱᛱᛲ r110 = this.ᛲᲈᛳᲀ;
                if (i12 == 3) {
                    ᛶᲇᛸᛵ r22 = r110.ᛶᛴᛵᲁ;
                    r22.ᲁᛵᲀᛵ.ᛶᛱᲇᛶ(r20.ᛶᛴᛵᲁ, r22.ᲁᲈᲁᛶ);
                } else if ((i11 & 1) != 0) {
                    ᛸᛸᛳᛶ r23 = r21.ᲈᛵᲇᛶ;
                    if (r23 == null) {
                        ᛶᲇᛸᛵ r25 = r110.ᛶᛴᛵᲁ;
                        r25.ᲁᛵᲀᛵ.ᛶᛱᲇᛶ(r20.ᛶᛴᛵᲁ, r25.ᲁᲈᲁᛶ);
                    } else {
                        r110.ᲈᛵᲇᛶ(r20, r23, r21.ᲇᛲᛲᛳ);
                    }
                } else if ((i11 & 14) == 14) {
                    r110.ᛶᛴᛵᲁ(r20, r21.ᲈᛵᲇᛶ, r21.ᲇᛲᛲᛳ);
                } else {
                    if ((i11 & 12) == 12) {
                        ᛸᛸᛳᛶ r26 = r21.ᲈᛵᲇᛶ;
                        ᛸᛸᛳᛶ r27 = r21.ᲇᛲᛲᛳ;
                        r110.getClass();
                        r20.ᛲᛴᲁᛷ(false);
                        ᛶᲇᛸᛵ r111 = r110.ᛶᛴᛵᲁ;
                        boolean z9 = r111.ᲁᛱᲀᲈ;
                        ᛸᛲᛸᲈ r112 = r111.ᛶᛱᛸᛲ;
                        if (!z9) {
                            ᛸᲇᲀᛲ r113 = (ᛸᲇᲀᛲ) r112;
                            r113.getClass();
                            int i13 = r26.ᛶᛴᛵᲁ;
                            int i14 = r27.ᛶᛴᛵᲁ;
                            if (i13 == i14) {
                                r24 = r2;
                                if (r26.ᲈᛵᲇᛶ == r27.ᲈᛵᲇᛶ) {
                                    r113.ᲇᛲᛲᛳ(r20);
                                    z2 = false;
                                }
                                if (z2) {
                                    r111.ᛷᲀᛸᛶ();
                                }
                            } else {
                                r24 = r2;
                            }
                            z2 = r113.ᛲᛲᛸᲈ(r20, i13, r26.ᲈᛵᲇᛶ, i14, r27.ᲈᛵᲇᛶ);
                            if (z2) {
                                r111.ᛷᲀᛸᛶ();
                            }
                        } else if (r112.ᛶᛴᛵᲁ(r20, r20, r26, r27)) {
                            r111.ᛷᲀᛸᛶ();
                        }
                        i5 = 0;
                        r8 = null;
                    } else {
                        r24 = r2;
                        if ((i11 & 4) != 0) {
                            r8 = null;
                            r110.ᲈᛵᲇᛶ(r20, r21.ᲈᛵᲇᛶ, null);
                        } else {
                            r8 = null;
                            if ((i11 & 8) != 0) {
                                r110.ᛶᛴᛵᲁ(r20, r21.ᲈᛵᲇᛶ, r21.ᲇᛲᛲᛳ);
                            }
                        }
                        i5 = 0;
                    }
                    r21.ᛶᛴᛵᲁ = i5;
                    r21.ᲈᛵᲇᛶ = r8;
                    r21.ᲇᛲᛲᛳ = r8;
                    ᛷᛱᲀᛷ.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ(r21);
                    i10--;
                    r2 = r24;
                }
                r24 = r2;
                i5 = 0;
                r8 = null;
                r21.ᛶᛴᛵᲁ = i5;
                r21.ᲈᛵᲇᛶ = r8;
                r21.ᲇᛲᛲᛳ = r8;
                ᛷᛱᲀᛷ.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ(r21);
                i10--;
                r2 = r24;
            }
        } else {
            z = true;
        }
        View view3 = null;
        this.ᲁᛵᲀᛵ.ᲈᛵᛷᛶ(r10);
        r1.ᲈᛵᲇᛶ = r1.ᲇᛸᛵᛶ;
        this.ᲁᛱᲀᲈ = false;
        this.ᛷᲀᛴᛱ = false;
        r1.ᲀᛵᛵᲁ = false;
        r1.ᛷᲈᛸᲀ = false;
        this.ᲁᛵᲀᛵ.ᛴᛱᛲᛵ = false;
        ArrayList arrayList = r10.ᲈᛵᲇᛶ;
        if (arrayList != null) {
            arrayList.clear();
        }
        ᛵᛷᲇᛶ r28 = this.ᲁᛵᲀᛵ;
        if (r28.ᛷᲈᛸᲀ) {
            r28.ᲀᛵᛵᲁ = 0;
            r28.ᛷᲈᛸᲀ = false;
            r10.ᛶᛲᲁᲀ();
        }
        this.ᲁᛵᲀᛵ.ᲇᛴᲈᲈ(r1);
        boolean z10 = z;
        ᲀᛱᛶ(z10);
        ᛸᛷᛶᛳ(false);
        ((ᛶᲀᲈᛳ) r11.ᛲᛲᛸᲈ).clear();
        ((ᛴᛳᛵᛵ) r11.ᲁᲈᲁᛶ).ᛶᛴᛵᲁ();
        int[] iArr = this.ᛲᛶᲀᲀ;
        int i15 = iArr[0];
        int i16 = iArr[z10 ? 1 : 0];
        ᲀᲈᛳᲁ(iArr);
        if (iArr[0] != i15 || iArr[z10 ? 1 : 0] != i16) {
            ᲈᛴᛱᲇ(0, 0);
        }
        if (this.ᲇᛴᲈᲈ && this.ᛸᛳᛶᲁ != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                if (r1.ᛶᛲᲁᲀ != -1) {
                    this.ᛸᛳᛶᲁ.getClass();
                }
                if (r7.ᲇᛸᛵᛶ() > 0) {
                    i2 = r1.ᲁᲈᛳᛸ;
                    if (i2 == -1) {
                        i2 = 0;
                    }
                    i3 = r1.ᲈᛵᲇᛶ();
                    i4 = i2;
                    while (true) {
                        if (i4 >= i3) {
                            r9 = ᛵᛸᛵᛴ(i4);
                            if (r9 != null) {
                                view2 = r9.ᛶᛴᛵᲁ;
                                if (view2.hasFocusable()) {
                                    view3 = view2;
                                } else {
                                    i4++;
                                }
                            }
                        }
                        for (iMin = Math.min(i3, i2) - 1; iMin >= 0; iMin--) {
                            r4 = ᛵᛸᛵᛴ(iMin);
                            if (r4 != null) {
                                break;
                                break;
                            }
                            view = r4.ᛶᛴᛵᲁ;
                            if (view.hasFocusable()) {
                                view3 = view;
                                break;
                            }
                        }
                    }
                }
                if (view3 != null) {
                    i = r1.ᲁᛱᲇᛳ;
                    if (i != -1) {
                        view3 = viewFindViewById;
                    }
                    view3.requestFocus();
                }
            } else if (r7.ᲇᛲᛲᛳ.contains(getFocusedChild())) {
                if (r1.ᛶᛲᲁᲀ != -1) {
                    this.ᛸᛳᛶᲁ.getClass();
                }
                if (r7.ᲇᛸᛵᛶ() > 0) {
                    i2 = r1.ᲁᲈᛳᛸ;
                    if (i2 == -1) {
                        i2 = 0;
                    }
                    i3 = r1.ᲈᛵᲇᛶ();
                    i4 = i2;
                    while (true) {
                        if (i4 >= i3) {
                            r9 = ᛵᛸᛵᛴ(i4);
                            if (r9 != null) {
                                view2 = r9.ᛶᛴᛵᲁ;
                                if (view2.hasFocusable()) {
                                    view3 = view2;
                                } else {
                                    i4++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            r4 = ᛵᛸᛵᛴ(iMin);
                            if (r4 != null) {
                                break;
                            }
                            view = r4.ᛶᛴᛵᲁ;
                            if (view.hasFocusable()) {
                                view3 = view;
                                break;
                            }
                        }
                    }
                }
                if (view3 != null) {
                    i = r1.ᲁᛱᲇᛳ;
                    if (i != -1 && (viewFindViewById = view3.findViewById(i)) != null && viewFindViewById.isFocusable()) {
                        view3 = viewFindViewById;
                    }
                    view3.requestFocus();
                }
            }
        }
        r1.ᛶᛲᲁᲀ = -1L;
        r1.ᲁᲈᛳᛸ = -1;
        r1.ᲁᛱᲇᛳ = -1;
    }

    public final void ᛸᛴᲈᛳ(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().ᛸᛲᛵᲁ(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public final void ᛸᛷᛶᛳ(boolean z) {
        int i = this.ᛲᲀᛳᛶ;
        if (i < 1) {
            if (ᛴᲀᛵᲈ) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.".concat(ᲁᛵᛵᛶ()));
                return;
            } else {
                this.ᛲᲀᛳᛶ = 1;
                i = 1;
            }
        }
        if (!z && !this.ᲇᲀᛴᛸ) {
            this.ᲁᛵᛵᛶ = false;
        }
        if (i == 1) {
            if (z && this.ᲁᛵᛵᛶ && !this.ᲇᲀᛴᛸ && this.ᲁᛵᲀᛵ != null && this.ᛸᛳᛶᲁ != null) {
                ᛸᛳᛶᲁ();
            }
            if (!this.ᲇᲀᛴᛸ) {
                this.ᲁᛵᛵᛶ = false;
            }
        }
        this.ᛲᲀᛳᛶ--;
    }

    public final void ᛸᛸᛶᲈ() {
        ᛸᛲᛷᲈ r2;
        setScrollState(0);
        ᛷᲇᛷᛵ r0 = this.ᛲᛲᛱᲀ;
        r0.ᲁᲈᛳᛸ.removeCallbacks(r0);
        r0.ᲁᲈᲁᛶ.abortAnimation();
        ᛵᛷᲇᛶ r3 = this.ᲁᛵᲀᛵ;
        if (r3 == null || (r2 = r3.ᲇᛸᛵᛶ) == null) {
            return;
        }
        r2.ᛲᛲᛸᲈ();
    }

    public final void ᛸᲀᲇᛲ(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.ᛲᛴᲁᛷ;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof ᲈᲁᲀᲀ) {
            ᲈᲁᲀᲀ r0 = (ᲈᲁᲀᲀ) layoutParams;
            if (!r0.ᲇᛲᛲᛳ) {
                Rect rect2 = r0.ᲈᛵᲇᛶ;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.ᲁᛵᲀᛵ.ᛳᛶᲇᛵ(this, view, this.ᛲᛴᲁᛷ, !this.ᛳᲈᲁᛲ, view2 == null);
    }

    public final int ᛸᲁᲈᲀ(int i, float f) {
        float height = f / getHeight();
        float width = i / getWidth();
        EdgeEffect edgeEffect = this.ᲁᛳᛵᲀ;
        float f2 = 0.0f;
        if (edgeEffect == null || ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.ᛴᛸᲁᛷ;
            if (edgeEffect2 != null && ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect2) != 0.0f) {
                boolean zCanScrollHorizontally = canScrollHorizontally(1);
                EdgeEffect edgeEffect3 = this.ᛴᛸᲁᛷ;
                if (zCanScrollHorizontally) {
                    edgeEffect3.onRelease();
                } else {
                    float f3 = ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect3, width, height);
                    if (ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(this.ᛴᛸᲁᛷ) == 0.0f) {
                        this.ᛴᛸᲁᛷ.onRelease();
                    }
                    f2 = f3;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollHorizontally2 = canScrollHorizontally(-1);
            EdgeEffect edgeEffect4 = this.ᲁᛳᛵᲀ;
            if (zCanScrollHorizontally2) {
                edgeEffect4.onRelease();
            } else {
                float f4 = -ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect4, -width, 1.0f - height);
                if (ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(this.ᲁᛳᛵᲀ) == 0.0f) {
                    this.ᲁᛳᛵᲀ.onRelease();
                }
                f2 = f4;
            }
            invalidate();
        }
        return Math.round(f2 * getWidth());
    }

    public final void ᲀᛱᛶ(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.ᛵᛱᛲᛴ - 1;
        this.ᛵᛱᛲᛴ = i2;
        if (i2 < 1) {
            if (ᛴᲀᛵᲈ && i2 < 0) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("layout or scroll counter cannot go below zero.Some calls are not matching".concat(ᲁᛵᛵᛶ()));
                return;
            }
            this.ᛵᛱᛲᛴ = 0;
            if (z) {
                int i3 = this.ᲇᛵᲀᛷ;
                this.ᲇᛵᲀᛷ = 0;
                if (i3 != 0 && (accessibilityManager = this.ᛶᲈᛸ) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.ᛵᲈᛲᛴ;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ᛳᛵᲁᲈ r1 = (ᛳᛵᲁᲈ) arrayList.get(size);
                    if (r1.ᛶᛴᛵᲁ.getParent() == this && !r1.ᲇᲈᛱᛵ() && (i = r1.ᲇᲈᛱᛵ) != -1) {
                        r1.ᛶᛴᛵᲁ.setImportantForAccessibility(i);
                        r1.ᲇᲈᛱᛵ = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void ᲀᛵᛵᲁ(String str) {
        if (!ᛴᛸᲁᛷ()) {
            if (this.ᛶᛲᲈᲈ > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(ᲁᛵᛵᛶ()));
            }
        } else if (str == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(ᲁᛵᛵᛶ()));
        } else {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(str);
        }
    }

    public final void ᲀᛷᛲᲈ() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.ᲁᛳᛵᲀ;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.ᲁᛳᛵᲀ.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.ᛶᛵ;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.ᛶᛵ.isFinished();
        }
        EdgeEffect edgeEffect3 = this.ᛴᛸᲁᛷ;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.ᛴᛸᲁᛷ.isFinished();
        }
        EdgeEffect edgeEffect4 = this.ᛳᲁᲇ;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.ᛳᲁᲇ.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    public final void ᲀᲈᛳᲁ(int[] iArr) {
        ᛷᛴᛸ r8 = this.ᛷᲈᛸᲀ;
        int i = r8.ᲇᛸᛵᛶ();
        if (i == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < i; i4++) {
            ᛳᛵᲁᲈ r6 = ᛶᛲᲈᲈ(r8.ᛸᛲᛵᲁ(i4));
            if (!r6.ᲇᲈᛱᛵ()) {
                int i5 = r6.ᛸᛲᛵᲁ();
                if (i5 < i2) {
                    i2 = i5;
                }
                if (i5 > i3) {
                    i3 = i5;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015a  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:152:0x0207  */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:75:0x0101  */
    /* JADX WARN: Code duplicated, block: B:77:0x010b  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r1 == 0) goto L154;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean ᲁᛱᲀᲈ(int i, int i2, int i3, int i4) {
        int iMax;
        int i5;
        ᛷᲇᛷᛵ r10;
        float f;
        float f2;
        boolean z;
        ᛸᲀᲁᛴ r1;
        boolean z2;
        boolean z3;
        boolean z4;
        ᛵᛷᲇᛶ layoutManager;
        int minFlingVelocity;
        boolean z5;
        int i6;
        ᛵᛴᛸᛴ r2;
        Object[] objArr;
        int i7;
        PointF pointF;
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        ᛵᛷᲇᛶ r3 = this.ᲁᛵᲀᛵ;
        if (r3 == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (!this.ᲇᲀᛴᛸ) {
            boolean z6 = r3.ᛸᛲᛵᲁ();
            boolean z7 = this.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ();
            int i8 = (!z6 || Math.abs(i) < i3) ? 0 : i;
            int iMax2 = (!z7 || Math.abs(i2) < i3) ? 0 : i2;
            if (i8 != 0) {
                EdgeEffect edgeEffect3 = this.ᲁᛳᛵᲀ;
                if (edgeEffect3 == null || ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect3) == 0.0f) {
                    EdgeEffect edgeEffect4 = this.ᛴᛸᲁᛷ;
                    if (edgeEffect4 != null && ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect4) != 0.0f) {
                        if (ᛳᛵᲀᛶ(this.ᛴᛸᲁᛷ, i8, getWidth())) {
                            this.ᛴᛸᲁᛷ.onAbsorb(i8);
                            i8 = 0;
                        }
                    }
                    if (iMax2 == 0) {
                        i5 = iMax2;
                        iMax2 = 0;
                    } else {
                        edgeEffect = this.ᛶᛵ;
                        if (edgeEffect != null || ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect) == 0.0f) {
                            edgeEffect2 = this.ᛳᲁᲇ;
                            if (edgeEffect2 != null || ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect2) == 0.0f) {
                                i5 = iMax2;
                                iMax2 = 0;
                            } else if (ᛳᛵᲀᛶ(this.ᛳᲁᲇ, iMax2, getHeight())) {
                                this.ᛳᲁᲇ.onAbsorb(iMax2);
                                iMax2 = 0;
                            }
                        } else {
                            int i9 = -iMax2;
                            if (ᛳᛵᲀᛶ(this.ᛶᛵ, i9, getHeight())) {
                                this.ᛶᛵ.onAbsorb(i9);
                                iMax2 = 0;
                            }
                        }
                        i5 = 0;
                    }
                    r10 = this.ᛲᛲᛱᲀ;
                    if (iMax == 0 || iMax2 != 0) {
                        int i10 = -i4;
                        iMax = Math.max(i10, Math.min(iMax, i4));
                        iMax2 = Math.max(i10, Math.min(iMax2, i4));
                        ᛶᛱᲇᛶ(1);
                        r10.ᛶᛴᛵᲁ(iMax, iMax2);
                    }
                    if (i8 == 0 || i5 != 0) {
                        f = i8;
                        f2 = i5;
                        if (!dispatchNestedPreFling(f, f2)) {
                            if (!z6 || z7) {
                                z = true;
                            } else {
                                z = false;
                            }
                            dispatchNestedFling(f, f2, z);
                            r1 = this.ᲀᛷᛲᲈ;
                            if (r1 != null) {
                                ᲇᛶᛳᲀ r4 = (ᲇᛶᛳᲀ) r1;
                                layoutManager = r4.ᛶᛴᛵᲁ.getLayoutManager();
                                if (layoutManager != 0 || r4.ᛶᛴᛵᲁ.getAdapter() == null || ((Math.abs(i5) <= (minFlingVelocity = r4.ᛶᛴᛵᲁ.getMinFlingVelocity()) && Math.abs(i8) <= minFlingVelocity) || !((z5 = layoutManager instanceof ᛷᛱᛴᛲ)))) {
                                    z2 = z;
                                    z3 = false;
                                    z4 = true;
                                } else {
                                    View view = null;
                                    ᛴᛴᛸᛱ r13 = !z5 ? null : new ᛴᛴᛸᛱ(r4, r4.ᛶᛴᛵᲁ.getContext());
                                    if (r13 != null) {
                                        int i11 = layoutManager.ᛱᛸᛷᛸ();
                                        if (i11 == 0) {
                                            z2 = z;
                                            z3 = false;
                                            z4 = true;
                                            i6 = -1;
                                        } else {
                                            if (layoutManager.ᲇᛸᛵᛶ()) {
                                                r2 = r4.ᛴᛱᛲᛵ(layoutManager);
                                            } else {
                                                r2 = layoutManager.ᛸᛲᛵᲁ() ? r4.ᲇᛸᛵᛶ(layoutManager) : null;
                                            }
                                            if (r2 == null) {
                                                z2 = z;
                                                z3 = false;
                                                z4 = true;
                                            } else {
                                                z3 = false;
                                                int i12 = layoutManager.ᛸᛴᲈᛳ();
                                                z4 = true;
                                                int i13 = 0;
                                                int i14 = Integer.MIN_VALUE;
                                                int i15 = Integer.MAX_VALUE;
                                                View view2 = null;
                                                while (true) {
                                                    z2 = z;
                                                    if (i13 >= i12) {
                                                        break;
                                                    }
                                                    View view3 = layoutManager.ᛵᲇᛴᲇ(i13);
                                                    int i16 = i12;
                                                    if (view3 != null) {
                                                        int i17 = ᲇᛶᛳᲀ.ᲇᛲᛲᛳ(view3, r2);
                                                        if (i17 <= 0 && i17 > i14) {
                                                            view2 = view3;
                                                            i14 = i17;
                                                        }
                                                        if (i17 >= 0 && i17 < i15) {
                                                            view = view3;
                                                            i15 = i17;
                                                        }
                                                    }
                                                    i13++;
                                                    z = z2;
                                                    i12 = i16;
                                                }
                                                Object[] objArr2 = !layoutManager.ᛸᛲᛵᲁ() ? i5 <= 0 : i8 <= 0;
                                                if (objArr2 == true) {
                                                    if (view != null) {
                                                        i6 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view);
                                                    } else {
                                                        view = view2;
                                                        if (view != null) {
                                                            int i18 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view);
                                                            int i19 = layoutManager.ᛱᛸᛷᛸ();
                                                            if (z5 || (pointF = ((ᛷᛱᛴᛲ) layoutManager).ᛶᛴᛵᲁ(i19 - 1)) == null || (pointF.x >= 0.0f && pointF.y >= 0.0f)) {
                                                                objArr = false;
                                                            } else {
                                                                objArr = true;
                                                            }
                                                            if (objArr == objArr2) {
                                                                i7 = -1;
                                                            } else {
                                                                i7 = 1;
                                                            }
                                                            i6 = i7 + i18;
                                                            if (i6 >= 0 || i6 >= i11) {
                                                            }
                                                        }
                                                    }
                                                } else if (view2 != null) {
                                                    i6 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2);
                                                } else if (view != null) {
                                                    int i110 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view);
                                                    int i111 = layoutManager.ᛱᛸᛷᛸ();
                                                    if (z5) {
                                                        objArr = false;
                                                    } else {
                                                        objArr = false;
                                                    }
                                                    if (objArr == objArr2) {
                                                        i7 = -1;
                                                    } else {
                                                        i7 = 1;
                                                    }
                                                    i6 = i7 + i110;
                                                    if (i6 >= 0) {
                                                    }
                                                }
                                            }
                                            i6 = -1;
                                        }
                                        if (i6 != -1) {
                                            r13.ᛶᛴᛵᲁ = i6;
                                            layoutManager.ᛲᲈᛳᲀ(r13);
                                            return z4;
                                        }
                                    } else {
                                        z2 = z;
                                        z3 = false;
                                        z4 = true;
                                    }
                                }
                            } else {
                                z2 = z;
                                z3 = false;
                                z4 = true;
                            }
                            if (!z2) {
                                return z3;
                            }
                            boolean z8 = z4;
                            ᛶᛱᲇᛶ(z8 ? 1 : 0);
                            int i20 = -i4;
                            r10.ᛶᛴᛵᲁ(Math.max(i20, Math.min(i8, i4)), Math.max(i20, Math.min(i5, i4)));
                            return z8;
                        }
                    } else if (iMax != 0 || iMax2 != 0) {
                        return true;
                    }
                } else {
                    int i21 = -i8;
                    if (ᛳᛵᲀᛶ(this.ᲁᛳᛵᲀ, i21, getWidth())) {
                        this.ᲁᛳᛵᲀ.onAbsorb(i21);
                        i8 = 0;
                    }
                }
                iMax = i8;
                i8 = 0;
                if (iMax2 == 0) {
                    i5 = iMax2;
                    iMax2 = 0;
                } else {
                    edgeEffect = this.ᛶᛵ;
                    if (edgeEffect != null) {
                        edgeEffect2 = this.ᛳᲁᲇ;
                        if (edgeEffect2 != null) {
                        }
                        i5 = iMax2;
                        iMax2 = 0;
                    } else {
                        edgeEffect2 = this.ᛳᲁᲇ;
                        if (edgeEffect2 != null) {
                        }
                        i5 = iMax2;
                        iMax2 = 0;
                    }
                }
                r10 = this.ᛲᛲᛱᲀ;
                if (iMax == 0) {
                    int i112 = -i4;
                    iMax = Math.max(i112, Math.min(iMax, i4));
                    iMax2 = Math.max(i112, Math.min(iMax2, i4));
                    ᛶᛱᲇᛶ(1);
                    r10.ᛶᛴᛵᲁ(iMax, iMax2);
                } else {
                    int i113 = -i4;
                    iMax = Math.max(i113, Math.min(iMax, i4));
                    iMax2 = Math.max(i113, Math.min(iMax2, i4));
                    ᛶᛱᲇᛶ(1);
                    r10.ᛶᛴᛵᲁ(iMax, iMax2);
                }
                if (i8 == 0) {
                    f = i8;
                    f2 = i5;
                    if (!dispatchNestedPreFling(f, f2)) {
                        if (z6) {
                            z = true;
                        } else {
                            z = true;
                        }
                        dispatchNestedFling(f, f2, z);
                        r1 = this.ᲀᛷᛲᲈ;
                        if (r1 != null) {
                            ᲇᛶᛳᲀ r5 = (ᲇᛶᛳᲀ) r1;
                            layoutManager = r5.ᛶᛴᛵᲁ.getLayoutManager();
                            if (layoutManager != 0) {
                                z2 = z;
                                z3 = false;
                                z4 = true;
                            } else {
                                z2 = z;
                                z3 = false;
                                z4 = true;
                            }
                        } else {
                            z2 = z;
                            z3 = false;
                            z4 = true;
                        }
                        if (!z2) {
                            return z3;
                        }
                        boolean z9 = z4;
                        ᛶᛱᲇᛶ(z9 ? 1 : 0);
                        int i22 = -i4;
                        r10.ᛶᛴᛵᲁ(Math.max(i22, Math.min(i8, i4)), Math.max(i22, Math.min(i5, i4)));
                        return z9;
                    }
                } else {
                    f = i8;
                    f2 = i5;
                    if (!dispatchNestedPreFling(f, f2)) {
                        if (z6) {
                            z = true;
                        } else {
                            z = true;
                        }
                        dispatchNestedFling(f, f2, z);
                        r1 = this.ᲀᛷᛲᲈ;
                        if (r1 != null) {
                            ᲇᛶᛳᲀ r6 = (ᲇᛶᛳᲀ) r1;
                            layoutManager = r6.ᛶᛴᛵᲁ.getLayoutManager();
                            if (layoutManager != 0) {
                                z2 = z;
                                z3 = false;
                                z4 = true;
                            } else {
                                z2 = z;
                                z3 = false;
                                z4 = true;
                            }
                        } else {
                            z2 = z;
                            z3 = false;
                            z4 = true;
                        }
                        if (!z2) {
                            return z3;
                        }
                        boolean z10 = z4;
                        ᛶᛱᲇᛶ(z10 ? 1 : 0);
                        int i23 = -i4;
                        r10.ᛶᛴᛵᲁ(Math.max(i23, Math.min(i8, i4)), Math.max(i23, Math.min(i5, i4)));
                        return z10;
                    }
                }
            }
            iMax = 0;
            if (iMax2 == 0) {
                i5 = iMax2;
                iMax2 = 0;
            } else {
                edgeEffect = this.ᛶᛵ;
                if (edgeEffect != null) {
                    edgeEffect2 = this.ᛳᲁᲇ;
                    if (edgeEffect2 != null) {
                    }
                    i5 = iMax2;
                    iMax2 = 0;
                } else {
                    edgeEffect2 = this.ᛳᲁᲇ;
                    if (edgeEffect2 != null) {
                    }
                    i5 = iMax2;
                    iMax2 = 0;
                }
            }
            r10 = this.ᛲᛲᛱᲀ;
            if (iMax == 0) {
                int i114 = -i4;
                iMax = Math.max(i114, Math.min(iMax, i4));
                iMax2 = Math.max(i114, Math.min(iMax2, i4));
                ᛶᛱᲇᛶ(1);
                r10.ᛶᛴᛵᲁ(iMax, iMax2);
            } else {
                int i115 = -i4;
                iMax = Math.max(i115, Math.min(iMax, i4));
                iMax2 = Math.max(i115, Math.min(iMax2, i4));
                ᛶᛱᲇᛶ(1);
                r10.ᛶᛴᛵᲁ(iMax, iMax2);
            }
            if (i8 == 0) {
                f = i8;
                f2 = i5;
                if (!dispatchNestedPreFling(f, f2)) {
                    if (z6) {
                        z = true;
                    } else {
                        z = true;
                    }
                    dispatchNestedFling(f, f2, z);
                    r1 = this.ᲀᛷᛲᲈ;
                    if (r1 != null) {
                        ᲇᛶᛳᲀ r7 = (ᲇᛶᛳᲀ) r1;
                        layoutManager = r7.ᛶᛴᛵᲁ.getLayoutManager();
                        if (layoutManager != 0) {
                            z2 = z;
                            z3 = false;
                            z4 = true;
                        } else {
                            z2 = z;
                            z3 = false;
                            z4 = true;
                        }
                    } else {
                        z2 = z;
                        z3 = false;
                        z4 = true;
                    }
                    if (!z2) {
                        return z3;
                    }
                    boolean z11 = z4;
                    ᛶᛱᲇᛶ(z11 ? 1 : 0);
                    int i24 = -i4;
                    r10.ᛶᛴᛵᲁ(Math.max(i24, Math.min(i8, i4)), Math.max(i24, Math.min(i5, i4)));
                    return z11;
                }
            } else {
                f = i8;
                f2 = i5;
                if (!dispatchNestedPreFling(f, f2)) {
                    if (z6) {
                        z = true;
                    } else {
                        z = true;
                    }
                    dispatchNestedFling(f, f2, z);
                    r1 = this.ᲀᛷᛲᲈ;
                    if (r1 != null) {
                        ᲇᛶᛳᲀ r8 = (ᲇᛶᛳᲀ) r1;
                        layoutManager = r8.ᛶᛴᛵᲁ.getLayoutManager();
                        if (layoutManager != 0) {
                            z2 = z;
                            z3 = false;
                            z4 = true;
                        } else {
                            z2 = z;
                            z3 = false;
                            z4 = true;
                        }
                    } else {
                        z2 = z;
                        z3 = false;
                        z4 = true;
                    }
                    if (!z2) {
                        return z3;
                    }
                    boolean z12 = z4;
                    ᛶᛱᲇᛶ(z12 ? 1 : 0);
                    int i25 = -i4;
                    r10.ᛶᛴᛵᲁ(Math.max(i25, Math.min(i8, i4)), Math.max(i25, Math.min(i5, i4)));
                    return z12;
                }
            }
        }
        return false;
    }

    public final Rect ᲁᛳᛵᲀ(View view) {
        ᲈᲁᲀᲀ r0 = (ᲈᲁᲀᲀ) view.getLayoutParams();
        boolean z = r0.ᲇᛲᛲᛳ;
        Rect rect = r0.ᲈᛵᲇᛶ;
        if (!z || (this.ᛱᲀᛲᲀ.ᛲᛲᛸᲈ && (r0.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ() || r0.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.ᛵᲇᛴᲇ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.ᛲᛴᲁᛷ;
            rect2.set(0, 0, 0, 0);
            ((ᛱᛶᛶᛳ) arrayList.get(i)).ᛸᛲᛵᲁ(rect2, view);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        r0.ᲇᛲᛲᛳ = false;
        return rect;
    }

    public final String ᲁᛵᛵᛶ() {
        return " " + super.toString() + ", adapter:" + this.ᛸᛳᛶᲁ + ", layout:" + this.ᲁᛵᲀᛵ + ", context:" + getContext();
    }

    public final void ᲁᛵᲀᛵ() {
        ᛷᛱᲀᛷ r8;
        View view;
        ᲈᛱᲁᛵ r0 = this.ᛱᲀᛲᲀ;
        r0.ᛶᛴᛵᲁ(1);
        ᲇᲀᛴᛸ(r0);
        r0.ᛸᛳᛱᛷ = false;
        ᲈᛵᛷᛶ();
        ᲇᛱᛳᛶ r3 = this.ᲁᲈᛳᛸ;
        ᛶᲀᲈᛳ r4 = (ᛶᲀᲈᛳ) r3.ᛲᛲᛸᲈ;
        ᛶᲀᲈᛳ r5 = (ᛶᲀᲈᛳ) r3.ᛲᛲᛸᲈ;
        r4.clear();
        ᛴᛳᛵᛵ r6 = (ᛴᛳᛵᛵ) r3.ᲁᲈᲁᛶ;
        r6.ᛶᛴᛵᲁ();
        ᛶᛷᛷᛶ();
        ᲇᛳᛸᛱ();
        ᛳᛵᲁᲈ r7 = null;
        View focusedChild = (this.ᲇᛴᲈᲈ && hasFocus() && this.ᛸᛳᛶᲁ != null) ? getFocusedChild() : null;
        if (focusedChild != null && (view = ᛱᛸᛷᛸ(focusedChild)) != null) {
            r7 = ᛵᛱᛲᛴ(view);
        }
        if (r7 == null) {
            r0.ᛶᛲᲁᲀ = -1L;
            r0.ᲁᲈᛳᛸ = -1;
            r0.ᲁᛱᲇᛳ = -1;
        } else {
            this.ᛸᛳᛶᲁ.getClass();
            r0.ᛶᛲᲁᲀ = -1L;
            r0.ᲁᲈᛳᛸ = this.ᲁᛱᲀᲈ ? -1 : r7.ᛸᛳᛱᛷ() ? r7.ᛸᛲᛵᲁ : r7.ᲈᛵᲇᛶ();
            View focusedChild2 = r7.ᛶᛴᛵᲁ;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            r0.ᲁᛱᲇᛳ = id;
        }
        r0.ᲁᲈᲁᛶ = r0.ᲀᛵᛵᲁ && this.ᛸᛷᛶᛳ;
        this.ᛸᛷᛶᛳ = false;
        this.ᛶᛱᲇᛶ = false;
        r0.ᛲᛲᛸᲈ = r0.ᛷᲈᛸᲀ;
        r0.ᲇᛸᛵᛶ = this.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ();
        ᲀᲈᛳᲁ(this.ᛲᛶᲀᲀ);
        boolean z = r0.ᲀᛵᛵᲁ;
        ᛷᛴᛸ r9 = this.ᛷᲈᛸᲀ;
        if (z) {
            int i = r9.ᲇᛸᛵᛶ();
            for (int i2 = 0; i2 < i; i2++) {
                ᛳᛵᲁᲈ r10 = ᛶᛲᲈᲈ(r9.ᛸᛲᛵᲁ(i2));
                if (!r10.ᲇᲈᛱᛵ()) {
                    if (r10.ᛲᛲᛸᲈ()) {
                        this.ᛸᛳᛶᲁ.getClass();
                    } else {
                        ᛸᛲᛸᲈ r11 = this.ᛶᛱᛸᛲ;
                        ᛸᛲᛸᲈ.ᲈᛵᲇᛶ(r10);
                        r10.ᲇᛸᛵᛶ();
                        r11.getClass();
                        ᛸᛸᛳᛶ r12 = new ᛸᛸᛳᛶ();
                        r12.ᛶᛴᛵᲁ(r10);
                        ᛷᛱᲀᛷ r13 = (ᛷᛱᲀᛷ) r5.get(r10);
                        if (r13 == null) {
                            r13 = ᛷᛱᲀᛷ.ᛶᛴᛵᲁ();
                            r5.put(r10, r13);
                        }
                        r13.ᲈᛵᲇᛶ = r12;
                        r13.ᛶᛴᛵᲁ |= 4;
                        if (r0.ᲁᲈᲁᛶ && r10.ᲁᲈᛳᛸ() && !r10.ᛸᛳᛱᛷ() && !r10.ᲇᲈᛱᛵ() && !r10.ᛲᛲᛸᲈ()) {
                            this.ᛸᛳᛶᲁ.getClass();
                            r6.ᛸᛲᛵᲁ(r10.ᲇᛲᛲᛳ, r10);
                        }
                    }
                }
            }
        }
        if (r0.ᛷᲈᛸᲀ) {
            int i3 = r9.ᲁᲈᲁᛶ();
            for (int i4 = 0; i4 < i3; i4++) {
                ᛳᛵᲁᲈ r14 = ᛶᛲᲈᲈ(r9.ᛲᛲᛸᲈ(i4));
                if (ᛴᲀᛵᲈ && r14.ᲇᛲᛲᛳ == -1 && !r14.ᛸᛳᛱᛷ()) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("view holder cannot have position -1 unless it is removed".concat(ᲁᛵᛵᛶ()));
                    return;
                }
                if (!r14.ᲇᲈᛱᛵ() && r14.ᛸᛲᛵᲁ == -1) {
                    r14.ᛸᛲᛵᲁ = r14.ᲇᛲᛲᛳ;
                }
            }
            boolean z2 = r0.ᛴᛱᛲᛵ;
            r0.ᛴᛱᛲᛵ = false;
            this.ᲁᛵᲀᛵ.ᛸᲀᲇᛲ(this.ᲁᲈᲁᛶ, r0);
            r0.ᛴᛱᛲᛵ = z2;
            for (int i5 = 0; i5 < r9.ᲇᛸᛵᛶ(); i5++) {
                ᛳᛵᲁᲈ r15 = ᛶᛲᲈᲈ(r9.ᛸᛲᛵᲁ(i5));
                if (!r15.ᲇᲈᛱᛵ() && ((r8 = (ᛷᛱᲀᛷ) r5.get(r15)) == null || (r8.ᛶᛴᛵᲁ & 4) == 0)) {
                    ᛸᛲᛸᲈ.ᲈᛵᲇᛶ(r15);
                    boolean z3 = (r15.ᛸᛳᛱᛷ & 8192) != 0;
                    ᛸᛲᛸᲈ r16 = this.ᛶᛱᛸᛲ;
                    r15.ᲇᛸᛵᛶ();
                    r16.getClass();
                    ᛸᛸᛳᛶ r17 = new ᛸᛸᛳᛶ();
                    r17.ᛶᛴᛵᲁ(r15);
                    if (z3) {
                        ᛲᲁᛷᛶ(r15, r17);
                    } else {
                        ᛷᛱᲀᛷ r18 = (ᛷᛱᲀᛷ) r5.get(r15);
                        if (r18 == null) {
                            r18 = ᛷᛱᲀᛷ.ᛶᛴᛵᲁ();
                            r5.put(r15, r18);
                        }
                        r18.ᛶᛴᛵᲁ |= 2;
                        r18.ᲈᛵᲇᛶ = r17;
                    }
                }
            }
            ᲁᲈᛳᛸ();
        } else {
            ᲁᲈᛳᛸ();
        }
        ᲀᛱᛶ(true);
        ᛸᛷᛶᛳ(false);
        r0.ᛸᛲᛵᲁ = (byte) 2;
    }

    public final void ᲁᲈᛳᛸ() {
        ᛷᛴᛸ r0 = this.ᛷᲈᛸᲀ;
        int i = r0.ᲁᲈᲁᛶ();
        for (int i2 = 0; i2 < i; i2++) {
            ᛳᛵᲁᲈ r5 = ᛶᛲᲈᲈ(r0.ᛲᛲᛸᲈ(i2));
            if (!r5.ᲇᲈᛱᛵ()) {
                r5.ᛸᛲᛵᲁ = -1;
                r5.ᛴᛱᛲᛵ = -1;
            }
        }
        ᛴᲁᛲᛱ r7 = this.ᲁᲈᲁᛶ;
        ArrayList arrayList = r7.ᛶᛴᛵᲁ;
        ArrayList arrayList2 = r7.ᲇᛲᛲᛳ;
        int size = arrayList2.size();
        for (int i3 = 0; i3 < size; i3++) {
            ᛳᛵᲁᲈ r6 = (ᛳᛵᲁᲈ) arrayList2.get(i3);
            r6.ᛸᛲᛵᲁ = -1;
            r6.ᛴᛱᛲᛵ = -1;
        }
        int size2 = arrayList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ᛳᛵᲁᲈ r8 = (ᛳᛵᲁᲈ) arrayList.get(i4);
            r8.ᛸᛲᛵᲁ = -1;
            r8.ᛴᛱᛲᛵ = -1;
        }
        ArrayList arrayList3 = r7.ᲈᛵᲇᛶ;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ᛳᛵᲁᲈ r1 = (ᛳᛵᲁᲈ) r7.ᲈᛵᲇᛶ.get(i5);
                r1.ᛸᛲᛵᲁ = -1;
                r1.ᛴᛱᛲᛵ = -1;
            }
        }
    }

    public final void ᲁᲈᲁᛶ(ᛱᛶᛶᛳ r3) {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 != null) {
            r0.ᲇᛲᛲᛳ("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.ᛵᲇᛴᲇ;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(r3);
        ᛶᛱᛸᛲ();
        requestLayout();
    }

    public final void ᲇᛳᛸᛱ() {
        boolean z;
        boolean z2;
        boolean z3 = this.ᲁᛱᲀᲈ;
        ᛲᲁᛴᲁ r1 = this.ᲀᛵᛵᲁ;
        boolean z4 = false;
        if (z3) {
            r1.ᛵᛷᛶ((ArrayList) r1.ᲇᛲᛲᛳ);
            r1.ᛵᛷᛶ((ArrayList) r1.ᛸᛲᛵᲁ);
            r1.ᛶᛴᛵᲁ = 0;
            if (this.ᛷᲀᛴᛱ) {
                this.ᲁᛵᲀᛵ.ᲀᛷᛲᲈ();
            }
        }
        if (this.ᛶᛱᛸᛲ != null && this.ᲁᛵᲀᛵ.ᛵᛳᛲᛴ()) {
            r1.ᲇᲈᛱᛵ();
        } else {
            r1.ᛸᛲᛵᲁ();
        }
        boolean z5 = this.ᛶᛱᲇᛶ || this.ᛸᛷᛶᛳ;
        if (!this.ᛳᲈᲁᛲ || this.ᛶᛱᛸᛲ == null || (!(z2 = this.ᲁᛱᲀᲈ) && !z5 && !this.ᲁᛵᲀᛵ.ᛴᛱᛲᛵ)) {
            z = false;
        } else if (z2) {
            this.ᛸᛳᛶᲁ.getClass();
            z = false;
        } else {
            z = true;
        }
        ᲈᛱᲁᛵ r4 = this.ᛱᲀᛲᲀ;
        r4.ᲀᛵᛵᲁ = z;
        if (z && z5 && !this.ᲁᛱᲀᲈ && this.ᛶᛱᛸᛲ != null && this.ᲁᛵᲀᛵ.ᛵᛳᛲᛴ()) {
            z4 = true;
        }
        r4.ᛷᲈᛸᲀ = z4;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fd A[DONT_INVERT, PHI: r7
  0x00fd: PHI (r7v9 boolean) = (r7v7 boolean), (r7v10 boolean) binds: [B:32:0x00e4, B:30:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:39:0x0107  */
    /* JADX WARN: Code duplicated, block: B:42:0x0110  */
    public final boolean ᲇᛴᲈᲈ(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        boolean z2;
        boolean z3;
        ᛲᛴᲁᛷ();
        ᛱᛶᛴᛷ r1 = this.ᛸᛳᛶᲁ;
        int[] iArr = this.ᲈᛸᲇᛴ;
        if (r1 != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            ᛲᛲᛱᲀ(i, i2, iArr);
            i4 = iArr[0];
            i5 = iArr[1];
            i6 = i - i4;
            i7 = i2 - i5;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.ᛵᲇᛴᲇ.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        ᛸᛴᲈᛳ(i4, i5, i6, i7, this.ᛷᛵᲈᛱ, i3, iArr);
        int i8 = iArr[0];
        int i9 = i6 - i8;
        int i10 = iArr[1];
        int i11 = i7 - i10;
        boolean z4 = (i8 == 0 && i10 == 0) ? false : true;
        int i12 = this.ᲇᛳᛸᛱ;
        int[] iArr2 = this.ᛷᛵᲈᛱ;
        int i13 = iArr2[0];
        this.ᲇᛳᛸᛱ = i12 - i13;
        int i14 = this.ᛷᲇᛲᛷ;
        int i15 = iArr2[1];
        this.ᛷᲇᛲᛷ = i14 - i15;
        int[] iArr3 = this.ᲈᲇᛱᲀ;
        iArr3[0] = iArr3[0] + i13;
        iArr3[1] = iArr3[1] + i15;
        if (getOverScrollMode() != 2) {
            if (motionEvent == null || ᛶᛸᛵᛶ.ᛶᛱᛳᛸ(motionEvent, 8194)) {
                z = true;
                z2 = false;
            } else {
                float x = motionEvent.getX();
                float f = i9;
                float y = motionEvent.getY();
                float f2 = i11;
                if (f < 0.0f) {
                    ᲇᲈᛷᲈ();
                    z = true;
                    z2 = false;
                    ᛸᛴᛷᛷ.ᛵᛷᛶ(this.ᲁᛳᛵᲀ, (-f) / getWidth(), 1.0f - (y / getHeight()));
                } else {
                    z = true;
                    z2 = false;
                    if (f > 0.0f) {
                        ᛳᲈᲁᛲ();
                        ᛸᛴᛷᛷ.ᛵᛷᛶ(this.ᛴᛸᲁᛷ, f / getWidth(), y / getHeight());
                    } else {
                        z3 = false;
                    }
                    if (f2 < 0.0f) {
                        ᛲᲀᛳᛶ();
                        ᛸᛴᛷᛷ.ᛵᛷᛶ(this.ᛶᛵ, (-f2) / getHeight(), x / getWidth());
                    } else if (f2 > 0.0f) {
                        ᛶᛱᛳᛸ();
                        ᛸᛴᛷᛷ.ᛵᛷᛶ(this.ᛳᲁᲇ, f2 / getHeight(), 1.0f - (x / getWidth()));
                    } else {
                        if (z3 || f != 0.0f || f2 != 0.0f) {
                            postInvalidateOnAnimation();
                        }
                        if (Build.VERSION.SDK_INT >= 31 && ᛶᛸᛵᛶ.ᛶᛱᛳᛸ(motionEvent, 4194304)) {
                            ᲀᛷᛲᲈ();
                        }
                    }
                    z3 = z;
                    if (z3) {
                        postInvalidateOnAnimation();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    if (Build.VERSION.SDK_INT >= 31) {
                        ᲀᛷᛲᲈ();
                    }
                }
                z3 = z;
                if (f2 < 0.0f) {
                    ᛲᲀᛳᛶ();
                    ᛸᛴᛷᛷ.ᛵᛷᛶ(this.ᛶᛵ, (-f2) / getHeight(), x / getWidth());
                } else if (f2 > 0.0f) {
                    ᛶᛱᛳᛸ();
                    ᛸᛴᛷᛷ.ᛵᛷᛶ(this.ᛳᲁᲇ, f2 / getHeight(), 1.0f - (x / getWidth()));
                } else {
                    if (z3) {
                        postInvalidateOnAnimation();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    if (Build.VERSION.SDK_INT >= 31) {
                        ᲀᛷᛲᲈ();
                    }
                }
                z3 = z;
                if (z3) {
                    postInvalidateOnAnimation();
                } else {
                    postInvalidateOnAnimation();
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    ᲀᛷᛲᲈ();
                }
            }
            ᛶᛲᲁᲀ(i, i2);
        } else {
            z = true;
            z2 = false;
        }
        if (i4 != 0 || i5 != 0) {
            ᲈᛴᛱᲇ(i4, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z4 && i4 == 0 && i5 == 0) ? z2 : z;
    }

    public final boolean ᲇᛵᲀᛷ(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.ᛸᛴᲈᛳ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ᲇᲁᛶᛴ r5 = (ᲇᲁᛶᛴ) arrayList.get(i);
            if (r5.ᲈᛵᲇᛶ(motionEvent) && action != 3) {
                this.ᲈᛴᛱᲇ = r5;
                return true;
            }
        }
        return false;
    }

    public final void ᲇᲀᛴᛸ(ᲈᛱᲁᛵ r3) {
        if (getScrollState() != 2) {
            r3.getClass();
            return;
        }
        OverScroller overScroller = this.ᛲᛲᛱᲀ.ᲁᲈᲁᛶ;
        overScroller.getFinalX();
        overScroller.getCurrX();
        r3.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final void ᲇᲈᛱᛵ(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        setMeasuredDimension(ᛵᛷᲇᛶ.ᛲᛲᛸᲈ(i, paddingRight, getMinimumWidth()), ᛵᛷᲇᛶ.ᛲᛲᛸᲈ(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public final void ᲇᲈᛷᲈ() {
        if (this.ᲁᛳᛵᲀ != null) {
            return;
        }
        ((ᛵᛸᛶᛴ) this.ᲇᛱᲈᛵ).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.ᲁᛳᛵᲀ = edgeEffect;
        if (this.ᛶᛲᲁᲀ) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void ᲈᛴᛱᲇ(int i, int i2) {
        this.ᛶᛲᲈᲈ++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        ᛳᲀᛳᛲ r0 = this.ᛵᛵᛴ;
        if (r0 != null) {
            r0.ᲈᛵᲇᛶ(this, i, i2);
        }
        ArrayList arrayList = this.ᲈᛵᛷᛶ;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ᛳᲀᛳᛲ) this.ᲈᛵᛷᛶ.get(size)).ᲈᛵᲇᛶ(this, i, i2);
            }
        }
        this.ᛶᛲᲈᲈ--;
    }

    public final int ᲈᛴᛸᲀ(int i, float f) {
        float width = f / getWidth();
        float height = i / getHeight();
        EdgeEffect edgeEffect = this.ᛶᛵ;
        float f2 = 0.0f;
        if (edgeEffect == null || ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.ᛳᲁᲇ;
            if (edgeEffect2 != null && ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(edgeEffect2) != 0.0f) {
                boolean zCanScrollVertically = canScrollVertically(1);
                EdgeEffect edgeEffect3 = this.ᛳᲁᲇ;
                if (zCanScrollVertically) {
                    edgeEffect3.onRelease();
                } else {
                    float f3 = ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect3, height, 1.0f - width);
                    if (ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(this.ᛳᲁᲇ) == 0.0f) {
                        this.ᛳᲁᲇ.onRelease();
                    }
                    f2 = f3;
                }
                invalidate();
            }
        } else {
            boolean zCanScrollVertically2 = canScrollVertically(-1);
            EdgeEffect edgeEffect4 = this.ᛶᛵ;
            if (zCanScrollVertically2) {
                edgeEffect4.onRelease();
            } else {
                float f4 = -ᛸᛴᛷᛷ.ᛵᛷᛶ(edgeEffect4, -height, width);
                if (ᛸᛴᛷᛷ.ᛷᲈᛸᲀ(this.ᛶᛵ) == 0.0f) {
                    this.ᛶᛵ.onRelease();
                }
                f2 = f4;
            }
            invalidate();
        }
        return Math.round(f2 * getHeight());
    }

    public final void ᲈᛵᛷᛶ() {
        int i = this.ᛲᲀᛳᛶ + 1;
        this.ᛲᲀᛳᛶ = i;
        if (i != 1 || this.ᲇᲀᛴᛸ) {
            return;
        }
        this.ᲁᛵᛵᛶ = false;
    }

    public final void ᲈᛶᛱᛳ() {
        ᲈᛵᛷᛶ();
        ᛶᛷᛷᛶ();
        ᲈᛱᲁᛵ r1 = this.ᛱᲀᛲᲀ;
        r1.ᛶᛴᛵᲁ(6);
        this.ᲀᛵᛵᲁ.ᛸᛲᛵᲁ();
        r1.ᲇᛸᛵᛶ = this.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ();
        r1.ᲇᛲᛲᛳ = 0;
        if (this.ᛸᛳᛱᛷ != null) {
            ᛱᛶᛴᛷ r2 = this.ᛸᛳᛶᲁ;
            r2.getClass();
            int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(1);
            if (i == 1 ? r2.ᛶᛴᛵᲁ() > 0 : i != 2) {
                Parcelable parcelable = this.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ;
                if (parcelable != null) {
                    this.ᲁᛵᲀᛵ.ᛲᛲᛱᲀ(parcelable);
                }
                this.ᛸᛳᛱᛷ = null;
            }
        }
        r1.ᛲᛲᛸᲈ = false;
        this.ᲁᛵᲀᛵ.ᛸᲀᲇᛲ(this.ᲁᲈᲁᛶ, r1);
        r1.ᛴᛱᛲᛵ = false;
        r1.ᲀᛵᛵᲁ = r1.ᲀᛵᛵᲁ && this.ᛶᛱᛸᛲ != null;
        r1.ᛸᛲᛵᲁ = (byte) 4;
        ᲀᛱᛶ(true);
        ᛸᛷᛶᛳ(false);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ᛵᛷᲇᛶ r0 = this.ᲁᛵᲀᛵ;
        if (r0 != null) {
            return r0.ᲈᛶᛱᛳ(layoutParams);
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("RecyclerView has no LayoutManager".concat(ᲁᛵᛵᛶ()));
        return null;
    }
}

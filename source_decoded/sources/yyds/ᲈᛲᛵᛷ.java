package yyds;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛲᛵᛷ extends ViewGroup implements ᛲᛴ, ᛴᛵᛷᛸ, ᛸᛲᲁᛵ, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, ᲈᛱᛱᛲ {
    public static Method ᛱᛴᛸ;
    public static Class ᛴᛲᲈᲇ;
    public static ᲁᲁᛸᛳ ᲇᛷᛸᛴ;
    public static final ᛸᛱᛴᛸ ᲇᲇᛸᲁ = new ᛸᛱᛴᛸ();
    public final ᛲᛳᛵᛱ ᛱᛸᛷᛸ;
    public final ᛵᲁᲈᲁ ᛱᛸᛷᲁ;
    public ᲀᛸᲁᛱ ᛱᲀᛲᲀ;
    public View ᛲᛱᛴᛸ;
    public long ᛲᛲᛱᲀ;
    public long ᛲᛲᛸᲈ;
    public final ᛸᛸᛷᛱ ᛲᛴᲁᛷ;
    public final ᛸᛱᛴᛸ ᛲᛵᛱᛲ;
    public final ᲀᲀᲁᛵ ᛲᛶᲀᲀ;
    public final ᛳᛷᲀᛴ ᛲᛸᛱᛷ;
    public final ᲀᛷᲈᲁ ᛲᲀᛳᛶ;
    public final ᛴᛴᛴᛸ ᛲᲁᛷᛶ;
    public final ᛸᛸᛷᛱ ᛲᲈᛳᲀ;
    public final ᛱᲀᛶᲈ ᛳᛱᲈᛳ;
    public final ᛱᛸᲇᛱ ᛳᛵᲀᛶ;
    public final ᛶᲀᲇᛶ ᛳᛶᲇᛵ;
    public float ᛳᛷᲀᛵ;
    public final ᛶᛴᛲᲀ ᛳᲁᲇ;
    public final ᛲᛳᛶᛳ ᛳᲈᲁᛲ;
    public final ᛳᛷᲀᛴ ᛴᛱᛲᛵ;
    public boolean ᛴᛴᛷᛸ;
    public final ᛱᛸᲇᛱ ᛴᛸᲁᛷ;
    public final ᛴᲁᛴᲀ ᛴᲀᛵᲈ;
    public ᛸᛱᛴᛸ ᛵᛱᛲᛴ;
    public boolean ᛵᛳᛲᛴ;
    public ᛴᛲᲈᲀ ᛵᛵᛴ;
    public final View ᛵᛷᛶ;
    public final ᲀᲇᲈ ᛵᛸᛵᛴ;
    public boolean ᛵᛸᲈᲀ;
    public final ᲁᛵᛷᛲ ᛵᲇᛴᲇ;
    public long ᛵᲈᛲᛴ;
    public final ᛷᛲᛴᛵ ᛶᛱᛳᛸ;
    public final ᲈᛵᛲ ᛶᛱᛸᛲ;
    public final AtomicReference ᛶᛱᲇᛶ;
    public ᛵᲁᲇᛶ ᛶᛲᲁᲀ;
    public boolean ᛶᛲᲈᲈ;
    public final ᛸᛴᲀᲈ ᛶᛴᛵᛷ;
    public final ᛳᛷᲀᛴ ᛶᛵ;
    public final ᛳᛷᲀᛴ ᛶᛵᛵᛷ;
    public final ᛱᲇᛵ ᛶᛶᛴᛶ;
    public final ᲁᛸᛱᲇ ᛶᛷᛷᛶ;
    public final ᲀᛲᛵᲁ ᛶᲈᛸ;
    public final ᛷᛴᛱᛸ ᛷᛵᲈᛱ;
    public final ᛸᛱᛴᛸ ᛷᲀᛴᛱ;
    public ᛸᛴᛲᛱ ᛷᲀᛸᛶ;
    public boolean ᛷᲇᛲᛷ;
    public ᛳᛳᛲᛷ ᛷᲈᛸᲀ;
    public final float[] ᛸᛲᛱᲀ;
    public boolean ᛸᛲᲁᲀ;
    public ᲀᛳᛸᲇ ᛸᛳᛱᛷ;
    public final ᲇᛴᲀᲈ ᛸᛳᛶᲁ;
    public final ᛳᛷᲀᛴ ᛸᛴᲈᛳ;
    public ᛵᛴᛷᛳ ᛸᛷᛶᛳ;
    public final ᛳᛷᲀᛴ ᛸᛸᛶᲈ;
    public long ᛸᲀᲇᛲ;
    public final int[] ᛸᲁᲈᲀ;
    public final ᛴᛳᲈᛷ ᲀᛱᛶ;
    public final ᛸᛸᛲᛳ ᲀᛵᛵᲁ;
    public long ᲀᛷᛲᲈ;
    public ᛴᛸᲁᛵ ᲀᲈᛳᲁ;
    public final ᛴᲇᛵᛵ ᲁᛱᲀᲈ;
    public final ᛴᛳᛸᛶ ᲁᛱᲇᛳ;
    public final ᛱᛷᛷᛲ ᲁᛳᛵᲀ;
    public final ᛱᛲᛱᲀ ᲁᛵᛵᛶ;
    public ᲁᲇᛷᛱ ᲁᛵᲀᛵ;
    public ᛴᛵᲇᛸ ᲁᲈᛳᛸ;
    public final boolean ᲁᲈᲁᛶ;
    public final ᛳᛶᲈᛴ ᲇᛱᲈᛵ;
    public ᛴᲁᛸᛵ ᲇᛳᛸᛱ;
    public boolean ᲇᛴᲈᲈ;
    public final ᛵᲇᛷᲁ ᲇᛵᲀᛷ;
    public final ᛸᛶᲁᛱ ᲇᛸᛶᲈ;
    public final ᛱᛳᛲᛲ ᲇᲀᛴᛸ;
    public final ᲈᛵᛱ ᲇᲀᛵᛴ;
    public final ᛳᛷᲀᛴ ᲇᲈᛱᛵ;
    public final ᛷᛱᛲᛷ ᲇᲈᛷᲈ;
    public final ᲇᛱᛳᛶ ᲈᛲᛵᛶ;
    public final ᛸᛳᛲᛶ ᲈᛳᲇᛸ;
    public final ᛱᛸᲇᛱ ᲈᛴᛱᲇ;
    public final float[] ᲈᛴᛸᲀ;
    public ᛷᛸᛶᛱ ᲈᛵᛷᛶ;
    public final ᛷᛷᛷᛶ ᲈᛶᛱᛳ;
    public float ᲈᛷᛵᛱ;
    public MotionEvent ᲈᛸᲇᛴ;
    public final ᛱᲇᛵ ᲈᲇᛱᲀ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲈᛲᛵᛷ(Context context, ᛵᲀᛴᲁ r17) {
        ᲀᲈᲈᲁ r1;
        super(context);
        this.ᛴᛱᛲᛵ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(r17);
        this.ᛲᛲᛸᲈ = 9205357640488583168L;
        byte b = 1;
        this.ᲁᲈᲁᛶ = true;
        this.ᲀᛵᛵᲁ = r17.ᛸᛳᛶᲁ;
        this.ᛶᛲᲁᲀ = ᛶᲀᲇᛶ.ᲇᲈᛷᲈ;
        this.ᲁᛱᲇᛳ = new ᛴᛳᛸᛶ();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.ᛲᛴᲁᛷ = new ᛸᛸᛷᛱ(this, (byte) 0);
        this.ᲇᲈᛱᛵ = new ᛳᛷᲀᛴ(ᛲᲈᛴᛵ.ᛶᛴᛵᲁ(context), ᛴᛶᛲᲀ.ᛵᛷᛶ);
        this.ᛸᛳᛶᲁ = new ᲇᛴᲀᲈ(this, this);
        this.ᲁᛵᲀᛵ = r17.ᲈᛵᲇᛶ.ᛸᛳᛱᛷ();
        this.ᲈᛶᛱᛳ = new ᛷᛷᛷᛶ();
        this.ᛵᲇᛴᲇ = new ᲁᛵᛷᛲ();
        this.ᛸᛴᲈᛳ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.FALSE);
        ᛸᛳᛲᛶ r0 = new ᛸᛳᛲᛶ(this, 0 == true ? 1 : 0);
        ᲁᛴᛱᛵ r2 = ᲈᛲᛴᛸ.ᛶᛴᛵᲁ;
        this.ᲈᛴᛱᲇ = new ᛱᛸᲇᛱ(r0);
        this.ᛶᛱᛳᛸ = r17.ᲈᛶᛱᛳ;
        this.ᲇᲈᛷᲈ = r17.ᛵᛷᛶ;
        this.ᛳᲈᲁᛲ = new ᛲᛳᛶᛳ();
        byte b2 = 3;
        ᲀᛷᲈᲁ r3 = new ᲀᛷᲈᲁ(3);
        ᲁᛱᲈᛷ r4 = r3.ᛲᲀᛳᛶ;
        ᲁᛳᲁᛴ r5 = ᲁᛳᲁᛴ.ᲈᛵᲇᛶ;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4, r5)) {
            r3.ᛲᲀᛳᛶ = r5;
            r3.ᲁᛵᛵᛶ();
        }
        r3.ᛳᛱᲈᛳ(getDensity());
        r3.ᛲᲁᛷᛶ(getViewConfiguration());
        r3.ᛷᲇᛲᛷ(new ᲀᲁᛴᛴ(this).ᲇᛲᛲᛳ((ᲈᛱᛷᛴ) ((ᲇᛴᲀᲈ) getFocusOwner()).ᛷᲈᛸᲀ).ᲇᛲᛲᛳ(getDragAndDropManager().ᲇᛲᛲᛳ));
        this.ᛲᲀᛳᛶ = r3;
        ᛱᛲᛱᲀ r6 = ᲁᲁᲈᛲ.ᛶᛴᛵᲁ;
        this.ᲁᛵᛵᛶ = new ᛱᛲᛱᲀ();
        getLayoutNodes();
        this.ᲇᲀᛴᛸ = new ᛱᛳᛲᛲ(this);
        this.ᛱᛸᛷᛸ = new ᛲᛳᛵᛱ(getRoot(), new ᲈᲀᛱᛲ(), getLayoutNodes());
        ᛵᲇᛷᲁ r13 = new ᛵᲇᛷᲁ(this);
        this.ᲇᛵᲀᛷ = r13;
        this.ᲀᲈᛳᲁ = new ᛴᛸᲁᛵ(this, new ᛵᛷᲈᲇ(0, this, ᛶᛱᛱᛸ.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1, (byte) 0));
        this.ᛶᲈᛸ = r17.ᲀᛵᛵᲁ;
        this.ᛵᛸᛵᛴ = new ᲀᲇᲈ(this);
        this.ᲁᛱᲀᲈ = new ᛴᲇᛵᛵ();
        this.ᛷᲀᛴᛱ = new ᛸᛱᛴᛸ();
        this.ᲇᛱᲈᛵ = new ᛳᛶᲈᛴ();
        ᲀᛷᲈᲁ root = getRoot();
        ᛱᛷᛷᛲ r7 = new ᛱᛷᛷᛲ();
        r7.ᲈᛵᲇᛶ = root;
        r7.ᲇᛲᛲᛳ = new ᛶᛱᛵᲀ((ᛲᲁᲇᛲ) root.ᛶᲈᛸ.ᲁᲈᲁᛶ);
        r7.ᛸᛲᛵᲁ = new ᛸᛴᲀᲈ((byte) 1);
        r7.ᲇᛸᛵᛶ = new ᛷᛶᛱᲁ();
        this.ᲁᛳᛵᲀ = r7;
        this.ᛶᛵ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(new Configuration(context.getResources().getConfiguration()));
        this.ᛴᛸᲁᛷ = new ᛱᛸᲇᛱ(new ᛸᛳᛲᛶ(this, b));
        this.ᛳᲁᲇ = new ᛶᛴᛲᲀ(this, getAutofillTree());
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("Autofill service could not be located.");
        }
        this.ᛶᛱᛸᛲ = new ᲈᛵᛲ(new ᲁᲀᛵᲀ(autofillManager, objArr2 == true ? 1 : 0), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.ᛶᛷᛷᛶ = r17.ᲁᲈᛳᛸ;
        this.ᲀᛱᛶ = r17.ᛶᛲᲁᲀ;
        this.ᛳᛱᲈᛳ = new ᛱᲀᛶᲈ(new ᲇᛱᛳᛳ(this, b));
        ᲀᛷᲈᲁ root2 = getRoot();
        ᛴᛴᛴᛸ r8 = new ᛴᛴᛴᛸ();
        r8.ᲇᛲᛲᛳ = root2;
        r8.ᛸᛲᛵᲁ = new ᛸᲀᲈᛷ((byte) 13);
        r8.ᲇᛸᛵᛶ = new ᲇᛱᛳᛶ((byte) 4);
        byte b3 = 16;
        r8.ᛴᛱᛲᛵ = new ᛵᲈᛴᛳ(new ᲀᛷᲈᲁ[16]);
        r8.ᛲᛲᛸᲈ = new ᛵᲈᛴᛳ(new ᛳᛳᛶᲇ[16]);
        this.ᛲᲁᛷᛶ = r8;
        this.ᲀᛷᛲᲈ = 9223372034707292159L;
        this.ᛸᲁᲈᲀ = new int[]{0, 0};
        this.ᲈᛴᛸᲀ = ᛱᛵᲀᛸ.ᲁᛱᲇᛳ();
        this.ᛸᛲᛱᲀ = ᛱᛵᲀᛸ.ᲁᛱᲇᛳ();
        this.ᛸᲀᲇᛲ = -1L;
        this.ᛲᛲᛱᲀ = 9187343241974906880L;
        this.ᛶᛵᛵᛷ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(null);
        this.ᛳᛵᲀᛶ = new ᛱᛸᲇᛱ(new ᛸᛳᛲᛶ(this, b2));
        this.ᛶᛱᲇᛶ = new AtomicReference(null);
        this.ᛳᛶᲇᛵ = r17.ᲁᛱᲇᛳ;
        this.ᛸᛸᛶᲈ = r17.ᛲᛴᲁᛷ;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = ᛳᛵᛸᛷ.ᛶᛴᛵᲁ;
        ᲀᲈᲈᲁ r9 = ᲀᲈᲈᲁ.ᛴᛱᛲᛵ;
        if (layoutDirection != 0) {
            r1 = layoutDirection != 1 ? null : ᲀᲈᲈᲁ.ᛲᛲᛸᲈ;
        } else {
            r1 = r9;
        }
        this.ᛲᛸᛱᛷ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(r1 != null ? r1 : r9);
        this.ᛲᛶᲀᲀ = r17.ᲇᲈᛱᛵ;
        byte b4 = 2;
        this.ᲇᲀᛵᛴ = new ᲈᛵᛱ(isInTouchMode() ? 1 : 2);
        ᛷᛴᛱᛸ r10 = new ᛷᛴᛱᛸ();
        new ᛵᲈᛴᛳ(new ᲀᛶᛸᛶ[16]);
        new ᛵᲈᛴᛳ(new ᲁᛲᲇᛳ[16]);
        new ᛵᲈᛴᛳ(new ᲀᛷᲈᲁ[16]);
        new ᛵᲈᛴᛳ(new ᲁᛲᲇᛳ[16]);
        this.ᛷᛵᲈᛱ = r10;
        this.ᲈᲇᛱᲀ = new ᛱᲇᛵ(b3);
        this.ᲈᛲᛵᛶ = new ᲇᛱᛳᛶ((byte) 28);
        this.ᛲᛵᛱᛲ = new ᛸᛱᛴᛸ();
        this.ᛱᛸᛷᲁ = new ᛵᲁᲈᲁ(this, b4);
        this.ᛲᲈᛳᲀ = new ᛸᛸᛷᛱ(this, b);
        this.ᛴᲀᛵᲈ = new ᛴᲁᛴᲀ(context, new ᲇᛱᛳᛳ(this, objArr == true ? 1 : 0));
        this.ᲈᛳᲇᛸ = new ᛸᛳᛲᛶ(this, b4);
        this.ᲇᛸᛶᲈ = new ᛸᛶᲁᛱ();
        addOnAttachStateChangeListener(this.ᲀᲈᛳᲁ);
        setWillNotDraw(false);
        setFocusable(true);
        ᛴᛵᛸᛸ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(this, r13);
        setOnDragListener(getDragAndDropManager());
        getRoot().ᛸᛲᛵᲁ(this);
        ᲇᛲᲁ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(this);
        if (ᲁᛱᲇᛳ()) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(1711866492, Boolean.TRUE);
            this.ᛵᛷᛶ = view;
            addView(view, -1);
        }
        this.ᛶᛴᛵᛷ = Build.VERSION.SDK_INT >= 31 ? new ᛸᛴᲀᲈ((byte) 7) : null;
        this.ᛶᛶᛴᛶ = new ᛱᲇᛵ(this);
    }

    private final boolean getDerivedIsAttached() {
        return ((Boolean) this.ᲈᛴᛱᲇ.getValue()).booleanValue();
    }

    @ᛲᛳᛱᲁ
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    private final ᛴᛲᲈᲀ getLegacyTextInputServiceAndroid() {
        ᛴᛲᲈᲀ r0 = this.ᛵᛵᛴ;
        if (r0 != null) {
            return r0;
        }
        ᛴᛲᲈᲀ r1 = new ᛴᛲᲈᲀ(getView(), this);
        this.ᛵᛵᛴ = r1;
        return r1;
    }

    public static /* synthetic */ void getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @ᛲᛳᛱᲁ
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public static /* synthetic */ void getWindowInfo$annotations() {
    }

    private final ᛵᲀᛴᲁ get_composeViewContext() {
        return (ᛵᲀᛴᲁ) this.ᛴᛱᛲᛵ.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ᛳᛲᛸᛶ get_viewTreeOwners() {
        ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(this.ᛶᛵᛵᛷ.getValue());
        return null;
    }

    private final void setAttached(boolean z) {
        this.ᛸᛴᲈᛳ.setValue(Boolean.valueOf(z));
    }

    private void setDensity(ᛵᲇᛳᲀ r1) {
        this.ᲇᲈᛱᛵ.setValue(r1);
    }

    private void setFontFamilyResolver(ᲈᲁᛶ r1) {
        this.ᛸᛸᛶᲈ.setValue(r1);
    }

    private void setLayoutDirection(ᲀᲈᲈᲁ r1) {
        this.ᛲᛸᛱᛷ.setValue(r1);
    }

    private final void set_composeViewContext(ᛵᲀᛴᲁ r1) {
        this.ᛴᛱᛲᛵ.setValue(r1);
    }

    private final void set_viewTreeOwners(ᛳᛲᛸᛶ r1) {
        this.ᛶᛵᛵᛷ.setValue(r1);
    }

    public static boolean ᛲᛴᲁᛷ(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || !ᛲᲈᛱᲇ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(motionEvent, i);
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    public static long ᛸᛳᛱᛷ(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return size;
        }
        if (mode == 0) {
            return 2147483647L;
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j = size;
        return (j << 32) | j;
    }

    public static boolean ᲁᛱᲇᛳ() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public static void ᲁᲈᛳᛸ(ᲀᛷᲈᲁ r3) {
        r3.ᛲᲀᛳᛶ();
        ᛵᲈᛴᛳ r4 = r3.ᲈᛴᛱᲇ();
        Object[] objArr = r4.ᛴᛱᛲᛵ;
        int i = r4.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ᲁᲈᛳᛸ((ᲀᛷᲈᲁ) objArr[i2]);
        }
    }

    public static void ᲁᲈᲁᛶ(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ᲈᛲᛵᛷ) {
                ((ᲈᛲᛵᛷ) childAt).ᲈᛶᛱᛳ();
            } else if (childAt instanceof ViewGroup) {
                ᲁᲈᲁᛶ((ViewGroup) childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ᛴᛵᛳᛷ r0 = (ᛴᛵᛳᛷ) ((ᲇᛴᲀᲈ) getFocusOwner()).ᛸᛳᛱᛷ;
        if (!r0.ᲁᛵᲀᛵ) {
            return;
        }
        if (!r0.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitSubtreeIf called on an unattached node");
        }
        ᛵᲈᛴᛳ r1 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
        ᲁᛱᛵᲁ r2 = r0.ᛴᛱᛲᛵ;
        ᲁᛱᛵᲁ r4 = r2.ᛷᲈᛸᲀ;
        if (r4 == null) {
            ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r1, r2);
        } else {
            r1.ᲈᛵᲇᛶ(r4);
        }
        while (true) {
            int i3 = r1.ᲁᲈᲁᛶ;
            if (i3 == 0) {
                return;
            }
            ᲁᛱᛵᲁ r3 = (ᲁᛱᛵᲁ) r1.ᛷᲈᛸᲀ(i3 - 1);
            if ((r3.ᛸᛳᛱᛷ & 1024) != 0) {
                for (ᲁᛱᛵᲁ r5 = r3; r5 != null && r5.ᲁᛵᲀᛵ; r5 = r5.ᛷᲈᛸᲀ) {
                    if ((r5.ᲁᲈᲁᛶ & 1024) != 0) {
                        ᲁᛱᛵᲁ r6 = r5;
                        ᛵᲈᛴᛳ r7 = null;
                        while (r6 != null) {
                            int i4 = 0;
                            if (r6 instanceof ᛴᛵᛳᛷ) {
                                ᛴᛵᛳᛷ r8 = (ᛴᛵᛳᛷ) r6;
                                if (r8.ᲁᛵᲀᛵ && r8.ᛲᛶᲀᲀ().ᛶᛴᛵᲁ) {
                                    super.addFocusables(arrayList, i, i2);
                                    ᛴᛵᛳᛷ r14 = (ᛴᛵᛳᛷ) ((ᲇᛴᲀᲈ) getFocusOwner()).ᛸᛳᛱᛷ;
                                    if (r14.ᲁᛵᲀᛵ) {
                                        if (!r14.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                                            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitSubtreeIf called on an unattached node");
                                        }
                                        ᛵᲈᛴᛳ r15 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                        ᲁᛱᛵᲁ r16 = r14.ᛴᛱᛲᛵ;
                                        ᲁᛱᛵᲁ r9 = r16.ᛷᲈᛸᲀ;
                                        if (r9 == null) {
                                            ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r15, r16);
                                        } else {
                                            r15.ᲈᛵᲇᛶ(r9);
                                        }
                                        while (true) {
                                            int i5 = r15.ᲁᲈᲁᛶ;
                                            if (i5 == 0) {
                                                break;
                                            }
                                            ᲁᛱᛵᲁ r17 = (ᲁᛱᛵᲁ) r15.ᛷᲈᛸᲀ(i5 - 1);
                                            if ((r17.ᛸᛳᛱᛷ & 1024) != 0) {
                                                for (ᲁᛱᛵᲁ r10 = r17; r10 != null && r10.ᲁᛵᲀᛵ; r10 = r10.ᛷᲈᛸᲀ) {
                                                    if ((r10.ᲁᲈᲁᛶ & 1024) != 0) {
                                                        ᲁᛱᛵᲁ r11 = r10;
                                                        ᛵᲈᛴᛳ r12 = null;
                                                        while (r11 != null) {
                                                            if (r11 instanceof ᛴᛵᛳᛷ) {
                                                                ᛴᛵᛳᛷ r13 = (ᛴᛵᛳᛷ) r11;
                                                                if (r13.ᲁᛵᲀᛵ) {
                                                                    ᲁᛵᛲᲀ r18 = r13.ᛲᛶᲀᲀ();
                                                                    if (r13.ᲁᛵᲀᛵ && r18.ᛶᛴᛵᲁ) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((r11.ᲁᲈᲁᛶ & 1024) != 0 && (r11 instanceof ᛵᛶᛴ)) {
                                                                int i6 = 0;
                                                                for (ᲁᛱᛵᲁ r19 = ((ᛵᛶᛴ) r11).ᛵᲇᛴᲇ; r19 != null; r19 = r19.ᛷᲈᛸᲀ) {
                                                                    if ((r19.ᲁᲈᲁᛶ & 1024) != 0) {
                                                                        i6++;
                                                                        if (i6 == 1) {
                                                                            r11 = r19;
                                                                        } else {
                                                                            if (r12 == null) {
                                                                                r12 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                                            }
                                                                            if (r11 != null) {
                                                                                r12.ᲈᛵᲇᛶ(r11);
                                                                                r11 = null;
                                                                            }
                                                                            r12.ᲈᛵᲇᛶ(r19);
                                                                        }
                                                                    }
                                                                }
                                                                if (i6 != 1) {
                                                                }
                                                            }
                                                            r11 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r12);
                                                        }
                                                    }
                                                }
                                            }
                                            ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r15, r17);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((r6.ᲁᲈᲁᛶ & 1024) != 0 && (r6 instanceof ᛵᛶᛴ)) {
                                for (ᲁᛱᛵᲁ r20 = ((ᛵᛶᛴ) r6).ᛵᲇᛴᲇ; r20 != null; r20 = r20.ᛷᲈᛸᲀ) {
                                    if ((r20.ᲁᲈᲁᛶ & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            r6 = r20;
                                        } else {
                                            if (r7 == null) {
                                                r7 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                            }
                                            if (r6 != null) {
                                                r7.ᲈᛵᲇᛶ(r6);
                                                r6 = null;
                                            }
                                            r7.ᲈᛵᲇᛶ(r20);
                                        }
                                    }
                                }
                                if (i4 != 1) {
                                }
                            }
                            r6 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r7);
                        }
                    }
                }
            }
            ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r1, r3);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        ᛵᲁᛲᲇ r4;
        ᲀᛸᲁᛱ r5;
        ᲀᛸᲁᛱ r6;
        ᲈᛵᛲ r1 = this.ᛶᛱᛸᛲ;
        if (r1 != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                ᲀᛷᲈᲁ r7 = (ᲀᛷᲈᲁ) r1.ᛲᛲᛸᲈ.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(iKeyAt);
                if (r7 != null && (r4 = r7.ᛵᲇᛴᲇ()) != null) {
                    ᛴᲀᛶᛷ r8 = r4.ᛴᛱᛲᛵ;
                    Object obj = r8.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛴᛱᛲᛵ);
                    if (obj == null) {
                        obj = null;
                    }
                    ᛵᲈᛲᛴ r9 = (ᛵᲈᛲᛴ) obj;
                    if (r9 != null && (r6 = (ᲀᛸᲁᛱ) r9.ᲈᛵᲇᛶ) != null) {
                    }
                    Object obj2 = r8.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᛲᛲᛸᲈ);
                    ᛵᲈᛲᛴ r10 = (ᛵᲈᛲᛴ) (obj2 != null ? obj2 : null);
                    if (r10 != null && (r5 = (ᲀᛸᲁᛱ) r10.ᲈᛵᲇᛶ) != null) {
                    }
                }
            }
        }
        ᛶᛴᛲᲀ r11 = this.ᛳᲁᲇ;
        if (r11 != null) {
            ᛴᲇᛵᛵ r12 = (ᛴᲇᛵᛵ) r11.ᲁᲈᲁᛶ;
            if (r12.ᛶᛴᛵᲁ.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iKeyAt2 = sparseArray.keyAt(i2);
                AutofillValue autofillValue2 = (AutofillValue) sparseArray.get(iKeyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                    if (r12.ᛶᛴᛵᲁ.get(Integer.valueOf(iKeyAt2)) != null) {
                        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                        return;
                    }
                } else {
                    if (autofillValue2.isDate()) {
                        throw new ᛶᛳᛵᛵ("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue2.isList()) {
                        throw new ᛶᛳᛵᛵ("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue2.isToggle()) {
                        throw new ᛶᛳᛵᛵ("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        this.ᲇᛵᲀᛷ.ᲁᲈᛳᛸ(this.ᛲᛲᛸᲈ, false);
        return false;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        this.ᲇᛵᲀᛷ.ᲁᲈᛳᛸ(this.ᛲᛲᛸᲈ, true);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ᛸᛱᛴᛸ r0 = this.ᛷᲀᛴᛱ;
        if (!isAttachedToWindow()) {
            ᲁᲈᛳᛸ(getRoot());
        }
        ᲁᛵᲀᛵ(true);
        ᛲᲁᲈᲇ.ᲁᲈᲁᛶ().ᛶᛲᲁᲀ();
        this.ᛶᛲᲈᲈ = true;
        Trace.beginSection("AndroidOwner:draw");
        try {
            ᛷᛲᛴᛵ r1 = this.ᛶᛱᛳᛸ;
            ᛵᛸᛷᲈ r2 = (ᛵᛸᛷᲈ) r1.ᛲᛲᛸᲈ;
            Canvas canvas2 = r2.ᛶᛴᛵᲁ;
            r2.ᛶᛴᛵᲁ = canvas;
            getRoot().ᛸᛳᛱᛷ(r2, null);
            ((ᛵᛸᛷᲈ) r1.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ = canvas2;
            if (r0.ᛸᛳᛱᛷ()) {
                int i = r0.ᲈᛵᲇᛶ;
                for (int i2 = 0; i2 < i; i2++) {
                    ((ᛱᲀᛲᛱ) ((ᛸᛸᛵᲁ) r0.ᛴᛱᛲᛵ(i2))).ᛲᛲᛸᲈ();
                }
            }
            int i3 = ᲁᛵᛷ.ᛴᛱᛲᛵ;
            r0.ᛸᛲᛵᲁ();
            this.ᛶᛲᲈᲈ = false;
            Trace.endSection();
            ᛸᛱᛴᛸ r3 = this.ᛵᛱᛲᛴ;
            if (r3 != null) {
                r0.ᲇᛲᛲᛳ(r3);
                r3.ᛸᛲᛵᲁ();
            }
            if (ᲁᛱᲇᛳ()) {
                ᛴᛴᛷᲁ.ᛶᛴᛵᲁ(this, this.ᛳᛷᲀᛵ);
                View view = this.ᛵᛷᛶ;
                if (view != null) {
                    ᛴᛴᛷᲁ.ᛶᛴᛵᲁ(view, this.ᲈᛷᛵᛱ);
                    if (!Float.isNaN(this.ᲈᛷᛵᛱ)) {
                        view.invalidate();
                        drawChild(canvas, view, getDrawingTime());
                    }
                }
                this.ᛳᛷᲀᛵ = Float.NaN;
                this.ᲈᛷᛵᛱ = Float.NaN;
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r33v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r33v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r33v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v2 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r33v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r33v4 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r36v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v0 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r36v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v1 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r36v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r36v2 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r40v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v0 ??, new type: android.view.MotionEvent
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v10 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v11 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r40v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r40v0 ??, new type: android.view.MotionEvent
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v7 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r40) {
        /*
            Method dump skipped, instruction units count: 1916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᲈᛲᛵᛷ.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0154 A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        boolean z = this.ᛵᛳᛲᛴ;
        ᛸᛸᛷᛱ r3 = this.ᛲᲈᛳᲀ;
        if (z) {
            removeCallbacks(r3);
            r3.run();
        }
        if (!ᛲᛴᲁᛷ(motionEvent) && isAttachedToWindow()) {
            ᛵᲇᛷᲁ r2 = this.ᲇᛵᲀᛷ;
            ᲈᛲᛵᛷ r5 = r2.ᛸᛳᛱᛷ;
            AccessibilityManager accessibilityManager = r2.ᲁᲈᛳᛸ;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    r5.ᲁᛵᲀᛵ(true);
                    ᛷᛶᛱᲁ r20 = new ᛷᛶᛱᲁ();
                    ᲀᛷᲈᲁ root = r5.getRoot();
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
                    ᛶᛸᲁᛳ r8 = root.ᛶᲈᛸ;
                    ᛴᛶᛴᲀ r9 = (ᛴᛶᛴᲀ) r8.ᛸᛳᛱᛷ;
                    ᛱᲇᛶᛲ r14 = ᛴᛶᛴᲀ.ᛳᲁᲇ;
                    ((ᛴᛶᛴᲀ) r8.ᛸᛳᛱᛷ).ᛴᛴᛷᛸ(ᛴᛶᛴᲀ.ᛶᛷᛷᛶ, r9.ᛳᛷᲀᛵ(jFloatToRawIntBits), r20, 1, true);
                    int i2 = ᛸᲁᛴᛵ.ᛵᛷᛶ(r20);
                    while (true) {
                        if (-1 >= i2) {
                            i = Integer.MIN_VALUE;
                            break;
                        }
                        ᲀᛷᲈᲁ r10 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ((ᲁᛱᛵᲁ) r20.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ(i2));
                        if (r5.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(r10) != null) {
                            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                            return false;
                        }
                        if (r10.ᛶᲈᛸ.ᲇᛲᛲᛳ(8)) {
                            int i3 = r2.ᲈᛴᛱᲇ(r10.ᛲᛲᛸᲈ);
                            ᛵᛲᛸ r11 = ᲈᛳᛷᛷ.ᲇᛲᛲᛳ(r10, false);
                            if (ᲁᛱᛶᛷ.ᲈᛴᛱᲇ(r11)) {
                                if (!r11.ᛷᲈᛸᲀ().ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᛳᲈᲁᛲ)) {
                                    i = i3;
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                        i2--;
                    }
                    r5.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    int i4 = r2.ᲀᛵᛵᲁ;
                    if (i4 != i) {
                        r2.ᲀᛵᛵᲁ = i;
                        ᛵᲇᛷᲁ.ᛲᲀᛳᛶ(r2, i, 128, null, 12);
                        ᛵᲇᛷᲁ.ᛲᲀᛳᛶ(r2, i4, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i5 = r2.ᲀᛵᛵᲁ;
                    if (i5 == Integer.MIN_VALUE) {
                        r5.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    } else if (i5 != Integer.MIN_VALUE) {
                        r2.ᲀᛵᛵᲁ = Integer.MIN_VALUE;
                        ᛵᲇᛷᲁ.ᛲᲀᛳᛶ(r2, Integer.MIN_VALUE, 128, null, 12);
                        ᛵᲇᛷᲁ.ᛲᲀᛳᛶ(r2, i5, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && ᲇᲈᛱᛵ(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                        MotionEvent motionEvent2 = this.ᲈᛸᲇᛴ;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.ᲈᛸᲇᛴ = MotionEvent.obtainNoHistory(motionEvent);
                        this.ᛵᛳᛲᛴ = true;
                        postDelayed(r3, 8L);
                        return false;
                    }
                } else if ((ᛷᲈᛸᲀ(motionEvent) & 1) != 0) {
                    return true;
                }
            } else if (ᛵᛷᛶ(motionEvent)) {
                if ((ᛷᲈᛸᲀ(motionEvent) & 1) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        byte b = 0;
        if (!isFocused()) {
            return ((ᲇᛴᲀᲈ) getFocusOwner()).ᛸᛲᛵᲁ(keyEvent, new ᲁᲁᛷᛶ(this, keyEvent, b));
        }
        ᲁᛵᛷᛲ r0 = getComposeViewContext().ᲁᛵᲀᛵ;
        ᛲᛵᲈᲀ.ᛶᛴᛵᲁ.setValue(new ᲁᛵᛷᛶ(keyEvent.getMetaState()));
        return ((ᲇᛴᲀᲈ) getFocusOwner()).ᛸᛲᛵᲁ(keyEvent, ᛸᛴᲁᛱ.ᛷᲈᛸᲀ) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        ᛶᛸᲁᛳ r3;
        if (isFocused()) {
            ᲇᛴᲀᲈ r0 = (ᲇᛴᲀᲈ) getFocusOwner();
            if (((ᲁᛶᲇᛴ) r0.ᲀᛵᛵᲁ).ᲇᛸᛵᛶ) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                ᛴᛵᛳᛷ r1 = ᛷᛴᛱᲀ.ᲁᲈᛳᛸ((ᛴᛵᛳᛷ) r0.ᛸᛳᛱᛷ);
                if (r1 != null) {
                    if (!r1.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                        ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                    }
                    ᲁᛱᛵᲁ r4 = r1.ᛴᛱᛲᛵ;
                    ᲀᛷᲈᲁ r2 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r1);
                    while (r2 != null) {
                        if ((((ᲁᛱᛵᲁ) r2.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 131072) != 0) {
                            while (r4 != null) {
                                if ((r4.ᲁᲈᲁᛶ & 131072) != 0) {
                                    ᲁᛱᛵᲁ r5 = r4;
                                    ᛵᲈᛴᛳ r7 = null;
                                    while (r5 != null) {
                                        if ((r5.ᲁᲈᲁᛶ & 131072) != 0 && (r5 instanceof ᛵᛶᛴ)) {
                                            int i = 0;
                                            for (ᲁᛱᛵᲁ r8 = ((ᛵᛶᛴ) r5).ᛵᲇᛴᲇ; r8 != null; r8 = r8.ᛷᲈᛸᲀ) {
                                                if ((r8.ᲁᲈᲁᛶ & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        r5 = r8;
                                                    } else {
                                                        if (r7 == null) {
                                                            r7 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                        }
                                                        if (r5 != null) {
                                                            r7.ᲈᛵᲇᛶ(r5);
                                                            r5 = null;
                                                        }
                                                        r7.ᲈᛵᲇᛶ(r8);
                                                    }
                                                }
                                            }
                                            if (i != 1) {
                                            }
                                        }
                                        r5 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r7);
                                    }
                                }
                                r4 = r4.ᲀᛵᛵᲁ;
                            }
                        }
                        r2 = r2.ᛸᛳᛶᲁ();
                        r4 = (r2 == null || (r3 = r2.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r3.ᲀᛵᛵᲁ;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object tag;
        ᛴᛵᛳᛷ r2;
        if (this.ᛵᛳᛲᛴ) {
            ᛸᛸᛷᛱ r0 = this.ᛲᲈᛳᲀ;
            removeCallbacks(r0);
            MotionEvent motionEvent2 = this.ᲈᛸᲇᛴ;
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.ᛵᛳᛲᛴ = false;
            } else {
                r0.run();
            }
        }
        if (!ᛲᛴᲁᛷ(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || ᛵᛷᛶ(motionEvent))) {
            int i = ᛷᲈᛸᲀ(motionEvent);
            if ((i & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (tag = view.getTag(1711865991)) == null) {
                    tag = new ᲇᛸᛲᛴ(1);
                }
                if (tag.equals(new ᲇᛸᛲᛴ(1)) && (r2 = ((ᲇᛴᲀᲈ) getFocusOwner()).ᛴᛱᛲᛵ()) != null) {
                    ᛴᛶᛴᲀ r3 = ᛴᛵᲈᛷ.ᲁᛱᲇᛳ(r2);
                    ᲀᛸᛱᲇ r4 = ᛳᛱᛶᛸ.ᛶᛲᲁᲀ(r3).ᲇᲈᛷᲈ(r3, true);
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L);
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                    if (!((fIntBitsToFloat >= r4.ᛶᛴᛵᲁ) & (fIntBitsToFloat < r4.ᲇᛲᛲᛳ) & (fIntBitsToFloat2 >= r4.ᲈᛵᲇᛶ) & (fIntBitsToFloat2 < r4.ᛸᛲᛵᲁ))) {
                        ((ᲇᛴᲀᲈ) getFocusOwner()).ᲈᛵᲇᛶ(8, false, true);
                    }
                }
            }
            if ((i & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, InvocationTargetException {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        ᲀᛸᛱᲇ r1;
        if (view == null || this.ᛲᲁᛷᛶ.ᛶᛴᛵᲁ) {
            return super.focusSearch(view, i);
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) getRootView(), view, i);
        if (viewFindNextFocus != null && !viewFindNextFocus.equals(this)) {
            ViewParent parent = viewFindNextFocus.getParent();
            while (true) {
                if (parent == null) {
                    viewFindNextFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        } else {
            viewFindNextFocus = null;
            break;
        }
        if (view == this) {
            ᛴᛵᛳᛷ r2 = ᛷᛴᛱᲀ.ᲁᲈᛳᛸ((ᛴᛵᛳᛷ) ((ᲇᛴᲀᲈ) getFocusOwner()).ᛸᛳᛱᛷ);
            r1 = r2 != null ? ᛷᛴᛱᲀ.ᛶᛲᲁᲀ(r2) : null;
            if (r1 == null) {
                r1 = ᛳᛵᛸᛷ.ᛶᛴᛵᲁ(view, this);
            }
        } else {
            r1 = ᛳᛵᛸᛷ.ᛶᛴᛵᲁ(view, this);
        }
        ᛸᛱᛲᲀ r3 = ᛳᛵᛸᛷ.ᲈᛵᲇᛶ(i);
        byte b = r3 != null ? r3.ᛶᛴᛵᲁ : (byte) 6;
        ᛶᲀᛳᛲ r4 = new ᛶᲀᛳᛲ();
        if (((ᲇᛴᲀᲈ) getFocusOwner()).ᲇᛸᛵᛶ(b, r1, new ᲁᛷᛸᲇ(r4, (byte) 3)) == null) {
            return view;
        }
        Object obj = r4.ᛴᛱᛲᛵ;
        if (obj == null) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i);
            }
        } else if (viewFindNextFocus == null || b == 1 || b == 2 || ᲈᛳᛷᛷ.ᛸᛴᲈᛳ(ᛷᛴᛱᲀ.ᛶᛲᲁᲀ((ᛴᛵᛳᛷ) obj), ᛳᛵᛸᛷ.ᛶᛴᛵᲁ(viewFindNextFocus, this), r1, b)) {
            return this;
        }
        return viewFindNextFocus;
    }

    public final ᛸᛴᛲᛱ getAndroidViewsHandler$ui() {
        if (this.ᛷᲀᛸᛶ == null) {
            ᛸᛴᛲᛱ r0 = new ᛸᛴᛲᛱ(getContext());
            this.ᛷᲀᛸᛶ = r0;
            addView(r0, -1);
            requestLayout();
        }
        return this.ᛷᲀᛸᛶ;
    }

    public ᛲᛱᲇᛵ getAutofill() {
        return this.ᛳᲁᲇ;
    }

    public ᛴᲈᲁᲁ getAutofillManager() {
        return this.ᛶᛱᛸᛲ;
    }

    public ᛴᲇᛵᛵ getAutofillTree() {
        return this.ᲁᛱᲀᲈ;
    }

    public final ᛵᲀᛴᲁ getComposeViewContext() {
        return get_composeViewContext();
    }

    public final boolean getComposeViewContextIncrementedDuringInit$ui() {
        return this.ᛵᛸᲈᲀ;
    }

    public final Configuration getConfiguration() {
        return (Configuration) this.ᛶᛵ.getValue();
    }

    public final ᛴᛸᲁᛵ getContentCaptureManager$ui() {
        return this.ᲀᲈᛳᲁ;
    }

    public ᲁᲇᛷᛱ getCoroutineContext() {
        return this.ᲁᛵᲀᛵ;
    }

    public ᛵᲇᛳᲀ getDensity() {
        return (ᛵᲇᛳᲀ) this.ᲇᲈᛱᛵ.getValue();
    }

    public ᲀᛸᛱᲇ getEmbeddedViewFocusRect() {
        if (isFocused()) {
            ᛴᛵᛳᛷ r2 = ᛷᛴᛱᲀ.ᲁᲈᛳᛸ((ᛴᛵᛳᛷ) ((ᲇᛴᲀᲈ) getFocusOwner()).ᛸᛳᛱᛷ);
            if (r2 != null) {
                return ᛷᛴᛱᲀ.ᛶᛲᲁᲀ(r2);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return ᛳᛵᛸᛷ.ᛶᛴᛵᲁ(viewFindFocus, this);
        }
        return null;
    }

    public ᛳᛲᛱᛷ getFocusOwner() {
        return this.ᛸᛳᛶᲁ;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        ᲀᛸᛱᲇ embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.ᛶᛴᛵᲁ);
            rect.top = Math.round(embeddedViewFocusRect.ᲈᛵᲇᛶ);
            rect.right = Math.round(embeddedViewFocusRect.ᲇᛲᛲᛳ);
            rect.bottom = Math.round(embeddedViewFocusRect.ᛸᛲᛵᲁ);
            return;
        }
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲇᛴᲀᲈ) getFocusOwner()).ᲇᛸᛵᛶ(6, null, ᲀᛷᛱᲁ.ᲁᲈᲁᛶ), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public ᲈᲁᛶ getFontFamilyResolver() {
        return (ᲈᲁᛶ) this.ᛸᛸᛶᲈ.getValue();
    }

    public ᛶᛵᲈᛷ getFontLoader() {
        return this.ᛳᛶᲇᛵ;
    }

    public final ᛳᛳᛲᛷ getFrameEndScheduler$ui() {
        return this.ᛷᲈᛸᲀ;
    }

    public ᛴᛴᛱᛵ getGraphicsContext() {
        return this.ᛵᛸᛵᛴ;
    }

    public ᲀᛷᛸ getHapticFeedBack() {
        return this.ᛲᛶᲀᲀ;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return ((ᛸᲀᲈᛷ) this.ᛲᲁᛷᛶ.ᛸᛲᛵᲁ).ᛳᲈᲁᛲ() || !this.ᲁᛱᲇᛳ.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public ᛱᛱᛶᲁ getInputModeManager() {
        return this.ᲇᲀᛵᛴ;
    }

    public final ᛲᛳᛶᛳ getInsetsListener() {
        return this.ᛳᲈᲁᛲ;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.ᛸᲀᲇᛲ;
    }

    @Override // android.view.View, android.view.ViewParent
    public ᲀᲈᲈᲁ getLayoutDirection() {
        return (ᲀᲈᲈᲁ) this.ᛲᛸᛱᛷ.getValue();
    }

    public ᲁᛵᛵᲇ getLocaleList() {
        return (ᲁᛵᛵᲇ) this.ᛴᛸᲁᛷ.getValue();
    }

    public long getMeasureIteration() {
        if (this.ᛲᲁᛷᛶ.ᛶᛴᛵᲁ) {
            return 1L;
        }
        ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("measureIteration should be only used during the measure/layout pass");
        return 1L;
    }

    public ᛷᛴᛱᛸ getModifierLocalManager() {
        return this.ᛷᛵᲈᛱ;
    }

    public ᲈᛲᛵᛷ getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    public ᛵᲈᛸᛶ getPlacementScope() {
        int i = ᛷᛵᛸᲇ.ᲈᛵᲇᛶ;
        return new ᲀᲈᲇᛵ(this, (byte) 1);
    }

    public ᛳᛶᛸᛴ getPointerIconService() {
        return this.ᛶᛶᛴᛶ;
    }

    public final ᲀᛳᛸᲇ getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui() {
        return this.ᛸᛳᛱᛷ;
    }

    public ᛱᛳᛲᛲ getRectManager() {
        return this.ᲇᲀᛴᛸ;
    }

    public ᛵᲁᲇᛶ getRetainedValuesStore() {
        return this.ᛶᛲᲁᲀ;
    }

    public ᲀᛷᲈᲁ getRoot() {
        return this.ᛲᲀᛳᛶ;
    }

    public ᛲᛴ getRootForTest() {
        return this;
    }

    public final boolean getScrollCaptureInProgress$ui() {
        ᛸᛴᲀᲈ r2;
        if (Build.VERSION.SDK_INT < 31 || (r2 = this.ᛶᛴᛵᛷ) == null) {
            return false;
        }
        return ((Boolean) ((ᛳᛷᲀᛴ) r2.ᛲᛲᛸᲈ).getValue()).booleanValue();
    }

    public ᛲᛳᛵᛱ getSemanticsOwner() {
        return this.ᛱᛸᛷᛸ;
    }

    public ᛸᛸᛲᛳ getSharedDrawScope() {
        return this.ᲀᛵᛵᲁ;
    }

    public boolean getShowLayoutBounds() {
        return ᛶᲁᛴᲁ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(this);
    }

    public ᛱᲀᛶᲈ getSnapshotObserver() {
        return this.ᛳᛱᲈᛳ;
    }

    public ᲇᛴᛵᛲ getSoftwareKeyboardController() {
        ᛵᛴᛷᛳ r0 = this.ᛸᛷᛶᛳ;
        if (r0 != null) {
            return r0;
        }
        ᛵᛴᛷᛳ r1 = new ᛵᛴᛷᛳ(getTextInputService());
        this.ᛸᛷᛶᛳ = r1;
        return r1;
    }

    public ᛷᛸᛶᛱ getTextInputService() {
        ᛷᛸᛶᛱ r0 = this.ᲈᛵᛷᛶ;
        if (r0 != null) {
            return r0;
        }
        ᛷᛸᛶᛱ r1 = new ᛷᛸᛶᛱ(getLegacyTextInputServiceAndroid());
        this.ᲈᛵᛷᛶ = r1;
        return r1;
    }

    public ᛴᛲᛳᛷ getTextToolbar() {
        return this.ᲈᲇᛱᲀ;
    }

    public final ᛳᛲᲀ getUncaughtExceptionHandler$ui() {
        return null;
    }

    public View getView() {
        return this;
    }

    public ᛴᲇᛶᛷ getViewConfiguration() {
        return this.ᲇᲈᛷᲈ;
    }

    public final ᛳᛲᛸᛶ getViewTreeOwners() {
        ᲁᛸᛵᛴ.ᲇᲈᛱᛵ(this.ᛳᛵᲀᛶ.getValue());
        return null;
    }

    public ᛱᲀᛴᛵ getWindowInfo() {
        return getComposeViewContext().ᲁᛵᲀᛵ;
    }

    public final ᲈᛵᛲ get_autofillManager$ui() {
        return this.ᛶᛱᛸᛲ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ᛵᲁᲇᛶ r1;
        Object obj;
        super.onAttachedToWindow();
        setAttached(true);
        this.ᛳᲈᲁᛲ.onViewAttachedToWindow(this);
        int i = 0;
        Object[] objArr = 0;
        if (ᲇᛷᛸᛴ == null) {
            ᲁᲁᛸᛳ r2 = new ᲁᲁᛸᛳ(objArr == true ? 1 : 0);
            ᲇᛷᛸᛴ = r2;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            try {
                if (ᛴᛲᲈᲇ == null) {
                    ᛴᛲᲈᲇ = Class.forName("android.os.SystemProperties");
                }
                Method declaredMethod = ᛱᛴᛸ;
                if (declaredMethod == null) {
                    StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                    Class cls = ᛴᛲᲈᲇ;
                    declaredMethod = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                    ᛱᛴᛸ = declaredMethod;
                }
                if (declaredMethod != null) {
                    declaredMethod.invoke(null, r2);
                }
            } catch (Throwable unused) {
            }
            StrictMode.setVmPolicy(vmPolicy);
        }
        ᛸᛱᛴᛸ r3 = ᲇᲇᛸᲁ;
        synchronized (r3) {
            r3.ᛶᛴᛵᲁ(this);
        }
        if (!this.ᛵᛸᲈᲀ) {
            getComposeViewContext().ᲇᛲᛲᛳ();
        }
        this.ᛵᛸᲈᲀ = false;
        ᛶᛲᲁᲀ(getRoot());
        ᲁᲈᛳᛸ(getRoot());
        ᲁᛶᲁᲇ r4 = getSnapshotObserver().ᛶᛴᛵᲁ;
        ᲁᲈᛳᛸ r5 = r4.ᛸᛲᛵᲁ;
        ᛲᲁᲈᲇ.ᲈᛵᲇᛶ(ᛲᲁᲈᲇ.ᛶᛴᛵᲁ);
        synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
            ᛲᲁᲈᲇ.ᲁᲈᲁᛶ = ᲈᛴᛱᛵ.ᛶᛱᲇᛶ(ᛲᲁᲈᲇ.ᲁᲈᲁᛶ, r5);
        }
        r4.ᲁᲈᲁᛶ = new ᛵᛱᛵ(r5, (byte) 7);
        ᛶᛴᛲᲀ r6 = this.ᛳᲁᲇ;
        if (r6 != null) {
            ᛸᛱᲀᛴ r7 = ᛸᛱᲀᛴ.ᛶᛴᛵᲁ;
            r7.getClass();
            ((AutofillManager) r6.ᛸᛳᛱᛷ).registerCallback(r7);
        }
        ᛴᛶᛲᛲ r8 = getComposeViewContext().ᲇᛲᛲᛳ;
        ᛷᛵᲇᲁ r9 = getComposeViewContext().ᲇᛸᛵᛶ;
        ᛳᛳᛲᛷ r10 = this.ᛷᲈᛸᲀ;
        if (r9 == null || r10 == null) {
            r1 = null;
        } else {
            ᛶᛴᛲᲀ r11 = new ᛶᛴᛲᲀ(r9.ᛸᛲᛵᲁ(), new ᲁᛷᛱᲀ((byte) 20), ᛶᛴᛶᛱ.ᲈᛵᲇᛶ);
            ᛱᛲᛸᲁ r12 = ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(ᛷᛶᲈᛶ.class);
            String str = r12.ᲈᛵᲇᛶ();
            if (str == null) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Local and anonymous classes can not be ViewModels");
                return;
            }
            ᛷᛶᲈᛶ r13 = (ᛷᛶᲈᛶ) r11.ᲇᲈᛱᛵ(r12, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
            int id = ((View) getParent()).getId();
            ᛱᛲᛱᲀ r14 = r13.ᲈᛵᲇᛶ;
            Object obj2 = r14.ᲈᛵᲇᛶ(id);
            if (obj2 == null) {
                obj2 = new ᛸᛱᛴᛸ(1);
                r14.ᛲᛲᛸᲈ(id, obj2);
            }
            ᛸᛱᛴᛸ r15 = (ᛸᛱᛴᛸ) obj2;
            Object[] objArr2 = r15.ᛶᛴᛵᲁ;
            int i2 = r15.ᲈᛵᲇᛶ;
            while (true) {
                if (i >= i2) {
                    obj = null;
                    break;
                }
                obj = objArr2[i];
                if (!((ᛴᛵᲇᛸ) obj).ᲇᛲᛲᛳ) {
                    break;
                } else {
                    i++;
                }
            }
            ᛴᛵᲇᛸ r16 = (ᛴᛵᲇᛸ) obj;
            if (r16 == null) {
                r16 = new ᛴᛵᲇᛸ();
                r15.ᛶᛴᛵᲁ(r16);
            }
            r16.ᲇᛲᛲᛳ = true;
            this.ᲁᲈᛳᛸ = r16;
            r1 = r16.ᲈᛵᲇᛶ;
        }
        if (r1 == null) {
            r1 = ᛶᲀᲇᛶ.ᲇᲈᛷᲈ;
        }
        this.ᛶᛲᲁᲀ = r1;
        ᲀᛸᲁᛱ r17 = this.ᛱᲀᛲᲀ;
        if (r17 != null) {
            r17.ᲁᲈᲁᛶ(getComposeViewContext());
            this.ᛱᲀᛲᲀ = null;
        }
        ᲀᲇᛷᛶ r18 = getComposeViewContext().ᲇᛲᛲᛳ.ᲇᛸᛵᛶ();
        r18.ᛶᛴᛵᲁ(this);
        r18.ᛶᛴᛵᲁ(this.ᲀᲈᛳᲁ);
        this.ᲇᲀᛵᛴ.ᛶᛴᛵᲁ.setValue(new ᛶᛶᛵᛷ(isInTouchMode() ? 1 : 2));
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            ᲀᛴᛸᛲ.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(this);
        }
        ᲈᛵᛲ r0 = this.ᛶᛱᛸᛲ;
        if (r0 != null) {
            ((ᛸᛱᛴᛸ) ((ᲇᛴᲀᲈ) getFocusOwner()).ᛶᛲᲁᲀ).ᛶᛴᛵᲁ(r0);
            getSemanticsOwner().ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(r0);
        }
        ((ᛸᛱᛴᛸ) ((ᲇᛴᲀᲈ) getFocusOwner()).ᛶᛲᲁᲀ).ᛶᛴᛵᲁ(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        if (this.ᛶᛱᲇᛶ.get() == null) {
            getLegacyTextInputServiceAndroid().getClass();
            return false;
        }
        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ᲀᲈᛳᲁ(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (this.ᛶᛱᲇᛶ.get() == null) {
            getLegacyTextInputServiceAndroid().getClass();
            return null;
        }
        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        ᛴᛸᲁᛵ r0 = this.ᲀᲈᛳᲁ;
        r0.getClass();
        ᲇᲇᛲᛱ.ᲇᛲᛲᛳ(r0, jArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
        this.ᛳᲈᲁᛲ.onViewDetachedFromWindow(this);
        View view = this.ᛵᛷᛶ;
        if (ᲁᛱᲇᛳ() && view != null) {
            removeView(view);
        }
        ᛸᛱᛴᛸ r1 = ᲇᲇᛸᲁ;
        synchronized (r1) {
            r1.ᲀᛵᛵᲁ(this);
        }
        getComposeViewContext().ᲈᛵᲇᛶ();
        ᛱᲀᛶᲈ snapshotObserver = getSnapshotObserver();
        ᛵᛱᛵ r2 = snapshotObserver.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ;
        if (r2 != null) {
            r2.ᲇᛲᛲᛳ();
        }
        ᲁᛶᲁᲇ r3 = snapshotObserver.ᛶᛴᛵᲁ;
        synchronized (r3.ᛲᛲᛸᲈ) {
            ᛵᲈᛴᛳ r4 = r3.ᛴᛱᛲᛵ;
            Object[] objArr = r4.ᛴᛱᛲᛵ;
            int i = r4.ᲁᲈᲁᛶ;
            for (int i2 = 0; i2 < i; i2++) {
                ᲁᛳᛳᛵ r5 = (ᲁᛳᛳᛵ) objArr[i2];
                r5.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ();
                r5.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
                r5.ᲁᲈᛳᛸ.ᛶᛴᛵᲁ();
                r5.ᛶᛲᲁᲀ.clear();
            }
        }
        ᲀᲇᛷᛶ r6 = getComposeViewContext().ᲇᛲᛲᛳ.ᲇᛸᛵᛶ();
        r6.ᛴᛱᛲᛵ(this.ᲀᲈᛳᲁ);
        r6.ᛴᛱᛲᛵ(this);
        ᛶᛴᛲᲀ r7 = this.ᛳᲁᲇ;
        if (r7 != null) {
            ᛸᛱᲀᛴ r8 = ᛸᛱᲀᛴ.ᛶᛴᛵᲁ;
            r8.getClass();
            ((AutofillManager) r7.ᛸᛳᛱᛷ).unregisterCallback(r8);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        ᛴᛵᲇᛸ r9 = this.ᲁᲈᛳᛸ;
        if (r9 != null) {
            r9.ᲇᛲᛲᛳ = false;
        }
        this.ᲁᲈᛳᛸ = null;
        if (Build.VERSION.SDK_INT >= 31) {
            ᲀᛴᛸᛲ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(this);
        }
        ᲈᛵᛲ r10 = this.ᛶᛱᛸᛲ;
        if (r10 != null) {
            getSemanticsOwner().ᛸᛲᛵᲁ.ᲀᛵᛵᲁ(r10);
            ((ᛸᛱᛴᛸ) ((ᲇᛴᲀᲈ) getFocusOwner()).ᛶᛲᲁᲀ).ᲀᛵᛵᲁ(r10);
        }
        ᛱᛳᛲᛲ rectManager = getRectManager();
        rectManager.ᛴᛱᛲᛵ = rectManager.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ(0L, 0L, null, 0, 0);
        getRectManager().ᛶᛴᛵᲁ();
        ᛱᛳᛲᛲ rectManager2 = getRectManager();
        ᲀᛱᛶ r11 = rectManager2.ᲁᲈᲁᛶ;
        if (r11 != null) {
            rectManager2.ᛶᛴᛵᲁ.removeCallbacks(r11);
            rectManager2.ᲁᲈᲁᛶ = null;
        }
        ((ᛸᛱᛴᛸ) ((ᲇᛴᲀᲈ) getFocusOwner()).ᛶᛲᲁᲀ).ᲀᛵᛵᲁ(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        ᲇᛴᲀᲈ r0 = (ᲇᛴᲀᲈ) getFocusOwner();
        ᛸᲁᛴᛵ.ᲇᛸᛵᛶ((ᛴᛵᛳᛷ) r0.ᛸᛳᛱᛷ, true);
        if (r0.ᛴᛱᛲᛵ() != null) {
            ᛴᛵᛳᛷ r1 = r0.ᛴᛱᛲᛵ();
            r0.ᲁᲈᲁᛶ(null);
            if (r1 != null) {
                r1.ᛲᛸᛱᛷ(ᲇᛸᲇᲁ.ᛴᛱᛲᛵ, ᲇᛸᲇᲁ.ᲁᲈᲁᛶ);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.ᛸᲀᲇᛲ = 0L;
        ᛶᲈᛸ();
        int i = Build.VERSION.SDK_INT;
        if (32 > i || i >= 34) {
            return;
        }
        ᲀᲈᛳᲁ(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("AndroidOwner:onLayout");
        try {
            this.ᛸᲀᲇᛲ = 0L;
            this.ᛲᲁᛷᛶ.ᲇᲈᛱᛵ(this.ᲈᛳᲇᛸ);
            this.ᲇᛳᛸᛱ = null;
            ᛶᲈᛸ();
            if (this.ᛷᲀᛸᛶ != null) {
                Trace.beginSection("AndroidOwner:viewLayout");
                try {
                    getAndroidViewsHandler$ui().layout(0, 0, i3 - i, i4 - i2);
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ᛴᛴᛴᛸ r0 = this.ᛲᲁᛷᛶ;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                ᛶᛲᲁᲀ(getRoot());
            }
            long j = ᛸᛳᛱᛷ(i);
            long j2 = ᛸᛳᛱᛷ(i2);
            long j3 = ᛱᛶᲀᲁ.ᲁᛱᲇᛳ((int) (j >>> 32), (int) (j & 4294967295L), (int) (j2 >>> 32), (int) (j2 & 4294967295L));
            ᛴᲁᛸᛵ r1 = this.ᲇᛳᛸᛱ;
            if (r1 == null) {
                this.ᲇᛳᛸᛱ = new ᛴᲁᛸᛵ(j3);
                this.ᛷᲇᛲᛷ = false;
            } else if (!ᛴᲁᛸᛵ.ᛶᛴᛵᲁ(r1.ᛶᛴᛵᲁ, j3)) {
                this.ᛷᲇᛲᛷ = true;
            }
            r0.ᛶᛱᛳᛸ(j3);
            r0.ᛵᛷᛶ();
            setMeasuredDimension(getRoot().ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛴᛱᛲᛵ, getRoot().ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛲᛲᛸᲈ);
            if (this.ᛷᲀᛸᛶ != null) {
                Trace.beginSection("AndroidOwner:androidViewMeasure");
                try {
                    getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛴᛱᛲᛵ, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛲᛲᛸᲈ, 1073741824));
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure != null) {
            ᲈᛵᛲ r0 = this.ᛶᛱᛸᛲ;
            if (r0 != null) {
                ᲀᛷᲈᲁ r1 = r0.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ;
                AutofillId autofillId = r0.ᛷᲈᛸᲀ;
                String str = r0.ᲀᛵᛵᲁ;
                ᛱᛳᛲᛲ r2 = r0.ᛸᛳᛱᛷ;
                ᲁᛱᛶᛷ.ᛲᲀᛳᛶ(viewStructure, r1, autofillId, str, r2);
                Object[] objArr = ᛵᛱᲁᛲ.ᛶᛴᛵᲁ;
                ᛸᛱᛴᛸ r4 = new ᛸᛱᛴᛸ(2);
                r4.ᛶᛴᛵᲁ(r1);
                r4.ᛶᛴᛵᲁ(viewStructure);
                while (r4.ᛸᛳᛱᛷ()) {
                    ViewStructure viewStructure2 = (ViewStructure) r4.ᛷᲈᛸᲀ(r4.ᲈᛵᲇᛶ - 1);
                    ᛳᛶᛸᲀ r5 = (ᛳᛶᛸᲀ) ((ᲀᛷᲈᲁ) r4.ᛷᲈᛸᲀ(r4.ᲈᛵᲇᛶ - 1)).ᲁᲈᛳᛸ();
                    int i2 = r5.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ᲀᛷᲈᲁ r8 = (ᲀᛷᲈᲁ) r5.get(i3);
                        if (!r8.ᛴᛸᲁᛷ && r8.ᲇᛵᲀᛷ() && r8.ᲀᲈᛳᲁ()) {
                            ᛵᲁᛲᲇ r9 = r8.ᛵᲇᛴᲇ();
                            if (r9 != null) {
                                ᛴᲀᛶᛷ r10 = r9.ᛴᛱᛲᛵ;
                                if (r10.ᲈᛵᲇᛶ(ᲈᛸᲇᲈ.ᛴᛱᛲᛵ) || r10.ᲈᛵᲇᛶ(ᲈᛸᲇᲈ.ᛲᛲᛸᲈ) || r10.ᲈᛵᲇᛶ(ᛲᛵᲁᛷ.ᛵᛷᛶ) || r10.ᲈᛵᲇᛶ(ᛲᛵᲁᛷ.ᛸᛳᛶᲁ)) {
                                    ViewStructure viewStructureNewChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                    ᲁᛱᛶᛷ.ᛲᲀᛳᛶ(viewStructureNewChild, r8, autofillId, str, r2);
                                    r4.ᛶᛴᛵᲁ(r8);
                                    r4.ᛶᛴᛵᲁ(viewStructureNewChild);
                                } else {
                                    r4.ᛶᛴᛵᲁ(r8);
                                    r4.ᛶᛴᛵᲁ(viewStructure2);
                                }
                            } else {
                                r4.ᛶᛴᛵᲁ(r8);
                                r4.ᛶᛴᛵᲁ(viewStructure2);
                            }
                        }
                    }
                }
            }
            ᛶᛴᛲᲀ r11 = this.ᛳᲁᲇ;
            if (r11 != null) {
                ᛴᲇᛵᛵ r3 = (ᛴᲇᛵᛵ) r11.ᲁᲈᲁᛶ;
                LinkedHashMap linkedHashMap = r3.ᛶᛴᛵᲁ;
                LinkedHashMap linkedHashMap2 = r3.ᛶᛴᛵᲁ;
                if (linkedHashMap.isEmpty()) {
                    return;
                }
                int iAddChildCount = viewStructure.addChildCount(linkedHashMap2.size());
                Iterator it = linkedHashMap2.entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    if (entry.getValue() != null) {
                        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                        return;
                    }
                    ViewStructure viewStructureNewChild2 = viewStructure.newChild(iAddChildCount);
                    viewStructureNewChild2.setAutofillId((AutofillId) r11.ᲀᛵᛵᲁ, iIntValue);
                    viewStructureNewChild2.setId(iIntValue, ((ᲈᛲᛵᛷ) r11.ᛲᛲᛸᲈ).getContext().getPackageName(), null, null);
                    viewStructureNewChild2.setAutofillType(1);
                    throw null;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        int toolType = motionEvent.getToolType(i);
        if (!motionEvent.isFromSource(8194) && motionEvent.isFromSource(16386) && (toolType == 2 || toolType == 4)) {
            getPointerIconService().getClass();
        }
        return super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        ᲀᲈᲈᲁ r3;
        if (this.ᲁᲈᲁᛶ) {
            int[] iArr = ᛳᛵᛸᛷ.ᛶᛴᛵᲁ;
            ᲀᲈᲈᲁ r0 = ᲀᲈᲈᲁ.ᛴᛱᛲᛵ;
            if (i != 0) {
                r3 = i != 1 ? null : ᲀᲈᲈᲁ.ᛲᛲᛸᲈ;
            } else {
                r3 = r0;
            }
            if (r3 != null) {
                r0 = r3;
            }
            setLayoutDirection(r0);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        ᛵᛲᛸ r5;
        ᛴᲀᛶᛷ r2;
        if (Build.VERSION.SDK_INT < 31 || this.ᛶᛴᛵᛷ == null) {
            return;
        }
        ᛲᛳᛵᛱ semanticsOwner = getSemanticsOwner();
        getCoroutineContext();
        ᛴᛶᛴ[] r6 = new ᛴᛶᛴ[16];
        ᛵᛲᛸ r7 = semanticsOwner.ᛶᛴᛵᲁ();
        ᛵᲈᛴᛳ r8 = new ᛵᲈᛴᛳ(new ᛵᛲᛸ[16]);
        byte b = 0;
        List list = r7.ᛸᛳᛱᛷ(false, false);
        while (true) {
            r8.ᲇᛲᛲᛳ(r8.ᲁᲈᲁᛶ, list);
            while (true) {
                int i = r8.ᲁᲈᲁᛶ;
                if (i == 0) {
                    Arrays.sort(r6, 0, 0, new ᛸᲁᛱᛸ(new ᲀᛸᲁᛱ[]{ᛵᛵᲁᲁ.ᲀᛵᛵᲁ, ᛵᛵᲁᲁ.ᛷᲈᛸᲀ}, b));
                    return;
                }
                r5 = (ᛵᛲᛸ) r8.ᛷᲈᛸᲀ(i - 1);
                boolean z = ᲁᛱᛶᛷ.ᛸᛴᲈᛳ(r5);
                r2 = r5.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ;
                if (!z && !r2.ᲇᛲᛲᛳ(ᛲᛵᲁᛷ.ᲀᛵᛵᲁ)) {
                    ᛴᛶᛴᲀ r1 = r5.ᛸᛲᛵᲁ();
                    if (r1 == null) {
                        throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("Expected semantics node to have a coordinator.");
                    }
                    ᛱᲈᲇᲁ r0 = ᲀᛵᛴᛶ.ᛱᛸᛷᛸ(ᛳᛱᛶᛸ.ᛲᛲᛸᲈ(r1, true));
                    if (r0.ᛶᛴᛵᲁ >= r0.ᲇᛲᛲᛳ || r0.ᲈᛵᲇᛶ >= r0.ᛸᛲᛵᲁ) {
                    }
                }
            }
            Object obj = r2.ᛲᛲᛸᲈ(ᲈᛸᲇᲈ.ᲇᛸᛵᛶ);
            if (obj == null) {
                obj = null;
            }
            Object obj2 = r2.ᛲᛲᛸᲈ(ᛲᛵᲁᛷ.ᛸᛴᲈᛳ);
            if ((obj2 != null ? obj2 : null) != null) {
                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                return;
            }
            list = r5.ᛸᛳᛱᛷ(false, false);
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        ᛶᲈᛸ();
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        this.ᲇᲀᛵᛴ.ᛶᛴᛵᲁ.setValue(new ᛶᛶᛵᛷ(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        ᛴᛸᲁᛵ r3 = this.ᲀᲈᛳᲁ;
        r3.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            ᲇᲇᛲᛱ.ᛶᛴᛵᲁ(r3, longSparseArray);
        } else {
            r3.ᛴᛱᛲᛵ.post(new ᲈᲈᲁᲀ(r3, longSparseArray, (byte) 0));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        this.ᛴᛴᛷᛸ = true;
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        byte b = 1;
        if (!isFocused()) {
            ᛸᛱᛲᲀ r8 = ᛳᛵᛸᛷ.ᲈᛵᲇᛶ(i);
            byte b2 = r8 != null ? r8.ᛶᛴᛵᲁ : (byte) 7;
            Boolean bool = ((ᲇᛴᲀᲈ) getFocusOwner()).ᲇᛸᛵᛶ(b2, rect != null ? new ᲀᛸᛱᲇ(rect.left, rect.top, rect.right, rect.bottom) : null, new ᲇᛷᲁᛶ(b2, (byte) 0));
            Boolean bool2 = Boolean.TRUE;
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, bool2)) {
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲇᛴᲀᲈ) getFocusOwner()).ᲇᛸᛵᛶ(b2, null, new ᲇᛷᲁᛶ(b2, b)), bool2)) {
                    if (hasFocus() && (b2 == 1 || b2 == 2)) {
                        return ((ᲇᛴᲀᲈ) getFocusOwner()).ᛲᛲᛸᲈ(b2);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.ᲇᛵᲀᛷ.ᛶᛲᲁᲀ = j;
    }

    public final void setComposeViewContext(ᛵᲀᛴᲁ r5) {
        if (getCoroutineContext() != r5.ᲈᛵᲇᛶ.ᛸᛳᛱᛷ() && !((ᛳᛶᛸᲀ) getRoot().ᲁᲈᛳᛸ()).isEmpty()) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("Changing ComposeViewContext cannot change the coroutine context without disposing of the composition first.");
        }
        ᛷᛳᲇᛲ r0 = ᛸᲁᛴᛵ.ᲁᛱᲇᛳ();
        ᲀᛸᲁᛱ r1 = r0 != null ? r0.ᲇᛸᛵᛶ() : null;
        ᛷᛳᲇᛲ r2 = ᛸᲁᛴᛵ.ᛶᛱᛳᛸ(r0);
        try {
            ᛵᲀᛴᲁ r3 = get_composeViewContext();
            ᛸᲁᛴᛵ.ᛶᲈᛸ(r0, r2, r1);
            if (r5 != r3) {
                if (isAttachedToWindow()) {
                    r3.ᲈᛵᲇᛶ();
                    r5.ᲇᛲᛲᛳ();
                }
                set_composeViewContext(r5);
                setCoroutineContext(r5.ᲈᛵᲇᛶ.ᛸᛳᛱᛷ());
            }
        } catch (Throwable th) {
            ᛸᲁᛴᛵ.ᛶᲈᛸ(r0, r2, r1);
            throw th;
        }
    }

    public final void setComposeViewContextIncrementedDuringInit$ui(boolean z) {
        this.ᛵᛸᲈᲀ = z;
    }

    public final void setConfiguration(Configuration configuration) {
        this.ᛶᛵ.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(ᛴᛸᲁᛵ r1) {
        this.ᲀᲈᛳᲁ = r1;
    }

    public void setCoroutineContext(ᲁᲇᛷᛱ r1) {
        this.ᲁᛵᲀᛵ = r1;
    }

    public final void setFrameEndScheduler$ui(ᛳᛳᛲᛷ r1) {
        this.ᛷᲈᛸᲀ = r1;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j) {
        this.ᛸᲀᲇᛲ = j;
    }

    public final void setOnReadyForComposition(ᲀᛸᲁᛱ r2) {
        getDerivedIsAttached();
        if (isAttachedToWindow() || this.ᛵᛸᲈᲀ) {
            r2.ᲁᲈᲁᛶ(getComposeViewContext());
        } else {
            this.ᛱᲀᛲᲀ = r2;
        }
    }

    public final void setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui(ᲀᛳᛸᲇ r1) {
        this.ᛸᛳᛱᛷ = r1;
    }

    public void setShowLayoutBounds(boolean z) {
    }

    public void setUncaughtExceptionHandler(ᛳᛲᲀ r1) {
        this.ᛲᲁᛷᛶ.getClass();
    }

    public final void setUncaughtExceptionHandler$ui(ᛳᛲᲀ r1) {
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final int ᛱᛸᛷᛸ(MotionEvent motionEvent) {
        Object obj;
        if (this.ᛴᛴᛷᛸ) {
            this.ᛴᛴᛷᛸ = false;
            ᲁᛵᛷᛲ r0 = getComposeViewContext().ᲁᛵᲀᛵ;
            ᛲᛵᲈᲀ.ᛶᛴᛵᲁ.setValue(new ᲁᛵᛷᛶ(motionEvent.getMetaState()));
        }
        ᛳᛶᲈᛴ r1 = this.ᲇᛱᲈᛵ;
        ᲇᛱᛳᛶ r2 = r1.ᲇᛲᛲᛳ(motionEvent, this);
        int actionMasked = motionEvent.getActionMasked();
        ᛱᛷᛷᛲ r4 = this.ᲁᛳᛵᲀ;
        if (r2 == null) {
            if (!r4.ᛶᛴᛵᲁ) {
                ((ᛴᛳᛵᛵ) ((ᛸᛴᲀᲈ) r4.ᛸᛲᛵᲁ).ᛲᛲᛸᲈ).ᛶᛴᛵᲁ();
                ((ᛶᛱᛵᲀ) r4.ᲇᛲᛲᛳ).ᲇᛲᛲᛳ();
            }
            return 0;
        }
        ArrayList arrayList = (ArrayList) r2.ᛲᛲᛸᲈ;
        int size = arrayList.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i = size - 1;
            obj = arrayList.get(size);
            if (!((ᛴᲀᛸᲁ) obj).ᲇᛸᛵᛶ || (actionMasked != 0 && actionMasked != 5)) {
                if (i < 0) {
                    obj = null;
                    break;
                }
                size = i;
            } else {
                break;
            }
        }
        ᛴᲀᛸᲁ r5 = (ᛴᲀᛸᲁ) obj;
        if (r5 != null) {
            this.ᛲᛲᛸᲈ = r5.ᛸᛲᛵᲁ;
        }
        int i2 = r4.ᛶᛴᛵᲁ(r2, this, ᲇᲈᛱᛵ(motionEvent));
        r2.ᲁᲈᲁᛶ = null;
        if ((actionMasked != 0 && actionMasked != 5) || (i2 & 1) != 0) {
            return i2;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        r1.ᲇᛲᛲᛳ.delete(pointerId);
        r1.ᲈᛵᲇᛶ.delete(pointerId);
        return i2;
    }

    public final boolean ᛲᲀᛳᛶ() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void ᛳᲈᲁᛲ(MotionEvent motionEvent) {
        this.ᛸᲀᲇᛲ = AnimationUtils.currentAnimationTimeMillis();
        ᛸᛶᲁᛱ r0 = this.ᲇᛸᛶᲈ;
        float[] fArr = this.ᲈᛴᛸᲀ;
        r0.ᛶᛴᛵᲁ(this, fArr);
        ᛴᛸᛳᛶ.ᛲᛴᲁᛷ(fArr, this.ᛸᛲᛱᲀ);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long j = ᛱᛵᲀᛸ.ᲈᛶᛱᛳ(fArr, (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L));
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (j >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (j & 4294967295L));
        this.ᛲᛲᛱᲀ = (((long) Float.floatToRawIntBits(rawX)) << 32) | (((long) Float.floatToRawIntBits(rawY)) & 4294967295L);
    }

    public final boolean ᛵᛷᛶ(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.ᲈᛸᲇᛴ) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final void ᛵᛸᛵᛴ(float f) {
        if (ᲁᛱᲇᛳ()) {
            if (f > 0.0f) {
                if (Float.isNaN(this.ᛳᛷᲀᛵ) || f > this.ᛳᛷᲀᛵ) {
                    this.ᛳᛷᲀᛵ = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                if (Float.isNaN(this.ᲈᛷᛵᛱ) || f < this.ᲈᛷᛵᛱ) {
                    this.ᲈᛷᛵᛱ = f;
                }
            }
        }
    }

    public final void ᛵᲇᛴᲇ(ᲀᛷᲈᲁ r4) {
        ᛵᲇᛷᲁ r0 = this.ᲇᛵᲀᛷ;
        r0.ᛳᲈᲁᛲ = true;
        if (r0.ᛵᲇᛴᲇ()) {
            r0.ᛸᛴᲈᛳ(r4);
        }
        ᛴᛸᲁᛵ r3 = this.ᲀᲈᛳᲁ;
        r3.ᛷᲈᛸᲀ = true;
        if (r3.ᲁᲈᲁᛶ()) {
            r3.ᲁᲈᛳᛸ.ᛸᛳᛶᲁ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
        }
    }

    public final void ᛶᛱᛳᛸ() {
        ᛵᲇᛷᲁ r0 = this.ᲇᛵᲀᛷ;
        r0.ᛳᲈᲁᛲ = true;
        Handler handler = r0.ᛸᛳᛱᛷ.getHandler();
        if (r0.ᛵᲇᛴᲇ() && !r0.ᛵᛱᛲᛴ && handler != null) {
            r0.ᛵᛱᛲᛴ = true;
            handler.post(r0.ᲇᛱᲈᛵ);
        }
        ᛴᛸᲁᛵ r4 = this.ᲀᲈᛳᲁ;
        r4.ᛷᲈᛸᲀ = true;
        Handler handler2 = r4.ᛴᛱᛲᛵ.getHandler();
        if (!r4.ᲁᲈᲁᛶ() || r4.ᛵᛷᛶ || handler2 == null) {
            return;
        }
        r4.ᛵᛷᛶ = true;
        handler2.post(r4.ᛸᛳᛶᲁ);
    }

    public final void ᛶᛲᲁᲀ(ᲀᛷᲈᲁ r4) {
        this.ᛲᲁᛷᛶ.ᲈᛴᛱᲇ(r4, false);
        ᛵᲈᛴᛳ r5 = r4.ᲈᛴᛱᲇ();
        Object[] objArr = r5.ᛴᛱᛲᛵ;
        int i = r5.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ᛶᛲᲁᲀ((ᲀᛷᲈᲁ) objArr[i2]);
        }
    }

    @Override // yyds.ᲈᛱᛱᛲ
    public final void ᛶᛴᛵᲁ(ᛴᛵᛳᛷ r13, ᛴᛵᛳᛷ r14) {
        ᛶᛸᲁᛳ r12;
        boolean z;
        ᛶᛸᲁᛳ r15;
        boolean z2;
        if (r13 != null) {
            ᛴᛵᛳᛷ r16 = r13;
            if (!r16.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
            }
            ᲁᛱᛵᲁ r17 = r16.ᛴᛱᛲᛵ;
            ᲀᛷᲈᲁ r18 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r13);
            ᛷᛲᛱᲇ r0 = null;
            ArrayList arrayList = null;
            while (r18 != null) {
                if ((((ᲁᛱᛵᲁ) r18.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 2097152) != 0) {
                    while (r17 != null) {
                        if ((r17.ᲁᲈᲁᛶ & 2097152) != 0) {
                            ᲁᛱᛵᲁ r7 = r17;
                            ᛵᲈᛴᛳ r8 = null;
                            while (r7 != null) {
                                if (r7 instanceof ᛲᛴᛶᲈ) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(r7);
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2 && (r7.ᲁᲈᲁᛶ & 2097152) != 0 && (r7 instanceof ᛵᛶᛴ)) {
                                    int i = 0;
                                    for (ᲁᛱᛵᲁ r9 = ((ᛵᛶᛴ) r7).ᛵᲇᛴᲇ; r9 != null; r9 = r9.ᛷᲈᛸᲀ) {
                                        if ((r9.ᲁᲈᲁᛶ & 2097152) != 0) {
                                            i++;
                                            if (i == 1) {
                                                r7 = r9;
                                            } else {
                                                if (r8 == null) {
                                                    r8 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                }
                                                if (r7 != null) {
                                                    r8.ᲈᛵᲇᛶ(r7);
                                                    r7 = null;
                                                }
                                                r8.ᲈᛵᲇᛶ(r9);
                                            }
                                        }
                                    }
                                    if (i != 1) {
                                    }
                                }
                                r7 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r8);
                            }
                        }
                        r17 = r17.ᲀᛵᛵᲁ;
                    }
                }
                r18 = r18.ᛸᛳᛶᲁ();
                r17 = (r18 == null || (r15 = r18.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r15.ᲀᛵᛵᲁ;
            }
            if (arrayList != null) {
                if (r14 != null) {
                    if (!r14.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                        ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                    }
                    ᲁᛱᛵᲁ r19 = r14.ᛴᛱᛲᛵ;
                    ᲀᛷᲈᲁ r110 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r14);
                    ᛷᛲᛱᲇ r111 = null;
                    while (r110 != null) {
                        if ((((ᲁᛱᛵᲁ) r110.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 2097152) != 0) {
                            while (r19 != null) {
                                if ((r19.ᲁᲈᲁᛶ & 2097152) != 0) {
                                    ᲁᛱᛵᲁ r1 = r19;
                                    ᛵᲈᛴᛳ r10 = null;
                                    while (r1 != null) {
                                        if (r1 instanceof ᛲᛴᛶᲈ) {
                                            if (r111 == null) {
                                                int i2 = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
                                                r111 = new ᛷᛲᛱᲇ();
                                            }
                                            r111.ᛶᛴᛵᲁ(r1);
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (z && (r1.ᲁᲈᲁᛶ & 2097152) != 0 && (r1 instanceof ᛵᛶᛴ)) {
                                            int i3 = 0;
                                            for (ᲁᛱᛵᲁ r11 = ((ᛵᛶᛴ) r1).ᛵᲇᛴᲇ; r11 != null; r11 = r11.ᛷᲈᛸᲀ) {
                                                if ((r11.ᲁᲈᲁᛶ & 2097152) != 0) {
                                                    i3++;
                                                    if (i3 == 1) {
                                                        r1 = r11;
                                                    } else {
                                                        if (r10 == null) {
                                                            r10 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                        }
                                                        if (r1 != null) {
                                                            r10.ᲈᛵᲇᛶ(r1);
                                                            r1 = null;
                                                        }
                                                        r10.ᲈᛵᲇᛶ(r11);
                                                    }
                                                }
                                            }
                                            if (i3 != 1) {
                                            }
                                        }
                                        r1 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r10);
                                    }
                                }
                                r19 = r19.ᲀᛵᛵᲁ;
                            }
                        }
                        r110 = r110.ᛸᛳᛶᲁ();
                        r19 = (r110 == null || (r12 = r110.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r12.ᲀᛵᛵᲁ;
                    }
                    r0 = r111;
                }
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ᛲᛴᛶᲈ r112 = (ᛲᛴᛶᲈ) arrayList.get(i4);
                    if (!(r0 != null ? r0.ᲇᛲᛲᛳ(r112) : false)) {
                        r112.ᛵᲇᛴᲇ();
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    public final void ᛶᲈᛸ() {
        boolean z;
        int i;
        int[] iArr = this.ᛸᲁᲈᲀ;
        getLocationOnScreen(iArr);
        long j = this.ᲀᛷᛲᲈ;
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        int i4 = iArr[0];
        if (i2 == i4 && i3 == iArr[1] && this.ᛸᲀᲇᛲ >= 0) {
            z = false;
        } else {
            this.ᲀᛷᛲᲈ = (((long) i4) << 32) | (((long) iArr[1]) & 4294967295L);
            if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
                z = false;
            } else {
                ᛵᲈᛴᛳ r1 = getRoot().ᲈᛴᛱᲇ();
                Object[] objArr = r1.ᛴᛱᛲᛵ;
                int i5 = r1.ᲁᲈᲁᛶ;
                for (int i6 = 0; i6 < i5; i6++) {
                    ((ᲀᛷᲈᲁ) objArr[i6]).ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛶᛵᛵᛷ();
                }
                z = true;
            }
        }
        ᲇᲈᛷᲈ();
        View rootView = this.ᛲᛱᛴᛸ;
        if (rootView == null) {
            rootView = getRootView();
            this.ᛲᛱᛴᛸ = rootView;
        }
        ᛱᛳᛲᛲ rectManager = getRectManager();
        long j2 = this.ᲀᛷᛲᲈ;
        long j3 = ᲁᛱᛶᛷ.ᛱᛸᛷᛸ(this.ᛲᛲᛱᲀ);
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        rectManager.getClass();
        float[] fArr = this.ᲈᛴᛸᲀ;
        if (fArr.length < 16) {
            i = 0;
        } else {
            i = (((fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f) ? 1 : 0) << 1) | ((fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f) ? 1 : 0);
        }
        ᛵᛸᛳᛷ r10 = rectManager.ᲇᛲᛲᛳ;
        if ((i & 2) != 0) {
            fArr = null;
        }
        rectManager.ᛴᛱᛲᛵ = r10.ᛶᛴᛵᲁ(j2, j3, fArr, width, height) || rectManager.ᛴᛱᛲᛵ;
        this.ᛲᲁᛷᛶ.ᲇᛸᛵᛶ(z);
        getRectManager().ᛶᛴᛵᲁ();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008b  */
    public final int ᛷᲈᛸᲀ(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int actionMasked;
        ᲈᛲᛵᛷ r1;
        removeCallbacks(this.ᛱᛸᛷᲁ);
        try {
            ᛳᲈᲁᛲ(motionEvent);
            this.ᲇᛴᲈᲈ = true;
            ᲁᛵᲀᛵ(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent3 = this.ᲈᛸᲇᛴ;
                boolean z = motionEvent3 != null && motionEvent3.getToolType(0) == 3;
                ᛱᛷᛷᛲ r13 = this.ᲁᛳᛵᲀ;
                if (motionEvent3 != null) {
                    try {
                        if (!((motionEvent3.getSource() == motionEvent.getSource() && motionEvent3.getToolType(0) == motionEvent.getToolType(0)) ? false : true)) {
                            motionEvent2 = motionEvent3;
                        } else if (motionEvent3.getButtonState() != 0 || (actionMasked = motionEvent3.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            motionEvent2 = motionEvent3;
                            if (!r13.ᛶᛴᛵᲁ) {
                                ((ᛴᛳᛵᛵ) ((ᛸᛴᲀᲈ) r13.ᛸᛲᛵᲁ).ᛲᛲᛸᲈ).ᛶᛴᛵᲁ();
                                ((ᛶᛱᛵᲀ) r13.ᲇᛲᛲᛳ).ᲇᛲᛲᛳ();
                            }
                        } else if (motionEvent3.getActionMasked() == 10 || !z) {
                            motionEvent2 = motionEvent3;
                        } else {
                            ᲇᛵᲀᛷ(motionEvent3, 10, motionEvent3.getEventTime(), true);
                            motionEvent2 = motionEvent3;
                        }
                    } catch (Throwable th) {
                        th = th;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    motionEvent2 = motionEvent3;
                }
                boolean z2 = motionEvent.getToolType(0) == 3;
                if (z || !z2 || actionMasked2 == 3 || actionMasked2 == 9 || !ᲇᲈᛱᛵ(motionEvent)) {
                    r1 = this;
                } else {
                    r1 = this;
                    r1.ᲇᛵᲀᛷ(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent4 = r1.ᲈᛸᲇᛴ;
                if (motionEvent4 != null && motionEvent4.getAction() == 10) {
                    MotionEvent motionEvent5 = r1.ᲈᛸᲇᛴ;
                    int pointerId = motionEvent5 != null ? motionEvent5.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    ᛳᛶᲈᛴ r3 = r1.ᲇᛱᲈᛵ;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            r3.ᲇᛲᛲᛳ.delete(pointerId);
                            r3.ᲈᛵᲇᛶ.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent6 = r1.ᲈᛸᲇᛴ;
                        float x = motionEvent6 != null ? motionEvent6.getX() : Float.NaN;
                        MotionEvent motionEvent7 = r1.ᲈᛸᲇᛴ;
                        boolean z3 = (x == motionEvent.getX() && (motionEvent7 != null ? motionEvent7.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent8 = r1.ᲈᛸᲇᛴ;
                        boolean z4 = (motionEvent8 != null ? motionEvent8.getEventTime() : -1L) != motionEvent.getEventTime();
                        if (z3 || z4) {
                            if (pointerId >= 0) {
                                r3.ᲇᛲᛲᛳ.delete(pointerId);
                                r3.ᲈᛵᲇᛶ.delete(pointerId);
                            }
                            ᛶᛱᛵᲀ r0 = (ᛶᛱᛵᲀ) r13.ᲇᛲᛲᛳ;
                            if (r0.ᛸᛲᛵᲁ) {
                                r0.ᛸᛲᛵᲁ = true;
                            } else {
                                r0.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ();
                            }
                        }
                    }
                }
                r1.ᲈᛸᲇᛴ = MotionEvent.obtainNoHistory(motionEvent);
                int i = ᛱᛸᛷᛸ(motionEvent);
                Trace.endSection();
                r1.ᲇᛴᲈᲈ = false;
                return i;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            this.ᲇᛴᲈᲈ = false;
            throw th3;
        }
    }

    public final long ᛸᛳᛶᲁ(long j) {
        ᲇᲈᛷᲈ();
        long j2 = ᛱᛵᲀᛸ.ᲈᛶᛱᛳ(this.ᲈᛴᛸᲀ, j);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.ᛲᛲᛱᲀ >> 32)) + Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.ᛲᛲᛱᲀ & 4294967295L)) + Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public final void ᛸᛴᲈᛳ(ᲀᛷᲈᲁ r7, boolean z, boolean z2) {
        ᲀᛷᲈᲁ r9;
        ᲀᛷᲈᲁ r10;
        ᛴᛴᛴᛸ r0 = this.ᛲᲁᛷᛶ;
        if (!z) {
            if (r0.ᲈᛴᛱᲇ(r7, z2)) {
                ᲁᛵᛵᛶ(r7);
                return;
            }
            return;
        }
        ᛸᲀᲈᛷ r8 = (ᛸᲀᲈᛷ) r0.ᛸᛲᛵᲁ;
        ᲀᛷᲈᲁ r1 = r7.ᛶᛲᲁᲀ;
        ᲈᛷᲀᛳ r2 = r7.ᛵᛸᛵᛴ;
        if (r1 == null) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r2.ᛸᛲᛵᲁ);
        if (i != 0) {
            if (i == 1) {
                return;
            }
            if (i != 2 && i != 3) {
                if (i != 4) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return;
                }
                if (!r2.ᲇᛸᛵᛶ || z2) {
                    r2.ᲇᛸᛵᛶ = true;
                    r2.ᲇᲈᛱᛵ.ᛶᛱᛳᛸ = true;
                    if (r7.ᛴᛸᲁᛷ) {
                        return;
                    }
                    if ((ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7.ᛶᲈᛸ(), Boolean.TRUE) || ᛴᛴᛴᛸ.ᲁᲈᛳᛸ(r7)) && ((r9 = r7.ᛸᛳᛶᲁ()) == null || !r9.ᛵᛸᛵᛴ.ᲇᛸᛵᛶ)) {
                        r8.ᲇᛲᛲᛳ(1, r7);
                    } else if ((r7.ᲀᲈᛳᲁ() || ᛴᛴᛴᛸ.ᛶᛲᲁᲀ(r7)) && ((r10 = r7.ᛸᛳᛶᲁ()) == null || !r10.ᛲᛴᲁᛷ())) {
                        r8.ᲇᛲᛲᛳ(3, r7);
                    }
                    if (r0.ᲈᛵᲇᛶ) {
                        return;
                    }
                    ᲁᛵᛵᛶ(r7);
                    return;
                }
                return;
            }
        }
        ((ᛵᲈᛴᛳ) r0.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ(new ᛳᛳᛶᲇ(r7, true, z2));
    }

    public final void ᲀᛵᛵᲁ(ᲀᛷᲈᲁ r1, boolean z) {
        this.ᛲᲁᛷᛶ.ᲀᛵᛵᲁ(r1, z);
    }

    public final void ᲀᲈᛳᲁ(Configuration configuration) {
        ᛳᛷᲀᛴ r4;
        Configuration configuration2 = getConfiguration();
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale != configuration.fontScale || configuration2.densityDpi != configuration.densityDpi) {
            setDensity(ᛲᲈᛴᛵ.ᛶᛴᛵᲁ(getContext()));
        }
        if ((configuration2.diff(configuration) & (-1342235264)) == 0 || (r4 = this.ᛵᲇᛴᲇ.ᲈᛵᲇᛶ) == null) {
            return;
        }
        r4.setValue(ᛴᛵᲈᛷ.ᛸᛲᛵᲁ(this));
    }

    public final void ᲁᛵᛵᛶ(ᲀᛷᲈᲁ r4) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (r4 != null) {
            while (r4 != null && r4.ᲇᲈᛱᛵ() == 1) {
                if (!this.ᛷᲇᛲᛷ) {
                    ᲀᛷᲈᲁ r0 = r4.ᛸᛳᛶᲁ();
                    if (r0 == null) {
                        break;
                    }
                    long j = ((ᛲᲁᲇᛲ) r0.ᛶᲈᛸ.ᲁᲈᲁᛶ).ᛸᛳᛱᛷ;
                    if (ᛴᲁᛸᛵ.ᲇᛸᛵᛶ(j) && ᛴᲁᛸᛵ.ᛸᛲᛵᲁ(j)) {
                        break;
                    }
                }
                r4 = r4.ᛸᛳᛶᲁ();
            }
            if (r4 == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final void ᲁᛵᲀᛵ(boolean z) {
        ᛸᛳᛲᛶ r3;
        ᛴᛴᛴᛸ r0 = this.ᛲᲁᛷᛶ;
        if (((ᛸᲀᲈᛷ) r0.ᛸᛲᛵᲁ).ᛳᲈᲁᛲ() || ((ᛵᲈᛴᛳ) ((ᲇᛱᛳᛶ) r0.ᲇᛸᛵᛶ).ᛲᛲᛸᲈ).ᲁᲈᲁᛶ != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z) {
                try {
                    r3 = this.ᲈᛳᲇᛸ;
                } finally {
                    Trace.endSection();
                }
            } else {
                r3 = null;
            }
            if (r0.ᲇᲈᛱᛵ(r3)) {
                requestLayout();
            }
            r0.ᲇᛸᛵᛶ(false);
            getRectManager().ᛶᛴᛵᲁ();
        }
    }

    @Override // yyds.ᛴᛵᛷᛸ
    public final void ᲇᛲᛲᛳ() {
        ᛴᛴᲀᛳ r4;
        ᛴᛵᲇᛸ r0 = this.ᲁᲈᛳᛸ;
        if (r0 != null) {
            ᛳᛳᛲᛷ r5 = this.ᛷᲈᛸᲀ;
            ᲇᛶᛳᲇ r1 = (ᲇᛶᛳᲇ) r0.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ;
            if (!r1.ᛴᛱᛲᛵ || r1.ᲁᲈᲁᛶ) {
                return;
            }
            try {
                r4 = ((ᛳᲇᛸᲁ) r5).ᛶᛴᛵᲁ.ᲇᲈᛱᛵ(new ᛸᲇᛷᛶ((Object) r0, (byte) 9));
            } catch (CancellationException unused) {
                if (!r1.ᛲᛲᛸᲈ) {
                    if (r1.ᲁᲈᲁᛶ) {
                        ᲈᲀᛸᲇ.ᛶᛴᛵᲁ("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    r1.ᛶᛴᛵᲁ();
                    r1.ᲁᲈᲁᛶ = true;
                }
                r4 = null;
            }
            ᛴᛴᲀᛳ r2 = r0.ᛸᛲᛵᲁ;
            if (r2 != null) {
                r2.cancel();
            }
            r0.ᛸᛲᛵᲁ = r4;
        }
    }

    public final void ᲇᛵᲀᛷ(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerCoordsArr[i3] = new MotionEvent.PointerCoords();
        }
        int i4 = 0;
        while (i4 < pointerCount) {
            int i5 = ((actionIndex < 0 || i4 < actionIndex) ? 0 : 1) + i4;
            motionEvent.getPointerProperties(i5, pointerPropertiesArr[i4]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i4];
            motionEvent.getPointerCoords(i5, pointerCoords);
            long j2 = ᛸᛳᛶᲁ((((long) Float.floatToRawIntBits(pointerCoords.x)) << 32) | (((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L));
            pointerCoords.x = Float.intBitsToFloat((int) (j2 >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (j2 & 4294967295L));
            i4++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        this.ᲁᛳᛵᲀ.ᛶᛴᛵᲁ(this.ᲇᛱᲈᛵ.ᲇᛲᛲᛳ(motionEventObtain, this), this, true);
        motionEventObtain.recycle();
    }

    public final long ᲇᲀᛴᛸ(long j) {
        ᲇᲈᛷᲈ();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.ᛲᛲᛱᲀ >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.ᛲᛲᛱᲀ & 4294967295L));
        return ᛱᛵᲀᛸ.ᲈᛶᛱᛳ(this.ᛸᛲᛱᲀ, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    public final boolean ᲇᲈᛱᛵ(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final void ᲇᲈᛷᲈ() {
        if (this.ᲇᛴᲈᲈ) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.ᛸᲀᲇᛲ) {
            this.ᛸᲀᲇᛲ = jCurrentAnimationTimeMillis;
            ᛸᛶᲁᛱ r0 = this.ᲇᛸᛶᲈ;
            float[] fArr = this.ᲈᛴᛸᲀ;
            r0.ᛶᛴᛵᲁ(this, fArr);
            ᛴᛸᛳᛶ.ᛲᛴᲁᛷ(fArr, this.ᛸᛲᛱᲀ);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.ᛸᲁᲈᲀ;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.ᛲᛲᛱᲀ = (((long) Float.floatToRawIntBits(f - iArr[0])) << 32) | (((long) Float.floatToRawIntBits(f2 - iArr[1])) & 4294967295L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    public final void ᲈᛴᛱᲇ(ᲀᛷᲈᲁ r9, boolean z, boolean z2) {
        ᲈᛷᲀᛳ r0 = r9.ᛵᛸᛵᛴ;
        ᛴᛴᛴᛸ r6 = this.ᛲᲁᛷᛶ;
        if (!z) {
            r6.getClass();
            int i = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r0.ᛸᛲᛵᲁ);
            if (i == 0 || i == 1 || i == 2 || i == 3) {
                return;
            }
            if (i != 4) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
            ᲀᛷᲈᲁ r10 = r9.ᛸᛳᛶᲁ();
            boolean z3 = r10 == null || r10.ᲀᲈᛳᲁ();
            if (!z2) {
                if (r9.ᛲᛴᲁᛷ()) {
                    return;
                }
                if (r9.ᲁᛱᲇᛳ() && r9.ᲀᲈᛳᲁ() == z3 && r9.ᲀᲈᛳᲁ() == r0.ᲇᲈᛱᛵ.ᲈᛴᛱᲇ) {
                    return;
                }
            }
            ᲈᲈᛱᛵ r11 = r0.ᲇᲈᛱᛵ;
            r11.ᲇᲈᛷᲈ = true;
            r11.ᛳᲈᲁᛲ = true;
            if (!r9.ᛴᛸᲁᛷ && r11.ᲈᛴᛱᲇ && z3) {
                if (r10 == null || (!r10.ᲁᛱᲇᛳ() && !r10.ᛲᛴᲁᛷ())) {
                    ((ᛸᲀᲈᛷ) r6.ᛸᛲᛵᲁ).ᲇᛲᛲᛳ(4, r9);
                }
                if (r6.ᲈᛵᲇᛶ) {
                    return;
                }
                ᲁᛵᛵᛶ(null);
                return;
            }
            return;
        }
        ᛸᲀᲈᛷ r12 = (ᛸᲀᲈᛷ) r6.ᛸᛲᛵᲁ;
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r0.ᛸᛲᛵᲁ);
        if (i2 != 0) {
            if (i2 == 1) {
                return;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    return;
                }
                if (i2 != 4) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return;
                }
            }
        }
        if ((r0.ᲇᛸᛵᛶ || r0.ᛴᛱᛲᛵ) && !z2) {
            return;
        }
        r0.ᛴᛱᛲᛵ = true;
        r0.ᛲᛲᛸᲈ = true;
        ᲈᲈᛱᛵ r13 = r0.ᲇᲈᛱᛵ;
        r13.ᲇᲈᛷᲈ = true;
        r13.ᛳᲈᲁᛲ = true;
        if (r9.ᛴᛸᲁᛷ) {
            return;
        }
        ᲀᛷᲈᲁ r14 = r9.ᛸᛳᛶᲁ();
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9.ᛶᲈᛸ(), Boolean.TRUE)) {
            if (r14 != null) {
                ᲈᛷᲀᛳ r1 = r14.ᛵᛸᛵᛴ;
                if (r1.ᲇᛸᛵᛶ || r1.ᛴᛱᛲᛵ) {
                    if (r9.ᲀᲈᛳᲁ()) {
                        r12.ᲇᛲᛲᛳ(4, r9);
                    }
                }
            }
            r12.ᲇᛲᛲᛳ(2, r9);
        } else if (r9.ᲀᲈᛳᲁ() && (r14 == null || (!r14.ᲁᛱᲇᛳ() && !r14.ᛲᛴᲁᛷ()))) {
            r12.ᲇᛲᛲᛳ(4, r9);
        }
        if (r6.ᲈᛵᲇᛶ) {
            return;
        }
        ᲁᛵᛵᛶ(null);
    }

    @Override // yyds.ᛴᛵᛷᛸ
    public final void ᲈᛵᲇᛶ(ᛴᛶᛲᛲ r2) {
        ᛴᛵᲇᛸ r1 = this.ᲁᲈᛳᛸ;
        if (r1 != null) {
            ᲇᛶᛳᲇ r3 = (ᲇᛶᛳᲇ) r1.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ;
            if (r3.ᛴᛱᛲᛵ && !r3.ᲁᲈᲁᛶ) {
                ᛴᛴᲀᛳ r4 = r1.ᛸᛲᛵᲁ;
                if (r4 != null) {
                    r4.cancel();
                }
                r1.ᛸᛲᛵᲁ = null;
                return;
            }
            if (r3.ᛲᛲᛸᲈ) {
                return;
            }
            if (!r3.ᲁᲈᲁᛶ) {
                ᲈᲀᛸᲇ.ᛶᛴᛵᲁ("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!r3.ᛸᛳᛱᛷ.ᛸᛳᛱᛷ()) {
                ᲈᲀᛸᲇ.ᛶᛴᛵᲁ("Attempted to start retaining exited values with pending exited values");
            }
            r3.ᲁᲈᲁᛶ = false;
        }
    }

    public final void ᲈᛶᛱᛳ() {
        ᛸᛱᛴᛸ r4;
        Object[] objArr;
        if (this.ᛸᛲᲁᲀ) {
            ᲁᛶᲁᲇ r0 = getSnapshotObserver().ᛶᛴᛵᲁ;
            synchronized (r0.ᛲᛲᛸᲈ) {
                ᛵᲈᛴᛳ r1 = r0.ᛴᛱᛲᛵ;
                int i = r1.ᲁᲈᲁᛶ;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    objArr = r1.ᛴᛱᛲᛵ;
                    if (i2 >= i) {
                        break;
                    }
                    ᲁᛳᛳᛵ r8 = (ᲁᛳᛳᛵ) objArr[i2];
                    r8.ᲇᛲᛲᛳ();
                    if (!(r8.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ != 0)) {
                        i3++;
                    } else if (i3 > 0) {
                        Object[] objArr2 = r1.ᛴᛱᛲᛵ;
                        objArr2[i2 - i3] = objArr2[i2];
                    }
                    i2++;
                }
                int i4 = i - i3;
                Arrays.fill(objArr, i4, i, (Object) null);
                r1.ᲁᲈᲁᛶ = i4;
            }
            this.ᛸᛲᲁᲀ = false;
        }
        ᛸᛴᛲᛱ r2 = this.ᛷᲀᛸᛶ;
        if (r2 != null) {
            ᲁᲈᲁᛶ(r2);
        }
        ᲈᛵᛲ r3 = this.ᛶᛱᛸᛲ;
        if (r3 != null) {
            ᲇᲈᲈᲇ r5 = r3.ᲁᲈᛳᛸ;
            if (r5.ᛸᛲᛵᲁ == 0 && r3.ᛶᛲᲁᲀ) {
                ((AutofillManager) r3.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ).commit();
                r3.ᛶᛲᲁᲀ = false;
            }
            if (r5.ᛸᛲᛵᲁ != 0) {
                r3.ᛶᛲᲁᲀ = true;
            }
        }
        while (this.ᛲᛵᛱᛲ.ᛸᛳᛱᛷ() && this.ᛲᛵᛱᛲ.ᛴᛱᛲᛵ(0) != null) {
            int i5 = this.ᛲᛵᛱᛲ.ᲈᛵᲇᛶ;
            int i6 = 0;
            while (true) {
                r4 = this.ᛲᛵᛱᛲ;
                if (i6 < i5) {
                    ᛷᛲᲁᛶ r6 = (ᛷᛲᲁᛶ) r4.ᛴᛱᛲᛵ(i6);
                    this.ᛲᛵᛱᛲ.ᲁᛱᲇᛳ(i6, null);
                    if (r6 != null) {
                        r6.ᲈᛵᲇᛶ();
                    }
                    i6++;
                }
            }
            r4.ᲁᲈᛳᛸ(0, i5);
        }
    }

    public ᲀᛲᛵᲁ getAccessibilityManager() {
        return this.ᛶᲈᛸ;
    }

    public ᛴᛳᲈᛷ getClipboard() {
        return this.ᲀᛱᛶ;
    }

    public ᲁᛸᛱᲇ getClipboardManager() {
        return this.ᛶᛷᛷᛶ;
    }

    public ᛷᛷᛷᛶ getDragAndDropManager() {
        return this.ᲈᛶᛱᛳ;
    }

    public ᛱᛲᛱᲀ getLayoutNodes() {
        return this.ᲁᛵᛵᛶ;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }
}

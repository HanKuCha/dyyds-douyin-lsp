package yyds;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.BaseInterpolator;
import android.widget.EditText;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᲁᲈᲁ implements Runnable {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛵᲁᲈᲁ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    /* JADX WARN: Code duplicated, block: B:132:0x0279  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        int actionMasked;
        int paddingLeft;
        long j;
        long j2;
        int i;
        int height;
        ᲁᛱᛷᛸ r0;
        long jNanoTime;
        ᛱᛳᲀᛳ r1;
        byte b = 2;
        int i2 = 0;
        i2 = 0;
        i2 = 0;
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Process.setThreadPriority(10);
                ((Runnable) this.ᛲᛲᛸᲈ).run();
                return;
            case 1:
                ᛸᲀᲈᛷ r2 = (ᛸᲀᲈᛷ) this.ᛲᛲᛸᲈ;
                while (true) {
                    try {
                        r2.ᲁᲈᲁᛶ((ᛵᛵᛵᛱ) ((ReferenceQueue) r2.ᛲᛲᛸᲈ).remove());
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
            case 2:
                ᲈᛲᛵᛷ r3 = (ᲈᛲᛵᛷ) this.ᛲᛲᛸᲈ;
                r3.removeCallbacks(this);
                MotionEvent motionEvent = r3.ᲈᛸᲇᛴ;
                if (motionEvent == null || (actionMasked = motionEvent.getActionMasked()) == 10 || actionMasked == 1) {
                    return;
                }
                r3.ᲇᛵᲀᛷ(motionEvent, (actionMasked == 7 || actionMasked == 9) ? 7 : 2, r3.ᛵᲈᛲᛴ, false);
                return;
            case 3:
                ᛸᛲᲀᛱ r4 = (ᛸᛲᲀᛱ) this.ᛲᛲᛸᲈ;
                ᲀᛳᛴᛷ r5 = r4.ᲁᲈᲁᛶ;
                ᛴᲈᲁᛸ r6 = r4.ᛴᛱᛲᛵ;
                if (r4.ᲁᛵᲀᛵ) {
                    if (r4.ᛵᛷᛶ) {
                        r4.ᛵᛷᛶ = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        r6.ᛸᛲᛵᲁ = jCurrentAnimationTimeMillis;
                        r6.ᛴᛱᛲᛵ = -1L;
                        r6.ᲇᛸᛵᛶ = jCurrentAnimationTimeMillis;
                        r6.ᛲᛲᛸᲈ = 0.5f;
                    }
                    if ((r6.ᛴᛱᛲᛵ > 0 && AnimationUtils.currentAnimationTimeMillis() > r6.ᛴᛱᛲᛵ + ((long) r6.ᲁᲈᲁᛶ)) || !r4.ᲇᛸᛵᛶ()) {
                        r4.ᲁᛵᲀᛵ = false;
                        return;
                    }
                    if (r4.ᛸᛳᛶᲁ) {
                        r4.ᛸᛳᛶᲁ = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        r5.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (r6.ᲇᛸᛵᛶ == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float f = r6.ᛶᛴᛵᲁ(jCurrentAnimationTimeMillis2);
                    long j3 = jCurrentAnimationTimeMillis2 - r6.ᲇᛸᛵᛶ;
                    r6.ᲇᛸᛵᛶ = jCurrentAnimationTimeMillis2;
                    r4.ᛵᲇᛴᲇ.scrollListBy((int) (j3 * ((f * 4.0f) + ((-4.0f) * f * f)) * r6.ᲇᛲᛲᛳ));
                    WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                    r5.postOnAnimation(this);
                    return;
                }
                return;
            case 4:
                ((ᛴᲈᲁᛷ) this.ᛲᛲᛸᲈ).ᛶᛷᛷᛶ();
                return;
            case 5:
                ((ᛶᲀᲀᲀ) this.ᛲᛲᛸᲈ).ᛵᛷᛶ.getClass();
                return;
            case 6:
                ᛲᲈᛳᲈ r7 = (ᛲᲈᛳᲈ) this.ᛲᛲᛸᲈ;
                while (r7.ᛸᛲᛵᲁ) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - r7.ᲇᛲᛲᛳ;
                    long j4 = r7.ᲈᛵᲇᛶ;
                    if (jCurrentTimeMillis < j4) {
                        float interpolation = jCurrentTimeMillis / j4;
                        BaseInterpolator baseInterpolator = r7.ᛴᛱᛲᛵ;
                        if (baseInterpolator != null) {
                            interpolation = baseInterpolator.getInterpolation(interpolation);
                        }
                        float f2 = r7.ᛲᛲᛸᲈ;
                        float f3 = ((r7.ᲁᲈᲁᛶ - f2) * interpolation) + f2;
                        if (r7.ᲇᛸᛵᛶ != null) {
                            Handler handler = r7.ᛶᛴᛵᲁ;
                            if (handler == null) {
                                handler = new Handler(Looper.getMainLooper());
                                r7.ᛶᛴᛵᲁ = handler;
                            }
                            handler.post(new ᛲᛱᛱᛳ(this, f3));
                        }
                    } else {
                        r7.ᛸᛲᛵᲁ = false;
                        int i3 = r7.ᛸᛳᛱᛷ;
                        if (i3 == -1 || r7.ᲀᛵᛵᲁ < i3) {
                            r7.ᲀᛵᛵᲁ++;
                            r7.ᲇᛲᛲᛳ = System.currentTimeMillis();
                            r7.ᛸᛲᛵᲁ = true;
                        }
                    }
                    try {
                        Thread.sleep(r7.ᛷᲈᛸᲀ);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                return;
            case 7:
                ᲀᛳᛴᛷ r8 = (ᲀᛳᛴᛷ) this.ᛲᛲᛸᲈ;
                r8.ᛵᛷᛶ = null;
                r8.drawableStateChanged();
                return;
            case 8:
                ᲀᲈᛱᲇ r9 = (ᲀᲈᛱᲇ) this.ᛲᛲᛸᲈ;
                ValueAnimator valueAnimator = r9.ᛳᲈᲁᛲ;
                byte b2 = r9.ᛲᲀᛳᛶ;
                if (b2 == 1) {
                    valueAnimator.cancel();
                } else if (b2 != 2) {
                    return;
                }
                r9.ᛲᲀᛳᛶ = (byte) 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500L);
                valueAnimator.start();
                return;
            case 9:
                ᛵᛵᛱᛳ r10 = (ᛵᛵᛱᛳ) this.ᛲᛲᛸᲈ;
                if (r10.ᲀᛵᛵᲁ == null || r10.ᲀᛵᛵᲁ != null) {
                    return;
                }
                ᛸᲀᲈᛷ r11 = new ᛸᲀᲈᛷ((byte) 22, i2);
                Object obj = ᛵᛵᛱᛳ.ᲇᲈᛱᛵ;
                r11.ᲁᲈᲁᛶ = obj;
                r11.ᛲᛲᛸᲈ = obj;
                r11.ᛸᛳᛱᛷ = obj;
                r10.ᲀᛵᛵᲁ = r11;
                return;
            case 10:
                ((ᲇᛴᲀᛲ) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ();
                throw null;
            case 11:
                ᲇᛷᛱᛴ r12 = (ᲇᛷᛱᛴ) this.ᛲᛲᛸᲈ;
                ᲇᲀᛱᲁ r13 = r12.ᛶᛲᲁᲀ;
                if (r12.ᲇᛲᛲᛳ != null) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long j5 = r12.ᲁᛵᛵᛶ;
                    long j6 = j5 != Long.MIN_VALUE ? jCurrentTimeMillis2 - j5 : 0L;
                    ᛵᛷᲇᛶ layoutManager = r12.ᛸᛳᛶᲁ.getLayoutManager();
                    Rect rect = r12.ᛲᲀᛳᛶ;
                    if (rect == null) {
                        rect = new Rect();
                        r12.ᛲᲀᛳᛶ = rect;
                    }
                    View view = r12.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ;
                    ᛶᲇᛸᛵ r14 = layoutManager.ᲈᛵᲇᛶ;
                    if (r14 == null) {
                        rect.set(0, 0, 0, 0);
                    } else {
                        rect.set(r14.ᲁᛳᛵᲀ(view));
                    }
                    if (layoutManager.ᛸᛲᛵᲁ()) {
                        int i4 = (int) (r12.ᲀᛵᛵᲁ + r12.ᲁᲈᲁᛶ);
                        paddingLeft = (i4 - r12.ᛲᲀᛳᛶ.left) - r12.ᛸᛳᛶᲁ.getPaddingLeft();
                        float f4 = r12.ᲁᲈᲁᛶ;
                        if ((f4 >= 0.0f || paddingLeft >= 0) && (f4 <= 0.0f || (paddingLeft = ((r12.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.getWidth() + i4) + r12.ᛲᲀᛳᛶ.right) - (r12.ᛸᛳᛶᲁ.getWidth() - r12.ᛸᛳᛶᲁ.getPaddingRight())) <= 0)) {
                            paddingLeft = 0;
                        }
                    } else {
                        paddingLeft = 0;
                    }
                    if (layoutManager.ᲇᛸᛵᛶ()) {
                        int i5 = (int) (r12.ᛷᲈᛸᲀ + r12.ᛸᛳᛱᛷ);
                        int paddingTop = (i5 - r12.ᛲᲀᛳᛶ.top) - r12.ᛸᛳᛶᲁ.getPaddingTop();
                        float f5 = r12.ᛸᛳᛱᛷ;
                        if (f5 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f5 > 0.0f && (height = ((r12.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.getHeight() + i5) + r12.ᛲᲀᛳᛶ.bottom) - (r12.ᛸᛳᛶᲁ.getHeight() - r12.ᛸᛳᛶᲁ.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (paddingLeft != 0) {
                        ᛶᲇᛸᛵ r15 = r12.ᛸᛳᛶᲁ;
                        int width = r12.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.getWidth();
                        r12.ᛸᛳᛶᲁ.getWidth();
                        j = j6;
                        j2 = Long.MIN_VALUE;
                        i = r13.ᲇᛸᛵᛶ(r15, width, paddingLeft, j);
                    } else {
                        j = j6;
                        j2 = Long.MIN_VALUE;
                        i = paddingLeft;
                    }
                    if (i2 != 0) {
                        ᛶᲇᛸᛵ r16 = r12.ᛸᛳᛶᲁ;
                        int height2 = r12.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ.getHeight();
                        r12.ᛸᛳᛶᲁ.getHeight();
                        i2 = r13.ᲇᛸᛵᛶ(r16, height2, i2 == true ? 1 : 0, j);
                    }
                    if (i == 0 && i2 == 0) {
                        r12.ᲁᛵᛵᛶ = j2;
                        return;
                    }
                    if (r12.ᲁᛵᛵᛶ == j2) {
                        r12.ᲁᛵᛵᛶ = jCurrentTimeMillis2;
                    }
                    r12.ᛸᛳᛶᲁ.scrollBy(i, i2);
                    ᛳᛵᲁᲈ r17 = r12.ᲇᛲᛲᛳ;
                    if (r17 != null) {
                        r12.ᛲᛴᲁᛷ(r17);
                    }
                    r12.ᛸᛳᛶᲁ.removeCallbacks(r12.ᲁᛵᲀᛵ);
                    ᛶᲇᛸᛵ r18 = r12.ᛸᛳᛶᲁ;
                    WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                    r18.postOnAnimation(this);
                    return;
                }
                return;
            case 12:
                ᲇᲇᛶᲀ r19 = (ᲇᲇᛶᲀ) ((ᲇᛶᛶᛱ) this.ᛲᛲᛸᲈ).ᲀᛵᛵᲁ;
                EditText editText = r19.ᲁᲈᲁᛶ;
                if (editText == null || !(r19.ᛲᛴᲁᛷ.ᲇᛵᲀᛷ instanceof ᲁᛳᲇᛳ)) {
                    return;
                }
                editText.requestFocus();
                r19.ᲁᲈᲁᛶ.setFocusableInTouchMode(true);
                r19.ᛲᛴᲁᛷ.ᲈᛴᛱᲇ(r19.ᲁᲈᲁᛶ, true);
                EditText editText2 = r19.ᲁᲈᲁᛶ;
                editText2.setSelection(editText2.getText().length());
                ᛳᲈᛵᛱ r20 = r19.ᛲᛴᲁᛷ.ᛶᛱᛸᛲ;
                if (r20 == null || !r20.ᛸᛲᛵᲁ) {
                    return;
                }
                r19.ᲁᲈᲁᛶ.selectAll();
                return;
            case 13:
                ᲇᲇᛶᲀ r21 = (ᲇᲇᛶᲀ) this.ᛲᛲᛸᲈ;
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout = r21.ᲈᛵᲇᛶ;
                if (dialogXBaseRelativeLayout != null) {
                    dialogXBaseRelativeLayout.setVisibility(8);
                }
                ᛱᛴᲀᲁ.ᛸᛳᛱᛷ(r21.ᛲᛴᲁᛷ.ᛲᛴᲁᛷ());
                return;
            case 14:
                ((ᛱᲈᲈ) this.ᛲᛲᛸᲈ).ᛶᛱᛸᛲ();
                return;
            case 15:
                ᛶᲀᛸᲁ r22 = ᛶᲀᛸᲁ.ᛲᛲᛸᲈ;
                View view2 = (View) this.ᛲᛲᛸᲈ;
                r22.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-990535967313920L);
                if (view2.isAttachedToWindow()) {
                    ᲁᲇᲁᛷ r23 = ᛶᲀᛸᲁ.ᛶᛲᲈᲈ(view2);
                    if (r23 == null) {
                        ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-990587506921472L));
                        return;
                    }
                    if (ᛶᲀᛸᲁ.ᲁᛵᲀᛵ) {
                        if (ᛶᲀᛸᲁ.ᛲᛴᲁᛷ.get() == r23.ᲈᛵᲇᛶ.get()) {
                            return;
                        } else {
                            ᛶᲀᛸᲁ.ᛸᛲᛱᲀ(r22, null, 2);
                        }
                    }
                    r22.ᛸᲁᲈᲀ(null, r23);
                    return;
                }
                return;
            case 16:
                ᛵᛵᛱᲈ r24 = (ᛵᛵᛱᲈ) this.ᛲᛲᛸᲈ;
                r24.ᲁᲈᲁᛶ.ᛷᲈᛸᲀ(r24);
                return;
            case 17:
                ((StaggeredGridLayoutManager) this.ᛲᛲᛸᲈ).ᛴᲀᛵᲈ();
                return;
            case 18:
                ᛲᲇᲀᛲ r25 = (ᛲᲇᲀᛲ) this.ᛲᛲᛸᲈ;
                synchronized (r25) {
                    r25.ᛲᛲᛸᲈ++;
                    r0 = r25.ᲈᛵᲇᛶ();
                }
                if (r0 != null) {
                    Thread threadCurrentThread = Thread.currentThread();
                    String name = threadCurrentThread.getName();
                    do {
                        ᲁᛱᛷᛸ r26 = r0;
                        try {
                            threadCurrentThread.setName(r26.ᛶᛴᛵᲁ);
                            Logger logger = ((ᛲᲇᲀᛲ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ;
                            ᛵᛲᛳᛵ r27 = r26.ᲇᛲᛲᛳ;
                            boolean zIsLoggable = logger.isLoggable(Level.FINE);
                            if (zIsLoggable) {
                                ᛲᲇᲀᛲ r28 = r27.ᛶᛴᛵᲁ;
                                jNanoTime = System.nanoTime();
                                ᛵᛳᲁᲈ.ᛸᛳᛶᲁ(logger, r26, r27, "starting");
                            } else {
                                jNanoTime = -1;
                            }
                            try {
                                long j7 = r26.ᛶᛴᛵᲁ();
                                if (zIsLoggable) {
                                    ᛲᲇᲀᛲ r29 = r27.ᛶᛴᛵᲁ;
                                    ᛵᛳᲁᲈ.ᛸᛳᛶᲁ(logger, r26, r27, "finished run in " + ᛵᛳᲁᲈ.ᲁᲈᛳᛸ(System.nanoTime() - jNanoTime));
                                }
                                ᛲᲇᲀᛲ r30 = (ᛲᲇᲀᛲ) this.ᛲᛲᛸᲈ;
                                synchronized (r30) {
                                    r30.ᛶᛴᛵᲁ(r26, j7, true);
                                    r0 = r30.ᲈᛵᲇᛶ();
                                }
                            } catch (Throwable th) {
                                if (zIsLoggable) {
                                    ᛲᲇᲀᛲ r31 = r27.ᛶᛴᛵᲁ;
                                    ᛵᛳᲁᲈ.ᛸᛳᛶᲁ(logger, r26, r27, "failed a run in " + ᛵᛳᲁᲈ.ᲁᲈᛳᛸ(System.nanoTime() - jNanoTime));
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            try {
                                ᛲᲇᲀᛲ r32 = (ᛲᲇᲀᛲ) this.ᛲᛲᛸᲈ;
                                synchronized (r32) {
                                    r32.ᛶᛴᛵᲁ(r26, -1L, false);
                                    if (!(th2 instanceof InterruptedException)) {
                                        throw th2;
                                    }
                                    Thread.currentThread().interrupt();
                                }
                            } catch (Throwable th3) {
                                threadCurrentThread.setName(name);
                                throw th3;
                            }
                        }
                    } while (r0 != null);
                    threadCurrentThread.setName(name);
                    return;
                }
                return;
            case 19:
                ActionMenuView actionMenuView = ((Toolbar) this.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ;
                if (actionMenuView == null || (r1 = actionMenuView.ᲇᲈᛷᲈ) == null) {
                    return;
                }
                r1.ᲁᲈᛳᛸ();
                return;
            case 20:
                ᛳᲁᛶᛳ r33 = (ᛳᲁᛶᛳ) ((ᲇᛶᛶᛱ) this.ᛲᛲᛸᲈ).ᲀᛵᛵᲁ;
                if (r33.ᛸᛳᛱᛷ.ᛵᛷᛶ() != null) {
                    ᛵᲀᛲᲀ r34 = r33.ᛸᛳᛱᛷ;
                    ᛳᛱᛶᛸ r35 = r34.ᲇᛵᲀᛷ;
                    if (r35 == null) {
                        r35 = new ᛳᛱᛶᛸ(r33, b);
                        r34.ᲇᛵᲀᛷ = r35;
                    }
                    r35.ᛷᲈᛸᲀ(r34);
                    new ᛶᛷᛵᛴ((byte) 3).ᛴᛱᛲᛵ(r33.ᛸᛳᛱᛷ);
                    r33.ᛸᛳᛱᛷ.ᲁᛱᲀᲈ(ᲀᲈᛳᛸ.ᲀᛵᛵᲁ);
                    return;
                }
                return;
            case 21:
                ᛳᲁᛶᛳ r36 = ((ᛷᛴᲀᛴ) this.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ;
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout2 = r36.ᲈᛵᲇᛶ;
                if (dialogXBaseRelativeLayout2 != null) {
                    dialogXBaseRelativeLayout2.setVisibility(8);
                }
                WeakReference weakReference = r36.ᛸᛳᛱᛷ.ᛵᛱᛲᛴ;
                ᛱᛴᲀᲁ.ᛸᛳᛱᛷ(weakReference != null ? (View) weakReference.get() : null);
                return;
            default:
                ᛳᲁᛶᛳ r37 = ((ᛱᲁᛵᲈ) this.ᛲᛲᛸᲈ).ᛲᛲᛸᲈ.ᛲᛲᛸᲈ;
                if (r37.ᛸᛳᛱᛷ.ᛷᲀᛴᛱ > -1) {
                    r37.ᛶᛴᛵᲁ(null);
                    return;
                }
                return;
        }
    }
}

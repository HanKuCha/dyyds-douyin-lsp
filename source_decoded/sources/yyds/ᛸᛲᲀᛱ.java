package yyds;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᲀᛱ implements View.OnTouchListener {
    public static final int ᛸᛴᲈᛳ = ViewConfiguration.getTapTimeout();
    public final AccelerateInterpolator ᛲᛲᛸᲈ;
    public final float[] ᛲᛴᲁᛷ;
    public final ᛴᲈᲁᛸ ᛴᛱᛲᛵ;
    public boolean ᛵᛷᛶ;
    public final ᲀᛳᛴᛷ ᛵᲇᛴᲇ;
    public final float[] ᛶᛲᲁᲀ;
    public final float[] ᛷᲈᛸᲀ;
    public ᛵᲁᲈᲁ ᛸᛳᛱᛷ;
    public boolean ᛸᛳᛶᲁ;
    public final float[] ᲀᛵᛵᲁ;
    public final float[] ᲁᛱᲇᛳ;
    public boolean ᲁᛵᲀᛵ;
    public final int ᲁᲈᛳᛸ;
    public final ᲀᛳᛴᛷ ᲁᲈᲁᛶ;
    public boolean ᲇᲈᛱᛵ;
    public boolean ᲈᛶᛱᛳ;

    public ᛸᛲᲀᛱ(ᲀᛳᛴᛷ r12) {
        ᛴᲈᲁᛸ r0 = new ᛴᲈᲁᛸ();
        r0.ᛸᛲᛵᲁ = Long.MIN_VALUE;
        r0.ᛴᛱᛲᛵ = -1L;
        r0.ᲇᛸᛵᛶ = 0L;
        this.ᛴᛱᛲᛵ = r0;
        this.ᛲᛲᛸᲈ = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.ᲀᛵᛵᲁ = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.ᛷᲈᛸᲀ = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.ᛶᛲᲁᲀ = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.ᲁᛱᲇᛳ = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.ᛲᛴᲁᛷ = fArr5;
        this.ᲁᲈᲁᛶ = r12;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.ᲁᲈᛳᛸ = ᛸᛴᲈᛳ;
        r0.ᛶᛴᛵᲁ = (short) 500;
        r0.ᲈᛵᲇᛶ = (short) 500;
        this.ᛵᲇᛴᲇ = r12;
    }

    public static float ᲈᛵᲇᛶ(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        if (r0 == 3) goto L10;
     */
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
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        if (this.ᲈᛶᛱᛳ) {
            int actionMasked = motionEvent.getActionMasked();
            byte b = 3;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                ᛸᛲᛵᲁ();
                return false;
            }
            this.ᛸᛳᛶᲁ = true;
            this.ᲇᲈᛱᛵ = false;
            float x = motionEvent.getX();
            float width = view.getWidth();
            ᲀᛳᛴᛷ r5 = this.ᲁᲈᲁᛶ;
            ᛶᛴᛵᲁ(x, width, r5.getWidth(), 0);
            this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ = ᛶᛴᛵᲁ(motionEvent.getY(), view.getHeight(), r5.getHeight(), 1);
            if (!this.ᲁᛵᲀᛵ && ᲇᛸᛵᛶ()) {
                ᛵᲁᲈᲁ r9 = this.ᛸᛳᛱᛷ;
                if (r9 == null) {
                    r9 = new ᛵᲁᲈᲁ(this, b);
                    this.ᛸᛳᛱᛷ = r9;
                }
                this.ᲁᛵᲀᛵ = true;
                this.ᛵᛷᛶ = true;
                if (this.ᲇᲈᛱᛵ || (i = this.ᲁᲈᛳᛸ) <= 0) {
                    r9.run();
                } else {
                    long j = i;
                    WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                    r5.postOnAnimationDelayed(r9, j);
                }
                this.ᲇᲈᛱᛵ = true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float ᛶᛴᛵᲁ(float f, float f2, float f3, int i) {
        float f4;
        float interpolation;
        float f5 = ᲈᛵᲇᛶ(this.ᲀᛵᛵᲁ[i] * f2, 0.0f, this.ᛷᲈᛸᲀ[i]);
        float f6 = ᲇᛲᛲᛳ(f2 - f, f5) - ᲇᛲᛲᛳ(f, f5);
        AccelerateInterpolator accelerateInterpolator = this.ᛲᛲᛸᲈ;
        if (f6 >= 0.0f) {
            if (f6 > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(f6);
            } else {
                f4 = 0.0f;
            }
            if (f4 == 0.0f) {
                return 0.0f;
            }
            float f7 = this.ᛶᛲᲁᲀ[i];
            float f8 = this.ᲁᛱᲇᛳ[i];
            float f9 = this.ᛲᛴᲁᛷ[i];
            float f10 = f7 * f3;
            return f4 > 0.0f ? ᲈᛵᲇᛶ(f4 * f10, f8, f9) : -ᲈᛵᲇᛶ((-f4) * f10, f8, f9);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-f6);
        f4 = ᲈᛵᲇᛶ(interpolation, -1.0f, 1.0f);
        if (f4 == 0.0f) {
            return 0.0f;
        }
        float f11 = this.ᛶᛲᲁᲀ[i];
        float f12 = this.ᲁᛱᲇᛳ[i];
        float f13 = this.ᛲᛴᲁᛷ[i];
        float f14 = f11 * f3;
        if (f4 > 0.0f) {
        }
    }

    public final void ᛸᛲᛵᲁ() {
        int i = 0;
        if (this.ᛵᛷᛶ) {
            this.ᲁᛵᲀᛵ = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        ᛴᲈᲁᛸ r6 = this.ᛴᛱᛲᛵ;
        int i2 = (int) (jCurrentAnimationTimeMillis - r6.ᛸᛲᛵᲁ);
        short s = r6.ᲈᛵᲇᛶ;
        if (i2 > s) {
            i = s;
        } else if (i2 >= 0) {
            i = i2;
        }
        r6.ᲁᲈᲁᛶ = i;
        r6.ᛲᛲᛸᲈ = r6.ᛶᛴᛵᲁ(jCurrentAnimationTimeMillis);
        r6.ᛴᛱᛲᛵ = jCurrentAnimationTimeMillis;
    }

    public final float ᲇᛲᛲᛳ(float f, float f2) {
        if (f2 != 0.0f && f < f2) {
            if (f >= 0.0f) {
                return 1.0f - (f / f2);
            }
            if (this.ᲁᛵᲀᛵ) {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    public final boolean ᲇᛸᛵᛶ() {
        ᲀᛳᛴᛷ r7;
        int count;
        float f = this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ;
        int iAbs = (int) (f / Math.abs(f));
        if (iAbs != 0 && (count = (r7 = this.ᛵᲇᛴᲇ).getCount()) != 0) {
            int childCount = r7.getChildCount();
            int firstVisiblePosition = r7.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && r7.getChildAt(0).getTop() >= 0)) : !(i >= count && r7.getChildAt(childCount - 1).getBottom() <= r7.getHeight())) {
                return true;
            }
        }
        return false;
    }
}

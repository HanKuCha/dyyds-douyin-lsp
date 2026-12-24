package com.ss.android.ugc.awemes.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.Iterator;
import yyds.ᛲᛸᛸᛲ;
import yyds.ᛳᛵᛶᲁ;
import yyds.ᛴᛳᛸᛶ;
import yyds.ᛵᲈᲈᛵ;
import yyds.ᛷᲀᛲᛶ;
import yyds.ᛷᲀᛴᛱ;
import yyds.ᲀᛵᲁᲇ;
import yyds.ᲁᛱᛶᛷ;
import yyds.ᲇᛶᛲ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ProgressParticleView extends View {
    public static final /* synthetic */ int ᛶᛱᛳᛸ = 0;
    public final int ᛲᛲᛸᲈ;
    public final int[] ᛲᛴᲁᛷ;
    public final float ᛴᛱᛲᛵ;
    public boolean ᛵᛷᛶ;
    public long ᛵᲇᛴᲇ;
    public final ᛷᲀᛲᛶ ᛶᛲᲁᲀ;
    public final Paint ᛷᲈᛸᲀ;
    public final int ᛸᛳᛱᛷ;
    public float ᛸᛳᛶᲁ;
    public final ᛴᛳᛸᛶ ᛸᛴᲈᛳ;
    public final Paint ᲀᛵᛵᲁ;
    public final Matrix ᲁᛱᲇᛳ;
    public boolean ᲁᛵᲀᛵ;
    public final float ᲁᲈᛳᛸ;
    public final int ᲁᲈᲁᛶ;
    public float ᲇᲈᛱᛵ;
    public float ᲈᛴᛱᲇ;
    public ValueAnimator ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressParticleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-348897918062592L);
        float f = context.getResources().getDisplayMetrics().density;
        this.ᛴᛱᛲᛵ = f;
        int color = context.getColor(1711669384);
        this.ᛲᛲᛸᲈ = Color.red(color);
        this.ᲁᲈᲁᛶ = Color.green(color);
        this.ᛸᛳᛱᛷ = Color.blue(color);
        Paint paint = new Paint(1);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.ᲀᛵᛵᲁ = paint;
        this.ᛷᲈᛸᲀ = new Paint(1);
        this.ᲁᲈᛳᛸ = f * 7.0f;
        this.ᛶᛲᲁᲀ = new ᛷᲀᛲᛶ(new ᛷᲀᛴᛱ(this, (byte) 19));
        this.ᲁᛱᲇᛳ = new Matrix();
        this.ᛲᛴᲁᛷ = new int[]{color, color, color, context.getColor(1711669389), Color.rgb((int) ((Color.red(color) * 0.38f) + 158.1f), (int) ((Color.green(color) * 0.38f) + 158.1f), (int) ((Color.blue(color) * 0.38f) + 158.1f))};
        this.ᛸᛴᲈᛳ = new ᛴᛳᛸᛶ(64);
    }

    private final RadialGradient getGlowShader() {
        return (RadialGradient) this.ᛶᛲᲁᲀ.getValue();
    }

    private final boolean getHasVisibleTip() {
        if (this.ᛵᛷᛶ) {
            return this.ᲁᛵᲀᛵ;
        }
        return this.ᲇᲈᛱᛵ > 0.0f;
    }

    private final float getTipX() {
        return (this.ᛵᛷᛶ ? this.ᛸᛳᛶᲁ : this.ᲇᲈᛱᛵ) * getWidth();
    }

    private final float getTipY() {
        return getHeight() / 2.0f;
    }

    public static final void ᲈᛵᲇᛶ(ProgressParticleView progressParticleView) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349048241917952L);
        ᛴᛳᛸᛶ r0 = progressParticleView.ᛸᛴᲈᛳ;
        if (!progressParticleView.ᛶᛴᛵᲁ()) {
            progressParticleView.ᲇᛸᛵᛶ();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = ᛲᛸᛸᛲ.ᲇᛸᛵᛶ(jElapsedRealtime - progressParticleView.ᛵᲇᛴᲇ, 0L, 50L);
        progressParticleView.ᛵᲇᛴᲇ = jElapsedRealtime;
        float f = j / 1000.0f;
        if (progressParticleView.getWidth() <= 0) {
            return;
        }
        if (progressParticleView.getHasVisibleTip()) {
            float tipX = progressParticleView.getTipX();
            float tipY = progressParticleView.getTipY();
            progressParticleView.ᲈᛴᛱᲇ = (26.0f * f) + progressParticleView.ᲈᛴᛱᲇ;
            while (true) {
                float f2 = progressParticleView.ᲈᛴᛱᲇ;
                if (f2 < 1.0f) {
                    break;
                }
                progressParticleView.ᲈᛴᛱᲇ = f2 - 1.0f;
                progressParticleView.ᛸᛲᛵᲁ(tipX, tipY);
            }
        }
        if (!r0.isEmpty()) {
            float f3 = 1.0f - (3.2f * f);
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            float f4 = progressParticleView.ᛴᛱᛲᛵ * 220.0f * f;
            Iterator<E> it = r0.iterator();
            while (it.hasNext()) {
                ᲀᛵᲁᲇ r5 = (ᲀᛵᲁᲇ) it.next();
                float f5 = r5.ᲇᛸᛵᛶ - f;
                r5.ᲇᛸᛵᛶ = f5;
                if (f5 <= 0.0f) {
                    it.remove();
                } else {
                    float f6 = r5.ᲇᛲᛲᛳ * f3;
                    r5.ᲇᛲᛲᛳ = f6;
                    float f7 = (r5.ᛸᛲᛵᲁ * f3) + f4;
                    r5.ᛸᛲᛵᲁ = f7;
                    r5.ᛶᛴᛵᲁ = (f6 * f) + r5.ᛶᛴᛵᲁ;
                    r5.ᲈᛵᲇᛶ = (f7 * f) + r5.ᲈᛵᲇᛶ;
                    r5.ᲁᲈᲁᛶ = ((ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f5 / r5.ᛴᛱᛲᛵ, 0.0f, 1.0f) * 0.65f) + 0.35f) * r5.ᛲᛲᛸᲈ;
                }
            }
        }
        progressParticleView.invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ᛴᛱᛲᛵ();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ᲇᛸᛵᛶ();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-348932277800960L);
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float tipX = getTipX();
        float tipY = getTipY();
        if (getHasVisibleTip()) {
            Matrix matrix = this.ᲁᛱᲇᛳ;
            matrix.setTranslate(tipX, tipY);
            getGlowShader().setLocalMatrix(matrix);
            RadialGradient glowShader = getGlowShader();
            Paint paint = this.ᛷᲈᛸᲀ;
            paint.setShader(glowShader);
            canvas.drawCircle(tipX, tipY, this.ᲁᲈᛳᛸ, paint);
        }
        for (ᲀᛵᲁᲇ r1 : this.ᛸᛴᲈᛳ) {
            float f = r1.ᲇᛸᛵᛶ;
            float f2 = r1.ᛴᛱᛲᛵ;
            float f3 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f / f2, 0.0f, 1.0f);
            float fSin = (((float) Math.sin(((f2 - r1.ᲇᛸᛵᛶ) * 26.0f) + r1.ᲀᛵᛵᲁ)) * 0.45f) + 0.55f;
            int i = r1.ᛸᛳᛱᛷ;
            Paint paint2 = this.ᲀᛵᛵᲁ;
            paint2.setColor(i);
            paint2.setAlpha(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (f3 * fSin * 235.0f), 0, 255));
            paint2.setStrokeWidth(r1.ᲁᲈᲁᛶ);
            float f4 = r1.ᛶᛴᛵᲁ;
            float f5 = r1.ᲈᛵᲇᛶ;
            canvas.drawLine(f4, f5, f4 - (r1.ᲇᛲᛲᛳ * 0.045f), f5 - (r1.ᛸᛲᛵᲁ * 0.045f), paint2);
        }
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        ᛴᛱᛲᛵ();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-348962342572032L);
        super.onVisibilityChanged(view, i);
        ᛴᛱᛲᛵ();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        ᛴᛱᛲᛵ();
    }

    public final void ᛴᛱᛲᛵ() {
        if (!ᛶᛴᛵᲁ()) {
            ᲇᛸᛵᛶ();
            return;
        }
        ValueAnimator valueAnimator = this.ᲈᛶᛱᛳ;
        if ((valueAnimator == null || !valueAnimator.isRunning()) && ᛶᛴᛵᲁ()) {
            this.ᛵᲇᛴᲇ = SystemClock.elapsedRealtime();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(16L);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ᲇᛶᛲ((Object) this, (byte) 7));
            valueAnimatorOfFloat.start();
            this.ᲈᛶᛱᛳ = valueAnimatorOfFloat;
        }
    }

    public final boolean ᛶᛴᛵᲁ() {
        return isAttachedToWindow() && isShown() && getWindowVisibility() == 0;
    }

    public final void ᛸᛲᛵᲁ(float f, float f2) {
        ᛳᛵᛶᲁ r1 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
        double radians = Math.toRadians(((r1.ᛴᛱᛲᛵ() * 52.0f) - 26.0f) - 90.0f);
        float f3 = (r1.ᛴᛱᛲᛵ() * 75.0f) + 55.0f;
        float f4 = this.ᛴᛱᛲᛵ;
        float f5 = (r1.ᛴᛱᛲᛵ() * 0.34999996f) + 0.3f;
        float f6 = ((r1.ᛴᛱᛲᛵ() * r1.ᛴᛱᛲᛵ() * 1.6999999f) + 0.9f) * f4;
        float f7 = f - ((r1.ᛴᛱᛲᛵ() * 6.0f) * f4);
        float f8 = (((r1.ᛴᛱᛲᛵ() * 2.0f) - 1.0f) * f4) + f2;
        double d = f3 * f4;
        float fCos = (float) (Math.cos(radians) * d);
        float fSin = (float) (Math.sin(radians) * d);
        int[] iArr = this.ᛲᛴᲁᛷ;
        ᲀᛵᲁᲇ r8 = new ᲀᛵᲁᲇ(f7, f8, fCos, fSin, f5, f5, f6, f6, iArr[ᛵᲈᲈᛵ.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ(iArr.length)], r1.ᛴᛱᛲᛵ() * 6.2831855f);
        ᛴᛳᛸᛶ r0 = this.ᛸᛴᲈᛳ;
        r0.addLast(r8);
        if (r0.ᲁᲈᲁᛶ > 110) {
            r0.removeFirst();
        }
    }

    public final void ᲇᛲᛲᛳ(float f, boolean z) {
        float f2 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f, 0.0f, 1.0f);
        float f3 = (z || this.ᛵᛷᛶ) ? 0.0f : f2 - this.ᲇᲈᛱᛵ;
        this.ᲇᲈᛱᛵ = f2;
        this.ᛵᛷᛶ = z;
        if (f3 > 0.0f && getWidth() > 0) {
            int i = (int) (f3 * 260.0f);
            for (int i2 = 0; i2 < i; i2++) {
                ᛸᛲᛵᲁ(getTipX(), getTipY());
            }
        }
        ᛴᛱᛲᛵ();
        invalidate();
    }

    public final void ᲇᛸᛵᛶ() {
        ValueAnimator valueAnimator = this.ᲈᛶᛱᛳ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.ᲈᛶᛱᛳ = null;
        this.ᛸᛴᲈᛳ.clear();
        this.ᲈᛴᛱᲇ = 0.0f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressParticleView(Context context) {
        this(context, null);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-349013882179584L);
    }
}

package yyds;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᲈᲀᛴ extends View {
    public String ᛱᛸᛷᛸ;
    public final float ᛲᛲᛸᲈ;
    public final int ᛲᛴᲁᛷ;
    public float ᛲᲀᛳᛶ;
    public final int[] ᛳᲈᲁᛲ;
    public final byte ᛴᛱᛲᛵ;
    public final Paint ᛵᛷᛶ;
    public final ᛴᛳᛸᛶ ᛵᛸᛵᛴ;
    public final ᛷᲀᛲᛶ ᛵᲇᛴᲇ;
    public final Paint ᛶᛱᛳᛸ;
    public final int ᛶᛲᲁᲀ;
    public long ᛶᲈᛸ;
    public final float ᛷᲈᛸᲀ;
    public final float ᛸᛳᛱᛷ;
    public final Paint ᛸᛳᛶᲁ;
    public final Matrix ᛸᛴᲈᛳ;
    public final float ᲀᛵᛵᲁ;
    public ValueAnimator ᲀᲈᛳᲁ;
    public float ᲁᛱᲀᲈ;
    public final int ᲁᛱᲇᛳ;
    public boolean ᲁᛵᛵᛶ;
    public final Paint ᲁᛵᲀᛵ;
    public final RectF ᲁᲈᛳᛸ;
    public final float ᲁᲈᲁᛶ;
    public boolean ᲇᛵᲀᛷ;
    public float ᲇᲀᛴᛸ;
    public final Paint ᲇᲈᛱᛵ;
    public final TextPaint ᲇᲈᛷᲈ;
    public final Paint ᲈᛴᛱᲇ;
    public final float ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᲈᲀᛴ(Context context) {
        super(context);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-295352560783360L);
        this.ᛴᛱᛲᛵ = (byte) 120;
        float f = context.getResources().getDisplayMetrics().density;
        this.ᛲᛲᛸᲈ = f;
        float f2 = context.getResources().getDisplayMetrics().scaledDensity;
        this.ᲁᲈᲁᛶ = f2;
        float f3 = 6.0f * f;
        this.ᛸᛳᛱᛷ = f3;
        float f4 = 24.0f * f;
        this.ᲀᛵᛵᲁ = f4;
        this.ᛷᲈᛸᲀ = (0.9f * f3) + f4;
        this.ᲁᲈᛳᛸ = new RectF();
        int color = context.getColor(1711669384);
        this.ᛶᛲᲁᲀ = Color.red(color);
        this.ᲁᛱᲇᛳ = Color.green(color);
        this.ᛲᛴᲁᛷ = Color.blue(color);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(context.getColor(1711669403));
        this.ᲇᲈᛱᛵ = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        paint2.setStrokeWidth(f3);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setColor(context.getColor(1711669366));
        this.ᛵᛷᛶ = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style2);
        paint3.setStrokeWidth(f3);
        paint3.setStrokeCap(cap);
        paint3.setColor(color);
        this.ᛸᛳᛶᲁ = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        this.ᲁᛵᲀᛵ = paint4;
        this.ᲈᛶᛱᛳ = f3 * 2.4f;
        this.ᛵᲇᛴᲇ = new ᛷᲀᛲᛶ(new ᛷᲀᛴᛱ(this, (byte) 7));
        this.ᛸᛴᲈᛳ = new Matrix();
        Paint paint5 = new Paint(1);
        paint5.setStyle(style);
        paint5.setColor(color);
        this.ᲈᛴᛱᲇ = paint5;
        Paint paint6 = new Paint(1);
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        this.ᛶᛱᛳᛸ = paint6;
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(context.getColor(1711669355));
        textPaint.setTextSize(f2 * 14.0f);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.ᲇᲈᛷᲈ = textPaint;
        this.ᛳᲈᲁᛲ = new int[]{color, color, color, context.getColor(1711669389), Color.rgb((int) ((Color.red(color) * 0.38f) + 158.1f), (int) ((Color.green(color) * 0.38f) + 158.1f), (int) ((Color.blue(color) * 0.38f) + 158.1f))};
        this.ᛱᛸᛷᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-295386920521728L);
        this.ᲇᛵᲀᛷ = true;
        this.ᛵᛸᛵᛴ = new ᛴᛳᛸᛶ(64);
    }

    private final RadialGradient getGlowShader() {
        return (RadialGradient) this.ᛵᲇᛴᲇ.getValue();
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
        Canvas canvas2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-295412690325504L);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        canvas.drawCircle(width, height, this.ᛷᲈᛸᲀ, this.ᲇᲈᛱᛵ);
        Paint paint = this.ᛵᛷᛶ;
        RectF rectF = this.ᲁᲈᛳᛸ;
        canvas.drawArc(rectF, 0.0f, 360.0f, false, paint);
        boolean z = this.ᲁᛵᛵᛶ;
        Paint paint2 = this.ᛸᛳᛶᲁ;
        if (z) {
            canvas2 = canvas;
            canvas2.drawArc(rectF, this.ᲇᲀᛴᛸ, 100.0f, false, paint2);
        } else {
            float f = this.ᛲᲀᛳᛶ;
            if (f > 0.0f) {
                float f2 = f * 360.0f;
                canvas2 = canvas;
                canvas2.drawArc(rectF, -90.0f, f2, false, paint2);
            } else {
                canvas2 = canvas;
            }
        }
        float[] fArr = ᲈᛵᲇᛶ();
        float f3 = fArr[0];
        float f4 = fArr[1];
        boolean z2 = this.ᲁᛵᛵᛶ;
        float f5 = this.ᛸᛳᛱᛷ;
        if (z2 || this.ᛲᲀᛳᛶ > 0.0f) {
            Matrix matrix = this.ᛸᛴᲈᛳ;
            matrix.setTranslate(f3, f4);
            getGlowShader().setLocalMatrix(matrix);
            RadialGradient glowShader = getGlowShader();
            Paint paint3 = this.ᲁᛵᲀᛵ;
            paint3.setShader(glowShader);
            canvas2.drawCircle(f3, f4, this.ᲈᛶᛱᛳ, paint3);
            canvas2.drawCircle(f3, f4, 0.6f * f5, this.ᲈᛴᛱᲇ);
        }
        for (ᛲᲈᛱᛴ r2 : this.ᛵᛸᛵᛴ) {
            float f6 = r2.ᲇᛸᛵᛶ;
            float f7 = r2.ᛴᛱᛲᛵ;
            float f8 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f6 / f7, 0.0f, 1.0f);
            float fSin = (((float) Math.sin(((f7 - r2.ᲇᛸᛵᛶ) * 26.0f) + r2.ᲀᛵᛵᲁ)) * 0.45f) + 0.55f;
            int i = r2.ᛸᛳᛱᛷ;
            Paint paint4 = this.ᛶᛱᛳᛸ;
            paint4.setColor(i);
            paint4.setAlpha(ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) (f8 * fSin * 235.0f), 0, 255));
            paint4.setStrokeWidth(r2.ᲁᲈᲁᛶ);
            float f9 = r2.ᛶᛴᛵᲁ;
            float f10 = r2.ᲈᛵᲇᛶ;
            canvas2.drawLine(f9, f10, f9 - (r2.ᲇᛲᛲᛳ * 0.05f), f10 - (r2.ᛸᛲᛵᲁ * 0.05f), paint4);
        }
        String str = this.ᛱᛸᛷᛸ;
        boolean z3 = this.ᲇᛵᲀᛷ;
        TextPaint textPaint = this.ᲇᲈᛷᲈ;
        if (z3) {
            float f11 = this.ᲁᲈᲁᛶ * 14.0f;
            textPaint.setTextSize(f11);
            float f12 = ((this.ᲀᛵᛵᲁ - (f5 / 2.0f)) - (this.ᛲᛲᛸᲈ * 3.0f)) * 2.0f;
            float fMeasureText = textPaint.measureText(str);
            if (fMeasureText > f12 && fMeasureText > 0.0f) {
                textPaint.setTextSize((f11 * f12) / fMeasureText);
            }
            this.ᲇᛵᲀᛷ = false;
        }
        canvas2.drawText(this.ᛱᛸᛷᛸ, width, height - ((textPaint.descent() + textPaint.ascent()) / 2.0f), textPaint);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = (int) (this.ᛴᛱᛲᛵ * this.ᛲᛲᛸᲈ);
        setMeasuredDimension(i3, i3);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i / 2.0f;
        float f2 = i2 / 2.0f;
        float f3 = this.ᲀᛵᛵᲁ;
        this.ᲁᲈᛳᛸ.set(f - f3, f2 - f3, f + f3, f2 + f3);
        this.ᲇᛵᲀᛷ = true;
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        ᛴᛱᛲᛵ();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-295442755096576L);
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
        ValueAnimator valueAnimator = this.ᲀᲈᛳᲁ;
        if ((valueAnimator == null || !valueAnimator.isRunning()) && ᛶᛴᛵᲁ()) {
            this.ᛶᲈᛸ = SystemClock.elapsedRealtime();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(16L);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ᲇᛶᛲ(this, (byte) 1));
            valueAnimatorOfFloat.start();
            this.ᲀᲈᛳᲁ = valueAnimatorOfFloat;
        }
    }

    public final boolean ᛶᛴᛵᲁ() {
        return isAttachedToWindow() && isShown() && getWindowVisibility() == 0;
    }

    public final void ᛸᛲᛵᲁ(float f, float f2, float f3, float f4) {
        ᛳᛵᛶᲁ r1 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
        float f5 = ((r1.ᛴᛱᛲᛵ() * 2.0f) - 1.0f) * 0.28f;
        float f6 = (f3 * 0.55f) - (f4 * f5);
        float f7 = ((f5 * f3) + (0.55f * f4)) - 0.85f;
        float f8 = (f7 * f4) + (f6 * f3);
        if (f8 < 0.18f) {
            float f9 = 0.18f - f8;
            f6 += f3 * f9;
            f7 += f9 * f4;
        }
        float fSqrt = (float) Math.sqrt((f7 * f7) + (f6 * f6));
        if (fSqrt < 0.001f) {
            fSqrt = 0.001f;
        }
        float f10 = f6 / fSqrt;
        float f11 = f7 / fSqrt;
        float f12 = (r1.ᛴᛱᛲᛵ() * 62.0f) + 30.0f;
        float f13 = this.ᛲᛲᛸᲈ;
        float f14 = f12 * f13;
        float f15 = (r1.ᛴᛱᛲᛵ() * 0.4f) + 0.35f;
        float f16 = ((r1.ᛴᛱᛲᛵ() * r1.ᛴᛱᛲᛵ() * 1.5000001f) + 0.9f) * f13;
        float f17 = f11 * f14;
        int[] iArr = this.ᛳᲈᲁᛲ;
        ᛲᲈᛱᛴ r8 = new ᛲᲈᛱᛴ(f, f2, f10 * f14, f17, f15, f15, f16, f16, iArr[ᛵᲈᲈᛵ.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ(iArr.length)], r1.ᛴᛱᛲᛵ() * 6.2831855f);
        ᛴᛳᛸᛶ r0 = this.ᛵᛸᛵᛴ;
        r0.addLast(r8);
        if (r0.ᲁᲈᲁᛶ > 120) {
            r0.removeFirst();
        }
    }

    public final void ᲇᛲᛲᛳ(float f, boolean z) {
        float f2 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f, 0.0f, 1.0f);
        float f3 = (z || this.ᲁᛵᛵᛶ) ? 0.0f : f2 - this.ᛲᲀᛳᛶ;
        this.ᛲᲀᛳᛶ = f2;
        this.ᲁᛵᛵᛶ = z;
        if (f3 > 0.0f && getWidth() > 0) {
            int i = (int) (f3 * 220.0f);
            for (int i2 = 0; i2 < i; i2++) {
                float[] fArr = ᲈᛵᲇᛶ();
                ᛸᛲᛵᲁ(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
        }
        String str = z ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-295399805423616L) : ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder(), (int) (this.ᛲᲀᛳᛶ * 100.0f), '%');
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛱᛸᛷᛸ, str)) {
            this.ᛱᛸᛷᛸ = str;
            this.ᲇᛵᲀᛷ = true;
        }
        ᛴᛱᛲᛵ();
        invalidate();
    }

    public final void ᲇᛸᛵᛶ() {
        ValueAnimator valueAnimator = this.ᲀᲈᛳᲁ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.ᲀᲈᛳᲁ = null;
        this.ᛵᛸᛵᛴ.clear();
        this.ᲁᛱᲀᲈ = 0.0f;
    }

    public final float[] ᲈᛵᲇᛶ() {
        float f;
        float f2;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        if (this.ᲁᛵᛵᛶ) {
            f = this.ᲇᲀᛴᛸ;
            f2 = 100.0f;
        } else {
            f = this.ᛲᲀᛳᛶ * 360.0f;
            f2 = -90.0f;
        }
        double radians = Math.toRadians(f + f2);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float f3 = this.ᲀᛵᛵᲁ;
        return new float[]{(f3 * fCos) + width, (f3 * fSin) + height, fCos, fSin};
    }
}

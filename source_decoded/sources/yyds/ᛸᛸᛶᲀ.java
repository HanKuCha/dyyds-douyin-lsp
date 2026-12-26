package yyds;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛸᛶᲀ extends View {
    public BaseInterpolator ᛱᛸᛷᛸ;
    public int ᛲᛲᛸᲈ;
    public float ᛲᛴᲁᛷ;
    public int ᛲᲀᛳᛶ;
    public int ᛳᲈᲁᛲ;
    public byte ᛴᛱᛲᛵ;
    public boolean ᛵᛷᛶ;
    public RectF ᛵᲇᛴᲇ;
    public float ᛶᛱᛳᛸ;
    public float ᛶᛲᲁᲀ;
    public boolean ᛶᲈᛸ;
    public float ᛷᲈᛸᲀ;
    public ᛲᲈᛳᲈ ᛸᛳᛱᛷ;
    public float ᛸᛳᛶᲁ;
    public byte ᛸᛴᲈᛳ;
    public ᛲᲈᛳᲈ ᲀᛵᛵᲁ;
    public ᛱᲁᛵᲈ ᲀᲈᛳᲁ;
    public float ᲁᛱᲇᛳ;
    public ValueAnimator ᲁᛵᛵᛶ;
    public float ᲁᛵᲀᛵ;
    public float ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public Runnable ᲇᛵᲀᛷ;
    public float ᲇᲀᛴᛸ;
    public Paint ᲇᲈᛱᛵ;
    public float ᲇᲈᛷᲈ;
    public float ᲈᛴᛱᲇ;
    public float ᲈᛶᛱᛳ;

    public int getColor() {
        return this.ᲁᲈᲁᛶ;
    }

    public int getStatus() {
        return this.ᛴᛱᛲᛵ;
    }

    public int getStrokeWidth() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ᛲᲈᛳᲈ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            r0.ᛸᛲᛵᲁ = false;
        }
        ᛲᲈᛳᲈ r1 = this.ᲀᛵᛵᲁ;
        if (r1 != null) {
            r1.ᛸᛲᛵᲁ = false;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.ᲇᲈᛱᛵ;
        if (isInEditMode()) {
            canvas.drawArc(this.ᛵᲇᛴᲇ, 0.0f, 365.0f, false, paint);
            return;
        }
        if (this.ᛶᲈᛸ) {
            canvas.drawArc(this.ᛵᲇᛴᲇ, 0.0f, 365.0f, false, paint);
            this.ᛸᛴᲈᛳ = (byte) 2;
            ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, canvas);
            return;
        }
        byte b = this.ᛴᛱᛲᛵ;
        if (b == 0) {
            float fSin = (this.ᲁᛱᲇᛳ / 2.0f) + ((float) (Math.sin(Math.toRadians(this.ᲁᲈᛳᛸ)) * ((double) this.ᛲᛴᲁᛷ))) + this.ᛲᛴᲁᛷ;
            float f = this.ᛷᲈᛸᲀ;
            float f2 = f - fSin;
            this.ᲈᛴᛱᲇ = f2;
            if (f2 < 0.0f) {
                this.ᲈᛴᛱᲇ = f2 + 360.0f;
            }
            this.ᛶᛱᛳᛸ = fSin;
            this.ᲇᲈᛷᲈ = fSin < 0.0f ? 360.0f - fSin : fSin;
            canvas.drawArc(this.ᛵᲇᛴᲇ, f, -fSin, false, paint);
            return;
        }
        if (b == 1 || b == 2 || b == 3) {
            byte b2 = this.ᛸᛴᲈᛳ;
            if (b2 != 0) {
                if (b2 == 1) {
                    canvas.drawArc(this.ᛵᲇᛴᲇ, 0.0f, 360.0f, false, paint);
                    ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, canvas);
                    return;
                }
                return;
            }
            float f3 = this.ᛶᛱᛳᛸ + 5.0f;
            this.ᛶᛱᛳᛸ = f3;
            canvas.drawArc(this.ᛵᲇᛴᲇ, this.ᲈᛴᛱᲇ, f3, false, paint);
            if (this.ᛶᛱᛳᛸ - (360.0f - this.ᲇᲈᛷᲈ) >= this.ᲈᛴᛱᲇ) {
                this.ᛸᛴᲈᛳ = (byte) 1;
                Runnable runnable = this.ᲇᛵᲀᛷ;
                if (runnable != null) {
                    runnable.run();
                    this.ᲇᛵᲀᛷ = null;
                    return;
                }
                return;
            }
            return;
        }
        if (b == 4) {
            byte b3 = this.ᛸᛴᲈᛳ;
            if (b3 != 0) {
                if (b3 == 1) {
                    canvas.drawArc(this.ᛵᲇᛴᲇ, 0.0f, 360.0f, false, paint);
                    ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, canvas);
                    return;
                }
                return;
            }
            canvas.drawArc(this.ᛵᲇᛴᲇ, -90.0f, this.ᛷᲈᛸᲀ, false, paint);
            if (this.ᛷᲈᛸᲀ == 365.0f) {
                this.ᛸᛴᲈᛳ = (byte) 1;
                Runnable runnable2 = this.ᲇᛵᲀᛷ;
                if (runnable2 != null) {
                    runnable2.run();
                    this.ᲇᛵᲀᛷ = null;
                }
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.ᛸᛳᛶᲁ = (i * 1.0f) / 2.0f;
        this.ᲁᛵᲀᛵ = (i2 * 1.0f) / 2.0f;
        this.ᲈᛶᛱᛳ = (Math.min(getWidth(), getHeight()) / 2) - (this.ᛲᛲᛸᲈ / 2);
        float f = this.ᛸᛳᛶᲁ;
        float f2 = this.ᲈᛶᛱᛳ;
        float f3 = this.ᲁᛵᲀᛵ;
        this.ᛵᲇᛴᲇ = new RectF(f - f2, f3 - f2, f + f2, f3 + f2);
    }

    public final void ᛶᛴᛵᲁ(int i, Canvas canvas) {
        Paint paint = this.ᲇᲈᛱᛵ;
        ᛲᲈᛳᲈ r0 = this.ᛸᛳᛱᛷ;
        BaseInterpolator baseInterpolator = r0.ᛴᛱᛲᛵ;
        BaseInterpolator baseInterpolator2 = this.ᛱᛸᛷᛸ;
        if (baseInterpolator != baseInterpolator2) {
            r0.ᛴᛱᛲᛵ = baseInterpolator2;
        }
        ᛱᲁᛵᲈ r1 = this.ᲀᲈᛳᲁ;
        if (r1 != null) {
            r1.run();
            this.ᲀᲈᛳᲁ = null;
            if (ᛱᲇᲇᲈ.ᛸᛲᛵᲁ) {
                if (i == 1) {
                    performHapticFeedback(3);
                } else if (i == 2) {
                    new Handler(Looper.getMainLooper()).postDelayed(new ᛱᛲᛲᛶ(this, (byte) 0), 240L);
                } else if (i == 3) {
                    performHapticFeedback(3);
                    new Handler(Looper.getMainLooper()).postDelayed(new ᛱᛲᛲᛶ(this, (byte) 1), 150L);
                }
            }
        }
        if (i == 1) {
            float f = this.ᲈᛶᛱᛳ;
            float f2 = this.ᛸᛳᛶᲁ;
            float f3 = (int) (f / 20.0f);
            int i2 = (int) ((f2 - (f / 10.0f)) - f3);
            float f4 = f / 2.0f;
            int i3 = (int) (f2 - f4);
            int i4 = (int) (this.ᲁᛵᲀᛵ + f3);
            int i5 = (int) (f4 + f2);
            float f5 = i3;
            int i6 = (int) (((i5 - i3) * this.ᲇᲀᛴᛸ) + f5);
            Path path = new Path();
            path.moveTo(f5, i4);
            if (i6 < i2) {
                this.ᛳᲈᲁᛲ = i6;
                int i7 = (i6 - i3) + i4;
                this.ᛲᲀᛳᛶ = i7;
                path.lineTo(i6, i7);
            } else {
                this.ᛳᲈᲁᛲ = i2;
                int i8 = (i2 - i3) + i4;
                this.ᛲᲀᛳᛶ = i8;
                path.lineTo(i2, i8);
                path.lineTo(i6, this.ᛲᲀᛳᛶ - (i6 - this.ᛳᲈᲁᛲ));
            }
            canvas.drawPath(path, paint);
            return;
        }
        if (i == 2) {
            int i9 = (int) this.ᛸᛳᛶᲁ;
            float f6 = this.ᲁᛵᲀᛵ;
            float f7 = this.ᲈᛶᛱᛳ;
            float f8 = 1.0f * f7;
            int i10 = (int) (f6 - (f8 / 2.0f));
            int i11 = (int) ((f8 / 8.0f) + f6);
            int i12 = (int) (((f7 * 3.0f) / 7.0f) + f6);
            float f9 = this.ᲇᲀᛴᛸ;
            if (f9 < 0.9f) {
                float f10 = i9;
                float f11 = i10;
                canvas.drawLine(f10, f11, f10, ((i11 - i10) * f9) + f11, paint);
                return;
            } else {
                float f12 = i9;
                canvas.drawLine(f12, i10, f12, i11, paint);
                canvas.drawLine(f12, i12, f12, i12 + 1, paint);
                return;
            }
        }
        if (i != 3) {
            return;
        }
        float f13 = this.ᲁᛵᲀᛵ;
        float f14 = (this.ᲈᛶᛱᛳ * 4.0f) / 10.0f;
        int i13 = (int) (f13 - f14);
        int i14 = (int) (f14 + this.ᛸᛳᛶᲁ);
        float f15 = this.ᲇᲀᛴᛸ;
        if (f15 < 0.5f) {
            float f16 = i13;
            int i15 = (int) ((f15 * 2.0f * (i14 - i13)) + f16);
            this.ᛳᲈᲁᛲ = i15;
            this.ᛲᲀᛳᛶ = i15;
            float f17 = i15;
            canvas.drawLine(f16, f16, f17, f17, paint);
            return;
        }
        float f18 = i13;
        float f19 = i14 - i13;
        int i16 = (int) ((f15 * 2.0f * f19) + f18);
        this.ᛳᲈᲁᛲ = i16;
        this.ᛲᲀᛳᛶ = i16;
        float f20 = i14;
        canvas.drawLine(f18, f18, f20, f20, paint);
        float f21 = (this.ᲇᲀᛴᛸ - 0.5f) * 2.0f * f19;
        canvas.drawLine(f20, f18, (int) (f20 - f21), (int) (f21 + f18), paint);
    }

    public final void ᛸᛲᛵᲁ(float f) {
        ᛲᲈᛳᲈ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            r0.ᛸᛲᛵᲁ = false;
        }
        ᛲᲈᛳᲈ r1 = this.ᲀᛵᛵᲁ;
        if (r1 != null) {
            r1.ᛸᛲᛵᲁ = false;
        }
        if (this.ᛴᛱᛲᛵ != 4) {
            this.ᛷᲈᛸᲀ = 0.0f;
        }
        this.ᛶᲈᛸ = false;
        this.ᛴᛱᛲᛵ = (byte) 4;
        ᛲᲈᛳᲈ r4 = ᛲᲈᛳᲈ.ᛶᛴᛵᲁ(this.ᛷᲈᛸᲀ, f * 365.0f);
        this.ᛸᛳᛱᛷ = r4;
        r4.ᲈᛵᲇᛶ = (short) 1000;
        r4.ᛴᛱᛲᛵ = new DecelerateInterpolator(2.0f);
        ᛲᲈᛳᲈ r5 = this.ᛸᛳᛱᛷ;
        r5.ᛸᛳᛱᛷ = 0;
        r5.ᲇᛸᛵᛶ = new ᛸᲁᲈᛱ(this, (byte) 0);
        r5.ᲈᛵᲇᛶ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᲇᛲᛲᛳ(int i, BaseInterpolator baseInterpolator) {
        this.ᛱᛸᛷᛸ = baseInterpolator;
        this.ᛴᛱᛲᛵ = i;
        if (this.ᛸᛴᲈᛳ == 0) {
            this.ᲇᛵᲀᛷ = new ᛱᛲᛲᛶ(this, (byte) 5);
            return;
        }
        ValueAnimator valueAnimator = this.ᲁᛵᛵᛶ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.ᲁᛵᛵᛶ = null;
        }
        this.ᲇᲀᛴᛸ = 0.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.ᲁᛵᛵᛶ = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(300L);
        this.ᲁᛵᛵᛶ.addUpdateListener(new ᲁᛱ(this, (byte) 2));
        this.ᲁᛵᛵᛶ.start();
    }

    public final void ᲈᛵᲇᛶ() {
        synchronized (ᛸᛸᛶᲀ.class) {
            if (this.ᛵᛷᛶ) {
                return;
            }
            this.ᛵᛷᛶ = true;
            this.ᲇᲈᛱᛵ.setAntiAlias(true);
            this.ᲇᲈᛱᛵ.setStyle(Paint.Style.STROKE);
            this.ᲇᲈᛱᛵ.setStrokeWidth(this.ᛲᛲᛸᲈ);
            this.ᲇᲈᛱᛵ.setStrokeCap(Paint.Cap.ROUND);
            this.ᲇᲈᛱᛵ.setColor(this.ᲁᲈᲁᛶ);
            if (!isInEditMode()) {
                float refreshRate = ((WindowManager) getContext().getSystemService(WindowManager.class)).getDefaultDisplay().getMode().getRefreshRate();
                int i = (int) (refreshRate > 0.0f ? (long) (1000.0d / ((double) refreshRate)) : 16L);
                this.ᛲᛴᲁᛷ = (this.ᛶᛲᲁᲀ - this.ᲁᛱᲇᛳ) / 2.0f;
                ᛲᲈᛳᲈ r5 = ᛲᲈᛳᲈ.ᛶᛴᛵᲁ(0.0f, 365.0f);
                this.ᛸᛳᛱᛷ = r5;
                r5.ᲈᛵᲇᛶ = (short) 1000;
                r5.ᛴᛱᛲᛵ = new LinearInterpolator();
                ᛲᲈᛳᲈ r6 = this.ᛸᛳᛱᛷ;
                r6.ᛸᛳᛱᛷ = -1;
                r6.ᛷᲈᛸᲀ = i;
                r6.ᲇᛸᛵᛶ = new ᲁᲀᛵᲀ(this, false);
                ᛲᲈᛳᲈ r3 = ᛲᲈᛳᲈ.ᛶᛴᛵᲁ(0.0f, 365.0f);
                this.ᲀᛵᛵᲁ = r3;
                r3.ᲈᛵᲇᛶ = (short) 1500;
                r3.ᛷᲈᛸᲀ = i;
                r3.ᛴᛱᛲᛵ = new LinearInterpolator();
                ᛲᲈᛳᲈ r2 = this.ᲀᛵᛵᲁ;
                r2.ᛸᛳᛱᛷ = -1;
                r2.ᲇᛸᛵᛶ = new ᛸᲁᲈᛱ(this, (byte) 1);
                r2.ᲈᛵᲇᛶ();
                this.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ();
            }
        }
    }
}

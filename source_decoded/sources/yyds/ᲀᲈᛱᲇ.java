package yyds;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᛱᲇ extends ᛱᛶᛶᛳ implements ᲇᲁᛶᛴ {
    public final StateListDrawable ᛲᛲᛸᲈ;
    public int ᛲᛴᲁᛷ;
    public byte ᛲᲀᛳᛶ;
    public final ValueAnimator ᛳᲈᲁᛲ;
    public final int ᛴᛱᛲᛵ;
    public float ᛶᛲᲁᲀ;
    public final int ᛶᛴᛵᲁ;
    public int ᛷᲈᛸᲀ;
    public final Drawable ᛸᛲᛵᲁ;
    public final int ᛸᛳᛱᛷ;
    public final int ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public final ᛵᲁᲈᲁ ᲁᛵᛵᛶ;
    public final ᛶᲇᛸᛵ ᲁᛵᲀᛵ;
    public int ᲁᲈᛳᛸ;
    public final Drawable ᲁᲈᲁᛶ;
    public final StateListDrawable ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public float ᲇᲈᛱᛵ;
    public final int ᲈᛵᲇᛶ;
    public static final int[] ᲇᲀᛴᛸ = {R.attr.state_pressed};
    public static final int[] ᛱᛸᛷᛸ = new int[0];
    public int ᛵᛷᛶ = 0;
    public int ᛸᛳᛶᲁ = 0;
    public boolean ᲈᛶᛱᛳ = false;
    public boolean ᛵᲇᛴᲇ = false;
    public byte ᛸᛴᲈᛳ = 0;
    public byte ᲈᛴᛱᲇ = 0;
    public final int[] ᛶᛱᛳᛸ = new int[2];
    public final int[] ᲇᲈᛷᲈ = new int[2];

    public ᲀᲈᛱᲇ(ᛶᲇᛸᛵ r6, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.ᛳᲈᲁᛲ = valueAnimatorOfFloat;
        this.ᛲᲀᛳᛶ = (byte) 0;
        ᛵᲁᲈᲁ r2 = new ᛵᲁᲈᲁ(this, (byte) 8);
        this.ᲁᛵᛵᛶ = r2;
        ᛸᛵᛵᛷ r3 = new ᛸᛵᛵᛷ(this, (byte) 0);
        this.ᲇᛲᛲᛳ = stateListDrawable;
        this.ᛸᛲᛵᲁ = drawable;
        this.ᛲᛲᛸᲈ = stateListDrawable2;
        this.ᲁᲈᲁᛶ = drawable2;
        this.ᲇᛸᛵᛶ = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.ᛴᛱᛲᛵ = Math.max(i, drawable.getIntrinsicWidth());
        this.ᛸᛳᛱᛷ = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.ᲀᛵᛵᲁ = Math.max(i, drawable2.getIntrinsicWidth());
        this.ᛶᛴᛵᲁ = i2;
        this.ᲈᛵᲇᛶ = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new ᛷᲁᲁᲈ(this));
        valueAnimatorOfFloat.addUpdateListener(new ᲁᛱ(this, (byte) 0));
        ᛶᲇᛸᛵ r7 = this.ᲁᛵᲀᛵ;
        if (r7 == r6) {
            return;
        }
        if (r7 != null) {
            r7.ᛸᛲᛱᲀ(this);
            ᛶᲇᛸᛵ r8 = this.ᲁᛵᲀᛵ;
            r8.ᛸᛴᲈᛳ.remove(this);
            if (r8.ᲈᛴᛱᲇ == this) {
                r8.ᲈᛴᛱᲇ = null;
            }
            ArrayList arrayList = this.ᲁᛵᲀᛵ.ᲈᛵᛷᛶ;
            if (arrayList != null) {
                arrayList.remove(r3);
            }
            this.ᲁᛵᲀᛵ.removeCallbacks(r2);
        }
        this.ᲁᛵᲀᛵ = r6;
        r6.ᲁᲈᲁᛶ(this);
        this.ᲁᛵᲀᛵ.ᛸᛴᲈᛳ.add(this);
        this.ᲁᛵᲀᛵ.ᛸᛳᛱᛷ(r3);
    }

    public static int ᛸᛳᛱᛷ(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 != 0) {
            int i5 = i - i3;
            int i6 = (int) (((f2 - f) / i4) * i5);
            int i7 = i2 + i6;
            if (i7 < i5 && i7 >= 0) {
                return i6;
            }
        }
        return 0;
    }

    public final boolean ᛲᛲᛸᲈ(float f, float f2) {
        if (f2 < this.ᛸᛳᛶᲁ - this.ᛸᛳᛱᛷ) {
            return false;
        }
        int i = this.ᛲᛴᲁᛷ;
        int i2 = this.ᲁᛱᲇᛳ;
        return f >= ((float) (i - (i2 / 2))) && f <= ((float) ((i2 / 2) + i));
    }

    @Override // yyds.ᛱᛶᛶᛳ
    public final void ᛴᛱᛲᛵ(Canvas canvas, ᛶᲇᛸᛵ r11) {
        int i = this.ᛵᛷᛶ;
        ᛶᲇᛸᛵ r0 = this.ᲁᛵᲀᛵ;
        if (i != r0.getWidth() || this.ᛸᛳᛶᲁ != r0.getHeight()) {
            this.ᛵᛷᛶ = r0.getWidth();
            this.ᛸᛳᛶᲁ = r0.getHeight();
            ᲀᛵᛵᲁ(0);
            return;
        }
        if (this.ᛲᲀᛳᛶ != 0) {
            if (this.ᲈᛶᛱᛳ) {
                int i2 = this.ᛵᛷᛶ;
                int i3 = this.ᲇᛸᛵᛶ;
                int i4 = i2 - i3;
                int i5 = this.ᲁᲈᛳᛸ;
                int i6 = this.ᛷᲈᛸᲀ;
                int i7 = i5 - (i6 / 2);
                StateListDrawable stateListDrawable = this.ᲇᛲᛲᛳ;
                stateListDrawable.setBounds(0, 0, i3, i6);
                int i8 = this.ᛴᛱᛲᛵ;
                int i9 = this.ᛸᛳᛶᲁ;
                Drawable drawable = this.ᛸᛲᛵᲁ;
                drawable.setBounds(0, 0, i8, i9);
                if (r0.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i3, i7);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i3, -i7);
                } else {
                    canvas.translate(i4, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i7);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i4, -i7);
                }
            }
            if (this.ᛵᲇᛴᲇ) {
                int i10 = this.ᛸᛳᛶᲁ;
                int i11 = this.ᛸᛳᛱᛷ;
                int i12 = i10 - i11;
                int i13 = this.ᛲᛴᲁᛷ;
                int i14 = this.ᲁᛱᲇᛳ;
                int i15 = i13 - (i14 / 2);
                StateListDrawable stateListDrawable2 = this.ᛲᛲᛸᲈ;
                stateListDrawable2.setBounds(0, 0, i14, i11);
                int i16 = this.ᛵᛷᛶ;
                int i17 = this.ᲀᛵᛵᲁ;
                Drawable drawable2 = this.ᲁᲈᲁᛶ;
                drawable2.setBounds(0, 0, i16, i17);
                canvas.translate(0.0f, i12);
                drawable2.draw(canvas);
                canvas.translate(i15, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i15, -i12);
            }
        }
    }

    @Override // yyds.ᲇᲁᛶᛴ
    public final void ᛶᛴᛵᲁ(MotionEvent motionEvent) {
        if (this.ᛸᛴᲈᛳ != 0) {
            if (motionEvent.getAction() == 0) {
                boolean z = ᲁᲈᲁᛶ(motionEvent.getX(), motionEvent.getY());
                boolean z2 = ᛲᛲᛸᲈ(motionEvent.getX(), motionEvent.getY());
                if (z || z2) {
                    if (z2) {
                        this.ᲈᛴᛱᲇ = (byte) 1;
                        this.ᲇᲈᛱᛵ = (int) motionEvent.getX();
                    } else if (z) {
                        this.ᲈᛴᛱᲇ = (byte) 2;
                        this.ᛶᛲᲁᲀ = (int) motionEvent.getY();
                    }
                    ᲀᛵᛵᲁ(2);
                    return;
                }
                return;
            }
            if (motionEvent.getAction() == 1 && this.ᛸᛴᲈᛳ == 2) {
                this.ᛶᛲᲁᲀ = 0.0f;
                this.ᲇᲈᛱᛵ = 0.0f;
                ᲀᛵᛵᲁ(1);
                this.ᲈᛴᛱᲇ = (byte) 0;
                return;
            }
            if (motionEvent.getAction() == 2 && this.ᛸᛴᲈᛳ == 2) {
                ᛷᲈᛸᲀ();
                byte b = this.ᲈᛴᛱᲇ;
                ᛶᲇᛸᛵ r4 = this.ᲁᛵᲀᛵ;
                int i = this.ᲈᛵᲇᛶ;
                if (b == 1) {
                    float x = motionEvent.getX();
                    int[] iArr = this.ᲇᲈᛷᲈ;
                    iArr[0] = i;
                    int i2 = this.ᛵᛷᛶ - i;
                    iArr[1] = i2;
                    float fMax = Math.max(i, Math.min(i2, x));
                    if (Math.abs(this.ᛲᛴᲁᛷ - fMax) >= 2.0f) {
                        int i3 = ᛸᛳᛱᛷ(this.ᲇᲈᛱᛵ, fMax, iArr, r4.computeHorizontalScrollRange(), r4.computeHorizontalScrollOffset(), this.ᛵᛷᛶ);
                        if (i3 != 0) {
                            r4.scrollBy(i3, 0);
                        }
                        this.ᲇᲈᛱᛵ = fMax;
                    }
                }
                if (this.ᲈᛴᛱᲇ == 2) {
                    float y = motionEvent.getY();
                    int[] iArr2 = this.ᛶᛱᛳᛸ;
                    iArr2[0] = i;
                    int i4 = this.ᛸᛳᛶᲁ - i;
                    iArr2[1] = i4;
                    float fMax2 = Math.max(i, Math.min(i4, y));
                    if (Math.abs(this.ᲁᲈᛳᛸ - fMax2) >= 2.0f) {
                        int i5 = ᛸᛳᛱᛷ(this.ᛶᛲᲁᲀ, fMax2, iArr2, r4.computeVerticalScrollRange(), r4.computeVerticalScrollOffset(), this.ᛸᛳᛶᲁ);
                        if (i5 != 0) {
                            r4.scrollBy(0, i5);
                        }
                        this.ᛶᛲᲁᲀ = fMax2;
                    }
                }
            }
        }
    }

    public final void ᛷᲈᛸᲀ() {
        byte b = this.ᛲᲀᛳᛶ;
        ValueAnimator valueAnimator = this.ᛳᲈᲁᛲ;
        if (b != 0) {
            if (b != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.ᛲᲀᛳᛶ = (byte) 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ᲀᛵᛵᲁ(int i) {
        ᛶᲇᛸᛵ r0 = this.ᲁᛵᲀᛵ;
        ᛵᲁᲈᲁ r1 = this.ᲁᛵᛵᛶ;
        StateListDrawable stateListDrawable = this.ᲇᛲᛲᛳ;
        if (i == 2 && this.ᛸᛴᲈᛳ != 2) {
            stateListDrawable.setState(ᲇᲀᛴᛸ);
            r0.removeCallbacks(r1);
        }
        if (i == 0) {
            r0.invalidate();
        } else {
            ᛷᲈᛸᲀ();
        }
        if (this.ᛸᛴᲈᛳ == 2 && i != 2) {
            stateListDrawable.setState(ᛱᛸᛷᛸ);
            r0.removeCallbacks(r1);
            r0.postDelayed(r1, 1200L);
        } else if (i == 1) {
            r0.removeCallbacks(r1);
            r0.postDelayed(r1, 1500L);
        }
        this.ᛸᛴᲈᛳ = i;
    }

    public final boolean ᲁᲈᲁᛶ(float f, float f2) {
        int layoutDirection = this.ᲁᛵᲀᛵ.getLayoutDirection();
        int i = this.ᲇᛸᛵᛶ;
        if (layoutDirection == 1) {
            if (f > i) {
                return false;
            }
        } else if (f < this.ᛵᛷᛶ - i) {
            return false;
        }
        int i2 = this.ᲁᲈᛳᛸ;
        int i3 = this.ᛷᲈᛸᲀ / 2;
        return f2 >= ((float) (i2 - i3)) && f2 <= ((float) (i3 + i2));
    }

    @Override // yyds.ᲇᲁᛶᛴ
    public final void ᲇᛲᛲᛳ(boolean z) {
    }

    @Override // yyds.ᲇᲁᛶᛴ
    public final boolean ᲈᛵᲇᛶ(MotionEvent motionEvent) {
        byte b = this.ᛸᛴᲈᛳ;
        if (b != 1) {
            return b == 2;
        }
        boolean z = ᲁᲈᲁᛶ(motionEvent.getX(), motionEvent.getY());
        boolean z2 = ᛲᛲᛸᲈ(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!z && !z2) {
            return false;
        }
        if (z2) {
            this.ᲈᛴᛱᲇ = (byte) 1;
            this.ᲇᲈᛱᛵ = (int) motionEvent.getX();
        } else if (z) {
            this.ᲈᛴᛱᲇ = (byte) 2;
            this.ᛶᛲᲁᲀ = (int) motionEvent.getY();
        }
        ᲀᛵᛵᲁ(2);
        return true;
    }
}

package yyds;

import android.animation.ValueAnimator;
import android.os.SystemClock;
import android.view.View;
import com.ss.android.ugc.awemes.ui.ProgressParticleView;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᛶᛲ implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᲇᛶᛲ(ᲁᲀᛵᲀ r1, View view) {
        this.ᛶᛴᛵᲁ = (byte) 9;
        this.ᲈᛵᲇᛶ = r1;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0105  */
    /* JADX WARN: Code duplicated, block: B:44:0x010f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:57:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x012f A[SYNTHETIC] */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float f2;
        Iterator<E> it;
        ᛲᲈᛱᛴ r3;
        float f3;
        byte b = this.ᛶᛴᛵᲁ;
        boolean z = false;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛷᛷᲇᲈ) obj).ᛶᛴᛵᲁ(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ᲇᲈᲀᛴ r0 = (ᲇᲈᲀᛴ) obj;
                ᛴᛳᛸᛶ r1 = r0.ᛵᛸᛵᛴ;
                if (r0.ᛶᛴᛵᲁ()) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j = ᛲᛸᛸᛲ.ᲇᛸᛵᛶ(jElapsedRealtime - r0.ᛶᲈᛸ, 0L, 50L);
                    r0.ᛶᲈᛸ = jElapsedRealtime;
                    float f4 = j / 1000.0f;
                    if (!r0.ᲁᛵᛵᛶ) {
                        if (r0.ᛲᲀᛳᛶ > 0.0f) {
                        }
                        if (!r1.isEmpty()) {
                            f = 1.0f - (2.8f * f4);
                            if (f < 0.0f) {
                                f = 0.0f;
                            }
                            f2 = r0.ᛲᛲᛸᲈ * 90.0f * f4;
                            it = r1.iterator();
                            while (it.hasNext()) {
                                r3 = (ᛲᲈᛱᛴ) it.next();
                                f3 = r3.ᲇᛸᛵᛶ - f4;
                                r3.ᲇᛸᛵᛶ = f3;
                                if (f3 <= 0.0f) {
                                    it.remove();
                                } else {
                                    float f5 = r3.ᲇᛲᛲᛳ * f;
                                    r3.ᲇᛲᛲᛳ = f5;
                                    float f6 = (r3.ᛸᛲᛵᲁ * f) + f2;
                                    r3.ᛸᛲᛵᲁ = f6;
                                    r3.ᛶᛴᛵᲁ = (f5 * f4) + r3.ᛶᛴᛵᲁ;
                                    r3.ᲈᛵᲇᛶ = (f6 * f4) + r3.ᲈᛵᲇᛶ;
                                    r3.ᲁᲈᲁᛶ = ((ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f3 / r3.ᛴᛱᛲᛵ, 0.0f, 1.0f) * 0.65f) + 0.35f) * r3.ᛲᛲᛸᲈ;
                                }
                            }
                        }
                        r0.invalidate();
                    } else {
                        r0.ᲇᲀᛴᛸ = (((f4 * 360.0f) / 0.9f) + r0.ᲇᲀᛴᛸ) % 360.0f;
                    }
                    r0.ᲁᛱᲀᲈ = (30.0f * f4) + r0.ᲁᛱᲀᲈ;
                    float[] fArr = r0.ᲈᛵᲇᛶ();
                    while (true) {
                        float f7 = r0.ᲁᛱᲀᲈ;
                        if (f7 < 1.0f) {
                            if (!r1.isEmpty()) {
                                f = 1.0f - (2.8f * f4);
                                if (f < 0.0f) {
                                    f = 0.0f;
                                }
                                f2 = r0.ᛲᛲᛸᲈ * 90.0f * f4;
                                it = r1.iterator();
                                while (it.hasNext()) {
                                    r3 = (ᛲᲈᛱᛴ) it.next();
                                    f3 = r3.ᲇᛸᛵᛶ - f4;
                                    r3.ᲇᛸᛵᛶ = f3;
                                    if (f3 <= 0.0f) {
                                        it.remove();
                                    } else {
                                        float f8 = r3.ᲇᛲᛲᛳ * f;
                                        r3.ᲇᛲᛲᛳ = f8;
                                        float f9 = (r3.ᛸᛲᛵᲁ * f) + f2;
                                        r3.ᛸᛲᛵᲁ = f9;
                                        r3.ᛶᛴᛵᲁ = (f8 * f4) + r3.ᛶᛴᛵᲁ;
                                        r3.ᲈᛵᲇᛶ = (f9 * f4) + r3.ᲈᛵᲇᛶ;
                                        r3.ᲁᲈᲁᛶ = ((ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f3 / r3.ᛴᛱᛲᛵ, 0.0f, 1.0f) * 0.65f) + 0.35f) * r3.ᛲᛲᛸᲈ;
                                    }
                                }
                            }
                            r0.invalidate();
                        } else {
                            r0.ᲁᛱᲀᲈ = f7 - 1.0f;
                            r0.ᛸᛲᛵᲁ(fArr[0], fArr[1], fArr[2], fArr[3]);
                        }
                        break;
                    }
                } else {
                    r0.ᲇᛸᛵᛶ();
                }
                break;
            case 2:
                ᲇᛶᲀᛵ r2 = (ᲇᛶᲀᛵ) obj;
                r2.ᲁᲈᲁᛶ = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r2.invalidate();
                break;
            case 3:
                ᲀᛱᛶᛷ r4 = (ᲀᛱᛶᛷ) obj;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r4.ᛷᲈᛸᲀ = fFloatValue;
                float f10 = ((fFloatValue * 1.35f) - 0.35f) + 0.35f;
                if (f10 > 0.0f && f10 <= 1.0f) {
                    z = true;
                }
                ᛶᲀᲇᲁ r5 = r4.ᛴᛱᛲᛵ;
                if (r5 != null) {
                    r5.ᛴᛱᛲᛵ(Float.valueOf(ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(f10, 0.0f, 1.0f)), Boolean.valueOf(z));
                }
                r4.invalidateSelf();
                break;
            case 4:
                ᛸᛱᛴᛵ r6 = (ᛸᛱᛴᛵ) obj;
                r6.ᛸᛲᛵᲁ = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r6.invalidateSelf();
                break;
            case 5:
                ((ᛸᲇᲁᛲ) obj).invalidate();
                break;
            case 6:
                ((ᛳᛲᲀᲁ) obj).invalidate();
                break;
            case 7:
                ProgressParticleView.ᲈᛵᲇᛶ((ProgressParticleView) obj);
                break;
            case 8:
                ᛱᛴᲇᛴ r7 = (ᛱᛴᲇᛴ) obj;
                r7.ᛸᛳᛱᛷ += 0.016f;
                r7.invalidate();
                break;
            default:
                ((View) ((ᲇᲀᛱᲇ) ((ᲁᲀᛵᲀ) obj).ᛴᛱᛲᛵ).ᛸᛲᛵᲁ.getParent()).invalidate();
                break;
        }
    }

    public /* synthetic */ ᲇᛶᛲ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }
}

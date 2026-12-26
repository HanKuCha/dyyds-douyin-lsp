package yyds;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲇᛲᲁ {
    public final Context ᛶᛴᛵᲁ;
    public float ᛸᛲᛵᲁ;
    public VelocityTracker ᲇᛲᛲᛳ;
    public final ᲁᲁᲀ ᲈᛵᲇᛶ;
    public int ᲇᛸᛵᛶ = -1;
    public int ᛴᛱᛲᛵ = -1;
    public int ᛲᛲᛸᲈ = -1;
    public final int[] ᲁᲈᲁᛶ = {Integer.MAX_VALUE, 0};

    public ᲀᲇᛲᲁ(Context context, ᲁᲁᲀ r4) {
        this.ᛶᛴᛵᲁ = context;
        this.ᲈᛵᲇᛶ = r4;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0184  */
    public final void ᛶᛴᛵᲁ(MotionEvent motionEvent, int i) {
        int i2;
        int i3;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        boolean z;
        float f;
        VelocityTracker velocityTracker;
        float yVelocity;
        float fSqrt;
        long j;
        int i4;
        float f2;
        VelocityTracker velocityTracker2;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        int i5 = this.ᛴᛱᛲᛵ;
        int[] iArr = this.ᲁᲈᲁᛶ;
        if (i5 == source && this.ᛲᛲᛸᲈ == deviceId && this.ᲇᛸᛵᛶ == i) {
            z = false;
            i2 = 1;
            i3 = 0;
        } else {
            Context context = this.ᛶᛴᛵᲁ;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int deviceId2 = motionEvent.getDeviceId();
            int source2 = motionEvent.getSource();
            i2 = 1;
            int i6 = Build.VERSION.SDK_INT;
            i3 = 0;
            if (i6 >= 34) {
                scaledMinimumFlingVelocity = ᲈᛷᛵᛱ.ᛴᛱᛲᛵ(viewConfiguration, deviceId2, i, source2);
            } else {
                InputDevice device = InputDevice.getDevice(deviceId2);
                if (device == null || device.getMotionRange(i, source2) == null) {
                    scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                } else {
                    Resources resources = context.getResources();
                    int identifier = (source2 == 4194304 && i == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    if (identifier == -1) {
                        scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                    } else if (identifier == 0 || (scaledMinimumFlingVelocity = resources.getDimensionPixelSize(identifier)) < 0) {
                        scaledMinimumFlingVelocity = Integer.MAX_VALUE;
                    }
                }
            }
            iArr[0] = scaledMinimumFlingVelocity;
            int deviceId3 = motionEvent.getDeviceId();
            int source3 = motionEvent.getSource();
            if (i6 >= 34) {
                scaledMaximumFlingVelocity = ᲈᛷᛵᛱ.ᲇᛸᛵᛶ(viewConfiguration, deviceId3, i, source3);
            } else {
                InputDevice device2 = InputDevice.getDevice(deviceId3);
                if (device2 == null || device2.getMotionRange(i, source3) == null) {
                    scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                } else {
                    Resources resources2 = context.getResources();
                    int identifier2 = (source3 == 4194304 && i == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                    if (identifier2 == -1) {
                        scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                    } else if (identifier2 == 0 || (scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(identifier2)) < 0) {
                        scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                    }
                }
            }
            iArr[1] = scaledMaximumFlingVelocity;
            this.ᛴᛱᛲᛵ = source;
            this.ᛲᛲᛸᲈ = deviceId;
            this.ᲇᛸᛵᛶ = i;
            z = true;
        }
        int i7 = iArr[i3];
        VelocityTracker velocityTrackerObtain = this.ᲇᛲᛲᛳ;
        if (i7 == Integer.MAX_VALUE) {
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.recycle();
                this.ᲇᛲᛲᛳ = null;
                return;
            }
            return;
        }
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.ᲇᛲᛲᛳ = velocityTrackerObtain;
        }
        Map map = ᲁᛳᛱᛳ.ᛶᛴᛵᲁ;
        velocityTrackerObtain.addMovement(motionEvent);
        int i8 = 20;
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            Map map2 = ᲁᛳᛱᛳ.ᛶᛴᛵᲁ;
            if (!map2.containsKey(velocityTrackerObtain)) {
                map2.put(velocityTrackerObtain, new ᛲᲇᲀᲁ());
            }
            ᛲᲇᲀᲁ r3 = (ᛲᲇᲀᲁ) map2.get(velocityTrackerObtain);
            long[] jArr = r3.ᲈᛵᲇᛶ;
            long eventTime = motionEvent.getEventTime();
            int i9 = r3.ᛸᛲᛵᲁ;
            if (i9 != 0 && eventTime - jArr[r3.ᲇᛸᛵᛶ] > 40) {
                r3.ᛸᛲᛵᲁ = i3;
                r3.ᲇᛲᛲᛳ = 0.0f;
                i9 = 0;
            }
            int i10 = (r3.ᲇᛸᛵᛶ + 1) % 20;
            r3.ᲇᛸᛵᛶ = i10;
            if (i9 != 20) {
                r3.ᛸᛲᛵᲁ = i9 + 1;
            }
            r3.ᛶᛴᛵᲁ[i10] = motionEvent.getAxisValue(26);
            jArr[r3.ᲇᛸᛵᛶ] = eventTime;
        }
        float f3 = Float.MAX_VALUE;
        velocityTrackerObtain.computeCurrentVelocity(1000, Float.MAX_VALUE);
        ᛲᲇᲀᲁ r1 = (ᛲᲇᲀᲁ) ᲁᛳᛱᛳ.ᛶᛴᛵᲁ.get(velocityTrackerObtain);
        if (r1 != null) {
            float[] fArr = r1.ᛶᛴᛵᲁ;
            long[] jArr2 = r1.ᲈᛵᲇᛶ;
            int i11 = r1.ᛸᛲᛵᲁ;
            if (i11 >= 2) {
                int i12 = r1.ᲇᛸᛵᛶ;
                int i13 = ((i12 + 20) - (i11 - 1)) % 20;
                long j2 = jArr2[i12];
                while (true) {
                    j = jArr2[i13];
                    long j3 = j2 - j;
                    i4 = r1.ᛸᛲᛵᲁ;
                    if (j3 <= 100) {
                        break;
                    }
                    r1.ᛸᛲᛵᲁ = i4 - 1;
                    i13 = (i13 + 1) % 20;
                }
                if (i4 < 2) {
                    fSqrt = 0.0f;
                    f = 0.0f;
                    velocityTracker = velocityTrackerObtain;
                } else if (i4 == 2) {
                    int i14 = (i13 + 1) % 20;
                    long j4 = jArr2[i14];
                    if (j == j4) {
                        fSqrt = 0.0f;
                        f = 0.0f;
                    } else {
                        fSqrt = fArr[i14] / (j4 - j);
                        f = 0.0f;
                    }
                    velocityTracker = velocityTrackerObtain;
                } else {
                    float fAbs = 0.0f;
                    f = 0.0f;
                    int i15 = 0;
                    int i16 = 0;
                    while (true) {
                        if (i15 >= r1.ᛸᛲᛵᲁ - 1) {
                            break;
                        }
                        int i17 = i15 + i13;
                        long j5 = jArr2[i17 % 20];
                        int i18 = (i17 + 1) % i8;
                        if (jArr2[i18] == j5) {
                            f2 = f3;
                            velocityTracker2 = velocityTrackerObtain;
                        } else {
                            i16++;
                            float fSqrt2 = (fAbs < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(fAbs) * 2.0f));
                            float f4 = fArr[i18];
                            long j6 = jArr2[i18];
                            f2 = f3;
                            velocityTracker2 = velocityTrackerObtain;
                            float f5 = f4 / (j6 - j5);
                            fAbs += Math.abs(f5) * (f5 - fSqrt2);
                            if (i16 == i2) {
                                fAbs *= 0.5f;
                            }
                        }
                        i15++;
                        f3 = f2;
                        velocityTrackerObtain = velocityTracker2;
                        i8 = 20;
                        i2 = 1;
                    }
                    f3 = f3;
                    velocityTracker = velocityTrackerObtain;
                    fSqrt = (fAbs < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(fAbs) * 2.0f));
                }
            } else {
                fSqrt = 0.0f;
                f = 0.0f;
                velocityTracker = velocityTrackerObtain;
            }
            float f6 = fSqrt * 1000.0f;
            r1.ᲇᛲᛲᛳ = f6;
            if (f6 < -3.4028235E38f) {
                r1.ᲇᛲᛲᛳ = -3.4028235E38f;
            } else if (f6 > f3) {
                r1.ᲇᛲᛲᛳ = f3;
            }
        } else {
            f = 0.0f;
            velocityTracker = velocityTrackerObtain;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            yVelocity = ᲈᛷᛵᛱ.ᲈᛵᲇᛶ(velocityTracker, i);
        } else if (i == 0) {
            yVelocity = velocityTracker.getXVelocity();
        } else if (i == 1) {
            yVelocity = velocityTracker.getYVelocity();
        } else {
            ᛲᲇᲀᲁ r2 = (ᛲᲇᲀᲁ) ᲁᛳᛱᛳ.ᛶᛴᛵᲁ.get(velocityTracker);
            yVelocity = (r2 == null || i != 26) ? f : r2.ᲇᛲᛲᛳ;
        }
        ᲁᲁᲀ r4 = this.ᲈᛵᲇᛶ;
        float f7 = r4.ᲀᛵᛵᲁ() * yVelocity;
        float fSignum = Math.signum(f7);
        if (z || (fSignum != Math.signum(this.ᛸᛲᛵᲁ) && fSignum != f)) {
            r4.ᛶᛲᲁᲀ();
        }
        if (Math.abs(f7) < iArr[0]) {
            return;
        }
        int i19 = iArr[1];
        float fMax = Math.max(-i19, Math.min(f7, i19));
        this.ᛸᛲᛵᲁ = r4.ᲇᛲᛲᛳ(fMax) ? fMax : f;
    }
}

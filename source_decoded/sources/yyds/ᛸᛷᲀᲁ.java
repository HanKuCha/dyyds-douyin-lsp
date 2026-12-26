package yyds;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛷᲀᲁ {
    public ᲀᛷᛶᛲ ᛲᛴᲁᛷ;
    public Outline ᛴᛱᛲᛵ;
    public int ᛵᛷᛶ;
    public long ᛵᲇᛴᲇ;
    public RectF ᛶᛱᛳᛸ;
    public ᲀᛱᛳᛷ ᛶᛲᲁᲀ;
    public final ᛲᛱᛶᛶ ᛶᛴᛵᲁ;
    public ᛱᲈᛳᛲ ᛷᲈᛸᲀ;
    public long ᛸᛴᲈᛳ;
    public float ᲀᛵᛵᲁ;
    public boolean ᲁᛱᲇᛳ;
    public boolean ᲁᛵᲀᛵ;
    public ᲀᛱᛳᛷ ᲁᲈᛳᛸ;
    public ᛲᛸᛱᲇ ᲇᲈᛱᛵ;
    public boolean ᲈᛴᛱᲇ;
    public long ᲈᛶᛱᛳ;
    public ᛵᲇᛳᲀ ᲈᛵᲇᛶ = ᛲᲈᛴᛵ.ᲇᛲᛲᛳ;
    public ᲀᲈᲈᲁ ᲇᛲᛲᛳ = ᲀᲈᲈᲁ.ᛴᛱᛲᛵ;
    public ᲀᛸᲁᛱ ᛸᛲᛵᲁ = ᲀᛷᛱᲁ.ᛳᲈᲁᛲ;
    public final ᲁᛷᛸᲇ ᲇᛸᛵᛶ = new ᲁᛷᛸᲇ(this, 11);
    public boolean ᛲᛲᛸᲈ = true;
    public long ᲁᲈᲁᛶ = 0;
    public long ᛸᛳᛱᛷ = 9205357640488583168L;
    public final ᛱᛷᛷᛲ ᛸᛳᛶᲁ = new ᛱᛷᛷᛲ();

    static {
        Build.FINGERPRINT.toLowerCase(Locale.ROOT).equals("robolectric");
    }

    public ᛸᛷᲀᲁ(ᛲᛱᛶᛶ r6) {
        this.ᛶᛴᛵᲁ = r6;
        r6.ᛵᛷᛶ = false;
        r6.ᛶᛴᛵᲁ();
        this.ᲈᛶᛱᛳ = 0L;
        this.ᛵᲇᛴᲇ = 0L;
        this.ᛸᛴᲈᛳ = 9205357640488583168L;
    }

    public final void ᛲᛲᛸᲈ(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        ᛲᛱᛶᛶ r6 = this.ᛶᛴᛵᲁ;
        r6.ᲇᛲᛲᛳ.setPosition(i, i2, ((int) (j2 >> 32)) + i, ((int) (4294967295L & j2)) + i2);
        r6.ᛸᛲᛵᲁ = ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(j2);
    }

    public final void ᛴᛱᛲᛵ(long j) {
        if (ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(this.ᛸᛴᲈᛳ, j)) {
            return;
        }
        this.ᛸᛴᲈᛳ = j;
        long j2 = 9223372034707292159L & j;
        RenderNode renderNode = this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ;
        if (j2 == 9205357640488583168L) {
            renderNode.resetPivot();
        } else {
            renderNode.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            renderNode.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    public final void ᛶᛴᛵᲁ() {
        ᛲᛱᛶᛶ r1 = this.ᛶᛴᛵᲁ;
        RenderNode renderNode = r1.ᲇᛲᛲᛳ;
        if (this.ᛲᛲᛸᲈ) {
            boolean z = this.ᲈᛴᛱᲇ;
            if (z || r1.ᛶᛲᲁᲀ > 0.0f) {
                ᲀᛱᛳᛷ r5 = this.ᲁᲈᛳᛸ;
                if (r5 != null) {
                    Path path = r5.ᛶᛴᛵᲁ;
                    RectF rectF = this.ᛶᛱᛳᛸ;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.ᛶᛱᛳᛸ = rectF;
                    }
                    path.computeBounds(rectF, false);
                    Outline outline = this.ᛴᛱᛲᛵ;
                    if (outline == null) {
                        outline = new Outline();
                        this.ᛴᛱᛲᛵ = outline;
                    }
                    outline.setPath(path);
                    this.ᲁᛱᲇᛳ = !outline.canClip();
                    this.ᲁᲈᛳᛸ = r5;
                    outline.setAlpha(r1.ᲁᲈᲁᛶ);
                    rectF.width();
                    rectF.height();
                    renderNode.setOutline(outline);
                    r1.ᛲᛲᛸᲈ = true;
                    r1.ᛶᛴᛵᲁ();
                    if (this.ᲁᛱᲇᛳ && this.ᲈᛴᛱᲇ) {
                        r1.ᛵᛷᛶ = false;
                        r1.ᛶᛴᛵᲁ();
                        renderNode.discardDisplayList();
                    } else {
                        r1.ᛵᛷᛶ = this.ᲈᛴᛱᲇ;
                        r1.ᛶᛴᛵᲁ();
                    }
                } else {
                    r1.ᛵᛷᛶ = z;
                    r1.ᛶᛴᛵᲁ();
                    Outline outline2 = this.ᛴᛱᛲᛵ;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.ᛴᛱᛲᛵ = outline2;
                    }
                    Outline outline3 = outline2;
                    long j = ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(this.ᛵᲇᛴᲇ);
                    long j2 = this.ᲁᲈᲁᛶ;
                    long j3 = this.ᛸᛳᛱᛷ;
                    if (j3 != 9205357640488583168L) {
                        j = j3;
                    }
                    int i = (int) (j2 >> 32);
                    int i2 = (int) (j2 & 4294967295L);
                    outline3.setRoundRect(Math.round(Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat((int) (j >> 32)) + Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat((int) (j & 4294967295L)) + Float.intBitsToFloat(i2)), this.ᲀᛵᛵᲁ);
                    outline3.setAlpha(r1.ᲁᲈᲁᛶ);
                    renderNode.setOutline(outline3);
                    r1.ᛲᛲᛸᲈ = true;
                    r1.ᛶᛴᛵᲁ();
                }
            } else {
                r1.ᛵᛷᛶ = false;
                r1.ᛶᛴᛵᲁ();
                renderNode.setOutline(null);
                r1.ᛲᛲᛸᲈ = false;
                r1.ᛶᛴᛵᲁ();
            }
        }
        this.ᛲᛲᛸᲈ = false;
    }

    public final ᛱᲈᛳᛲ ᛸᛲᛵᲁ() {
        ᛱᲈᛳᛲ r1;
        ᛱᲈᛳᛲ r0 = this.ᛷᲈᛸᲀ;
        ᲀᛱᛳᛷ r2 = this.ᲁᲈᛳᛸ;
        if (r0 != null) {
            return r0;
        }
        if (r2 != null) {
            ᲈᛶᛵᛲ r3 = new ᲈᛶᛵᛲ(r2);
            this.ᛷᲈᛸᲀ = r3;
            return r3;
        }
        long j = ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(this.ᛵᲇᛴᲇ);
        long j2 = this.ᲁᲈᲁᛶ;
        long j3 = this.ᛸᛳᛱᛷ;
        if (j3 != 9205357640488583168L) {
            j = j3;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L)) + fIntBitsToFloat2;
        float f = this.ᲀᛵᛵᲁ;
        if (f > 0.0f) {
            r1 = new ᛷᲀᛴᛳ(ᛶᛸᛵᛶ.ᲈᛵᲇᛶ(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L)));
        } else {
            r1 = new ᛱᛷᲀᛴ(new ᲀᛸᛱᲇ(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.ᛷᲈᛸᲀ = r1;
        return r1;
    }

    public final void ᲁᲈᲁᛶ(long j, long j2, float f) {
        if (ᛳᛵᛸᛲ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, j) && this.ᛸᛳᛱᛷ == j2 && this.ᲀᛵᛵᲁ == f && this.ᲁᲈᛳᛸ == null) {
            return;
        }
        this.ᛷᲈᛸᲀ = null;
        this.ᲁᲈᛳᛸ = null;
        this.ᛲᛲᛸᲈ = true;
        this.ᲁᛱᲇᛳ = false;
        this.ᲁᲈᲁᛶ = j;
        this.ᛸᛳᛱᛷ = j2;
        this.ᲀᛵᛵᲁ = f;
        ᛶᛴᛵᲁ();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:0: B:20:0x0059->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[EDGE_INSN: B:34:0x0099->B:31:0x0099 BREAK  A[LOOP:0: B:20:0x0059->B:30:0x0096], SYNTHETIC] */
    public final void ᲇᛲᛲᛳ(ᛲᲁᛷᛷ r14) {
        ᛱᛷᛷᛲ r0 = this.ᛸᛳᛶᲁ;
        r0.ᲇᛲᛲᛳ = (ᛸᛷᲀᲁ) r0.ᲈᛵᲇᛶ;
        ᛷᛲᛱᲇ r1 = (ᛷᛲᛱᲇ) r0.ᛸᛲᛵᲁ;
        if (r1 != null && r1.ᲁᲈᲁᛶ()) {
            ᛷᛲᛱᲇ r2 = (ᛷᛲᛱᲇ) r0.ᲇᛸᛵᛶ;
            if (r2 == null) {
                int i = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
                r2 = new ᛷᛲᛱᲇ();
                r0.ᲇᛸᛵᛶ = r2;
            }
            r2.ᲀᛵᛵᲁ(r1);
            r1.ᲈᛵᲇᛶ();
        }
        r0.ᛶᛴᛵᲁ = true;
        this.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(r14);
        r0.ᛶᛴᛵᲁ = false;
        ᛸᛷᲀᲁ r15 = (ᛸᛷᲀᲁ) r0.ᲇᛲᛲᛳ;
        if (r15 != null) {
            r15.ᛵᛷᛶ--;
            r15.ᲈᛵᲇᛶ();
        }
        ᛷᛲᛱᲇ r16 = (ᛷᛲᛱᲇ) r0.ᲇᛸᛵᛶ;
        if (r16 == null || !r16.ᲁᲈᲁᛶ()) {
            return;
        }
        Object[] objArr = r16.ᲈᛵᲇᛶ;
        long[] jArr = r16.ᛶᛴᛵᲁ;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            ᛸᛷᲀᲁ r9 = (ᛸᛷᲀᲁ) objArr[(i2 << 3) + i4];
                            r9.ᛵᛷᛶ--;
                            r9.ᲈᛵᲇᛶ();
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    } else if (i2 != length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        r16.ᲈᛵᲇᛶ();
    }

    public final void ᲇᛸᛵᛶ() {
        ᛵᲇᛳᲀ r0 = this.ᲈᛵᲇᛶ;
        ᲀᲈᲈᲁ r1 = this.ᲇᛲᛲᛳ;
        ᲁᛷᛸᲇ r2 = this.ᲇᛸᛵᛶ;
        ᛲᛱᛶᛶ r3 = this.ᛶᛴᛵᲁ;
        ᲀᛷᛶᛲ r4 = r3.ᲈᛵᲇᛶ;
        RenderNode renderNode = r3.ᲇᛲᛲᛳ;
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        try {
            ᛷᛲᛴᛵ r7 = r3.ᛶᛴᛵᲁ;
            ᛵᛸᛷᲈ r8 = (ᛵᛸᛷᲈ) r7.ᛲᛲᛸᲈ;
            Canvas canvas = r8.ᛶᛴᛵᲁ;
            r8.ᛶᛴᛵᲁ = recordingCanvasBeginRecording;
            ᛸᲀᲈᛷ r6 = r4.ᛲᛲᛸᲈ;
            r6.ᛵᛸᛵᛴ(r0);
            r6.ᲁᛱᲀᲈ(r1);
            r6.ᛲᛲᛸᲈ = this;
            r6.ᛷᲀᛴᛱ(r3.ᛸᛲᛵᲁ);
            r6.ᛶᲈᛸ(r8);
            r2.ᲁᲈᲁᛶ(r4);
            ((ᛵᛸᛷᲈ) r7.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ = canvas;
        } finally {
            renderNode.endRecording();
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:0: B:14:0x002d->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:0: B:14:0x002d->B:24:0x006a], SYNTHETIC] */
    public final void ᲈᛵᲇᛶ() {
        if (this.ᲁᛵᲀᛵ && this.ᛵᛷᛶ == 0) {
            ᛱᛷᛷᛲ r0 = this.ᛸᛳᛶᲁ;
            ᛸᛷᲀᲁ r1 = (ᛸᛷᲀᲁ) r0.ᲈᛵᲇᛶ;
            if (r1 != null) {
                r1.ᛵᛷᛶ--;
                r1.ᲈᛵᲇᛶ();
                r0.ᲈᛵᲇᛶ = null;
            }
            ᛷᛲᛱᲇ r2 = (ᛷᛲᛱᲇ) r0.ᛸᛲᛵᲁ;
            if (r2 != null) {
                Object[] objArr = r2.ᲈᛵᲇᛶ;
                long[] jArr = r2.ᛶᛴᛵᲁ;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    ᛸᛷᲀᲁ r11 = (ᛸᛷᲀᲁ) objArr[(i << 3) + i3];
                                    r11.ᛵᛷᛶ--;
                                    r11.ᲈᛵᲇᛶ();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                r2.ᲈᛵᲇᛶ();
            }
            this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ.discardDisplayList();
        }
    }
}

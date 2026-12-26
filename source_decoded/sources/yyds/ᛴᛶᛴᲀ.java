package yyds;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RenderNode;
import android.os.Build;
import android.view.ViewParent;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛴᛶᛴᲀ extends ᛶᛷᛶᲁ implements ᛲᲈᲀᲇ, ᲇᲁᛴᛷ, ᛱᛱᲇᛸ {
    public ᲀᲈᲈᲁ ᛳᲈᲁᛲ;
    public ᛸᛸᛵᲁ ᛴᛸᲁᛷ;
    public ᛸᛷᲀᲁ ᛵᛱᛲᛴ;
    public ᛴᛶᛴᲀ ᛵᲇᛴᲇ;
    public ᲀᛸᲁᛱ ᛶᛱᛳᛸ;
    public ᛱᲀᛱᲈ ᛶᛲᲈᲈ;
    public boolean ᛶᛵ;
    public ᲁᲀᛴᲈ ᛶᲈᛸ;
    public boolean ᛷᲀᛴᛱ;
    public boolean ᛸᛴᲈᛳ;
    public ᛱᲈᛲᲀ ᲀᲈᛳᲁ;
    public boolean ᲁᛱᲀᲈ;
    public ᛸᛳᛸᛷ ᲁᛵᛵᛶ;
    public final ᲀᛷᲈᲁ ᲁᛵᲀᛵ;
    public ᛶᛳᛸᛱ ᲇᛱᲈᛵ;
    public float ᲇᛵᲀᛷ;
    public ᲇᛷᛵᛴ ᲇᲀᛴᛸ;
    public ᛵᲇᛳᲀ ᲇᲈᛷᲈ;
    public boolean ᲈᛴᛱᲇ;
    public ᛴᛶᛴᲀ ᲈᛶᛱᛳ;
    public static final ᛱᲇᛶᛲ ᛳᲁᲇ = new ᛱᲇᛶᛲ();
    public static final ᲁᲀᛴᲈ ᛶᛱᛸᛲ = new ᲁᲀᛴᲈ();
    public static final ᛲᛷᲁᛸ ᛸᛲᲁᲀ = new ᛲᛷᲁᛸ();
    public static final ᲀᛷᲇᛵ ᛶᛷᛷᛶ = new ᲀᛷᲇᛵ(9);
    public float ᛲᲀᛳᛶ = 0.8f;
    public long ᛱᛸᛷᛸ = 0;
    public ᛸᛴᲇᲈ ᛵᛸᛵᛴ = ᲁᛲᲇᛳ.ᛲᛲᛸᲈ;
    public final ᛱᲀᲀ ᲁᛳᛵᲀ = new ᛱᲀᲀ(this, 1);

    public ᛴᛶᛴᲀ(ᲀᛷᲈᲁ r3) {
        this.ᲁᛵᲀᛵ = r3;
        this.ᲇᲈᛷᲈ = r3.ᲁᛵᛵᛶ;
        this.ᛳᲈᲁᛲ = r3.ᲇᲀᛴᛸ;
    }

    @Override // yyds.ᛱ
    public final ᲀᲈᲈᲁ getLayoutDirection() {
        return this.ᲁᛵᲀᛵ.ᲇᲀᛴᛸ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void ᛱᛴᛸ() {
        ᲁᛱᛵᲁ r6;
        boolean z = ᛵᛵᲁᲇ.ᛴᛱᛲᛵ(128);
        ᲁᛱᛵᲁ r2 = ᛴᲀᛵᲈ(z);
        if (r2 == null || (r2.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ & 128) == 0) {
            return;
        }
        ᛷᛳᲇᛲ r3 = ᛸᲁᛴᛵ.ᲁᛱᲇᛳ();
        ᲀᛸᲁᛱ r4 = r3 != null ? r3.ᲇᛸᛵᛶ() : null;
        ᛷᛳᲇᛲ r5 = ᛸᲁᛴᛵ.ᛶᛱᛳᛸ(r3);
        try {
            if (!z) {
                r6 = ᛲᲈᛳᲀ().ᲀᛵᛵᲁ;
                if (r6 != null) {
                }
                ᛸᲁᛴᛵ.ᛶᲈᛸ(r3, r5, r4);
            }
            r6 = ᛲᲈᛳᲀ();
            for (ᲁᛱᛵᲁ r1 = ᛴᲀᛵᲈ(z); r1 != null && (r1.ᛸᛳᛱᛷ & 128) != 0; r1 = r1.ᛷᲈᛸᲀ) {
                if ((r1.ᲁᲈᲁᛶ & 128) != 0) {
                    ?? r7 = r1;
                    ?? r8 = 0;
                    while (r7 != 0) {
                        if (r7 instanceof ᛳᛸᲇᛱ) {
                            ((ᛳᛸᲇᛱ) r7).ᲇᛲᛲᛳ(this.ᲁᲈᲁᛶ);
                        } else if ((r7.ᲁᲈᲁᛶ & 128) != 0 && (r7 instanceof ᛵᛶᛴ)) {
                            ᲁᛱᛵᲁ r9 = ((ᛵᛶᛴ) r7).ᛵᲇᛴᲇ;
                            int i = 0;
                            r7 = r7;
                            r8 = r8;
                            while (r9 != null) {
                                if ((r9.ᲁᲈᲁᛶ & 128) != 0) {
                                    i++;
                                    r8 = r8;
                                    if (i == 1) {
                                        r7 = r9;
                                    } else {
                                        if (r8 == 0) {
                                            r8 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                        }
                                        if (r7 != 0) {
                                            r8.ᲈᛵᲇᛶ(r7);
                                            r7 = 0;
                                        }
                                        r8.ᲈᛵᲇᛶ(r9);
                                    }
                                }
                                r9 = r9.ᛷᲈᛸᲀ;
                                r7 = r7;
                                r8 = r8;
                            }
                            if (i != 1) {
                            }
                        }
                        r7 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r8);
                    }
                }
                if (r1 == r6) {
                    break;
                }
            }
            ᛸᲁᛴᛵ.ᛶᲈᛸ(r3, r5, r4);
        } catch (Throwable th) {
            ᛸᲁᛴᛵ.ᛶᲈᛸ(r3, r5, r4);
            throw th;
        }
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final boolean ᛱᛸᛷᛸ() {
        return ᛲᲈᛳᲀ().ᲁᛵᲀᛵ;
    }

    public final long ᛱᛸᛷᲁ() {
        return this.ᲇᲈᛷᲈ.ᛵᛸᛵᛴ(this.ᲁᛵᲀᛵ.ᛱᛸᛷᛸ.ᲇᛸᛵᛶ());
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final ᲀᛷᲈᲁ ᛱᲀᛲᲀ() {
        return this.ᲁᛵᲀᛵ;
    }

    public final boolean ᛲᛱᛴᛸ() {
        if (this.ᛴᛸᲁᛷ != null && this.ᛲᲀᛳᛶ <= 0.0f) {
            return true;
        }
        ᛴᛶᛴᲀ r2 = this.ᛵᲇᛴᲇ;
        if (r2 != null) {
            return r2.ᛲᛱᛴᛸ();
        }
        return false;
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final ᛶᛷᛶᲁ ᛲᛲᛱᲀ() {
        return this.ᲈᛶᛱᛳ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // yyds.ᛳᛱ, yyds.ᛲᲈᲀᲇ
    public final Object ᛲᛲᛸᲈ() {
        ᲀᛷᲈᲁ r0 = this.ᲁᛵᲀᛵ;
        if (!r0.ᛶᲈᛸ.ᲇᛲᛲᛳ(64)) {
            return null;
        }
        ᛲᲈᛳᲀ();
        Object obj = null;
        for (ᲁᛱᛵᲁ r9 = (ᛸᲈᛸᛶ) r0.ᛶᲈᛸ.ᲀᛵᛵᲁ; r9 != null; r9 = r9.ᲀᛵᛵᲁ) {
            if ((r9.ᲁᲈᲁᛶ & 64) != 0) {
                ?? r1 = r9;
                ?? r4 = 0;
                while (r1 != 0) {
                    if (r1 instanceof ᛳᲇᛵᛲ) {
                        obj = ((ᛳᲇᛵᛲ) r1).ᛶᛱᛸᛲ(obj);
                    } else if ((r1.ᲁᲈᲁᛶ & 64) != 0 && (r1 instanceof ᛵᛶᛴ)) {
                        ᲁᛱᛵᲁ r5 = ((ᛵᛶᛴ) r1).ᛵᲇᛴᲇ;
                        int i = 0;
                        r1 = r1;
                        r4 = r4;
                        while (r5 != null) {
                            if ((r5.ᲁᲈᲁᛶ & 64) != 0) {
                                i++;
                                r4 = r4;
                                if (i == 1) {
                                    r1 = r5;
                                } else {
                                    if (r4 == 0) {
                                        r4 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                    }
                                    if (r1 != 0) {
                                        r4.ᲈᛵᲇᛶ(r1);
                                        r1 = 0;
                                    }
                                    r4.ᲈᛵᲇᛶ(r5);
                                }
                            }
                            r5 = r5.ᛷᲈᛸᲀ;
                            r1 = r1;
                            r4 = r4;
                        }
                        if (i != 1) {
                        }
                    }
                    r1 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r4);
                }
            }
        }
        return obj;
    }

    public final ᛴᛶᛴᲀ ᛲᛵᛱᛲ(ᛴᛶᛴᲀ r6) {
        ᲀᛷᲈᲁ r0 = r6.ᲁᛵᲀᛵ;
        ᲀᛷᲈᲁ r1 = this.ᲁᛵᲀᛵ;
        if (r0 == r1) {
            ᲁᛱᛵᲁ r2 = r6.ᛲᲈᛳᲀ();
            ᲁᛱᛵᲁ r3 = ᛲᲈᛳᲀ();
            if (!r3.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitLocalAncestors called on an unattached node");
            }
            ᲁᛱᛵᲁ r4 = r3.ᛴᛱᛲᛵ;
            while (true) {
                r4 = r4.ᲀᛵᛵᲁ;
                if (r4 == null) {
                    break;
                }
                if ((r4.ᲁᲈᲁᛶ & 2) != 0 && r4 == r2) {
                    return r6;
                }
            }
            return this;
        }
        while (r0.ᲈᛶᛱᛳ > r1.ᲈᛶᛱᛳ) {
            r0 = r0.ᛸᛳᛶᲁ();
        }
        ᲀᛷᲈᲁ r5 = r1;
        while (r5.ᲈᛶᛱᛳ > r0.ᲈᛶᛱᛳ) {
            r5 = r5.ᛸᛳᛶᲁ();
        }
        while (r0 != r5) {
            r0 = r0.ᛸᛳᛶᲁ();
            r5 = r5.ᛸᛳᛶᲁ();
            if (r0 == null || r5 == null) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("layouts are not part of the same hierarchy");
                return null;
            }
        }
        if (r5 != r1) {
            if (r0 != r6.ᲁᛵᲀᛵ) {
                return (ᛲᲁᲇᛲ) r0.ᛶᲈᛸ.ᲁᲈᲁᛶ;
            }
            return r6;
        }
        return this;
    }

    public final void ᛲᛶᲀᲀ(ᛴᛶᛴᲀ r6, ᛱᲈᛲᲀ r7, boolean z) {
        if (r6 != this) {
            ᛴᛶᛴᲀ r0 = this.ᛵᲇᛴᲇ;
            if (r0 != null) {
                r0.ᛲᛶᲀᲀ(r6, r7, z);
            }
            long j = this.ᛱᛸᛷᛸ;
            float f = (int) (j >> 32);
            r7.ᛶᛴᛵᲁ -= f;
            r7.ᲇᛲᛲᛳ -= f;
            float f2 = (int) (j & 4294967295L);
            r7.ᲈᛵᲇᛶ -= f2;
            r7.ᛸᛲᛵᲁ -= f2;
            ᛸᛸᛵᲁ r1 = this.ᛴᛸᲁᛷ;
            if (r1 != null) {
                ᛱᲀᛲᛱ r2 = (ᛱᲀᛲᛱ) r1;
                float[] fArr = r2.ᛶᛴᛵᲁ();
                if (!r2.ᛶᛱᛳᛸ) {
                    if (fArr == null) {
                        r7.ᛶᛴᛵᲁ = 0.0f;
                        r7.ᲈᛵᲇᛶ = 0.0f;
                        r7.ᲇᛲᛲᛳ = 0.0f;
                        r7.ᛸᛲᛵᲁ = 0.0f;
                    } else {
                        ᛱᛵᲀᛸ.ᛵᲇᛴᲇ(fArr, r7);
                    }
                }
                if (this.ᲈᛴᛱᲇ && z) {
                    long j2 = this.ᲁᲈᲁᛶ;
                    r7.ᛶᛴᛵᲁ(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
            }
        }
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final void ᛲᛸᛱᛷ() {
        ᛶᛱᛸᛲ(this.ᛱᛸᛷᛸ, this.ᲇᛵᲀᛷ, this.ᛶᛱᛳᛸ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [yyds.ᛵᲈᛴᛳ] */
    public final void ᛲᛸᛱᲀ(ᛸᛳᛸᛷ r26) {
        ᛴᛶᛴᲀ r7;
        long j;
        ᛸᛳᛸᛷ r2 = this.ᲁᛵᛵᛶ;
        if (r26 != r2) {
            this.ᲁᛵᛵᛶ = r26;
            ᲀᛷᲈᲁ r3 = this.ᲁᛵᲀᛵ;
            if (r2 == null || r26.ᲇᛸᛵᛶ() != r2.ᲇᛸᛵᛶ() || r26.ᲇᛲᛲᛳ() != r2.ᲇᛲᛲᛳ()) {
                int i = r26.ᲇᛸᛵᛶ();
                int i2 = r26.ᲇᛲᛲᛳ();
                ᛸᛸᛵᲁ r8 = this.ᛴᛸᲁᛷ;
                if (r8 != null) {
                    ((ᛱᲀᛲᛱ) r8).ᲇᛸᛵᛶ((((long) i) << 32) | (((long) i2) & 4294967295L));
                } else if (r3.ᲀᲈᛳᲁ() && (r7 = this.ᛵᲇᛴᲇ) != null) {
                    r7.ᛶᛴᛵᛷ();
                }
                ᛸᛲᲁᲀ((((long) i) << 32) | (((long) i2) & 4294967295L));
                if (this.ᛶᛱᛳᛸ != null) {
                    ᛲᲈᛷᛳ(false);
                }
                boolean z = ᛵᛵᲁᲇ.ᛴᛱᛲᛵ(4);
                ᲁᛱᛵᲁ r9 = ᛲᲈᛳᲀ();
                if (z || (r9 = r9.ᲀᛵᛵᲁ) != null) {
                    for (ᲁᛱᛵᲁ r6 = ᛴᲀᛵᲈ(z); r6 != null && (r6.ᛸᛳᛱᛷ & 4) != 0; r6 = r6.ᛷᲈᛸᲀ) {
                        if ((r6.ᲁᲈᲁᛶ & 4) != 0) {
                            ?? r10 = r6;
                            ?? r11 = 0;
                            while (r10 != 0) {
                                if (r10 instanceof ᛷᛵᲇᲈ) {
                                    ((ᛷᛵᲇᲈ) r10).ᛸᛲᲁᲀ();
                                } else if ((r10.ᲁᲈᲁᛶ & 4) != 0 && (r10 instanceof ᛵᛶᛴ)) {
                                    ᲁᛱᛵᲁ r12 = ((ᛵᛶᛴ) r10).ᛵᲇᛴᲇ;
                                    int i3 = 0;
                                    r10 = r10;
                                    r11 = r11;
                                    while (r12 != null) {
                                        if ((r12.ᲁᲈᲁᛶ & 4) != 0) {
                                            i3++;
                                            r11 = r11;
                                            if (i3 == 1) {
                                                r10 = r12;
                                            } else {
                                                if (r11 == 0) {
                                                    r11 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                }
                                                if (r10 != 0) {
                                                    r11.ᲈᛵᲇᛶ(r10);
                                                    r10 = 0;
                                                }
                                                r11.ᲈᛵᲇᛶ(r12);
                                            }
                                        }
                                        r12 = r12.ᛷᲈᛸᲀ;
                                        r10 = r10;
                                        r11 = r11;
                                    }
                                    if (i3 != 1) {
                                    }
                                }
                                r10 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r11);
                            }
                        }
                        if (r6 == r9) {
                            break;
                        }
                    }
                }
                ᲈᛲᛵᛷ r4 = r3.ᲁᛵᲀᛵ;
                if (r4 != null) {
                    r4.ᛵᲇᛴᲇ(r3);
                }
                r3.ᛷᲀᛴᛱ(this);
            }
            ᲇᛷᛵᛴ r5 = this.ᲇᲀᛴᛸ;
            if ((r5 == null || r5.ᲇᛸᛵᛶ == 0) && r26.ᛶᛴᛵᲁ().isEmpty()) {
                return;
            }
            ᲇᛷᛵᛴ r13 = this.ᲇᲀᛴᛸ;
            Map map = r26.ᛶᛴᛵᲁ();
            long j2 = -9187201950435737472L;
            if (r13 == null || r13.ᲇᛸᛵᛶ != map.size()) {
                j = 255;
            } else {
                Object[] objArr = r13.ᲈᛵᲇᛶ;
                int[] iArr = r13.ᲇᛲᛲᛳ;
                long[] jArr = r13.ᛶᛴᛵᲁ;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i4 = 0;
                j = 255;
                loop0: while (true) {
                    long j3 = jArr[i4];
                    Object[] objArr2 = objArr;
                    if ((((~j3) << 7) & j3 & j2) != j2) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j3 & 255) < 128) {
                                int i7 = (i4 << 3) + i6;
                                Object obj = objArr2[i7];
                                int i8 = iArr[i7];
                                Integer num = (Integer) map.get((ᛳᛵᛳᛷ) obj);
                                if (num == null || num.intValue() != i8) {
                                    break loop0;
                                } else {
                                    j2 = -9187201950435737472L;
                                }
                            }
                            j3 >>= 8;
                        }
                        if (i5 != 8) {
                            return;
                        }
                    }
                    if (i4 == length) {
                        return;
                    }
                    i4++;
                    objArr = objArr2;
                }
            }
            r3.ᛵᛸᛵᛴ.ᲇᲈᛱᛵ.ᛲᲀᛳᛶ.ᲁᲈᲁᛶ();
            ᲇᛷᛵᛴ r14 = this.ᲇᲀᛴᛸ;
            if (r14 == null) {
                ᲇᛷᛵᛴ r15 = ᲁᲀᲇᲀ.ᛶᛴᛵᲁ;
                r14 = new ᲇᛷᛵᛴ();
                this.ᲇᲀᛴᛸ = r14;
            }
            r14.ᲇᛸᛵᛶ = 0;
            long[] jArr2 = r14.ᛶᛴᛵᲁ;
            if (jArr2 != ᛵᲀᛳᛵ.ᛶᛴᛵᲁ) {
                ᲁᲇᲁᲈ.ᛶᛷᛷᛶ(-9187201950435737472L, jArr2);
                long[] jArr3 = r14.ᛶᛴᛵᲁ;
                int i9 = r14.ᛸᛲᛵᲁ;
                int i10 = i9 >> 3;
                long j4 = j << ((i9 & 7) << 3);
                jArr3[i10] = (jArr3[i10] & (~j4)) | j4;
            }
            Arrays.fill(r14.ᲈᛵᲇᛶ, 0, r14.ᛸᛲᛵᲁ, (Object) null);
            r14.ᛴᛱᛲᛵ = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ(r14.ᛸᛲᛵᲁ) - r14.ᲇᛸᛵᛶ;
            for (Map.Entry entry : r26.ᛶᛴᛵᲁ().entrySet()) {
                r14.ᛴᛱᛲᛵ(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    public abstract ᲁᛱᛵᲁ ᛲᲈᛳᲀ();

    public final void ᛲᲈᛷᛳ(boolean z) {
        char c;
        ᲈᛲᛵᛷ r26;
        boolean z2;
        ᲈᛲᛵᛷ r1;
        ᛱᲀᲀ r6;
        ᛱᲀᲀ r7;
        ᛸᛸᛵᲁ r2 = this.ᛴᛸᲁᛷ;
        ᲀᛸᲁᛱ r3 = this.ᛶᛱᛳᛸ;
        if (r2 == null) {
            if (r3 == null) {
                return;
            }
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("null layer with a non-null layerBlock");
            return;
        }
        if (r3 == null) {
            throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("updateLayerParameters requires a non-null layerBlock");
        }
        ᛱᲇᛶᛲ r4 = ᛳᲁᲇ;
        r4.ᛶᛴᛵᲁ();
        ᲀᛷᲈᲁ r5 = this.ᲁᛵᲀᛵ;
        r4.ᲁᛵᲀᛵ = r5.ᲁᛵᛵᛶ;
        r4.ᲈᛶᛱᛳ = r5.ᲇᲀᛴᛸ;
        r4.ᛸᛳᛶᲁ = ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(this.ᲁᲈᲁᛶ);
        ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r5).getSnapshotObserver().ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(this, ᲀᛷᛱᲁ.ᲇᲀᛴᛸ, new ᲁᲁᛷᛶ(r3, this, (byte) 6));
        ᲁᲀᛴᲈ r8 = this.ᛶᲈᛸ;
        if (r8 == null) {
            r8 = new ᲁᲀᛴᲈ();
            this.ᛶᲈᛸ = r8;
        }
        ᲁᲀᛴᲈ r9 = ᛶᛱᛸᛲ;
        r9.getClass();
        r9.ᛶᛴᛵᲁ = r8.ᛶᛴᛵᲁ;
        r9.ᲈᛵᲇᛶ = r8.ᲈᛵᲇᛶ;
        r9.ᲇᛲᛲᛳ = r8.ᲇᛲᛲᛳ;
        r9.ᛸᛲᛵᲁ = r8.ᛸᛲᛵᲁ;
        r9.ᲇᛸᛵᛶ = r8.ᲇᛸᛵᛶ;
        float f = r4.ᛲᛲᛸᲈ;
        r8.ᛶᛴᛵᲁ = f;
        r8.ᲈᛵᲇᛶ = r4.ᲁᲈᲁᛶ;
        r8.ᲇᛲᛲᛳ = r4.ᲀᛵᛵᲁ;
        r8.ᛸᛲᛵᲁ = r4.ᲁᛱᲇᛳ;
        long j = r4.ᛲᛴᲁᛷ;
        r8.ᲇᛸᛵᛶ = j;
        ᛱᲀᛲᛱ r10 = (ᛱᲀᛲᛱ) r2;
        ᲈᛲᛵᛷ r11 = r10.ᲁᲈᲁᛶ;
        int i = r4.ᛴᛱᛲᛵ | r10.ᲁᛵᲀᛵ;
        r10.ᛵᛷᛶ = r4.ᲈᛶᛱᛳ;
        r10.ᲇᲈᛱᛵ = r4.ᲁᛵᲀᛵ;
        int i2 = i & 4096;
        if (i2 != 0) {
            r10.ᲈᛶᛱᛳ = j;
        }
        if ((i & 1) != 0) {
            ᛲᛱᛶᛶ r12 = r10.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
            if (r12.ᲀᛵᛵᲁ != f) {
                r12.ᲀᛵᛵᲁ = f;
                r12.ᲇᛲᛲᛳ.setScaleX(f);
            }
        }
        if ((i & 2) != 0) {
            ᛸᛷᲀᲁ r13 = r10.ᛴᛱᛲᛵ;
            float f2 = r4.ᲁᲈᲁᛶ;
            ᛲᛱᛶᛶ r14 = r13.ᛶᛴᛵᲁ;
            if (r14.ᛷᲈᛸᲀ != f2) {
                r14.ᛷᲈᛸᲀ = f2;
                r14.ᲇᛲᛲᛳ.setScaleY(f2);
            }
        }
        if ((i & 4) != 0) {
            ᛸᛷᲀᲁ r15 = r10.ᛴᛱᛲᛵ;
            float f3 = r4.ᛸᛳᛱᛷ;
            ᛲᛱᛶᛶ r16 = r15.ᛶᛴᛵᲁ;
            if (r16.ᲁᲈᲁᛶ != f3) {
                r16.ᲁᲈᲁᛶ = f3;
                r16.ᲇᛲᛲᛳ.setAlpha(f3);
            }
        }
        if ((i & 8) != 0) {
            ᛲᛱᛶᛶ r17 = r10.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
        }
        if ((i & 16) != 0) {
            ᛸᛷᲀᲁ r18 = r10.ᛴᛱᛲᛵ;
            float f4 = r4.ᲀᛵᛵᲁ;
            ᛲᛱᛶᛶ r19 = r18.ᛶᛴᛵᲁ;
            if (r19.ᲁᲈᛳᛸ != f4) {
                r19.ᲁᲈᛳᛸ = f4;
                r19.ᲇᛲᛲᛳ.setTranslationY(f4);
            }
        }
        if ((i & 32) != 0) {
            ᛸᛷᲀᲁ r20 = r10.ᛴᛱᛲᛵ;
            float f5 = r4.ᛷᲈᛸᲀ;
            ᛲᛱᛶᛶ r110 = r20.ᛶᛴᛵᲁ;
            if (r110.ᛶᛲᲁᲀ != f5) {
                r110.ᛶᛲᲁᲀ = f5;
                r110.ᲇᛲᛲᛳ.setElevation(f5);
                r20.ᛲᛲᛸᲈ = true;
                r20.ᛶᛴᛵᲁ();
            }
            if (r4.ᛷᲈᛸᲀ > 0.0f && !r10.ᲇᲈᛷᲈ && (r7 = r10.ᲀᛵᛵᲁ) != null) {
                r7.ᲈᛵᲇᛶ();
            }
        }
        if ((i & 64) != 0) {
            ᛸᛷᲀᲁ r21 = r10.ᛴᛱᛲᛵ;
            long j2 = r4.ᲁᲈᛳᛸ;
            ᛲᛱᛶᛶ r22 = r21.ᛶᛴᛵᲁ;
            long j3 = r22.ᲁᛱᲇᛳ;
            int i3 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
            if (!ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(j2, j3)) {
                r22.ᲁᛱᲇᛳ = j2;
                r22.ᲇᛲᛲᛳ.setAmbientShadowColor(ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(j2));
            }
        }
        if ((i & 128) != 0) {
            ᛸᛷᲀᲁ r23 = r10.ᛴᛱᛲᛵ;
            long j4 = r4.ᛶᛲᲁᲀ;
            ᛲᛱᛶᛶ r24 = r23.ᛶᛴᛵᲁ;
            long j5 = r24.ᛲᛴᲁᛷ;
            int i4 = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
            if (!ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(j4, j5)) {
                r24.ᛲᛴᲁᛷ = j4;
                r24.ᲇᛲᛲᛳ.setSpotShadowColor(ᛴᛸᛳᛶ.ᲈᛴᛱᲇ(j4));
            }
        }
        if ((i & 1024) != 0) {
            ᛲᛱᛶᛶ r25 = r10.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
        }
        if ((i & 256) != 0) {
            ᛲᛱᛶᛶ r27 = r10.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
        }
        if ((i & 512) != 0) {
            ᛲᛱᛶᛶ r28 = r10.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
        }
        if ((i & 2048) != 0) {
            ᛸᛷᲀᲁ r29 = r10.ᛴᛱᛲᛵ;
            float f6 = r4.ᲁᛱᲇᛳ;
            ᛲᛱᛶᛶ r30 = r29.ᛶᛴᛵᲁ;
            if (r30.ᲇᲈᛱᛵ != f6) {
                r30.ᲇᲈᛱᛵ = f6;
                r30.ᲇᛲᛲᛳ.setCameraDistance(f6);
            }
        }
        if (i2 != 0) {
            c = ' ';
            boolean z3 = ᛲᛵᛳᛸ.ᛶᛴᛵᲁ(r10.ᲈᛶᛱᛳ, ᛲᛵᛳᛸ.ᲈᛵᲇᛶ);
            ᛸᛷᲀᲁ r31 = r10.ᛴᛱᛲᛵ;
            if (z3) {
                r31.ᛴᛱᛲᛵ(9205357640488583168L);
            } else {
                r31.ᛴᛱᛲᛵ((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (r10.ᲈᛶᛱᛳ >> 32)) * ((int) (r10.ᛷᲈᛸᲀ >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (r10.ᲈᛶᛱᛳ & 4294967295L)) * ((int) (r10.ᛷᲈᛸᲀ & 4294967295L)))) & 4294967295L));
            }
        } else {
            c = ' ';
        }
        if ((i & 16384) != 0) {
            ᛸᛷᲀᲁ r32 = r10.ᛴᛱᛲᛵ;
            boolean z4 = r4.ᛵᛷᛶ;
            if (r32.ᲈᛴᛱᲇ != z4) {
                r32.ᲈᛴᛱᲇ = z4;
                r32.ᛲᛲᛸᲈ = true;
                r32.ᛶᛴᛵᲁ();
            }
        }
        if ((131072 & i) != 0) {
            ᛲᛱᛶᛶ r33 = r10.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
        }
        if ((262144 & i) != 0) {
            ᛲᛱᛶᛶ r34 = r10.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
        }
        if ((524288 & i) != 0) {
            ᛸᛷᲀᲁ r35 = r10.ᛴᛱᛲᛵ;
            byte b = r4.ᛵᲇᛴᲇ;
            ᛲᛱᛶᛶ r36 = r35.ᛶᛴᛵᲁ;
            if (r36.ᛸᛳᛱᛷ != b) {
                r36.ᛸᛳᛱᛷ = b;
                Paint paint = r36.ᲇᛸᛵᛶ;
                if (paint == null) {
                    paint = new Paint();
                    r36.ᲇᛸᛵᛶ = paint;
                }
                paint.setBlendMode(ᛷᛴᛱᲀ.ᛵᛸᛵᛴ(b));
                r36.ᲇᛲᛲᛳ();
            }
        }
        if ((32768 & i) != 0) {
            ᛲᛱᛶᛶ r37 = r10.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ;
            if (r37.ᲈᛶᛱᛳ != 0) {
                r37.ᲈᛶᛱᛳ = (byte) 0;
                r37.ᲇᛲᛲᛳ();
            }
        }
        if ((i & 7963) != 0) {
            r10.ᛸᛴᲈᛳ = true;
            r10.ᲈᛴᛱᲇ = true;
        }
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r10.ᛵᲇᛴᲇ, r4.ᛸᛴᲈᛳ)) {
            r26 = r11;
            z2 = false;
        } else {
            ᛱᲈᛳᛲ r38 = r4.ᛸᛴᲈᛳ;
            r10.ᛵᲇᛴᲇ = r38;
            if (r38 == null) {
                r26 = r11;
            } else {
                ᛸᛷᲀᲁ r111 = r10.ᛴᛱᛲᛵ;
                if (r38 instanceof ᛱᛷᲀᛴ) {
                    ᲀᛸᛱᲇ r112 = ((ᛱᛷᲀᛴ) r38).ᛶᛲᲁᲀ;
                    float f7 = r112.ᛶᛴᛵᲁ;
                    float f8 = r112.ᲈᛵᲇᛶ;
                    r26 = r11;
                    r111.ᲁᲈᲁᛶ((((long) Float.floatToRawIntBits(f7)) << c) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L), (((long) Float.floatToRawIntBits(r112.ᲇᛲᛲᛳ - f7)) << c) | (((long) Float.floatToRawIntBits(r112.ᛸᛲᛵᲁ - f8)) & 4294967295L), 0.0f);
                } else {
                    r26 = r11;
                    if (r38 instanceof ᲈᛶᛵᛲ) {
                        ᲀᛱᛳᛷ r39 = ((ᲈᛶᛵᛲ) r38).ᛶᛲᲁᲀ;
                        r111.ᛷᲈᛸᲀ = null;
                        r111.ᛸᛳᛱᛷ = 9205357640488583168L;
                        r111.ᲁᲈᲁᛶ = 0L;
                        r111.ᲀᛵᛵᲁ = 0.0f;
                        r111.ᛲᛲᛸᲈ = true;
                        r111.ᲁᛱᲇᛳ = false;
                        r111.ᲁᲈᛳᛸ = r39;
                        r111.ᛶᛴᛵᲁ();
                    } else {
                        if (!(r38 instanceof ᛷᲀᛴᛳ)) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return;
                        }
                        ᛷᲀᛴᛳ r40 = (ᛷᲀᛴᛳ) r38;
                        ᲀᛱᛳᛷ r41 = r40.ᲁᛱᲇᛳ;
                        if (r41 != null) {
                            r111.ᛷᲈᛸᲀ = null;
                            r111.ᛸᛳᛱᛷ = 9205357640488583168L;
                            r111.ᲁᲈᲁᛶ = 0L;
                            r111.ᲀᛵᛵᲁ = 0.0f;
                            r111.ᛲᛲᛸᲈ = true;
                            r111.ᲁᛱᲇᛳ = false;
                            r111.ᲁᲈᛳᛸ = r41;
                            r111.ᛶᛴᛵᲁ();
                        } else {
                            ᛸᛷᛶᲈ r42 = r40.ᛶᛲᲁᲀ;
                            r111.ᲁᲈᲁᛶ((((long) Float.floatToRawIntBits(r42.ᛶᛴᛵᲁ)) << c) | (((long) Float.floatToRawIntBits(r42.ᲈᛵᲇᛶ)) & 4294967295L), (((long) Float.floatToRawIntBits(r42.ᲈᛵᲇᛶ())) << c) | (((long) Float.floatToRawIntBits(r42.ᛶᛴᛵᲁ())) & 4294967295L), Float.intBitsToFloat((int) (r42.ᲁᲈᲁᛶ >> c)));
                        }
                    }
                }
                if (Build.VERSION.SDK_INT < 33 && (((r38 instanceof ᲈᛶᛵᛲ) || ((r38 instanceof ᛷᲀᛴᛳ) && !ᛶᛸᛵᛶ.ᛲᲀᛳᛶ(((ᛷᲀᛴᛳ) r38).ᛶᛲᲁᲀ))) && (r6 = r10.ᲀᛵᛵᲁ) != null)) {
                    r6.ᲈᛵᲇᛶ();
                }
            }
            z2 = true;
        }
        r10.ᲁᛵᲀᛵ = r4.ᛴᛱᛲᛵ;
        if (i != 0 || z2) {
            ViewParent parent = r26.getParent();
            ᲈᛲᛵᛷ r43 = r26;
            if (parent != null) {
                parent.onDescendantInvalidated(r43, r43);
            }
            if (ᲈᛲᛵᛷ.ᲁᛱᲇᛳ()) {
                r43.ᛵᛸᛵᛴ(0.0f);
            }
        }
        boolean z5 = this.ᲈᛴᛱᲇ;
        this.ᲈᛴᛱᲇ = r4.ᛵᛷᛶ;
        this.ᛲᲀᛳᛶ = r4.ᛸᛳᛱᛷ;
        boolean z6 = r9.ᛶᛴᛵᲁ == r8.ᛶᛴᛵᲁ && r9.ᲈᛵᲇᛶ == r8.ᲈᛵᲇᛶ && r9.ᲇᛲᛲᛳ == r8.ᲇᛲᛲᛳ && r9.ᛸᛲᛵᲁ == r8.ᛸᛲᛵᲁ && ᛲᛵᛳᛸ.ᛶᛴᛵᲁ(r9.ᲇᛸᛵᛶ, r8.ᲇᛸᛵᛶ);
        if (z && ((!z6 || z5 != this.ᲈᛴᛱᲇ) && (r1 = r5.ᲁᛵᲀᛵ) != null)) {
            r1.ᛵᲇᛴᲇ(r5);
        }
        if (z6) {
            return;
        }
        r5.ᛷᲀᛴᛱ(this);
        if (r5.ᛶᛵ > 0) {
            ᲈᛲᛵᛷ r0 = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r5);
            ᲇᛱᛳᛶ r44 = (ᲇᛱᛳᛶ) r0.ᛲᲁᛷᛶ.ᲇᛸᛵᛶ;
            if (r5.ᛶᛵ > 0) {
                ((ᛵᲈᛴᛳ) r44.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ(r5);
                r5.ᲁᛳᛵᲀ = true;
            }
            r0.ᲁᛵᛵᛶ(null);
        }
    }

    public final void ᛳᛴᛴᛴ(long j, float f, ᲀᛸᲁᛱ r6) {
        ᛶᲈᛴ(r6, false);
        boolean z = ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(this.ᛱᛸᛷᛸ, j);
        ᲀᛷᲈᲁ r0 = this.ᲁᛵᲀᛵ;
        if (!z) {
            ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r0).ᛵᛸᛵᛴ(-4.0f);
            this.ᛱᛸᛷᛸ = j;
            ᛸᛸᛵᲁ r7 = this.ᛴᛸᲁᛷ;
            if (r7 != null) {
                ((ᛱᲀᛲᛱ) r7).ᛸᛲᛵᲁ(j);
            } else {
                ᛴᛶᛴᲀ r3 = this.ᛵᲇᛴᲇ;
                if (r3 != null) {
                    r3.ᛶᛴᛵᛷ();
                }
            }
            r0.ᛷᲀᛴᛱ(this);
            ᛶᛷᛶᲁ.ᛳᛶᲇᛵ(this);
            ᲈᛲᛵᛷ r4 = r0.ᲁᛵᲀᛵ;
            if (r4 != null) {
                r4.ᛵᲇᛴᲇ(r0);
            }
        }
        this.ᲇᛵᲀᛷ = f;
        if (this == ((ᛴᛶᛴᲀ) r0.ᛶᲈᛸ.ᛸᛳᛱᛷ)) {
            ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r0).getRectManager().ᛴᛱᛲᛵ(r0);
        }
        if (this.ᛲᛴᲁᛷ) {
            return;
        }
        ᛸᲀᲇᛲ(ᛵᛵᛴ());
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final boolean ᛳᛵᲀᛶ() {
        return this.ᲁᛵᛵᛶ != null;
    }

    public final long ᛳᛷᲀᛵ(long j) {
        long j2 = this.ᛱᛸᛷᛸ;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L);
        ᛸᛸᛵᲁ r6 = this.ᛴᛸᲁᛷ;
        if (r6 != null) {
            ᛱᲀᛲᛱ r7 = (ᛱᲀᛲᛱ) r6;
            float[] fArr = r7.ᛶᛴᛵᲁ();
            if (fArr == null) {
                return 9187343241974906880L;
            }
            if (!r7.ᛶᛱᛳᛸ) {
                return ᛱᛵᲀᛸ.ᲈᛶᛱᛳ(fArr, jFloatToRawIntBits);
            }
        }
        return jFloatToRawIntBits;
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final long ᛴᛱᛲᛵ(long j) {
        long j2 = ᛶᛶᛴᛶ(j);
        ᲈᛲᛵᛷ r0 = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(this.ᲁᛵᲀᛵ);
        r0.ᲇᲈᛷᲈ();
        return ᛱᛵᲀᛸ.ᲈᛶᛱᛳ(r0.ᲈᛴᛸᲀ, j2);
    }

    public final void ᛴᛲᲈᲇ() {
        this.ᲁᛵᲀᛵ.ᛵᛸᛵᛴ.ᲈᛵᲇᛶ();
    }

    public final void ᛴᛴᛷᛸ(ᲁᛲᛱᛱ r15, long j, ᛷᛶᛱᲁ r18, int i, boolean z) {
        boolean z2;
        boolean z3;
        ᲁᛱᛵᲁ r1 = ᛵᛳᛲᛴ(r15.ᲇᛸᛵᛶ());
        if (!ᲁᲀᲈᛳ(j)) {
            if (i == 1) {
                float f = ᲈᲇᛱᲀ(j, ᛱᛸᛷᲁ());
                if ((Float.floatToRawIntBits(f) & Integer.MAX_VALUE) < 2139095040) {
                    if (r18.ᲁᲈᲁᛶ != ᛸᲁᛴᛵ.ᛵᛷᛶ(r18)) {
                        if (ᲈᲀᛳᛷ.ᛸᛲᛵᲁ(r18.ᛶᛴᛵᲁ(), ᛳᛱᛶᛸ.ᲈᛵᲇᛶ(f, false, false)) <= 0) {
                            return;
                        }
                    }
                    ᲇᛸᛶᲈ(r1, r15, j, r18, i, false, f);
                    return;
                }
                return;
            }
            return;
        }
        if (r1 == null) {
            ᛵᛸᲈᲀ(r15, j, r18, i, z);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < ᛶᛵ() && fIntBitsToFloat2 < ᲇᛱᲈᛵ()) {
            ᲈᛳᲇᛸ(r1, r15, j, r18, i, z);
            return;
        }
        float f2 = i == 1 ? ᲈᲇᛱᲀ(j, ᛱᛸᛷᲁ()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(f2) & Integer.MAX_VALUE) < 2139095040) {
            if (r18.ᲁᲈᲁᛶ != ᛸᲁᛴᛵ.ᛵᛷᛶ(r18)) {
                z2 = z;
                if (ᲈᲀᛳᛷ.ᛸᛲᛵᲁ(r18.ᛶᛴᛵᲁ(), ᛳᛱᛶᛸ.ᲈᛵᲇᛶ(f2, z2, false)) > 0) {
                }
                ᛴᲈᛱᲇ(r1, r15, j, r18, i, z2, f2, z3);
            }
            z2 = z;
            z3 = true;
            ᛴᲈᛱᲇ(r1, r15, j, r18, i, z2, f2, z3);
        }
        z2 = z;
        z3 = false;
        ᛴᲈᛱᲇ(r1, r15, j, r18, i, z2, f2, z3);
    }

    public final ᲁᛱᛵᲁ ᛴᲀᛵᲈ(boolean z) {
        ᲁᛱᛵᲁ r2;
        ᛶᛸᲁᛳ r0 = this.ᲁᛵᲀᛵ.ᛶᲈᛸ;
        if (((ᛴᛶᛴᲀ) r0.ᛸᛳᛱᛷ) == this) {
            return (ᲁᛱᛵᲁ) r0.ᛷᲈᛸᲀ;
        }
        ᛴᛶᛴᲀ r3 = this.ᛵᲇᛴᲇ;
        if (!z) {
            if (r3 != null) {
                return r3.ᛲᲈᛳᲀ();
            }
            return null;
        }
        if (r3 == null || (r2 = r3.ᛲᲈᛳᲀ()) == null) {
            return null;
        }
        return r2.ᛷᲈᛸᲀ;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01d3 A[PHI: r3
  0x01d3: PHI (r3v15 ??) = (r3v1 ??), (r3v1 ??), (r3v17 ??) binds: [B:54:0x019d, B:56:0x01a1, B:70:0x01cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v19, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r2v2, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v15, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r4v25 */
    public final void ᛴᲈᛱᲇ(ᲁᛱᛵᲁ r18, ᲁᛲᛱᛱ r19, long j, ᛷᛶᛱᲁ r22, int i, boolean z, float f, boolean z2) {
        char c;
        int i2;
        ?? r2;
        if (r18 == null) {
            ᛵᛸᲈᲀ(r19, j, r22, i, z);
            return;
        }
        if (!r19.ᛴᛱᛲᛵ(r18)) {
            ᛴᲈᛱᲇ(ᛴᛸᛳᛶ.ᛸᛳᛶᲁ(r18, r19.ᲇᛸᛵᛶ()), r19, j, r22, i, z, f, z2);
            return;
        }
        int i3 = i;
        if (i3 == 3 || i3 == 4) {
            ?? r3 = r18;
            ?? r4 = 0;
            while (r3 != 0) {
                if (r3 instanceof ᲈᲇᛷᛳ) {
                    long j2 = ᛸᛴᛷᛷ.ᲁᲈᲁᛶ;
                    int i4 = (int) (j >> 32);
                    float fIntBitsToFloat = Float.intBitsToFloat(i4);
                    ᲀᛷᲈᲁ r5 = this.ᲁᛵᲀᛵ;
                    ᲀᲈᲈᲁ r8 = r5.ᲇᲀᛴᛸ;
                    long j3 = Long.MIN_VALUE & Long.MIN_VALUE;
                    ᲀᲈᲈᲁ r14 = ᲀᲈᲈᲁ.ᛴᛱᛲᛵ;
                    if (j3 == 0 || r8 == r14) {
                        c = 30;
                        i2 = (int) Long.MIN_VALUE;
                    } else {
                        c = 30;
                        i2 = (int) (Long.MIN_VALUE >> 30);
                    }
                    if (fIntBitsToFloat < (-(i2 & 32767))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i4) >= ᛶᛵ() + (((j3 == 0 || r5.ᲇᲀᛴᛸ == r14) ? (int) (0 >> c) : (int) Long.MIN_VALUE) & 32767)) {
                        break;
                    }
                    int i5 = (int) (j & 4294967295L);
                    if (Float.intBitsToFloat(i5) < (-(((int) (Long.MIN_VALUE >> 15)) & 32767))) {
                        break;
                    }
                    if (Float.intBitsToFloat(i5) >= (((int) (Long.MIN_VALUE >> 45)) & 32767) + ᲇᛱᲈᛵ()) {
                        break;
                    }
                    ᛳᛶᲀ r1 = r22.ᛲᛲᛸᲈ;
                    ᛸᛱᛴᛸ r6 = r22.ᛴᛱᛲᛵ;
                    if (r22.ᲁᲈᲁᛶ == ᛸᲁᛴᛵ.ᛵᛷᛶ(r22)) {
                        int i6 = r22.ᲁᲈᲁᛶ;
                        r22.ᲈᛵᲇᛶ(i6 + 1, r6.ᲈᛵᲇᛶ);
                        r22.ᲁᲈᲁᛶ++;
                        r6.ᛶᛴᛵᲁ(r18);
                        r1.ᛶᛴᛵᲁ(ᛳᛱᛶᛸ.ᲈᛵᲇᛶ(0.0f, z, true));
                        ᛴᲈᛱᲇ(ᛴᛸᛳᛶ.ᛸᛳᛶᲁ(r18, r19.ᲇᛸᛵᛶ()), r19, j, r22, i3, z, f, z2);
                        r22.ᲁᲈᲁᛶ = i6;
                        return;
                    }
                    long j4 = r22.ᛶᛴᛵᲁ();
                    int i7 = r22.ᲁᲈᲁᛶ;
                    if (!ᲈᲀᛳᛷ.ᛸᛳᛶᲁ(j4)) {
                        if (ᲈᲀᛳᛷ.ᛶᛲᲁᲀ(j4) > 0.0f) {
                            int i8 = r22.ᲁᲈᲁᛶ;
                            r22.ᲈᛵᲇᛶ(i8 + 1, r6.ᲈᛵᲇᛶ);
                            r22.ᲁᲈᲁᛶ++;
                            r6.ᛶᛴᛵᲁ(r18);
                            r1.ᛶᛴᛵᲁ(ᛳᛱᛶᛸ.ᲈᛵᲇᛶ(0.0f, z, true));
                            ᛴᲈᛱᲇ(ᛴᛸᛳᛶ.ᛸᛳᛶᲁ(r18, r19.ᲇᛸᛵᛶ()), r19, j, r22, i, z, f, z2);
                            r22.ᲁᲈᲁᛶ = i8;
                            return;
                        }
                        return;
                    }
                    int i9 = ᛸᲁᛴᛵ.ᛵᛷᛶ(r22);
                    r22.ᲁᲈᲁᛶ = i9;
                    r22.ᲈᛵᲇᛶ(i9 + 1, r6.ᲈᛵᲇᛶ);
                    r22.ᲁᲈᲁᛶ++;
                    r6.ᛶᛴᛵᲁ(r18);
                    r1.ᛶᛴᛵᲁ(ᛳᛱᛶᛸ.ᲈᛵᲇᛶ(0.0f, z, true));
                    ᛴᲈᛱᲇ(ᛴᛸᛳᛶ.ᛸᛳᛶᲁ(r18, r19.ᲇᛸᛵᛶ()), r19, j, r22, i, z, f, z2);
                    r22.ᲁᲈᲁᛶ = i9;
                    if (ᲈᲀᛳᛷ.ᛶᛲᲁᲀ(r22.ᛶᛴᛵᲁ()) < 0.0f) {
                        r22.ᲈᛵᲇᛶ(i7 + 1, r22.ᲁᲈᲁᛶ + 1);
                    }
                    r22.ᲁᲈᲁᛶ = i7;
                    return;
                }
                if ((r3.ᲁᲈᲁᛶ & 16) == 0 || !(r3 instanceof ᛵᛶᛴ)) {
                    r2 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r4);
                } else {
                    ᲁᛱᛵᲁ r7 = ((ᛵᛶᛴ) r3).ᛵᲇᛴᲇ;
                    int i10 = 0;
                    r2 = r3;
                    r4 = r4;
                    while (r7 != null) {
                        if ((r7.ᲁᲈᲁᛶ & 16) != 0) {
                            i10++;
                            r4 = r4;
                            if (i10 == 1) {
                                r2 = r7;
                            } else {
                                if (r4 == 0) {
                                    r4 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                }
                                if (r2 != 0) {
                                    r4.ᲈᛵᲇᛶ(r2);
                                    r2 = 0;
                                }
                                r4.ᲈᛵᲇᛶ(r7);
                            }
                        }
                        r7 = r7.ᛷᲈᛸᲀ;
                        r2 = r2;
                        r4 = r4;
                    }
                    if (i10 != 1) {
                        r2 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r4);
                    }
                }
                i3 = i;
                r3 = r2;
                r4 = r4;
            }
        }
        if (z2) {
            ᲇᛸᛶᲈ(r18, r19, j, r22, i, z, f);
        } else {
            ᛷᛴᲀᲈ(r18, r19, j, r22, i, z, f);
        }
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final long ᛵᛱᛲᛴ(ᲇᲁᛴᛷ r1, long j) {
        return ᲈᛴᛱᲇ(r1, j);
    }

    public final ᲁᛱᛵᲁ ᛵᛳᛲᛴ(int i) {
        boolean z = ᛵᛵᲁᲇ.ᛴᛱᛲᛵ(i);
        ᲁᛱᛵᲁ r1 = ᛲᲈᛳᲀ();
        if (!z && (r1 = r1.ᲀᛵᛵᲁ) == null) {
            return null;
        }
        for (ᲁᛱᛵᲁ r2 = ᛴᲀᛵᲈ(z); r2 != null && (r2.ᛸᛳᛱᛷ & i) != 0; r2 = r2.ᛷᲈᛸᲀ) {
            if ((r2.ᲁᲈᲁᛶ & i) != 0) {
                return r2;
            }
            if (r2 == r1) {
                return null;
            }
        }
        return null;
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final ᛸᛳᛸᛷ ᛵᛵᛴ() {
        ᛸᛳᛸᛷ r0 = this.ᲁᛵᛵᛶ;
        if (r0 != null) {
            return r0;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Asking for measurement result of unmeasured layout modifier");
        return null;
    }

    public void ᛵᛸᲈᲀ(ᲁᛲᛱᛱ r1, long j, ᛷᛶᛱᲁ r4, int i, boolean z) {
        ᛴᛶᛴᲀ r0 = this.ᲈᛶᛱᛳ;
        if (r0 != null) {
            r0.ᛴᛴᛷᛸ(r1, r0.ᛳᛷᲀᛵ(j), r4, i, z);
        }
    }

    public final void ᛵᲈᛲᛴ(ᛱᲀᛱᲈ r12, ᛸᛷᲀᲁ r13) {
        ᛴᛶᛴᲀ r7;
        ᛱᲀᛱᲈ r4;
        ᛸᛷᲀᲁ r9;
        ᲁᛱᛵᲁ r1 = ᛵᛳᛲᛴ(4);
        if (r1 == null) {
            ᛸᛱᛲ(r12, r13);
            return;
        }
        ᲀᛷᲈᲁ r2 = this.ᲁᛵᲀᛵ;
        r2.getClass();
        ᛸᛸᛲᛳ sharedDrawScope = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r2).getSharedDrawScope();
        long j = ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(this.ᲁᲈᲁᛶ);
        sharedDrawScope.getClass();
        ᛵᲈᛴᛳ r10 = null;
        while (r1 != null) {
            if (r1 instanceof ᛷᛵᲇᲈ) {
                r7 = this;
                r4 = r12;
                r9 = r13;
                sharedDrawScope.ᲇᛲᛲᛳ(r4, j, r7, (ᛷᛵᲇᲈ) r1, r9);
            } else {
                r7 = this;
                r4 = r12;
                r9 = r13;
                if ((r1.ᲁᲈᲁᛶ & 4) != 0 && (r1 instanceof ᛵᛶᛴ)) {
                    int i = 0;
                    for (ᲁᛱᛵᲁ r11 = ((ᛵᛶᛴ) r1).ᛵᲇᛴᲇ; r11 != null; r11 = r11.ᛷᲈᛸᲀ) {
                        if ((r11.ᲁᲈᲁᛶ & 4) != 0) {
                            i++;
                            if (i == 1) {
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
                    if (i == 1) {
                    }
                }
                r12 = r4;
                this = r7;
                r13 = r9;
            }
            r1 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r10);
            r12 = r4;
            this = r7;
            r13 = r9;
        }
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final long ᛶᛱᲇᛶ() {
        return this.ᛱᛸᛷᛸ;
    }

    public final void ᛶᛴᛵᛷ() {
        ᛸᛸᛵᲁ r0 = this.ᛴᛸᲁᛷ;
        if (r0 != null) {
            ((ᛱᲀᛲᛱ) r0).ᲇᛲᛲᛳ();
            return;
        }
        ᛴᛶᛴᲀ r1 = this.ᛵᲇᛴᲇ;
        if (r1 != null) {
            r1.ᛶᛴᛵᛷ();
        }
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final ᲇᲁᛴᛷ ᛶᛵᛵᛷ() {
        return this;
    }

    public final long ᛶᛶᛴᛶ(long j) {
        if (!ᛲᲈᛳᲀ().ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("LayoutCoordinate operations are only valid when isAttached is true");
        }
        ᛴᛲᲈᲇ();
        while (this != null) {
            ᲀᛷᲈᲁ r0 = this.ᲁᛵᲀᛵ;
            if (this == ((ᛴᛶᛴᲀ) r0.ᛶᲈᛸ.ᛸᛳᛱᛷ) && !r0.ᲁᲈᲁᛶ) {
                long j2 = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r0).getRectManager().ᲈᛵᲇᛶ(r0);
                if (!ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(j2, 9223372034707292159L)) {
                    return ᲁᛱᛶᛷ.ᛳᲈᲁᛲ(j, j2);
                }
            }
            ᛸᛸᛵᲁ r1 = this.ᛴᛸᲁᛷ;
            if (r1 != null) {
                ᛱᲀᛲᛱ r2 = (ᛱᲀᛲᛱ) r1;
                float[] fArr = r2.ᲈᛵᲇᛶ();
                if (!r2.ᛶᛱᛳᛸ) {
                    j = ᛱᛵᲀᛸ.ᲈᛶᛱᛳ(fArr, j);
                }
            }
            j = ᲁᛱᛶᛷ.ᛳᲈᲁᛲ(j, this.ᛱᛸᛷᛸ);
            this = this.ᛵᲇᛴᲇ;
        }
        return j;
    }

    public final void ᛶᲈᛴ(ᲀᛸᲁᛱ r11, boolean z) {
        ᲈᛲᛵᛷ r12;
        ᛵᲈᛴᛳ r6;
        ᛶᛳᛸᛱ r8;
        ᛵᲈᛴᛳ r3;
        Object obj;
        byte b = 0;
        ᲀᛷᲈᲁ r2 = this.ᲁᛵᲀᛵ;
        boolean z2 = (!z && this.ᛶᛱᛳᛸ == r11 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᲈᛷᲈ, r2.ᲁᛵᛵᛶ) && this.ᛳᲈᲁᛲ == r2.ᲇᲀᛴᛸ) ? false : true;
        this.ᲇᲈᛷᲈ = r2.ᲁᛵᛵᛶ;
        this.ᛳᲈᲁᛲ = r2.ᲇᲀᛴᛸ;
        boolean z3 = r2.ᲇᛵᲀᛷ();
        ᛱᲀᲀ r9 = this.ᲁᛳᛵᲀ;
        if (!z3 || r11 == null) {
            this.ᛶᛱᛳᛸ = null;
            ᛸᛸᛵᲁ r13 = this.ᛴᛸᲁᛷ;
            if (r13 != null) {
                ᛱᲀᛲᛱ r14 = (ᛱᲀᛲᛱ) r13;
                if (!ᛲᛸᛸᛲ.ᲁᛱᲇᛳ(r14.ᲈᛵᲇᛶ())) {
                    r2.ᛷᲀᛴᛱ(this);
                }
                r14.ᛸᛳᛱᛷ = null;
                r14.ᲀᛵᛵᲁ = null;
                r14.ᲁᲈᛳᛸ = true;
                r14.ᛴᛱᛲᛵ(false);
                ᛴᛴᛱᛵ r15 = r14.ᛲᛲᛸᲈ;
                if (r15 != null) {
                    r15.ᛶᛴᛵᲁ(r14.ᛴᛱᛲᛵ);
                    ᲈᛲᛵᛷ r16 = r14.ᲁᲈᲁᛶ;
                    ᲇᛱᛳᛶ r4 = r16.ᲈᛲᛵᛶ;
                    while (true) {
                        Reference referencePoll = ((ReferenceQueue) r4.ᲁᲈᲁᛶ).poll();
                        r6 = (ᛵᲈᛴᛳ) r4.ᛲᛲᛸᲈ;
                        if (referencePoll == null) {
                            break;
                        } else {
                            r6.ᲀᛵᛵᲁ(referencePoll);
                        }
                    }
                    r6.ᲈᛵᲇᛶ(new WeakReference(r14, (ReferenceQueue) r4.ᲁᲈᲁᛶ));
                    r16.ᛷᲀᛴᛱ.ᲀᛵᛵᲁ(r14);
                }
                this.ᛴᛸᲁᛷ = null;
                r2.ᛵᛱᛲᛴ = true;
                r9.ᲈᛵᲇᛶ();
                if (ᛲᲈᛳᲀ().ᲁᛵᲀᛵ && r2.ᲀᲈᛳᲁ() && (r12 = r2.ᲁᛵᲀᛵ) != null) {
                    r12.ᛵᲇᛴᲇ(r2);
                }
            }
            this.ᛶᛵ = false;
            return;
        }
        this.ᛶᛱᛳᛸ = r11;
        if (this.ᛴᛸᲁᛷ != null) {
            if (z2) {
                ᛲᲈᛷᛳ(true);
                return;
            }
            return;
        }
        ᲈᛲᛵᛷ r7 = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r2);
        ᛶᛳᛸᛱ r17 = this.ᲇᛱᲈᛵ;
        if (r17 == null) {
            ᛶᛳᛸᛱ r18 = new ᛶᛳᛸᛱ((Object) this, (Object) new ᛱᲀᲀ(this, b), (byte) 3);
            this.ᲇᛱᲈᛵ = r18;
            r8 = r18;
        } else {
            r8 = r17;
        }
        ᲇᛱᛳᛶ r19 = r7.ᲈᛲᛵᛶ;
        while (true) {
            ReferenceQueue referenceQueue = (ReferenceQueue) r19.ᲁᲈᲁᛶ;
            r3 = (ᛵᲈᛴᛳ) r19.ᛲᛲᛸᲈ;
            Reference referencePoll2 = referenceQueue.poll();
            if (referencePoll2 == null) {
                break;
            } else {
                r3.ᲀᛵᛵᲁ(referencePoll2);
            }
        }
        do {
            int i = r3.ᲁᲈᲁᛶ;
            if (i == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) r3.ᛷᲈᛸᲀ(i - 1)).get();
        } while (obj == null);
        ᛸᛸᛵᲁ r110 = (ᛸᛸᛵᲁ) obj;
        if (r110 != null) {
            ᛱᲀᛲᛱ r111 = (ᛱᲀᛲᛱ) r110;
            ᛴᛴᛱᛵ r5 = r111.ᛲᛲᛸᲈ;
            if (r5 == null) {
                throw ᲁᛸᛵᛴ.ᲁᛱᲇᛳ("currently reuse is only supported when we manage the layer lifecycle");
            }
            if (!r111.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("layer should have been released before reuse");
            }
            r111.ᛴᛱᛲᛵ = r5.ᲈᛵᲇᛶ();
            r111.ᲁᲈᛳᛸ = false;
            r111.ᛸᛳᛱᛷ = r8;
            r111.ᲀᛵᛵᲁ = r9;
            r111.ᛸᛴᲈᛳ = false;
            r111.ᲈᛴᛱᲇ = false;
            r111.ᛶᛱᛳᛸ = true;
            ᛱᛵᲀᛸ.ᲁᛵᛵᛶ(r111.ᛶᛲᲁᲀ);
            float[] fArr = r111.ᲁᛱᲇᛳ;
            if (fArr != null) {
                ᛱᛵᲀᛸ.ᲁᛵᛵᛶ(fArr);
            }
            r111.ᲈᛶᛱᛳ = 4539628425446424576L;
            r111.ᲇᲈᛷᲈ = false;
            r111.ᛷᲈᛸᲀ = 9223372034707292159L;
            r111.ᛵᲇᛴᲇ = null;
            r111.ᲁᛵᲀᛵ = 0;
        } else {
            r110 = new ᛱᲀᛲᛱ(r7.getGraphicsContext().ᲈᛵᲇᛶ(), r7.getGraphicsContext(), r7, r8, r9);
        }
        ᛱᲀᛲᛱ r112 = (ᛱᲀᛲᛱ) r110;
        r112.ᲇᛸᛵᛶ(this.ᲁᲈᲁᛶ);
        r112.ᛸᛲᛵᲁ(this.ᛱᛸᛷᛸ);
        this.ᛴᛸᲁᛷ = r110;
        ᛲᲈᛷᛳ(true);
        r2.ᛵᛱᛲᛴ = true;
        r9.ᲈᛵᲇᛶ();
    }

    public final void ᛷᛴᲀᲈ(ᲁᛱᛵᲁ r17, ᲁᛲᛱᛱ r18, long j, ᛷᛶᛱᲁ r21, int i, boolean z, float f) {
        int i2;
        if (r17 == null) {
            ᛵᛸᲈᲀ(r18, j, r21, i, z);
            return;
        }
        if (!r18.ᛴᛱᛲᛵ(r17)) {
            ᛷᛴᲀᲈ(ᛴᛸᛳᛶ.ᛸᛳᛶᲁ(r17, r18.ᲇᛸᛵᛶ()), r18, j, r21, i, z, f);
            return;
        }
        if (!r18.ᛲᛲᛸᲈ(r17)) {
            ᛴᲈᛱᲇ(ᛴᛸᛳᛶ.ᛸᛳᛶᲁ(r17, r18.ᲇᛸᛵᛶ()), r18, j, r21, i, z, f, false);
            return;
        }
        ᛳᛶᲀ r10 = r21.ᛲᛲᛸᲈ;
        ᛸᛱᛴᛸ r11 = r21.ᛴᛱᛲᛵ;
        if (r21.ᲁᲈᲁᛶ != ᛸᲁᛴᛵ.ᛵᛷᛶ(r21)) {
            long j2 = r21.ᛶᛴᛵᲁ();
            int i3 = r21.ᲁᲈᲁᛶ;
            int i4 = ᛸᲁᛴᛵ.ᛵᛷᛶ(r21);
            r21.ᲁᲈᲁᛶ = i4;
            r21.ᲈᛵᲇᛶ(i4 + 1, r11.ᲈᛵᲇᛶ);
            r21.ᲁᲈᲁᛶ++;
            r11.ᛶᛴᛵᲁ(r17);
            r10.ᛶᛴᛵᲁ(ᛳᛱᛶᛸ.ᲈᛵᲇᛶ(f, z, false));
            ᛴᲈᛱᲇ(ᛴᛸᛳᛶ.ᛸᛳᛶᲁ(r17, r18.ᲇᛸᛵᛶ()), r18, j, r21, i, z, f, false);
            r21.ᲁᲈᲁᛶ = i4;
            long j3 = r21.ᛶᛴᛵᲁ();
            if (r21.ᲁᲈᲁᛶ + 1 >= ᛸᲁᛴᛵ.ᛵᛷᛶ(r21) || ᲈᲀᛳᛷ.ᛸᛲᛵᲁ(j2, j3) <= 0) {
                r21.ᲈᛵᲇᛶ(r21.ᲁᲈᲁᛶ + 1, r11.ᲈᛵᲇᛶ);
            } else {
                int i5 = i3 + 1;
                boolean z2 = ᲈᲀᛳᛷ.ᛸᛳᛶᲁ(j3);
                int i6 = r21.ᲁᲈᲁᛶ;
                r21.ᲈᛵᲇᛶ(i5, z2 ? i6 + 2 : i6 + 1);
            }
            r21.ᲁᲈᲁᛶ = i3;
            return;
        }
        int i7 = r21.ᲁᲈᲁᛶ;
        int i8 = i7 + 1;
        r21.ᲈᛵᲇᛶ(i8, r11.ᲈᛵᲇᛶ);
        r21.ᲁᲈᲁᛶ++;
        r11.ᛶᛴᛵᲁ(r17);
        r10.ᛶᛴᛵᲁ(ᛳᛱᛶᛸ.ᲈᛵᲇᛶ(f, z, false));
        ᛴᲈᛱᲇ(ᛴᛸᛳᛶ.ᛸᛳᛶᲁ(r17, r18.ᲇᛸᛵᛶ()), r18, j, r21, i, z, f, false);
        r21.ᲁᲈᲁᛶ = i7;
        if (i8 == ᛸᲁᛴᛵ.ᛵᛷᛶ(r21) || ᲈᲀᛳᛷ.ᛸᛳᛶᲁ(r21.ᛶᛴᛵᲁ())) {
            int i9 = r21.ᲁᲈᲁᛶ;
            int i10 = i9 + 1;
            r11.ᛷᲈᛸᲀ(i10);
            if (i10 < 0 || i10 >= (i2 = r10.ᲈᛵᲇᛶ)) {
                ᲀᛵᛴᛶ.ᛶᲈᛸ("Index must be between 0 and size");
                throw null;
            }
            long[] jArr = r10.ᛶᛴᛵᲁ;
            long j4 = jArr[i10];
            if (i10 != i2 - 1) {
                ᲁᲇᲁᲈ.ᲁᛳᛵᲀ(jArr, jArr, i10, i9 + 2, i2);
            }
            r10.ᲈᛵᲇᛶ--;
        }
    }

    public final long ᛷᛵᲈᛱ(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - ᛶᛵ();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - ᲇᛱᲈᛵ();
        return (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L);
    }

    public void ᛸᛱᛲ(ᛱᲀᛱᲈ r9, ᛸᛷᲀᲁ r10) {
        ᲀᛷᲈᲁ r0 = this.ᲁᛵᲀᛵ;
        ᲈᛲᛵᛷ r1 = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(r0);
        ᛵᲈᛴᛳ r2 = r0.ᛸᛴᲈᛳ();
        Object[] objArr = r2.ᛴᛱᛲᛵ;
        int i = r2.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ᲀᛷᲈᲁ r4 = (ᲀᛷᲈᲁ) objArr[i2];
            if (r4.ᲀᲈᛳᲁ()) {
                r4.ᛸᛳᛱᛷ(r9, r10);
            }
        }
        if (r1.getShowLayoutBounds()) {
            ᛲᛸᛱᲇ r5 = ᛲᲁᲇᛲ.ᛷᲀᛸᛶ;
            long j = this.ᲁᲈᲁᛶ;
            r9.ᲈᛵᲇᛶ(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, r5);
        }
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final ᲇᲁᛴᛷ ᛸᛳᛱᛷ() {
        boolean z = ᛲᲈᛳᲀ().ᲁᛵᲀᛵ;
        ᲀᛷᲈᲁ r1 = this.ᲁᛵᲀᛵ;
        if (!z) {
            StringBuilder sb = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (ᲀᛷᲈᲁ r2 = r1; r2 != null; r2 = r2.ᛸᛳᛶᲁ()) {
                sb.append("\n|");
                sb.append(r2);
                sb.append(" isAttached=");
                sb.append(r2.ᲇᛵᲀᛷ());
                sb.append(" modifier=");
                sb.append(r2.ᛶᛲᲈᲈ);
                sb.append(" tail=");
                sb.append(ᛲᲈᛳᲀ());
            }
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ(sb.toString());
        }
        ᛴᛲᲈᲇ();
        return ((ᛴᛶᛴᲀ) r1.ᛶᲈᛸ.ᛸᛳᛱᛷ).ᛵᲇᛴᲇ;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲀᛵᛵᲁ() {
        return this.ᲁᛵᲀᛵ.ᲁᛵᛵᛶ.ᲀᛵᛵᲁ();
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final long ᲀᲈᛳᲁ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final ᲀᛸᛱᲇ ᲁᛲᲈᛶ() {
        if (ᛲᲈᛳᲀ().ᲁᛵᲀᛵ) {
            ᲇᲁᛴᛷ r0 = ᛳᛱᛶᛸ.ᛶᛲᲁᲀ(this);
            ᛱᲈᛲᲀ r1 = this.ᲀᲈᛳᲁ;
            if (r1 == null) {
                r1 = new ᛱᲈᛲᲀ();
                this.ᲀᲈᛳᲁ = r1;
            }
            long j = ᛷᛵᲈᛱ(ᛱᛸᛷᲁ());
            int i = (int) (j >> 32);
            r1.ᛶᛴᛵᲁ = -Float.intBitsToFloat(i);
            int i2 = (int) (j & 4294967295L);
            r1.ᲈᛵᲇᛶ = -Float.intBitsToFloat(i2);
            r1.ᲇᛲᛲᛳ = Float.intBitsToFloat(i) + ᛶᛵ();
            r1.ᛸᛲᛵᲁ = Float.intBitsToFloat(i2) + ᲇᛱᲈᛵ();
            while (this != r0) {
                this.ᲁᛵᛷᛳ(r1, false, true);
                if (!r1.ᲈᛵᲇᛶ()) {
                    this = this.ᛵᲇᛴᲇ;
                }
            }
            return new ᲀᛸᛱᲇ(r1.ᛶᛴᛵᲁ, r1.ᲈᛵᲇᛶ, r1.ᲇᛲᛲᛳ, r1.ᛸᛲᛵᲁ);
        }
        return ᲀᛸᛱᲇ.ᲇᛸᛵᛶ;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    public final void ᲁᛵᛷᛳ(ᛱᲈᛲᲀ r13, boolean z, boolean z2) {
        long jFloatToRawIntBits;
        ᛸᛸᛵᲁ r0 = this.ᛴᛸᲁᛷ;
        if (r0 != null) {
            if (this.ᲈᛴᛱᲇ) {
                if (z2) {
                    long j = ᛱᛸᛷᲁ();
                    float f = r13.ᛶᛴᛵᲁ;
                    float f2 = r13.ᲈᛵᲇᛶ;
                    if (r13.ᲇᛲᛲᛳ >= 0.0f) {
                        long j2 = this.ᲁᲈᲁᛶ;
                        if (f > ((int) (j2 >> 32)) || r13.ᛸᛲᛵᲁ < 0.0f || f2 > ((int) (j2 & 4294967295L))) {
                            jFloatToRawIntBits = 0;
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                            float f3 = (fIntBitsToFloat - (r13.ᲇᛲᛲᛳ - r13.ᛶᛴᛵᲁ)) / 2.0f;
                            if (f3 > 0.0f) {
                                f -= f3;
                            } else {
                                float f4 = (-fIntBitsToFloat) / 2.0f;
                                if (f < f4) {
                                    f = f4;
                                }
                            }
                            float f5 = (fIntBitsToFloat2 - (r13.ᛸᛲᛵᲁ - r13.ᲈᛵᲇᛶ)) / 2.0f;
                            if (f5 > 0.0f) {
                                f2 -= f5;
                            } else {
                                float f6 = (-fIntBitsToFloat2) / 2.0f;
                                if (f2 < f6) {
                                    f2 = f6;
                                }
                            }
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                        }
                    } else {
                        jFloatToRawIntBits = 0;
                    }
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                    long j3 = this.ᲁᲈᲁᛶ;
                    float f7 = (int) (j3 >> 32);
                    int i = (int) (j >> 32);
                    float f8 = (int) (j3 & 4294967295L);
                    int i2 = (int) (j & 4294967295L);
                    r13.ᛶᛴᛵᲁ(fIntBitsToFloat3, fIntBitsToFloat4, Math.min(Float.intBitsToFloat(i) + f7, Math.max(f7, Float.intBitsToFloat(i) + fIntBitsToFloat3)), Math.min(Float.intBitsToFloat(i2) + f8, Math.max(f8, Float.intBitsToFloat(i2) + fIntBitsToFloat4)));
                } else if (z) {
                    long j4 = this.ᲁᲈᲁᛶ;
                    r13.ᛶᛴᛵᲁ(0.0f, 0.0f, (int) (j4 >> 32), (int) (j4 & 4294967295L));
                }
                if (r13.ᲈᛵᲇᛶ()) {
                    return;
                }
            }
            ᛱᲀᛲᛱ r1 = (ᛱᲀᛲᛱ) r0;
            float[] fArr = r1.ᲈᛵᲇᛶ();
            if (!r1.ᛶᛱᛳᛸ) {
                if (fArr == null) {
                    r13.ᛶᛴᛵᲁ = 0.0f;
                    r13.ᲈᛵᲇᛶ = 0.0f;
                    r13.ᲇᛲᛲᛳ = 0.0f;
                    r13.ᛸᛲᛵᲁ = 0.0f;
                } else {
                    ᛱᛵᲀᛸ.ᛵᲇᛴᲇ(fArr, r13);
                }
            }
        }
        long j5 = this.ᛱᛸᛷᛸ;
        float f9 = (int) (j5 >> 32);
        r13.ᛶᛴᛵᲁ += f9;
        r13.ᲇᛲᛲᛳ += f9;
        float f10 = (int) (j5 & 4294967295L);
        r13.ᲈᛵᲇᛶ += f10;
        r13.ᛸᛲᛵᲁ += f10;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0178  */
    public final boolean ᲁᲀᲈᛳ(long j) {
        boolean z;
        boolean z2;
        boolean z3;
        if (((((j & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        ᛸᛸᛵᲁ r1 = this.ᛴᛸᲁᛷ;
        if (r1 == null || !this.ᲈᛴᛱᲇ) {
            return true;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        ᛸᛷᲀᲁ r2 = ((ᛱᲀᛲᛱ) r1).ᛴᛱᛲᛵ;
        if (r2.ᲈᛴᛱᲇ) {
            ᛱᲈᛳᛲ r3 = r2.ᛸᛲᛵᲁ();
            if (r3 instanceof ᛱᛷᲀᛴ) {
                ᲀᛸᛱᲇ r0 = ((ᛱᛷᲀᛴ) r3).ᛶᛲᲁᲀ;
                if (r0.ᛶᛴᛵᲁ > fIntBitsToFloat || fIntBitsToFloat >= r0.ᲇᛲᛲᛳ || r0.ᲈᛵᲇᛶ > fIntBitsToFloat2 || fIntBitsToFloat2 >= r0.ᛸᛲᛵᲁ) {
                    z = false;
                    z2 = true;
                }
                z = false;
                z2 = true;
            } else if (r3 instanceof ᛷᲀᛴᛳ) {
                ᛸᛷᛶᲈ r4 = ((ᛷᲀᛴᛳ) r3).ᛶᛲᲁᲀ;
                float f = r4.ᛶᛴᛵᲁ;
                long j2 = r4.ᛴᛱᛲᛵ;
                long j3 = r4.ᲁᲈᲁᛶ;
                long j4 = r4.ᛲᛲᛸᲈ;
                float f2 = r4.ᛸᛲᛵᲁ;
                float f3 = r4.ᲈᛵᲇᛶ;
                z = false;
                float f4 = r4.ᲇᛲᛲᛳ;
                z2 = true;
                long j5 = r4.ᲇᛸᛵᛶ;
                if (fIntBitsToFloat >= f && fIntBitsToFloat < f4 && fIntBitsToFloat2 >= f3 && fIntBitsToFloat2 < f2) {
                    int i = (int) (j5 >> 32);
                    int i2 = (int) (j2 >> 32);
                    if (Float.intBitsToFloat(i2) + Float.intBitsToFloat(i) <= r4.ᲈᛵᲇᛶ()) {
                        int i3 = (int) (j3 >> 32);
                        int i4 = (int) (j4 >> 32);
                        if (Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3) <= r4.ᲈᛵᲇᛶ()) {
                            int i5 = (int) (j5 & 4294967295L);
                            int i6 = (int) (j3 & 4294967295L);
                            if (Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5) <= r4.ᛶᛴᛵᲁ()) {
                                int i7 = (int) (j2 & 4294967295L);
                                int i8 = (int) (j4 & 4294967295L);
                                if (Float.intBitsToFloat(i8) + Float.intBitsToFloat(i7) <= r4.ᛶᛴᛵᲁ()) {
                                    float fIntBitsToFloat3 = Float.intBitsToFloat(i) + f;
                                    float fIntBitsToFloat4 = Float.intBitsToFloat(i5) + f3;
                                    float fIntBitsToFloat5 = f4 - Float.intBitsToFloat(i2);
                                    float fIntBitsToFloat6 = Float.intBitsToFloat(i7) + f3;
                                    float fIntBitsToFloat7 = f4 - Float.intBitsToFloat(i4);
                                    float fIntBitsToFloat8 = f2 - Float.intBitsToFloat(i8);
                                    float fIntBitsToFloat9 = f2 - Float.intBitsToFloat(i6);
                                    float fIntBitsToFloat10 = Float.intBitsToFloat(i3) + f;
                                    if (fIntBitsToFloat < fIntBitsToFloat3 && fIntBitsToFloat2 < fIntBitsToFloat4) {
                                        z3 = ᛵᛳᲁᲈ.ᛲᛴᲁᛷ(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, r4.ᲇᛸᛵᛶ);
                                    } else if (fIntBitsToFloat < fIntBitsToFloat10 && fIntBitsToFloat2 > fIntBitsToFloat9) {
                                        z3 = ᛵᛳᲁᲈ.ᛲᛴᲁᛷ(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat10, fIntBitsToFloat9, r4.ᲁᲈᲁᛶ);
                                    } else if (fIntBitsToFloat <= fIntBitsToFloat5 || fIntBitsToFloat2 >= fIntBitsToFloat6) {
                                        z3 = (fIntBitsToFloat <= fIntBitsToFloat7 || fIntBitsToFloat2 <= fIntBitsToFloat8) ? z2 : ᛵᛳᲁᲈ.ᛲᛴᲁᛷ(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat7, fIntBitsToFloat8, r4.ᛲᛲᛸᲈ);
                                    } else {
                                        z3 = ᛵᛳᲁᲈ.ᛲᛴᲁᛷ(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat5, fIntBitsToFloat6, r4.ᛴᛱᛲᛵ);
                                    }
                                } else {
                                    ᲀᛱᛳᛷ r5 = ᛷᛲᛳᛷ.ᛶᛴᛵᲁ();
                                    ᲀᛱᛳᛷ.ᲈᛵᲇᛶ(r5, r4);
                                    z3 = ᛵᛳᲁᲈ.ᲁᛱᲇᛳ(r5, fIntBitsToFloat, fIntBitsToFloat2);
                                }
                            } else {
                                ᲀᛱᛳᛷ r6 = ᛷᛲᛳᛷ.ᛶᛴᛵᲁ();
                                ᲀᛱᛳᛷ.ᲈᛵᲇᛶ(r6, r4);
                                z3 = ᛵᛳᲁᲈ.ᲁᛱᲇᛳ(r6, fIntBitsToFloat, fIntBitsToFloat2);
                            }
                        } else {
                            ᲀᛱᛳᛷ r7 = ᛷᛲᛳᛷ.ᛶᛴᛵᲁ();
                            ᲀᛱᛳᛷ.ᲈᛵᲇᛶ(r7, r4);
                            z3 = ᛵᛳᲁᲈ.ᲁᛱᲇᛳ(r7, fIntBitsToFloat, fIntBitsToFloat2);
                        }
                    } else {
                        ᲀᛱᛳᛷ r8 = ᛷᛲᛳᛷ.ᛶᛴᛵᲁ();
                        ᲀᛱᛳᛷ.ᲈᛵᲇᛶ(r8, r4);
                        z3 = ᛵᛳᲁᲈ.ᲁᛱᲇᛳ(r8, fIntBitsToFloat, fIntBitsToFloat2);
                    }
                }
            } else {
                z = false;
                z2 = true;
                if (!(r3 instanceof ᲈᛶᛵᛲ)) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return false;
                }
                z3 = ᛵᛳᲁᲈ.ᲁᛱᲇᛳ(((ᲈᛶᛵᛲ) r3).ᛶᛲᲁᲀ, fIntBitsToFloat, fIntBitsToFloat2);
            }
            z3 = z;
        } else {
            z = false;
            z2 = true;
        }
        return z3 ? z2 : z;
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final long ᲇᛲᛲᛳ(long j) {
        if (!ᛲᲈᛳᲀ().ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(this.ᲁᛵᲀᛵ).ᛸᛳᛶᲁ(ᛶᛶᛴᛶ(j));
    }

    public final void ᲇᛷᛸᛴ() {
        this.ᛸᛴᲈᛳ = true;
        this.ᲁᛳᛵᲀ.ᲈᛵᲇᛶ();
        ᲈᲇᛳᛴ();
        if (ᛷᲀᲈᛶ.ᛶᛴᛵᲁ(this.ᛱᛸᛷᛸ, 0L)) {
            return;
        }
        this.ᲁᛵᲀᛵ.ᛷᲀᛴᛱ(this);
    }

    public final void ᲇᛸᛶᲈ(ᲁᛱᛵᲁ r12, ᲁᛲᛱᛱ r13, long j, ᛷᛶᛱᲁ r16, int i, boolean z, float f) {
        if (r12 == null) {
            ᛵᛸᲈᲀ(r13, j, r16, i, z);
            return;
        }
        if (!r13.ᛴᛱᛲᛵ(r12)) {
            ᲇᛸᛶᲈ(ᛴᛸᛳᛶ.ᛸᛳᛶᲁ(r12, r13.ᲇᛸᛵᛶ()), r13, j, r16, i, z, f);
            return;
        }
        int i2 = r16.ᲁᲈᲁᛶ;
        ᛸᛱᛴᛸ r0 = r16.ᛴᛱᛲᛵ;
        r16.ᲈᛵᲇᛶ(i2 + 1, r0.ᲈᛵᲇᛶ);
        r16.ᲁᲈᲁᛶ++;
        r0.ᛶᛴᛵᲁ(r12);
        r16.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(ᛳᛱᛶᛸ.ᲈᛵᲇᛶ(f, z, false));
        ᛴᲈᛱᲇ(ᛴᛸᛳᛶ.ᛸᛳᛶᲁ(r12, r13.ᲇᛸᛵᛶ()), r13, j, r16, i, z, f, true);
        r16.ᲁᲈᲁᛶ = i2;
    }

    public final long ᲇᲀᛵᛴ(ᛴᛶᛴᲀ r3, long j) {
        if (r3 == this) {
            return j;
        }
        ᛴᛶᛴᲀ r0 = this.ᛵᲇᛴᲇ;
        return (r0 == null || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3, r0)) ? ᛳᛷᲀᛵ(j) : ᛳᛷᲀᛵ(r0.ᲇᲀᛵᛴ(r3, j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void ᲇᲇᛸᲁ() {
        boolean z = ᛵᛵᲁᲇ.ᛴᛱᛲᛵ(4194304);
        ᲁᛱᛵᲁ r2 = ᛲᲈᛳᲀ();
        if (z || (r2 = r2.ᲀᛵᛵᲁ) != null) {
            for (ᲁᛱᛵᲁ r1 = ᛴᲀᛵᲈ(z); r1 != null && (r1.ᛸᛳᛱᛷ & 4194304) != 0; r1 = r1.ᛷᲈᛸᲀ) {
                if ((r1.ᲁᲈᲁᛶ & 4194304) != 0) {
                    ?? r4 = r1;
                    ?? r5 = 0;
                    while (r4 != 0) {
                        if (r4 instanceof ᛶᛴᛷᛳ) {
                            ((ᛶᛴᛷᛳ) r4).ᲈᛴᛱᲇ(this);
                        } else if ((r4.ᲁᲈᲁᛶ & 4194304) != 0 && (r4 instanceof ᛵᛶᛴ)) {
                            ᲁᛱᛵᲁ r6 = ((ᛵᛶᛴ) r4).ᛵᲇᛴᲇ;
                            int i = 0;
                            r4 = r4;
                            r5 = r5;
                            while (r6 != null) {
                                if ((r6.ᲁᲈᲁᛶ & 4194304) != 0) {
                                    i++;
                                    r5 = r5;
                                    if (i == 1) {
                                        r4 = r6;
                                    } else {
                                        if (r5 == 0) {
                                            r5 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                        }
                                        if (r4 != 0) {
                                            r5.ᲈᛵᲇᛶ(r4);
                                            r4 = 0;
                                        }
                                        r5.ᲈᛵᲇᛶ(r6);
                                    }
                                }
                                r6 = r6.ᛷᲈᛸᲀ;
                                r4 = r4;
                                r5 = r5;
                            }
                            if (i != 1) {
                            }
                        }
                        r4 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r5);
                    }
                }
                if (r1 == r2) {
                    return;
                }
            }
        }
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final ᲀᛸᛱᲇ ᲇᲈᛷᲈ(ᲇᲁᛴᛷ r8, boolean z) {
        ᛴᛶᛴᲀ r0;
        if (!ᛲᲈᛳᲀ().ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!r8.ᛱᛸᛷᛸ()) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("LayoutCoordinates " + r8 + " is not attached!");
        }
        ᛲᲁᛱᛳ r1 = r8 instanceof ᛲᲁᛱᛳ ? (ᛲᲁᛱᛳ) r8 : null;
        if (r1 == null || (r0 = r1.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) == null) {
            r0 = (ᛴᛶᛴᲀ) r8;
        }
        r0.ᛴᛲᲈᲇ();
        ᛴᛶᛴᲀ r2 = ᛲᛵᛱᛲ(r0);
        ᛱᲈᛲᲀ r3 = this.ᲀᲈᛳᲁ;
        if (r3 == null) {
            r3 = new ᛱᲈᛲᲀ();
            this.ᲀᲈᛳᲁ = r3;
        }
        r3.ᛶᛴᛵᲁ = 0.0f;
        r3.ᲈᛵᲇᛶ = 0.0f;
        r3.ᲇᛲᛲᛳ = (int) (r8.ᲀᲈᛳᲁ() >> 32);
        r3.ᛸᛲᛵᲁ = (int) (r8.ᲀᲈᛳᲁ() & 4294967295L);
        while (r0 != r2) {
            r0.ᲁᛵᛷᛳ(r3, z, false);
            if (r3.ᲈᛵᲇᛶ()) {
                return ᲀᛸᛱᲇ.ᲇᛸᛵᛶ;
            }
            r0 = r0.ᛵᲇᛴᲇ;
        }
        ᛲᛶᲀᲀ(r2, r3, z);
        return new ᲀᛸᛱᲇ(r3.ᛶᛴᛵᲁ, r3.ᲈᛵᲇᛶ, r3.ᲇᛲᛲᛳ, r3.ᛸᛲᛵᲁ);
    }

    public abstract void ᲈᛲᛵᛶ();

    public final void ᲈᛳᛴᲁ() {
        boolean z = ᛵᛵᲁᲇ.ᛴᛱᛲᛵ(1048576);
        ᲁᛱᛵᲁ r2 = ᛴᲀᛵᲈ(z);
        if (r2 == null || (r2.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ & 1048576) == 0) {
            return;
        }
        ᲁᛱᛵᲁ r3 = ᛲᲈᛳᲀ();
        if (z || (r3 = r3.ᲀᛵᛵᲁ) != null) {
            for (ᲁᛱᛵᲁ r9 = ᛴᲀᛵᲈ(z); r9 != null && (r9.ᛸᛳᛱᛷ & 1048576) != 0; r9 = r9.ᛷᲈᛸᲀ) {
                if ((r9.ᲁᲈᲁᛶ & 1048576) != 0) {
                    ᲁᛱᛵᲁ r4 = r9;
                    ᛵᲈᛴᛳ r5 = null;
                    while (r4 != null) {
                        if ((r4.ᲁᲈᲁᛶ & 1048576) != 0 && (r4 instanceof ᛵᛶᛴ)) {
                            int i = 0;
                            for (ᲁᛱᛵᲁ r6 = ((ᛵᛶᛴ) r4).ᛵᲇᛴᲇ; r6 != null; r6 = r6.ᛷᲈᛸᲀ) {
                                if ((r6.ᲁᲈᲁᛶ & 1048576) != 0) {
                                    i++;
                                    if (i == 1) {
                                        r4 = r6;
                                    } else {
                                        if (r5 == null) {
                                            r5 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                        }
                                        if (r4 != null) {
                                            r5.ᲈᛵᲇᛶ(r4);
                                            r4 = null;
                                        }
                                        r5.ᲈᛵᲇᛶ(r6);
                                    }
                                }
                            }
                            if (i != 1) {
                            }
                        }
                        r4 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r5);
                    }
                }
                if (r9 == r3) {
                    return;
                }
            }
        }
    }

    public final void ᲈᛳᲇᛸ(ᲁᛱᛵᲁ r8, ᲁᛲᛱᛱ r9, long j, ᛷᛶᛱᲁ r12, int i, boolean z) {
        if (r8 == null) {
            ᛵᛸᲈᲀ(r9, j, r12, i, z);
            return;
        }
        if (!r9.ᛴᛱᛲᛵ(r8)) {
            ᲈᛳᲇᛸ(ᛴᛸᛳᛶ.ᛸᛳᛶᲁ(r8, r9.ᲇᛸᛵᛶ()), r9, j, r12, i, z);
            return;
        }
        int i2 = r12.ᲁᲈᲁᛶ;
        ᛸᛱᛴᛸ r1 = r12.ᛴᛱᛲᛵ;
        r12.ᲈᛵᲇᛶ(i2 + 1, r1.ᲈᛵᲇᛶ);
        r12.ᲁᲈᲁᛶ++;
        r1.ᛶᛴᛵᲁ(r8);
        r12.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(ᛳᛱᛶᛸ.ᲈᛵᲇᛶ(-1.0f, z, false));
        ᲈᛳᲇᛸ(ᛴᛸᛳᛶ.ᛸᛳᛶᲁ(r8, r9.ᲇᛸᛵᛶ()), r9, j, r12, i, z);
        r12.ᲁᲈᲁᛶ = i2;
    }

    @Override // yyds.ᲇᲁᛴᛷ
    public final long ᲈᛴᛱᲇ(ᲇᲁᛴᛷ r4, long j) {
        ᛴᛶᛴᲀ r0;
        boolean z = r4 instanceof ᛲᲁᛱᛳ;
        if (z) {
            ᛲᲁᛱᛳ r5 = (ᛲᲁᛱᛳ) r4;
            r5.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ.ᛴᛲᲈᲇ();
            return r5.ᲈᛴᛱᲇ(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        ᛲᲁᛱᛳ r1 = z ? (ᛲᲁᛱᛳ) r4 : null;
        if (r1 == null || (r0 = r1.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) == null) {
            r0 = (ᛴᛶᛴᲀ) r4;
        }
        r0.ᛴᛲᲈᲇ();
        ᛴᛶᛴᲀ r6 = ᛲᛵᛱᛲ(r0);
        while (r0 != r6) {
            ᛸᛸᛵᲁ r2 = r0.ᛴᛸᲁᛷ;
            if (r2 != null) {
                ᛱᲀᛲᛱ r3 = (ᛱᲀᛲᛱ) r2;
                float[] fArr = r3.ᲈᛵᲇᛶ();
                if (!r3.ᛶᛱᛳᛸ) {
                    j = ᛱᛵᲀᛸ.ᲈᛶᛱᛳ(fArr, j);
                }
            }
            j = ᲁᛱᛶᛷ.ᛳᲈᲁᛲ(j, r0.ᛱᛸᛷᛸ);
            r0 = r0.ᛵᲇᛴᲇ;
        }
        return ᲇᲀᛵᛴ(r6, j);
    }

    @Override // yyds.ᛶᛷᛶᲁ
    public final ᛶᛷᛶᲁ ᲈᛵᛷᛶ() {
        return this.ᛵᲇᛴᲇ;
    }

    @Override // yyds.ᛵᲇᛳᲀ
    public final float ᲈᛵᲇᛶ() {
        return this.ᲁᛵᲀᛵ.ᲁᛵᛵᛶ.ᲈᛵᲇᛶ();
    }

    @Override // yyds.ᛱᛱᲇᛸ
    public final boolean ᲈᛶᛱᛳ() {
        return (this.ᛴᛸᲁᛷ == null || this.ᛸᛴᲈᛳ || !this.ᲁᛵᲀᛵ.ᲇᛵᲀᛷ()) ? false : true;
    }

    public abstract ᲁᛶᛵᲀ ᲈᛷᛵᛱ();

    public final void ᲈᛸᲇᛴ(ᛱᲀᛱᲈ r22, ᛸᛷᲀᲁ r23) {
        Canvas canvas;
        Object obj;
        RenderNode renderNode;
        ᛵᛸᛷᲈ r8;
        boolean z;
        ᛸᛸᛵᲁ r2 = this.ᛴᛸᲁᛷ;
        if (r2 == null) {
            long j = this.ᛱᛸᛷᛸ;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            r22.ᛴᛱᛲᛵ(f, f2);
            ᛵᲈᛲᛴ(r22, r23);
            r22.ᛴᛱᛲᛵ(-f, -f2);
            return;
        }
        ᛱᲀᛲᛱ r3 = (ᛱᲀᛲᛱ) r2;
        ᛸᲀᲈᛷ r0 = r3.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ;
        r3.ᛲᛲᛸᲈ();
        r3.ᲇᲈᛷᲈ = r3.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.ᛶᛲᲁᲀ > 0.0f;
        r0.ᛶᲈᛸ(r22);
        r0.ᛲᛲᛸᲈ = r23;
        ᛸᛷᲀᲁ r1 = r3.ᛴᛱᛲᛵ;
        ᛱᲀᛱᲈ r10 = r0.ᛵᛷᛶ();
        ᛸᛷᲀᲁ r4 = (ᛸᛷᲀᲁ) r0.ᛲᛲᛸᲈ;
        ᛲᛱᛶᛶ r5 = r1.ᛶᛴᛵᲁ;
        ᛲᛱᛶᛶ r6 = r1.ᛶᛴᛵᲁ;
        if (r1.ᲁᛵᲀᛵ) {
            return;
        }
        r1.ᛶᛴᛵᲁ();
        RenderNode renderNode2 = r5.ᲇᛲᛲᛳ;
        if (!renderNode2.hasDisplayList()) {
            try {
                r1.ᲇᛸᛵᛶ();
            } catch (Throwable unused) {
            }
        }
        boolean z2 = r6.ᛶᛲᲁᲀ > 0.0f;
        if (z2) {
            r10.ᛷᲈᛸᲀ();
        }
        Canvas canvas2 = ᛷᲈᲈᛳ.ᛶᛴᛵᲁ;
        ᛵᛸᛷᲈ r12 = (ᛵᛸᛷᲈ) r10;
        Canvas canvas3 = r12.ᛶᛴᛵᲁ;
        boolean zIsHardwareAccelerated = canvas3.isHardwareAccelerated();
        if (zIsHardwareAccelerated) {
            canvas = canvas3;
            obj = null;
        } else {
            long j2 = r1.ᲈᛶᛱᛳ;
            float f3 = (int) (j2 >> 32);
            float f4 = (int) (j2 & 4294967295L);
            long j3 = r1.ᛵᲇᛴᲇ;
            float f5 = f3 + ((int) (j3 >> 32));
            float f6 = f4 + ((int) (j3 & 4294967295L));
            float f7 = r6.ᲁᲈᲁᛶ;
            byte b = r5.ᛸᛳᛱᛷ;
            if (f7 < 1.0f || b != 3 || r5.ᲈᛶᛱᛳ == 1) {
                ᛲᛸᛱᲇ r7 = r1.ᲇᲈᛱᛵ;
                if (r7 == null) {
                    r7 = ᛸᛴᛷᛷ.ᛶᛴᛵᲁ();
                    r1.ᲇᲈᛱᛵ = r7;
                }
                Paint paint = (Paint) r7.ᲇᛲᛲᛳ;
                paint.setAlpha((int) Math.rint(f7 * 255.0f));
                r7.ᲇᛸᛵᛶ(b);
                obj = null;
                paint.setColorFilter(null);
                canvas3.saveLayer(f3, f4, f5, f6, paint);
            } else {
                canvas3.save();
                obj = null;
            }
            canvas = canvas3;
            canvas.translate(f3, f4);
            Matrix matrix = r5.ᛴᛱᛲᛵ;
            if (matrix == null) {
                matrix = new Matrix();
                r5.ᛴᛱᛲᛵ = matrix;
            }
            renderNode2.getMatrix(matrix);
            canvas.concat(matrix);
        }
        boolean z3 = !zIsHardwareAccelerated && r1.ᲈᛴᛱᲇ;
        if (z3) {
            r10.ᛸᛳᛱᛷ();
            ᛱᲈᛳᛲ r9 = r1.ᛸᛲᛵᲁ();
            if (r9 instanceof ᛱᛷᲀᛴ) {
                ᲀᛸᛱᲇ r11 = ((ᛱᛷᲀᛴ) r9).ᛶᛲᲁᲀ;
                renderNode = renderNode2;
                r8 = r12;
                r10.ᲇᛸᛵᛶ(r11.ᛶᛴᛵᲁ, r11.ᲈᛵᲇᛶ, r11.ᲇᛲᛲᛳ, r11.ᛸᛲᛵᲁ, 1);
            } else {
                renderNode = renderNode2;
                r8 = r12;
                if (r9 instanceof ᛷᲀᛴᛳ) {
                    ᲀᛱᛳᛷ r13 = r1.ᛶᛲᲁᲀ;
                    if (r13 != null) {
                        r13.ᛶᛴᛵᲁ.rewind();
                    } else {
                        r13 = ᛷᛲᛳᛷ.ᛶᛴᛵᲁ();
                        r1.ᛶᛲᲁᲀ = r13;
                    }
                    ᲀᛱᛳᛷ.ᲈᛵᲇᛶ(r13, ((ᛷᲀᛴᛳ) r9).ᛶᛲᲁᲀ);
                    r10.ᛶᛴᛵᲁ(r13);
                } else {
                    if (!(r9 instanceof ᲈᛶᛵᛲ)) {
                        ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                        return;
                    }
                    r10.ᛶᛴᛵᲁ(((ᲈᛶᛵᛲ) r9).ᛶᛲᲁᲀ);
                }
            }
        } else {
            renderNode = renderNode2;
            r8 = r12;
        }
        if (r4 != null) {
            ᛱᛷᛷᛲ r14 = r4.ᛸᛳᛶᲁ;
            if (!r14.ᛶᛴᛵᲁ) {
                ᲀᲀᲀᛴ.ᛶᛴᛵᲁ("Only add dependencies during a tracking");
            }
            ᛷᛲᛱᲇ r15 = (ᛷᛲᛱᲇ) r14.ᛸᛲᛵᲁ;
            if (r15 != null) {
                r15.ᛶᛴᛵᲁ(r1);
            } else if (((ᛸᛷᲀᲁ) r14.ᲈᛵᲇᛶ) != null) {
                int i = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
                ᛷᛲᛱᲇ r16 = new ᛷᛲᛱᲇ();
                r16.ᛶᛴᛵᲁ((ᛸᛷᲀᲁ) r14.ᲈᛵᲇᛶ);
                r16.ᛶᛴᛵᲁ(r1);
                r14.ᛸᛲᛵᲁ = r16;
                r14.ᲈᛵᲇᛶ = obj;
            } else {
                r14.ᲈᛵᲇᛶ = r1;
            }
            ᛷᛲᛱᲇ r17 = (ᛷᛲᛱᲇ) r14.ᲇᛸᛵᛶ;
            if (r17 != null) {
                z = !r17.ᛷᲈᛸᲀ(r1);
            } else if (((ᛸᛷᲀᲁ) r14.ᲇᛲᛲᛳ) != r1) {
                z = true;
            } else {
                r14.ᲇᛲᛲᛳ = obj;
                z = false;
            }
            if (z) {
                r1.ᛵᛷᛶ++;
            }
        }
        if (r8.ᛶᛴᛵᲁ.isHardwareAccelerated()) {
            r8.ᛶᛴᛵᲁ.drawRenderNode(renderNode);
        } else {
            ᲀᛷᛶᛲ r18 = r1.ᛲᛴᲁᛷ;
            if (r18 == null) {
                r18 = new ᲀᛷᛶᛲ();
                r1.ᛲᛴᲁᛷ = r18;
            }
            ᛸᲀᲈᛷ r19 = r18.ᛲᛲᛸᲈ;
            ᛵᲇᛳᲀ r20 = r1.ᲈᛵᲇᛶ;
            ᲀᲈᲈᲁ r21 = r1.ᲇᛲᛲᛳ;
            long j4 = ᛶᛱᛱᛸ.ᛸᛴᲈᛳ(r1.ᛵᲇᛴᲇ);
            ᛳᛳᛴ r110 = ((ᲀᛷᛶᛲ) r19.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ;
            ᛵᲇᛳᲀ r111 = r110.ᛶᛴᛵᲁ;
            ᲀᲈᲈᲁ r112 = r110.ᲈᛵᲇᛶ;
            ᛱᲀᛱᲈ r113 = r19.ᛵᛷᛶ();
            long j5 = r19.ᛸᛴᲈᛳ();
            ᛸᛷᲀᲁ r24 = (ᛸᛷᲀᲁ) r19.ᛲᛲᛸᲈ;
            r19.ᛵᛸᛵᛴ(r20);
            r19.ᲁᛱᲀᲈ(r21);
            r19.ᛶᲈᛸ(r10);
            r19.ᛷᲀᛴᛱ(j4);
            r19.ᛲᛲᛸᲈ = r1;
            r10.ᛸᛳᛱᛷ();
            try {
                r1.ᲇᛲᛲᛳ(r18);
                r10.ᛲᛲᛸᲈ();
                r19.ᛵᛸᛵᛴ(r111);
                r19.ᲁᛱᲀᲈ(r112);
                r19.ᛶᲈᛸ(r113);
                r19.ᛷᲀᛴᛱ(j5);
                r19.ᛲᛲᛸᲈ = r24;
            } catch (Throwable th) {
                r10.ᛲᛲᛸᲈ();
                r19.ᛵᛸᛵᛴ(r111);
                r19.ᲁᛱᲀᲈ(r112);
                r19.ᛶᲈᛸ(r113);
                r19.ᛷᲀᛴᛱ(j5);
                r19.ᛲᛲᛸᲈ = r24;
                throw th;
            }
        }
        if (z3) {
            r10.ᛲᛲᛸᲈ();
        }
        if (z2) {
            r10.ᲀᛵᛵᲁ();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvas.restore();
    }

    public final float ᲈᲇᛱᲀ(long j, long j2) {
        if (ᛶᛵ() >= Float.intBitsToFloat((int) (j2 >> 32)) && ᲇᛱᲈᛵ() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long j3 = ᛷᛵᲈᛱ(j2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat3 < 0.0f ? -fIntBitsToFloat3 : fIntBitsToFloat3 - ᛶᛵ());
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat4 < 0.0f ? -fIntBitsToFloat4 : fIntBitsToFloat4 - ᲇᛱᲈᛵ()))) & 4294967295L);
        if (fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) {
            int i = (int) (jFloatToRawIntBits >> 32);
            if (Float.intBitsToFloat(i) <= fIntBitsToFloat) {
                int i2 = (int) (jFloatToRawIntBits & 4294967295L);
                if (Float.intBitsToFloat(i2) <= fIntBitsToFloat2) {
                    float fIntBitsToFloat5 = Float.intBitsToFloat(i);
                    float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
                    return (fIntBitsToFloat6 * fIntBitsToFloat6) + (fIntBitsToFloat5 * fIntBitsToFloat5);
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void ᲈᲇᛳᛴ() {
        if (this.ᛴᛸᲁᛷ != null) {
            ᛶᲈᛴ(null, false);
            this.ᲁᛵᲀᛵ.ᛳᲁᲇ(false);
        }
    }
}

package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.awemes.WardDatabase_Impl;
import com.ss.android.ugc.awemes.ui.ProgressParticleView;
import io.github.libxposed.api.XposedInterface;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛷᲀᛴᛱ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛷᲀᛴᛱ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    /* JADX WARN: Code duplicated, block: B:217:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x008e A[Catch: all -> 0x009f, LOOP:2: B:212:0x0054->B:30:0x008e, LOOP_END, TryCatch #9 {all -> 0x009f, blocks: (B:20:0x0054, B:22:0x0069, B:24:0x0073, B:26:0x007d, B:27:0x0086, B:32:0x0095, B:30:0x008e), top: B:212:0x0054 }] */
    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() throws Throwable {
        Object obj;
        Object[] objArr;
        byte b = this.ᛴᛱᛲᛵ;
        boolean z = true;
        AlertDialog alertDialog = null;
        Object obj2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛳᛲᛸᲁ) obj2).ᲇᲈᛷᲈ.ᲈᛵᲇᛶ();
                return Boolean.TRUE;
            case 1:
                Object obj3 = ((ᛶᲀᛳᛲ) obj2).ᛴᛱᛲᛵ;
                if (obj3 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-983346192060416L);
                } else {
                    alertDialog = (AlertDialog) obj3;
                }
                alertDialog.dismiss();
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 2:
                return ((ᛳᛳᲁᛲ) ((ᛳᛲᛴᲀ) obj2).ᲈᛵᲇᛶ.getValue()).getDefaultClassLoader();
            case 3:
                return ((Iterable) obj2).iterator();
            case 4:
                TextView textView = (TextView) obj2;
                ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
                textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(ᛷᛸᛵᛴ.ᲈᛶᛱᛳ() ? -1325985798033408L : -1326002977902592L));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 5:
                ᛶᲇᲈᛴ.ᛲᛲᛸᲈ.getClass();
                Object objNewInstanceSpecial = ((XposedInterface.CtorInvoker) ᛶᲇᲈᛴ.ᛵᛱᛲᛴ.getValue()).newInstanceSpecial((Class) obj2, new Object[0]);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1093220045426688L);
                return objNewInstanceSpecial;
            case 6:
                Object objNewInstance = ((Constructor) obj2).newInstance(null);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1198588478099456L);
                return objNewInstance;
            case 7:
                ᲇᲈᲀᛴ r0 = (ᲇᲈᲀᛴ) obj2;
                float f = r0.ᲈᛶᛱᛳ;
                int i = r0.ᛶᛲᲁᲀ;
                int i2 = r0.ᲁᛱᲇᛳ;
                int i3 = r0.ᛲᛴᲁᛷ;
                return new RadialGradient(0.0f, 0.0f, f, new int[]{Color.argb(190, i, i2, i3), Color.argb(70, i, i2, i3), Color.argb(0, i, i2, i3)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
            case 8:
                ᲇᲈᲁᲈ r1 = (ᲇᲈᲁᲈ) obj2;
                Iterator it = ᛷᛷᛵᛶ.ᛲᛲᛸᲈ.iterator();
                while (it.hasNext()) {
                    ((ᛷᛲᲁᛶ) it.next()).ᲈᛵᲇᛶ();
                }
                Iterator it2 = ᛷᛷᛵᛶ.ᲁᲈᲁᛶ.iterator();
                while (it2.hasNext()) {
                    ((ᲀᛸᲁᛱ) it2.next()).ᲁᲈᲁᛶ(r1);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 9:
                ᛴᛱᛳᲁ<ᲇᲈᲁᲈ> r2 = (ᛴᛱᛳᲁ) obj2;
                Iterator it3 = ᛷᛷᛵᛶ.ᛲᛲᛸᲈ.iterator();
                while (it3.hasNext()) {
                    ((ᛷᛲᲁᛶ) it3.next()).ᲈᛵᲇᛶ();
                }
                for (ᲇᲈᲁᲈ r3 : r2) {
                    Iterator it4 = ᛷᛷᛵᛶ.ᲁᲈᲁᛶ.iterator();
                    while (it4.hasNext()) {
                        ((ᲀᛸᲁᛱ) it4.next()).ᲁᲈᲁᛶ(r3);
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 10:
                ᲁᲁᛱᛱ r4 = (ᲁᲁᛱᛱ) obj2;
                Context context = r4.ᛴᛱᛲᛵ;
                String str = r4.ᛲᛲᛸᲈ;
                ᛷᛲᛴᛵ r5 = new ᛷᛲᛴᛵ((byte) 18, false);
                r5.ᛲᛲᛸᲈ = null;
                ᛳᲈᲇᛴ r6 = new ᛳᲈᲇᛴ(context, str, r5, r4.ᲁᲈᲁᛶ);
                r6.setWriteAheadLoggingEnabled(r4.ᲀᛵᛵᲁ);
                return r6;
            case 11:
                String str2 = (String) obj2;
                Iterator it5 = ᲈᛱᛱᛱ.ᲇᛸᛵᛶ.iterator();
                while (it5.hasNext()) {
                    ((ᲀᛸᲁᛱ) it5.next()).ᲁᲈᲁᛶ(str2);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 12:
                ᲁᛵᲈᛶ r7 = (ᲁᛵᲈᛶ) obj2;
                r7.getClass();
                try {
                    r7.ᲁᛵᛵᛶ.ᲀᛵᛵᲁ(2, 0, false);
                    break;
                } catch (IOException e) {
                    r7.ᲈᛵᲇᛶ(2, 2, e);
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 13:
                WardDatabase_Impl wardDatabase_Impl = ((ᛷᛲᛲᛵ) obj2).ᛶᛴᛵᲁ;
                return Boolean.valueOf(!wardDatabase_Impl.ᲁᲈᲁᛶ() || wardDatabase_Impl.ᛷᲈᛸᲀ());
            case 14:
                View view = (View) obj2;
                ᛲᛱᛴᲀ r8 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                ᛸᛸᛳᲀ r9 = (ᛸᛸᛳᲀ) ᛶᲁᛶᛴ.ᛷᲈᛸᲀ.remove(view);
                if (r9 != null) {
                    view.removeOnLayoutChangeListener(r9.ᛶᛴᛵᲁ);
                    if (view.getVisibility() == 8) {
                        view.setVisibility(0);
                    }
                }
                return r8;
            case 15:
                for (ᲇᲀᛶᛲ r10 : (ArrayList) obj2) {
                    Object obj4 = r10.ᛴᛱᛲᛵ;
                    ᛵᛴᛶᛲ r11 = (ᛵᛴᛶᛲ) r10.ᛲᛲᛸᲈ;
                    ᛶᲁᛶᛴ.ᛲᛲᛸᲈ.getClass();
                    View view2 = ᛶᲁᛶᛴ.ᲀᲈᛳᲁ(obj4);
                    if (view2 != null) {
                        if (r11.ᛶᛴᛵᲁ()) {
                            ᛶᲁᛶᛴ.ᛷᲀᛴᛱ(new ᲀᛶᛱᲀ((Object) view2, (Object) r11, (byte) 11));
                        } else {
                            ᛶᲁᛶᛴ.ᛷᲀᛴᛱ(new ᛷᲀᛴᛱ(view2, (byte) 14));
                        }
                    }
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 16:
                ((ᛶᛴᲁᲇ) obj2).ᲈᛵᲇᛶ();
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 17:
                ((ᲀᛸᲁᛱ) obj2).ᲁᲈᲁᛶ(null);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 18:
                ᛷᛶᛴᲁ r12 = (ᛷᛶᛴᲁ) obj2;
                ᛸᛴᲀᲈ r13 = r12.ᛴᛱᛲᛵ;
                String str3 = r12.ᛲᛲᛸᲈ;
                ᛸᛳᛴᛲ r14 = (ᛸᛳᛴᛲ) r13.ᛲᛲᛸᲈ;
                String databaseName = r14.getDatabaseName();
                if (databaseName == null) {
                    if (!str3.equals(":memory:")) {
                        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("This driver is configured to open an in-memory database but a file-based named '", str3, "' was requested."));
                        return null;
                    }
                } else if (!databaseName.equals(str3) && !ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(databaseName, '/', databaseName).equals(ᛷᛶᲈᛳ.ᛶᛱᲇᛶ(str3, '/', str3))) {
                    ᛶᲀᲁᛲ.ᲁᲈᛳᛸ("This driver is configured to open a database named '", r14.getDatabaseName(), "' but '", str3, "' was requested.");
                    return null;
                }
                return new ᛶᲇᛳᲈ(r14.ᲇᲈᛷᲈ());
            case 19:
                ProgressParticleView progressParticleView = (ProgressParticleView) obj2;
                int i4 = ProgressParticleView.ᛶᛱᛳᛸ;
                float f2 = progressParticleView.ᲁᲈᛳᛸ;
                int i5 = progressParticleView.ᛲᛲᛸᲈ;
                int i6 = progressParticleView.ᲁᲈᲁᛶ;
                int i7 = progressParticleView.ᛸᛳᛱᛷ;
                return new RadialGradient(0.0f, 0.0f, f2, new int[]{Color.argb(160, i5, i6, i7), Color.argb(50, i5, i6, i7), Color.argb(0, i5, i6, i7)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
            case 20:
                ((Runnable) obj2).run();
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 21:
                ᲀᲁᛷᛳ r15 = (ᲀᲁᛷᛳ) obj2;
                ᲇᛱᛳᛶ r16 = ᛶᛸᛵᛶ.ᲇᛸᛵᛶ;
                Object obj5 = r15.ᲁᲈᲁᛶ;
                if (obj5 != null) {
                    return ((ᛶᲀᲇᲁ) r16.ᛲᛲᛸᲈ).ᛴᛱᛲᛵ(r15, obj5);
                }
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Value should be initialized");
                return null;
            case 22:
                return ᛱᛶᲀᲁ.ᲁᛵᲀᛵ((ᛷᛵᲇᲁ) obj2);
            case 23:
                ᲇᲇᲈᲀ r17 = (ᲇᲇᲈᲀ) obj2;
                r17.ᲇᛸᛵᛶ().ᛶᛴᛵᲁ(new ᛳᲈᛵᛴ(r17, (byte) 0));
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            case 24:
                return obj2;
            case 25:
                ᛸᛶᛲᛸ r18 = (ᛸᛶᛲᛸ) obj2;
                ᛳᛷᲀᛴ r19 = r18.ᲁᲈᲁᛶ;
                if (((ᛶᲁᛲᛵ) r19.getValue()).ᛶᛴᛵᲁ == 9205357640488583168L || ᛶᲁᛲᛵ.ᲈᛵᲇᛶ(((ᛶᲁᛲᛵ) r19.getValue()).ᛶᛴᛵᲁ)) {
                    return null;
                }
                return r18.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ(((ᛶᲁᛲᛵ) r19.getValue()).ᛶᛴᛵᲁ);
            case 26:
                ᲁᛶᲁᲇ r20 = (ᲁᛶᲁᲇ) obj2;
                while (true) {
                    Object obj6 = r20.ᛲᛲᛸᲈ;
                    synchronized (obj6) {
                        try {
                            if (r20.ᲇᛲᛲᛳ) {
                                obj = obj6;
                            } else {
                                r20.ᲇᛲᛲᛳ = z;
                                try {
                                    ᛵᲈᛴᛳ r21 = r20.ᛴᛱᛲᛵ;
                                    Object[] objArr2 = r21.ᛴᛱᛲᛵ;
                                    int i8 = r21.ᲁᲈᲁᛶ;
                                    int i9 = 0;
                                    while (i9 < i8) {
                                        ᲁᛳᛳᛵ r22 = (ᲁᛳᛳᛵ) objArr2[i9];
                                        ᛷᛲᛱᲇ r110 = r22.ᛲᛲᛸᲈ;
                                        ᲀᛸᲁᛱ r23 = r22.ᛶᛴᛵᲁ;
                                        Object[] objArr3 = r110.ᲈᛵᲇᛶ;
                                        long[] jArr = r110.ᛶᛴᛵᲁ;
                                        int length = jArr.length - 2;
                                        obj = obj6;
                                        if (length >= 0) {
                                            int i10 = 0;
                                            while (true) {
                                                try {
                                                    long j = jArr[i10];
                                                    objArr = objArr2;
                                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                                                        for (int i12 = 0; i12 < i11; i12++) {
                                                            if ((j & 255) < 128) {
                                                                r23.ᲁᲈᲁᛶ(objArr3[(i10 << 3) + i12]);
                                                            }
                                                            j >>= 8;
                                                        }
                                                        if (i11 == 8) {
                                                            if (i10 != length) {
                                                                i10++;
                                                                objArr2 = objArr;
                                                            }
                                                        }
                                                    } else if (i10 != length) {
                                                        i10++;
                                                        objArr2 = objArr;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    r20.ᲇᛲᛲᛳ = false;
                                                    throw th;
                                                }
                                            }
                                        } else {
                                            objArr = objArr2;
                                        }
                                        r110.ᲈᛵᲇᛶ();
                                        i9++;
                                        obj6 = obj;
                                        objArr2 = objArr;
                                    }
                                    obj = obj6;
                                    try {
                                        r20.ᲇᛲᛲᛳ = false;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = obj6;
                                }
                            }
                            if (!r20.ᛶᛴᛵᲁ()) {
                                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                            }
                            z = true;
                        } catch (Throwable th4) {
                            th = th4;
                            obj = obj6;
                        }
                    }
                }
                break;
            case 27:
                ᛵᛳᲁᛱ r24 = (ᛵᛳᲁᛱ) obj2;
                r24.ᲇᛵᲀᛷ = null;
                ᛳᛱᛶᛸ.ᛵᛷᛶ(r24);
                ᛶᛵᲈ.ᛸᛳᛶᲁ(r24);
                ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r24);
                return Boolean.TRUE;
            default:
                ᲀᛱᛱᛶ.ᛶᛴᛵᲁ.getClass();
                ᲀᛱᛱᛶ.ᲇᛲᛲᛳ((LinkedHashMap) obj2);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }
}

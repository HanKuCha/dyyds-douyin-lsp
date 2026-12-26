package yyds;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᲀᲈ implements ᲇᲁᛵᛸ, ᛱᲇᛷᛷ, ᛲᲈᲈᛸ, ᛷᲈᛳᲁ, ᲇᛷᛱᛸ, ᲇᛴᛱᲇ, ᲁᲁᛴᛸ {
    public Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public ᛸᛴᲀᲈ(byte b) {
        this.ᛴᛱᛲᛵ = b;
        switch (b) {
            case 3:
                this.ᛲᛲᛸᲈ = new ᛱᛲᛱᲀ();
                break;
            case 5:
                this.ᛲᛲᛸᲈ = new LinkedHashSet();
                break;
            case 7:
                this.ᛲᛲᛸᲈ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.FALSE);
                break;
            case 17:
                this.ᛲᛲᛸᲈ = new ᛵᲈᲈᛷ();
                break;
            case 19:
                this.ᛲᛲᛸᲈ = new WeakHashMap();
                break;
            default:
                this.ᛲᛲᛸᲈ = new ᛴᛳᛵᛵ((Object) null);
                break;
        }
    }

    public static void ᲁᲈᛳᛸ(View view, ᲇᲀᛱᲁ r2) {
        view.setWindowInsetsAnimationCallback(r2 != null ? new ᛴᲁᲀᛷ(r2) : null);
    }

    @Override // yyds.ᲇᛴᛱᲇ
    public final ᲁᛸᲇᲁ get(int i) {
        switch (this.ᛴᛱᛲᛵ) {
            case 15:
                return ((ᲈᲈᛴᛴ[]) this.ᛲᛲᛸᲈ)[i];
            default:
                return (ᲁᛸᲇᲁ) this.ᛲᛲᛸᲈ;
        }
    }

    @Override // yyds.ᲁᲁᛴᛸ
    public final void ᛲᛲᛸᲈ() {
        ᛵᛱᛵ r1 = ((ᛳᲁᛶᛳ) this.ᛲᛲᛸᲈ).ᛸᛳᛱᛷ.ᲀᲈᛳᲁ;
        if (r1 == null) {
            WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        } else {
            ((AtomicBoolean) r1.ᛲᛲᛸᲈ).set(true);
            ᛵᲀᛲᲀ.ᛶᛵ();
        }
    }

    @Override // yyds.ᛲᲈᲈᛸ
    public final boolean ᛲᛴᲁᛷ(Object obj) {
        ᛶᲀᛸᛱ r0 = ((ᛱᛵᛵᛵ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ.ᛶᛴᛵᲁ;
        return obj instanceof List;
    }

    @Override // yyds.ᲇᛷᛱᛸ
    public final boolean ᛴᛱᛲᛵ(ᛳᛱᛶᲈ r1, MenuItem menuItem) {
        return false;
    }

    @Override // yyds.ᲇᲁᛵᛸ
    public final int ᛵᛷᛶ() {
        return ((ᛵᛷᲇᛶ) this.ᛲᛲᛸᲈ).ᛵᛸᛵᛴ();
    }

    @Override // yyds.ᲇᛷᛱᛸ
    public final void ᛶᛴᛵᲁ(ᛳᛱᛶᲈ r1) {
        Toolbar toolbar = (Toolbar) this.ᛲᛲᛸᲈ;
        ᛱᛳᲀᛳ r2 = toolbar.ᛴᛱᛲᛵ.ᲇᲈᛷᲈ;
        if (r2 == null || !r2.ᛷᲈᛸᲀ()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.ᛶᛲᲈᲈ.ᛲᛲᛸᲈ).iterator();
            if (it.hasNext()) {
                ((ᛷᲁᲇᛵ) it.next()).getClass();
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0091 A[LOOP:0: B:20:0x004c->B:32:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x0094 A[EDGE_INSN: B:50:0x0094->B:33:0x0094 BREAK  A[LOOP:0: B:20:0x004c->B:32:0x0091], SYNTHETIC] */
    public final Object ᛷᲈᛸᲀ(ᛴᛱᛳᛱ r21, ᛷᛲᲁᛶ r22) {
        ᛱᲁᛶᲀ r2;
        ᛴᛱᛳᛱ r3;
        if (((ᛲᛴᛵᲀ) this.ᛲᛲᛸᲈ) == null) {
            ᛲᲇᛵᲇ.ᲈᛵᲇᛶ("Called runAndWatch on a manager that has been disposed of");
        }
        ᛲᛴᛵᲀ r4 = (ᛲᛴᛵᲀ) this.ᛲᛲᛸᲈ;
        if ((r4 instanceof ᛱᲁᛶᲀ) && (r3 = (r2 = (ᛱᲁᛶᲀ) r4).ᛷᲈᛸᲀ) != null && !r3.equals(r21)) {
            ᛴᛵᛷᛳ r5 = new ᛴᛵᛷᛳ();
            ᛴᛱᛳᛱ r6 = r2.ᛷᲈᛸᲀ;
            if (r6 == null) {
                ᛲᲇᛵᲇ.ᲈᛵᲇᛶ("promote must only be called when a manager is managing subscriptions for one channel and needs to start managing them for a second");
            }
            ᛷᛲᛱᲇ r7 = r2.ᛸᛳᛱᛷ;
            ArrayList arrayList = r5.ᲁᲈᲁᛶ;
            if (r7 != null) {
                Object[] objArr = r7.ᲈᛵᲇᛶ;
                long[] jArr = r7.ᛶᛴᛵᲁ;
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
                            int i2 = 8;
                            int i3 = 8 - ((~(i - length)) >>> 31);
                            int i4 = 0;
                            while (i4 < i3) {
                                if ((j & 255) < 128) {
                                    arrayList.add(new ᲈᛳᲀᛱ(objArr[(i << 3) + i4], r6));
                                }
                                j >>= i2;
                                i4++;
                                i2 = i2;
                            }
                            if (i3 != i2) {
                                break;
                            }
                            if (i != length) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            } else {
                arrayList.add(new ᲈᛳᲀᛱ(r2.ᛲᛲᛸᲈ, r6));
            }
            r5.ᛸᛲᛵᲁ();
            r2.ᲇᛸᛵᛶ();
            this.ᛲᛲᛸᲈ = r5;
        }
        ᛲᛴᛵᲀ r0 = (ᛲᛴᛵᲀ) this.ᛲᛲᛸᲈ;
        ᛷᛳᲇᛲ r8 = ᛲᲁᲈᲇ.ᲁᲈᲁᛶ().ᛵᲇᛴᲇ(r0.ᲁᲈᲁᛶ(r21));
        r0.ᲇᛲᛲᛳ(r21);
        try {
            ᛷᛳᲇᛲ r1 = r8.ᲀᛵᛵᲁ();
            try {
                Object obj = r22.ᲈᛵᲇᛶ();
                ᛷᛳᲇᛲ.ᛵᛷᛶ(r1);
                r8.ᲇᛲᛲᛳ();
                r0.ᛸᛲᛵᲁ();
                return obj;
            } catch (Throwable th) {
                ᛷᛳᲇᛲ.ᛵᛷᛶ(r1);
                throw th;
            }
        } catch (Throwable th2) {
            r8.ᲇᛲᛲᛳ();
            throw th2;
        }
    }

    public final long ᛸᛲᛵᲁ(long j) {
        ᛵᲈᲈᛷ r3 = (ᛵᲈᲈᛷ) this.ᛲᛲᛸᲈ;
        if (ᛸᲁᛴᛵ.ᲁᛵᲀᛵ(j) <= 0.0f || ᛸᲁᛴᛵ.ᲈᛶᛱᛳ(j) <= 0.0f) {
            StringBuilder sb = new StringBuilder("maximumVelocity should be a positive value. You specified=");
            sb.append((Object) ("(" + ᛸᲁᛴᛵ.ᲁᛵᲀᛵ(j) + ", " + ᛸᲁᛴᛵ.ᲈᛶᛱᛳ(j) + ") px/sec"));
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ(sb.toString());
        }
        return ᛷᛴᛱᲀ.ᛴᛱᛲᛵ(((ᛳᛸᛷᛷ) r3.ᲈᛵᲇᛶ).ᲈᛵᲇᛶ(ᛸᲁᛴᛵ.ᲁᛵᲀᛵ(j)), ((ᛳᛸᛷᛷ) r3.ᲇᛲᛲᛳ).ᲈᛵᲇᛶ(ᛸᲁᛴᛵ.ᲈᛶᛱᛳ(j)));
    }

    @Override // yyds.ᲇᲁᛵᛸ
    public final int ᛸᛳᛱᛷ(View view) {
        return ᛵᛷᲇᛶ.ᲇᲀᛴᛸ(view) - ((ViewGroup.MarginLayoutParams) ((ᲈᲁᲀᲀ) view.getLayoutParams())).topMargin;
    }

    public final ᛸᛴᲇ ᲀᛵᛵᲁ(ᲇᛱᛳᛶ r42, ᲈᛲᛵᛷ r43) {
        long j;
        boolean z;
        long j2;
        ᛴᛳᛵᛵ r1 = (ᛴᛳᛵᛵ) this.ᛲᛲᛸᲈ;
        ᛴᛳᛵᛵ r2 = new ᛴᛳᛵᛵ(((ArrayList) r42.ᛲᛲᛸᲈ).size());
        ArrayList arrayList = (ArrayList) r42.ᛲᛲᛸᲈ;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ᛴᲀᛸᲁ r7 = (ᛴᲀᛸᲁ) arrayList.get(i);
            long j3 = r7.ᛶᛴᛵᲁ;
            ᛷᛳᛴᲁ r10 = (ᛷᛳᛴᲁ) r1.ᲈᛵᲇᛶ(j3);
            if (r10 == null) {
                j = r7.ᲈᛵᲇᛶ;
                j2 = r7.ᛸᛲᛵᲁ;
                z = false;
            } else {
                long j4 = r10.ᛶᛴᛵᲁ;
                j = j4;
                z = r10.ᲇᛲᛲᛳ;
                j2 = r43.ᲇᲀᛴᛸ(r10.ᲈᛵᲇᛶ);
            }
            long j5 = r7.ᛶᛴᛵᲁ;
            int i2 = i;
            ArrayList arrayList2 = arrayList;
            int i3 = size;
            r2.ᛸᛲᛵᲁ(j5, new ᲈᛱᛴᲀ(j5, r7.ᲈᛵᲇᛶ, r7.ᛸᛲᛵᲁ, r7.ᲇᛸᛵᛶ, r7.ᛴᛱᛲᛵ, j, j2, z, r7.ᛲᛲᛸᲈ, r7.ᛸᛳᛱᛷ, r7.ᲀᛵᛵᲁ, r7.ᛷᲈᛸᲀ, r7.ᲁᲈᛳᛸ, r7.ᛶᛲᲁᲀ));
            boolean z2 = r7.ᲇᛸᛵᛶ;
            if (z2) {
                r1.ᛸᛲᛵᲁ(j3, new ᛷᛳᛴᲁ(r7.ᲈᛵᲇᛶ, r7.ᲇᛲᛲᛳ, z2));
            } else {
                r1.ᲇᛸᛵᛶ(j3);
            }
            i = i2 + 1;
            arrayList = arrayList2;
            size = i3;
        }
        return new ᛸᛴᲇ(r2, r42, (byte) 29);
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r4) {
        return new ᲇᛲᛲᛷ((Resources) this.ᛲᛲᛸᲈ, r4.ᛲᛲᛸᲈ(Uri.class, InputStream.class));
    }

    public final native boolean ᲁᲈᲁᛶ(AssetManager assetManager, ᛱᛴᛴᛵ r2);

    @Override // yyds.ᛷᲈᛳᲁ
    public final ᲈᛱᛵᲁ ᲇᛲᛲᛳ() {
        return (ᲈᛱᛵᲁ) this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᲇᲁᛵᛸ
    public final int ᲇᛸᛵᛶ() {
        ᛵᛷᲇᛶ r1 = (ᛵᛷᲇᛶ) this.ᛲᛲᛸᲈ;
        return r1.ᛲᛴᲁᛷ - r1.ᲇᛵᲀᛷ();
    }

    @Override // yyds.ᲇᲁᛵᛸ
    public final View ᲇᲈᛱᛵ(int i) {
        return ((ᛵᛷᲇᛶ) this.ᛲᛲᛸᲈ).ᛵᲇᛴᲇ(i);
    }

    @Override // yyds.ᛷᲈᛳᲁ
    public final ᛴᲈᲀᛳ ᲈᛵᲇᛶ() throws Throwable {
        IOException iOException = null;
        while (!((ᲈᛱᛵᲁ) this.ᛲᛲᛸᲈ).ᛷᲈᛸᲀ.ᛸᛴᲈᛳ) {
            try {
                ᛴᲁᛵᛱ r2 = ((ᲈᛱᛵᲁ) this.ᛲᛲᛸᲈ).ᲈᛵᲇᛶ();
                if (!r2.ᲇᛸᛵᛶ()) {
                    ᛴᲀ r3 = r2.ᛲᛲᛸᲈ();
                    if (r3.ᲈᛵᲇᛶ == null && r3.ᲇᛲᛲᛳ == null) {
                        r3 = r2.ᲈᛵᲇᛶ();
                    }
                    ᛴᲁᛵᛱ r4 = r3.ᲈᛵᲇᛶ;
                    Throwable th = r3.ᲇᛲᛲᛳ;
                    if (th != null) {
                        throw th;
                    }
                    if (r4 != null) {
                        ((ᲈᛱᛵᲁ) this.ᛲᛲᛸᲈ).ᲇᲈᛱᛵ.addFirst(r4);
                    }
                }
                return r2.ᲇᛲᛲᛳ();
            } catch (IOException e) {
                if (iOException == null) {
                    iOException = e;
                } else {
                    ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(iOException, e);
                }
                if (e instanceof ᛳᛶᛵᛳ) {
                    throw iOException;
                }
                if (!((ᲈᛱᛵᲁ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ(null)) {
                    throw iOException;
                }
            }
        }
        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("Canceled");
        return null;
    }

    @Override // yyds.ᲇᲁᛵᛸ
    public final int ᲈᛶᛱᛳ(View view) {
        return ᛵᛷᲇᛶ.ᲇᲈᛷᲈ(view) + ((ViewGroup.MarginLayoutParams) ((ᲈᲁᲀᲀ) view.getLayoutParams())).bottomMargin;
    }

    public /* synthetic */ ᛸᛴᲀᲈ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    public ᛸᛴᲀᲈ(View view) {
        this.ᛴᛱᛲᛵ = (byte) 10;
        this.ᛲᛲᛸᲈ = new ᲇᛱᛳᛶ(view);
    }

    public ᛸᛴᲀᲈ(Activity activity, FragmentManager fragmentManager) {
        this.ᛴᛱᛲᛵ = (byte) 0;
        this.ᛲᛲᛸᲈ = fragmentManager;
    }

    public /* synthetic */ ᛸᛴᲀᲈ(byte b, boolean z) {
        this.ᛴᛱᛲᛵ = b;
    }

    public ᛸᛴᲀᲈ(ᛳᲀᲁᲁ r10) {
        this.ᛴᛱᛲᛵ = (byte) 12;
        this.ᛲᛲᛸᲈ = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), r10);
    }

    public ᛸᛴᲀᲈ(ᛴᛸᲁᛴ r6, float f, float f2) {
        this.ᛴᛱᛲᛵ = (byte) 15;
        int i = r6.ᲈᛵᲇᛶ();
        ᲈᲈᛴᛴ[] r1 = new ᲈᲈᛴᛴ[i];
        for (int i2 = 0; i2 < i; i2++) {
            r1[i2] = new ᲈᲈᛴᛴ(f, f2, r6.ᛶᛴᛵᲁ(i2));
        }
        this.ᛲᛲᛸᲈ = r1;
    }
}

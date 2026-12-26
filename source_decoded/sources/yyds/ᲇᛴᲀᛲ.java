package yyds;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛴᲀᛲ {
    public Object ᛴᛱᛲᛵ;
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public Object ᛸᛲᛵᲁ;
    public Object ᲇᛲᛲᛳ;
    public Object ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public ᲇᛴᲀᛲ(byte b) {
        this.ᛶᛴᛵᲁ = b;
        switch (b) {
            case 1:
                this.ᲈᛵᲇᛶ = -1;
                break;
            default:
                this.ᲇᛲᛲᛳ = new ArrayList();
                this.ᲇᛸᛵᛶ = new ᲇᛳᛵᛶ((byte) 2);
                new ᛳᲇᛷᛸ(this);
                this.ᛴᛱᛲᛵ = new AtomicInteger();
                Collections.synchronizedMap(new HashMap());
                Collections.synchronizedMap(new HashMap());
                Collections.synchronizedMap(new HashMap());
                new ᲁᛳᲀᛸ(this);
                final byte b2 = 0;
                new ᲇᛵᛶᲁ(this) { // from class: yyds.ᛸᲇᛳᛲ
                    public final /* synthetic */ ᲇᛴᲀᛲ ᲈᛵᲇᛶ;

                    {
                        this.ᲈᛵᲇᛶ = this;
                    }

                    @Override // yyds.ᲇᛵᛶᲁ
                    public final void accept(Object obj) {
                        byte b3 = b2;
                        ᲇᛴᲀᛲ r2 = this.ᲈᛵᲇᛶ;
                        switch (b3) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                r2.ᛶᛴᛵᲁ(false);
                                break;
                            default:
                                if (((Integer) obj).intValue() == 80) {
                                    r2.ᲇᛲᛲᛳ(false);
                                }
                                break;
                        }
                    }
                };
                final byte b3 = 1;
                new ᲇᛵᛶᲁ(this) { // from class: yyds.ᛸᲇᛳᛲ
                    public final /* synthetic */ ᲇᛴᲀᛲ ᲈᛵᲇᛶ;

                    {
                        this.ᲈᛵᲇᛶ = this;
                    }

                    @Override // yyds.ᲇᛵᛶᲁ
                    public final void accept(Object obj) {
                        byte b4 = b3;
                        ᲇᛴᲀᛲ r2 = this.ᲈᛵᲇᛶ;
                        switch (b4) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                r2.ᛶᛴᛵᲁ(false);
                                break;
                            default:
                                if (((Integer) obj).intValue() == 80) {
                                    r2.ᲇᛲᛲᛳ(false);
                                }
                                break;
                        }
                    }
                };
                new ᛳᲇᛵᲇ(this, (byte) 0);
                new ᛳᲇᛵᲇ(this, (byte) 1);
                this.ᲈᛵᲇᛶ = -1;
                new ᛵᲁᲈᲁ(this, (byte) 10);
                break;
        }
    }

    public static boolean ᛲᛲᛸᲈ(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean ᲁᲈᲁᛶ(ᛵᛵᛱᛳ r0) {
        return r0 == null || r0.ᛸᛳᛱᛷ;
    }

    public final String toString() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                StringBuilder sb = new StringBuilder(128);
                sb.append("FragmentManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in null}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void ᛴᛱᛲᛵ() {
        throw new IllegalStateException("FragmentManager has not been attached to a host.");
    }

    public final void ᛶᛴᛵᲁ(boolean z) {
        for (ᛵᛵᛱᛳ r0 : ((ᲇᛳᛵᛶ) this.ᲇᛸᛵᛶ).ᲈᛵᲇᛶ()) {
            if (r0 != null && z) {
                r0.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ(true);
            }
        }
    }

    public final boolean ᛸᛲᛵᲁ() {
        if (this.ᲈᛵᲇᛶ < 1) {
            return false;
        }
        for (ᛵᛵᛱᛳ r0 : ((ᲇᛳᛵᛶ) this.ᲇᛸᛵᛶ).ᲈᛵᲇᛶ()) {
            if (r0 != null && r0.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ()) {
                return true;
            }
        }
        return false;
    }

    public final void ᲇᛲᛲᛳ(boolean z) {
        for (ᛵᛵᛱᛳ r0 : ((ᲇᛳᛵᛶ) this.ᲇᛸᛵᛶ).ᲈᛵᲇᛶ()) {
            if (r0 != null && z) {
                r0.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ(true);
            }
        }
    }

    public final boolean ᲇᛸᛵᛶ() {
        boolean z = false;
        if (this.ᲈᛵᲇᛶ < 1) {
            return false;
        }
        for (ᛵᛵᛱᛳ r0 : ((ᲇᛳᛵᛶ) this.ᲇᛸᛵᛶ).ᲈᛵᲇᛶ()) {
            if (r0 != null && ᲁᲈᲁᛶ(r0) && r0.ᲁᲈᲁᛶ.ᲇᛸᛵᛶ()) {
                z = true;
            }
        }
        return z;
    }

    public final boolean ᲈᛵᲇᛶ() {
        if (this.ᲈᛵᲇᛶ < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (ᛵᛵᛱᛳ r5 : ((ᲇᛳᛵᛶ) this.ᲇᛸᛵᛶ).ᲈᛵᲇᛶ()) {
            if (r5 != null && ᲁᲈᲁᛶ(r5) && r5.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ()) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(r5);
                z = true;
            }
        }
        if (((ArrayList) this.ᛸᛲᛵᲁ) != null) {
            for (int i = 0; i < ((ArrayList) this.ᛸᛲᛵᲁ).size(); i++) {
                ᛵᛵᛱᛳ r0 = (ᛵᛵᛱᛳ) ((ArrayList) this.ᛸᛲᛵᲁ).get(i);
                if (arrayList == null || !arrayList.contains(r0)) {
                    r0.getClass();
                }
            }
        }
        this.ᛸᛲᛵᲁ = arrayList;
        return z;
    }
}

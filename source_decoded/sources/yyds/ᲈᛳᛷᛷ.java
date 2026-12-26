package yyds;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Rect;
import android.net.Uri;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.ss.android.ugc.awemes.MainActivity;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᛳᛷᛷ {
    public static final ᛳᛸᛳᛶ ᛲᛲᛸᲈ;
    public static final ᛳᛸᛳᛶ ᛴᛱᛲᛵ;
    public static final ᛳᛸᛳᛶ ᲁᲈᲁᛶ;
    public static final ᲀᛵᲀᛲ ᛶᛴᛵᲁ = new ᲀᛵᲀᛲ();
    public static final ᛵᛱᛲᲈ ᲈᛵᲇᛶ = new ᛵᛱᛲᲈ();
    public static final ᲇᛶᛸᛲ ᲇᛲᛲᛳ = new ᲇᛶᛸᛲ(1);
    public static final ᛳᲇᛵᲇ ᛸᛲᛵᲁ = new ᛳᲇᛵᲇ(2);
    public static final ᛳᲇᛵᲇ ᲇᛸᛵᛶ = new ᛳᲇᛵᲇ(3);

    /* JADX WARN: Type inference failed for: r0v5, types: [yyds.ᛳᛸᛳᛶ] */
    /* JADX WARN: Type inference failed for: r0v6, types: [yyds.ᛳᛸᛳᛶ] */
    /* JADX WARN: Type inference failed for: r0v7, types: [yyds.ᛳᛸᛳᛶ] */
    static {
        final byte b = 0;
        ᛴᛱᛲᛵ = new ᲀᛸᲁᛱ() { // from class: yyds.ᛳᛸᛳᛶ
            @Override // yyds.ᲀᛸᲁᛱ
            public final Object ᲁᲈᲁᛶ(Object obj) {
                switch (b) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        return ((ᛷᛷᛴᛵ) obj).ᲇᛲᛲᛳ;
                    case 1:
                        return ((ᛷᛷᛴᛵ) obj).ᲇᛸᛵᛶ;
                    case 2:
                        return ((ᛷᛷᛴᛵ) obj).ᛶᛴᛵᲁ;
                    default:
                        return (ᛸᲁᲀᲁ) obj;
                }
            }
        };
        final byte b2 = 1;
        ᛲᛲᛸᲈ = new ᲀᛸᲁᛱ() { // from class: yyds.ᛳᛸᛳᛶ
            @Override // yyds.ᲀᛸᲁᛱ
            public final Object ᲁᲈᲁᛶ(Object obj) {
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        return ((ᛷᛷᛴᛵ) obj).ᲇᛲᛲᛳ;
                    case 1:
                        return ((ᛷᛷᛴᛵ) obj).ᲇᛸᛵᛶ;
                    case 2:
                        return ((ᛷᛷᛴᛵ) obj).ᛶᛴᛵᲁ;
                    default:
                        return (ᛸᲁᲀᲁ) obj;
                }
            }
        };
        final byte b3 = 2;
        ᲁᲈᲁᛶ = new ᲀᛸᲁᛱ() { // from class: yyds.ᛳᛸᛳᛶ
            @Override // yyds.ᲀᛸᲁᛱ
            public final Object ᲁᲈᲁᛶ(Object obj) {
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        return ((ᛷᛷᛴᛵ) obj).ᲇᛲᛲᛳ;
                    case 1:
                        return ((ᛷᛷᛴᛵ) obj).ᲇᛸᛵᛶ;
                    case 2:
                        return ((ᛷᛷᛴᛵ) obj).ᛶᛴᛵᲁ;
                    default:
                        return (ᛸᲁᲀᲁ) obj;
                }
            }
        };
    }

    public static final boolean ᛱᛸᛷᛸ(int i, ᲇᛷᛳᲀ r11, ᛴᛵᛳᛷ r12, ᲀᛸᛱᲇ r13) {
        ᛴᛵᛳᛷ r14;
        ᛵᲈᛴᛳ r0 = new ᛵᲈᛴᛳ(new ᛴᛵᛳᛷ[16]);
        if (!r12.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitChildren called on an unattached node");
        }
        ᛵᲈᛴᛳ r2 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
        ᲁᛱᛵᲁ r15 = r12.ᛴᛱᛲᛵ;
        ᲁᛱᛵᲁ r3 = r15.ᛷᲈᛸᲀ;
        if (r3 == null) {
            ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r2, r15);
        } else {
            r2.ᲈᛵᲇᛶ(r3);
        }
        while (true) {
            int i2 = r2.ᲁᲈᲁᛶ;
            if (i2 == 0) {
                break;
            }
            ᲁᛱᛵᲁ r16 = (ᲁᛱᛵᲁ) r2.ᛷᲈᛸᲀ(i2 - 1);
            if ((r16.ᛸᛳᛱᛷ & 1024) == 0) {
                ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r2, r16);
            } else {
                while (r16 != null) {
                    if ((r16.ᲁᲈᲁᛶ & 1024) != 0) {
                        ᛵᲈᛴᛳ r6 = null;
                        while (r16 != null) {
                            if (r16 instanceof ᛴᛵᛳᛷ) {
                                ᛴᛵᛳᛷ r17 = (ᛴᛵᛳᛷ) r16;
                                if (r17.ᲁᛵᲀᛵ) {
                                    r0.ᲈᛵᲇᛶ(r17);
                                }
                            } else if ((r16.ᲁᲈᲁᛶ & 1024) != 0 && (r16 instanceof ᛵᛶᛴ)) {
                                int i3 = 0;
                                for (ᲁᛱᛵᲁ r7 = ((ᛵᛶᛴ) r16).ᛵᲇᛴᲇ; r7 != null; r7 = r7.ᛷᲈᛸᲀ) {
                                    if ((r7.ᲁᲈᲁᛶ & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            r16 = r7;
                                        } else {
                                            if (r6 == null) {
                                                r6 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                            }
                                            if (r16 != null) {
                                                r6.ᲈᛵᲇᛶ(r16);
                                                r16 = null;
                                            }
                                            r6.ᲈᛵᲇᛶ(r7);
                                        }
                                    }
                                }
                                if (i3 != 1) {
                                }
                            }
                            r16 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r6);
                        }
                        break;
                    }
                    r16 = r16.ᛷᲈᛸᲀ;
                }
            }
        }
        while (r0.ᲁᲈᲁᛶ != 0 && (r14 = ᲀᛵᛵᲁ(r0, r13, i)) != null) {
            if (r14.ᛲᛶᲀᲀ().ᛶᛴᛵᲁ) {
                return ((Boolean) r11.ᲁᲈᲁᛶ(r14)).booleanValue();
            }
            if (ᛵᛷᛶ(i, r11, r14, r13)) {
                return true;
            }
            r0.ᲀᛵᛵᲁ(r14);
        }
        return false;
    }

    public static final void ᛲᛲᛸᲈ(ᛴᛵᛳᛷ r8, ᛵᲈᛴᛳ r9) {
        if (!r8.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitChildren called on an unattached node");
        }
        ᛵᲈᛴᛳ r0 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
        ᲁᛱᛵᲁ r10 = r8.ᛴᛱᛲᛵ;
        ᲁᛱᛵᲁ r2 = r10.ᛷᲈᛸᲀ;
        if (r2 == null) {
            ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r0, r10);
        } else {
            r0.ᲈᛵᲇᛶ(r2);
        }
        while (true) {
            int i = r0.ᲁᲈᲁᛶ;
            if (i == 0) {
                return;
            }
            ᲁᛱᛵᲁ r11 = (ᲁᛱᛵᲁ) r0.ᛷᲈᛸᲀ(i - 1);
            if ((r11.ᛸᛳᛱᛷ & 1024) == 0) {
                ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r0, r11);
            } else {
                while (r11 != null) {
                    if ((r11.ᲁᲈᲁᛶ & 1024) != 0) {
                        ᛵᲈᛴᛳ r3 = null;
                        while (r11 != null) {
                            if (r11 instanceof ᛴᛵᛳᛷ) {
                                ᛴᛵᛳᛷ r12 = (ᛴᛵᛳᛷ) r11;
                                if (r12.ᲁᛵᲀᛵ && !ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r12).ᛴᛸᲁᛷ) {
                                    if (r12.ᛲᛶᲀᲀ().ᛶᛴᛵᲁ) {
                                        r9.ᲈᛵᲇᛶ(r12);
                                    } else {
                                        ᛲᛲᛸᲈ(r12, r9);
                                    }
                                }
                            } else if ((r11.ᲁᲈᲁᛶ & 1024) != 0 && (r11 instanceof ᛵᛶᛴ)) {
                                int i2 = 0;
                                for (ᲁᛱᛵᲁ r4 = ((ᛵᛶᛴ) r11).ᛵᲇᛴᲇ; r4 != null; r4 = r4.ᛷᲈᛸᲀ) {
                                    if ((r4.ᲁᲈᲁᛶ & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            r11 = r4;
                                        } else {
                                            if (r3 == null) {
                                                r3 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                            }
                                            if (r11 != null) {
                                                r3.ᲈᛵᲇᛶ(r11);
                                                r11 = null;
                                            }
                                            r3.ᲈᛵᲇᛶ(r4);
                                        }
                                    }
                                }
                                if (i2 != 1) {
                                }
                            }
                            r11 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r3);
                        }
                        break;
                    }
                    r11 = r11.ᛷᲈᛸᲀ;
                }
            }
        }
    }

    public static final View ᛲᛴᲁᛷ(View view) {
        if (!view.isAttachedToWindow()) {
            return view;
        }
        int iMin = Math.min(ᲁᲈᛳᛸ(view, 1711867431), ᲁᲈᛳᛸ(view, 1711867434));
        View view2 = view;
        int i = 0;
        View view3 = view2;
        while (view != null) {
            if (i == iMin) {
                if (!(view.getParent() instanceof ViewGroup)) {
                    return view2;
                }
            } else if (ᲁᛵᲀᛵ(view) == null) {
                i++;
                Object obj = ᛴᛵᲈᛷ.ᲁᲈᲁᛶ(view);
                View view4 = view2;
                view2 = view;
                view = obj instanceof View ? (View) obj : null;
                view3 = view4;
            }
            return view;
        }
        return view3;
    }

    public static final boolean ᛴᛱᛲᛵ(int i, ᲀᛸᛱᲇ r3, ᲀᛸᛱᲇ r4) {
        if (i == 3 || i == 4) {
            if (r3.ᛸᛲᛵᲁ > r4.ᲈᛵᲇᛶ && r3.ᲈᛵᲇᛶ < r4.ᛸᛲᛵᲁ) {
                return true;
            }
        } else {
            if (i != 5 && i != 6) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This function should only be used for 2-D focus search");
                return false;
            }
            if (r3.ᲇᛲᛲᛳ > r4.ᛶᛴᛵᲁ && r3.ᛶᛴᛵᲁ < r4.ᲇᛲᛲᛳ) {
                return true;
            }
        }
        return false;
    }

    public static final boolean ᛵᛷᛶ(int i, ᲇᛷᛳᲀ r1, ᛴᛵᛳᛷ r2, ᲀᛸᛱᲇ r3) {
        if (ᛱᛸᛷᛸ(i, r1, r2, r3)) {
            return true;
        }
        ((ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(r2).getFocusOwner()).ᛴᛱᛲᛵ();
        ᛸᲁᛴᛵ.ᲁᛱᲀᲈ(r2);
        return false;
    }

    public static final Boolean ᛵᛸᛵᛴ(int i, ᲇᛷᛳᲀ r8, ᛴᛵᛳᛷ r9, ᲀᛸᛱᲇ r10) {
        int iOrdinal = r9.ᛷᛵᲈᛱ().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ᛴᛵᛳᛷ r0 = ᛷᛴᛱᲀ.ᛲᛴᲁᛷ(r9);
                if (r0 == null) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ActiveParent must have a focusedChild");
                    return null;
                }
                int iOrdinal2 = r0.ᛷᛵᲈᛱ().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean bool = ᛵᛸᛵᛴ(i, r8, r0, r10);
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(bool, Boolean.FALSE)) {
                            return bool;
                        }
                        if (r10 == null) {
                            if (r0.ᛷᛵᲈᛱ() != ᲇᛸᲇᲁ.ᛲᛲᛸᲈ) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Searching for active node in inactive hierarchy");
                                return null;
                            }
                            ᛴᛵᛳᛷ r11 = ᛷᛴᛱᲀ.ᲁᲈᛳᛸ(r0);
                            if (r11 == null) {
                                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ActiveParent must have a focusedChild");
                                return null;
                            }
                            r10 = ᛷᛴᛱᲀ.ᛶᛲᲁᲀ(r11);
                        }
                        return Boolean.valueOf(ᛵᛷᛶ(i, r8, r9, r10));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return null;
                        }
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("ActiveParent must have a focusedChild");
                        return null;
                    }
                }
                if (r10 == null) {
                    r10 = ᛷᛴᛱᲀ.ᛶᛲᲁᲀ(r0);
                }
                return Boolean.valueOf(ᛵᛷᛶ(i, r8, r9, r10));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return null;
                }
                if (r9.ᛲᛶᲀᲀ().ᛶᛴᛵᲁ) {
                    return (Boolean) r8.ᲁᲈᲁᛶ(r9);
                }
                return r10 == null ? Boolean.valueOf(ᛷᲈᛸᲀ(r9, i, r8)) : Boolean.valueOf(ᛱᛸᛷᛸ(i, r8, r9, r10));
            }
        }
        return Boolean.valueOf(ᛷᲈᛸᲀ(r9, i, r8));
    }

    public static final long ᛶᛱᛳᛸ(int i, ᲀᛸᛱᲇ r14, ᲀᛸᛱᲇ r15) {
        float f;
        float f2;
        float f3 = r15.ᲈᛵᲇᛶ;
        float f4 = r15.ᛸᛲᛵᲁ;
        float f5 = r15.ᛶᛴᛵᲁ;
        float f6 = r15.ᲇᛲᛲᛳ;
        if (i == 3) {
            f = r14.ᛶᛴᛵᲁ - f6;
        } else if (i == 4) {
            f = f5 - r14.ᲇᛲᛲᛳ;
        } else if (i == 5) {
            f = r14.ᲈᛵᲇᛶ - f4;
        } else {
            if (i != 6) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = f3 - r14.ᛸᛲᛵᲁ;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        long j = (long) f;
        if (i == 3 || i == 4) {
            float f7 = r14.ᲈᛵᲇᛶ;
            f2 = (((r14.ᛸᛲᛵᲁ - f7) / 2.0f) + f7) - (((f4 - f3) / 2.0f) + f3);
        } else {
            if (i != 5 && i != 6) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This function should only be used for 2-D focus search");
                return 0L;
            }
            float f8 = r14.ᛶᛴᛵᲁ;
            f2 = (((r14.ᲇᛲᛲᛳ - f8) / 2.0f) + f8) - (((f6 - f5) / 2.0f) + f5);
        }
        long j2 = (long) f2;
        return (j2 * j2) + (13 * j * j);
    }

    public static final int ᛶᛲᲁᲀ(int i, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int i4 = ᛸᲁᛴᛵ.ᲀᛵᛵᲁ(((ᛷᲈᲀᛳ) arrayList.get(i3)).ᲈᛵᲇᛶ, i);
            if (i4 < 0) {
                i2 = i3 + 1;
            } else {
                if (i4 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final void ᛶᛴᛵᲁ(ᛶᲁᛵᛸ r7, ᲀᛸᲁᛱ r8, ᛶᲁᲀᲁ r9, int i) {
        r9.ᲇᛳᛸᛱ(-932836462);
        int i2 = (r9.ᲁᲈᲁᛶ(r8) ? 32 : 16) | i;
        if (r9.ᛶᛵ(i2 & 1, (i2 & 19) != 18)) {
            ᛶᲁᛵᛸ r0 = ᲀᛷᛷᛱ.ᛵᛷᛶ(r7, r8);
            ᛴᲀᲀᛱ r1 = ᛴᲀᲀᛱ.ᛴᛱᛲᛵ;
            int iHashCode = Long.hashCode(r9.ᛶᛷᛷᛶ);
            ᛶᲁᛵᛸ r2 = ᛳᛴᛱᛸ.ᲈᛶᛱᛳ(r9, r0);
            ᲁᲁᛶ r4 = r9.ᲁᲈᛳᛸ();
            ᛲᲈᲁᲇ.ᲇᛲᛲᛳ.getClass();
            ᛸᛴᲁᛱ r5 = ᛲᛵᛶᲇ.ᲈᛵᲇᛶ;
            r9.ᛷᲇᛲᛷ();
            if (r9.ᛸᛲᲁᲀ) {
                r9.ᛷᲈᛸᲀ(r5);
            } else {
                r9.ᛳᛵᲀᛶ();
            }
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r1, ᛲᛵᛶᲇ.ᲇᛸᛵᛶ, r9);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r4, ᛲᛵᛶᲇ.ᛸᛲᛵᲁ, r9);
            ᛱᛶᲀᲁ.ᛳᲈᲁᛲ(r9, ᛲᛵᛶᲇ.ᛲᛲᛸᲈ);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(r2, ᛲᛵᛶᲇ.ᲇᛲᛲᛳ, r9);
            ᛱᛶᲀᲁ.ᛲᲀᛳᛶ(Integer.valueOf(iHashCode), ᛲᛵᛶᲇ.ᛴᛱᛲᛵ, r9);
            r9.ᲇᲈᛱᛵ(true);
        } else {
            r9.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r10 = r9.ᛸᛳᛶᲁ();
        if (r10 != null) {
            r10.ᛸᛲᛵᲁ = new ᛲᲀᛳᛶ((byte) 4, i, r7, r8);
        }
    }

    public static void ᛶᲈᛸ(MainActivity mainActivity, SharedPreferences sharedPreferences, Boolean bool) {
        Object obj;
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        if (sharedPreferences.contains("disabled")) {
            List list = MainActivity.ᛴᛸᲁᛷ;
            mainActivity.ᛶᛱᛳᛸ("disabled", null);
            ᛲᲀᛳᛶ(mainActivity);
            return;
        }
        if (bool.equals(Boolean.TRUE)) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove("privacy_agreement");
            editorEdit.apply();
        }
        if (sharedPreferences.contains("privacy_agreement")) {
            List list2 = MainActivity.ᛴᛸᲁᛷ;
            mainActivity.ᛶᛱᛳᛸ("privacy_agreement", null);
            if (Math.abs(System.currentTimeMillis() - sharedPreferences.getLong("privacy_agreement_time", 0L)) <= 2592000000L) {
                return;
            }
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.remove("privacy_agreement");
            editorEdit2.apply();
        }
        byte b = 1;
        byte b2 = 0;
        try {
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(mainActivity.getPackageName(), "com.ss.android.ugc.aweme.yyds")) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            SigningInfo signingInfo = mainActivity.getPackageManager().getPackageInfo(mainActivity.getPackageName(), 134217728).signingInfo;
            Signature[] apkContentsSigners = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
            if (apkContentsSigners == null) {
                apkContentsSigners = new Signature[0];
            }
            if (apkContentsSigners.length != 1) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            obj = ᲁᲇᲁᲈ.ᛲᲁᛷᛶ(MessageDigest.getInstance("SHA-256").digest(((Signature) ᲁᲇᲁᲈ.ᲈᛴᛸᲀ(apkContentsSigners)).toByteArray()), ":", new ᛱᲇᲇᲀ((byte) 3));
            if (obj instanceof ᛴᲇᛴᛶ) {
                obj = "";
            }
            if (!ᲁᲇᲁᲈ.ᛲᲁᛷᛶ(MessageDigest.getInstance("MD5").digest(((String) obj).getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ)), "", new ᲈᛷᛵᛷ(b2)).equals("bb50b81ef7091ca50b8a3983fb76a903")) {
                mainActivity.ᛶᛱᛳᛸ("模块签名不匹配，已停止初始化", null);
                return;
            }
            View viewInflate = LayoutInflater.from(mainActivity).inflate(1712062630, (ViewGroup) null, false);
            int i = 1711866093;
            Button button = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866093);
            if (button != null) {
                i = 1711866098;
                Button button2 = (Button) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866098);
                if (button2 != null) {
                    i = 1711866382;
                    EditText editText = (EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866382);
                    if (editText != null) {
                        i = 1711866816;
                        if (((ScrollView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866816)) != null) {
                            LinearLayout linearLayout = (LinearLayout) viewInflate;
                            ᲁᛴᛱᛵ r7 = new ᲁᛴᛱᛵ(linearLayout, button, button2, editText);
                            AlertDialog alertDialogCreate = new AlertDialog.Builder(mainActivity, 1712259276).setView(linearLayout).create();
                            alertDialogCreate.setCancelable(false);
                            Window window = alertDialogCreate.getWindow();
                            if (window != null) {
                                window.setBackgroundDrawableResource(R.color.transparent);
                            }
                            alertDialogCreate.setOnShowListener(new ᛴᛸᛳᛵ(alertDialogCreate, b));
                            alertDialogCreate.setOnDismissListener(new ᛴᛶᛱᲁ(alertDialogCreate, (byte) 1));
                            alertDialogCreate.show();
                            float f = mainActivity.getResources().getDisplayMetrics().density;
                            WindowManager windowManager = (WindowManager) mainActivity.getSystemService(WindowManager.class);
                            if (windowManager != null && (currentWindowMetrics = windowManager.getCurrentWindowMetrics()) != null && (bounds = currentWindowMetrics.getBounds()) != null) {
                                int iHeight = bounds.height() - ((int) ((48.0f * f) + 0.5f));
                                int i2 = (int) ((680.0f * f) + 0.5f);
                                if (iHeight > i2) {
                                    iHeight = i2;
                                }
                                int i3 = (int) ((320.0f * f) + 0.5f);
                                if (iHeight < i3) {
                                    iHeight = i3;
                                }
                                Window window2 = alertDialogCreate.getWindow();
                                if (window2 != null) {
                                    window2.setLayout(-2, iHeight);
                                }
                            }
                            ᛷᛷᛳᛸ r11 = new ᛷᛷᛳᛸ();
                            r11.ᛴᛱᛲᛵ = 45;
                            ᛶᲀᛳᛲ r12 = new ᛶᲀᛳᛲ();
                            editText.setLongClickable(false);
                            editText.setTextIsSelectable(false);
                            editText.setCustomInsertionActionModeCallback(new ᛳᛴᛴᛸ((byte) 0));
                            editText.setCustomSelectionActionModeCallback(new ᛳᛴᛴᛸ((byte) 1));
                            editText.setOnKeyListener(new ᲀᲀᛷᛱ());
                            button.setOnClickListener(new ᲈᛶᛱᛳ(mainActivity, r12, alertDialogCreate));
                            button2.setEnabled(false);
                            button2.setText("朕同意 (" + r11.ᛴᛱᛲᛵ + ')');
                            r12.ᛴᛱᛲᛵ = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛳᲁᛱᲀ(r11, r7, null, (byte) 0));
                            button2.setOnClickListener(new ᲇᛴᲁᛸ(r7, "免费模块我承诺不倒卖我承诺不在国内传播我承诺不用于商业用途及非法用途我承诺不截图炫耀", mainActivity, r12, alertDialogCreate, sharedPreferences));
                            return;
                        }
                    }
                }
            }
            ᛱᛶᲁᛸ.ᛶᛲᲁᲀ("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
    }

    public static final boolean ᛷᲈᛸᲀ(ᛴᛵᛳᛷ r4, int i, ᲀᛸᲁᛱ r6) {
        ᲀᛸᛱᲇ r1;
        ᛵᲈᛴᛳ r0 = new ᛵᲈᛴᛳ(new ᛴᛵᛳᛷ[16]);
        ᛲᛲᛸᲈ(r4, r0);
        int i2 = r0.ᲁᲈᲁᛶ;
        if (i2 <= 1) {
            ᛴᛵᛳᛷ r5 = (ᛴᛵᛳᛷ) (i2 == 0 ? null : r0.ᛴᛱᛲᛵ[0]);
            if (r5 != null) {
                return ((Boolean) r6.ᲁᲈᲁᛶ(r5)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                ᲀᛸᛱᲇ r7 = ᛷᛴᛱᲀ.ᛶᛲᲁᲀ(r4);
                float f = r7.ᛶᛴᛵᲁ;
                float f2 = r7.ᲈᛵᲇᛶ;
                r1 = new ᲀᛸᛱᲇ(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This function should only be used for 2-D focus search");
                    return false;
                }
                ᲀᛸᛱᲇ r8 = ᛷᛴᛱᲀ.ᛶᛲᲁᲀ(r4);
                float f3 = r8.ᲇᛲᛲᛳ;
                float f4 = r8.ᛸᛲᛵᲁ;
                r1 = new ᲀᛸᛱᲇ(f3, f4, f3, f4);
            }
            ᛴᛵᛳᛷ r9 = ᲀᛵᛵᲁ(r0, r1, i);
            if (r9 != null) {
                return ((Boolean) r6.ᲁᲈᲁᛶ(r9)).booleanValue();
            }
        }
        return false;
    }

    public static ᛸᛶᲇᲇ ᛸᛲᛵᲁ() {
        return new ᛸᛶᲇᲇ(null);
    }

    public static final ᲇᲇᲈᲀ ᛸᛳᛶᲁ(View view) {
        while (view != null) {
            Object tag = view.getTag(1711867434);
            ᲇᲇᲈᲀ r1 = tag instanceof ᲇᲇᲈᲀ ? (ᲇᲇᲈᲀ) tag : null;
            if (r1 != null) {
                return r1;
            }
            Object obj = ᛴᛵᲈᛷ.ᲁᲈᲁᛶ(view);
            view = obj instanceof View ? (View) obj : null;
        }
        return null;
    }

    public static final boolean ᛸᛴᲈᛳ(ᲀᛸᛱᲇ r2, ᲀᛸᛱᲇ r3, ᲀᛸᛱᲇ r4, int i) {
        if (!ᲈᛴᛱᲇ(i, r2, r4)) {
            return false;
        }
        if (!ᲈᛴᛱᲇ(i, r3, r4) || ᲇᛸᛵᛶ(r4, r2, r3, i)) {
            return true;
        }
        return !ᲇᛸᛵᛶ(r4, r3, r2, i) && ᛶᛱᛳᛸ(i, r4, r2) < ᛶᛱᛳᛸ(i, r4, r3);
    }

    public static final ᛴᛵᛳᛷ ᲀᛵᛵᲁ(ᛵᲈᛴᛳ r7, ᲀᛸᛱᲇ r8, int i) {
        ᲀᛸᛱᲇ r0;
        ᛴᛵᛳᛷ r1 = null;
        if (i == 3) {
            r0 = r8.ᲇᛲᛲᛳ((r8.ᲇᛲᛲᛳ - r8.ᛶᛴᛵᲁ) + 1.0f, 0.0f);
        } else if (i == 4) {
            r0 = r8.ᲇᛲᛲᛳ(-((r8.ᲇᛲᛲᛳ - r8.ᛶᛴᛵᲁ) + 1.0f), 0.0f);
        } else if (i == 5) {
            r0 = r8.ᲇᛲᛲᛳ(0.0f, (r8.ᛸᛲᛵᲁ - r8.ᲈᛵᲇᛶ) + 1.0f);
        } else {
            if (i != 6) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This function should only be used for 2-D focus search");
                return null;
            }
            r0 = r8.ᲇᛲᛲᛳ(0.0f, -((r8.ᛸᛲᛵᲁ - r8.ᲈᛵᲇᛶ) + 1.0f));
        }
        Object[] objArr = r7.ᛴᛱᛲᛵ;
        int i2 = r7.ᲁᲈᲁᛶ;
        for (int i3 = 0; i3 < i2; i3++) {
            ᛴᛵᛳᛷ r4 = (ᛴᛵᛳᛷ) objArr[i3];
            if (ᛷᛴᛱᲀ.ᲈᛴᛱᲇ(r4)) {
                ᲀᛸᛱᲇ r5 = ᛷᛴᛱᲀ.ᛶᛲᲁᲀ(r4);
                if (ᛸᛴᲈᛳ(r5, r0, r8, i)) {
                    r1 = r4;
                    r0 = r5;
                }
            }
        }
        return r1;
    }

    public static final ᛶᲁᛵᛸ ᲁᛱᲀᲈ(ᛶᲁᛵᛸ r1, ᲀᛸᲁᛱ r2) {
        return r1.ᲇᛲᛲᛳ(new ᛱᛴᛲᲁ(r2));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    public static final List ᲁᛱᲇᛳ(ᛳᲀᲈᛵ r9, int i, int i2) {
        ᲇᲀᛶᛲ r7;
        boolean z;
        LinkedHashMap linkedHashMap = r9.ᲈᛵᲇᛶ;
        if (i == i2) {
            return ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        boolean z2 = i2 > i;
        ArrayList arrayList = new ArrayList();
        do {
            if (z2) {
                if (i >= i2) {
                    return arrayList;
                }
                TreeMap treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                if (treeMap != null) {
                    r7 = new ᲇᲀᛶᛲ(treeMap, treeMap.descendingKeySet());
                } else {
                    r7 = null;
                }
            } else {
                if (i <= i2) {
                    return arrayList;
                }
                TreeMap treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i));
                if (treeMap2 == null) {
                    r7 = null;
                } else {
                    r7 = new ᲇᲀᛶᛲ(treeMap2, treeMap2.keySet());
                }
            }
            if (r7 == null) {
                break;
            }
            Map map = (Map) r7.ᛴᛱᛲᛵ;
            Iterator it = ((Iterable) r7.ᛲᛲᛸᲈ).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                int iIntValue = ((Number) it.next()).intValue();
                if (!z2) {
                    if (i2 <= iIntValue && iIntValue < i) {
                        arrayList.add(map.get(Integer.valueOf(iIntValue)));
                        z = true;
                        i = iIntValue;
                        break;
                        break;
                    }
                } else if (i + 1 <= iIntValue && iIntValue <= i2) {
                    arrayList.add(map.get(Integer.valueOf(iIntValue)));
                    z = true;
                    i = iIntValue;
                    break;
                }
            }
        } while (z);
        return null;
    }

    public static final void ᲁᛵᛵᛶ(ᛱᛵᲇᛱ r2, int i, Object obj) {
        int i2 = r2.ᛲᛲᛸᲈ(i);
        Object[] objArr = r2.ᲇᛲᛲᛳ;
        Object obj2 = objArr[i2];
        objArr[i2] = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        if (obj == obj2) {
            return;
        }
        ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Slot table is out of sync (expected " + obj + ", got " + obj2 + ')');
    }

    public static final ᛵᲀᛴᲁ ᲁᛵᲀᛵ(View view) {
        Object tag = view.getTag(1711865964);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (ᛵᲀᛴᲁ) weakReference.get();
        }
        return null;
    }

    public static final int ᲁᲈᛳᛸ(View view, int i) {
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        Object obj = null;
        while (view != null) {
            Object tag = view.getTag(i);
            if (tag != null) {
                if (obj != null) {
                    if (!tag.equals(obj)) {
                        break;
                    }
                } else {
                    obj = tag;
                }
                i3 = i2;
            }
            i2++;
            Object obj2 = ᛴᛵᲈᛷ.ᲁᲈᲁᛶ(view);
            view = obj2 instanceof View ? (View) obj2 : null;
        }
        return i3;
    }

    public static final void ᲁᲈᲁᛶ(ᲁᛳᲁᛵ r3, ArrayList arrayList, int i) {
        boolean z = r3.ᲁᲈᛳᛸ(i);
        int[] iArr = r3.ᲈᛵᲇᛶ;
        if (z) {
            arrayList.add(r3.ᲁᛱᲇᛳ(i));
            return;
        }
        int i2 = iArr[(i * 5) + 3] + i;
        for (int i3 = i + 1; i3 < i2; i3 += iArr[(i3 * 5) + 3]) {
            ᲁᲈᲁᛶ(r3, arrayList, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062 A[LOOP:0: B:4:0x000d->B:34:0x0062, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0065 A[EDGE_INSN: B:42:0x0065->B:35:0x0065 BREAK  A[LOOP:0: B:4:0x000d->B:34:0x0062], SYNTHETIC] */
    public static final ᛵᛲᛸ ᲇᛲᛲᛳ(ᲀᛷᲈᲁ r8, boolean z) {
        ᲁᛱᛵᲁ r0 = (ᲁᛱᛵᲁ) r8.ᛶᲈᛸ.ᛷᲈᛸᲀ;
        Object obj = null;
        if ((r0.ᛸᛳᛱᛷ & 8) != 0) {
            loop0: while (r0 != null) {
                if ((r0.ᲁᲈᲁᛶ & 8) == 0) {
                    if ((r0.ᛸᛳᛱᛷ & 8) != 0) {
                        break;
                        break;
                    }
                    r0 = r0.ᛷᲈᛸᲀ;
                } else {
                    ᲁᛱᛵᲁ r1 = r0;
                    ᛵᲈᛴᛳ r3 = null;
                    while (r1 != null) {
                        if (r1 instanceof ᲇᛲᛳᛷ) {
                            obj = r1;
                            break loop0;
                        }
                        if ((r1.ᲁᲈᲁᛶ & 8) != 0 && (r1 instanceof ᛵᛶᛴ)) {
                            int i = 0;
                            for (ᲁᛱᛵᲁ r4 = ((ᛵᛶᛴ) r1).ᛵᲇᛴᲇ; r4 != null; r4 = r4.ᛷᲈᛸᲀ) {
                                if ((r4.ᲁᲈᲁᛶ & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        r1 = r4;
                                    } else {
                                        if (r3 == null) {
                                            r3 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                        }
                                        if (r1 != null) {
                                            r3.ᲈᛵᲇᛶ(r1);
                                            r1 = null;
                                        }
                                        r3.ᲈᛵᲇᛶ(r4);
                                    }
                                }
                            }
                            if (i != 1) {
                            }
                        }
                        r1 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r3);
                    }
                    if ((r0.ᛸᛳᛱᛷ & 8) != 0) {
                        break;
                    }
                    r0 = r0.ᛷᲈᛸᲀ;
                }
            }
        }
        ᲁᛱᛵᲁ r2 = ((ᲁᛱᛵᲁ) ((ᲇᛲᛳᛷ) obj)).ᛴᛱᛲᛵ;
        ᛵᲁᛲᲇ r5 = r8.ᛵᲇᛴᲇ();
        if (r5 == null) {
            r5 = new ᛵᲁᛲᲇ();
        }
        return new ᛵᛲᛸ(r2, z, r8, r5);
    }

    public static final boolean ᲇᛸᛵᛶ(ᲀᛸᛱᲇ r18, ᲀᛸᛱᲇ r19, ᲀᛸᛱᲇ r20, int i) {
        float f;
        float f2;
        boolean z = ᛴᛱᛲᛵ(i, r20, r18);
        float f3 = r20.ᲈᛵᲇᛶ;
        float f4 = r20.ᛸᛲᛵᲁ;
        float f5 = r20.ᛶᛴᛵᲁ;
        float f6 = r20.ᲇᛲᛲᛳ;
        float f7 = r18.ᛸᛲᛵᲁ;
        float f8 = r18.ᲈᛵᲇᛶ;
        float f9 = r18.ᲇᛲᛲᛳ;
        float f10 = r18.ᛶᛴᛵᲁ;
        if (!z && ᛴᛱᛲᛵ(i, r19, r18)) {
            if (i == 3) {
                if (f10 < f6) {
                    return true;
                }
            } else if (i == 4) {
                if (f9 > f5) {
                    return true;
                }
            } else if (i == 5) {
                if (f8 < f4) {
                    return true;
                }
            } else if (i != 6) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This function should only be used for 2-D focus search");
            } else if (f7 > f3) {
                return true;
            }
            if (i == 3 || i == 4) {
                return true;
            }
            if (i == 3) {
                f = f10 - r19.ᲇᛲᛲᛳ;
            } else if (i == 4) {
                f = r19.ᛶᛴᛵᲁ - f9;
            } else if (i == 5) {
                f = f8 - r19.ᛸᛲᛵᲁ;
            } else {
                if (i != 6) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This function should only be used for 2-D focus search");
                    return false;
                }
                f = r19.ᲈᛵᲇᛶ - f7;
            }
            if (f < 0.0f) {
                f = 0.0f;
            }
            if (i == 3) {
                f2 = f10 - f5;
            } else if (i == 4) {
                f2 = f6 - f9;
            } else if (i == 5) {
                f2 = f8 - f3;
            } else {
                if (i != 6) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This function should only be used for 2-D focus search");
                    return false;
                }
                f2 = f4 - f7;
            }
            if (f2 < 1.0f) {
                f2 = 1.0f;
            }
            if (f < f2) {
                return true;
            }
        }
        return false;
    }

    public static final void ᲇᲀᛴᛸ(ArrayList arrayList, int i, int i2) {
        int i3 = ᛶᛲᲁᲀ(i, arrayList);
        if (i3 < 0) {
            i3 = -(i3 + 1);
        }
        while (i3 < arrayList.size() && ((ᛷᲈᲀᛳ) arrayList.get(i3)).ᲈᛵᲇᛶ < i2) {
        }
    }

    public static LayoutInflater ᲇᲈᛱᛵ(Context context) {
        Context context2 = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ();
        if (context2 != null) {
            context = context2;
        }
        return ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context);
    }

    public static final boolean ᲈᛴᛱᲇ(int i, ᲀᛸᛱᲇ r6, ᲀᛸᛱᲇ r7) {
        float f = r6.ᲈᛵᲇᛶ;
        float f2 = r6.ᛸᛲᛵᲁ;
        float f3 = r6.ᛶᛴᛵᲁ;
        float f4 = r6.ᲇᛲᛲᛳ;
        if (i == 3) {
            float f5 = r7.ᲇᛲᛲᛳ;
            float f6 = r7.ᛶᛴᛵᲁ;
            if ((f5 > f4 || f6 >= f4) && f6 > f3) {
                return true;
            }
        } else if (i == 4) {
            float f7 = r7.ᛶᛴᛵᲁ;
            float f8 = r7.ᲇᛲᛲᛳ;
            if ((f7 < f3 || f8 <= f3) && f8 < f4) {
                return true;
            }
        } else if (i == 5) {
            float f9 = r7.ᛸᛲᛵᲁ;
            float f10 = r7.ᲈᛵᲇᛶ;
            if ((f9 > f2 || f10 >= f2) && f10 > f) {
                return true;
            }
        } else {
            if (i != 6) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("This function should only be used for 2-D focus search");
                return false;
            }
            float f11 = r7.ᲈᛵᲇᛶ;
            float f12 = r7.ᛸᛲᛵᲁ;
            if ((f11 < f || f12 <= f) && f12 < f2) {
                return true;
            }
        }
        return false;
    }

    public static ᛱᲁᛲᛱ ᲈᛵᲇᛶ(String str, ᛵᛶᲀᛶ r8, long j, ᛷᛲᛴᲇ r11, ᲈᲁᛶ r12, int i) {
        ᛶᛳᛲᲇ r3 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        return new ᛱᲁᛲᛱ(new ᛴᛶᛳᲈ(str, r8, r3, r3, r12, r11), i, 1, j);
    }

    public static void ᲈᛶᛱᛳ(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
        }
    }

    public abstract void ᛳᲈᲁᛲ();

    public abstract InputFilter[] ᛵᲇᛴᲇ(InputFilter[] inputFilterArr);

    public abstract void ᲀᲈᛳᲁ(boolean z);

    public abstract void ᲇᛵᲀᛷ(boolean z);

    public abstract void ᲇᲈᛷᲈ();

    public static void ᛲᲀᛳᛶ(Context context) {
        Object obj;
        Uri uriFromParts = Uri.fromParts("package", "com.ss.android.ugc.aweme.yyds", null);
        Intent intent = new Intent("android.intent.action.DELETE", uriFromParts);
        boolean z = context instanceof Activity;
        if (!z) {
            intent.addFlags(268435456);
        }
        try {
            context.startActivity(intent);
            obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        if (ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj) != null) {
            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", uriFromParts);
            if (!z) {
                intent2.addFlags(268435456);
            }
            try {
                context.startActivity(intent2);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ᛱᲈᲁᲀ ᛸᛳᛱᛷ(Activity activity, ViewGroup viewGroup) {
        boolean z;
        boolean z2;
        boolean z3;
        ᲀᛶᲁᲈ r11;
        ᛴᛶᛲᛲ r0;
        Object obj;
        Object obj2;
        ᛷᲇᛴᛱ r6;
        ᛷᲇᛴᛱ r7;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9 = activity instanceof ᛴᛶᛲᛲ;
        if (!z9 && ᛳᲁᛲᲁ.ᛶᛲᲁᲀ(viewGroup) == null) {
            z = false;
        } else {
            z = true;
        }
        boolean z10 = activity instanceof ᛷᛵᲇᲁ;
        if (!z10 && ᛳᛴᛱᛸ.ᛸᛳᛱᛷ(viewGroup) == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z11 = activity instanceof ᲇᲇᲈᲀ;
        if (!z11 && ᛸᛳᛶᲁ(viewGroup) == null) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z && z2 && z3) {
            r11 = null;
        } else {
            r11 = new ᲀᛶᲁᲈ();
        }
        if (r11 != null) {
            ᲇᛱᛳᛶ r4 = r11.ᛲᛲᛸᲈ;
            ((ᲇᲀᛲᛱ) r4.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ();
            r4.ᲁᛳᛵᲀ(null);
            ᲀᲇᛷᛶ r5 = r11.ᛴᛱᛲᛵ;
            r5.ᛸᛲᛵᲁ(ᛶᛴᛳᛲ.ON_CREATE);
            r5.ᛸᛲᛵᲁ(ᛶᛴᛳᛲ.ON_START);
            r5.ᛸᛲᛵᲁ(ᛶᛴᛳᛲ.ON_RESUME);
        }
        ᛴᛶᛲᛲ r8 = ᛳᲁᛲᲁ.ᛶᛲᲁᲀ(viewGroup);
        ᛷᛵᲇᲁ r9 = ᛳᛴᛱᛸ.ᛸᛳᛱᛷ(viewGroup);
        Object obj3 = ᛸᛳᛶᲁ(viewGroup);
        ᛷᲇᛴᛱ r10 = ᛳᛱᛶᛸ.ᲁᛱᲇᛳ(viewGroup);
        if (r8 == null) {
            if (r11 != null) {
                r0 = r11;
            } else if (z9) {
                r0 = (ᛴᛶᛲᛲ) activity;
            } else {
                r0 = null;
            }
        } else {
            r0 = r8;
        }
        if (r9 == null) {
            if (r11 != null) {
                obj = r11;
            } else if (z10) {
                obj = (ᛷᛵᲇᲁ) activity;
            } else {
                obj = null;
            }
        } else {
            obj = r9;
        }
        if (obj3 == null) {
            if (r11 != null) {
                obj2 = r11;
            } else if (z11) {
                obj2 = (ᲇᲇᲈᲀ) activity;
            } else {
                obj2 = null;
            }
        } else {
            obj2 = obj3;
        }
        if (r10 == null) {
            r7 = new ᛷᲇᛴᛱ();
            r6 = r7;
        } else {
            r6 = null;
            r7 = r10;
        }
        if (r8 == null) {
            viewGroup.setTag(1711867431, r0);
        }
        if (r9 == 0) {
            viewGroup.setTag(1711867435, obj);
        }
        if (obj3 == null) {
            viewGroup.setTag(1711867434, obj2);
        }
        if (r10 == null) {
            viewGroup.setTag(1711867432, r7);
        }
        ᛴᛶᛲᛲ r2 = r0;
        if (r2 != null) {
            if (obj != null) {
                if (obj2 != null) {
                    if (r8 == null) {
                        z4 = false;
                        z5 = true;
                    } else {
                        z4 = false;
                        z5 = false;
                    }
                    if (r9 == null) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (obj3 == null) {
                        z7 = true;
                    } else {
                        z7 = z4;
                    }
                    if (r10 == null) {
                        z8 = true;
                    } else {
                        z8 = z4;
                    }
                    return new ᛱᲈᲁᲀ(r11, new ᛴᛳᛵᛲ(viewGroup, r2, obj, obj2, r7, r6, z5, z6, z7, z8));
                }
                ᛶᲀᲁᛲ.ᲇᛸᛵᛶ("Required value was null.");
                return null;
            }
            ᛶᲀᲁᛲ.ᲇᛸᛵᛶ("Required value was null.");
            return null;
        }
        ᛶᲀᲁᛲ.ᲇᛸᛵᛶ("Required value was null.");
        return null;
    }
}

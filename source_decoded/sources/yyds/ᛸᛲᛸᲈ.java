package yyds;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᛲᛸᲈ {
    public short ᛴᛱᛲᛵ;
    public ᲁᛱᛱᛲ ᛶᛴᛵᲁ;
    public byte ᛸᛲᛵᲁ;
    public byte ᲇᛲᛲᛳ;
    public short ᲇᛸᛵᛶ;
    public ArrayList ᲈᛵᲇᛶ;

    public static void ᲈᛵᲇᛶ(ᛳᛵᲁᲈ r2) {
        int i = r2.ᛸᛳᛱᛷ;
        if (r2.ᛲᛲᛸᲈ() || (i & 4) != 0) {
            return;
        }
        r2.ᲈᛵᲇᛶ();
    }

    public abstract boolean ᛴᛱᛲᛵ();

    public abstract boolean ᛶᛴᛵᲁ(ᛳᛵᲁᲈ r1, ᛳᛵᲁᲈ r2, ᛸᛸᛳᛶ r3, ᛸᛸᛳᛶ r4);

    public abstract void ᛸᛲᛵᲁ(ᛳᛵᲁᲈ r1);

    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x0072, please report this as an issue */
    public final void ᲇᛲᛲᛳ(ᛳᛵᲁᲈ r10) {
        ᲁᛱᛱᛲ r9 = this.ᛶᛴᛵᲁ;
        if (r9 != null) {
            ᛶᲇᛸᛵ r11 = r9.ᛶᛴᛵᲁ;
            boolean z = true;
            r10.ᛲᛴᲁᛷ(true);
            View view = r10.ᛶᛴᛵᲁ;
            if (r10.ᛲᛲᛸᲈ != null && r10.ᲁᲈᲁᛶ == null) {
                r10.ᛲᛲᛸᲈ = null;
            }
            r10.ᲁᲈᲁᛶ = null;
            if ((r10.ᛸᛳᛱᛷ & 16) == 0) {
                ᛴᲁᛲᛱ r2 = r11.ᲁᲈᲁᛶ;
                r11.ᲈᛵᛷᛶ();
                ᛷᛴᛸ r3 = r11.ᛷᲈᛸᲀ;
                ᛱᛴᛳᛴ r4 = r3.ᲈᛵᲇᛶ;
                ᲁᛱᛱᛲ r5 = r3.ᛶᛴᛵᲁ;
                byte b = r3.ᛸᛲᛵᲁ;
                if (b != 1) {
                    if (b == 2) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot call removeViewIfHidden within removeViewIfHidden");
                        return;
                    }
                    try {
                        r3.ᛸᛲᛵᲁ = (byte) 2;
                        int iIndexOfChild = r5.ᛶᛴᛵᲁ.indexOfChild(view);
                        if (iIndexOfChild == -1) {
                            r3.ᲀᛵᛵᲁ(view);
                        } else if (r4.ᛸᛲᛵᲁ(iIndexOfChild)) {
                            r4.ᛲᛲᛸᲈ(iIndexOfChild);
                            r3.ᲀᛵᛵᲁ(view);
                            r5.ᲇᛲᛲᛳ(iIndexOfChild);
                        } else {
                            r3.ᛸᛲᛵᲁ = (byte) 0;
                        }
                        r3.ᛸᛲᛵᲁ = (byte) 0;
                        if (z) {
                            ᛳᛵᲁᲈ r6 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
                            r2.ᲁᲈᛳᛸ(r6);
                            r2.ᛸᛳᛱᛷ(r6);
                            if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                                Log.d("RecyclerView", "after removing animated view: " + view + ", " + r11);
                            }
                        }
                        r11.ᛸᛷᛶᛳ(!z);
                        if (z && r10.ᛷᲈᛸᲀ()) {
                            r11.removeDetachedView(view, false);
                            return;
                        }
                    } catch (Throwable th) {
                        r3.ᛸᛲᛵᲁ = (byte) 0;
                        throw th;
                    }
                }
                if (r3.ᲇᛸᛵᛶ != view) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot call removeViewIfHidden within removeView(At) for a different view");
                    return;
                }
                z = false;
                if (z) {
                    ᛳᛵᲁᲈ r7 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
                    r2.ᲁᲈᛳᛸ(r7);
                    r2.ᛸᛳᛱᛷ(r7);
                    if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                        Log.d("RecyclerView", "after removing animated view: " + view + ", " + r11);
                    }
                }
                r11.ᛸᛷᛶᛳ(!z);
                if (z) {
                }
            }
        }
    }

    public abstract void ᲇᛸᛵᛶ();
}

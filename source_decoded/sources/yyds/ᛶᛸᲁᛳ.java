package yyds;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import com.android.app.CustomCardView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛸᲁᛳ implements ᛷᛵᲇᛴ {
    public final Object ᛲᛲᛸᲈ;
    public final Object ᛲᛴᲁᛷ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ = 0;
    public Object ᛶᛲᲁᲀ;
    public Object ᛷᲈᛸᲀ;
    public Object ᛸᛳᛱᛷ;
    public final Object ᲀᛵᛵᲁ;
    public Object ᲁᛱᲇᛳ;
    public final Object ᲁᲈᛳᛸ;
    public final Object ᲁᲈᲁᛶ;
    public Object ᲇᲈᛱᛵ;

    public ᛶᛸᲁᛳ(ᲀᛷᲈᲁ r3) {
        this.ᲁᲈᛳᛸ = r3;
        ᲈᛲᛷ r0 = new ᲈᛲᛷ();
        r0.ᛸᛳᛱᛷ = -1;
        this.ᛲᛲᛸᲈ = r0;
        ᛲᲁᲇᛲ r1 = new ᛲᲁᲇᛲ(r3);
        this.ᲁᲈᲁᛶ = r1;
        this.ᛸᛳᛱᛷ = r1;
        ᛸᲈᛸᛶ r4 = r1.ᲀᛱᛶ;
        this.ᲀᛵᛵᲁ = r4;
        this.ᛷᲈᛸᲀ = r4;
        this.ᛲᛴᲁᛷ = new ᛵᲈᛴᛳ(new ᛶᲁᛵᛸ[16]);
    }

    public static ᲁᛱᛵᲁ ᛶᛴᛵᲁ(ᛸᲇᛲᛴ r4, ᲁᛱᛵᲁ r5) {
        ᲁᛱᛵᲁ r6;
        if (r4 instanceof ᛳᛳᲀᛵ) {
            r6 = ((ᛳᛳᲀᛵ) r4).ᛸᛲᛵᲁ();
            r6.ᲁᲈᲁᛶ = ᛵᛵᲁᲇ.ᲇᛸᛵᛶ(r6);
        } else {
            ᲀᛶᛸᛶ r0 = new ᲀᛶᛸᛶ();
            ᲇᛷᛵᛴ r2 = ᛵᛵᲁᲇ.ᛶᛴᛵᲁ;
            int i = r4 instanceof ᛷᛶ ? 5 : 1;
            if (r4 instanceof ᛷᛳᲈᲇ) {
                i |= 8;
            }
            if (r4 instanceof ᛱᲇᛶᛶ) {
                i |= 524288;
            }
            r0.ᲁᲈᲁᛶ = i;
            r0.ᲈᛶᛱᛳ = r4;
            r6 = r0;
        }
        if (r6.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        r6.ᲁᛱᲇᛳ = true;
        ᲁᛱᛵᲁ r1 = r5.ᛷᲈᛸᲀ;
        if (r1 != null) {
            r1.ᲀᛵᛵᲁ = r6;
            r6.ᛷᲈᛸᲀ = r1;
        }
        r5.ᛷᲈᛸᲀ = r6;
        r6.ᲀᛵᛵᲁ = r5;
        return r6;
    }

    public static void ᲁᲈᲁᛶ(ᛸᲇᛲᛴ r3, ᛸᲇᛲᛴ r4, ᲁᛱᛵᲁ r5) {
        if ((r3 instanceof ᛳᛳᲀᛵ) && (r4 instanceof ᛳᛳᲀᛵ)) {
            ((ᛳᛳᲀᛵ) r4).ᲇᛸᛵᛶ(r5);
            if (r5.ᲁᛵᲀᛵ) {
                ᛵᛵᲁᲇ.ᲇᛲᛲᛳ(r5);
                return;
            } else {
                r5.ᛲᛴᲁᛷ = true;
                return;
            }
        }
        if (!(r5 instanceof ᲀᛶᛸᛶ)) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("Unknown Modifier.Node type");
            return;
        }
        ᲀᛶᛸᛶ r6 = (ᲀᛶᛸᛶ) r5;
        boolean z = r6.ᲁᛵᲀᛵ;
        if (z) {
            if (!z) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("unInitializeModifier called on unattached node");
            }
            if ((r6.ᲁᲈᲁᛶ & 8) != 0) {
                ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(r6).ᛶᛱᛳᛸ();
            }
        }
        r6.ᲈᛶᛱᛳ = r4;
        ᲇᛷᛵᛴ r1 = ᛵᛵᲁᲇ.ᛶᛴᛵᲁ;
        int i = r4 instanceof ᛷᛶ ? 5 : 1;
        if (r4 instanceof ᛷᛳᲈᲇ) {
            i |= 8;
        }
        if (r4 instanceof ᛱᲇᛶᛶ) {
            i |= 524288;
        }
        r6.ᲁᲈᲁᛶ = i;
        if (r6.ᲁᛵᲀᛵ) {
            r6.ᛸᛸᛶᲈ(false);
        }
        if (r5.ᲁᛵᲀᛵ) {
            ᛵᛵᲁᲇ.ᲇᛲᛲᛳ(r5);
        } else {
            r5.ᛲᛴᲁᛷ = true;
        }
    }

    public static ᲁᛱᛵᲁ ᲈᛵᲇᛶ(ᲁᛱᛵᲁ r3) {
        boolean z = r3.ᲁᛵᲀᛵ;
        if (z) {
            ᲇᛷᛵᛴ r1 = ᛵᛵᲁᲇ.ᛶᛴᛵᲁ;
            if (!z) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("autoInvalidateRemovedNode called on unattached node");
            }
            ᛵᛵᲁᲇ.ᛶᛴᛵᲁ(r3, -1, 2);
            r3.ᛶᛱᲇᛶ();
            r3.ᛲᛲᛱᲀ();
        }
        ᲁᛱᛵᲁ r0 = r3.ᛷᲈᛸᲀ;
        ᲁᛱᛵᲁ r2 = r3.ᲀᛵᛵᲁ;
        if (r0 != null) {
            r0.ᲀᛵᛵᲁ = r2;
            r3.ᛷᲈᛸᲀ = null;
        }
        if (r2 != null) {
            r2.ᛷᲈᛸᲀ = r0;
            r3.ᲀᛵᛵᲁ = null;
        }
        return r2;
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return (LinearLayout) this.ᲁᲈᛳᛸ;
            default:
                return (CustomCardView) this.ᲁᲈᛳᛸ;
        }
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 2:
                StringBuilder sb = new StringBuilder("[");
                ᲁᛱᛵᲁ r1 = (ᲁᛱᛵᲁ) this.ᛷᲈᛸᲀ;
                ᛸᲈᛸᛶ r4 = (ᛸᲈᛸᛶ) this.ᲀᛵᛵᲁ;
                if (r1 == r4) {
                    sb.append("]");
                } else {
                    while (r1 != null && r1 != r4) {
                        sb.append(String.valueOf(r1));
                        if (r1.ᛷᲈᛸᲀ == r4) {
                            sb.append("]");
                        } else {
                            sb.append(",");
                            r1 = r1.ᛷᲈᛸᲀ;
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final void ᛲᛲᛸᲈ() {
        ᛵᛶᲇ r4;
        ᛸᛸᛵᲁ r3;
        ᲀᛷᲈᲁ r0 = (ᲀᛷᲈᲁ) this.ᲁᲈᛳᛸ;
        ᛴᛶᛴᲀ r1 = (ᛲᲁᲇᛲ) this.ᲁᲈᲁᛶ;
        for (ᲁᛱᛵᲁ r2 = ((ᛸᲈᛸᛶ) this.ᲀᛵᛵᲁ).ᲀᛵᛵᲁ; r2 != null; r2 = r2.ᲀᛵᛵᲁ) {
            ᛶᲀᛲᛶ r5 = ᛴᛵᲈᛷ.ᲇᛲᛲᛳ(r2);
            if (r5 != null) {
                ᛴᛶᛴᲀ r6 = r2.ᛶᛲᲁᲀ;
                if (r6 != null) {
                    r4 = (ᛵᛶᲇ) r6;
                    ᛶᲀᛲᛶ r7 = r4.ᲀᛱᛶ;
                    r4.ᲀᲇᛲᛱ(r5);
                    if (r7 != r2 && (r3 = r4.ᛴᛸᲁᛷ) != null) {
                        ((ᛱᲀᛲᛱ) r3).ᲇᛲᛲᛳ();
                    }
                } else {
                    r4 = new ᛵᛶᲇ(r0, r5);
                    r2.ᛳᛶᲇᛵ(r4);
                }
                r1.ᛵᲇᛴᲇ = r4;
                r4.ᲈᛶᛱᛳ = r1;
                r1 = r4;
            } else {
                r2.ᛳᛶᲇᛵ(r1);
            }
        }
        ᲀᛷᲈᲁ r8 = r0.ᛸᛳᛶᲁ();
        r1.ᛵᲇᛴᲇ = r8 != null ? (ᛲᲁᲇᛲ) r8.ᛶᲈᛸ.ᲁᲈᲁᛶ : null;
        this.ᛸᛳᛱᛷ = r1;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0140 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:39:0x0109 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x011c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0126  */
    /* JADX WARN: Code duplicated, block: B:52:0x013e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0188  */
    /* JADX WARN: Code duplicated, block: B:72:0x018b  */
    /* JADX WARN: Code duplicated, block: B:74:0x018f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0192  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:77:0x019e
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void ᛴᛱᛲᛵ(int r32, yyds.ᛵᲈᛴᛳ r33, yyds.ᛵᲈᛴᛳ r34, yyds.ᲁᛱᛵᲁ r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛶᛸᲁᛳ.ᛴᛱᛲᛵ(int, yyds.ᛵᲈᛴᛳ, yyds.ᛵᲈᛴᛳ, yyds.ᲁᛱᛵᲁ, boolean):void");
    }

    public final void ᛸᛲᛵᲁ(ᲁᛱᛵᲁ r2, ᛴᛶᛴᲀ r3) {
        for (ᲁᛱᛵᲁ r4 = r2.ᲀᛵᛵᲁ; r4 != null; r4 = r4.ᲀᛵᛵᲁ) {
            if (r4 == ((ᲈᛲᛷ) this.ᛲᛲᛸᲈ)) {
                ᲀᛷᲈᲁ r5 = ((ᲀᛷᲈᲁ) this.ᲁᲈᛳᛸ).ᛸᛳᛶᲁ();
                r3.ᛵᲇᛴᲇ = r5 != null ? (ᛲᲁᲇᛲ) r5.ᛶᲈᛸ.ᲁᲈᲁᛶ : null;
                this.ᛸᛳᛱᛷ = r3;
                return;
            } else {
                if ((r4.ᲁᲈᲁᛶ & 2) != 0) {
                    return;
                }
                r4.ᛳᛶᲇᛵ(r3);
            }
        }
    }

    public final boolean ᲇᛲᛲᛳ(int i) {
        return (((ᲁᛱᛵᲁ) this.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & i) != 0;
    }

    public final void ᲇᛸᛵᛶ() {
        for (ᲁᛱᛵᲁ r2 = (ᲁᛱᛵᲁ) this.ᛷᲈᛸᲀ; r2 != null; r2 = r2.ᛷᲈᛸᲀ) {
            r2.ᲈᛵᛷᛶ();
            if (r2.ᲁᛱᲇᛳ) {
                ᲇᛷᛵᛴ r0 = ᛵᛵᲁᲇ.ᛶᛴᛵᲁ;
                if (!r2.ᲁᛵᲀᛵ) {
                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("autoInvalidateInsertedNode called on unattached node");
                }
                ᛵᛵᲁᲇ.ᛶᛴᛵᲁ(r2, -1, 1);
            }
            if (r2.ᛲᛴᲁᛷ) {
                ᛵᛵᲁᲇ.ᲇᛲᛲᛳ(r2);
            }
            r2.ᲁᛱᲇᛳ = false;
            r2.ᛲᛴᲁᛷ = false;
        }
    }

    public ᛶᛸᲁᛳ(CustomCardView customCardView, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        this.ᲁᲈᛳᛸ = customCardView;
        this.ᛶᛲᲁᲀ = imageView;
        this.ᲁᛱᲇᛳ = imageView2;
        this.ᛲᛲᛸᲈ = textView;
        this.ᲁᲈᲁᛶ = textView2;
        this.ᛸᛳᛱᛷ = textView3;
        this.ᲀᛵᛵᲁ = textView4;
        this.ᛷᲈᛸᲀ = textView5;
        this.ᛲᛴᲁᛷ = textView6;
        this.ᲇᲈᛱᛵ = textView7;
    }

    public ᛶᛸᲁᛳ(LinearLayout linearLayout, TextView textView, TextView textView2, Switch r4, TextView textView3, TextView textView4, EditText editText, TextView textView5, TextView textView6, Spinner spinner, EditText editText2) {
        this.ᲁᲈᛳᛸ = linearLayout;
        this.ᛲᛲᛸᲈ = textView;
        this.ᛶᛲᲁᲀ = r4;
        this.ᲁᲈᲁᛶ = textView3;
        this.ᛸᛳᛱᛷ = textView4;
        this.ᲁᛱᲇᛳ = editText;
        this.ᲀᛵᛵᲁ = textView5;
        this.ᛷᲈᛸᲀ = textView6;
        this.ᲇᲈᛱᛵ = spinner;
        this.ᛲᛴᲁᛷ = editText2;
    }
}

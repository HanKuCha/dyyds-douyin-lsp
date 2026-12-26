package yyds;

import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲁᛲᛱ {
    public ᛸᛴᲇᛴ ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public final ArrayList ᛶᛴᛵᲁ;
    public final List ᛸᛲᛵᲁ;
    public final /* synthetic */ ᛶᲇᛸᛵ ᲁᲈᲁᛶ;
    public final ArrayList ᲇᛲᛲᛳ;
    public int ᲇᛸᛵᛶ;
    public ArrayList ᲈᛵᲇᛶ;

    public ᛴᲁᛲᛱ(ᛶᲇᛸᛵ r2) {
        this.ᲁᲈᲁᛶ = r2;
        ArrayList arrayList = new ArrayList();
        this.ᛶᛴᛵᲁ = arrayList;
        this.ᲈᛵᲇᛶ = null;
        this.ᲇᛲᛲᛳ = new ArrayList();
        this.ᛸᛲᛵᲁ = Collections.unmodifiableList(arrayList);
        this.ᲇᛸᛵᛶ = 2;
        this.ᛴᛱᛲᛵ = 2;
    }

    public final void ᛲᛲᛸᲈ(int i) {
        if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
            Log.d("RecyclerView", "Recycling cached view at index " + i);
        }
        ArrayList arrayList = this.ᲇᛲᛲᛳ;
        ᛳᛵᲁᲈ r2 = (ᛳᛵᲁᲈ) arrayList.get(i);
        if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
            Log.d("RecyclerView", "CachedViewHolder to be recycled: " + r2);
        }
        ᛶᛴᛵᲁ(r2, true);
        arrayList.remove(i);
    }

    public final void ᛴᛱᛲᛵ() {
        ArrayList arrayList = this.ᲇᛲᛲᛳ;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ᛲᛲᛸᲈ(size);
        }
        arrayList.clear();
        boolean z = ᛶᲇᛸᛵ.ᛴᲀᛵᲈ;
        ᲇᛱᲀᲇ r2 = this.ᲁᲈᲁᛶ.ᛳᛵᲀᛶ;
        int[] iArr = (int[]) r2.ᲈᛵᲇᛶ;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        r2.ᛸᛲᛵᲁ = 0;
    }

    public final void ᛶᛲᲁᲀ() {
        ᛵᛷᲇᛶ r0 = this.ᲁᲈᲁᛶ.ᲁᛵᲀᛵ;
        this.ᛴᛱᛲᛵ = this.ᲇᛸᛵᛶ + (r0 != null ? r0.ᲀᛵᛵᲁ : 0);
        ArrayList arrayList = this.ᲇᛲᛲᛳ;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.ᛴᛱᛲᛵ; size--) {
            ᛲᛲᛸᲈ(size);
        }
    }

    public final void ᛶᛴᛵᲁ(ᛳᛵᲁᲈ r5, boolean z) {
        ᛶᲇᛸᛵ.ᛷᲈᛸᲀ(r5);
        View view = r5.ᛶᛴᛵᲁ;
        ᛶᲇᛸᛵ r1 = this.ᲁᲈᲁᛶ;
        ᲀᛴᛵᛳ r2 = r1.ᛲᛸᛱᛷ;
        if (r2 != null) {
            ᛲᛵᛵᲇ r3 = r2.ᲀᛵᛵᲁ;
            ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r3 != null ? (ᛳᛷᲀᛵ) r3.ᲀᛵᛵᲁ.remove(view) : null);
        }
        if (z) {
            ArrayList arrayList = r1.ᲈᛶᛱᛳ;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                return;
            }
            ᛱᛶᛴᛷ r6 = r1.ᛸᛳᛶᲁ;
            if (r6 != null) {
                r6.ᛲᛲᛸᲈ(r5);
            }
            if (r1.ᛱᲀᛲᲀ != null) {
                r1.ᲁᲈᛳᛸ.ᛶᛷᛷᛶ(r5);
            }
            if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + r5);
            }
        }
        r5.ᛸᛳᛶᲁ = null;
        r5.ᛵᛷᛶ = null;
        ᛸᛴᲇᛴ r4 = ᲇᛲᛲᛳ();
        r4.getClass();
        int i = r5.ᲇᛸᛵᛶ;
        ArrayList arrayList2 = r4.ᛶᛴᛵᲁ(i).ᛶᛴᛵᲁ;
        ((ᛲᲈᛱᛶ) r4.ᛶᛴᛵᲁ.get(i)).getClass();
        if (5 <= arrayList2.size()) {
            ᛵᛳᲁᲈ.ᲇᛲᛲᛳ(view);
        } else if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ && arrayList2.contains(r5)) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("this scrap item already exists");
        } else {
            r5.ᲁᛱᲇᛳ();
            arrayList2.add(r5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01de  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:120:0x0215  */
    /* JADX WARN: Code duplicated, block: B:122:0x021d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0227  */
    /* JADX WARN: Code duplicated, block: B:126:0x0234  */
    /* JADX WARN: Code duplicated, block: B:128:0x0238  */
    /* JADX WARN: Code duplicated, block: B:131:0x025c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0264  */
    /* JADX WARN: Code duplicated, block: B:135:0x026b  */
    /* JADX WARN: Code duplicated, block: B:141:0x028d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0292  */
    /* JADX WARN: Code duplicated, block: B:144:0x0298  */
    /* JADX WARN: Code duplicated, block: B:146:0x029c  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c1 A[Catch: all -> 0x0321, TryCatch #0 {all -> 0x0321, blocks: (B:154:0x02bb, B:156:0x02c1, B:157:0x02d2, B:159:0x02de, B:170:0x0319, B:171:0x0320), top: B:293:0x02bb }] */
    /* JADX WARN: Code duplicated, block: B:159:0x02de A[Catch: all -> 0x0321, TRY_LEAVE, TryCatch #0 {all -> 0x0321, blocks: (B:154:0x02bb, B:156:0x02c1, B:157:0x02d2, B:159:0x02de, B:170:0x0319, B:171:0x0320), top: B:293:0x02bb }] */
    /* JADX WARN: Code duplicated, block: B:162:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:165:0x0305  */
    /* JADX WARN: Code duplicated, block: B:168:0x0312  */
    /* JADX WARN: Code duplicated, block: B:170:0x0319 A[Catch: all -> 0x0321, TRY_ENTER, TryCatch #0 {all -> 0x0321, blocks: (B:154:0x02bb, B:156:0x02c1, B:157:0x02d2, B:159:0x02de, B:170:0x0319, B:171:0x0320), top: B:293:0x02bb }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0326  */
    /* JADX WARN: Code duplicated, block: B:178:0x0358  */
    /* JADX WARN: Code duplicated, block: B:185:0x036c  */
    /* JADX WARN: Code duplicated, block: B:187:0x0374  */
    /* JADX WARN: Code duplicated, block: B:193:0x0398  */
    /* JADX WARN: Code duplicated, block: B:195:0x039e  */
    /* JADX WARN: Code duplicated, block: B:199:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:201:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:207:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:209:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:211:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:213:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:214:0x0407  */
    /* JADX WARN: Code duplicated, block: B:217:0x0411  */
    /* JADX WARN: Code duplicated, block: B:218:0x0413  */
    /* JADX WARN: Code duplicated, block: B:220:0x0416  */
    /* JADX WARN: Code duplicated, block: B:222:0x0427  */
    /* JADX WARN: Code duplicated, block: B:223:0x043b  */
    /* JADX WARN: Code duplicated, block: B:226:0x0443  */
    /* JADX WARN: Code duplicated, block: B:228:0x0449  */
    /* JADX WARN: Code duplicated, block: B:234:0x0485  */
    /* JADX WARN: Code duplicated, block: B:240:0x0499  */
    /* JADX WARN: Code duplicated, block: B:242:0x049d  */
    /* JADX WARN: Code duplicated, block: B:245:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:248:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:251:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:254:0x04da  */
    /* JADX WARN: Code duplicated, block: B:258:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:261:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:263:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:265:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:266:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:268:0x0500  */
    /* JADX WARN: Code duplicated, block: B:269:0x0505  */
    /* JADX WARN: Code duplicated, block: B:271:0x050d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:276:0x051b  */
    /* JADX WARN: Code duplicated, block: B:280:0x0524  */
    /* JADX WARN: Code duplicated, block: B:281:0x052e  */
    /* JADX WARN: Code duplicated, block: B:283:0x0534  */
    /* JADX WARN: Code duplicated, block: B:284:0x053e  */
    /* JADX WARN: Code duplicated, block: B:288:0x0546  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:300:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:311:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x028d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ee A[EDGE_INSN: B:64:0x00ee->B:87:0x0184 BREAK  A[LOOP:1: B:29:0x0058->B:41:0x0082]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0119  */
    /* JADX WARN: Code duplicated, block: B:69:0x012d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0133  */
    /* JADX WARN: Code duplicated, block: B:73:0x013c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0186  */
    /* JADX WARN: Code duplicated, block: B:90:0x018c  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a5  */
    /* JADX WARN: Instruction removed from duplicated block: B:128:0x0238, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x00fe, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x0119, please report this as an issue */
    public final ᛳᛵᲁᲈ ᛷᲈᛸᲀ(int i, long j) {
        ᛳᛵᲁᲈ r10;
        boolean z;
        long j2;
        long j3;
        long j4;
        View view;
        int i2;
        int i3;
        long nanoTime;
        boolean z2;
        boolean z3;
        ᛳᛵᲁᲈ r16;
        long nanoTime2;
        long j5;
        AccessibilityManager accessibilityManager;
        ᲀᛴᛵᛳ r0;
        ᛲᛵᛵᲇ r1;
        View.AccessibilityDelegate accessibilityDelegate;
        Object obj;
        ArrayList arrayList;
        ViewGroup.LayoutParams layoutParams;
        long j6;
        ViewGroup.LayoutParams layoutParams2;
        ᲈᲁᲀᲀ r2;
        int i4;
        int i5;
        int i6;
        long nanoTime3;
        ᛳᛵᲁᲈ r12;
        View view2;
        ᛶᲇᛸᛵ r13;
        long nanoTime4;
        long j7;
        long j8;
        ᛲᲈᛱᛶ r11;
        ArrayList arrayList2;
        int size;
        View view3;
        ArrayList arrayList3;
        int size2;
        int i7;
        ArrayList arrayList4;
        int size3;
        int i8;
        View view4;
        ArrayList arrayList5;
        int size4;
        int i9;
        ᛳᛵᲁᲈ r14;
        ᛳᛵᲁᲈ r5;
        ᛷᛴᛸ r15;
        ᛱᛴᛳᛴ r17;
        int iIndexOfChild;
        int iIndexOfChild2;
        int i10;
        ᛳᛵᲁᲈ r18;
        int i11;
        boolean z4;
        ᛳᛵᲁᲈ r19;
        int size5;
        ᛶᲇᛸᛵ r3 = this.ᲁᲈᲁᛶ;
        ᲈᛱᲁᛵ r4 = r3.ᛱᲀᛲᲀ;
        if (i < 0 || i >= r4.ᲈᛵᲇᛶ()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + r4.ᲈᛵᲇᛶ() + r3.ᲁᛵᛵᛶ());
        }
        boolean z5 = false;
        if (r4.ᛲᛲᛸᲈ) {
            ArrayList arrayList6 = this.ᲈᛵᲇᛶ;
            if (arrayList6 != null && (size5 = arrayList6.size()) != 0) {
                int i12 = 0;
                while (true) {
                    if (i12 >= size5) {
                        r3.ᛸᛳᛶᲁ.getClass();
                        r10 = null;
                        break;
                    }
                    r10 = (ᛳᛵᲁᲈ) this.ᲈᛵᲇᛶ.get(i12);
                    if (!r10.ᛵᛷᛶ() && r10.ᛸᛲᛵᲁ() == i) {
                        r10.ᛶᛴᛵᲁ(32);
                        break;
                    }
                    i12++;
                }
            } else {
                r10 = null;
                break;
            }
            if (r10 != null) {
                z = true;
            }
            if (r10 == null) {
                arrayList3 = this.ᛶᛴᛵᲁ;
                size2 = arrayList3.size();
                i7 = 0;
                while (true) {
                    if (i7 < size2) {
                        arrayList4 = r3.ᛷᲈᛸᲀ.ᲇᛲᛲᛳ;
                        size3 = arrayList4.size();
                        i8 = 0;
                        while (true) {
                            if (i8 < size3) {
                                view4 = null;
                                break;
                            }
                            view4 = (View) arrayList4.get(i8);
                            r18 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view4);
                            if (r18.ᛸᛲᛵᲁ() != i && !r18.ᛲᛲᛸᲈ() && !r18.ᛸᛳᛱᛷ()) {
                                break;
                            }
                            i8++;
                        }
                        if (view4 != null) {
                            arrayList5 = this.ᲇᛲᛲᛳ;
                            size4 = arrayList5.size();
                            i9 = 0;
                            while (true) {
                                if (i9 < size4) {
                                    r10 = null;
                                    break;
                                }
                                r14 = (ᛳᛵᲁᲈ) arrayList5.get(i9);
                                if (r14.ᛲᛲᛸᲈ() && r14.ᛸᛲᛵᲁ() == i) {
                                    View view5 = r14.ᛶᛴᛵᲁ;
                                    if (view5.getParent() == null || view5.getParent() == r14.ᛵᛷᛶ) {
                                        arrayList5.remove(i9);
                                        if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                                            Log.d("RecyclerView", "getScrapOrHiddenOrCachedHolderForPosition(" + i + ") found match in cache: " + r14);
                                        }
                                        r10 = r14;
                                        break;
                                    }
                                }
                                i9++;
                            }
                        } else {
                            r5 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view4);
                            r15 = r3.ᛷᲈᛸᲀ;
                            r17 = r15.ᲈᛵᲇᛶ;
                            iIndexOfChild = r15.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.indexOfChild(view4);
                            if (iIndexOfChild >= 0) {
                                ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(view4, "view is not a child, cannot hide ");
                                return null;
                            }
                            if (r17.ᛸᛲᛵᲁ(iIndexOfChild)) {
                                throw new RuntimeException("trying to unhide a view that was not hidden" + view4);
                            }
                            r17.ᛶᛴᛵᲁ(iIndexOfChild);
                            r15.ᲀᛵᛵᲁ(view4);
                            ᛷᛴᛸ r110 = r3.ᛷᲈᛸᲀ;
                            ᛱᛴᛳᛴ r111 = r110.ᲈᛵᲇᛶ;
                            iIndexOfChild2 = r110.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.indexOfChild(view4);
                            if (iIndexOfChild2 != -1 || r111.ᛸᛲᛵᲁ(iIndexOfChild2)) {
                                i10 = -1;
                            } else {
                                i10 = iIndexOfChild2 - r111.ᲈᛵᲇᛶ(iIndexOfChild2);
                            }
                            if (i10 != -1) {
                                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + r5 + r3.ᲁᛵᛵᛶ());
                            }
                            r3.ᛷᲈᛸᲀ.ᲇᛲᛲᛳ(i10);
                            ᲀᛵᛵᲁ(view4);
                            r5.ᛶᛴᛵᲁ(8224);
                            r10 = r5;
                            break;
                        }
                    } else {
                        r19 = (ᛳᛵᲁᲈ) arrayList3.get(i7);
                        if (r19.ᛵᛷᛶ() && r19.ᛸᛲᛵᲁ() == i && !r19.ᛲᛲᛸᲈ() && (r4.ᛲᛲᛸᲈ || !r19.ᛸᛳᛱᛷ())) {
                            r19.ᛶᛴᛵᲁ(32);
                            r10 = r19;
                            break;
                        }
                        i7++;
                    }
                }
                if (r10 != null) {
                    if (r10.ᛸᛳᛱᛷ()) {
                        i11 = r10.ᲇᛲᛲᛳ;
                        if (i11 >= 0 || i11 >= r3.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ()) {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + r10 + r3.ᲁᛵᛵᛶ());
                        }
                        if (r4.ᛲᛲᛸᲈ || r3.ᛸᛳᛶᲁ.ᲈᛵᲇᛶ() == r10.ᲇᛸᛵᛶ) {
                            r3.ᛸᛳᛶᲁ.getClass();
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        if (!ᛶᲇᛸᛵ.ᛴᲀᛵᲈ && !r4.ᛲᛲᛸᲈ) {
                            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("should not receive a removed view unless it is pre layout".concat(r3.ᲁᛵᛵᛶ()));
                            return null;
                        }
                        z4 = r4.ᛲᛲᛸᲈ;
                    }
                    if (z4) {
                        z = true;
                    } else {
                        r10.ᛶᛴᛵᲁ(4);
                        if (r10.ᲀᛵᛵᲁ()) {
                            r3.removeDetachedView(r10.ᛶᛴᛵᲁ, false);
                            r10.ᛶᛲᲁᲀ.ᲁᲈᛳᛸ(r10);
                        } else if (r10.ᛵᛷᛶ()) {
                            r10.ᛸᛳᛱᛷ &= -33;
                        }
                        ᛸᛳᛱᛷ(r10);
                        r10 = null;
                    }
                }
            }
            if (r10 == null) {
                i5 = r3.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(i, 0);
                if (i5 >= 0) {
                    j3 = 3;
                    if (i5 < r3.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ()) {
                        i6 = r3.ᛸᛳᛶᲁ.ᲈᛵᲇᛶ();
                        r3.ᛸᛳᛶᲁ.getClass();
                        if (r10 == null) {
                            if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                                Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline(" + i + ") fetching from shared pool");
                            }
                            r11 = (ᛲᲈᛱᛶ) ᲇᛲᛲᛳ().ᛶᛴᛵᲁ.get(i6);
                            if (r11 != null) {
                                arrayList2 = r11.ᛶᛴᛵᲁ;
                                if (arrayList2.isEmpty()) {
                                    j4 = 4;
                                    r10 = null;
                                } else {
                                    size = arrayList2.size() - 1;
                                    while (true) {
                                        if (size >= 0) {
                                            ᛳᛵᲁᲈ r112 = (ᛳᛵᲁᲈ) arrayList2.get(size);
                                            j4 = 4;
                                            view3 = r112.ᛶᛴᛵᲁ;
                                            if (view3.getParent() != null || view3.getParent() == r112.ᛵᛷᛶ) {
                                                r10 = (ᛳᛵᲁᲈ) arrayList2.remove(size);
                                            } else {
                                                size--;
                                            }
                                        } else {
                                            j4 = 4;
                                            r10 = null;
                                        }
                                    }
                                }
                            } else {
                                j4 = 4;
                                r10 = null;
                            }
                            if (r10 != null) {
                                r10.ᲁᛱᲇᛳ();
                                boolean z6 = ᛶᲇᛸᛵ.ᛴᲀᛵᲈ;
                            }
                        } else {
                            j4 = 4;
                        }
                        if (r10 == null) {
                            nanoTime3 = r3.getNanoTime();
                            if (j != Long.MAX_VALUE) {
                                j8 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(i6).ᲈᛵᲇᛶ;
                                if (j8 != 0 && j8 + nanoTime3 >= j) {
                                    return null;
                                }
                            }
                            ᛱᛶᛴᛷ r113 = r3.ᛸᛳᛶᲁ;
                            r113.getClass();
                            try {
                                if (Trace.isEnabled()) {
                                    Trace.beginSection(String.format("RV onCreateViewHolder type=0x%X", Integer.valueOf(i6)));
                                }
                                r12 = r113.ᛴᛱᛲᛵ(r3, i6);
                                view2 = r12.ᛶᛴᛵᲁ;
                                if (view2.getParent() == null) {
                                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                                }
                                r12.ᲇᛸᛵᛶ = i6;
                                Trace.endSection();
                                boolean z7 = ᛶᲇᛸᛵ.ᛴᲀᛵᲈ;
                                r13 = ᛶᲇᛸᛵ.ᛶᲈᛸ(view2);
                                if (r13 != null) {
                                    r12.ᲈᛵᲇᛶ = new WeakReference(r13);
                                }
                                j2 = 0;
                                nanoTime4 = r3.getNanoTime() - nanoTime3;
                                ᛲᲈᛱᛶ r6 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(i6);
                                j7 = r6.ᲈᛵᲇᛶ;
                                if (j7 != 0) {
                                    nanoTime4 = (nanoTime4 / j4) + ((j7 / j4) * 3);
                                }
                                r6.ᲈᛵᲇᛶ = nanoTime4;
                                if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                                    Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                                }
                                r10 = r12;
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                        } else {
                            j2 = 0;
                        }
                    }
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + i5 + ").state:" + r4.ᲈᛵᲇᛶ() + r3.ᲁᛵᛵᛶ());
            }
            j2 = 0;
            j3 = 3;
            j4 = 4;
            view = r10.ᛶᛴᛵᲁ;
            if (z && !r4.ᛲᛲᛸᲈ) {
                i4 = r10.ᛸᛳᛱᛷ;
                if ((i4 & 8192) != 0) {
                    r10.ᛸᛳᛱᛷ = i4 & (-8193);
                    if (r4.ᲀᛵᛵᲁ) {
                        ᛸᛲᛸᲈ.ᲈᛵᲇᛶ(r10);
                        ᛸᛲᛸᲈ r9 = r3.ᛶᛱᛸᛲ;
                        r10.ᲇᛸᛵᛶ();
                        r9.getClass();
                        ᛸᛸᛳᛶ r20 = new ᛸᛸᛳᛶ();
                        r20.ᛶᛴᛵᲁ(r10);
                        r3.ᛲᲁᛷᛶ(r10, r20);
                    }
                }
            }
            if (!r4.ᛲᛲᛸᲈ && r10.ᛴᛱᛲᛵ()) {
                r10.ᛴᛱᛲᛵ = i;
            } else if (r10.ᛴᛱᛲᛵ() || (r10.ᛸᛳᛱᛷ & 2) != 0 || r10.ᛲᛲᛸᲈ()) {
                if (!ᛶᲇᛸᛵ.ᛴᲀᛵᲈ && r10.ᛸᛳᛱᛷ()) {
                    throw new IllegalStateException("Removed holder should be bound and it should come here only in pre-layout. Holder: " + r10 + r3.ᲁᛵᛵᛶ());
                }
                i2 = r3.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(i, 0);
                r10.ᛸᛳᛶᲁ = null;
                r10.ᛵᛷᛶ = r3;
                i3 = r10.ᲇᛸᛵᛶ;
                nanoTime = r3.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j6 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(i3).ᲇᛲᛲᛳ;
                    if (j6 != j2 || j6 + nanoTime < j) {
                        if (r10.ᛷᲈᛸᲀ()) {
                            r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ᛱᛶᛴᛷ r114 = r3.ᛸᛳᛶᲁ;
                        r114.getClass();
                        if (r10.ᛸᛳᛶᲁ == null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            r10.ᲇᛲᛲᛳ = i2;
                            r16 = null;
                            r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                            if (Trace.isEnabled()) {
                                Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                            }
                        } else {
                            r16 = null;
                        }
                        r10.ᛸᛳᛶᲁ = r114;
                        if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                            if (view.getParent() != null && view.isAttachedToWindow() != r10.ᛷᲈᛸᲀ()) {
                                throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + r10.ᛷᲈᛸᲀ() + ", attached to window: " + view.isAttachedToWindow() + ", holder: " + r10);
                            }
                            if (view.getParent() == null && view.isAttachedToWindow()) {
                                ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                                return r16;
                            }
                        }
                        r10.ᲇᛸᛵᛶ();
                        r114.ᲇᛸᛵᛶ(r10, i2);
                        if (z3) {
                            arrayList = r10.ᲀᛵᛵᲁ;
                            if (arrayList != null) {
                                arrayList.clear();
                            }
                            r10.ᛸᛳᛱᛷ &= -1025;
                            layoutParams = view.getLayoutParams();
                            if (layoutParams instanceof ᲈᲁᲀᲀ) {
                                ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                            }
                            Trace.endSection();
                        }
                        if (z2) {
                            r3.detachViewFromParent(view);
                        }
                        nanoTime2 = r3.getNanoTime() - nanoTime;
                        ᛲᲈᛱᛶ r7 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                        j5 = r7.ᲇᛲᛲᛳ;
                        if (j5 != j2) {
                            nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                        }
                        r7.ᲇᛲᛲᛳ = nanoTime2;
                        accessibilityManager = r3.ᛶᲈᛸ;
                        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            r0 = r3.ᛲᛸᛱᛷ;
                            if (r0 != null) {
                                r1 = r0.ᲀᛵᛵᲁ;
                                if (r1 != null) {
                                    WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                    accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                                    if (accessibilityDelegate == null) {
                                        obj = r16;
                                    } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                        obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                                    } else {
                                        obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                                    }
                                    if (obj != null && obj != r1) {
                                        r1.ᲀᛵᛵᲁ.put(view, obj);
                                    }
                                }
                                ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                            }
                        }
                        if (r4.ᛲᛲᛸᲈ) {
                            r10.ᛴᛱᛲᛵ = i;
                        }
                        z5 = true;
                    }
                } else {
                    if (r10.ᛷᲈᛸᲀ()) {
                        r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ᛱᛶᛴᛷ r115 = r3.ᛸᛳᛶᲁ;
                    r115.getClass();
                    if (r10.ᛸᛳᛶᲁ == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        r10.ᲇᛲᛲᛳ = i2;
                        r16 = null;
                        r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                        if (Trace.isEnabled()) {
                            Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                        }
                    } else {
                        r16 = null;
                    }
                    r10.ᛸᛳᛶᲁ = r115;
                    if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                        if (view.getParent() != null) {
                        }
                        if (view.getParent() == null) {
                            ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                            return r16;
                        }
                    }
                    r10.ᲇᛸᛵᛶ();
                    r115.ᲇᛸᛵᛶ(r10, i2);
                    if (z3) {
                        arrayList = r10.ᲀᛵᛵᲁ;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        r10.ᛸᛳᛱᛷ &= -1025;
                        layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof ᲈᲁᲀᲀ) {
                            ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                        }
                        Trace.endSection();
                    }
                    if (z2) {
                        r3.detachViewFromParent(view);
                    }
                    nanoTime2 = r3.getNanoTime() - nanoTime;
                    ᛲᲈᛱᛶ r8 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                    j5 = r8.ᲇᛲᛲᛳ;
                    if (j5 != j2) {
                        nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                    }
                    r8.ᲇᛲᛲᛳ = nanoTime2;
                    accessibilityManager = r3.ᛶᲈᛸ;
                    if (accessibilityManager != null) {
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        r0 = r3.ᛲᛸᛱᛷ;
                        if (r0 != null) {
                            r1 = r0.ᲀᛵᛵᲁ;
                            if (r1 != null) {
                                WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                                if (accessibilityDelegate == null) {
                                    obj = r16;
                                } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                    obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                                } else {
                                    obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                                }
                                if (obj != null) {
                                    r1.ᲀᛵᛵᲁ.put(view, obj);
                                }
                            }
                            ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                        }
                    }
                    if (r4.ᛲᛲᛸᲈ) {
                        r10.ᛴᛱᛲᛵ = i;
                    }
                    z5 = true;
                }
            }
            layoutParams2 = view.getLayoutParams();
            if (layoutParams2 == null) {
                r2 = (ᲈᲁᲀᲀ) r3.generateDefaultLayoutParams();
                view.setLayoutParams(r2);
            } else if (r3.checkLayoutParams(layoutParams2)) {
                r2 = (ᲈᲁᲀᲀ) layoutParams2;
            } else {
                r2 = (ᲈᲁᲀᲀ) r3.generateLayoutParams(layoutParams2);
                view.setLayoutParams(r2);
            }
            r2.ᛶᛴᛵᲁ = r10;
            r2.ᛸᛲᛵᲁ = !z && z5;
            return r10;
        }
        r10 = null;
        z = false;
        if (r10 == null) {
            arrayList3 = this.ᛶᛴᛵᲁ;
            size2 = arrayList3.size();
            i7 = 0;
            while (true) {
                if (i7 < size2) {
                    arrayList4 = r3.ᛷᲈᛸᲀ.ᲇᛲᛲᛳ;
                    size3 = arrayList4.size();
                    i8 = 0;
                    while (true) {
                        if (i8 < size3) {
                            view4 = null;
                            break;
                        }
                        view4 = (View) arrayList4.get(i8);
                        r18 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view4);
                        if (r18.ᛸᛲᛵᲁ() != i) {
                        }
                        i8++;
                    }
                    if (view4 != null) {
                        arrayList5 = this.ᲇᛲᛲᛳ;
                        size4 = arrayList5.size();
                        i9 = 0;
                        while (true) {
                            if (i9 < size4) {
                                r10 = null;
                                break;
                            }
                            r14 = (ᛳᛵᲁᲈ) arrayList5.get(i9);
                            if (r14.ᛲᛲᛸᲈ()) {
                            }
                            i9++;
                        }
                    } else {
                        r5 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view4);
                        r15 = r3.ᛷᲈᛸᲀ;
                        r17 = r15.ᲈᛵᲇᛶ;
                        iIndexOfChild = r15.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.indexOfChild(view4);
                        if (iIndexOfChild >= 0) {
                            ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(view4, "view is not a child, cannot hide ");
                            return null;
                        }
                        if (r17.ᛸᛲᛵᲁ(iIndexOfChild)) {
                            throw new RuntimeException("trying to unhide a view that was not hidden" + view4);
                        }
                        r17.ᛶᛴᛵᲁ(iIndexOfChild);
                        r15.ᲀᛵᛵᲁ(view4);
                        ᛷᛴᛸ r116 = r3.ᛷᲈᛸᲀ;
                        ᛱᛴᛳᛴ r117 = r116.ᲈᛵᲇᛶ;
                        iIndexOfChild2 = r116.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.indexOfChild(view4);
                        if (iIndexOfChild2 != -1) {
                            i10 = -1;
                        } else {
                            i10 = -1;
                        }
                        if (i10 != -1) {
                            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + r5 + r3.ᲁᛵᛵᛶ());
                        }
                        r3.ᛷᲈᛸᲀ.ᲇᛲᛲᛳ(i10);
                        ᲀᛵᛵᲁ(view4);
                        r5.ᛶᛴᛵᲁ(8224);
                        r10 = r5;
                        break;
                    }
                } else {
                    r19 = (ᛳᛵᲁᲈ) arrayList3.get(i7);
                    if (r19.ᛵᛷᛶ()) {
                    }
                    i7++;
                }
            }
            if (r10 != null) {
                if (r10.ᛸᛳᛱᛷ()) {
                    i11 = r10.ᲇᛲᛲᛳ;
                    if (i11 >= 0) {
                    }
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + r10 + r3.ᲁᛵᛵᛶ());
                }
                if (!ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                }
                z4 = r4.ᛲᛲᛸᲈ;
                if (z4) {
                    r10.ᛶᛴᛵᲁ(4);
                    if (r10.ᲀᛵᛵᲁ()) {
                        r3.removeDetachedView(r10.ᛶᛴᛵᲁ, false);
                        r10.ᛶᛲᲁᲀ.ᲁᲈᛳᛸ(r10);
                    } else if (r10.ᛵᛷᛶ()) {
                        r10.ᛸᛳᛱᛷ &= -33;
                    }
                    ᛸᛳᛱᛷ(r10);
                    r10 = null;
                } else {
                    z = true;
                }
            }
        }
        if (r10 == null) {
            i5 = r3.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(i, 0);
            if (i5 >= 0) {
                j3 = 3;
                if (i5 < r3.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ()) {
                    i6 = r3.ᛸᛳᛶᲁ.ᲈᛵᲇᛶ();
                    r3.ᛸᛳᛶᲁ.getClass();
                    if (r10 == null) {
                        if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                            Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline(" + i + ") fetching from shared pool");
                        }
                        r11 = (ᛲᲈᛱᛶ) ᲇᛲᛲᛳ().ᛶᛴᛵᲁ.get(i6);
                        if (r11 != null) {
                            arrayList2 = r11.ᛶᛴᛵᲁ;
                            if (arrayList2.isEmpty()) {
                                size = arrayList2.size() - 1;
                                while (true) {
                                    if (size >= 0) {
                                        ᛳᛵᲁᲈ r118 = (ᛳᛵᲁᲈ) arrayList2.get(size);
                                        j4 = 4;
                                        view3 = r118.ᛶᛴᛵᲁ;
                                        if (view3.getParent() != null) {
                                        }
                                        r10 = (ᛳᛵᲁᲈ) arrayList2.remove(size);
                                    } else {
                                        j4 = 4;
                                        r10 = null;
                                    }
                                    size--;
                                }
                            } else {
                                j4 = 4;
                                r10 = null;
                            }
                        } else {
                            j4 = 4;
                            r10 = null;
                        }
                        if (r10 != null) {
                            r10.ᲁᛱᲇᛳ();
                            boolean z8 = ᛶᲇᛸᛵ.ᛴᲀᛵᲈ;
                        }
                    } else {
                        j4 = 4;
                    }
                    if (r10 == null) {
                        nanoTime3 = r3.getNanoTime();
                        if (j != Long.MAX_VALUE) {
                            j8 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(i6).ᲈᛵᲇᛶ;
                            if (j8 != 0) {
                                return null;
                            }
                        }
                        ᛱᛶᛴᛷ r119 = r3.ᛸᛳᛶᲁ;
                        r119.getClass();
                        if (Trace.isEnabled()) {
                            Trace.beginSection(String.format("RV onCreateViewHolder type=0x%X", Integer.valueOf(i6)));
                        }
                        r12 = r119.ᛴᛱᛲᛵ(r3, i6);
                        view2 = r12.ᛶᛴᛵᲁ;
                        if (view2.getParent() == null) {
                            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                        }
                        r12.ᲇᛸᛵᛶ = i6;
                        Trace.endSection();
                        boolean z9 = ᛶᲇᛸᛵ.ᛴᲀᛵᲈ;
                        r13 = ᛶᲇᛸᛵ.ᛶᲈᛸ(view2);
                        if (r13 != null) {
                            r12.ᲈᛵᲇᛶ = new WeakReference(r13);
                        }
                        j2 = 0;
                        nanoTime4 = r3.getNanoTime() - nanoTime3;
                        ᛲᲈᛱᛶ r21 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(i6);
                        j7 = r21.ᲈᛵᲇᛶ;
                        if (j7 != 0) {
                            nanoTime4 = (nanoTime4 / j4) + ((j7 / j4) * 3);
                        }
                        r21.ᲈᛵᲇᛶ = nanoTime4;
                        if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                            Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                        }
                        r10 = r12;
                    } else {
                        j2 = 0;
                    }
                }
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + i5 + ").state:" + r4.ᲈᛵᲇᛶ() + r3.ᲁᛵᛵᛶ());
        }
        j2 = 0;
        j3 = 3;
        j4 = 4;
        view = r10.ᛶᛴᛵᲁ;
        if (z) {
            i4 = r10.ᛸᛳᛱᛷ;
            if ((i4 & 8192) != 0) {
                r10.ᛸᛳᛱᛷ = i4 & (-8193);
                if (r4.ᲀᛵᛵᲁ) {
                    ᛸᛲᛸᲈ.ᲈᛵᲇᛶ(r10);
                    ᛸᛲᛸᲈ r22 = r3.ᛶᛱᛸᛲ;
                    r10.ᲇᛸᛵᛶ();
                    r22.getClass();
                    ᛸᛸᛳᛶ r23 = new ᛸᛸᛳᛶ();
                    r23.ᛶᛴᛵᲁ(r10);
                    r3.ᛲᲁᛷᛶ(r10, r23);
                }
            }
        }
        if (!r4.ᛲᛲᛸᲈ) {
            if (r10.ᛴᛱᛲᛵ()) {
                if (!ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                }
                i2 = r3.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(i, 0);
                r10.ᛸᛳᛶᲁ = null;
                r10.ᛵᛷᛶ = r3;
                i3 = r10.ᲇᛸᛵᛶ;
                nanoTime = r3.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j6 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(i3).ᲇᛲᛲᛳ;
                    if (j6 != j2) {
                        if (r10.ᛷᲈᛸᲀ()) {
                            r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ᛱᛶᛴᛷ r1110 = r3.ᛸᛳᛶᲁ;
                        r1110.getClass();
                        if (r10.ᛸᛳᛶᲁ == null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            r10.ᲇᛲᛲᛳ = i2;
                            r16 = null;
                            r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                            if (Trace.isEnabled()) {
                                Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                            }
                        } else {
                            r16 = null;
                        }
                        r10.ᛸᛳᛶᲁ = r1110;
                        if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                            if (view.getParent() != null) {
                            }
                            if (view.getParent() == null) {
                                ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                                return r16;
                            }
                        }
                        r10.ᲇᛸᛵᛶ();
                        r1110.ᲇᛸᛵᛶ(r10, i2);
                        if (z3) {
                            arrayList = r10.ᲀᛵᛵᲁ;
                            if (arrayList != null) {
                                arrayList.clear();
                            }
                            r10.ᛸᛳᛱᛷ &= -1025;
                            layoutParams = view.getLayoutParams();
                            if (layoutParams instanceof ᲈᲁᲀᲀ) {
                                ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                            }
                            Trace.endSection();
                        }
                        if (z2) {
                            r3.detachViewFromParent(view);
                        }
                        nanoTime2 = r3.getNanoTime() - nanoTime;
                        ᛲᲈᛱᛶ r24 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                        j5 = r24.ᲇᛲᛲᛳ;
                        if (j5 != j2) {
                            nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                        }
                        r24.ᲇᛲᛲᛳ = nanoTime2;
                        accessibilityManager = r3.ᛶᲈᛸ;
                        if (accessibilityManager != null) {
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            r0 = r3.ᛲᛸᛱᛷ;
                            if (r0 != null) {
                                r1 = r0.ᲀᛵᛵᲁ;
                                if (r1 != null) {
                                    WeakHashMap weakHashMap3 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                    accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                                    if (accessibilityDelegate == null) {
                                        obj = r16;
                                    } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                        obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                                    } else {
                                        obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                                    }
                                    if (obj != null) {
                                        r1.ᲀᛵᛵᲁ.put(view, obj);
                                    }
                                }
                                ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                            }
                        }
                        if (r4.ᛲᛲᛸᲈ) {
                            r10.ᛴᛱᛲᛵ = i;
                        }
                        z5 = true;
                    } else {
                        if (r10.ᛷᲈᛸᲀ()) {
                            r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ᛱᛶᛴᛷ r1111 = r3.ᛸᛳᛶᲁ;
                        r1111.getClass();
                        if (r10.ᛸᛳᛶᲁ == null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            r10.ᲇᛲᛲᛳ = i2;
                            r16 = null;
                            r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                            if (Trace.isEnabled()) {
                                Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                            }
                        } else {
                            r16 = null;
                        }
                        r10.ᛸᛳᛶᲁ = r1111;
                        if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                            if (view.getParent() != null) {
                            }
                            if (view.getParent() == null) {
                                ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                                return r16;
                            }
                        }
                        r10.ᲇᛸᛵᛶ();
                        r1111.ᲇᛸᛵᛶ(r10, i2);
                        if (z3) {
                            arrayList = r10.ᲀᛵᛵᲁ;
                            if (arrayList != null) {
                                arrayList.clear();
                            }
                            r10.ᛸᛳᛱᛷ &= -1025;
                            layoutParams = view.getLayoutParams();
                            if (layoutParams instanceof ᲈᲁᲀᲀ) {
                                ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                            }
                            Trace.endSection();
                        }
                        if (z2) {
                            r3.detachViewFromParent(view);
                        }
                        nanoTime2 = r3.getNanoTime() - nanoTime;
                        ᛲᲈᛱᛶ r25 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                        j5 = r25.ᲇᛲᛲᛳ;
                        if (j5 != j2) {
                            nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                        }
                        r25.ᲇᛲᛲᛳ = nanoTime2;
                        accessibilityManager = r3.ᛶᲈᛸ;
                        if (accessibilityManager != null) {
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            r0 = r3.ᛲᛸᛱᛷ;
                            if (r0 != null) {
                                r1 = r0.ᲀᛵᛵᲁ;
                                if (r1 != null) {
                                    WeakHashMap weakHashMap4 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                    accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                                    if (accessibilityDelegate == null) {
                                        obj = r16;
                                    } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                        obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                                    } else {
                                        obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                                    }
                                    if (obj != null) {
                                        r1.ᲀᛵᛵᲁ.put(view, obj);
                                    }
                                }
                                ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                            }
                        }
                        if (r4.ᛲᛲᛸᲈ) {
                            r10.ᛴᛱᛲᛵ = i;
                        }
                        z5 = true;
                    }
                } else {
                    if (r10.ᛷᲈᛸᲀ()) {
                        r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ᛱᛶᛴᛷ r1112 = r3.ᛸᛳᛶᲁ;
                    r1112.getClass();
                    if (r10.ᛸᛳᛶᲁ == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        r10.ᲇᛲᛲᛳ = i2;
                        r16 = null;
                        r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                        if (Trace.isEnabled()) {
                            Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                        }
                    } else {
                        r16 = null;
                    }
                    r10.ᛸᛳᛶᲁ = r1112;
                    if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                        if (view.getParent() != null) {
                        }
                        if (view.getParent() == null) {
                            ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                            return r16;
                        }
                    }
                    r10.ᲇᛸᛵᛶ();
                    r1112.ᲇᛸᛵᛶ(r10, i2);
                    if (z3) {
                        arrayList = r10.ᲀᛵᛵᲁ;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        r10.ᛸᛳᛱᛷ &= -1025;
                        layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof ᲈᲁᲀᲀ) {
                            ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                        }
                        Trace.endSection();
                    }
                    if (z2) {
                        r3.detachViewFromParent(view);
                    }
                    nanoTime2 = r3.getNanoTime() - nanoTime;
                    ᛲᲈᛱᛶ r26 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                    j5 = r26.ᲇᛲᛲᛳ;
                    if (j5 != j2) {
                        nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                    }
                    r26.ᲇᛲᛲᛳ = nanoTime2;
                    accessibilityManager = r3.ᛶᲈᛸ;
                    if (accessibilityManager != null) {
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        r0 = r3.ᛲᛸᛱᛷ;
                        if (r0 != null) {
                            r1 = r0.ᲀᛵᛵᲁ;
                            if (r1 != null) {
                                WeakHashMap weakHashMap5 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                                if (accessibilityDelegate == null) {
                                    obj = r16;
                                } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                    obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                                } else {
                                    obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                                }
                                if (obj != null) {
                                    r1.ᲀᛵᛵᲁ.put(view, obj);
                                }
                            }
                            ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                        }
                    }
                    if (r4.ᛲᛲᛸᲈ) {
                        r10.ᛴᛱᛲᛵ = i;
                    }
                    z5 = true;
                }
            } else {
                if (!ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                }
                i2 = r3.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(i, 0);
                r10.ᛸᛳᛶᲁ = null;
                r10.ᛵᛷᛶ = r3;
                i3 = r10.ᲇᛸᛵᛶ;
                nanoTime = r3.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    j6 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(i3).ᲇᛲᛲᛳ;
                    if (j6 != j2) {
                        if (r10.ᛷᲈᛸᲀ()) {
                            r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ᛱᛶᛴᛷ r1113 = r3.ᛸᛳᛶᲁ;
                        r1113.getClass();
                        if (r10.ᛸᛳᛶᲁ == null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            r10.ᲇᛲᛲᛳ = i2;
                            r16 = null;
                            r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                            if (Trace.isEnabled()) {
                                Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                            }
                        } else {
                            r16 = null;
                        }
                        r10.ᛸᛳᛶᲁ = r1113;
                        if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                            if (view.getParent() != null) {
                            }
                            if (view.getParent() == null) {
                                ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                                return r16;
                            }
                        }
                        r10.ᲇᛸᛵᛶ();
                        r1113.ᲇᛸᛵᛶ(r10, i2);
                        if (z3) {
                            arrayList = r10.ᲀᛵᛵᲁ;
                            if (arrayList != null) {
                                arrayList.clear();
                            }
                            r10.ᛸᛳᛱᛷ &= -1025;
                            layoutParams = view.getLayoutParams();
                            if (layoutParams instanceof ᲈᲁᲀᲀ) {
                                ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                            }
                            Trace.endSection();
                        }
                        if (z2) {
                            r3.detachViewFromParent(view);
                        }
                        nanoTime2 = r3.getNanoTime() - nanoTime;
                        ᛲᲈᛱᛶ r27 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                        j5 = r27.ᲇᛲᛲᛳ;
                        if (j5 != j2) {
                            nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                        }
                        r27.ᲇᛲᛲᛳ = nanoTime2;
                        accessibilityManager = r3.ᛶᲈᛸ;
                        if (accessibilityManager != null) {
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            r0 = r3.ᛲᛸᛱᛷ;
                            if (r0 != null) {
                                r1 = r0.ᲀᛵᛵᲁ;
                                if (r1 != null) {
                                    WeakHashMap weakHashMap6 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                    accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                                    if (accessibilityDelegate == null) {
                                        obj = r16;
                                    } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                        obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                                    } else {
                                        obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                                    }
                                    if (obj != null) {
                                        r1.ᲀᛵᛵᲁ.put(view, obj);
                                    }
                                }
                                ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                            }
                        }
                        if (r4.ᛲᛲᛸᲈ) {
                            r10.ᛴᛱᛲᛵ = i;
                        }
                        z5 = true;
                    } else {
                        if (r10.ᛷᲈᛸᲀ()) {
                            r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ᛱᛶᛴᛷ r1114 = r3.ᛸᛳᛶᲁ;
                        r1114.getClass();
                        if (r10.ᛸᛳᛶᲁ == null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            r10.ᲇᛲᛲᛳ = i2;
                            r16 = null;
                            r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                            if (Trace.isEnabled()) {
                                Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                            }
                        } else {
                            r16 = null;
                        }
                        r10.ᛸᛳᛶᲁ = r1114;
                        if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                            if (view.getParent() != null) {
                            }
                            if (view.getParent() == null) {
                                ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                                return r16;
                            }
                        }
                        r10.ᲇᛸᛵᛶ();
                        r1114.ᲇᛸᛵᛶ(r10, i2);
                        if (z3) {
                            arrayList = r10.ᲀᛵᛵᲁ;
                            if (arrayList != null) {
                                arrayList.clear();
                            }
                            r10.ᛸᛳᛱᛷ &= -1025;
                            layoutParams = view.getLayoutParams();
                            if (layoutParams instanceof ᲈᲁᲀᲀ) {
                                ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                            }
                            Trace.endSection();
                        }
                        if (z2) {
                            r3.detachViewFromParent(view);
                        }
                        nanoTime2 = r3.getNanoTime() - nanoTime;
                        ᛲᲈᛱᛶ r28 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                        j5 = r28.ᲇᛲᛲᛳ;
                        if (j5 != j2) {
                            nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                        }
                        r28.ᲇᛲᛲᛳ = nanoTime2;
                        accessibilityManager = r3.ᛶᲈᛸ;
                        if (accessibilityManager != null) {
                            if (view.getImportantForAccessibility() == 0) {
                                view.setImportantForAccessibility(1);
                            }
                            r0 = r3.ᛲᛸᛱᛷ;
                            if (r0 != null) {
                                r1 = r0.ᲀᛵᛵᲁ;
                                if (r1 != null) {
                                    WeakHashMap weakHashMap7 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                    accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                                    if (accessibilityDelegate == null) {
                                        obj = r16;
                                    } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                        obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                                    } else {
                                        obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                                    }
                                    if (obj != null) {
                                        r1.ᲀᛵᛵᲁ.put(view, obj);
                                    }
                                }
                                ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                            }
                        }
                        if (r4.ᛲᛲᛸᲈ) {
                            r10.ᛴᛱᛲᛵ = i;
                        }
                        z5 = true;
                    }
                } else {
                    if (r10.ᛷᲈᛸᲀ()) {
                        r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ᛱᛶᛴᛷ r1115 = r3.ᛸᛳᛶᲁ;
                    r1115.getClass();
                    if (r10.ᛸᛳᛶᲁ == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        r10.ᲇᛲᛲᛳ = i2;
                        r16 = null;
                        r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                        if (Trace.isEnabled()) {
                            Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                        }
                    } else {
                        r16 = null;
                    }
                    r10.ᛸᛳᛶᲁ = r1115;
                    if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                        if (view.getParent() != null) {
                        }
                        if (view.getParent() == null) {
                            ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                            return r16;
                        }
                    }
                    r10.ᲇᛸᛵᛶ();
                    r1115.ᲇᛸᛵᛶ(r10, i2);
                    if (z3) {
                        arrayList = r10.ᲀᛵᛵᲁ;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        r10.ᛸᛳᛱᛷ &= -1025;
                        layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof ᲈᲁᲀᲀ) {
                            ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                        }
                        Trace.endSection();
                    }
                    if (z2) {
                        r3.detachViewFromParent(view);
                    }
                    nanoTime2 = r3.getNanoTime() - nanoTime;
                    ᛲᲈᛱᛶ r29 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                    j5 = r29.ᲇᛲᛲᛳ;
                    if (j5 != j2) {
                        nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                    }
                    r29.ᲇᛲᛲᛳ = nanoTime2;
                    accessibilityManager = r3.ᛶᲈᛸ;
                    if (accessibilityManager != null) {
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        r0 = r3.ᛲᛸᛱᛷ;
                        if (r0 != null) {
                            r1 = r0.ᲀᛵᛵᲁ;
                            if (r1 != null) {
                                WeakHashMap weakHashMap8 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                                if (accessibilityDelegate == null) {
                                    obj = r16;
                                } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                    obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                                } else {
                                    obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                                }
                                if (obj != null) {
                                    r1.ᲀᛵᛵᲁ.put(view, obj);
                                }
                            }
                            ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                        }
                    }
                    if (r4.ᛲᛲᛸᲈ) {
                        r10.ᛴᛱᛲᛵ = i;
                    }
                    z5 = true;
                }
            }
        } else if (r10.ᛴᛱᛲᛵ()) {
            if (!ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
            }
            i2 = r3.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(i, 0);
            r10.ᛸᛳᛶᲁ = null;
            r10.ᛵᛷᛶ = r3;
            i3 = r10.ᲇᛸᛵᛶ;
            nanoTime = r3.getNanoTime();
            if (j != Long.MAX_VALUE) {
                j6 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(i3).ᲇᛲᛲᛳ;
                if (j6 != j2) {
                    if (r10.ᛷᲈᛸᲀ()) {
                        r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ᛱᛶᛴᛷ r1116 = r3.ᛸᛳᛶᲁ;
                    r1116.getClass();
                    if (r10.ᛸᛳᛶᲁ == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        r10.ᲇᛲᛲᛳ = i2;
                        r16 = null;
                        r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                        if (Trace.isEnabled()) {
                            Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                        }
                    } else {
                        r16 = null;
                    }
                    r10.ᛸᛳᛶᲁ = r1116;
                    if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                        if (view.getParent() != null) {
                        }
                        if (view.getParent() == null) {
                            ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                            return r16;
                        }
                    }
                    r10.ᲇᛸᛵᛶ();
                    r1116.ᲇᛸᛵᛶ(r10, i2);
                    if (z3) {
                        arrayList = r10.ᲀᛵᛵᲁ;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        r10.ᛸᛳᛱᛷ &= -1025;
                        layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof ᲈᲁᲀᲀ) {
                            ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                        }
                        Trace.endSection();
                    }
                    if (z2) {
                        r3.detachViewFromParent(view);
                    }
                    nanoTime2 = r3.getNanoTime() - nanoTime;
                    ᛲᲈᛱᛶ r210 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                    j5 = r210.ᲇᛲᛲᛳ;
                    if (j5 != j2) {
                        nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                    }
                    r210.ᲇᛲᛲᛳ = nanoTime2;
                    accessibilityManager = r3.ᛶᲈᛸ;
                    if (accessibilityManager != null) {
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        r0 = r3.ᛲᛸᛱᛷ;
                        if (r0 != null) {
                            r1 = r0.ᲀᛵᛵᲁ;
                            if (r1 != null) {
                                WeakHashMap weakHashMap9 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                                if (accessibilityDelegate == null) {
                                    obj = r16;
                                } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                    obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                                } else {
                                    obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                                }
                                if (obj != null) {
                                    r1.ᲀᛵᛵᲁ.put(view, obj);
                                }
                            }
                            ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                        }
                    }
                    if (r4.ᛲᛲᛸᲈ) {
                        r10.ᛴᛱᛲᛵ = i;
                    }
                    z5 = true;
                } else {
                    if (r10.ᛷᲈᛸᲀ()) {
                        r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ᛱᛶᛴᛷ r1117 = r3.ᛸᛳᛶᲁ;
                    r1117.getClass();
                    if (r10.ᛸᛳᛶᲁ == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        r10.ᲇᛲᛲᛳ = i2;
                        r16 = null;
                        r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                        if (Trace.isEnabled()) {
                            Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                        }
                    } else {
                        r16 = null;
                    }
                    r10.ᛸᛳᛶᲁ = r1117;
                    if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                        if (view.getParent() != null) {
                        }
                        if (view.getParent() == null) {
                            ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                            return r16;
                        }
                    }
                    r10.ᲇᛸᛵᛶ();
                    r1117.ᲇᛸᛵᛶ(r10, i2);
                    if (z3) {
                        arrayList = r10.ᲀᛵᛵᲁ;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        r10.ᛸᛳᛱᛷ &= -1025;
                        layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof ᲈᲁᲀᲀ) {
                            ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                        }
                        Trace.endSection();
                    }
                    if (z2) {
                        r3.detachViewFromParent(view);
                    }
                    nanoTime2 = r3.getNanoTime() - nanoTime;
                    ᛲᲈᛱᛶ r211 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                    j5 = r211.ᲇᛲᛲᛳ;
                    if (j5 != j2) {
                        nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                    }
                    r211.ᲇᛲᛲᛳ = nanoTime2;
                    accessibilityManager = r3.ᛶᲈᛸ;
                    if (accessibilityManager != null) {
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        r0 = r3.ᛲᛸᛱᛷ;
                        if (r0 != null) {
                            r1 = r0.ᲀᛵᛵᲁ;
                            if (r1 != null) {
                                WeakHashMap weakHashMap10 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                                if (accessibilityDelegate == null) {
                                    obj = r16;
                                } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                    obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                                } else {
                                    obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                                }
                                if (obj != null) {
                                    r1.ᲀᛵᛵᲁ.put(view, obj);
                                }
                            }
                            ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                        }
                    }
                    if (r4.ᛲᛲᛸᲈ) {
                        r10.ᛴᛱᛲᛵ = i;
                    }
                    z5 = true;
                }
            } else {
                if (r10.ᛷᲈᛸᲀ()) {
                    r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                    z2 = true;
                } else {
                    z2 = false;
                }
                ᛱᛶᛴᛷ r1118 = r3.ᛸᛳᛶᲁ;
                r1118.getClass();
                if (r10.ᛸᛳᛶᲁ == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    r10.ᲇᛲᛲᛳ = i2;
                    r16 = null;
                    r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                    if (Trace.isEnabled()) {
                        Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                    }
                } else {
                    r16 = null;
                }
                r10.ᛸᛳᛶᲁ = r1118;
                if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                    if (view.getParent() != null) {
                    }
                    if (view.getParent() == null) {
                        ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                        return r16;
                    }
                }
                r10.ᲇᛸᛵᛶ();
                r1118.ᲇᛸᛵᛶ(r10, i2);
                if (z3) {
                    arrayList = r10.ᲀᛵᛵᲁ;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    r10.ᛸᛳᛱᛷ &= -1025;
                    layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ᲈᲁᲀᲀ) {
                        ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                    }
                    Trace.endSection();
                }
                if (z2) {
                    r3.detachViewFromParent(view);
                }
                nanoTime2 = r3.getNanoTime() - nanoTime;
                ᛲᲈᛱᛶ r212 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                j5 = r212.ᲇᛲᛲᛳ;
                if (j5 != j2) {
                    nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                }
                r212.ᲇᛲᛲᛳ = nanoTime2;
                accessibilityManager = r3.ᛶᲈᛸ;
                if (accessibilityManager != null) {
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    r0 = r3.ᛲᛸᛱᛷ;
                    if (r0 != null) {
                        r1 = r0.ᲀᛵᛵᲁ;
                        if (r1 != null) {
                            WeakHashMap weakHashMap11 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                            accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                            if (accessibilityDelegate == null) {
                                obj = r16;
                            } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                            } else {
                                obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                            }
                            if (obj != null) {
                                r1.ᲀᛵᛵᲁ.put(view, obj);
                            }
                        }
                        ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                    }
                }
                if (r4.ᛲᛲᛸᲈ) {
                    r10.ᛴᛱᛲᛵ = i;
                }
                z5 = true;
            }
        } else {
            if (!ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
            }
            i2 = r3.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(i, 0);
            r10.ᛸᛳᛶᲁ = null;
            r10.ᛵᛷᛶ = r3;
            i3 = r10.ᲇᛸᛵᛶ;
            nanoTime = r3.getNanoTime();
            if (j != Long.MAX_VALUE) {
                j6 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(i3).ᲇᛲᛲᛳ;
                if (j6 != j2) {
                    if (r10.ᛷᲈᛸᲀ()) {
                        r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ᛱᛶᛴᛷ r1119 = r3.ᛸᛳᛶᲁ;
                    r1119.getClass();
                    if (r10.ᛸᛳᛶᲁ == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        r10.ᲇᛲᛲᛳ = i2;
                        r16 = null;
                        r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                        if (Trace.isEnabled()) {
                            Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                        }
                    } else {
                        r16 = null;
                    }
                    r10.ᛸᛳᛶᲁ = r1119;
                    if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                        if (view.getParent() != null) {
                        }
                        if (view.getParent() == null) {
                            ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                            return r16;
                        }
                    }
                    r10.ᲇᛸᛵᛶ();
                    r1119.ᲇᛸᛵᛶ(r10, i2);
                    if (z3) {
                        arrayList = r10.ᲀᛵᛵᲁ;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        r10.ᛸᛳᛱᛷ &= -1025;
                        layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof ᲈᲁᲀᲀ) {
                            ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                        }
                        Trace.endSection();
                    }
                    if (z2) {
                        r3.detachViewFromParent(view);
                    }
                    nanoTime2 = r3.getNanoTime() - nanoTime;
                    ᛲᲈᛱᛶ r213 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                    j5 = r213.ᲇᛲᛲᛳ;
                    if (j5 != j2) {
                        nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                    }
                    r213.ᲇᛲᛲᛳ = nanoTime2;
                    accessibilityManager = r3.ᛶᲈᛸ;
                    if (accessibilityManager != null) {
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        r0 = r3.ᛲᛸᛱᛷ;
                        if (r0 != null) {
                            r1 = r0.ᲀᛵᛵᲁ;
                            if (r1 != null) {
                                WeakHashMap weakHashMap12 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                                if (accessibilityDelegate == null) {
                                    obj = r16;
                                } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                    obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                                } else {
                                    obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                                }
                                if (obj != null) {
                                    r1.ᲀᛵᛵᲁ.put(view, obj);
                                }
                            }
                            ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                        }
                    }
                    if (r4.ᛲᛲᛸᲈ) {
                        r10.ᛴᛱᛲᛵ = i;
                    }
                    z5 = true;
                } else {
                    if (r10.ᛷᲈᛸᲀ()) {
                        r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ᛱᛶᛴᛷ r11110 = r3.ᛸᛳᛶᲁ;
                    r11110.getClass();
                    if (r10.ᛸᛳᛶᲁ == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        r10.ᲇᛲᛲᛳ = i2;
                        r16 = null;
                        r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                        if (Trace.isEnabled()) {
                            Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                        }
                    } else {
                        r16 = null;
                    }
                    r10.ᛸᛳᛶᲁ = r11110;
                    if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                        if (view.getParent() != null) {
                        }
                        if (view.getParent() == null) {
                            ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                            return r16;
                        }
                    }
                    r10.ᲇᛸᛵᛶ();
                    r11110.ᲇᛸᛵᛶ(r10, i2);
                    if (z3) {
                        arrayList = r10.ᲀᛵᛵᲁ;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        r10.ᛸᛳᛱᛷ &= -1025;
                        layoutParams = view.getLayoutParams();
                        if (layoutParams instanceof ᲈᲁᲀᲀ) {
                            ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                        }
                        Trace.endSection();
                    }
                    if (z2) {
                        r3.detachViewFromParent(view);
                    }
                    nanoTime2 = r3.getNanoTime() - nanoTime;
                    ᛲᲈᛱᛶ r214 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                    j5 = r214.ᲇᛲᛲᛳ;
                    if (j5 != j2) {
                        nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                    }
                    r214.ᲇᛲᛲᛳ = nanoTime2;
                    accessibilityManager = r3.ᛶᲈᛸ;
                    if (accessibilityManager != null) {
                        if (view.getImportantForAccessibility() == 0) {
                            view.setImportantForAccessibility(1);
                        }
                        r0 = r3.ᛲᛸᛱᛷ;
                        if (r0 != null) {
                            r1 = r0.ᲀᛵᛵᲁ;
                            if (r1 != null) {
                                WeakHashMap weakHashMap13 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                                accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                                if (accessibilityDelegate == null) {
                                    obj = r16;
                                } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                    obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                                } else {
                                    obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                                }
                                if (obj != null) {
                                    r1.ᲀᛵᛵᲁ.put(view, obj);
                                }
                            }
                            ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                        }
                    }
                    if (r4.ᛲᛲᛸᲈ) {
                        r10.ᛴᛱᛲᛵ = i;
                    }
                    z5 = true;
                }
            } else {
                if (r10.ᛷᲈᛸᲀ()) {
                    r3.attachViewToParent(view, r3.getChildCount(), view.getLayoutParams());
                    z2 = true;
                } else {
                    z2 = false;
                }
                ᛱᛶᛴᛷ r11111 = r3.ᛸᛳᛶᲁ;
                r11111.getClass();
                if (r10.ᛸᛳᛶᲁ == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    r10.ᲇᛲᛲᛳ = i2;
                    r16 = null;
                    r10.ᛸᛳᛱᛷ = (r10.ᛸᛳᛱᛷ & (-520)) | 1;
                    if (Trace.isEnabled()) {
                        Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(r10.ᲇᛸᛵᛶ)));
                    }
                } else {
                    r16 = null;
                }
                r10.ᛸᛳᛶᲁ = r11111;
                if (ᛶᲇᛸᛵ.ᛴᲀᛵᲈ) {
                    if (view.getParent() != null) {
                    }
                    if (view.getParent() == null) {
                        ᛶᲀᲁᛲ.ᛵᲇᛴᲇ(r10, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                        return r16;
                    }
                }
                r10.ᲇᛸᛵᛶ();
                r11111.ᲇᛸᛵᛶ(r10, i2);
                if (z3) {
                    arrayList = r10.ᲀᛵᛵᲁ;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    r10.ᛸᛳᛱᛷ &= -1025;
                    layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ᲈᲁᲀᲀ) {
                        ((ᲈᲁᲀᲀ) layoutParams).ᲇᛲᛲᛳ = true;
                    }
                    Trace.endSection();
                }
                if (z2) {
                    r3.detachViewFromParent(view);
                }
                nanoTime2 = r3.getNanoTime() - nanoTime;
                ᛲᲈᛱᛶ r215 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ(r10.ᲇᛸᛵᛶ);
                j5 = r215.ᲇᛲᛲᛳ;
                if (j5 != j2) {
                    nanoTime2 = (nanoTime2 / j4) + ((j5 / j4) * j3);
                }
                r215.ᲇᛲᛲᛳ = nanoTime2;
                accessibilityManager = r3.ᛶᲈᛸ;
                if (accessibilityManager != null) {
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    r0 = r3.ᛲᛸᛱᛷ;
                    if (r0 != null) {
                        r1 = r0.ᲀᛵᛵᲁ;
                        if (r1 != null) {
                            WeakHashMap weakHashMap14 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                            accessibilityDelegate = ᛷᛷᲁ.ᛶᛴᛵᲁ(view);
                            if (accessibilityDelegate == null) {
                                obj = r16;
                            } else if (accessibilityDelegate instanceof ᛲᛵᛱᛲ) {
                                obj = ((ᛲᛵᛱᛲ) accessibilityDelegate).ᛶᛴᛵᲁ;
                            } else {
                                obj = new ᛳᛷᲀᛵ(accessibilityDelegate);
                            }
                            if (obj != null) {
                                r1.ᲀᛵᛵᲁ.put(view, obj);
                            }
                        }
                        ᛶᛷᛶᛵ.ᛸᛲᛵᲁ(view, r1);
                    }
                }
                if (r4.ᛲᛲᛸᲈ) {
                    r10.ᛴᛱᛲᛵ = i;
                }
                z5 = true;
            }
        }
        layoutParams2 = view.getLayoutParams();
        if (layoutParams2 == null) {
            r2 = (ᲈᲁᲀᲀ) r3.generateDefaultLayoutParams();
            view.setLayoutParams(r2);
        } else if (r3.checkLayoutParams(layoutParams2)) {
            r2 = (ᲈᲁᲀᲀ) r3.generateLayoutParams(layoutParams2);
            view.setLayoutParams(r2);
        } else {
            r2 = (ᲈᲁᲀᲀ) layoutParams2;
        }
        r2.ᛶᛴᛵᲁ = r10;
        r2.ᛸᛲᛵᲁ = !z && z5;
        return r10;
    }

    public final void ᛸᛲᛵᲁ() {
        ᛶᲇᛸᛵ r2;
        ᛱᛶᛴᛷ r1;
        ᛸᛴᲇᛴ r0 = this.ᛲᛲᛸᲈ;
        if (r0 == null || (r1 = (r2 = this.ᲁᲈᲁᛶ).ᛸᛳᛶᲁ) == null || !r2.ᛶᛱᛳᛸ) {
            return;
        }
        r0.ᲇᛲᛲᛳ.add(r1);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac A[LOOP:2: B:45:0x009f->B:49:0x00ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x00af A[EDGE_INSN: B:79:0x00af->B:50:0x00af BREAK  A[LOOP:1: B:41:0x008b->B:48:0x00a9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00af A[EDGE_INSN: B:80:0x00af->B:50:0x00af BREAK  A[LOOP:1: B:41:0x008b->B:48:0x00a9, LOOP_LABEL: LOOP:1: B:41:0x008b->B:48:0x00a9], SYNTHETIC] */
    public final void ᛸᛳᛱᛷ(ᛳᛵᲁᲈ r13) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        ᛶᲇᛸᛵ r0 = this.ᲁᲈᲁᛶ;
        ᲇᛱᲀᲇ r1 = r0.ᛳᛵᲀᛶ;
        boolean z3 = r13.ᲀᛵᛵᲁ();
        View view = r13.ᛶᛴᛵᲁ;
        boolean z4 = false;
        boolean z5 = true;
        if (z3 || view.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(r13.ᲀᛵᛵᲁ());
            sb.append(" isAttached:");
            sb.append(view.getParent() != null);
            sb.append(r0.ᲁᛵᛵᛶ());
            throw new IllegalArgumentException(sb.toString());
        }
        if (r13.ᛷᲈᛸᲀ()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(r13);
            ᛱᛶᲁᛸ.ᲀᛵᛵᲁ(sb2, r0.ᲁᛵᛵᛶ());
            return;
        }
        if (r13.ᲇᲈᛱᛵ()) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(r0.ᲁᛵᛵᛶ()));
            return;
        }
        if ((r13.ᛸᛳᛱᛷ & 16) == 0) {
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            if (view.hasTransientState()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        boolean z6 = ᛶᲇᛸᛵ.ᛴᲀᛵᲈ;
        ArrayList arrayList = this.ᲇᛲᛲᛳ;
        if (z6 && arrayList.contains(r13)) {
            StringBuilder sb3 = new StringBuilder("cached view received recycle internal? ");
            sb3.append(r13);
            ᛱᛶᲁᛸ.ᲀᛵᛵᲁ(sb3, r0.ᲁᛵᛵᛶ());
            return;
        }
        if (r13.ᲁᲈᲁᛶ()) {
            if (this.ᛴᛱᛲᛵ <= 0 || (r13.ᛸᛳᛱᛷ & 526) != 0) {
                z2 = false;
            } else {
                int size = arrayList.size();
                if (size >= this.ᛴᛱᛲᛵ && size > 0) {
                    ᛲᛲᛸᲈ(0);
                    size--;
                }
                if (size > 0) {
                    int i5 = r13.ᲇᛲᛲᛳ;
                    if (((int[]) r1.ᲈᛵᲇᛶ) != null) {
                        int i6 = r1.ᛸᛲᛵᲁ << 1;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= i6) {
                                i = size - 1;
                                loop1: while (i >= 0) {
                                    i2 = ((ᛳᛵᲁᲈ) arrayList.get(i)).ᲇᛲᛲᛳ;
                                    if (((int[]) r1.ᲈᛵᲇᛶ) != null) {
                                        break;
                                    }
                                    i3 = r1.ᛸᛲᛵᲁ << 1;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < i3) {
                                            break loop1;
                                        } else if (((int[]) r1.ᲈᛵᲇᛶ)[i4] == i2) {
                                            break;
                                        } else {
                                            i4 += 2;
                                        }
                                    }
                                    i--;
                                }
                                size = i + 1;
                            } else if (((int[]) r1.ᲈᛵᲇᛶ)[i7] != i5) {
                                i7 += 2;
                            }
                        }
                    } else {
                        i = size - 1;
                        loop1: while (i >= 0) {
                            i2 = ((ᛳᛵᲁᲈ) arrayList.get(i)).ᲇᛲᛲᛳ;
                            if (((int[]) r1.ᲈᛵᲇᛶ) != null) {
                                break;
                                break;
                            }
                            i3 = r1.ᛸᛲᛵᲁ << 1;
                            i4 = 0;
                            while (true) {
                                if (i4 < i3) {
                                    break loop1;
                                    break loop1;
                                } else if (((int[]) r1.ᲈᛵᲇᛶ)[i4] == i2) {
                                    break;
                                } else {
                                    i4 += 2;
                                }
                            }
                            i--;
                        }
                        size = i + 1;
                    }
                }
                arrayList.add(size, r13);
                z2 = true;
            }
            if (z2) {
                z5 = false;
            } else {
                ᛶᛴᛵᲁ(r13, true);
            }
            z4 = z2;
        } else {
            if (ᛶᲇᛸᛵ.ᲈᛳᲇᛸ) {
                Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists".concat(r0.ᲁᛵᛵᛶ()));
            }
            z5 = false;
        }
        r0.ᲁᲈᛳᛸ.ᛶᛷᛷᛶ(r13);
        if (z4 || z5 || !z) {
            return;
        }
        ᛵᛳᲁᲈ.ᲇᛲᛲᛳ(view);
        r13.ᛸᛳᛶᲁ = null;
        r13.ᛵᛷᛶ = null;
    }

    public final void ᲀᛵᛵᲁ(View view) {
        ᛸᛲᛸᲈ r0;
        ᛳᛵᲁᲈ r4 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
        int i = r4.ᛸᛳᛱᛷ & 12;
        ᛶᲇᛸᛵ r1 = this.ᲁᲈᲁᛶ;
        if (i == 0 && r4.ᲁᲈᛳᛸ() && (r0 = r1.ᛶᛱᛸᛲ) != null) {
            ᛸᲇᲀᛲ r2 = (ᛸᲇᲀᛲ) r0;
            if (r4.ᲇᛸᛵᛶ().isEmpty() && r2.ᛲᛲᛸᲈ && !r4.ᛲᛲᛸᲈ()) {
                ArrayList arrayList = this.ᲈᛵᲇᛶ;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.ᲈᛵᲇᛶ = arrayList;
                }
                r4.ᛶᛲᲁᲀ = this;
                r4.ᲁᛱᲇᛳ = true;
                arrayList.add(r4);
                return;
            }
        }
        if (r4.ᛲᛲᛸᲈ() && !r4.ᛸᛳᛱᛷ()) {
            r1.ᛸᛳᛶᲁ.getClass();
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(r1.ᲁᛵᛵᛶ()));
        } else {
            r4.ᛶᛲᲁᲀ = this;
            r4.ᲁᛱᲇᛳ = false;
            this.ᛶᛴᛵᲁ.add(r4);
        }
    }

    public final void ᲁᲈᛳᛸ(ᛳᛵᲁᲈ r2) {
        if (r2.ᲁᛱᲇᛳ) {
            this.ᲈᛵᲇᛶ.remove(r2);
        } else {
            this.ᛶᛴᛵᲁ.remove(r2);
        }
        r2.ᛶᛲᲁᲀ = null;
        r2.ᲁᛱᲇᛳ = false;
        r2.ᛸᛳᛱᛷ &= -33;
    }

    public final void ᲁᲈᲁᛶ(View view) {
        ᛳᛵᲁᲈ r0 = ᛶᲇᛸᛵ.ᛶᛲᲈᲈ(view);
        boolean z = r0.ᛷᲈᛸᲀ();
        ᛶᲇᛸᛵ r2 = this.ᲁᲈᲁᛶ;
        if (z) {
            r2.removeDetachedView(view, false);
        }
        if (r0.ᲀᛵᛵᲁ()) {
            r0.ᛶᛲᲁᲀ.ᲁᲈᛳᛸ(r0);
        } else if (r0.ᛵᛷᛶ()) {
            r0.ᛸᛳᛱᛷ &= -33;
        }
        ᛸᛳᛱᛷ(r0);
        if (r2.ᛶᛱᛸᛲ == null || r0.ᲁᲈᲁᛶ()) {
            return;
        }
        r2.ᛶᛱᛸᛲ.ᛸᛲᛵᲁ(r0);
    }

    public final ᛸᛴᲇᛴ ᲇᛲᛲᛳ() {
        if (this.ᛲᛲᛸᲈ == null) {
            ᛸᛴᲇᛴ r0 = new ᛸᛴᲇᛴ();
            r0.ᛶᛴᛵᲁ = new SparseArray();
            r0.ᲈᛵᲇᛶ = 0;
            r0.ᲇᛲᛲᛳ = Collections.newSetFromMap(new IdentityHashMap());
            this.ᛲᛲᛸᲈ = r0;
            ᛸᛲᛵᲁ();
        }
        return this.ᛲᛲᛸᲈ;
    }

    public final void ᲇᛸᛵᛶ(ᛱᛶᛴᛷ r4, boolean z) {
        ᛸᛴᲇᛴ r3 = this.ᛲᛲᛸᲈ;
        if (r3 != null) {
            SparseArray sparseArray = r3.ᛶᛴᛵᲁ;
            Set set = r3.ᲇᛲᛲᛳ;
            set.remove(r4);
            if (set.size() != 0 || z) {
                return;
            }
            for (int i = 0; i < sparseArray.size(); i++) {
                ArrayList arrayList = ((ᛲᲈᛱᛶ) sparseArray.get(sparseArray.keyAt(i))).ᛶᛴᛵᲁ;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ᛵᛳᲁᲈ.ᲇᛲᛲᛳ(((ᛳᛵᲁᲈ) arrayList.get(i2)).ᛶᛴᛵᲁ);
                }
            }
        }
    }

    public final int ᲈᛵᲇᛶ(int i) {
        ᛶᲇᛸᛵ r4 = this.ᲁᲈᲁᛶ;
        ᲈᛱᲁᛵ r0 = r4.ᛱᲀᛲᲀ;
        if (i >= 0 && i < r0.ᲈᛵᲇᛶ()) {
            return !r0.ᛲᛲᛸᲈ ? i : r4.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(i, 0);
        }
        StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("invalid position ", i, ". State item count is ");
        sb.append(r0.ᲈᛵᲇᛶ());
        sb.append(r4.ᲁᛵᛵᛶ());
        throw new IndexOutOfBoundsException(sb.toString());
    }
}

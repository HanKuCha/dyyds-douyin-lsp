package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import yyds.ᛱᛶᛴᛷ;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛱᲀᛳᛷ;
import yyds.ᛳᛵᲁᲈ;
import yyds.ᛳᲀᛴᲈ;
import yyds.ᛴᛲᲈᲇ;
import yyds.ᛴᲁᛲᛱ;
import yyds.ᛵᛷᲇᛶ;
import yyds.ᛵᛸᲈᲀ;
import yyds.ᛵᲈᛶᲀ;
import yyds.ᛶᛷᛶᛵ;
import yyds.ᛶᲀᛸᛱ;
import yyds.ᛶᲇᛸᛵ;
import yyds.ᛸᛳᛸᲁ;
import yyds.ᛸᛴᲇ;
import yyds.ᲁᛴᛸᛱ;
import yyds.ᲇᛱᲀᲇ;
import yyds.ᲈᛱᲁᛵ;
import yyds.ᲈᲁᲀᲀ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public static final Set ᛴᛸᲁᛷ = Collections.unmodifiableSet(new HashSet(Arrays.asList(17, 66, 33, 130)));
    public final ᛸᛴᲇ ᛵᛱᛲᛴ;
    public View[] ᛵᛸᛵᛴ;
    public final Rect ᛶᛲᲈᲈ;
    public int ᛶᛵ;
    public int[] ᛶᲈᛸ;
    public final SparseIntArray ᛷᲀᛴᛱ;
    public int ᲀᲈᛳᲁ;
    public final SparseIntArray ᲁᛱᲀᲈ;
    public int ᲁᛳᛵᲀ;
    public int ᲇᛱᲈᛵ;
    public boolean ᲇᛵᲀᛷ;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.ᲇᛵᲀᛷ = false;
        this.ᲀᲈᛳᲁ = -1;
        this.ᲁᛱᲀᲈ = new SparseIntArray();
        this.ᛷᲀᛴᛱ = new SparseIntArray();
        this.ᛵᛱᛲᛴ = new ᛸᛴᲇ((byte) 27);
        this.ᛶᛲᲈᲈ = new Rect();
        this.ᲇᛱᲈᛵ = -1;
        this.ᲁᛳᛵᲀ = -1;
        this.ᛶᛵ = -1;
        ᛶᲁᛸᛵ(ᛵᛷᲇᛶ.ᛷᲀᛴᛱ(context, attributeSet, i, i2).ᲈᛵᲇᛶ);
    }

    public final int ᛱᛳᲀᛳ(int i) {
        int i2 = this.ᲇᲈᛱᛵ;
        ᛶᲇᛸᛵ r1 = this.ᲈᛵᲇᛶ;
        return i2 == 0 ? ᛸᛶᛴᛴ(i, r1.ᲁᲈᲁᛶ, r1.ᛱᲀᛲᲀ) : ᛵᲁᲈᲁ(i, r1.ᲁᲈᲁᛶ, r1.ᛱᲀᛲᲀ);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x018e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0194  */
    /* JADX WARN: Code duplicated, block: B:111:0x0196 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:129:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:130:0x01fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x0260 A[EDGE_INSN: B:149:0x0260->B:150:0x0261 BREAK  A[LOOP:2: B:113:0x01a2->B:121:0x01ca]] */
    /* JADX WARN: Code duplicated, block: B:151:0x0263  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, yyds.ᛵᛷᲇᛶ
    public final boolean ᛱᲀᛲᲀ(int i, Bundle bundle) {
        View view;
        ᛳᛵᲁᲈ r12;
        int iIntValue;
        int i2;
        if (i == ((AccessibilityNodeInfo.AccessibilityAction) ᛵᛸᲈᲀ.ᲀᛵᛵᲁ.ᛶᛴᛵᲁ).getId() && i != -1) {
            int i3 = 0;
            while (true) {
                if (i3 >= ᛸᛴᲈᛳ()) {
                    view = null;
                    break;
                }
                if (ᛵᲇᛴᲇ(i3).isAccessibilityFocused()) {
                    view = ᛵᲇᛴᲇ(i3);
                    break;
                }
                i3++;
            }
            if (view != null && bundle != null) {
                int i4 = bundle.getInt("android.view.accessibility.action.ARGUMENT_DIRECTION_INT", -1);
                if (ᛴᛸᲁᛷ.contains(Integer.valueOf(i4)) && (r12 = this.ᲈᛵᲇᛶ.ᛵᛱᛲᛴ(view)) != null) {
                    int i5 = r12.ᲈᛵᲇᛶ();
                    int i6 = ᲈᲀᛸᛲ(i5);
                    int i7 = ᛱᛳᲀᛳ(i5);
                    if (i6 >= 0 && i7 >= 0) {
                        if (!ᲇᛵᲀᛸ(i5).contains(Integer.valueOf(this.ᲁᛳᛵᲀ)) || !ᛳᲁᛳᲇ(ᛱᛳᲀᛳ(i5), i5).contains(Integer.valueOf(this.ᛶᛵ))) {
                            this.ᲁᛳᛵᲀ = i6;
                            this.ᛶᛵ = i7;
                        }
                        int i8 = this.ᲁᛳᛵᲀ;
                        if (i8 == -1) {
                            i8 = i6;
                        }
                        int i9 = this.ᛶᛵ;
                        if (i9 != -1) {
                            i7 = i9;
                        }
                        if (i4 == 17) {
                            iIntValue = i5 - 1;
                            while (true) {
                                if (iIntValue >= 0) {
                                    int i10 = ᲈᲀᛸᛲ(iIntValue);
                                    int i11 = ᛱᛳᲀᛳ(iIntValue);
                                    if (i10 >= 0 && i11 >= 0) {
                                        if (this.ᲇᲈᛱᛵ != 1) {
                                            if (ᲇᛵᲀᛸ(iIntValue).contains(Integer.valueOf(i8)) && i11 < i7) {
                                                this.ᛶᛵ = i11;
                                                break;
                                            }
                                            iIntValue--;
                                        } else {
                                            if ((i10 == i8 && i11 < i7) || i10 < i8) {
                                                this.ᲁᛳᛵᲀ = i10;
                                                this.ᛶᛵ = i11;
                                                break;
                                            }
                                            iIntValue--;
                                        }
                                    }
                                }
                                iIntValue = -1;
                                break;
                            }
                            if (iIntValue == -1) {
                                if (i4 == 17) {
                                    if (i4 == 66) {
                                        if (i6 >= 0) {
                                            iIntValue = -1;
                                            break;
                                        }
                                        iIntValue = -1;
                                        break;
                                    }
                                } else {
                                    if (i6 >= 0) {
                                        iIntValue = -1;
                                        break;
                                    }
                                    iIntValue = -1;
                                    break;
                                }
                            }
                            if (iIntValue != -1) {
                                ᛲᛶᲀᲀ(iIntValue);
                                this.ᲇᛱᲈᛵ = iIntValue;
                                return true;
                            }
                        } else if (i4 == 33) {
                            iIntValue = i5 - 1;
                            while (true) {
                                if (iIntValue >= 0) {
                                    int i12 = ᲈᲀᛸᛲ(iIntValue);
                                    int i13 = ᛱᛳᲀᛳ(iIntValue);
                                    if (i12 >= 0 && i13 >= 0) {
                                        if (this.ᲇᲈᛱᛵ != 1) {
                                            if (i12 < i8 && i13 == i7) {
                                                this.ᲁᛳᛵᲀ = ((Integer) Collections.max(ᲇᛵᲀᛸ(iIntValue))).intValue();
                                                break;
                                            }
                                            iIntValue--;
                                        } else {
                                            if (i12 < i8 && ᛳᲁᛳᲇ(ᛱᛳᲀᛳ(iIntValue), iIntValue).contains(Integer.valueOf(i7))) {
                                                this.ᲁᛳᛵᲀ = i12;
                                                break;
                                            }
                                            iIntValue--;
                                        }
                                    }
                                }
                                iIntValue = -1;
                                break;
                            }
                            if (iIntValue == -1) {
                                if (i4 == 17) {
                                    if (i4 == 66) {
                                        if (i6 >= 0) {
                                            iIntValue = -1;
                                            break;
                                        }
                                        iIntValue = -1;
                                        break;
                                    }
                                } else {
                                    if (i6 >= 0) {
                                        iIntValue = -1;
                                        break;
                                    }
                                    iIntValue = -1;
                                    break;
                                }
                            }
                            if (iIntValue != -1) {
                                ᛲᛶᲀᲀ(iIntValue);
                                this.ᲇᛱᲈᛵ = iIntValue;
                                return true;
                            }
                        } else if (i4 == 66) {
                            iIntValue = i5 + 1;
                            while (true) {
                                if (iIntValue < ᛱᛸᛷᛸ()) {
                                    int i14 = ᲈᲀᛸᛲ(iIntValue);
                                    int i15 = ᛱᛳᲀᛳ(iIntValue);
                                    if (i14 >= 0 && i15 >= 0) {
                                        if (this.ᲇᲈᛱᛵ != 1) {
                                            if (i15 > i7 && ᲇᛵᲀᛸ(iIntValue).contains(Integer.valueOf(i8))) {
                                                this.ᛶᛵ = i15;
                                                break;
                                            }
                                            iIntValue++;
                                        } else {
                                            if ((i14 == i8 && i15 > i7) || i14 > i8) {
                                                this.ᲁᛳᛵᲀ = i14;
                                                this.ᛶᛵ = i15;
                                                break;
                                            }
                                            iIntValue++;
                                        }
                                    }
                                }
                                iIntValue = -1;
                                break;
                            }
                            if (iIntValue == -1) {
                                if (i4 == 17) {
                                    if (i4 == 66) {
                                        if (i6 >= 0) {
                                            iIntValue = -1;
                                            break;
                                        }
                                        iIntValue = -1;
                                        break;
                                    }
                                } else {
                                    if (i6 >= 0) {
                                        iIntValue = -1;
                                        break;
                                    }
                                    iIntValue = -1;
                                    break;
                                }
                            }
                            if (iIntValue != -1) {
                                ᛲᛶᲀᲀ(iIntValue);
                                this.ᲇᛱᲈᛵ = iIntValue;
                                return true;
                            }
                        } else if (i4 == 130) {
                            iIntValue = i5 + 1;
                            while (true) {
                                if (iIntValue < ᛱᛸᛷᛸ()) {
                                    int i16 = ᲈᲀᛸᛲ(iIntValue);
                                    int i17 = ᛱᛳᲀᛳ(iIntValue);
                                    if (i16 >= 0 && i17 >= 0) {
                                        if (this.ᲇᲈᛱᛵ != 1) {
                                            if (i16 > i8 && i17 == i7) {
                                                this.ᲁᛳᛵᲀ = ᲈᲀᛸᛲ(iIntValue);
                                                break;
                                            }
                                            iIntValue++;
                                        } else {
                                            if (i16 > i8 && (i17 == i7 || ᛳᲁᛳᲇ(ᛱᛳᲀᛳ(iIntValue), iIntValue).contains(Integer.valueOf(i7)))) {
                                                this.ᲁᛳᛵᲀ = i16;
                                                break;
                                            }
                                            iIntValue++;
                                        }
                                    }
                                }
                                iIntValue = -1;
                                break;
                            }
                            if (iIntValue == -1 && (i2 = this.ᲇᲈᛱᛵ) == 0) {
                                if (i4 == 17) {
                                    if (i4 == 66) {
                                        if (i6 >= 0 && i2 != 1) {
                                            TreeMap treeMap = new TreeMap();
                                            int i18 = 0;
                                            loop5: while (true) {
                                                if (i18 < ᛱᛸᛷᛸ()) {
                                                    Iterator it = ᲇᛵᲀᛸ(i18).iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            Integer num = (Integer) it.next();
                                                            if (num.intValue() >= 0) {
                                                                if (!treeMap.containsKey(num)) {
                                                                    treeMap.put(num, Integer.valueOf(i18));
                                                                }
                                                            }
                                                        } else {
                                                            i18++;
                                                        }
                                                    }
                                                } else {
                                                    Iterator it2 = treeMap.keySet().iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            Integer num2 = (Integer) it2.next();
                                                            int iIntValue2 = num2.intValue();
                                                            if (iIntValue2 > i6) {
                                                                iIntValue = ((Integer) treeMap.get(num2)).intValue();
                                                                this.ᲁᛳᛵᲀ = iIntValue2;
                                                                this.ᛶᛵ = 0;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                iIntValue = -1;
                                                break;
                                            }
                                        }
                                        iIntValue = -1;
                                        break;
                                    }
                                } else {
                                    if (i6 >= 0 && i2 != 1) {
                                        TreeMap treeMap2 = new TreeMap(Collections.reverseOrder());
                                        int i19 = 0;
                                        loop2: while (true) {
                                            if (i19 < ᛱᛸᛷᛸ()) {
                                                Iterator it3 = ᲇᛵᲀᛸ(i19).iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        Integer num3 = (Integer) it3.next();
                                                        if (num3.intValue() >= 0) {
                                                            treeMap2.put(num3, Integer.valueOf(i19));
                                                        }
                                                    } else {
                                                        i19++;
                                                    }
                                                }
                                            } else {
                                                Iterator it4 = treeMap2.keySet().iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        Integer num4 = (Integer) it4.next();
                                                        int iIntValue3 = num4.intValue();
                                                        if (iIntValue3 < i6) {
                                                            iIntValue = ((Integer) treeMap2.get(num4)).intValue();
                                                            this.ᲁᛳᛵᲀ = iIntValue3;
                                                            this.ᛶᛵ = ᛱᛳᲀᛳ(iIntValue);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            iIntValue = -1;
                                            break;
                                        }
                                    }
                                    iIntValue = -1;
                                    break;
                                }
                            }
                            if (iIntValue != -1) {
                                ᛲᛶᲀᲀ(iIntValue);
                                this.ᲇᛱᲈᛵ = iIntValue;
                                return true;
                            }
                        }
                    }
                }
            }
        } else {
            if (i != 16908343 || bundle == null) {
                return super.ᛱᲀᛲᲀ(i, bundle);
            }
            int i20 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
            int i21 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
            if (i20 != -1 && i21 != -1) {
                int i22 = this.ᲈᛵᲇᛶ.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ();
                int i23 = 0;
                while (true) {
                    if (i23 >= i22) {
                        i23 = -1;
                        break;
                    }
                    ᛶᲇᛸᛵ r5 = this.ᲈᛵᲇᛶ;
                    int i24 = ᛵᲁᲈᲁ(i23, r5.ᲁᲈᲁᛶ, r5.ᛱᲀᛲᲀ);
                    ᛶᲇᛸᛵ r6 = this.ᲈᛵᲇᛶ;
                    int i25 = ᛸᛶᛴᛴ(i23, r6.ᲁᲈᲁᛶ, r6.ᛱᲀᛲᲀ);
                    if (this.ᲇᲈᛱᛵ != 1) {
                        if (i24 == i20 && i25 == i21) {
                            break;
                        }
                        i23++;
                    } else {
                        if (i24 == i21 && i25 == i20) {
                            break;
                        }
                        i23++;
                    }
                }
                if (i23 > -1) {
                    ᲁᲀᲈᛳ(i23, 0);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, yyds.ᛵᛷᲇᛶ
    public final int ᛲᛴᲁᛷ(ᲈᛱᲁᛵ r1) {
        return ᛴᛴᛷᛸ(r1);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, yyds.ᛵᛷᲇᛶ
    public final int ᛲᛸᛱᛷ(int i, ᛴᲁᛲᛱ r2, ᲈᛱᲁᛵ r3) {
        ᛷᛲᲀᛶ();
        ᲀᛴᛱᲀ();
        return super.ᛲᛸᛱᛷ(i, r2, r3);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void ᛲᛸᛱᲀ(ᛴᲁᛲᛱ r5, ᲈᛱᲁᛵ r6, ᛵᲈᛶᲀ r7, int i) {
        ᛷᛲᲀᛶ();
        if (r6.ᲈᛵᲇᛶ() > 0 && !r6.ᛲᛲᛸᲈ) {
            boolean z = i == 1;
            int i2 = ᛵᲁᲈᲁ(r7.ᲈᛵᲇᛶ, r5, r6);
            if (z) {
                while (i2 > 0) {
                    int i3 = r7.ᲈᛵᲇᛶ;
                    if (i3 <= 0) {
                        break;
                    }
                    int i4 = i3 - 1;
                    r7.ᲈᛵᲇᛶ = i4;
                    i2 = ᛵᲁᲈᲁ(i4, r5, r6);
                }
            } else {
                int i5 = r6.ᲈᛵᲇᛶ() - 1;
                int i6 = r7.ᲈᛵᲇᛶ;
                while (i6 < i5) {
                    int i7 = i6 + 1;
                    int i8 = ᛵᲁᲈᲁ(i7, r5, r6);
                    if (i8 <= i2) {
                        break;
                    }
                    i6 = i7;
                    i2 = i8;
                }
                r7.ᲈᛵᲇᛶ = i6;
            }
        }
        ᲀᛴᛱᲀ();
    }

    public final void ᛲᲀᛱᲁ(int i) {
        int i2;
        int[] iArr = this.ᛶᲈᛸ;
        int i3 = this.ᲀᲈᛳᲁ;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i) {
            iArr = new int[i3 + 1];
        }
        int i4 = 0;
        iArr[0] = 0;
        int i5 = i / i3;
        int i6 = i % i3;
        int i7 = 0;
        for (int i8 = 1; i8 <= i3; i8++) {
            i4 += i6;
            if (i4 <= 0 || i3 - i4 >= i6) {
                i2 = i5;
            } else {
                i2 = i5 + 1;
                i4 -= i3;
            }
            i7 += i2;
            iArr[i8] = i7;
        }
        this.ᛶᲈᛸ = iArr;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛲᲁᛷᛶ(int i, int i2) {
        ᛸᛴᲇ r0 = this.ᛵᛱᛲᛴ;
        r0.ᛲᲀᛳᛶ();
        ((SparseIntArray) r0.ᲁᲈᲁᛶ).clear();
    }

    public final HashSet ᛳᲁᛳᲇ(int i, int i2) {
        HashSet hashSet = new HashSet();
        ᛶᲇᛸᛵ r1 = this.ᲈᛵᲇᛶ;
        int i3 = ᛴᛳᛶᲇ(i2, r1.ᲁᲈᲁᛶ, r1.ᛱᲀᛲᲀ);
        for (int i4 = i; i4 < i + i3; i4++) {
            hashSet.add(Integer.valueOf(i4));
        }
        return hashSet;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final boolean ᛴᛱᛲᛵ(ᲈᲁᲀᲀ r1) {
        return r1 instanceof ᛳᲀᛴᲈ;
    }

    public final int ᛴᛳᛶᲇ(int i, ᛴᲁᛲᛱ r4, ᲈᛱᲁᛵ r5) {
        boolean z = r5.ᛲᛲᛸᲈ;
        ᛸᛴᲇ r0 = this.ᛵᛱᛲᛴ;
        if (!z) {
            r0.getClass();
            return 1;
        }
        int i2 = this.ᲁᛱᲀᲈ.get(i, -1);
        if (i2 != -1) {
            return i2;
        }
        if (r4.ᲈᛵᲇᛶ(i) != -1) {
            r0.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void ᛴᲀᛵᲈ(ᲈᛱᲁᛵ r6, ᛸᛳᛸᲁ r7, ᲇᛱᲀᲇ r8) {
        int i;
        int i2 = this.ᲀᲈᛳᲁ;
        for (int i3 = 0; i3 < this.ᲀᲈᛳᲁ && (i = r7.ᛸᛲᛵᲁ) >= 0 && i < r6.ᲈᛵᲇᛶ() && i2 > 0; i3++) {
            r8.ᛶᛴᛵᲁ(r7.ᛸᛲᛵᲁ, Math.max(0, r7.ᛲᛲᛸᲈ));
            this.ᛵᛱᛲᛴ.getClass();
            i2--;
            r7.ᛸᛲᛵᲁ += r7.ᲇᛸᛵᛶ;
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᛵᛱᛲᛴ(ᛴᲁᛲᛱ r3, ᲈᛱᲁᛵ r4) {
        if (this.ᲇᲈᛱᛵ == 0) {
            return Math.min(this.ᲀᲈᛳᲁ, ᛱᛸᛷᛸ());
        }
        if (r4.ᲈᛵᲇᛶ() < 1) {
            return 0;
        }
        return ᛸᛶᛴᛴ(r4.ᲈᛵᲇᛶ() - 1, r3, r4) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, yyds.ᛵᛷᲇᛶ
    public final boolean ᛵᛳᛲᛴ() {
        return this.ᛳᲈᲁᛲ == null && !this.ᲇᛵᲀᛷ;
    }

    public final void ᛵᛵᛵᛱ(View view, int i, boolean z) {
        int i2;
        int i3;
        ᛳᲀᛴᲈ r0 = (ᛳᲀᛴᲈ) view.getLayoutParams();
        Rect rect = r0.ᲈᛵᲇᛶ;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) r0).topMargin + ((ViewGroup.MarginLayoutParams) r0).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) r0).leftMargin + ((ViewGroup.MarginLayoutParams) r0).rightMargin;
        int i6 = ᲇᛲᛳᲀ(r0.ᲇᛸᛵᛶ, r0.ᛴᛱᛲᛵ);
        if (this.ᲇᲈᛱᛵ == 1) {
            i3 = ᛵᛷᲇᛶ.ᲈᛴᛱᲇ(false, i6, i, i5, ((ViewGroup.MarginLayoutParams) r0).width);
            i2 = ᛵᛷᲇᛶ.ᲈᛴᛱᲇ(true, this.ᛸᛳᛶᲁ.ᲁᛱᲇᛳ(), this.ᛶᛲᲁᲀ, i4, ((ViewGroup.MarginLayoutParams) r0).height);
        } else {
            int i7 = ᛵᛷᲇᛶ.ᲈᛴᛱᲇ(false, i6, i, i4, ((ViewGroup.MarginLayoutParams) r0).height);
            int i8 = ᛵᛷᲇᛶ.ᲈᛴᛱᲇ(true, this.ᛸᛳᛶᲁ.ᲁᛱᲇᛳ(), this.ᲁᲈᛳᛸ, i5, ((ViewGroup.MarginLayoutParams) r0).width);
            i2 = i7;
            i3 = i8;
        }
        ᲈᲁᲀᲀ r1 = (ᲈᲁᲀᲀ) view.getLayoutParams();
        if (z ? ᲈᛷᛵᛱ(view, i3, i2, r1) : ᛲᛵᛱᛲ(view, i3, i2, r1)) {
            view.measure(i3, i2);
        }
    }

    public final int ᛵᲁᲈᲁ(int i, ᛴᲁᛲᛱ r4, ᲈᛱᲁᛵ r5) {
        boolean z = r5.ᛲᛲᛸᲈ;
        ᛸᛴᲇ r0 = this.ᛵᛱᛲᛴ;
        if (!z) {
            int i2 = this.ᲀᲈᛳᲁ;
            r0.getClass();
            return i % i2;
        }
        int i3 = this.ᛷᲀᛴᛱ.get(i, -1);
        if (i3 != -1) {
            return i3;
        }
        int i4 = r4.ᲈᛵᲇᛶ(i);
        if (i4 != -1) {
            int i5 = this.ᲀᲈᛳᲁ;
            r0.getClass();
            return i4 % i5;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i);
        return 0;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final int ᛶᛱᛳᛸ(ᛴᲁᛲᛱ r3, ᲈᛱᲁᛵ r4) {
        if (this.ᲇᲈᛱᛵ == 1) {
            return Math.min(this.ᲀᲈᛳᲁ, ᛱᛸᛷᛸ());
        }
        if (r4.ᲈᛵᲇᛶ() < 1) {
            return 0;
        }
        return ᛸᛶᛴᛴ(r4.ᲈᛵᲇᛶ() - 1, r3, r4) + 1;
    }

    public final void ᛶᲁᛸᛵ(int i) {
        if (i == this.ᲀᲈᛳᲁ) {
            return;
        }
        this.ᲇᛵᲀᛷ = true;
        if (i < 1) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Span count should be at least 1. Provided "));
            return;
        }
        this.ᲀᲈᛳᲁ = i;
        this.ᛵᛱᛲᛴ.ᛲᲀᛳᛶ();
        ᛸᛸᛶᲈ();
    }

    public final void ᛷᛲᲀᛶ() {
        int i;
        int i2;
        if (this.ᲇᲈᛱᛵ == 1) {
            i = this.ᲁᛱᲇᛳ - ᛶᲈᛸ();
            i2 = ᲀᲈᛳᲁ();
        } else {
            i = this.ᛲᛴᲁᛷ - ᲇᛵᲀᛷ();
            i2 = ᛵᛸᛵᛴ();
        }
        ᛲᲀᛱᲁ(i - i2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, yyds.ᛵᛷᲇᛶ
    public final void ᛷᲀᛸᛶ(ᛴᲁᛲᛱ r1, ᲈᛱᲁᛵ r2, ᛴᛲᲈᲇ r3) {
        super.ᛷᲀᛸᛶ(r1, r2, r3);
        r3.ᛲᛲᛸᲈ("android.widget.GridView");
        ᛱᛶᛴᛷ r0 = this.ᲈᛵᲇᛶ.ᛸᛳᛶᲁ;
        if (r0 == null || r0.ᛶᛴᛵᲁ() <= 1) {
            return;
        }
        r3.ᲈᛵᲇᛶ(ᛵᛸᲈᲀ.ᲀᛵᛵᲁ);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛷᲇᛲᛷ(ᛴᲁᛲᛱ r3, ᲈᛱᲁᛵ r4, View view, ᛴᛲᲈᲇ r6) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ᛳᲀᛴᲈ)) {
            ᲇᛳᛸᛱ(view, r6);
            return;
        }
        ᛳᲀᛴᲈ r0 = (ᛳᲀᛴᲈ) layoutParams;
        int i = ᛸᛶᛴᛴ(r0.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(), r3, r4);
        int i2 = this.ᲇᲈᛱᛵ;
        int i3 = r0.ᲇᛸᛵᛶ;
        int i4 = r0.ᛴᛱᛲᛵ;
        if (i2 == 0) {
            r6.ᲁᲈᲁᛶ(ᛶᲀᛸᛱ.ᛵᲇᛴᲇ(false, i3, i4, i, 1));
        } else {
            r6.ᲁᲈᲁᛶ(ᛶᲀᛸᛱ.ᛵᲇᛴᲇ(false, i, 1, i3, i4));
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, yyds.ᛵᛷᲇᛶ
    public final int ᛷᲈᛸᲀ(ᲈᛱᲁᛵ r1) {
        return ᲇᛸᛶᲈ(r1);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛸᛲᛱᲀ(int i, int i2) {
        ᛸᛴᲇ r0 = this.ᛵᛱᛲᛴ;
        r0.ᛲᲀᛳᛶ();
        ((SparseIntArray) r0.ᲁᲈᲁᛶ).clear();
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final ᲈᲁᲀᲀ ᛸᛳᛶᲁ() {
        return this.ᲇᲈᛱᛵ == 0 ? new ᛳᲀᛴᲈ(-2, -1) : new ᛳᲀᛴᲈ(-1, -2);
    }

    public final int ᛸᛶᛴᛴ(int i, ᛴᲁᛲᛱ r3, ᲈᛱᲁᛵ r4) {
        boolean z = r4.ᛲᛲᛸᲈ;
        ᛸᛴᲇ r0 = this.ᛵᛱᛲᛴ;
        if (!z) {
            int i2 = this.ᲀᲈᛳᲁ;
            r0.getClass();
            return ᛸᛴᲇ.ᛳᲈᲁᛲ(i, i2);
        }
        int i3 = r3.ᲈᛵᲇᛶ(i);
        if (i3 != -1) {
            int i4 = this.ᲀᲈᛳᲁ;
            r0.getClass();
            return ᛸᛴᲇ.ᛳᲈᲁᛲ(i3, i4);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, yyds.ᛵᛷᲇᛶ
    public final void ᛸᲀᲇᛲ(ᛴᲁᛲᛱ r8, ᲈᛱᲁᛵ r9) {
        boolean z = r9.ᛲᛲᛸᲈ;
        SparseIntArray sparseIntArray = this.ᛷᲀᛴᛱ;
        SparseIntArray sparseIntArray2 = this.ᲁᛱᲀᲈ;
        if (z) {
            int i = ᛸᛴᲈᛳ();
            for (int i2 = 0; i2 < i; i2++) {
                ᛳᲀᛴᲈ r4 = (ᛳᲀᛴᲈ) ᛵᲇᛴᲇ(i2).getLayoutParams();
                int i3 = r4.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ();
                sparseIntArray2.put(i3, r4.ᛴᛱᛲᛵ);
                sparseIntArray.put(i3, r4.ᲇᛸᛵᛶ);
            }
        }
        super.ᛸᲀᲇᛲ(r8, r9);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᛸᲁᲈᲀ(int i, int i2) {
        ᛸᛴᲇ r0 = this.ᛵᛱᛲᛴ;
        r0.ᛲᲀᛳᛶ();
        ((SparseIntArray) r0.ᲁᲈᲁᛶ).clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d4, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, yyds.ᛵᛷᲇᛶ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View ᲀᛱᛶ(View view, int i, ᛴᲁᛲᛱ r25, ᲈᛱᲁᛵ r26) {
        View view2;
        int i2;
        int i3;
        int i4;
        View view3;
        View view4;
        int i5;
        int i6;
        ᛴᲁᛲᛱ r1 = r25;
        ᲈᛱᲁᛵ r2 = r26;
        ᛶᲇᛸᛵ r3 = this.ᲈᛵᲇᛶ;
        if (r3 == null || (view2 = r3.ᛱᛸᛷᛸ(view)) == null || this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ.contains(view2)) {
            view2 = null;
        }
        if (view2 != null) {
            ᛳᲀᛴᲈ r6 = (ᛳᲀᛴᲈ) view2.getLayoutParams();
            int i7 = r6.ᲇᛸᛵᛶ;
            int i8 = r6.ᛴᛱᛲᛵ + i7;
            if (super.ᲀᛱᛶ(view, i, r25, r26) != null) {
                if ((ᛵᛸᲈᲀ(i) == 1) != this.ᛵᲇᛴᲇ) {
                    i4 = ᛸᛴᲈᛳ() - 1;
                    i2 = -1;
                    i3 = -1;
                } else {
                    i2 = ᛸᛴᲈᛳ();
                    i3 = 1;
                    i4 = 0;
                }
                boolean z = this.ᲇᲈᛱᛵ == 1 && ᲁᛵᛷᛳ();
                int i9 = ᛸᛶᛴᛴ(i4, r1, r2);
                View view5 = null;
                int i10 = -1;
                int i11 = -1;
                int iMin = 0;
                int i12 = i4;
                int iMin2 = 0;
                View view6 = null;
                while (true) {
                    view3 = view6;
                    if (i12 == i2) {
                        break;
                    }
                    int i13 = ᛸᛶᛴᛴ(i12, r1, r2);
                    View view7 = ᛵᲇᛴᲇ(i12);
                    if (view7 == view2) {
                        break;
                    }
                    if (view7.hasFocusable() && i13 != i9) {
                        if (view5 != null) {
                            break;
                        }
                        view4 = view2;
                        i6 = iMin;
                        i5 = i2;
                    } else {
                        ᛳᲀᛴᲈ r5 = (ᛳᲀᛴᲈ) view7.getLayoutParams();
                        int i14 = r5.ᲇᛸᛵᛶ;
                        view4 = view2;
                        int i15 = r5.ᛴᛱᛲᛵ + i14;
                        if (view7.hasFocusable() && i14 == i7 && i15 == i8) {
                            return view7;
                        }
                        if (!(view7.hasFocusable() && view5 == null) && (view7.hasFocusable() || view3 != null)) {
                            i5 = i2;
                            int iMin3 = Math.min(i15, i8) - Math.max(i14, i7);
                            if (view7.hasFocusable()) {
                                if (iMin3 <= iMin) {
                                    if (iMin3 == iMin) {
                                    }
                                    i6 = iMin;
                                }
                                i6 = iMin;
                            } else if (view5 == null) {
                                i6 = iMin;
                                if (!this.ᲇᛲᛲᛳ.ᲀᲈᛳᲁ(view7) || !this.ᛸᛲᛵᲁ.ᲀᲈᛳᲁ(view7)) {
                                    if (iMin3 <= iMin2) {
                                        if (iMin3 == iMin2) {
                                            if (z == (i14 > i10)) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                i6 = iMin;
                            }
                            i12 += i3;
                            r1 = r25;
                            r2 = r26;
                            view2 = view4;
                            i2 = i5;
                        } else {
                            i6 = iMin;
                            i5 = i2;
                        }
                        boolean zHasFocusable = view7.hasFocusable();
                        int i16 = r5.ᲇᛸᛵᛶ;
                        if (zHasFocusable) {
                            iMin = Math.min(i15, i8) - Math.max(i14, i7);
                            view5 = view7;
                            i11 = i16;
                            view6 = view3;
                        } else {
                            iMin2 = Math.min(i15, i8) - Math.max(i14, i7);
                            i10 = i16;
                            iMin = i6;
                            view6 = view7;
                        }
                        i12 += i3;
                        r1 = r25;
                        r2 = r26;
                        view2 = view4;
                        i2 = i5;
                    }
                    view6 = view3;
                    iMin = i6;
                    i12 += i3;
                    r1 = r25;
                    r2 = r26;
                    view2 = view4;
                    i2 = i5;
                }
                return view5 != null ? view5 : view3;
            }
        }
        return null;
    }

    public final void ᲀᛴᛱᲀ() {
        View[] viewArr = this.ᛵᛸᛵᛴ;
        if (viewArr == null || viewArr.length != this.ᲀᲈᛳᲁ) {
            this.ᛵᛸᛵᛴ = new View[this.ᲀᲈᛳᲁ];
        }
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᲀᛷᛲᲈ() {
        ᛸᛴᲇ r0 = this.ᛵᛱᛲᛴ;
        r0.ᛲᲀᛳᛶ();
        ((SparseIntArray) r0.ᲁᲈᲁᛶ).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, yyds.ᛵᛷᲇᛶ
    public final int ᲁᛱᲇᛳ(ᲈᛱᲁᛵ r1) {
        return ᲇᛸᛶᲈ(r1);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final ᲈᲁᲀᲀ ᲁᛵᲀᛵ(Context context, AttributeSet attributeSet) {
        ᛳᲀᛴᲈ r0 = new ᛳᲀᛴᲈ(context, attributeSet);
        r0.ᲇᛸᛵᛶ = -1;
        r0.ᛴᛱᛲᛵ = 0;
        return r0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, yyds.ᛵᛷᲇᛶ
    public final int ᲁᲈᛳᛸ(ᲈᛱᲁᛵ r1) {
        return ᛴᛴᛷᛸ(r1);
    }

    public final int ᲇᛲᛳᲀ(int i, int i2) {
        if (this.ᲇᲈᛱᛵ != 1 || !ᲁᛵᛷᛳ()) {
            int[] iArr = this.ᛶᲈᛸ;
            return iArr[i2 + i] - iArr[i];
        }
        int[] iArr2 = this.ᛶᲈᛸ;
        int i3 = this.ᲀᲈᛳᲁ;
        return iArr2[i3 - i] - iArr2[(i3 - i) - i2];
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, yyds.ᛵᛷᲇᛶ
    public final void ᲇᛴᲈᲈ(ᲈᛱᲁᛵ r3) {
        View view;
        super.ᲇᛴᲈᲈ(r3);
        this.ᲇᛵᲀᛷ = false;
        int i = this.ᲇᛱᲈᛵ;
        if (i == -1 || (view = ᛵᛷᛶ(i)) == null) {
            return;
        }
        view.sendAccessibilityEvent(67108864);
        this.ᲇᛱᲈᛵ = -1;
    }

    public final HashSet ᲇᛵᲀᛸ(int i) {
        return ᛳᲁᛳᲇ(ᲈᲀᛸᛲ(i), i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void ᲇᛶᲀᛶ(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.ᲇᛶᲀᛶ(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View ᲇᛷᛸᛴ(ᛴᲁᛲᛱ r10, ᲈᛱᲁᛵ r11, boolean z, boolean z2) {
        int i;
        int i2;
        int i3 = ᛸᛴᲈᛳ();
        int i4 = 1;
        if (z2) {
            i2 = ᛸᛴᲈᛳ() - 1;
            i = -1;
            i4 = -1;
        } else {
            i = i3;
            i2 = 0;
        }
        int i5 = r11.ᲈᛵᲇᛶ();
        ᛶᛴᛵᛷ();
        int i6 = this.ᛸᛳᛶᲁ.ᛶᛲᲁᲀ();
        int i7 = this.ᛸᛳᛶᲁ.ᛸᛳᛱᛷ();
        View view = null;
        View view2 = null;
        while (i2 != i) {
            View view3 = ᛵᲇᛴᲇ(i2);
            int i8 = ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view3);
            if (i8 >= 0 && i8 < i5 && ᛵᲁᲈᲁ(i8, r10, r11) == 0) {
                if (((ᲈᲁᲀᲀ) view3.getLayoutParams()).ᛶᛴᛵᲁ.ᛸᛳᛱᛷ()) {
                    if (view2 == null) {
                        view2 = view3;
                    }
                } else {
                    if (this.ᛸᛳᛶᲁ.ᛲᛲᛸᲈ(view3) < i7 && this.ᛸᛳᛶᲁ.ᛸᛲᛵᲁ(view3) >= i6) {
                        return view3;
                    }
                    if (view == null) {
                        view = view3;
                    }
                }
            }
            i2 += i4;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, yyds.ᛵᛷᲇᛶ
    public final int ᲇᲀᛵᛴ(int i, ᛴᲁᛲᛱ r2, ᲈᛱᲁᛵ r3) {
        ᛷᛲᲀᛶ();
        ᲀᛴᛱᲀ();
        return super.ᲇᲀᛵᛴ(i, r2, r3);
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᲈᛴᛸᲀ(int i, int i2) {
        ᛸᛴᲇ r0 = this.ᛵᛱᛲᛴ;
        r0.ᛲᲀᛳᛶ();
        ((SparseIntArray) r0.ᲁᲈᲁᛶ).clear();
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final ᲈᲁᲀᲀ ᲈᛶᛱᛳ(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ᛳᲀᛴᲈ r2 = new ᛳᲀᛴᲈ((ViewGroup.MarginLayoutParams) layoutParams);
            r2.ᲇᛸᛵᛶ = -1;
            r2.ᛴᛱᛲᛵ = 0;
            return r2;
        }
        ᛳᲀᛴᲈ r3 = new ᛳᲀᛴᲈ(layoutParams);
        r3.ᲇᛸᛵᛶ = -1;
        r3.ᛴᛱᛲᛵ = 0;
        return r3;
    }

    @Override // yyds.ᛵᛷᲇᛶ
    public final void ᲈᛸᲇᛴ(Rect rect, int i, int i2) {
        int i3;
        int i4;
        if (this.ᛶᲈᛸ == null) {
            super.ᲈᛸᲇᛴ(rect, i, i2);
        }
        int i5 = ᛶᲈᛸ() + ᲀᲈᛳᲁ();
        int i6 = ᲇᛵᲀᛷ() + ᛵᛸᛵᛴ();
        if (this.ᲇᲈᛱᛵ == 1) {
            int iHeight = rect.height() + i6;
            ᛶᲇᛸᛵ r0 = this.ᲈᛵᲇᛶ;
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            i4 = ᛵᛷᲇᛶ.ᛲᛲᛸᲈ(i2, iHeight, r0.getMinimumHeight());
            int[] iArr = this.ᛶᲈᛸ;
            i3 = ᛵᛷᲇᛶ.ᛲᛲᛸᲈ(i, iArr[iArr.length - 1] + i5, this.ᲈᛵᲇᛶ.getMinimumWidth());
        } else {
            int iWidth = rect.width() + i5;
            ᛶᲇᛸᛵ r1 = this.ᲈᛵᲇᛶ;
            WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            i3 = ᛵᛷᲇᛶ.ᛲᛲᛸᲈ(i, iWidth, r1.getMinimumWidth());
            int[] iArr2 = this.ᛶᲈᛸ;
            i4 = ᛵᛷᲇᛶ.ᛲᛲᛸᲈ(i2, iArr2[iArr2.length - 1] + i6, this.ᲈᛵᲇᛶ.getMinimumHeight());
        }
        this.ᲈᛵᲇᛶ.setMeasuredDimension(i3, i4);
    }

    public final int ᲈᲀᛸᛲ(int i) {
        int i2 = this.ᲇᲈᛱᛵ;
        ᛶᲇᛸᛵ r1 = this.ᲈᛵᲇᛶ;
        return i2 == 1 ? ᛸᛶᛴᛴ(i, r1.ᲁᲈᲁᛶ, r1.ᛱᲀᛲᲀ) : ᛵᲁᲈᲁ(i, r1.ᲁᲈᲁᛶ, r1.ᛱᲀᛲᲀ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v31 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void ᲈᲇᛳᛴ(ᛴᲁᛲᛱ r19, ᲈᛱᲁᛵ r20, ᛸᛳᛸᲁ r21, ᛱᲀᛳᛷ r22) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iMakeMeasureSpec;
        int i6;
        ?? r12;
        int i7;
        View view;
        int i8 = this.ᛸᛳᛶᲁ.ᲁᲈᛳᛸ();
        boolean z = i8 != 1073741824;
        int i9 = ᛸᛴᲈᛳ() > 0 ? this.ᛶᲈᛸ[this.ᲀᲈᛳᲁ] : 0;
        if (z) {
            ᛷᛲᲀᛶ();
        }
        boolean z2 = r21.ᲇᛸᛵᛶ == 1;
        int i10 = this.ᲀᲈᛳᲁ;
        if (!z2) {
            i10 = ᛵᲁᲈᲁ(r21.ᛸᛲᛵᲁ, r19, r20) + ᛴᛳᛶᲇ(r21.ᛸᛲᛵᲁ, r19, r20);
        }
        int i11 = 0;
        while (i11 < this.ᲀᲈᛳᲁ && (i7 = r21.ᛸᛲᛵᲁ) >= 0 && i7 < r20.ᲈᛵᲇᛶ() && i10 > 0) {
            int i12 = r21.ᛸᛲᛵᲁ;
            int i13 = ᛴᛳᛶᲇ(i12, r19, r20);
            if (i13 > this.ᲀᲈᛳᲁ) {
                throw new IllegalArgumentException("Item at position " + i12 + " requires " + i13 + " spans but GridLayoutManager has only " + this.ᲀᲈᛳᲁ + " spans.");
            }
            i10 -= i13;
            if (i10 < 0 || (view = r21.ᲈᛵᲇᛶ(r19)) == null) {
                break;
            }
            this.ᛵᛸᛵᛴ[i11] = view;
            i11++;
        }
        if (i11 == 0) {
            r22.ᲈᛵᲇᛶ = true;
            return;
        }
        if (z2) {
            i3 = 1;
            i2 = i11;
            i = 0;
        } else {
            i = i11 - 1;
            i2 = -1;
            i3 = -1;
        }
        int i14 = 0;
        while (i != i2) {
            View view2 = this.ᛵᛸᛵᛴ[i];
            ᛳᲀᛴᲈ r8 = (ᛳᲀᛴᲈ) view2.getLayoutParams();
            int i15 = ᛴᛳᛶᲇ(ᛵᛷᲇᛶ.ᲁᛱᲀᲈ(view2), r19, r20);
            r8.ᛴᛱᛲᛵ = i15;
            r8.ᲇᛸᛵᛶ = i14;
            i14 += i15;
            i += i3;
        }
        float f = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i11; i17++) {
            View view3 = this.ᛵᛸᛵᛴ[i17];
            if (r21.ᛷᲈᛸᲀ != null) {
                r12 = 0;
                r12 = 0;
                if (z2) {
                    ᲈᛵᲇᛶ(view3, -1, true);
                } else {
                    ᲈᛵᲇᛶ(view3, 0, true);
                }
            } else if (z2) {
                r12 = 0;
                ᲈᛵᲇᛶ(view3, -1, false);
            } else {
                r12 = 0;
                ᲈᛵᲇᛶ(view3, 0, false);
            }
            ᛶᲇᛸᛵ r9 = this.ᲈᛵᲇᛶ;
            Rect rect = this.ᛶᛲᲈᲈ;
            if (r9 == null) {
                rect.set(r12, r12, r12, r12);
            } else {
                rect.set(r9.ᲁᛳᛵᲀ(view3));
            }
            ᛵᛵᛵᛱ(view3, i8, r12);
            int i18 = this.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ(view3);
            if (i18 > i16) {
                i16 = i18;
            }
            float f2 = (this.ᛸᛳᛶᲁ.ᛴᛱᛲᛵ(view3) * 1.0f) / ((ᛳᲀᛴᲈ) view3.getLayoutParams()).ᛴᛱᛲᛵ;
            if (f2 > f) {
                f = f2;
            }
        }
        if (z) {
            ᛲᲀᛱᲁ(Math.max(Math.round(f * this.ᲀᲈᛳᲁ), i9));
            i16 = 0;
            for (int i19 = 0; i19 < i11; i19++) {
                View view4 = this.ᛵᛸᛵᛴ[i19];
                ᛵᛵᛵᛱ(view4, 1073741824, true);
                int i20 = this.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ(view4);
                if (i20 > i16) {
                    i16 = i20;
                }
            }
        }
        for (int i21 = 0; i21 < i11; i21++) {
            View view5 = this.ᛵᛸᛵᛴ[i21];
            if (this.ᛸᛳᛶᲁ.ᲇᛸᛵᛶ(view5) != i16) {
                ᛳᲀᛴᲈ r2 = (ᛳᲀᛴᲈ) view5.getLayoutParams();
                Rect rect2 = r2.ᲈᛵᲇᛶ;
                int i22 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) r2).topMargin + ((ViewGroup.MarginLayoutParams) r2).bottomMargin;
                int i23 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) r2).leftMargin + ((ViewGroup.MarginLayoutParams) r2).rightMargin;
                int i24 = ᲇᛲᛳᲀ(r2.ᲇᛸᛵᛶ, r2.ᛴᛱᛲᛵ);
                if (this.ᲇᲈᛱᛵ == 1) {
                    i6 = ᛵᛷᲇᛶ.ᲈᛴᛱᲇ(false, i24, 1073741824, i23, ((ViewGroup.MarginLayoutParams) r2).width);
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i22, 1073741824);
                } else {
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i16 - i23, 1073741824);
                    iMakeMeasureSpec = ᛵᛷᲇᛶ.ᲈᛴᛱᲇ(false, i24, 1073741824, i22, ((ViewGroup.MarginLayoutParams) r2).height);
                    i6 = iMakeMeasureSpec2;
                }
                if (ᲈᛷᛵᛱ(view5, i6, iMakeMeasureSpec, (ᲈᲁᲀᲀ) view5.getLayoutParams())) {
                    view5.measure(i6, iMakeMeasureSpec);
                }
            }
        }
        int i25 = 0;
        r22.ᛶᛴᛵᲁ = i16;
        int i26 = this.ᲇᲈᛱᛵ;
        int i27 = r21.ᛴᛱᛲᛵ;
        int i28 = r21.ᲈᛵᲇᛶ;
        if (i26 != 1) {
            if (i27 == -1) {
                i5 = i28 - i16;
                i4 = i28;
            } else {
                i4 = i28 + i16;
                i5 = i28;
            }
            i28 = i25;
        } else if (i27 == -1) {
            i25 = i28 - i16;
            i5 = 0;
            i4 = 0;
        } else {
            i4 = 0;
            i25 = i28;
            i28 += i16;
            i5 = 0;
        }
        int i29 = 0;
        while (true) {
            View[] viewArr = this.ᛵᛸᛵᛴ;
            if (i29 >= i11) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            View view6 = viewArr[i29];
            ᛳᲀᛴᲈ r6 = (ᛳᲀᛴᲈ) view6.getLayoutParams();
            if (this.ᲇᲈᛱᛵ != 1) {
                i25 = ᛵᛸᛵᛴ() + this.ᛶᲈᛸ[r6.ᲇᛸᛵᛶ];
                i28 = this.ᛸᛳᛶᲁ.ᛴᛱᛲᛵ(view6) + i25;
            } else if (ᲁᛵᛷᛳ()) {
                int i30 = ᲀᲈᛳᲁ() + this.ᛶᲈᛸ[this.ᲀᲈᛳᲁ - r6.ᲇᛸᛵᛶ];
                i4 = i30;
                i5 = i30 - this.ᛸᛳᛶᲁ.ᛴᛱᛲᛵ(view6);
            } else {
                i5 = ᲀᲈᛳᲁ() + this.ᛶᲈᛸ[r6.ᲇᛸᛵᛶ];
                i4 = this.ᛸᛳᛶᲁ.ᛴᛱᛲᛵ(view6) + i5;
            }
            ᛵᛷᲇᛶ.ᛴᛸᲁᛷ(view6, i5, i25, i4, i28);
            if (r6.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ() || r6.ᛶᛴᛵᲁ.ᲁᲈᛳᛸ()) {
                r22.ᲇᛲᛲᛳ = true;
            }
            r22.ᛸᛲᛵᲁ |= view6.hasFocusable();
            i29++;
        }
    }

    public GridLayoutManager(int i) {
        super(1);
        this.ᲇᛵᲀᛷ = false;
        this.ᲀᲈᛳᲁ = -1;
        this.ᲁᛱᲀᲈ = new SparseIntArray();
        this.ᛷᲀᛴᛱ = new SparseIntArray();
        this.ᛵᛱᛲᛴ = new ᛸᛴᲇ((byte) 27);
        this.ᛶᛲᲈᲈ = new Rect();
        this.ᲇᛱᲈᛵ = -1;
        this.ᲁᛳᛵᲀ = -1;
        this.ᛶᛵ = -1;
        ᛶᲁᛸᛵ(i);
    }
}

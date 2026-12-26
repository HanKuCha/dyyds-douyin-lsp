package yyds;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲀᛴᲁ {
    public final ᛸᛴᲀᲈ ᛲᛲᛸᲈ;
    public final ᛳᛷᲀᛴ ᛲᛴᲁᛷ;
    public final ᲀᛳᛱᛵ ᛴᛱᛲᛵ;
    public final ᛷᛱᛲᛷ ᛵᛷᛶ;
    public int ᛵᲇᛴᲇ;
    public final ᛴᛳᲈᛷ ᛶᛲᲁᲀ;
    public final View ᛶᛴᛵᲁ;
    public final ᛴᛶᛲᲀ ᛷᲈᛸᲀ;
    public final ᲇᲇᲈᲀ ᛸᛲᛵᲁ;
    public final ᛳᛷᲀᛴ ᛸᛳᛱᛷ;
    public final ᛸᛸᛲᛳ ᛸᛳᛶᲁ;
    public final ᛸᲇᛷᛶ ᛸᛴᲈᛳ;
    public final ᲀᛲᛵᲁ ᲀᛵᛵᲁ;
    public final ᛶᲀᲇᛶ ᲁᛱᲇᛳ;
    public final ᲁᛵᛷᛲ ᲁᛵᲀᛵ;
    public final ᲁᛸᛱᲇ ᲁᲈᛳᛸ;
    public final Configuration ᲁᲈᲁᛶ;
    public final ᛴᛶᛲᛲ ᲇᛲᛲᛳ;
    public final ᛷᛵᲇᲁ ᲇᛸᛵᛶ;
    public final ᲀᲀᲁᛵ ᲇᲈᛱᛵ;
    public final ᛵᛲᛶᛳ ᲈᛴᛱᲇ;
    public final ᛸᲈᛸᲀ ᲈᛵᲇᛶ;
    public final ᛷᛲᛴᛵ ᲈᛶᛱᛳ;

    public ᛵᲀᛴᲁ(ᛵᲀᛴᲁ r4, View view, ᛸᲈᛸᲀ r6, ᛴᛶᛲᛲ r7, ᲇᲇᲈᲀ r8, ᛷᛵᲇᲁ r9) {
        ᲀᛲᛵᲁ r10;
        ᛴᛶᛲᲀ r11;
        ᛶᲀᲇᛶ r12;
        boolean z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4 != null ? r4.ᛶᛴᛵᲁ.getContext() : null, view.getContext());
        this.ᛶᛴᛵᲁ = view;
        this.ᲈᛵᲇᛶ = r6;
        this.ᲇᛲᛲᛳ = r7;
        this.ᛸᛲᛵᲁ = r8;
        this.ᲇᛸᛵᛶ = r9;
        this.ᛴᛱᛲᛵ = z ? r4.ᛴᛱᛲᛵ : new ᲀᛳᛱᛵ((byte) 1);
        this.ᛲᛲᛸᲈ = r4 != null ? r4.ᛲᛲᛸᲈ : new ᛸᛴᲀᲈ((byte) 3);
        Configuration configuration = z ? r4.ᲁᲈᲁᛶ : new Configuration(view.getContext().getResources().getConfiguration());
        this.ᲁᲈᲁᛶ = configuration;
        this.ᛸᛳᛱᛷ = z ? r4.ᛸᛳᛱᛷ : ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(new Configuration(configuration));
        if (z) {
            r10 = r4.ᲀᛵᛵᲁ;
        } else {
            Context context = view.getContext();
            r10 = new ᲀᛲᛵᲁ();
        }
        this.ᲀᛵᛵᲁ = r10;
        if (z) {
            r11 = r4.ᛷᲈᛸᲀ;
        } else {
            view.getContext();
            r11 = new ᛴᛶᛲᲀ((byte) 17);
        }
        this.ᛷᲈᛸᲀ = r11;
        this.ᲁᲈᛳᛸ = z ? r4.ᲁᲈᛳᛸ : new ᲁᛸᛱᲇ(view.getContext());
        this.ᛶᛲᲁᲀ = z ? r4.ᛶᛲᲁᲀ : new ᛴᛳᲈᛷ();
        if (z) {
            r12 = r4.ᲁᛱᲇᛳ;
        } else {
            view.getContext();
            r12 = new ᛶᲀᲇᛶ((byte) 16);
        }
        this.ᲁᛱᲇᛳ = r12;
        this.ᛲᛴᲁᛷ = z ? r4.ᛲᛴᲁᛷ : new ᛳᛷᲀᛴ(ᛴᛸᛳᛶ.ᲀᛵᛵᲁ(view.getContext()), ᛴᛶᛲᲀ.ᛵᛷᛶ);
        this.ᲇᲈᛱᛵ = view == (r4 != null ? r4.ᛶᛴᛵᲁ : null) ? r4.ᲇᲈᛱᛵ : new ᲀᲀᲁᛵ(view);
        this.ᛵᛷᛶ = z ? r4.ᛵᛷᛶ : new ᛷᛱᛲᛷ(ViewConfiguration.get(view.getContext()));
        this.ᛸᛳᛶᲁ = r4 != null ? r4.ᛸᛳᛶᲁ : new ᛸᛸᛲᛳ();
        this.ᲁᛵᲀᛵ = new ᲁᛵᛷᛲ();
        this.ᲈᛶᛱᛳ = r4 != null ? r4.ᲈᛶᛱᛳ : new ᛷᛲᛴᛵ((byte) 6);
        this.ᛸᛴᲈᛳ = new ᛸᲇᛷᛶ(this, (byte) 2);
        this.ᲈᛴᛱᲇ = new ᛵᛲᛶᛳ(this);
    }

    public final void ᛶᛴᛵᲁ(ᲈᛲᛵᛷ r26, ᲁᛷᛷᛴ r27, ᛶᲁᲀᲁ r28, int i) {
        boolean z;
        boolean z2;
        r28.ᲇᛳᛸᛱ(123858079);
        int i2 = (r28.ᲁᲈᲁᛶ(r26) ? 4 : 2) | i | (r28.ᲁᲈᲁᛶ(r27) ? 32 : 16) | (r28.ᲁᲈᲁᛶ(this) ? 256 : 128);
        if (r28.ᛶᛵ(i2 & 1, (i2 & 147) != 146)) {
            Object tag = r26.getTag(1711866539);
            LinkedHashMap linkedHashMap = null;
            Set set = (!(tag instanceof Set) || ((tag instanceof ᛸᛱᛳᛸ) && !(tag instanceof ᛲᛳᛷᛳ))) ? null : (Set) tag;
            if (set == null) {
                Object parent = r26.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(1711866539) : null;
                set = (!(tag2 instanceof Set) || ((tag2 instanceof ᛸᛱᛳᛸ) && !(tag2 instanceof ᛲᛳᛷᛳ))) ? null : (Set) tag2;
            }
            if (set != null) {
                set.add(r28.ᲈᛴᛱᲇ());
                r28.ᛵᛷᛶ = true;
                r28.ᲇᲀᛴᛸ = true;
                r28.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ();
                r28.ᛵᛸᛵᛴ.ᲈᛵᲇᛶ();
                ᛱᛵᲇᛱ r5 = r28.ᲁᛱᲀᲈ;
                ᛲᛶᲀ r7 = r5.ᛶᛴᛵᲁ;
                r5.ᲇᛸᛵᛶ = r7.ᛲᛴᲁᛷ;
                r5.ᛴᛱᛲᛵ = r7.ᲇᲈᛱᛵ;
            }
            Object obj = r28.ᛶᛲᲈᲈ();
            ᲇᲇᲈᲀ r8 = this.ᛸᛲᛵᲁ;
            ᛴᛶᛲᲀ r11 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            if (obj == r11) {
                View view2 = (View) r26.getParent();
                Object tag3 = view2.getTag(1711866245);
                String strValueOf = tag3 instanceof String ? (String) tag3 : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view2.getId());
                }
                String str = "SaveableStateRegistry:" + strValueOf;
                ᲇᛱᛳᛶ r12 = r8.ᲈᛵᲇᛶ();
                Bundle bundle = r12.ᲁᛱᲇᛳ(str);
                if (bundle != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundle.keySet()) {
                        linkedHashMap.put(str2, bundle.getParcelableArrayList(str2));
                    }
                }
                ᲈᲈᲀ r9 = ᲁᲈᛷᛱ.ᛶᛴᛵᲁ;
                final ᲇᲇᛱᛶ r10 = new ᲇᲇᛱᛶ(linkedHashMap);
                if (r12.ᛱᛸᛷᛸ(str) != null) {
                    z2 = false;
                } else {
                    try {
                        r12.ᛶᛱᛸᛲ(str, new ᛲᲈᛶᲁ() { // from class: yyds.ᛷᛶᛱ
                            /* JADX WARN: Code duplicated, block: B:33:0x008f  */
                            /* JADX WARN: Code duplicated, block: B:71:0x0148  */
                            /* JADX WARN: Code duplicated, block: B:75:0x015c  */
                            /* JADX WARN: Code duplicated, block: B:77:0x0172  */
                            /* JADX WARN: Code duplicated, block: B:78:0x0175  */
                            @Override // yyds.ᛲᲈᛶᲁ
                            public final Bundle ᛶᛴᛵᲁ() {
                                int i3;
                                char c;
                                long j;
                                long j2;
                                long j3;
                                Map map;
                                int i4;
                                int i5;
                                Bundle bundle2;
                                List list;
                                ArrayList<? extends Parcelable> arrayList;
                                ᲇᲇᛱᛶ r0 = r10;
                                ᛴᲀᛶᛷ r1 = r0.ᛶᛴᛵᲁ;
                                int i6 = 0;
                                if (r1 == null) {
                                    if (r0.ᲈᛵᲇᛶ == null) {
                                        map = ᛶᲇᛵᲈ.ᛴᛱᛲᛵ;
                                    } else {
                                        i3 = 0;
                                    }
                                    bundle2 = new Bundle();
                                    for (Map.Entry entry : map.entrySet()) {
                                        String str3 = (String) entry.getKey();
                                        list = (List) entry.getValue();
                                        if (list instanceof ArrayList) {
                                            arrayList = (ArrayList) list;
                                        } else {
                                            arrayList = new ArrayList<>(list);
                                        }
                                        bundle2.putParcelableArrayList(str3, arrayList);
                                    }
                                    return bundle2;
                                }
                                i3 = r1.ᲇᛸᛵᛶ;
                                ᛴᲀᛶᛷ r4 = r0.ᲈᛵᲇᛶ;
                                HashMap map2 = new HashMap(i3 + (r4 != null ? r4.ᲇᛸᛵᛶ : 0));
                                char c2 = 7;
                                long j4 = -9187201950435737472L;
                                int i7 = 8;
                                if (r1 != null) {
                                    Object[] objArr = r1.ᲈᛵᲇᛶ;
                                    Object[] objArr2 = r1.ᲇᛲᛲᛳ;
                                    long[] jArr = r1.ᛶᛴᛵᲁ;
                                    int length = jArr.length - 2;
                                    if (length >= 0) {
                                        int i8 = 0;
                                        j2 = 128;
                                        while (true) {
                                            long j5 = jArr[i8];
                                            j3 = 255;
                                            if ((((~j5) << c2) & j5 & j4) != j4) {
                                                int i9 = 8 - ((~(i8 - length)) >>> 31);
                                                int i10 = 0;
                                                while (i10 < i9) {
                                                    if ((j5 & 255) < 128) {
                                                        int i11 = (i8 << 3) + i10;
                                                        map2.put((String) objArr[i11], (List) objArr2[i11]);
                                                    }
                                                    j5 >>= 8;
                                                    i10++;
                                                    c2 = c2;
                                                    j4 = j4;
                                                }
                                                c = c2;
                                                j = j4;
                                                if (i9 != 8) {
                                                    break;
                                                }
                                            } else {
                                                c = c2;
                                                j = j4;
                                            }
                                            if (i8 == length) {
                                                break;
                                            }
                                            i8++;
                                            c2 = c;
                                            j4 = j;
                                        }
                                    } else {
                                        c = 7;
                                        j = -9187201950435737472L;
                                        j2 = 128;
                                        j3 = 255;
                                    }
                                } else {
                                    c = 7;
                                    j = -9187201950435737472L;
                                    j2 = 128;
                                    j3 = 255;
                                }
                                ᛴᲀᛶᛷ r2 = r0.ᲈᛵᲇᛶ;
                                if (r2 != null) {
                                    Object[] objArr3 = r2.ᲈᛵᲇᛶ;
                                    Object[] objArr4 = r2.ᲇᛲᛲᛳ;
                                    long[] jArr2 = r2.ᛶᛴᛵᲁ;
                                    int length2 = jArr2.length - 2;
                                    if (length2 >= 0) {
                                        int i12 = 0;
                                        while (true) {
                                            long j6 = jArr2[i12];
                                            if ((((~j6) << c) & j6 & j) != j) {
                                                int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                                int i14 = i6;
                                                while (true) {
                                                    if (i14 >= i13) {
                                                        i4 = i7;
                                                        if (i13 == i4) {
                                                        }
                                                        map = map2;
                                                    } else {
                                                        if ((j6 & j3) < j2) {
                                                            int i15 = (i12 << 3) + i14;
                                                            Object obj2 = objArr3[i15];
                                                            List list2 = (List) objArr4[i15];
                                                            String str4 = (String) obj2;
                                                            if (list2.size() == 1) {
                                                                Object obj3 = ((ᛷᛲᲁᛶ) list2.get(i6)).ᲈᛵᲇᛶ();
                                                                if (obj3 != null) {
                                                                    if (ᛳᛲᛵᲁ.ᲈᛵᲇᛶ(obj3)) {
                                                                        map2.put(str4, ᛸᲁᛴᛵ.ᲈᛵᲇᛶ(obj3));
                                                                    } else {
                                                                        ᛶᲀᲁᛲ.ᲇᛸᛵᛶ(ᲁᛲᲇᛳ.ᲁᲈᲁᛶ(obj3));
                                                                    }
                                                                }
                                                                i5 = i7;
                                                            } else {
                                                                int size = list2.size();
                                                                ArrayList arrayList2 = new ArrayList(size);
                                                                while (true) {
                                                                    if (i6 < size) {
                                                                        int i16 = i7;
                                                                        Object obj4 = ((ᛷᛲᲁᛶ) list2.get(i6)).ᲈᛵᲇᛶ();
                                                                        if (obj4 == null || ᛳᛲᛵᲁ.ᲈᛵᲇᛶ(obj4)) {
                                                                            arrayList2.add(obj4);
                                                                            i6++;
                                                                            i7 = i16;
                                                                        } else {
                                                                            ᛶᲀᲁᛲ.ᲇᛸᛵᛶ(ᲁᛲᲇᛳ.ᲁᲈᲁᛶ(obj4));
                                                                        }
                                                                    } else {
                                                                        i5 = i7;
                                                                        map2.put(str4, arrayList2);
                                                                    }
                                                                }
                                                            }
                                                            map = null;
                                                        } else {
                                                            i5 = i7;
                                                        }
                                                        j6 >>= i5;
                                                        i14++;
                                                        i7 = i5;
                                                        i6 = 0;
                                                    }
                                                }
                                            } else {
                                                i4 = i7;
                                            }
                                            if (i12 != length2) {
                                                i12++;
                                                i7 = i4;
                                                i6 = 0;
                                            } else {
                                                map = map2;
                                            }
                                        }
                                    } else {
                                        map = map2;
                                    }
                                } else {
                                    map = map2;
                                }
                                bundle2 = new Bundle();
                                while (r0.hasNext()) {
                                    String str5 = (String) entry.getKey();
                                    list = (List) entry.getValue();
                                    if (list instanceof ArrayList) {
                                        arrayList = (ArrayList) list;
                                    } else {
                                        arrayList = new ArrayList<>(list);
                                    }
                                    bundle2.putParcelableArrayList(str5, arrayList);
                                }
                                return bundle2;
                            }
                        });
                        z = true;
                    } catch (IllegalArgumentException unused) {
                        z = false;
                    }
                    z2 = z;
                }
                ᛶᛴᛱᛴ r13 = new ᛶᛴᛱᛴ(r10, new ᛵᲁᛱᛶ(z2, r12, str));
                r28.ᲇᛴᲈᲈ(r13);
                obj = r13;
            }
            ᛶᛴᛱᛴ r6 = (ᛶᛴᛱᛴ) obj;
            boolean z3 = r28.ᲁᲈᲁᛶ(r6);
            Object obj2 = r28.ᛶᛲᲈᲈ();
            if (z3 || obj2 == r11) {
                obj2 = new ᲁᛷᛸᲇ(r6, (byte) 7);
                r28.ᲇᛴᲈᲈ(obj2);
            }
            ᛱᛵᲀᛸ.ᲈᛵᲇᛶ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ, (ᲀᛸᲁᛱ) obj2, r28);
            ᲈᲈᲀ r14 = ᛶᛲᲈᲇ.ᲈᛴᛱᲇ;
            boolean zBooleanValue = ((Boolean) r28.ᲀᛵᛵᲁ(r14)).booleanValue() | r26.getScrollCaptureInProgress$ui();
            boolean z4 = r28.ᛴᛱᛲᛵ(r26.getView());
            Object obj3 = r28.ᛶᛲᲈᲈ();
            if (z4 || obj3 == r11) {
                obj3 = new ᛵᲇᲀᛶ(r26.getView());
                r28.ᲇᛴᲈᲈ(obj3);
            }
            ᛷᛵᛷᛳ.ᲈᛵᲇᛶ(new ᛱᛶᛷᛳ[]{ᛸᛵᲁᛱ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ), ᛸᲁᛱᛵ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r8), ᲁᛳᛶᲀ.ᲇᛲᛲᛳ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ), ᲁᛳᛶᲀ.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ), ᲁᛳᛶᲀ.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(r26.getContext()), ᲈᛷᛵᲀ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(set), ᲁᛳᛶᲀ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r26.getConfiguration()), ᲁᲈᛷᛱ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r6), ᲁᛳᛶᲀ.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ(r26.getView()), r14.ᛶᛴᛵᲁ(Boolean.valueOf(zBooleanValue)), ᛶᛲᲈᲇ.ᲈᛶᛱᛳ.ᛶᛴᛵᲁ(r26.getViewConfiguration()), ᛱᲁᲇᛸ.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ((ᛵᲇᲀᛶ) obj3)}, ᛱᲈᛳᛲ.ᛸᛴᲈᛳ(1317454175, new ᲈᲇᲀᛴ(r26, this, r27), r28), r28, 56);
        } else {
            r28.ᛶᛱᛸᛲ();
        }
        ᛸᛳᲇᲇ r3 = r28.ᛸᛳᛶᲁ();
        if (r3 != null) {
            r3.ᛸᛲᛵᲁ = new ᲈᲇᲀᛴ(this, r26, r27, i);
        }
    }

    public final void ᛸᛲᛵᲁ(Configuration configuration) {
        int iUpdateFrom = this.ᲁᲈᲁᛶ.updateFrom(configuration);
        if (iUpdateFrom != 0) {
            Iterator it = this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.entrySet().iterator();
            while (it.hasNext()) {
                if (((WeakReference) ((Map.Entry) it.next()).getValue()).get() != null) {
                    ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                    return;
                }
                it.remove();
            }
            this.ᛸᛳᛱᛷ.setValue(new Configuration(configuration));
            ᛸᛴᲀᲈ r4 = this.ᛲᛲᛸᲈ;
            synchronized (r4) {
                ((ᛱᛲᛱᲀ) r4.ᛲᛲᛸᲈ).ᲇᛲᛲᛳ();
            }
            if ((268435456 & iUpdateFrom) != 0) {
                this.ᛲᛴᲁᛷ.setValue(ᛴᛸᛳᛶ.ᲀᛵᛵᲁ(this.ᛶᛴᛵᲁ.getContext()));
            }
            if ((iUpdateFrom & (-1342235264)) != 0) {
                ᲁᛵᛷᛲ r5 = this.ᲁᛵᲀᛵ;
                ᛸᲇᛷᛶ r3 = this.ᛸᛴᲈᛳ;
                ᛳᛷᲀᛴ r6 = r5.ᲈᛵᲇᛶ;
                if (r6 != null) {
                    r6.setValue(r3.ᲈᛵᲇᛶ());
                }
            }
        }
    }

    public final void ᲇᛲᛲᛳ() {
        int i = this.ᛵᲇᛴᲇ + 1;
        this.ᛵᲇᛴᲇ = i;
        if (i == 1) {
            View view = this.ᛶᛴᛵᲁ;
            Context context = view.getContext();
            ᛵᛲᛶᛳ r2 = this.ᲈᛴᛱᲇ;
            context.registerComponentCallbacks(r2);
            ᛸᛲᛵᲁ(view.getResources().getConfiguration());
            boolean zHasWindowFocus = view.hasWindowFocus();
            ᲁᛵᛷᛲ r3 = this.ᲁᛵᲀᛵ;
            r3.ᲇᛲᛲᛳ.setValue(Boolean.valueOf(zHasWindowFocus));
            ᛳᛷᲀᛴ r1 = r3.ᲈᛵᲇᛶ;
            ᛸᲇᛷᛶ r5 = this.ᛸᛴᲈᛳ;
            if (r1 == null) {
                r3.ᛶᛴᛵᲁ = r5;
            }
            if (r1 != null) {
                r1.setValue(r5.ᲈᛵᲇᛶ());
            }
            view.getViewTreeObserver().addOnWindowFocusChangeListener(r2);
        }
    }

    public final void ᲈᛵᲇᛶ() {
        int i = this.ᛵᲇᛴᲇ - 1;
        this.ᛵᲇᛴᲇ = i;
        if (i < 0) {
            Log.e("ComposeViewContext", "View count has dropped below 0");
            i = 0;
            this.ᛵᲇᛴᲇ = 0;
        }
        if (i == 0) {
            View view = this.ᛶᛴᛵᲁ;
            Context context = view.getContext();
            ᛵᛲᛶᛳ r2 = this.ᲈᛴᛱᲇ;
            context.unregisterComponentCallbacks(r2);
            ᲁᛵᛷᛲ r3 = this.ᲁᛵᲀᛵ;
            if (r3.ᲈᛵᲇᛶ == null) {
                r3.ᛶᛴᛵᲁ = null;
            }
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(r2);
        }
    }
}

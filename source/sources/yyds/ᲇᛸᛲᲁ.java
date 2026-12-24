package yyds;

import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛸᛲᲁ {
    public static final ᲇᛸᛲᲁ ᛶᛴᛵᲁ = new ᲇᛸᛲᲁ();
    public static final LinkedHashSet ᛸᛲᛵᲁ = new LinkedHashSet();
    public static volatile boolean ᲇᛲᛲᛳ;
    public static volatile boolean ᲈᛵᲇᛶ;

    public static final void ᛴᛱᛲᛵ(ᲇᛴᲀᲈ r7, Context context, String str) {
        Object next;
        String str2;
        LinearLayout linearLayout = (LinearLayout) r7.ᲁᲈᛳᛸ;
        TextView textView = (TextView) r7.ᲀᛵᛵᲁ;
        Iterator it = ᛵᛷᛳᛵ.ᲈᛵᲇᛶ().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ᲈᛶᛶᛱ r5 = (ᲈᛶᛶᛱ) next;
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᛷᲈᛸᲀ(), str) && r5.ᲀᛵᛵᲁ() == ᛵᛲᲈᲀ.ᲁᲈᲁᛶ) {
                break;
            }
        }
        ᲈᛶᛶᛱ r3 = (ᲈᛶᛶᛱ) next;
        ImageView imageView = (ImageView) r7.ᛶᛲᲁᲀ;
        if (r3 == null) {
            imageView.setImageResource(1711800662);
            textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742175188455424L));
            textView.setTextColor(context.getResources().getColor(1711669384, null));
            linearLayout.setVisibility(8);
            return;
        }
        imageView.setImageResource(1711800577);
        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-741994799828992L));
        textView.setTextColor(context.getResources().getColor(1711669426, null));
        linearLayout.setVisibility(0);
        ((TextView) r7.ᲁᲈᲁᛶ).setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742011979698176L) + r3.ᛸᛲᛵᲁ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742029159567360L));
        if (r3.ᛲᛲᛸᲈ() == 0) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742042044469248L);
        } else if (ᛵᛷᛳᛵ.ᛴᛱᛲᛵ(r3)) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742072109240320L);
        } else {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742153713618944L) + new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742102174011392L), Locale.getDefault()).format(new Date(r3.ᛲᛲᛸᲈ()));
        }
        ((TextView) r7.ᛸᛳᛱᛷ).setText(str2);
    }

    public static boolean ᛶᛴᛵᲁ(String str, String str2) {
        Integer num;
        Integer num2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738361257496576L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738404207169536L);
        try {
            Calendar calendar = Calendar.getInstance();
            int i = (calendar.get(11) * 60) + calendar.get(12);
            List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(str, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738438566907904L)}, 6);
            if (list.size() == 2 && (num = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ((String) list.get(0))) != null) {
                int iIntValue = num.intValue();
                Integer num3 = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ((String) list.get(1));
                if (num3 != null) {
                    int iIntValue2 = (iIntValue * 60) + num3.intValue();
                    List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ(str2, new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738447156842496L)}, 6);
                    if (list2.size() == 2 && (num2 = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ((String) list2.get(0))) != null) {
                        int iIntValue3 = num2.intValue();
                        Integer num4 = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ((String) list2.get(1));
                        if (num4 != null) {
                            int iIntValue4 = (iIntValue3 * 60) + num4.intValue();
                            if (iIntValue2 <= i && i < iIntValue4) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        } catch (Exception e) {
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738455746777088L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d2 -> B:37:0x00d5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Enum ᲇᛸᛵᛶ(yyds.ᲇᲇᛱᛱ r9, java.lang.String r10, yyds.ᲈᛶᛶᛱ r11, boolean r12, yyds.ᲀᛶᛲᲀ r13) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᲇᛸᛲᲁ.ᲇᛸᛵᛶ(yyds.ᲇᲇᛱᛱ, java.lang.String, yyds.ᲈᛶᛶᛱ, boolean, yyds.ᲀᛶᛲᲀ):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᛲᛲᛸᲈ(ᲀᛶᛲᲀ r12) {
        ᲁᛶᛴ r0;
        if (r12 instanceof ᲁᛶᛴ) {
            r0 = (ᲁᛶᛴ) r12;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᲁᛶᛴ(this, r12);
            }
        } else {
            r0 = new ᲁᛶᛴ(this, r12);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        Object obj2 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        int i2 = r0.ᛷᲈᛸᲀ;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            String str = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738820818997248L), Locale.getDefault()).format(new Date());
            String str2 = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738846588801024L), Locale.getDefault()).format(new Date());
            List list = ᛵᛷᛳᛵ.ᲇᛲᛲᛳ();
            ArrayList<ᲀᛷᛶᛳ> arrayList = new ArrayList();
            for (Object obj3 : list) {
                ᲀᛷᛶᛳ r7 = (ᲀᛷᛶᛳ) obj3;
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7.ᲁᛱᲇᛳ(), Boolean.TRUE) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7.ᛲᛴᲁᛷ(), str)) {
                    arrayList.add(obj3);
                }
            }
            if (arrayList.isEmpty()) {
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (ᲀᛷᛶᛳ r5 : arrayList) {
                String str3 = str2 + ':' + r5.ᲀᛵᛵᲁ() + ':' + r5.ᛲᛴᲁᛷ();
                LinkedHashSet linkedHashSet = ᛸᛲᛵᲁ;
                synchronized (linkedHashSet) {
                    if (linkedHashSet.add(str3)) {
                        ArrayList arrayList2 = ᛵᛷᛳᛵ.ᛸᛲᛵᲁ();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj4 : arrayList2) {
                            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲈᛶᛶᛱ) obj4).ᲇᛸᛵᛶ(), r5.ᲀᛵᛵᲁ())) {
                                arrayList3.add(obj4);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            linkedHashMap.put(r5.ᲀᛵᛵᲁ(), arrayList3);
                        }
                    }
                }
            }
            if (linkedHashMap.isEmpty()) {
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
            }
            String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738885243506688L);
            r0.ᛷᲈᛸᲀ = 1;
            obj = ᛸᛲᛵᲁ(linkedHashMap, str4, r0);
            if (obj == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738979732787200L));
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue > 0) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738906718343168L) + iIntValue + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738958257950720L));
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0144: MOVE (r2 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:325), block:B:40:0x0140 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0148: MOVE (r6 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]) (LINE:329), block:B:40:0x0140 */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0143: MOVE (r1 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:324), block:B:40:0x0140 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:146:0x0496 -> B:93:0x0355). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:346:0x09fc -> B:54:0x01d1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 25711. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object ᛸᛲᛵᲁ(java.util.LinkedHashMap r33, java.lang.String r34, yyds.ᲀᛶᛲᲀ r35) {
        /*
            Method dump skipped, instruction units count: 2571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᲇᛸᛲᲁ.ᛸᛲᛵᲁ(java.util.LinkedHashMap, java.lang.String, yyds.ᲀᛶᛲᲀ):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ᲁᲈᲁᛶ(ᲀᛶᛲᲀ r8) {
        ᛶᲀᲀᛶ r0;
        if (r8 instanceof ᛶᲀᲀᛶ) {
            r0 = (ᛶᲀᲀᛶ) r8;
            int i = r0.ᛷᲈᛸᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r0.ᛷᲈᛸᲀ = i - Integer.MIN_VALUE;
            } else {
                r0 = new ᛶᲀᲀᛶ(this, r8);
            }
        } else {
            r0 = new ᛶᲀᲀᛶ(this, r8);
        }
        Object obj = r0.ᛸᛳᛱᛷ;
        int i2 = r0.ᛷᲈᛸᲀ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        try {
            if (i2 == 0) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                ArrayList arrayList = ᛵᛷᛳᛵ.ᛸᛲᛵᲁ();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : arrayList) {
                    String str = ((ᲈᛶᛶᛱ) obj2).ᲇᛸᛵᛶ();
                    Object arrayList2 = linkedHashMap.get(str);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(str, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    ᲀᛷᛶᛳ r5 = ᛵᛷᛳᛵ.ᲇᛸᛵᛶ((String) entry.getKey());
                    if (!(r5 != null ? ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᲁᛱᲇᛳ(), Boolean.TRUE) : false)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                if (!linkedHashMap2.isEmpty()) {
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738490106515456L);
                    r0.ᛷᲈᛸᲀ = 1;
                    obj = ᛸᛲᛵᲁ(linkedHashMap2, str2, r0);
                    Object obj3 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                    if (obj == obj3) {
                        return obj3;
                    }
                }
                return r2;
            }
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738614660567040L));
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue > 0) {
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738511581351936L) + iIntValue + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738563120959488L));
            }
            return r2;
        } catch (Exception e) {
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738584595795968L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
            return r2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object ᲇᛲᛲᛳ(ᲀᛷᛶᛳ r17, ᲈᛶᛶᛱ r18, ᲀᛶᛲᲀ r19) {
        ᛴᲀᛶᲀ r1;
        ᲀᛷᛶᛳ r12;
        ᲈᛶᛶᛱ r13;
        if (r19 instanceof ᛴᲀᛶᲀ) {
            r1 = (ᛴᲀᛶᲀ) r19;
            int i = r1.ᛶᛲᲁᲀ;
            if ((i & Integer.MIN_VALUE) != 0) {
                r1.ᛶᛲᲁᲀ = i - Integer.MIN_VALUE;
            } else {
                r1 = new ᛴᲀᛶᲀ(this, r19);
            }
        } else {
            r1 = new ᛴᲀᛶᲀ(this, r19);
        }
        Object obj = r1.ᛷᲈᛸᲀ;
        int i2 = r1.ᛶᛲᲁᲀ;
        int i3 = 0;
        String str = null;
        Object[] objArr = 0;
        if (i2 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r17.ᛵᛷᛶ(), Boolean.TRUE)) {
                List list = r17.ᛶᛲᲁᲀ();
                if (list == null) {
                    return null;
                }
                ᛳᛵᛶᲁ r2 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
                return (String) ᲈᛴᛱᛵ.ᛸᛷᛶᛳ(list);
            }
            String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-740912468070400L) + r17.ᲁᲈᛳᛸ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-740929647939584L);
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str2, -940568317792256L) != 0) {
                int length = str2.length();
                int i4 = 0;
                while (i4 < length) {
                    int i5 = i4 + 2000;
                    if (i5 > length) {
                        i5 = length;
                    }
                    String strSubstring = str2.substring(i4, i5);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i4 = i5;
                }
            }
            ᲇᲈᛳᛵ r0 = ᲇᲈᛳᛵ.ᛶᛴᛵᲁ;
            List list2 = r17.ᛲᛲᛸᲈ();
            if (list2 == null) {
                list2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
            }
            r12 = r17;
            r1.ᛸᛳᛱᛷ = r12;
            r13 = r18;
            r1.ᲀᛵᛵᲁ = r13;
            r1.ᛶᛲᲁᲀ = 1;
            r0.getClass();
            ᛳᛶᲈᲇ r3 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
            obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(ᛷᲀᛸᛱ.ᛲᛲᛸᲈ, new ᛷᲁᲇᛱ(list2, objArr == true ? 1 : 0, (byte) 6), r1);
            ᛱᲇᛶ r4 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
            if (obj == r4) {
                return r4;
            }
        } else {
            if (i2 != 1) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-741187345977344L));
                return null;
            }
            ᲈᛶᛶᛱ r5 = r1.ᲀᛵᛵᲁ;
            ᲀᛷᛶᛳ r6 = r1.ᛸᛳᛱᛷ;
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            r12 = r6;
            r13 = r5;
        }
        ᛸᲈᲈᛵ r7 = (ᛸᲈᲈᛵ) obj;
        if (r7 == null) {
            StringBuilder sb = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-741041317089280L));
            ᲀᛴᛶᛴ r8 = r12.ᲁᲈᲁᛶ();
            sb.append(r8 != null ? r8.ᛴᛱᛲᛵ : null);
            ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(sb.toString());
            ᲀᛴᛶᛴ r9 = r12.ᲁᲈᲁᛶ();
            if (r9 == null) {
                r9 = ᲀᛴᛶᛴ.ᲁᲈᲁᛶ;
            }
            int iOrdinal = r9.ordinal();
            if (iOrdinal == 0) {
                ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(r13.ᛸᛳᛱᛷ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-741092856696832L));
                return null;
            }
            if (iOrdinal != 1) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return null;
            }
            List list3 = r12.ᛶᛲᲁᲀ();
            if (list3 != null) {
                ᛳᛵᛶᲁ r10 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
                str = (String) ᲈᛴᛱᛵ.ᛸᛷᛶᛳ(list3);
            }
            if (str == null) {
                ᲀᛵᛴᛶ.ᲁᲈᛳᛸ(r13.ᛸᛳᛱᛷ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-741140101337088L));
            }
            return str;
        }
        ᲇᲈᛳᛵ r11 = ᲇᲈᛳᛵ.ᛶᛴᛵᲁ;
        String str3 = r12.ᛸᛳᛱᛷ();
        if (str3 == null) {
            str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-740964007677952L);
        }
        r11.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743278995050496L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743317649756160L);
        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743356304461824L);
        String str5 = r7.ᛸᛲᛵᲁ();
        if (str5 == null) {
            str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743403549102080L);
        }
        String str6 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str3, str4, str5);
        String str7 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743407844069376L);
        String str8 = r7.ᲈᛵᲇᛶ();
        if (str8 == null) {
            str8 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743437908840448L);
        }
        String str9 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str6, str7, str8);
        String str10 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743442203807744L);
        String str11 = r7.ᲇᛲᛲᛳ();
        if (str11 == null) {
            str11 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743489448448000L);
        }
        String str12 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str9, str10, str11);
        String str13 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743493743415296L);
        String str14 = r7.ᲇᛸᛵᛶ();
        if (str14 == null) {
            str14 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743523808186368L);
        }
        String str15 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str12, str13, str14);
        String str16 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743528103153664L);
        String str17 = r7.ᛶᛴᛵᲁ();
        if (str17 == null) {
            str17 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743571052826624L);
        }
        String str18 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str15, str16, str17);
        String str19 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743575347793920L);
        String str20 = r7.ᛴᛱᛲᛵ();
        if (str20 == null) {
            str20 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743605412564992L);
        }
        String str21 = ᲇᛱᛴᛱ.ᛶᛲᲈᲈ(str18, str19, str20);
        String str22 = ᲁᛸᛵᛴ.ᲇᛸᛵᛶ(-741011252318208L, str21, -940667102040064L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940568317792256L);
        if (str22.length() != 0) {
            int length2 = str22.length();
            while (i3 < length2) {
                int i6 = i3 + 2000;
                if (i6 > length2) {
                    i6 = length2;
                }
                String strSubstring2 = str22.substring(i3, i6);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                i3 = i6;
            }
        }
        return str21;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0166  */
    /* JADX WARN: Code duplicated, block: B:74:0x0181  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b7  */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02a5, code lost:
    
        if (r3 == r7) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0178, code lost:
    
        if (r3 != r7) goto L71;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x0181, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [yyds.ᛲᛲᛷ] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r20v0, types: [yyds.ᲇᛸᛲᲁ] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0178 -> B:71:0x017a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ᲈᛵᲇᛶ(ᲀᛷᛶᛳ r21, ᲈᛶᛶᛱ r22, ᲀᛶᛲᲀ r23) {
        ᛳᲈᛵ r4;
        boolean z;
        Iterator it;
        List list;
        String str;
        String str2;
        int length;
        int i;
        ᲈᛶᛶᛱ r2 = r22;
        if (r23 instanceof ᛳᲈᛵ) {
            r4 = (ᛳᲈᛵ) r23;
            int i2 = r4.ᲁᛱᲇᛳ;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r4.ᲁᛱᲇᛳ = i2 - Integer.MIN_VALUE;
            } else {
                r4 = new ᛳᲈᛵ(this, r23);
            }
        } else {
            r4 = new ᛳᲈᛵ(this, r23);
        }
        Object obj = r4.ᲁᲈᛳᛸ;
        int i3 = r4.ᲁᛱᲇᛳ;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        byte b = 1;
        ?? r14 = 0;
        ᛶᛱᛴᲈ r15 = null;
        ᛱᲇᛶ r7 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        if (i3 == 0) {
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            ᲁᲇᛵᛱ r3 = ᲁᲇᛵᛱ.ᛶᛴᛵᲁ;
            String str3 = r21.ᲈᛵᲇᛶ();
            r3.getClass();
            String str4 = ᲁᲇᛵᛱ.ᲈᛵᲇᛶ(str3);
            ᛵᛸᛶᛳ.ᛶᛴᛵᲁ.getClass();
            String str5 = ᛵᛸᛶᛳ.ᲁᛱᲇᛳ();
            List list2 = r21.ᲇᛸᛵᛶ();
            List list3 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
            if (list2 == null) {
                list2 = list3;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                ᛳᛵᛳ r10 = (ᛳᛵᛳ) obj2;
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r10.ᲈᛵᲇᛶ()) && ((str = r10.ᛸᛲᛵᲁ()) == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r10.ᛸᛲᛵᲁ(), str5))) {
                    arrayList.add(obj2);
                }
            }
            List list4 = r21.ᛷᲈᛸᲀ();
            if (list4 != null) {
                list3 = list4;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list3) {
                ᛷᲇᲁᲇ r11 = (ᛷᲇᲁᲇ) obj3;
                if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r11.ᲇᛲᛲᛳ()) && new File(r11.ᲇᛲᛲᛳ()).isFile()) {
                    arrayList2.add(obj3);
                }
            }
            int iHashCode = str4.hashCode();
            if (iHashCode != 66095142) {
                if (iHashCode != 69775675) {
                    if (iHashCode == 73372635 && str4.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-740444316635136L))) {
                        z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r21.ᛵᛷᛶ(), Boolean.TRUE) || ((list = r21.ᛶᛲᲁᲀ()) != null && (list.isEmpty() ^ true));
                        ArrayList arrayList3 = new ArrayList();
                        if (!arrayList.isEmpty()) {
                            arrayList3.add(new ᛲᲀᲁᲈ(arrayList, r14, i4 == true ? (byte) 1 : (byte) 0));
                        }
                        if (!arrayList2.isEmpty()) {
                            arrayList3.add(new ᛲᲀᲁᲈ(arrayList2, r14, b));
                        }
                        if (z) {
                            arrayList3.add(new ᛱᛸᛵᛸ(r21, r2, null));
                        }
                        List list5 = ᲈᛴᛱᛵ.ᲈᛲᛵᛶ(arrayList3);
                        Collections.shuffle(list5);
                        it = ((ArrayList) list5).iterator();
                        if (it.hasNext()) {
                            ᲀᛸᲁᛱ r5 = (ᲀᛸᲁᛱ) it.next();
                            r4.ᛸᛳᛱᛷ = r2;
                            r4.ᲀᛵᛵᲁ = it;
                            r4.ᛷᲈᛸᲀ = z;
                            r4.ᲁᛱᲇᛳ = 1;
                            obj = r5.ᲁᲈᲁᛶ(r4);
                        }
                        if (r15 == null) {
                            str2 = r2.ᛸᛳᛱᛷ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-740646180098048L);
                            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str2, -940568317792256L) != 0) {
                                length = str2.length();
                                while (i5 < length) {
                                    i = i5 + 2000;
                                    if (i > length) {
                                        i = length;
                                    }
                                    String strSubstring = str2.substring(i5, i);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                                    i5 = i;
                                }
                            }
                        }
                        return r15;
                    }
                    return r7;
                }
                if (str4.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-740418546831360L))) {
                    ᛳᛵᛶᲁ r0 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
                    ᛷᲇᲁᲇ r1 = (ᛷᲇᲁᲇ) ᲈᛴᛱᛵ.ᛸᛷᛶᛳ(arrayList2);
                    ᛷᛵᲈᲈ r16 = r1 != null ? new ᛷᛵᲈᲈ(r1) : null;
                    if (r16 == null) {
                        String str6 = r2.ᛸᛳᛱᛷ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-740586050555904L);
                        if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str6, -940568317792256L) != 0) {
                            int length2 = str6.length();
                            while (i6 < length2) {
                                int i7 = i6 + 2000;
                                if (i7 > length2) {
                                    i7 = length2;
                                }
                                String strSubstring2 = str6.substring(i6, i7);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                                ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring2);
                                i6 = i7;
                            }
                        }
                    }
                    return r16;
                }
            } else if (str4.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-740470086438912L))) {
                ᛳᛵᛶᲁ r6 = ᛵᲈᲈᛵ.ᛴᛱᛲᛵ;
                ᛳᛵᛳ r8 = (ᛳᛵᛳ) ᲈᛴᛱᛵ.ᛸᛷᛶᛳ(arrayList);
                r14 = r8 != null ? new ᲁᲈᲀᛳ(r8) : 0;
                if (r14 == 0) {
                    String str7 = r2.ᛸᛳᛱᛷ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-740495856242688L);
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str7, -940568317792256L) != 0) {
                        int length3 = str7.length();
                        while (i4 < length3) {
                            int i8 = i4 + 2000;
                            if (i8 > length3) {
                                i8 = length3;
                            }
                            String strSubstring3 = str7.substring(i4, i8);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring3);
                            i4 = i8;
                        }
                    }
                }
                return r14;
            }
            r4.ᛸᛳᛱᛷ = null;
            r4.ᲁᛱᲇᛳ = 2;
            obj = ᲇᛲᛲᛳ(r21, r2, r4);
        } else {
            if (i3 == 1) {
                z = r4.ᛷᲈᛸᲀ;
                it = r4.ᲀᛵᛵᲁ;
                r2 = r4.ᛸᛳᛱᛷ;
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                r15 = (ᛶᛱᛴᲈ) obj;
                if (r15 == null) {
                    if (it.hasNext()) {
                        ᲀᛸᲁᛱ r9 = (ᲀᛸᲁᛱ) it.next();
                        r4.ᛸᛳᛱᛷ = r2;
                        r4.ᲀᛵᛵᲁ = it;
                        r4.ᛷᲈᛸᲀ = z;
                        r4.ᲁᛱᲇᛳ = 1;
                        obj = r9.ᲁᲈᲁᛶ(r4);
                    }
                }
                if (r15 == null) {
                    str2 = r2.ᛸᛳᛱᛷ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-740646180098048L);
                    if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str2, -940568317792256L) != 0) {
                        length = str2.length();
                        while (i5 < length) {
                            i = i5 + 2000;
                            if (i > length) {
                                i = length;
                            }
                            String strSubstring4 = str2.substring(i5, i);
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                            ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring4);
                            i5 = i;
                        }
                    }
                }
                return r15;
            }
            if (i3 != 2) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-740706309640192L));
                return null;
            }
            ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
        }
        String str8 = (String) obj;
        if (str8 != null) {
            return new ᛱᲀᛱᲇ(str8);
        }
        return null;
    }
}

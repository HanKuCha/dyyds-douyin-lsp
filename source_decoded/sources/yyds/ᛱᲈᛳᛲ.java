package yyds;

import android.net.Uri;
import android.text.TextPaint;
import android.view.KeyEvent;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᲈᛳᛲ implements ᛴᛸᛵᛶ {
    public static final ᛸᛲᲈᛴ ᛶᛴᛵᲁ;
    public static final ᛸᛲᲈᛴ ᲈᛵᲇᛶ;
    public static final StackTraceElement[] ᲇᛲᛲᛳ = new StackTraceElement[0];
    public static final ᲀᛶᛵᲈ ᛸᛲᛵᲁ = new ᲀᛶᛵᲈ(new ᛳᛵᲀᛸ(15), new ᛳᛳᲀᲀ(2));
    public static final ᲀᛶᛵᲈ ᲇᛸᛵᛶ = new ᲀᛶᛵᲈ(new ᛳᛵᲀᛸ(16), new ᛳᛵᲀᛸ(17));
    public static final ᲀᛶᛵᲈ ᛴᛱᛲᛵ = new ᲀᛶᛵᲈ(new ᛳᛵᲀᛸ(18), new ᛳᛵᲀᛸ(19));
    public static final ᲀᛶᛵᲈ ᛲᛲᛸᲈ = new ᲀᛶᛵᲈ(new ᛳᛵᲀᛸ(20), new ᛳᛵᲀᛸ(21));
    public static final ᲀᛶᛵᲈ ᲁᲈᲁᛶ = new ᲀᛶᛵᲈ(new ᛳᛵᲀᛸ(22), new ᛳᛵᲀᛸ(23));
    public static final ᲀᛶᛵᲈ ᛸᛳᛱᛷ = new ᲀᛶᛵᲈ(new ᛳᛵᲀᛸ(24), new ᛳᛵᲀᛸ(25));
    public static final ᲀᛶᛵᲈ ᲀᛵᛵᲁ = new ᲀᛶᛵᲈ(new ᛳᛵᲀᛸ(26), new ᛳᛵᲀᛸ(27));
    public static final ᲀᛶᛵᲈ ᛷᲈᛸᲀ = new ᲀᛶᛵᲈ(new ᛳᛵᲀᛸ(28), new ᛳᛵᲀᛸ(29));
    public static final ᲀᛶᛵᲈ ᲁᲈᛳᛸ = new ᲀᛶᛵᲈ(new ᛳᛳᲀᲀ(0), new ᛳᛳᲀᲀ(1));

    static {
        byte b = 1;
        ᛶᛴᛵᲁ = new ᛸᛲᲈᛴ("REMOVED_TASK", b);
        ᲈᛵᲇᛶ = new ᛸᛲᲈᛴ("CLOSED_EMPTY", b);
    }

    public static final ᛱᛲᛵᛶ ᛲᛲᛸᲈ(ᲀᛳᛶᲁ r3, ᲀᛶᛵᲈ r4, String str, ᛶᲁᲀᲁ r6) {
        ᛴᛱᲀᲀ r5;
        boolean z = r6.ᛴᛱᛲᛵ(r3);
        Object obj = r6.ᛶᛲᲈᲈ();
        Object obj2 = ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
        if (z || obj == obj2) {
            obj = new ᛱᛲᛵᛶ(r3, r4, str);
            r6.ᲇᛴᲈᲈ(obj);
        }
        ᛱᛲᛵᛶ r1 = (ᛱᛲᛵᛶ) obj;
        boolean z2 = r6.ᛴᛱᛲᛵ(r3) | r6.ᲁᲈᲁᛶ(r1);
        Object obj3 = r6.ᛶᛲᲈᲈ();
        if (z2 || obj3 == obj2) {
            obj3 = new ᛲᛳᛱ((Object) r3, (Object) r1, (byte) 10);
            r6.ᲇᛴᲈᲈ(obj3);
        }
        ᛱᛵᲀᛸ.ᲈᛵᲇᛶ(r1, (ᲀᛸᲁᛱ) obj3, r6);
        if (r3.ᛲᛲᛸᲈ() && (r5 = (ᛴᛱᲀᲀ) r1.ᲈᛵᲇᛶ.getValue()) != null) {
            ᲀᛳᛶᲁ r7 = r1.ᲇᛲᛲᛳ;
            r5.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ(r5.ᲁᲈᲁᛶ.ᲁᲈᲁᛶ(r7.ᛴᛱᛲᛵ().ᛶᛴᛵᲁ), r5.ᲁᲈᲁᛶ.ᲁᲈᲁᛶ(r7.ᛴᛱᛲᛵ().ᲈᛵᲇᛶ), (ᛷᛳᲇᲁ) r5.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ(r7.ᛴᛱᛲᛵ()));
        }
        return r1;
    }

    public static Set ᛲᛴᲁᛷ() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (objInvoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static ᛶᲁᛵᛸ ᛴᛱᛲᛵ(ᛶᲁᛵᛸ r2, ᛶᛵᲁᛵ r3, ᲁᛸᲁᛸ r4, boolean z, ᛷᛲᲁᛶ r6) {
        ᛶᲁᛵᛸ r0;
        if (r4 instanceof ᲁᛸᲁᛸ) {
            r0 = new ᛷᲁᛱᛲ(r3, r4, z, r6);
        } else if (r4 == null) {
            r0 = new ᛷᲁᛱᛲ(r3, null, z, r6);
        } else {
            r0 = r3 != null ? ᛲᛶᲁᛳ.ᛶᛴᛵᲁ(r3, r4).ᲇᛲᛲᛳ(new ᛷᲁᛱᛲ(r3, null, z, r6)) : new ᛱᲇᛲᛷ(new ᲈᛳᛵᲇ(r4, z, r6));
        }
        return r2.ᲇᛲᛲᛳ(r0);
    }

    public static final int ᛵᛷᛶ(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static ᛲᛸᛱᲇ ᛵᲇᛴᲇ(String str) throws ProtocolException {
        int i;
        String strSubstring;
        boolean z = ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "HTTP/1.", false);
        ᛳᛲᲈᛸ r3 = ᛳᛲᲈᛸ.ᛲᛲᛸᲈ;
        ᛳᛲᲈᛸ r4 = ᛳᛲᲈᛸ.ᲁᲈᲁᛶ;
        if (z) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                r3 = r4;
            }
        } else if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "ICY ", false)) {
            i = 4;
        } else {
            if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "SOURCETABLE ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 12;
            r3 = r4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        Integer num = ᲇᛱᛴᛱ.ᲁᛳᛵᲀ(str.substring(i, i2));
        if (num == null) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        int iIntValue = num.intValue();
        if (str.length() <= i2) {
            strSubstring = "";
        } else {
            if (str.charAt(i2) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            strSubstring = str.substring(i + 4);
        }
        return new ᛲᛸᛱᲇ(r3, iIntValue, strSubstring);
    }

    public static boolean ᛶᛱᛳᛸ(int i, int i2, int i3, int i4) {
        return (i3 == 1 || i3 == 2 || (i3 == 4 && i != 2)) || (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2));
    }

    public static ᲈᲇᛱᲈ ᛷᲈᛸᲀ(String str) {
        ᲈᲇᛱᲈ r0 = new ᲈᲇᛱᲈ(str.getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ));
        r0.ᲁᲈᲁᛶ = str;
        return r0;
    }

    public static void ᛸᛲᛵᲁ(ᛱᛵᲇᛱ r5, List list, ᲇᛸᲇᛶ r7) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int i2 = r5.ᲇᛲᛲᛳ((ᛷᛳᲁᛵ) list.get(i));
            int i3 = r5.ᲇᛱᲈᛵ(r5.ᲈᛵᲇᛶ, r5.ᛵᛷᛶ(i2));
            Object obj = i3 < r5.ᛴᛱᛲᛵ(r5.ᲈᛵᲇᛶ, r5.ᛵᛷᛶ(i2 + 1)) ? r5.ᲇᛲᛲᛳ[r5.ᛲᛲᛸᲈ(i3)] : ᛷᲈᲀᛵ.ᛶᛴᛵᲁ;
            ᛸᛳᲇᲇ r2 = obj instanceof ᛸᛳᲇᲇ ? (ᛸᛳᲇᲇ) obj : null;
            if (r2 != null) {
                r2.ᛶᛴᛵᲁ = r7;
            }
        }
    }

    public static final Object ᛸᛳᛱᛷ(long j, ᛲᛲᛷ r5) {
        if (j > 0) {
            ᛶᛴᛲᛵ r0 = new ᛶᛴᛲᛵ(1, ᛷᛴᛱᲀ.ᛸᛴᲈᛳ(r5));
            r0.ᲈᛴᛱᲇ();
            if (j < Long.MAX_VALUE) {
                ᲁᛱᲇᛳ(r0.ᲀᛵᛵᲁ).ᛸᛳᛶᲁ(j, r0);
            }
            Object obj = r0.ᲁᛵᲀᛵ();
            if (obj == ᛱᲇᛶ.ᛴᛱᛲᛵ) {
                return obj;
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    public static final boolean ᛸᛳᛶᲁ(Object obj) {
        return obj == ᛶᛸᛵᛶ.ᛶᛴᛵᲁ;
    }

    public static final ᲁᛷᛷᛴ ᛸᛴᲈᛳ(int i, ᛵᛲᛱᛴ r5, ᛶᲁᲀᲁ r6) {
        Object obj = r6.ᛶᛲᲈᲈ();
        if (obj == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
            obj = new ᲁᛷᛷᛴ(i, true, r5);
            r6.ᲇᛴᲈᲈ(obj);
        }
        ᲁᛷᛷᛴ r0 = (ᲁᛷᛷᛴ) obj;
        if (!r0.ᲁᲈᲁᛶ.equals(r5)) {
            r0.ᲁᲈᲁᛶ = r5;
            if (r0.ᛲᛲᛸᲈ) {
                ᛸᛳᲇᲇ r4 = r0.ᛸᛳᛱᛷ;
                if (r4 != null) {
                    ᲇᛸᲇᛶ r7 = r4.ᛶᛴᛵᲁ;
                    if (r7 != null) {
                        r7.ᛸᛳᛶᲁ(r4, null);
                    }
                    r0.ᛸᛳᛱᛷ = null;
                }
                ArrayList arrayList = r0.ᲀᛵᛵᲁ;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ᛸᛳᲇᲇ r2 = (ᛸᛳᲇᲇ) arrayList.get(i2);
                        ᲇᛸᲇᛶ r3 = r2.ᛶᛴᛵᲁ;
                        if (r3 != null) {
                            r3.ᛸᛳᛶᲁ(r2, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return r0;
    }

    public static final Object ᲀᛵᛵᲁ(long j, ᲀᛶᛲᲀ r18) {
        long j2;
        ᛴᛳᛳᛵ r2 = ᛱᲀᲈᛵ.ᛴᛱᛲᛵ;
        long j3 = 0;
        boolean z = j > 0;
        if (z) {
            long j4 = ᛴᛸᛳᛶ.ᲇᲈᛷᲈ(999999L, ᛵᲀᲈᲈ.ᛲᛲᛸᲈ);
            int i = ((int) j) & 1;
            if (i == (((int) j4) & 1)) {
                long j5 = j >> 1;
                long j6 = j4 >> 1;
                if (i == 0) {
                    long j7 = j5 + j6;
                    if (-4611686018426999999L > j7 || j7 >= 4611686018427000000L) {
                        j2 = ᛴᛸᛳᛶ.ᲁᲈᛳᛸ(j7 / 1000000);
                    } else {
                        j2 = j7 << 1;
                        int i2 = ᲈᲇᲀᲈ.ᛶᛴᛵᲁ;
                    }
                } else {
                    long j8 = ᛴᛸᛳᛶ.ᛸᛲᛵᲁ(j5, j6);
                    if (j8 == 9223372036854759646L) {
                        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Summing infinite durations of different signs yields an undefined result.");
                    } else if (j8 == 4611686018427387903L || j8 == -4611686018427387903L) {
                        j2 = ᛴᛸᛳᛶ.ᲁᲈᛳᛸ(j8);
                    } else if (-4611686018426L > j8 || j8 >= 4611686018427L) {
                        j2 = ᛴᛸᛳᛶ.ᲁᲈᛳᛸ(ᛲᛸᛸᛲ.ᲇᛸᛵᛶ(j8, -4611686018427387903L, 4611686018427387903L));
                    } else {
                        j2 = (j8 * 1000000) << 1;
                        int i3 = ᲈᲇᲀᲈ.ᛶᛴᛵᲁ;
                    }
                }
            } else {
                j2 = i == 1 ? ᛱᲀᲈᛵ.ᛶᛴᛵᲁ(j >> 1, j4 >> 1) : ᛱᲀᲈᛵ.ᛶᛴᛵᲁ(j4 >> 1, j >> 1);
            }
            j3 = ((((int) j2) & 1) != 1 || j2 == ᛱᲀᲈᛵ.ᛲᛲᛸᲈ || j2 == ᛱᲀᲈᛵ.ᲁᲈᲁᛶ) ? ᛱᲀᲈᛵ.ᲈᛵᲇᛶ(j2, ᛵᲀᲈᲈ.ᲁᲈᲁᛶ) : j2 >> 1;
        } else if (z) {
            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
        }
        Object obj = ᛸᛳᛱᛷ(j3, r18);
        return obj == ᛱᲇᛶ.ᛴᛱᛲᛵ ? obj : ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    public static final ᲇᲈᛲᲈ ᲁᛱᲇᛳ(ᲁᲇᛷᛱ r1) {
        ᲁᛴᲀᛳ r2 = r1.ᛳᲈᲁᛲ(ᛱᲇᛵ.ᲁᲈᲁᛶ);
        ᲇᲈᛲᲈ r3 = r2 instanceof ᲇᲈᛲᲈ ? (ᲇᲈᛲᲈ) r2 : null;
        return r3 == null ? ᛶᛷᲇᛶ.ᛶᛴᛵᲁ : r3;
    }

    public static final boolean ᲁᛵᲀᛵ(KeyEvent keyEvent) {
        long j = ᛴᛵᲈᛷ.ᛶᛴᛵᲁ(keyEvent.getKeyCode());
        return ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᲁᲈᲁᛶ) || ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᛷᲈᛸᲀ) || ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᛲᛴᲁᛷ) || ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᲀᛵᛵᲁ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ᛶᛵᛵᛱ ᲁᲈᛳᛸ(ᛷᛶᲈᛲ r7, int i, ArrayList arrayList, ᛶᛵᛵᛱ r10) {
        int i2;
        int i3 = i == 0 ? r7.ᛶᛱᲇᛶ : r7.ᛸᛷᛶᛳ;
        if (i3 != -1) {
            if (r10 != null && i3 == r10.ᲈᛵᲇᛶ) {
                return r10;
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                ᛶᛵᛵᛱ r4 = (ᛶᛵᛵᛱ) arrayList.get(i4);
                if (r4.ᲈᛵᲇᛶ == i3) {
                    if (r10 != null) {
                        r10.ᲇᛲᛲᛳ(i, r4);
                        arrayList.remove(r10);
                    }
                    r10 = r4;
                    break;
                }
            }
        }
        if (r10 == null) {
            if (r7 instanceof ᲈᛴᛷᛵ) {
                ᲈᛴᛷᛵ r3 = (ᲈᛴᛷᛵ) r7;
                int i5 = 0;
                while (true) {
                    if (i5 >= r3.ᛲᛸᛱᛷ) {
                        i2 = -1;
                        break;
                    }
                    ᛷᛶᲈᛲ r5 = r3.ᛸᛸᛶᲈ[i5];
                    if ((i == 0 && (i2 = r5.ᛶᛱᲇᛶ) != -1) || (i == 1 && (i2 = r5.ᛸᛷᛶᛳ) != -1)) {
                        break;
                    }
                    i5++;
                }
                if (i2 != -1) {
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        ᛶᛵᛵᛱ r6 = (ᛶᛵᛵᛱ) arrayList.get(i6);
                        if (r6.ᲈᛵᲇᛶ == i2) {
                            r10 = r6;
                            break;
                        }
                    }
                }
            }
            if (r10 == null) {
                r10 = new ᛶᛵᛵᛱ();
                r10.ᛶᛴᛵᲁ = new ArrayList();
                r10.ᛸᛲᛵᲁ = null;
                r10.ᲇᛸᛵᛶ = -1;
                int i7 = ᛶᛵᛵᛱ.ᛴᛱᛲᛵ;
                ᛶᛵᛵᛱ.ᛴᛱᛲᛵ = i7 + 1;
                r10.ᲈᛵᲇᛶ = i7;
                r10.ᲇᛲᛲᛳ = i;
            }
            arrayList.add(r10);
        }
        ArrayList arrayList2 = r10.ᛶᛴᛵᲁ;
        if (arrayList2.contains(r7)) {
            return r10;
        }
        arrayList2.add(r7);
        if (r7 instanceof ᛷᛲᛷᛸ) {
            ᛷᛲᛷᛸ r2 = (ᛷᛲᛷᛸ) r7;
            r2.ᲇᲀᛵᛴ.ᲈᛵᲇᛶ(r2.ᛷᛵᲈᛱ == 0 ? 1 : 0, arrayList, r10);
        }
        int i8 = r10.ᲈᛵᲇᛶ;
        if (i == 0) {
            r7.ᛶᛱᲇᛶ = i8;
            r7.ᛵᛸᛵᛴ.ᲈᛵᲇᛶ(i, arrayList, r10);
            r7.ᛷᲀᛴᛱ.ᲈᛵᲇᛶ(i, arrayList, r10);
        } else {
            r7.ᛸᛷᛶᛳ = i8;
            r7.ᲁᛱᲀᲈ.ᲈᛵᲇᛶ(i, arrayList, r10);
            r7.ᛶᛲᲈᲈ.ᲈᛵᲇᛶ(i, arrayList, r10);
            r7.ᛵᛱᛲᛴ.ᲈᛵᲇᛶ(i, arrayList, r10);
        }
        r7.ᛶᛵ.ᲈᛵᲇᛶ(i, arrayList, r10);
        return r10;
    }

    public static ᲈᲇᛱᲈ ᲁᲈᲁᛶ(String str) {
        if (str.length() % 2 != 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i << 1;
            bArr[i] = (byte) (ᛶᛵᲈ.ᲁᲈᲁᛶ(str.charAt(i2 + 1)) + (ᛶᛵᲈ.ᲁᲈᲁᛶ(str.charAt(i2)) << 4));
        }
        return new ᲈᲇᛱᲈ(bArr);
    }

    public static final int ᲇᛸᛵᛶ(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    public static final ᛱᲁᲇᛱ ᲇᲈᛱᛵ(Object obj) {
        if (obj != ᛶᛸᛵᛶ.ᛶᛴᛵᲁ) {
            return (ᛱᲁᲇᛱ) obj;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Does not contain segment");
        return null;
    }

    public static final void ᲈᛴᛱᲇ(TextPaint textPaint, float f) {
        if (Float.isNaN(f)) {
            return;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        textPaint.setAlpha(Math.round(f * 255.0f));
    }

    public static boolean ᲈᛶᛱᛳ(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public abstract ᲀᛸᛱᲇ ᛶᛲᲁᲀ();

    @Override // yyds.ᛴᛸᛵᛶ
    public void ᲇᛲᛲᛳ() {
    }

    @Override // yyds.ᛴᛸᛵᛶ
    public void ᲈᛵᲇᛶ() {
    }
}

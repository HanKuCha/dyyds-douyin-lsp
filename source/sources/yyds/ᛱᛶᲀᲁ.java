package yyds;

import android.app.Application;
import android.graphics.Bitmap;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public abstract class ᛱᛶᲀᲁ {
    public static Application ᛶᛴᛵᲁ;
    public static ᛱᲇᛵ ᛸᛲᛵᲁ;
    public static final ᛲᛸᛲᲈ ᛸᛳᛱᛷ;
    public static final ᲀᛷᲇᛵ ᲁᲈᲁᛶ;
    public static ᛴᛳᛳᛵ ᲇᛲᛲᛳ;
    public static Boolean ᲇᛸᛵᛶ;
    public static ᲀᛲᛴ ᲈᛵᲇᛶ;
    public static final Object ᛴᛱᛲᛵ = new Object();
    public static final byte[] ᛲᛲᛸᲈ = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final ᲁᛷᛱᲀ ᲀᛵᛵᲁ = new ᲁᛷᛱᲀ(14);

    static {
        byte b = 13;
        ᲁᲈᲁᛶ = new ᲀᛷᲇᛵ(b);
        ᛸᛳᛱᛷ = new ᛲᛸᛲᲈ(b);
    }

    public static final void ᛱᛸᛷᛸ(View view, StringBuilder sb) {
        String string;
        String string2;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            CharSequence text = textView.getText();
            if (text != null && (string2 = text.toString()) != null) {
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string2)) {
                    string2 = null;
                }
                if (string2 != null) {
                    sb.append(string2);
                    sb.append(' ');
                }
            }
            CharSequence hint = textView.getHint();
            if (hint != null && (string = hint.toString()) != null) {
                String str = ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(string) ? null : string;
                if (str != null) {
                    sb.append(str);
                    sb.append(' ');
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97092575432704L);
                ᛱᛸᛷᛸ(childAt, sb);
            }
        }
    }

    public static final boolean ᛲᛲᛸᲈ(ᲈᛱᛴᲀ r1) {
        return (r1.ᲈᛵᲇᛶ() || !r1.ᲁᲈᲁᛶ || r1.ᛸᛲᛵᲁ) ? false : true;
    }

    public static long ᛲᛴᲁᛷ(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int iMin = Math.min(i, 262142);
        int iMin2 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int i6 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    ᛴᛸᛶᛶ.ᲀᛵᛵᲁ(i6);
                    throw new ᲀᛸᛳᲀ();
                }
                i5 = 8190;
            }
        }
        return ᛴᛸᛶᛶ.ᛶᛴᛵᲁ(iMin, iMin2, Math.min(i5, i3), i4 != Integer.MAX_VALUE ? Math.min(i5, i4) : Integer.MAX_VALUE);
    }

    public static final void ᛲᲀᛳᛶ(Object obj, ᛶᲀᲇᲁ r2, ᛶᲁᲀᲁ r3) {
        if (r3.ᛸᛲᲁᲀ || !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛶᛲᲈᲈ(), obj)) {
            r3.ᲇᛴᲈᲈ(obj);
            r3.ᲈᛵᲇᛶ(obj, r2);
        }
    }

    public static final void ᛳᲈᲁᛲ(ᛶᲁᲀᲁ r2, ᲀᛸᲁᛱ r3) {
        r2.ᲈᛵᲇᛶ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ, new ᲁᲈᛳᛸ(r3, (byte) 16));
    }

    public static final boolean ᛴᛱᛲᛵ(ᲈᛱᛴᲀ r1) {
        return !r1.ᲁᲈᲁᛶ && r1.ᛸᛲᛵᲁ;
    }

    public static String ᛵᛷᛶ(String str) {
        int length = str.length();
        char[] cArr = new char[length + 3];
        cArr[0] = 'g';
        cArr[1] = 'e';
        cArr[2] = 't';
        char cCharAt = str.charAt(0);
        if (cCharAt >= 'a' && cCharAt <= 'z') {
            cCharAt = (char) (cCharAt - ' ');
        }
        cArr[3] = cCharAt;
        for (int i = 1; i < length; i++) {
            cArr[i + 3] = str.charAt(i);
        }
        return new String(cArr);
    }

    public static void ᛵᛸᛵᛴ(CharSequence charSequence) {
        ᲇᛴᲀᛲ r0 = new ᲇᛴᲀᛲ((byte) 1);
        r0.ᲇᛲᛲᛳ = charSequence;
        r0.ᲈᛵᲇᛶ = 0;
        ᲀᲈᛳᲁ(r0);
    }

    public static final boolean ᛵᲇᛴᲇ(ᲈᛱᛴᲀ r10, long j, long j2) {
        int i = r10.ᛸᛳᛱᛷ == 1 ? 1 : 0;
        long j3 = r10.ᲇᛲᛲᛳ;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float f = i;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32)) * f;
        float f2 = ((int) (j >> 32)) + fIntBitsToFloat3;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * f;
        return (fIntBitsToFloat < (-fIntBitsToFloat3)) | (fIntBitsToFloat > f2) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((float) ((int) (j & 4294967295L))) + fIntBitsToFloat4);
    }

    public static ᲇᲈᲁᛱ[] ᛶᛱᛳᛸ(int i) {
        ᲇᲈᲁᛱ[] r0 = new ᲇᲈᲁᛱ[i];
        for (int i2 = 0; i2 < i; i2++) {
            r0[i2] = new ᲇᲈᲁᛱ();
        }
        return r0;
    }

    public static Bitmap ᛶᛲᲁᲀ(Bitmap bitmap) {
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || bitmap.isRecycled()) {
            return null;
        }
        int iMax = Math.max(bitmap.getWidth(), bitmap.getHeight());
        if (iMax <= 256 && bitmap.getConfig() != Bitmap.Config.HARDWARE) {
            return bitmap;
        }
        float fMin = Math.min(1.0f, 256.0f / iMax);
        int i = ᛶᛵᲈ.ᲇᛵᲀᛷ(bitmap.getWidth() * fMin);
        if (i < 1) {
            i = 1;
        }
        int i2 = ᛶᛵᲈ.ᲇᛵᲀᛷ(bitmap.getHeight() * fMin);
        if (i2 < 1) {
            i2 = 1;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-655172035940352L);
        if (bitmapCreateScaledBitmap.getConfig() != Bitmap.Config.HARDWARE) {
            return bitmapCreateScaledBitmap;
        }
        Bitmap bitmapCopy = bitmapCreateScaledBitmap.copy(Bitmap.Config.ARGB_8888, false);
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        return bitmapCopy;
    }

    public static ᲁᲁᛴ ᛶᛴᛵᲁ(int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if (i == -2) {
            if (i2 != 1) {
                return new ᛴᛶᛵ(1, i2);
            }
            ᛴᛱᛳᛱ.ᲈᛵᲇᛶ.getClass();
            return new ᲁᲁᛴ(ᛲᛳᲀᛱ.ᲈᛵᲇᛶ);
        }
        if (i == -1) {
            if (i2 == 1) {
                return new ᛴᛶᛵ(1, 2);
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i == 0) {
            return i2 == 1 ? new ᲁᲁᛴ(0) : new ᛴᛶᛵ(1, i2);
        }
        if (i != Integer.MAX_VALUE) {
            return i2 == 1 ? new ᲁᲁᛴ(i) : new ᛴᛶᛵ(i, i2);
        }
        return new ᲁᲁᛴ(Integer.MAX_VALUE);
    }

    public static void ᛶᲈᛸ(String str) {
        ᲇᛴᲀᛲ r0 = new ᲇᛴᲀᛲ((byte) 1);
        r0.ᲇᛲᛲᛳ = str;
        r0.ᲈᛵᲇᛶ = 1;
        ᲀᲈᛳᲁ(r0);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:153:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:156:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:158:0x02db  */
    /* JADX WARN: Code duplicated, block: B:161:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:164:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:166:0x0314  */
    /* JADX WARN: Code duplicated, block: B:169:0x031e  */
    /* JADX WARN: Code duplicated, block: B:172:0x032d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0333  */
    /* JADX WARN: Code duplicated, block: B:177:0x033d  */
    /* JADX WARN: Code duplicated, block: B:180:0x034c A[EDGE_INSN: B:180:0x034c->B:181:0x034d BREAK  A[LOOP:10: B:175:0x0337->B:294:?]] */
    /* JADX WARN: Code duplicated, block: B:254:0x0417  */
    /* JADX WARN: Code duplicated, block: B:283:0x02d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x02d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:? A[LOOP:7: B:151:0x02bf->B:285:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x02f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x02f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:? A[LOOP:8: B:159:0x02df->B:288:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x032d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x032a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:? A[LOOP:9: B:167:0x0318->B:291:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x034c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x0349 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:? A[LOOP:10: B:175:0x0337->B:294:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ba A[EDGE_INSN: B:45:0x00ba->B:46:0x00bc BREAK  A[LOOP:0: B:22:0x003a->B:26:0x0047]] */
    public static ᲈᲈᛸᛲ ᛷᲈᛸᲀ(byte[] bArr) {
        byte b;
        ᲈᲈᛸᛲ r7;
        byte b2;
        byte b3;
        Set set;
        Set set2;
        Set setSingleton;
        Set setSingleton2;
        Iterator it;
        Iterator it2;
        Iterator it3;
        Iterator it4;
        byte b4;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743712786747392L);
        if (bArr.length < 4) {
            return ᲈᲈᛸᛲ.ᛶᛱᛳᛸ;
        }
        ᲈᲈᛸᛲ r1 = (bArr.length >= 3 && bArr[0] == -1 && bArr[1] == -40 && bArr[2] == -1) ? ᲈᲈᛸᛲ.ᲁᛵᲀᛵ : null;
        if (r1 == null) {
            if (bArr.length >= 8 && bArr.length >= 8) {
                int i = 0;
                while (true) {
                    if (i >= 8) {
                        if (bArr.length <= 40) {
                            r1 = ᲈᲈᛸᛲ.ᛵᛷᛶ;
                            break;
                        }
                        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743777211256832L);
                        if (bArr.length < 12) {
                            r1 = ᲈᲈᛸᛲ.ᛵᛷᛶ;
                            break;
                        }
                        byte[] bytes = str.getBytes(ᛱᛶᛵᛷ.ᛸᛲᛵᲁ);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744150873411584L);
                        int iMin = Math.min(bArr.length, 1048576);
                        int i2 = 8;
                        while (true) {
                            if (i2 + 8 <= iMin) {
                                int i3 = ((bArr[i2] & 255) << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255);
                                if (bArr[i2 + 4] == bytes[0] && bArr[i2 + 5] == bytes[1] && bArr[i2 + 6] == bytes[2] && bArr[i2 + 7] == bytes[3]) {
                                    r1 = ᲈᲈᛸᛲ.ᛸᛳᛶᲁ;
                                    break;
                                }
                                i2 += i3 + 12;
                                if (i3 < 0) {
                                }
                            }
                            r1 = ᲈᲈᛸᛲ.ᛵᛷᛶ;
                            break;
                        }
                    }
                    if (bArr[i] != ᛲᛲᛸᲈ[i]) {
                        r1 = null;
                        break;
                    }
                    i++;
                }
            } else {
                r1 = null;
                break;
            }
            if (r1 == null) {
                r1 = (bArr.length >= 6 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70 && bArr[3] == 56 && ((b4 = bArr[4]) == 55 || b4 == 57) && bArr[5] == 97) ? ᲈᲈᛸᛲ.ᲇᲈᛱᛵ : null;
                if (r1 == null) {
                    if (bArr.length < 12) {
                        r1 = null;
                        b = 13;
                    } else {
                        b = 13;
                        if (bArr[0] == 82 && bArr[1] == 73 && bArr[2] == 70 && bArr[3] == 70 && bArr[8] == 87 && bArr[9] == 69 && bArr[10] == 66 && bArr[11] == 80) {
                            r1 = (bArr.length >= 21 && bArr[12] == 86 && bArr[13] == 80 && bArr[14] == 56 && bArr[15] == 88 && (bArr[20] & 2) != 0) ? ᲈᲈᛸᛲ.ᛲᛴᲁᛷ : ᲈᲈᛸᛲ.ᲁᛱᲇᛳ;
                        } else {
                            r1 = null;
                        }
                    }
                    if (r1 == null) {
                        if (bArr.length < 12 || bArr[4] != 102 || bArr[5] != 116 || bArr[6] != 121 || bArr[7] != 112) {
                            r1 = null;
                            break;
                        }
                        int i4 = ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                        long j = -744146578444288L;
                        String str2 = 12 > bArr.length ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744146578444288L) : new String(bArr, 8, 4, ᛱᛶᛵᛷ.ᛸᛲᛵᲁ);
                        LinkedHashSet linkedHashSet = new LinkedHashSet(ᛲᲈᛴᛵ.ᛷᲈᛸᲀ(1));
                        linkedHashSet.add(new String[]{str2}[0]);
                        int iMin2 = Math.min(i4, bArr.length);
                        int i5 = 16;
                        while (true) {
                            int i6 = i5 + 4;
                            if (i6 > iMin2) {
                                break;
                            }
                            long j2 = j;
                            String str3 = i6 > bArr.length ? ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2) : new String(bArr, i5, 4, ᛱᛶᛵᛷ.ᛸᛲᛵᲁ);
                            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str3)) {
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= str3.length()) {
                                        linkedHashSet.add(str3);
                                        break;
                                    }
                                    if (!Character.isLetterOrDigit(str3.charAt(i7))) {
                                        break;
                                    }
                                    i7++;
                                }
                            }
                            i5 = i6;
                            j = j2;
                        }
                        Set set3 = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743798686093312L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743820160929792L));
                        Set setSingleton3 = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743841635766272L));
                        if (!linkedHashSet.isEmpty()) {
                            Iterator it5 = linkedHashSet.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    set = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743863110602752L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743884585439232L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743906060275712L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743927535112192L));
                                    set2 = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743949009948672L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743970484785152L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743991959621632L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744013434458112L));
                                    if (linkedHashSet.isEmpty()) {
                                        it4 = linkedHashSet.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (linkedHashSet.isEmpty()) {
                                                    it3 = linkedHashSet.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            setSingleton = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744034909294592L));
                                                            setSingleton2 = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744056384131072L));
                                                            if (linkedHashSet.isEmpty()) {
                                                                it2 = linkedHashSet.iterator();
                                                                while (true) {
                                                                    if (it2.hasNext()) {
                                                                        if (linkedHashSet.isEmpty()) {
                                                                            it = linkedHashSet.iterator();
                                                                            while (true) {
                                                                                if (it.hasNext()) {
                                                                                    r1 = null;
                                                                                    break;
                                                                                }
                                                                                if (setSingleton.contains((String) it.next())) {
                                                                                    r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                                                    break;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            r1 = null;
                                                                            break;
                                                                        }
                                                                    } else if (setSingleton2.contains((String) it2.next())) {
                                                                        r1 = ᲈᲈᛸᛲ.ᛷᲈᛸᲀ;
                                                                    }
                                                                }
                                                            } else {
                                                                if (linkedHashSet.isEmpty()) {
                                                                    r1 = null;
                                                                    break;
                                                                }
                                                                it = linkedHashSet.iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        r1 = null;
                                                                        break;
                                                                    }
                                                                    if (setSingleton.contains((String) it.next())) {
                                                                        r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        } else if (set2.contains((String) it3.next())) {
                                                            r1 = ᲈᲈᛸᛲ.ᛸᛳᛱᛷ;
                                                        }
                                                    }
                                                } else {
                                                    setSingleton = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744034909294592L));
                                                    setSingleton2 = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744056384131072L));
                                                    if (linkedHashSet.isEmpty()) {
                                                        if (linkedHashSet.isEmpty()) {
                                                            r1 = null;
                                                            break;
                                                        }
                                                        it = linkedHashSet.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                r1 = null;
                                                                break;
                                                            }
                                                            if (setSingleton.contains((String) it.next())) {
                                                                r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        it2 = linkedHashSet.iterator();
                                                        while (true) {
                                                            if (it2.hasNext()) {
                                                                if (linkedHashSet.isEmpty()) {
                                                                    r1 = null;
                                                                    break;
                                                                }
                                                                it = linkedHashSet.iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        r1 = null;
                                                                        break;
                                                                    }
                                                                    if (setSingleton.contains((String) it.next())) {
                                                                        r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                                        break;
                                                                    }
                                                                }
                                                            } else if (setSingleton2.contains((String) it2.next())) {
                                                                r1 = ᲈᲈᛸᛲ.ᛷᲈᛸᲀ;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (set.contains((String) it4.next())) {
                                                r1 = ᲈᲈᛸᛲ.ᲁᲈᲁᛶ;
                                            }
                                        }
                                    } else if (linkedHashSet.isEmpty()) {
                                        setSingleton = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744034909294592L));
                                        setSingleton2 = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744056384131072L));
                                        if (linkedHashSet.isEmpty()) {
                                            if (linkedHashSet.isEmpty()) {
                                                r1 = null;
                                                break;
                                            }
                                            it = linkedHashSet.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    r1 = null;
                                                    break;
                                                }
                                                if (setSingleton.contains((String) it.next())) {
                                                    r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                    break;
                                                }
                                            }
                                        } else {
                                            it2 = linkedHashSet.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (linkedHashSet.isEmpty()) {
                                                        r1 = null;
                                                        break;
                                                    }
                                                    it = linkedHashSet.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            r1 = null;
                                                            break;
                                                        }
                                                        if (setSingleton.contains((String) it.next())) {
                                                            r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                            break;
                                                        }
                                                    }
                                                } else if (setSingleton2.contains((String) it2.next())) {
                                                    r1 = ᲈᲈᛸᛲ.ᛷᲈᛸᲀ;
                                                }
                                            }
                                        }
                                    } else {
                                        it3 = linkedHashSet.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                setSingleton = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744034909294592L));
                                                setSingleton2 = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744056384131072L));
                                                if (linkedHashSet.isEmpty()) {
                                                    if (linkedHashSet.isEmpty()) {
                                                        r1 = null;
                                                        break;
                                                    }
                                                    it = linkedHashSet.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            r1 = null;
                                                            break;
                                                        }
                                                        if (setSingleton.contains((String) it.next())) {
                                                            r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    it2 = linkedHashSet.iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            if (linkedHashSet.isEmpty()) {
                                                                r1 = null;
                                                                break;
                                                            }
                                                            it = linkedHashSet.iterator();
                                                            while (true) {
                                                                if (it.hasNext()) {
                                                                    r1 = null;
                                                                    break;
                                                                }
                                                                if (setSingleton.contains((String) it.next())) {
                                                                    r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                                    break;
                                                                }
                                                            }
                                                        } else if (setSingleton2.contains((String) it2.next())) {
                                                            r1 = ᲈᲈᛸᛲ.ᛷᲈᛸᲀ;
                                                        }
                                                    }
                                                }
                                            } else if (set2.contains((String) it3.next())) {
                                                r1 = ᲈᲈᛸᛲ.ᛸᛳᛱᛷ;
                                            }
                                        }
                                    }
                                } else if (set3.contains((String) it5.next())) {
                                    if (!linkedHashSet.isEmpty()) {
                                        Iterator it6 = linkedHashSet.iterator();
                                        while (true) {
                                            if (!it6.hasNext()) {
                                                r1 = ᲈᲈᛸᛲ.ᲁᲈᛳᛸ;
                                                break;
                                            }
                                            if (setSingleton3.contains((String) it6.next())) {
                                                r1 = ᲈᲈᛸᛲ.ᛶᛲᲁᲀ;
                                                break;
                                            }
                                        }
                                    } else {
                                        r1 = ᲈᲈᛸᛲ.ᲁᲈᛳᛸ;
                                        break;
                                    }
                                }
                            }
                        } else {
                            set = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743863110602752L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743884585439232L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743906060275712L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743927535112192L));
                            set2 = ᛱᛲᛷᲀ.ᲁᛵᛵᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743949009948672L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743970484785152L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-743991959621632L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744013434458112L));
                            if (linkedHashSet.isEmpty()) {
                                if (linkedHashSet.isEmpty()) {
                                    setSingleton = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744034909294592L));
                                    setSingleton2 = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744056384131072L));
                                    if (linkedHashSet.isEmpty()) {
                                        if (linkedHashSet.isEmpty()) {
                                            r1 = null;
                                            break;
                                        }
                                        it = linkedHashSet.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                r1 = null;
                                                break;
                                            }
                                            if (setSingleton.contains((String) it.next())) {
                                                r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                break;
                                            }
                                        }
                                    } else {
                                        it2 = linkedHashSet.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (linkedHashSet.isEmpty()) {
                                                    r1 = null;
                                                    break;
                                                }
                                                it = linkedHashSet.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        r1 = null;
                                                        break;
                                                    }
                                                    if (setSingleton.contains((String) it.next())) {
                                                        r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                        break;
                                                    }
                                                }
                                            } else if (setSingleton2.contains((String) it2.next())) {
                                                r1 = ᲈᲈᛸᛲ.ᛷᲈᛸᲀ;
                                            }
                                        }
                                    }
                                } else {
                                    it3 = linkedHashSet.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            setSingleton = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744034909294592L));
                                            setSingleton2 = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744056384131072L));
                                            if (linkedHashSet.isEmpty()) {
                                                if (linkedHashSet.isEmpty()) {
                                                    r1 = null;
                                                    break;
                                                }
                                                it = linkedHashSet.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        r1 = null;
                                                        break;
                                                    }
                                                    if (setSingleton.contains((String) it.next())) {
                                                        r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                it2 = linkedHashSet.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        if (linkedHashSet.isEmpty()) {
                                                            r1 = null;
                                                            break;
                                                        }
                                                        it = linkedHashSet.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                r1 = null;
                                                                break;
                                                            }
                                                            if (setSingleton.contains((String) it.next())) {
                                                                r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                                break;
                                                            }
                                                        }
                                                    } else if (setSingleton2.contains((String) it2.next())) {
                                                        r1 = ᲈᲈᛸᛲ.ᛷᲈᛸᲀ;
                                                    }
                                                }
                                            }
                                        } else if (set2.contains((String) it3.next())) {
                                            r1 = ᲈᲈᛸᛲ.ᛸᛳᛱᛷ;
                                        }
                                    }
                                }
                            } else {
                                it4 = linkedHashSet.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        if (linkedHashSet.isEmpty()) {
                                            setSingleton = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744034909294592L));
                                            setSingleton2 = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744056384131072L));
                                            if (linkedHashSet.isEmpty()) {
                                                if (linkedHashSet.isEmpty()) {
                                                    r1 = null;
                                                    break;
                                                }
                                                it = linkedHashSet.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        r1 = null;
                                                        break;
                                                    }
                                                    if (setSingleton.contains((String) it.next())) {
                                                        r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                it2 = linkedHashSet.iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        if (linkedHashSet.isEmpty()) {
                                                            r1 = null;
                                                            break;
                                                        }
                                                        it = linkedHashSet.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                r1 = null;
                                                                break;
                                                            }
                                                            if (setSingleton.contains((String) it.next())) {
                                                                r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                                break;
                                                            }
                                                        }
                                                    } else if (setSingleton2.contains((String) it2.next())) {
                                                        r1 = ᲈᲈᛸᛲ.ᛷᲈᛸᲀ;
                                                    }
                                                }
                                            }
                                        } else {
                                            it3 = linkedHashSet.iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    setSingleton = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744034909294592L));
                                                    setSingleton2 = Collections.singleton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744056384131072L));
                                                    if (linkedHashSet.isEmpty()) {
                                                        if (linkedHashSet.isEmpty()) {
                                                            r1 = null;
                                                            break;
                                                        }
                                                        it = linkedHashSet.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                r1 = null;
                                                                break;
                                                            }
                                                            if (setSingleton.contains((String) it.next())) {
                                                                r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        it2 = linkedHashSet.iterator();
                                                        while (true) {
                                                            if (it2.hasNext()) {
                                                                if (linkedHashSet.isEmpty()) {
                                                                    r1 = null;
                                                                    break;
                                                                }
                                                                it = linkedHashSet.iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        r1 = null;
                                                                        break;
                                                                    }
                                                                    if (setSingleton.contains((String) it.next())) {
                                                                        r1 = ᲈᲈᛸᛲ.ᲀᛵᛵᲁ;
                                                                        break;
                                                                    }
                                                                }
                                                            } else if (setSingleton2.contains((String) it2.next())) {
                                                                r1 = ᲈᲈᛸᛲ.ᛷᲈᛸᲀ;
                                                            }
                                                        }
                                                    }
                                                } else if (set2.contains((String) it3.next())) {
                                                    r1 = ᲈᲈᛸᛲ.ᛸᛳᛱᛷ;
                                                }
                                            }
                                        }
                                    } else if (set.contains((String) it4.next())) {
                                        r1 = ᲈᲈᛸᛲ.ᲁᲈᲁᛶ;
                                    }
                                }
                            }
                        }
                        if (r1 == null) {
                            r1 = (bArr.length >= 2 && bArr[0] == 66 && bArr[1] == 77) ? ᲈᲈᛸᛲ.ᲈᛶᛱᛳ : null;
                            if (r1 == null) {
                                r1 = (bArr.length < 4 || !(((b3 = bArr[0]) == 73 && bArr[1] == 73 && bArr[2] == 42 && bArr[3] == 0) || (b3 == 77 && bArr[1] == 77 && bArr[2] == 0 && bArr[3] == 42))) ? null : ᲈᲈᛸᛲ.ᛵᲇᛴᲇ;
                                if (r1 == null) {
                                    r1 = (bArr.length >= 4 && bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 1 && bArr[3] == 0) ? ᲈᲈᛸᛲ.ᛸᛴᲈᛳ : null;
                                    if (r1 == null) {
                                        if (bArr.length < 5) {
                                            r7 = null;
                                        } else {
                                            int i8 = (bArr.length >= 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) ? 3 : 0;
                                            while (i8 < bArr.length) {
                                                byte b5 = bArr[i8];
                                                if (b5 != 32 && b5 != 9 && b5 != 10) {
                                                    b2 = b;
                                                    if (b5 != b2) {
                                                        break;
                                                    }
                                                } else {
                                                    b2 = b;
                                                }
                                                i8++;
                                                b = b2;
                                            }
                                            int length = bArr.length - i8;
                                            if (length >= 4) {
                                                String str4 = new String(bArr, i8, Math.min(length, 256), ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
                                                if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str4, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744077858967552L), false) || ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str4, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744103628771328L), false) || ᛷᛶᲈᛳ.ᛴᛸᲁᛷ(str4, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-744125103607808L), true)) {
                                                    r7 = ᲈᲈᛸᛲ.ᲈᛴᛱᲇ;
                                                } else {
                                                    r7 = null;
                                                }
                                            } else {
                                                r7 = null;
                                            }
                                        }
                                        return r7 == null ? ᲈᲈᛸᛲ.ᛶᛱᛳᛸ : r7;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return r1;
    }

    public static final void ᛸᛲᛵᲁ(ᛱᲁᛴᲁ r0, ᲇᛱᛳᛶ r1, ᲀᲇᛷᛶ r2) {
        AutoCloseable autoCloseable;
        ᛲᛳ r3 = r0.ᛶᛴᛵᲁ;
        synchronized (r3.ᛶᛴᛵᲁ) {
            autoCloseable = (AutoCloseable) r3.ᲈᛵᲇᛶ.get("androidx.lifecycle.savedstate.vm.tag");
        }
    }

    public static final void ᛸᛳᛱᛷ(int i, int i2) {
        if (i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
    }

    public static final ᛵᛸᛶᲁ ᛸᛳᛶᲁ(ᲁᲇᛷᛱ r1) {
        ᛵᛸᛶᲁ r2 = (ᛵᛸᛶᲁ) r1.ᛳᲈᲁᛲ(ᛶᲀᲇᛶ.ᛲᲀᛳᛶ);
        if (r2 != null) {
            return r2;
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    public static final String ᛸᛴᲈᛳ(Collection collection) {
        return ᲀᛳᲈ.ᲇᛵᲀᛷ(ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(collection, ",", null, null, null, 62)).concat(ᲀᛳᲈ.ᲇᛵᲀᛷ(" }"));
    }

    public static final boolean ᲀᛵᛵᲁ(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                int i4 = i3 + 1;
                if (i3 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i2++;
                    } else if (cCharAt != ')' || (i2 = i2 - 1) != 0 || i3 == str.length() - 1) {
                    }
                    i++;
                    i3 = i4;
                }
            }
            if (i2 == 0) {
                return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str.substring(1, str.length() - 1)).toString(), str2);
            }
        }
        return false;
    }

    public static void ᲀᲈᛳᲁ(ᲇᛴᲀᛲ r10) {
        CharSequence charSequence;
        boolean zBooleanValue;
        if (ᛶᛴᛵᲁ == null || ᲈᛵᲇᛶ == null || ᲇᛲᛲᛳ == null || (charSequence = (CharSequence) r10.ᲇᛲᛲᛳ) == null || charSequence.length() == 0) {
            return;
        }
        if (((ᲀᛲᛴ) r10.ᲇᛸᛵᛶ) == null) {
            r10.ᲇᛸᛵᛶ = ᲈᛵᲇᛶ;
        }
        byte b = 0;
        if (((ᛱᲇᛵ) r10.ᛴᛱᛲᛵ) == null) {
            ᛱᲇᛵ r0 = ᛸᛲᛵᲁ;
            if (r0 == null) {
                r0 = new ᛱᲇᛵ(b);
                ᛸᛲᛵᲁ = r0;
            }
            r10.ᛴᛱᛲᛵ = r0;
        }
        if (((ᛴᛳᛳᛵ) r10.ᛸᛲᛵᲁ) == null) {
            r10.ᛸᛲᛵᲁ = ᲇᛲᛲᛳ;
        }
        CharSequence charSequence2 = (CharSequence) r10.ᲇᛲᛲᛳ;
        if (charSequence2 != null && charSequence2.length() > 0) {
            Application application = ᛶᛴᛵᲁ;
            if (application == null) {
                zBooleanValue = false;
            } else {
                Boolean boolValueOf = ᲇᛸᛵᛶ;
                if (boolValueOf == null) {
                    boolValueOf = Boolean.valueOf((application.getApplicationInfo().flags & 2) != 0);
                    ᲇᛸᛵᛶ = boolValueOf;
                }
                zBooleanValue = boolValueOf.booleanValue();
            }
            if (zBooleanValue) {
                for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
                    int lineNumber = stackTraceElement.getLineNumber();
                    if (lineNumber > 0) {
                        try {
                            Class<?> cls = Class.forName(stackTraceElement.getClassName());
                            if (!ᛱᲇᛵ.class.isAssignableFrom(cls) && !ᛱᛶᲀᲁ.class.equals(cls) && !cls.isInterface() && !Modifier.isAbstract(cls.getModifiers())) {
                                Log.i("Toaster", "(" + stackTraceElement.getFileName() + ":" + lineNumber + ") " + ((Object) charSequence2));
                                break;
                            }
                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
        if (r10.ᲈᛵᲇᛶ == -1) {
            ᲀᛲᛴ r1 = (ᲀᛲᛴ) r10.ᲇᛸᛵᛶ;
            CharSequence charSequence3 = (CharSequence) r10.ᲇᛲᛲᛳ;
            r1.getClass();
            r10.ᲈᛵᲇᛶ = charSequence3.length() <= 20 ? 0 : 1;
        }
        ᲀᛲᛴ r2 = (ᲀᛲᛴ) r10.ᲇᛸᛵᛶ;
        r2.getClass();
        ᲀᛲᛴ.ᲇᛲᛲᛳ.postDelayed(new ᲈᛵᛶᛶ(r2, r10, b), 100L);
    }

    public static long ᲁᛱᲇᛳ(int i, int i2, int i3, int i4) {
        int i5 = 262142;
        int iMin = Math.min(i3, 262142);
        int iMin2 = i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i4, 262142);
        int i6 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i6 >= 8191) {
            if (i6 < 32767) {
                i5 = 65534;
            } else if (i6 < 65535) {
                i5 = 32766;
            } else {
                if (i6 >= 262143) {
                    ᛴᛸᛶᛶ.ᲀᛵᛵᲁ(i6);
                    throw new ᲀᛸᛳᲀ();
                }
                i5 = 8190;
            }
        }
        return ᛴᛸᛶᛶ.ᛶᛴᛵᲁ(Math.min(i5, i), i2 != Integer.MAX_VALUE ? Math.min(i5, i2) : Integer.MAX_VALUE, iMin, iMin2);
    }

    public static final void ᲁᛵᛵᛶ(EditText editText, View view, View view2, TextView textView, TextView textView2, List list) {
        byte b;
        Iterator it;
        ᛷᛸᛲᲁ r10;
        Iterator it2;
        String lowerCase;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-96796222689280L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-96847762296832L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-96899301904384L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-96942251577344L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-96985201250304L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97053920727040L);
        ᛷᛸᛵᛴ.ᛶᛴᛵᲁ.getClass();
        List list2 = ᛷᛶᲈᛳ.ᛵᛵᛴ((String) ᛷᛸᛵᛴ.ᛲᲁᲈᛵ.ᛶᛴᛵᲁ(ᛷᛸᛵᛴ.ᲈᛵᲇᛶ[226]), new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97083985498112L)}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ((String) obj)) {
                arrayList.add(obj);
            }
        }
        Set set = ᲈᛴᛱᛵ.ᛲᛵᛱᛲ(arrayList);
        float f = editText.getResources().getDisplayMetrics().density;
        int i = ᛶᛵᲈ.ᲇᛵᲀᛷ(56.0f * f);
        int i2 = ᛶᛵᲈ.ᲇᛵᲀᛷ(10.0f * f);
        ArrayList<ᛷᛸᛲᲁ> arrayList2 = new ArrayList();
        Iterator it3 = list.iterator();
        while (true) {
            b = 1;
            if (!it3.hasNext()) {
                break;
            }
            ᛶᲁᛷᲇ r5 = (ᛶᲁᛷᲇ) it3.next();
            ViewParent parent = r5.ᲈᛵᲇᛶ.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup == null) {
                it = it3;
                r10 = null;
            } else {
                ᲁᛴᛲᲇ r9 = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(viewGroup.indexOfChild(r5.ᲈᛵᲇᛶ) + 1, viewGroup.getChildCount());
                ArrayList<ᲀᲇᛸᛳ> arrayList3 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(r9, 10));
                Iterator it4 = r9.iterator();
                while (true) {
                    ᲈᲈᛵᛱ r15 = (ᲈᲈᛵᛱ) it4;
                    if (!r15.ᲁᲈᲁᛶ) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(r15.nextInt());
                    if (childAt instanceof ViewGroup) {
                        StringBuilder sb = new StringBuilder();
                        ViewGroup viewGroup2 = (ViewGroup) childAt;
                        int childCount = viewGroup2.getChildCount();
                        int i3 = 0;
                        View view3 = null;
                        while (true) {
                            if (i3 >= childCount) {
                                it2 = it3;
                                break;
                            }
                            View childAt2 = viewGroup2.getChildAt(i3);
                            int i4 = childCount;
                            if (view3 == null && (childAt2 instanceof ViewGroup)) {
                                view3 = childAt2;
                            }
                            ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                            it2 = it3;
                            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
                            if (layoutParams2 != null) {
                                int[] rules = layoutParams2.getRules();
                                if (rules[20] != 0 || rules[9] != 0) {
                                    ᛱᛸᛷᛸ(childAt2, sb);
                                    break;
                                }
                            }
                            i3++;
                            childCount = i4;
                            it3 = it2;
                        }
                        View view4 = view3;
                        if (sb.length() == 0 && view4 != null) {
                            ᛱᛸᛷᛸ(view4, sb);
                        }
                        String string = sb.toString();
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97165589876736L);
                        String string2 = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(string).toString();
                        Locale locale = Locale.ROOT;
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97225719418880L);
                        lowerCase = string2.toLowerCase(locale);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97247194255360L);
                    } else {
                        lowerCase = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-97161294909440L);
                        it2 = it3;
                    }
                    arrayList3.add(new ᲀᲇᛸᛳ(childAt, childAt.getVisibility(), !(childAt instanceof ViewGroup), lowerCase));
                    b = b;
                    it3 = it2;
                }
                it = it3;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (!((ᲀᲇᛸᛳ) obj2).ᲇᛲᛲᛳ) {
                        arrayList4.add(obj2);
                    }
                }
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    View view5 = ((ᲀᲇᛸᛳ) it5.next()).ᛶᛴᛵᲁ;
                    ViewGroup.LayoutParams layoutParams3 = view5.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.height = -2;
                        view5.setLayoutParams(layoutParams3);
                        view5.setMinimumHeight(i);
                        view5.setPadding(view5.getPaddingLeft(), Math.max(view5.getPaddingTop(), i2), view5.getPaddingRight(), Math.max(view5.getPaddingBottom(), i2));
                    }
                }
                ArrayList arrayList5 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(arrayList3, 10));
                for (ᲀᲇᛸᛳ r6 : arrayList3) {
                    arrayList5.add(new ᲇᲀᛶᛲ(r6.ᛶᛴᛵᲁ, Integer.valueOf(r6.ᲈᛵᲇᛶ)));
                }
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-313000581402624L);
                r5.ᛸᛲᛵᲁ = arrayList5;
                r10 = new ᛷᛸᛲᲁ(r5, viewGroup, arrayList3);
            }
            if (r10 != null) {
                arrayList2.add(r10);
            }
            it3 = it;
        }
        byte b2 = 20;
        ᲇᲇᛱᛱ r8 = new ᲇᲇᛱᛱ();
        for (ᛷᛸᛲᲁ r2 : arrayList2) {
            ᲇᲀᛴᛸ(set, r2);
            r2.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ.setOnClickListener(new ᲈᛶᛱᛳ(r8, set, r2, b2));
        }
        view.setOnClickListener(new ᛳᲇᛷᲈ(editText, (byte) 6));
        editText.setOnEditorActionListener(new ᛶᛶᲀᲁ(editText, b));
        editText.addTextChangedListener(new ᲈᲀᛶᲀ(view, r8, view2, textView2, arrayList2, textView, set));
    }

    public static final ᲁᲀᲇᛴ ᲁᛵᲀᛵ(ᛷᛵᲇᲁ r3) {
        return (ᲁᲀᲇᛴ) new ᛶᛴᛲᲀ(r3.ᛸᛲᛵᲁ(), new ᛸᛲᛲᛸ(), r3 instanceof ᲀᛶᲇᲁ ? ((ᲀᛶᲇᲁ) r3).ᲇᛲᛲᛳ() : ᛶᛴᛶᛱ.ᲈᛵᲇᛶ).ᲇᲈᛱᛵ(ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(ᲁᲀᲇᛴ.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00eb  */
    public static ᛷᲈᛲ ᲁᲈᛳᛸ(Bitmap bitmap) {
        Object obj;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-655004532215808L);
        try {
            Bitmap bitmap2 = ᛶᛲᲁᲀ(bitmap);
            if (bitmap2 != null) {
                try {
                    ᛷᲈᛲ r0 = ᛶᛸᛵᛶ.ᲁᲈᛳᛸ(bitmap2.getWidth(), bitmap2.getHeight(), new ᲀᛷᛳᛲ(2, bitmap2, Bitmap.class, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-679782198546432L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-679820853252096L), 0, (byte) 3));
                    if (r0 == null) {
                        if (bitmap2 != bitmap) {
                            bitmap2.recycle();
                        }
                        obj = null;
                    } else {
                        int i = r0.ᛸᛲᛵᲁ;
                        int i2 = r0.ᲇᛲᛲᛳ;
                        int i3 = r0.ᲈᛵᲇᛶ;
                        int i4 = r0.ᛶᛴᛵᲁ;
                        float width = bitmap.getWidth() / bitmap2.getWidth();
                        float height = bitmap.getHeight() / bitmap2.getHeight();
                        int iCeil = (int) Math.ceil(width);
                        if (iCeil < 1) {
                            iCeil = 1;
                        }
                        int iCeil2 = (int) Math.ceil(height);
                        if (iCeil2 < 1) {
                            iCeil2 = 1;
                        }
                        int i5 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(((int) Math.floor(i4 * width)) + (i4 > 0 ? iCeil : 0), 0, bitmap.getWidth() - 1);
                        int i6 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(((int) Math.floor(i3 * height)) + (i3 > 0 ? iCeil2 : 0), 0, bitmap.getHeight() - 1);
                        int iCeil3 = (int) Math.ceil(i2 * width);
                        if (i2 >= bitmap2.getWidth()) {
                            iCeil = 0;
                        }
                        int i7 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(iCeil3 - iCeil, 1, bitmap.getWidth());
                        int iCeil4 = (int) Math.ceil(i * height);
                        if (i >= bitmap2.getHeight()) {
                            iCeil2 = 0;
                        }
                        ᛷᲈᛲ r12 = new ᛷᲈᛲ(i5, i6, i7, ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(iCeil4 - iCeil2, 1, bitmap.getHeight()));
                        if (r12.ᲇᛲᛲᛳ() > 0) {
                            int i8 = r12.ᲈᛵᲇᛶ();
                            obj = r12;
                            if (i8 <= 0) {
                                obj = null;
                            }
                        } else {
                            obj = null;
                        }
                        if (bitmap2 != bitmap) {
                            bitmap2.recycle();
                        }
                    }
                } catch (Throwable th) {
                    if (bitmap2 != bitmap) {
                        bitmap2.recycle();
                    }
                    throw th;
                }
            } else {
                obj = null;
            }
        } catch (Throwable th2) {
            obj = new ᛴᲇᛴᛶ(th2);
        }
        return (ᛷᲈᛲ) (obj instanceof ᛴᲇᛴᛶ ? null : obj);
    }

    public static final boolean ᲁᲈᲁᛶ(ᲈᛱᛴᲀ r1) {
        return r1.ᲁᲈᲁᛶ && !r1.ᛸᛲᛵᲁ;
    }

    public static float ᲇᛲᛲᛳ(float[] fArr) {
        if (fArr.length < 6) {
            return 0.0f;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = (((((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
        return f7 < 0.0f ? -f7 : f7;
    }

    public static void ᲇᛵᲀᛷ(String str) {
        ᲇᛴᲀᛲ r0 = new ᲇᛴᲀᛲ((byte) 1);
        r0.ᲇᛲᛲᛳ = str;
        ᲀᲈᛳᲁ(r0);
    }

    public static void ᲇᛸᛵᛶ(ᛵᛸᛳᛸ r12, ᛷᲀᛲ r13) {
        byte b = r13.ᛶᛴᛵᲁ;
        if (b == 12) {
            b = 10;
        }
        switch (b) {
            case 1:
                r12.ᲁᛵᲀᛵ(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
                break;
            case 2:
                r12.ᲁᛵᲀᛵ(184, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;", false);
                break;
            case 3:
                r12.ᲁᛵᲀᛵ(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;", false);
                break;
            case 4:
                r12.ᲁᛵᲀᛵ(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;", false);
                break;
            case 5:
                r12.ᲁᛵᲀᛵ(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
                break;
            case 6:
                r12.ᲁᛵᲀᛵ(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;", false);
                break;
            case 7:
                r12.ᲁᛵᲀᛵ(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;", false);
                break;
            case 8:
                r12.ᲁᛵᲀᛵ(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;", false);
                break;
        }
    }

    public static final void ᲇᲀᛴᛸ(Set set, ᛷᛸᛲᲁ r4) {
        boolean zContains = set.contains(r4.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ);
        r4.ᲈᛵᲇᛶ.setVisibility(0);
        for (ᲀᲇᛸᛳ r1 : r4.ᲇᛲᛲᛳ) {
            r1.ᛶᛴᛵᲁ.setVisibility(!zContains ? r1.ᲈᛵᲇᛶ : 8);
        }
        r4.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ.setRotation(!zContains ? 90.0f : 0.0f);
    }

    public static final String ᲇᲈᛱᛵ(Collection collection) {
        return !collection.isEmpty() ? ᲀᛳᲈ.ᲇᛵᲀᛷ(ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(collection, ",\n", "\n", "\n", null, 56)).concat("},") : " }";
    }

    public static final long ᲇᲈᛷᲈ(ᲈᛱᛴᲀ r4, boolean z) {
        long j = ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(r4.ᲇᛲᛲᛳ, r4.ᛲᛲᛸᲈ);
        if (z || !r4.ᲈᛵᲇᛶ()) {
            return j;
        }
        return 0L;
    }

    public static final String ᲈᛴᛱᲇ(Collection collection) {
        return ᲀᛳᲈ.ᲇᛵᲀᛷ(ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(collection, ",", null, null, null, 62)).concat(ᲀᛳᲈ.ᲇᛵᲀᛷ("},"));
    }

    public static final long ᲈᛵᲇᛶ(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static int ᲈᛶᛱᛳ(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 8) {
            return 3;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 32) {
            return 5;
        }
        if (i == 64) {
            return 6;
        }
        if (i == 128) {
            return 7;
        }
        if (i == 256) {
            return 8;
        }
        if (i == 512) {
            return 9;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }
}

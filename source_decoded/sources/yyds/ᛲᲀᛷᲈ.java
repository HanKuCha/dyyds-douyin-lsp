package yyds;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import org.simpleframework.xml.strategy.Name;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲀᛷᲈ {
    public static final SparseIntArray ᛸᛲᛵᲁ;
    public static final int[] ᲇᛲᛲᛳ = {0, 4, 8};
    public static final SparseIntArray ᲇᛸᛵᛶ;
    public final HashMap ᛶᛴᛵᲁ = new HashMap();
    public final HashMap ᲈᛵᲇᛶ = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ᛸᛲᛵᲁ = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        ᲇᛸᛵᛶ = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static void ᛲᛲᛸᲈ(ᛶᛵᲁᲀ r4, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    strSubstring.equalsIgnoreCase("H");
                }
                i = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        Float.parseFloat(strSubstring3);
                        Float.parseFloat(strSubstring4);
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        r4.ᛶᲈᛸ = str;
    }

    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    public static void ᛴᛱᛲᛵ(Object obj, TypedArray typedArray, int i, int i2) {
        int dimensionPixelSize;
        ᛶᛲᛶᲁ r7;
        ᛲᛶᛱᛸ r8;
        ᛶᛵᲁᲀ r9;
        int i3 = typedArray.peekValue(i).type;
        boolean z = true;
        int i4 = 0;
        if (i3 != 3) {
            if (i3 != 5) {
                dimensionPixelSize = typedArray.getInt(i, 0);
                if (dimensionPixelSize == -4) {
                    i4 = -2;
                } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                    z = false;
                }
                if (obj instanceof ᛶᛵᲁᲀ) {
                    r9 = (ᛶᛵᲁᲀ) obj;
                    if (i2 == 0) {
                        ((ViewGroup.MarginLayoutParams) r9).width = i4;
                        r9.ᛷᲀᛸᛶ = z;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) r9).height = i4;
                        r9.ᲇᛳᛸᛱ = z;
                        return;
                    }
                }
                if (obj instanceof ᛲᛶᛱᛸ) {
                    r8 = (ᛲᛶᛱᛸ) obj;
                    if (i2 == 0) {
                        r8.ᲈᛵᲇᛶ = i4;
                        r8.ᲈᛵᛷᛶ = z;
                        return;
                    } else {
                        r8.ᲇᛲᛲᛳ = i4;
                        r8.ᛶᛱᲇᛶ = z;
                        return;
                    }
                }
                if (obj instanceof ᛶᛲᛶᲁ) {
                    r7 = (ᛶᛲᛶᲁ) obj;
                    if (i2 == 0) {
                        r7.ᲈᛵᲇᛶ(23, i4);
                        r7.ᛸᛲᛵᲁ(80, z);
                        return;
                    } else {
                        r7.ᲈᛵᲇᛶ(21, i4);
                        r7.ᛸᛲᛵᲁ(81, z);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i, 0);
            z = false;
            i4 = dimensionPixelSize;
            if (obj instanceof ᛶᛵᲁᲀ) {
                r9 = (ᛶᛵᲁᲀ) obj;
                if (i2 == 0) {
                    ((ViewGroup.MarginLayoutParams) r9).width = i4;
                    r9.ᛷᲀᛸᛶ = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) r9).height = i4;
                    r9.ᲇᛳᛸᛱ = z;
                    return;
                }
            }
            if (obj instanceof ᛲᛶᛱᛸ) {
                r8 = (ᛲᛶᛱᛸ) obj;
                if (i2 == 0) {
                    r8.ᲈᛵᲇᛶ = i4;
                    r8.ᲈᛵᛷᛶ = z;
                    return;
                } else {
                    r8.ᲇᛲᛲᛳ = i4;
                    r8.ᛶᛱᲇᛶ = z;
                    return;
                }
            }
            if (obj instanceof ᛶᛲᛶᲁ) {
                r7 = (ᛶᛲᛶᲁ) obj;
                if (i2 == 0) {
                    r7.ᲈᛵᲇᛶ(23, i4);
                    r7.ᛸᛲᛵᲁ(80, z);
                    return;
                } else {
                    r7.ᲈᛵᲇᛶ(21, i4);
                    r7.ᛸᛲᛵᲁ(81, z);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i);
        if (string != null) {
            int iIndexOf = string.indexOf(61);
            int length = string.length();
            if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                return;
            }
            String strSubstring = string.substring(0, iIndexOf);
            String strSubstring2 = string.substring(iIndexOf + 1);
            if (strSubstring2.length() > 0) {
                String strTrim = strSubstring.trim();
                String strTrim2 = strSubstring2.trim();
                if ("ratio".equalsIgnoreCase(strTrim)) {
                    if (obj instanceof ᛶᛵᲁᲀ) {
                        ᛶᛵᲁᲀ r10 = (ᛶᛵᲁᲀ) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) r10).width = 0;
                        } else {
                            ((ViewGroup.MarginLayoutParams) r10).height = 0;
                        }
                        ᛲᛲᛸᲈ(r10, strTrim2);
                        return;
                    }
                    if (obj instanceof ᛲᛶᛱᛸ) {
                        ((ᛲᛶᛱᛸ) obj).ᲇᲈᛷᲈ = strTrim2;
                        return;
                    } else {
                        if (obj instanceof ᛶᛲᛶᲁ) {
                            ((ᛶᛲᛶᲁ) obj).ᲇᛲᛲᛳ(5, strTrim2);
                            return;
                        }
                        return;
                    }
                }
                try {
                    if ("weight".equalsIgnoreCase(strTrim)) {
                        float f = Float.parseFloat(strTrim2);
                        if (obj instanceof ᛶᛵᲁᲀ) {
                            ᛶᛵᲁᲀ r11 = (ᛶᛵᲁᲀ) obj;
                            if (i2 == 0) {
                                ((ViewGroup.MarginLayoutParams) r11).width = 0;
                                r11.ᛵᛸᛵᛴ = f;
                                return;
                            } else {
                                ((ViewGroup.MarginLayoutParams) r11).height = 0;
                                r11.ᲁᛱᲀᲈ = f;
                                return;
                            }
                        }
                        if (obj instanceof ᛲᛶᛱᛸ) {
                            ᛲᛶᛱᛸ r12 = (ᛲᛶᛱᛸ) obj;
                            if (i2 == 0) {
                                r12.ᲈᛵᲇᛶ = 0;
                                r12.ᲀᛱᛶ = f;
                                return;
                            } else {
                                r12.ᲇᛲᛲᛳ = 0;
                                r12.ᛶᛷᛷᛶ = f;
                                return;
                            }
                        }
                        if (obj instanceof ᛶᛲᛶᲁ) {
                            ᛶᛲᛶᲁ r13 = (ᛶᛲᛶᲁ) obj;
                            if (i2 == 0) {
                                r13.ᲈᛵᲇᛶ(23, 0);
                                r13.ᛶᛴᛵᲁ(39, f);
                                return;
                            } else {
                                r13.ᲈᛵᲇᛶ(21, 0);
                                r13.ᛶᛴᛵᲁ(40, f);
                                return;
                            }
                        }
                        return;
                    }
                    if ("parent".equalsIgnoreCase(strTrim)) {
                        float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                        if (obj instanceof ᛶᛵᲁᲀ) {
                            ᛶᛵᲁᲀ r14 = (ᛶᛵᲁᲀ) obj;
                            if (i2 == 0) {
                                ((ViewGroup.MarginLayoutParams) r14).width = 0;
                                r14.ᛶᛱᛸᛲ = fMax;
                                r14.ᛶᛲᲈᲈ = 2;
                                return;
                            } else {
                                ((ViewGroup.MarginLayoutParams) r14).height = 0;
                                r14.ᛸᛲᲁᲀ = fMax;
                                r14.ᲇᛱᲈᛵ = 2;
                                return;
                            }
                        }
                        if (obj instanceof ᛲᛶᛱᛸ) {
                            ᛲᛶᛱᛸ r15 = (ᛲᛶᛱᛸ) obj;
                            if (i2 == 0) {
                                r15.ᲈᛵᲇᛶ = 0;
                                r15.ᛸᛲᛱᲀ = fMax;
                                r15.ᲇᛳᛸᛱ = 2;
                                return;
                            } else {
                                r15.ᲇᛲᛲᛳ = 0;
                                r15.ᛸᲀᲇᛲ = fMax;
                                r15.ᛷᲇᛲᛷ = 2;
                                return;
                            }
                        }
                        if (obj instanceof ᛶᛲᛶᲁ) {
                            ᛶᛲᛶᲁ r16 = (ᛶᛲᛶᲁ) obj;
                            if (i2 == 0) {
                                r16.ᲈᛵᲇᛶ(23, 0);
                                r16.ᲈᛵᲇᛶ(54, 2);
                            } else {
                                r16.ᲈᛵᲇᛶ(21, 0);
                                r16.ᲈᛵᲇᛶ(55, 2);
                            }
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
    }

    public static ᲇᛱᛶᲁ ᲇᛲᛲᛳ(Context context, AttributeSet attributeSet, boolean z) {
        int i;
        int i2;
        ᲇᛱᛶᲁ r0 = new ᲇᛱᛶᲁ();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? ᛴᲇᲇᲀ.ᲇᛲᛲᛳ : ᛴᲇᲇᲀ.ᛶᛴᛵᲁ);
        String[] strArr = ᛸᛴᛷᛷ.ᲇᛸᛵᛶ;
        ᲀᛶᲁᛳ r3 = r0.ᲈᛵᲇᛶ;
        ᲈᛴᛸᛴ r4 = r0.ᲇᛸᛵᛶ;
        ᛶᲇᛳᛴ r5 = r0.ᲇᛲᛲᛳ;
        ᛲᛶᛱᛸ r6 = r0.ᛸᛲᛵᲁ;
        int[] iArr = ᲇᛲᛲᛳ;
        SparseIntArray sparseIntArray = ᛸᛲᛵᲁ;
        if (z) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            ᛶᛲᛶᲁ r2 = new ᛶᛲᛶᲁ();
            r2.ᛶᛴᛵᲁ = new int[10];
            r2.ᲈᛵᲇᛶ = new int[10];
            r2.ᲇᛲᛲᛳ = 0;
            r2.ᛸᛲᛵᲁ = new int[10];
            r2.ᲇᛸᛵᛶ = new float[10];
            r2.ᛴᛱᛲᛵ = 0;
            r2.ᛲᛲᛸᲈ = new int[5];
            r2.ᲁᲈᲁᛶ = new String[5];
            r2.ᛸᛳᛱᛷ = 0;
            r2.ᲀᛵᛵᲁ = new int[4];
            r2.ᛷᲈᛸᲀ = new boolean[4];
            r2.ᲁᲈᛳᛸ = 0;
            int i3 = 0;
            while (i3 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i4 = i3;
                switch (ᲇᛸᛵᛶ.get(index)) {
                    case 2:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᲁᛱᲀᲈ));
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        StringBuilder sb = new StringBuilder("Unknown attribute 0x");
                        i2 = indexCount;
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb.toString());
                        break;
                    case 5:
                        i2 = indexCount;
                        r2.ᲇᛲᛲᛳ(5, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 6:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, r6.ᲇᲀᛴᛸ));
                        break;
                    case 7:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, r6.ᛱᛸᛷᛸ));
                        break;
                    case 8:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛷᲀᛴᛱ));
                        break;
                    case 11:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛴᛸᲁᛷ));
                        break;
                    case 12:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛳᲁᲇ));
                        break;
                    case 13:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᲇᛱᲈᛵ));
                        break;
                    case 14:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛶᛵ));
                        break;
                    case 15:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛶᛱᛸᛲ));
                        break;
                    case 16:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᲁᛳᛵᲀ));
                        break;
                    case 17:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, r6.ᛸᛲᛵᲁ));
                        break;
                    case 18:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, r6.ᲇᛸᛵᛶ));
                        break;
                    case 19:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(19, typedArrayObtainStyledAttributes.getFloat(index, r6.ᛴᛱᛲᛵ));
                        break;
                    case 20:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(20, typedArrayObtainStyledAttributes.getFloat(index, r6.ᲈᛴᛱᲇ));
                        break;
                    case 21:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, r6.ᲇᛲᛲᛳ));
                        break;
                    case 22:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(22, iArr[typedArrayObtainStyledAttributes.getInt(index, r3.ᛶᛴᛵᲁ)]);
                        break;
                    case 23:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, r6.ᲈᛵᲇᛶ));
                        break;
                    case 24:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᲀᲈᛳᲁ));
                        break;
                    case 27:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(27, typedArrayObtainStyledAttributes.getInt(index, r6.ᲇᛵᲀᛷ));
                        break;
                    case 28:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛶᲈᛸ));
                        break;
                    case 31:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛵᛱᛲᛴ));
                        break;
                    case 34:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛵᛸᛵᛴ));
                        break;
                    case 37:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(37, typedArrayObtainStyledAttributes.getFloat(index, r6.ᛶᛱᛳᛸ));
                        break;
                    case 38:
                        i2 = indexCount;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᛶᛴᛵᲁ);
                        r0.ᛶᛴᛵᲁ = resourceId;
                        r2.ᲈᛵᲇᛶ(38, resourceId);
                        break;
                    case 39:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(39, typedArrayObtainStyledAttributes.getFloat(index, r6.ᲀᛱᛶ));
                        break;
                    case 40:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(40, typedArrayObtainStyledAttributes.getFloat(index, r6.ᛶᛷᛷᛶ));
                        break;
                    case 41:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(41, typedArrayObtainStyledAttributes.getInt(index, r6.ᛳᛱᲈᛳ));
                        break;
                    case 42:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(42, typedArrayObtainStyledAttributes.getInt(index, r6.ᛷᲀᛸᛶ));
                        break;
                    case 43:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(43, typedArrayObtainStyledAttributes.getFloat(index, r3.ᲇᛲᛲᛳ));
                        break;
                    case 44:
                        i2 = indexCount;
                        r2.ᛸᛲᛵᲁ(44, true);
                        r2.ᛶᛴᛵᲁ(44, typedArrayObtainStyledAttributes.getDimension(index, r4.ᛶᛲᲁᲀ));
                        break;
                    case 45:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(45, typedArrayObtainStyledAttributes.getFloat(index, r4.ᲈᛵᲇᛶ));
                        break;
                    case 46:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(46, typedArrayObtainStyledAttributes.getFloat(index, r4.ᲇᛲᛲᛳ));
                        break;
                    case 47:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(47, typedArrayObtainStyledAttributes.getFloat(index, r4.ᛸᛲᛵᲁ));
                        break;
                    case 48:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(48, typedArrayObtainStyledAttributes.getFloat(index, r4.ᲇᛸᛵᛶ));
                        break;
                    case 49:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(49, typedArrayObtainStyledAttributes.getDimension(index, r4.ᛴᛱᛲᛵ));
                        break;
                    case 50:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(50, typedArrayObtainStyledAttributes.getDimension(index, r4.ᛲᛲᛸᲈ));
                        break;
                    case 51:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(51, typedArrayObtainStyledAttributes.getDimension(index, r4.ᛸᛳᛱᛷ));
                        break;
                    case 52:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(52, typedArrayObtainStyledAttributes.getDimension(index, r4.ᲀᛵᛵᲁ));
                        break;
                    case 53:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(53, typedArrayObtainStyledAttributes.getDimension(index, r4.ᛷᲈᛸᲀ));
                        break;
                    case 54:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(54, typedArrayObtainStyledAttributes.getInt(index, r6.ᲇᛳᛸᛱ));
                        break;
                    case 55:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(55, typedArrayObtainStyledAttributes.getInt(index, r6.ᛷᲇᛲᛷ));
                        break;
                    case 56:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛲᲁᛷᛶ));
                        break;
                    case 57:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᲀᛷᛲᲈ));
                        break;
                    case 58:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛸᲁᲈᲀ));
                        break;
                    case 59:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᲈᛴᛸᲀ));
                        break;
                    case 60:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(60, typedArrayObtainStyledAttributes.getFloat(index, r4.ᛶᛴᛵᲁ));
                        break;
                    case 62:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛲᲀᛳᛶ));
                        break;
                    case 63:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(63, typedArrayObtainStyledAttributes.getFloat(index, r6.ᲁᛵᛵᛶ));
                        break;
                    case 64:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(64, ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index, r5.ᛶᛴᛵᲁ));
                        break;
                    case 65:
                        i2 = indexCount;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type != 3) {
                            r2.ᲇᛲᛲᛳ(65, strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)]);
                        } else {
                            r2.ᲇᛲᛲᛳ(65, typedArrayObtainStyledAttributes.getString(index));
                        }
                        break;
                    case 66:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(67, typedArrayObtainStyledAttributes.getFloat(index, r5.ᲇᛸᛵᛶ));
                        break;
                    case 68:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(68, typedArrayObtainStyledAttributes.getFloat(index, r3.ᛸᛲᛵᲁ));
                        break;
                    case 69:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(69, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 70:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(70, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 71:
                        i2 = indexCount;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(72, typedArrayObtainStyledAttributes.getInt(index, r6.ᲇᛴᲈᲈ));
                        break;
                    case 73:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛲᛲᛱᲀ));
                        break;
                    case 74:
                        i2 = indexCount;
                        r2.ᲇᛲᛲᛳ(74, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        i2 = indexCount;
                        r2.ᛸᛲᛵᲁ(75, typedArrayObtainStyledAttributes.getBoolean(index, r6.ᛸᛷᛶᛳ));
                        break;
                    case 76:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(76, typedArrayObtainStyledAttributes.getInt(index, r5.ᲇᛲᛲᛳ));
                        break;
                    case 77:
                        i2 = indexCount;
                        r2.ᲇᛲᛲᛳ(77, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(78, typedArrayObtainStyledAttributes.getInt(index, r3.ᲈᛵᲇᛶ));
                        break;
                    case 79:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(79, typedArrayObtainStyledAttributes.getFloat(index, r5.ᛸᛲᛵᲁ));
                        break;
                    case 80:
                        i2 = indexCount;
                        r2.ᛸᛲᛵᲁ(80, typedArrayObtainStyledAttributes.getBoolean(index, r6.ᲈᛵᛷᛶ));
                        break;
                    case 81:
                        i2 = indexCount;
                        r2.ᛸᛲᛵᲁ(81, typedArrayObtainStyledAttributes.getBoolean(index, r6.ᛶᛱᲇᛶ));
                        break;
                    case 82:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(82, typedArrayObtainStyledAttributes.getInteger(index, r5.ᲈᛵᲇᛶ));
                        break;
                    case 83:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(83, ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index, r4.ᲁᲈᲁᛶ));
                        break;
                    case 84:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(84, typedArrayObtainStyledAttributes.getInteger(index, r5.ᛲᛲᛸᲈ));
                        break;
                    case 85:
                        i2 = indexCount;
                        r2.ᛶᛴᛵᲁ(85, typedArrayObtainStyledAttributes.getFloat(index, r5.ᛴᛱᛲᛵ));
                        break;
                    case 86:
                        i2 = indexCount;
                        int i5 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i5 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            r5.ᛸᛳᛱᛷ = resourceId2;
                            r2.ᲈᛵᲇᛶ(89, resourceId2);
                            if (r5.ᛸᛳᛱᛷ != -1) {
                                r2.ᲈᛵᲇᛶ(88, -2);
                            }
                        } else if (i5 != 3) {
                            r2.ᲈᛵᲇᛶ(88, typedArrayObtainStyledAttributes.getInteger(index, r5.ᛸᛳᛱᛷ));
                        } else {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            r5.ᲁᲈᲁᛶ = string;
                            r2.ᲇᛲᛲᛳ(90, string);
                            if (r5.ᲁᲈᲁᛶ.indexOf("/") <= 0) {
                                r2.ᲈᛵᲇᛶ(88, -1);
                            } else {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                r5.ᛸᛳᛱᛷ = resourceId3;
                                r2.ᲈᛵᲇᛶ(89, resourceId3);
                                r2.ᲈᛵᲇᛶ(88, -2);
                            }
                        }
                        break;
                    case 87:
                        i2 = indexCount;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case 93:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛶᛲᲈᲈ));
                        break;
                    case 94:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, r6.ᛸᛲᲁᲀ));
                        break;
                    case 95:
                        i2 = indexCount;
                        ᛴᛱᛲᛵ(r2, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        i2 = indexCount;
                        ᛴᛱᛲᛵ(r2, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        i2 = indexCount;
                        r2.ᲈᛵᲇᛶ(97, typedArrayObtainStyledAttributes.getInt(index, r6.ᛳᛶᲇᛵ));
                        break;
                    case 98:
                        i2 = indexCount;
                        int i6 = ᛷᲇᛱᛸ.ᛸᛴᲈᛳ;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type != 3) {
                            r0.ᛶᛴᛵᲁ = typedArrayObtainStyledAttributes.getResourceId(index, r0.ᛶᛴᛵᲁ);
                        } else {
                            typedArrayObtainStyledAttributes.getString(index);
                        }
                        break;
                    case 99:
                        i2 = indexCount;
                        r2.ᛸᛲᛵᲁ(99, typedArrayObtainStyledAttributes.getBoolean(index, r6.ᛲᛲᛸᲈ));
                        break;
                }
                i3 = i4 + 1;
                indexCount = i2;
            }
        } else {
            int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount();
            int i7 = 0;
            while (i7 < indexCount2) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i7);
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i = indexCount2;
                        r6.ᲇᲈᛱᛵ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᲇᲈᛱᛵ);
                        break;
                    case 2:
                        i = indexCount2;
                        r6.ᲁᛱᲀᲈ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᲁᛱᲀᲈ);
                        break;
                    case 3:
                        i = indexCount2;
                        r6.ᛲᛴᲁᛷ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᛲᛴᲁᛷ);
                        break;
                    case 4:
                        i = indexCount2;
                        r6.ᲁᛱᲇᛳ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᲁᛱᲇᛳ);
                        break;
                    case 5:
                        i = indexCount2;
                        r6.ᲇᲈᛷᲈ = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 6:
                        i = indexCount2;
                        r6.ᲇᲀᛴᛸ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, r6.ᲇᲀᛴᛸ);
                        break;
                    case 7:
                        i = indexCount2;
                        r6.ᛱᛸᛷᛸ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, r6.ᛱᛸᛷᛸ);
                        break;
                    case 8:
                        i = indexCount2;
                        r6.ᛷᲀᛴᛱ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛷᲀᛴᛱ);
                        break;
                    case 9:
                        i = indexCount2;
                        r6.ᛸᛴᲈᛳ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᛸᛴᲈᛳ);
                        break;
                    case 10:
                        i = indexCount2;
                        r6.ᛵᲇᛴᲇ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᛵᲇᛴᲇ);
                        break;
                    case 11:
                        i = indexCount2;
                        r6.ᛴᛸᲁᛷ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛴᛸᲁᛷ);
                        break;
                    case 12:
                        i = indexCount2;
                        r6.ᛳᲁᲇ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛳᲁᲇ);
                        break;
                    case 13:
                        i = indexCount2;
                        r6.ᲇᛱᲈᛵ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᲇᛱᲈᛵ);
                        break;
                    case 14:
                        i = indexCount2;
                        r6.ᛶᛵ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛶᛵ);
                        break;
                    case 15:
                        i = indexCount2;
                        r6.ᛶᛱᛸᛲ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛶᛱᛸᛲ);
                        break;
                    case 16:
                        i = indexCount2;
                        r6.ᲁᛳᛵᲀ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᲁᛳᛵᲀ);
                        break;
                    case 17:
                        i = indexCount2;
                        r6.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, r6.ᛸᛲᛵᲁ);
                        break;
                    case 18:
                        i = indexCount2;
                        r6.ᲇᛸᛵᛶ = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, r6.ᲇᛸᛵᛶ);
                        break;
                    case 19:
                        i = indexCount2;
                        r6.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes.getFloat(index2, r6.ᛴᛱᛲᛵ);
                        break;
                    case 20:
                        i = indexCount2;
                        r6.ᲈᛴᛱᲇ = typedArrayObtainStyledAttributes.getFloat(index2, r6.ᲈᛴᛱᲇ);
                        break;
                    case 21:
                        i = indexCount2;
                        r6.ᲇᛲᛲᛳ = typedArrayObtainStyledAttributes.getLayoutDimension(index2, r6.ᲇᛲᛲᛳ);
                        break;
                    case 22:
                        i = indexCount2;
                        int i8 = typedArrayObtainStyledAttributes.getInt(index2, r3.ᛶᛴᛵᲁ);
                        r3.ᛶᛴᛵᲁ = i8;
                        r3.ᛶᛴᛵᲁ = iArr[i8];
                        break;
                    case 23:
                        i = indexCount2;
                        r6.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes.getLayoutDimension(index2, r6.ᲈᛵᲇᛶ);
                        break;
                    case 24:
                        i = indexCount2;
                        r6.ᲀᲈᛳᲁ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᲀᲈᛳᲁ);
                        break;
                    case 25:
                        i = indexCount2;
                        r6.ᲁᲈᲁᛶ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᲁᲈᲁᛶ);
                        break;
                    case 26:
                        i = indexCount2;
                        r6.ᛸᛳᛱᛷ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᛸᛳᛱᛷ);
                        break;
                    case 27:
                        i = indexCount2;
                        r6.ᲇᛵᲀᛷ = typedArrayObtainStyledAttributes.getInt(index2, r6.ᲇᛵᲀᛷ);
                        break;
                    case 28:
                        i = indexCount2;
                        r6.ᛶᲈᛸ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛶᲈᛸ);
                        break;
                    case 29:
                        i = indexCount2;
                        r6.ᲀᛵᛵᲁ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᲀᛵᛵᲁ);
                        break;
                    case 30:
                        i = indexCount2;
                        r6.ᛷᲈᛸᲀ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᛷᲈᛸᲀ);
                        break;
                    case 31:
                        i = indexCount2;
                        r6.ᛵᛱᛲᛴ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛵᛱᛲᛴ);
                        break;
                    case 32:
                        i = indexCount2;
                        r6.ᲁᛵᲀᛵ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᲁᛵᲀᛵ);
                        break;
                    case 33:
                        i = indexCount2;
                        r6.ᲈᛶᛱᛳ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᲈᛶᛱᛳ);
                        break;
                    case 34:
                        i = indexCount2;
                        r6.ᛵᛸᛵᛴ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛵᛸᛵᛴ);
                        break;
                    case 35:
                        i = indexCount2;
                        r6.ᛶᛲᲁᲀ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᛶᛲᲁᲀ);
                        break;
                    case 36:
                        i = indexCount2;
                        r6.ᲁᲈᛳᛸ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᲁᲈᛳᛸ);
                        break;
                    case 37:
                        i = indexCount2;
                        r6.ᛶᛱᛳᛸ = typedArrayObtainStyledAttributes.getFloat(index2, r6.ᛶᛱᛳᛸ);
                        break;
                    case 38:
                        i = indexCount2;
                        r0.ᛶᛴᛵᲁ = typedArrayObtainStyledAttributes.getResourceId(index2, r0.ᛶᛴᛵᲁ);
                        break;
                    case 39:
                        i = indexCount2;
                        r6.ᲀᛱᛶ = typedArrayObtainStyledAttributes.getFloat(index2, r6.ᲀᛱᛶ);
                        break;
                    case 40:
                        i = indexCount2;
                        r6.ᛶᛷᛷᛶ = typedArrayObtainStyledAttributes.getFloat(index2, r6.ᛶᛷᛷᛶ);
                        break;
                    case 41:
                        i = indexCount2;
                        r6.ᛳᛱᲈᛳ = typedArrayObtainStyledAttributes.getInt(index2, r6.ᛳᛱᲈᛳ);
                        break;
                    case 42:
                        i = indexCount2;
                        r6.ᛷᲀᛸᛶ = typedArrayObtainStyledAttributes.getInt(index2, r6.ᛷᲀᛸᛶ);
                        break;
                    case 43:
                        i = indexCount2;
                        r3.ᲇᛲᛲᛳ = typedArrayObtainStyledAttributes.getFloat(index2, r3.ᲇᛲᛲᛳ);
                        break;
                    case 44:
                        i = indexCount2;
                        r4.ᲁᲈᛳᛸ = true;
                        r4.ᛶᛲᲁᲀ = typedArrayObtainStyledAttributes.getDimension(index2, r4.ᛶᛲᲁᲀ);
                        break;
                    case 45:
                        i = indexCount2;
                        r4.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes.getFloat(index2, r4.ᲈᛵᲇᛶ);
                        break;
                    case 46:
                        i = indexCount2;
                        r4.ᲇᛲᛲᛳ = typedArrayObtainStyledAttributes.getFloat(index2, r4.ᲇᛲᛲᛳ);
                        break;
                    case 47:
                        i = indexCount2;
                        r4.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes.getFloat(index2, r4.ᛸᛲᛵᲁ);
                        break;
                    case 48:
                        i = indexCount2;
                        r4.ᲇᛸᛵᛶ = typedArrayObtainStyledAttributes.getFloat(index2, r4.ᲇᛸᛵᛶ);
                        break;
                    case 49:
                        i = indexCount2;
                        r4.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes.getDimension(index2, r4.ᛴᛱᛲᛵ);
                        break;
                    case 50:
                        i = indexCount2;
                        r4.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes.getDimension(index2, r4.ᛲᛲᛸᲈ);
                        break;
                    case 51:
                        i = indexCount2;
                        r4.ᛸᛳᛱᛷ = typedArrayObtainStyledAttributes.getDimension(index2, r4.ᛸᛳᛱᛷ);
                        break;
                    case 52:
                        i = indexCount2;
                        r4.ᲀᛵᛵᲁ = typedArrayObtainStyledAttributes.getDimension(index2, r4.ᲀᛵᛵᲁ);
                        break;
                    case 53:
                        i = indexCount2;
                        r4.ᛷᲈᛸᲀ = typedArrayObtainStyledAttributes.getDimension(index2, r4.ᛷᲈᛸᲀ);
                        break;
                    case 54:
                        i = indexCount2;
                        r6.ᲇᛳᛸᛱ = typedArrayObtainStyledAttributes.getInt(index2, r6.ᲇᛳᛸᛱ);
                        break;
                    case 55:
                        i = indexCount2;
                        r6.ᛷᲇᛲᛷ = typedArrayObtainStyledAttributes.getInt(index2, r6.ᛷᲇᛲᛷ);
                        break;
                    case 56:
                        i = indexCount2;
                        r6.ᛲᲁᛷᛶ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛲᲁᛷᛶ);
                        break;
                    case 57:
                        i = indexCount2;
                        r6.ᲀᛷᛲᲈ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᲀᛷᛲᲈ);
                        break;
                    case 58:
                        i = indexCount2;
                        r6.ᛸᲁᲈᲀ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛸᲁᲈᲀ);
                        break;
                    case 59:
                        i = indexCount2;
                        r6.ᲈᛴᛸᲀ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᲈᛴᛸᲀ);
                        break;
                    case 60:
                        i = indexCount2;
                        r4.ᛶᛴᛵᲁ = typedArrayObtainStyledAttributes.getFloat(index2, r4.ᛶᛴᛵᲁ);
                        break;
                    case 61:
                        i = indexCount2;
                        r6.ᛳᲈᲁᛲ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᛳᲈᲁᛲ);
                        break;
                    case 62:
                        i = indexCount2;
                        r6.ᛲᲀᛳᛶ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛲᲀᛳᛶ);
                        break;
                    case 63:
                        i = indexCount2;
                        r6.ᲁᛵᛵᛶ = typedArrayObtainStyledAttributes.getFloat(index2, r6.ᲁᛵᛵᛶ);
                        break;
                    case 64:
                        i = indexCount2;
                        r5.ᛶᛴᛵᲁ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r5.ᛶᛴᛵᲁ);
                        break;
                    case 65:
                        i = indexCount2;
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type != 3) {
                            String str = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                        } else {
                            typedArrayObtainStyledAttributes.getString(index2);
                        }
                        break;
                    case 66:
                        i = indexCount2;
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        break;
                    case 67:
                        i = indexCount2;
                        r5.ᲇᛸᛵᛶ = typedArrayObtainStyledAttributes.getFloat(index2, r5.ᲇᛸᛵᛶ);
                        break;
                    case 68:
                        i = indexCount2;
                        r3.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes.getFloat(index2, r3.ᛸᛲᛵᲁ);
                        break;
                    case 69:
                        i = indexCount2;
                        r6.ᛸᛲᛱᲀ = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 70:
                        i = indexCount2;
                        r6.ᛸᲀᲇᛲ = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        i = indexCount2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i = indexCount2;
                        r6.ᲇᛴᲈᲈ = typedArrayObtainStyledAttributes.getInt(index2, r6.ᲇᛴᲈᲈ);
                        break;
                    case 73:
                        i = indexCount2;
                        r6.ᛲᛲᛱᲀ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛲᛲᛱᲀ);
                        break;
                    case 74:
                        i = indexCount2;
                        r6.ᛱᲀᛲᲀ = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        i = indexCount2;
                        r6.ᛸᛷᛶᛳ = typedArrayObtainStyledAttributes.getBoolean(index2, r6.ᛸᛷᛶᛳ);
                        break;
                    case 76:
                        i = indexCount2;
                        r5.ᲇᛲᛲᛳ = typedArrayObtainStyledAttributes.getInt(index2, r5.ᲇᛲᛲᛳ);
                        break;
                    case 77:
                        i = indexCount2;
                        r6.ᛵᛵᛴ = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        i = indexCount2;
                        r3.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes.getInt(index2, r3.ᲈᛵᲇᛶ);
                        break;
                    case 79:
                        i = indexCount2;
                        r5.ᛸᛲᛵᲁ = typedArrayObtainStyledAttributes.getFloat(index2, r5.ᛸᛲᛵᲁ);
                        break;
                    case 80:
                        i = indexCount2;
                        r6.ᲈᛵᛷᛶ = typedArrayObtainStyledAttributes.getBoolean(index2, r6.ᲈᛵᛷᛶ);
                        break;
                    case 81:
                        i = indexCount2;
                        r6.ᛶᛱᲇᛶ = typedArrayObtainStyledAttributes.getBoolean(index2, r6.ᛶᛱᲇᛶ);
                        break;
                    case 82:
                        i = indexCount2;
                        r5.ᲈᛵᲇᛶ = typedArrayObtainStyledAttributes.getInteger(index2, r5.ᲈᛵᲇᛶ);
                        break;
                    case 83:
                        i = indexCount2;
                        r4.ᲁᲈᲁᛶ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r4.ᲁᲈᲁᛶ);
                        break;
                    case 84:
                        i = indexCount2;
                        r5.ᛲᛲᛸᲈ = typedArrayObtainStyledAttributes.getInteger(index2, r5.ᛲᛲᛸᲈ);
                        break;
                    case 85:
                        i = indexCount2;
                        r5.ᛴᛱᛲᛵ = typedArrayObtainStyledAttributes.getFloat(index2, r5.ᛴᛱᛲᛵ);
                        break;
                    case 86:
                        i = indexCount2;
                        int i9 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i9 == 1) {
                            r5.ᛸᛳᛱᛷ = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                        } else if (i9 != 3) {
                            typedArrayObtainStyledAttributes.getInteger(index2, r5.ᛸᛳᛱᛷ);
                        } else {
                            String string2 = typedArrayObtainStyledAttributes.getString(index2);
                            r5.ᲁᲈᲁᛶ = string2;
                            if (string2.indexOf("/") > 0) {
                                r5.ᛸᛳᛱᛷ = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            }
                        }
                        break;
                    case 87:
                        i = indexCount2;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        StringBuilder sb2 = new StringBuilder("Unknown attribute 0x");
                        i = indexCount2;
                        sb2.append(Integer.toHexString(index2));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index2));
                        Log.w("ConstraintSet", sb2.toString());
                        break;
                    case 91:
                        i = indexCount2;
                        r6.ᛵᛷᛶ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᛵᛷᛶ);
                        break;
                    case 92:
                        i = indexCount2;
                        r6.ᛸᛳᛶᲁ = ᲇᛸᛵᛶ(typedArrayObtainStyledAttributes, index2, r6.ᛸᛳᛶᲁ);
                        break;
                    case 93:
                        i = indexCount2;
                        r6.ᛶᛲᲈᲈ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛶᛲᲈᲈ);
                        break;
                    case 94:
                        i = indexCount2;
                        r6.ᛸᛲᲁᲀ = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, r6.ᛸᛲᲁᲀ);
                        break;
                    case 95:
                        i = indexCount2;
                        ᛴᛱᛲᛵ(r6, typedArrayObtainStyledAttributes, index2, 0);
                        break;
                    case 96:
                        i = indexCount2;
                        ᛴᛱᛲᛵ(r6, typedArrayObtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        i = indexCount2;
                        r6.ᛳᛶᲇᛵ = typedArrayObtainStyledAttributes.getInt(index2, r6.ᛳᛶᲇᛵ);
                        break;
                }
                i7++;
                indexCount2 = i;
            }
            if (r6.ᛱᲀᛲᲀ != null) {
                r6.ᛳᛵᲀᛶ = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return r0;
    }

    public static int ᲇᛸᛵᛶ(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    public static int[] ᲈᛵᲇᛶ(ᲇᲁᛳᲇ r10, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = r10.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            Object obj = null;
            try {
                iIntValue = ᛷᛱᛲᛶ.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, Name.MARK, context.getPackageName());
            }
            if (iIntValue == 0 && r10.isInEditMode() && (r10.getParent() instanceof ᲀᛳᛲᲈ)) {
                ᲀᛳᛲᲈ r8 = (ᲀᛳᛲᲈ) r10.getParent();
                if (strTrim != null) {
                    HashMap map = r8.ᛸᛳᛶᲁ;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = r8.ᛸᛳᛶᲁ.get(strTrim);
                    }
                } else {
                    r8.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    public final void ᛶᛴᛵᲁ(Context context, int i) {
        ᲀᛳᛲᲈ r23;
        int i2;
        HashMap map;
        int i3;
        int i4;
        ᛲᲀᛷᲈ r1 = this;
        ᲀᛳᛲᲈ r3 = (ᲀᛳᛲᲈ) LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        int childCount = r3.getChildCount();
        HashMap map2 = r1.ᲈᛵᲇᛶ;
        map2.clear();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = r3.getChildAt(i5);
            ᛶᛵᲁᲀ r8 = (ᛶᛵᲁᲀ) childAt.getLayoutParams();
            int id = childAt.getId();
            if (id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map2.containsKey(Integer.valueOf(id))) {
                map2.put(Integer.valueOf(id), new ᲇᛱᛶᲁ());
            }
            ᲇᛱᛶᲁ r10 = (ᲇᛱᛶᲁ) map2.get(Integer.valueOf(id));
            if (r10 == null) {
                r23 = r3;
                i2 = childCount;
                map = map2;
                i3 = i5;
            } else {
                ᲀᛶᲁᛳ r11 = r10.ᲈᛵᲇᛶ;
                ᛲᛶᛱᛸ r12 = r10.ᛸᛲᛵᲁ;
                ᲈᛴᛸᛴ r13 = r10.ᲇᛸᛵᛶ;
                r23 = r3;
                HashMap map3 = new HashMap();
                i2 = childCount;
                Class<?> cls = childAt.getClass();
                map = map2;
                HashMap map4 = r1.ᛶᛴᛵᲁ;
                for (String str : map4.keySet()) {
                    ᲁᛳᛷᛳ r0 = (ᲁᛳᛷᛳ) map4.get(str);
                    HashMap map5 = map4;
                    try {
                        if (str.equals("BackgroundColor")) {
                            i4 = i5;
                            try {
                                map3.put(str, new ᲁᛳᛷᛳ(r0, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                            } catch (IllegalAccessException e) {
                                e = e;
                                StringBuilder sb = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ(" Custom Attribute \"", str, "\" not found on ");
                                sb.append(cls.getName());
                                Log.e("TransitionLayout", sb.toString(), e);
                            } catch (NoSuchMethodException e2) {
                                e = e2;
                                Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e);
                            } catch (InvocationTargetException e3) {
                                e = e3;
                                StringBuilder sb2 = ᲁᛸᛵᛴ.ᛶᛲᲁᲀ(" Custom Attribute \"", str, "\" not found on ");
                                sb2.append(cls.getName());
                                Log.e("TransitionLayout", sb2.toString(), e);
                            }
                        } else {
                            i4 = i5;
                            map3.put(str, new ᲁᛳᛷᛳ(r0, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e4) {
                        e = e4;
                        i4 = i5;
                    } catch (NoSuchMethodException e5) {
                        e = e5;
                        i4 = i5;
                    } catch (InvocationTargetException e6) {
                        e = e6;
                        i4 = i5;
                    }
                    map4 = map5;
                    i5 = i4;
                }
                i3 = i5;
                r10.ᛴᛱᛲᛵ = map3;
                r10.ᛶᛴᛵᲁ = id;
                r12.ᲁᲈᲁᛶ = r8.ᲇᛸᛵᛶ;
                r12.ᛸᛳᛱᛷ = r8.ᛴᛱᛲᛵ;
                r12.ᲀᛵᛵᲁ = r8.ᛲᛲᛸᲈ;
                r12.ᛷᲈᛸᲀ = r8.ᲁᲈᲁᛶ;
                r12.ᲁᲈᛳᛸ = r8.ᛸᛳᛱᛷ;
                r12.ᛶᛲᲁᲀ = r8.ᲀᛵᛵᲁ;
                r12.ᲁᛱᲇᛳ = r8.ᛷᲈᛸᲀ;
                r12.ᛲᛴᲁᛷ = r8.ᲁᲈᛳᛸ;
                r12.ᲇᲈᛱᛵ = r8.ᛶᛲᲁᲀ;
                r12.ᛵᛷᛶ = r8.ᲁᛱᲇᛳ;
                r12.ᛸᛳᛶᲁ = r8.ᛲᛴᲁᛷ;
                r12.ᲁᛵᲀᛵ = r8.ᲁᛵᲀᛵ;
                r12.ᲈᛶᛱᛳ = r8.ᲈᛶᛱᛳ;
                r12.ᛵᲇᛴᲇ = r8.ᛵᲇᛴᲇ;
                r12.ᛸᛴᲈᛳ = r8.ᛸᛴᲈᛳ;
                r12.ᲈᛴᛱᲇ = r8.ᲇᛵᲀᛷ;
                r12.ᛶᛱᛳᛸ = r8.ᲀᲈᛳᲁ;
                r12.ᲇᲈᛷᲈ = r8.ᛶᲈᛸ;
                r12.ᛳᲈᲁᛲ = r8.ᲇᲈᛱᛵ;
                r12.ᛲᲀᛳᛶ = r8.ᛵᛷᛶ;
                r12.ᲁᛵᛵᛶ = r8.ᛸᛳᛶᲁ;
                r12.ᲇᲀᛴᛸ = r8.ᛶᛷᛷᛶ;
                r12.ᛱᛸᛷᛸ = r8.ᲀᛱᛶ;
                r12.ᲇᛵᲀᛷ = r8.ᛳᛱᲈᛳ;
                r12.ᛴᛱᛲᛵ = r8.ᲇᛲᛲᛳ;
                r12.ᛸᛲᛵᲁ = r8.ᛶᛴᛵᲁ;
                r12.ᲇᛸᛵᛶ = r8.ᲈᛵᲇᛶ;
                r12.ᲈᛵᲇᛶ = ((ViewGroup.MarginLayoutParams) r8).width;
                r12.ᲇᛲᛲᛳ = ((ViewGroup.MarginLayoutParams) r8).height;
                r12.ᲀᲈᛳᲁ = ((ViewGroup.MarginLayoutParams) r8).leftMargin;
                r12.ᛶᲈᛸ = ((ViewGroup.MarginLayoutParams) r8).rightMargin;
                r12.ᛵᛸᛵᛴ = ((ViewGroup.MarginLayoutParams) r8).topMargin;
                r12.ᲁᛱᲀᲈ = ((ViewGroup.MarginLayoutParams) r8).bottomMargin;
                r12.ᛶᛲᲈᲈ = r8.ᛱᛸᛷᛸ;
                r12.ᛶᛷᛷᛶ = r8.ᲁᛱᲀᲈ;
                r12.ᲀᛱᛶ = r8.ᛵᛸᛵᛴ;
                r12.ᛷᲀᛸᛶ = r8.ᛵᛱᛲᛴ;
                r12.ᛳᛱᲈᛳ = r8.ᛷᲀᛴᛱ;
                r12.ᲈᛵᛷᛶ = r8.ᛷᲀᛸᛶ;
                r12.ᛶᛱᲇᛶ = r8.ᲇᛳᛸᛱ;
                r12.ᲇᛳᛸᛱ = r8.ᛶᛲᲈᲈ;
                r12.ᛷᲇᛲᛷ = r8.ᲇᛱᲈᛵ;
                r12.ᛲᲁᛷᛶ = r8.ᛴᛸᲁᛷ;
                r12.ᲀᛷᛲᲈ = r8.ᛳᲁᲇ;
                r12.ᛸᲁᲈᲀ = r8.ᲁᛳᛵᲀ;
                r12.ᲈᛴᛸᲀ = r8.ᛶᛵ;
                r12.ᛸᛲᛱᲀ = r8.ᛶᛱᛸᛲ;
                r12.ᛸᲀᲇᛲ = r8.ᛸᛲᲁᲀ;
                r12.ᛵᛵᛴ = r8.ᛷᲇᛲᛷ;
                r12.ᲁᛳᛵᲀ = r8.ᛶᛱᛳᛸ;
                r12.ᛴᛸᲁᛷ = r8.ᛳᲈᲁᛲ;
                r12.ᲇᛱᲈᛵ = r8.ᲈᛴᛱᲇ;
                r12.ᛶᛵ = r8.ᲇᲈᛷᲈ;
                r12.ᛶᛱᛸᛲ = r8.ᛲᲀᛳᛶ;
                r12.ᛳᲁᲇ = r8.ᲁᛵᛵᛶ;
                r12.ᛸᛲᲁᲀ = r8.ᲇᲀᛴᛸ;
                r12.ᛳᛶᲇᛵ = r8.ᛲᲁᛷᛶ;
                r12.ᛷᲀᛴᛱ = r8.getMarginEnd();
                r12.ᛵᛱᛲᛴ = r8.getMarginStart();
                r11.ᛶᛴᛵᲁ = childAt.getVisibility();
                r11.ᲇᛲᛲᛳ = childAt.getAlpha();
                r13.ᛶᛴᛵᲁ = childAt.getRotation();
                r13.ᲈᛵᲇᛶ = childAt.getRotationX();
                r13.ᲇᛲᛲᛳ = childAt.getRotationY();
                r13.ᛸᛲᛵᲁ = childAt.getScaleX();
                r13.ᲇᛸᛵᛶ = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    r13.ᛴᛱᛲᛵ = pivotX;
                    r13.ᛲᛲᛸᲈ = pivotY;
                }
                r13.ᛸᛳᛱᛷ = childAt.getTranslationX();
                r13.ᲀᛵᛵᲁ = childAt.getTranslationY();
                r13.ᛷᲈᛸᲀ = childAt.getTranslationZ();
                if (r13.ᲁᲈᛳᛸ) {
                    r13.ᛶᛲᲁᲀ = childAt.getElevation();
                }
                if (childAt instanceof ᲇᲁᛳᲇ) {
                    ᲇᲁᛳᲇ r7 = (ᲇᲁᛳᲇ) childAt;
                    r12.ᛸᛷᛶᛳ = r7.getAllowsGoneWidget();
                    r12.ᛳᛵᲀᛶ = r7.getReferencedIds();
                    r12.ᲇᛴᲈᲈ = r7.getType();
                    r12.ᛲᛲᛱᲀ = r7.getMargin();
                }
            }
            i5 = i3 + 1;
            r1 = this;
            r3 = r23;
            childCount = i2;
            map2 = map;
        }
    }

    public final void ᛸᛲᛵᲁ(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    ᲇᛱᛶᲁ r5 = ᲇᛲᛲᛳ(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        r5.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ = true;
                    }
                    this.ᲈᛵᲇᛶ.put(Integer.valueOf(r5.ᛶᛴᛵᲁ), r5);
                }
            }
        } catch (IOException e) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e2);
        }
    }
}

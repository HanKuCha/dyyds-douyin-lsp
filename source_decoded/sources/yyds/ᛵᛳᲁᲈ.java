package yyds;

import android.graphics.Path;
import android.view.View;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᛳᲁᲈ {
    public static final ᛸᛲᲈᛴ ᛲᛲᛸᲈ;
    public static final ᲇᛱᛳᛶ ᛲᛴᲁᛷ;
    public static final ᛸᛲᲈᛴ ᛴᛱᛲᛵ;
    public static final ᲇᛱᛳᛶ ᛵᛷᛶ;
    public static final ᲇᛱᛳᛶ ᛶᛲᲁᲀ;
    public static ᲀᛸᲁᲇ ᛶᛴᛵᲁ;
    public static final ᛸᛲᲈᛴ ᛸᛳᛱᛷ;
    public static final ᛸᛲᲈᛴ ᲀᛵᛵᲁ;
    public static final ᲇᛱᛳᛶ ᲁᛱᲇᛳ;
    public static final ᛸᛲᲈᛴ ᲁᲈᲁᛶ;
    public static final ᲇᛱᛳᛶ ᲇᲈᛱᛵ;
    public static boolean ᲈᛵᲇᛶ;
    public static final int[] ᲇᛲᛲᛳ = new int[0];
    public static final long[] ᛸᛲᛵᲁ = new long[0];
    public static final Object[] ᲇᛸᛵᛶ = new Object[0];
    public static final ᲀᛱᛶᛸ ᛷᲈᛸᲀ = new ᲀᛱᛶᛸ(false);
    public static final ᲀᛱᛶᛸ ᲁᲈᛳᛸ = new ᲀᛱᛶᛸ(true);

    static {
        byte b = 1;
        ᛴᛱᛲᛵ = new ᛸᛲᲈᛴ("COMPLETING_ALREADY", b);
        ᛲᛲᛸᲈ = new ᛸᛲᲈᛴ("COMPLETING_WAITING_CHILDREN", b);
        ᲁᲈᲁᛶ = new ᛸᛲᲈᛴ("COMPLETING_RETRY", b);
        ᛸᛳᛱᛷ = new ᛸᛲᲈᛴ("TOO_LATE_TO_CANCEL", b);
        ᲀᛵᛵᲁ = new ᛸᛲᲈᛴ("SEALED", b);
        byte b2 = 16;
        ᛶᛲᲁᲀ = new ᲇᛱᛳᛶ(new ᲁᛲᛶ((byte) 28), new ᛴᲈᲈᛸ((byte) 24), b2);
        ᲁᛱᲇᛳ = new ᲇᛱᛳᛶ(new ᲁᛲᛶ((byte) 29), new ᛴᲈᲈᛸ((byte) 25), b2);
        ᛲᛴᲁᛷ = new ᲇᛱᛳᛶ(new ᛵᛳᲇᛴ((byte) 0), new ᛴᲈᲈᛸ((byte) 26), b2);
        ᲇᲈᛱᛵ = new ᲇᛱᛳᛶ(new ᛵᛳᲇᛴ((byte) 1), new ᛴᲈᲈᛸ((byte) 27), b2);
        ᛵᛷᛶ = new ᲇᛱᛳᛶ(new ᛵᛳᲇᛴ((byte) 2), new ᛴᲈᲈᛸ((byte) 28), b2);
    }

    public static String ᛱᛸᛷᛸ(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        StringWriter stringWriter = new StringWriter(length);
        StringBuilder sb = new StringBuilder(4);
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (z2) {
                sb.append(cCharAt);
                if (sb.length() == 4) {
                    try {
                        stringWriter.write((char) Integer.parseInt(sb.toString(), 16));
                        sb.setLength(0);
                        z = false;
                        z2 = false;
                    } catch (NumberFormatException e) {
                        throw new ᲀᛸᛳᲀ("Unable to parse unicode value: " + ((Object) sb), e);
                    }
                } else {
                    continue;
                }
            } else if (z) {
                if (cCharAt == '\"') {
                    stringWriter.write(34);
                } else if (cCharAt == '\'') {
                    stringWriter.write(39);
                } else if (cCharAt == '\\') {
                    stringWriter.write(92);
                } else if (cCharAt == 'b') {
                    stringWriter.write(8);
                } else if (cCharAt == 'f') {
                    stringWriter.write(12);
                } else if (cCharAt == 'n') {
                    stringWriter.write(10);
                } else if (cCharAt == 'r') {
                    stringWriter.write(13);
                } else if (cCharAt == 't') {
                    stringWriter.write(9);
                } else if (cCharAt != 'u') {
                    stringWriter.write(cCharAt);
                } else {
                    z = false;
                    z2 = true;
                }
                z = false;
            } else if (cCharAt == '\\') {
                z = true;
            } else {
                stringWriter.write(cCharAt);
            }
        }
        if (z) {
            stringWriter.write(92);
        }
        return stringWriter.toString();
    }

    public static String ᛲᛲᛸᲈ(CharSequence... charSequenceArr) {
        if (charSequenceArr.length == 0) {
            return "";
        }
        if (charSequenceArr.length == 1) {
            return charSequenceArr[0].toString();
        }
        int i = -1;
        int i2 = 0;
        for (int i3 = 0; i3 < charSequenceArr.length; i3++) {
            int length = charSequenceArr[i3].length();
            i2 += length;
            if (i != -2 && length > 0) {
                i = i == -1 ? i3 : -2;
            }
        }
        if (i2 == 0) {
            return "";
        }
        if (i > 0) {
            return charSequenceArr[i].toString();
        }
        StringBuilder sb = new StringBuilder(i2);
        for (CharSequence charSequence : charSequenceArr) {
            sb.append(charSequence);
        }
        return sb.toString();
    }

    public static final boolean ᛲᛴᲁᛷ(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f6 * f6) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f5 * f5) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }

    public static final String ᛲᲀᛳᛶ(Object[] objArr, int i, int i2, ᛶᛵᛵᛷ r6) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == r6) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
  (r0v0 int) from 0x0007: SWITCH (r0v0 int)
 case -1811142716: goto B:96:0x0104
 case -1811142715: goto B:92:0x00f9
 case -1811142714: goto B:88:0x00ee
 case -1811142713: goto B:84:0x00e3
 case -1811142712: goto B:80:0x00d8
 case -1811142711: goto B:76:0x00cd
 case -1811142710: goto B:72:0x00c2
 case -1811142709: goto B:68:0x00b7
 case -1811142708: goto B:64:0x00ac
 case -1811142707: goto B:60:0x00a1
 default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
  (r0v0 int) from 0x000a: SWITCH (r0v0 int)
 case -1811142685: goto B:56:0x0096
 case -1811142684: goto B:52:0x008b
 case -1811142683: goto B:48:0x0080
 default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
  (r0v0 int) from 0x000d: SWITCH (r0v0 int)
 case 80123371: goto B:44:0x0075
 case 80123372: goto B:40:0x006a
 case 80123373: goto B:36:0x005f
 case 80123374: goto B:32:0x0054
 case 80123375: goto B:28:0x0049
 case 80123376: goto B:24:0x003e
 case 80123377: goto B:20:0x0033
 case 80123378: goto B:16:0x0028
 case 80123379: goto B:12:0x001d
 case 80123380: goto B:8:0x0012
 default: goto B:313:? A[RegionRef:SW:6] (LINE:14)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String ᛳᲈᲁᛲ(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "Companion";
            case "java.lang.Integer":
                return "Int";
            case "java.lang.Cloneable":
                return "Cloneable";
            case "java.lang.annotation.Annotation":
                return "Annotation";
            case "java.lang.Comparable":
                return "Comparable";
            case "java.util.Map":
                return "Map";
            case "java.util.Set":
                return "Set";
            case "double":
                return "Double";
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "Companion";
            case "java.lang.CharSequence":
                return "CharSequence";
            case "java.util.Collection":
                return "Collection";
            case "java.lang.Float":
                return "Float";
            case "java.lang.Short":
                return "Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "Companion";
            case "java.util.Map$Entry":
                return "Entry";
            case "int":
                return "Int";
            case "byte":
                return "Byte";
            case "char":
                return "Char";
            case "long":
                return "Long";
            case "boolean":
                return "Boolean";
            case "java.util.List":
                return "List";
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "Companion";
            case "float":
                return "Float";
            case "short":
                return "Short";
            case "java.lang.Character":
                return "Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "Companion";
            case "java.lang.Boolean":
                return "Boolean";
            case "java.lang.Byte":
                return "Byte";
            case "java.lang.Enum":
                return "Enum";
            case "java.lang.Long":
                return "Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "Companion";
            case "java.util.Iterator":
                return "Iterator";
            case "java.util.ListIterator":
                return "ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "Companion";
            case "java.lang.Double":
                return "Double";
            case "java.lang.Number":
                return "Number";
            case "java.lang.Object":
                return "Any";
            case "java.lang.String":
                return "String";
            case "java.lang.Iterable":
                return "Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "Companion";
            case "java.lang.Throwable":
                return "Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "Companion";
            default:
                switch (str) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (str) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (str) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ᛴᛱᛲᛵ(ᛷᛱᲁᛵ r4, Throwable th) {
        boolean zIsTerminated;
        if (r4 != 0) {
            if (th != null) {
                try {
                    ᲁᛸᛵᛴ.ᲈᛶᛱᛳ(r4);
                    return;
                } catch (Throwable th2) {
                    ᛷᛵᛷᛳ.ᲇᛸᛵᛶ(th, th2);
                    return;
                }
            }
            if (r4 instanceof AutoCloseable) {
                r4.close();
                return;
            }
            if (!(r4 instanceof ExecutorService)) {
                ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
                return;
            }
            ExecutorService executorService = (ExecutorService) r4;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static double ᛵᛷᛶ(double d, double d2) {
        if (d < 0.0d || d > 100.0d) {
            return -1.0d;
        }
        double d3 = ᛳᛴᛱᛸ.ᛶᛲᲈᲈ(d);
        double d4 = ((d3 + 5.0d) * d2) - 5.0d;
        if (d4 < 0.0d || d4 > 100.0d) {
            return -1.0d;
        }
        double d5 = ᛶᛱᛳᛸ(d4, d3);
        double dAbs = Math.abs(d5 - d2);
        if (d5 < d2 && dAbs > 0.04d) {
            return -1.0d;
        }
        double d6 = ((ᛳᛴᛱᛸ.ᲇᲈᛱᛵ(d4 / 100.0d) * 116.0d) - 16.0d) + 0.4d;
        if (d6 < 0.0d || d6 > 100.0d) {
            return -1.0d;
        }
        return d6;
    }

    public static void ᛵᲇᛴᲇ(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(str);
    }

    public static double ᛶᛱᛳᛸ(double d, double d2) {
        double dMax = Math.max(d, d2);
        if (dMax != d2) {
            d = d2;
        }
        return (dMax + 5.0d) / (d + 5.0d);
    }

    public static final ᛴᛵᛸᛱ ᛶᛲᲁᲀ(View view) {
        ᛴᛵᛸᛱ r1 = (ᛴᛵᛸᛱ) view.getTag(1711866806);
        if (r1 != null) {
            return r1;
        }
        ᛴᛵᛸᛱ r2 = new ᛴᛵᛸᛱ();
        view.setTag(1711866806, r2);
        return r2;
    }

    public static final int ᛶᛴᛵᲁ(int i, int i2, int[] iArr) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final int ᛷᲈᛸᲀ(int i, List list) {
        byte b;
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            ᛱᛵᲈᲀ r5 = (ᛱᛵᲈᲀ) list.get(i3);
            if (r5.ᛸᛲᛵᲁ > i) {
                b = 1;
            } else {
                b = r5.ᲇᛸᛵᛶ <= i ? (byte) -1 : (byte) 0;
            }
            if (b < 0) {
                i2 = i3 + 1;
            } else {
                if (b <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static void ᛸᛲᛵᲁ(int i, int i2, int i3) {
        if (i >= 0 && i2 <= i3) {
            if (i <= i2) {
                return;
            }
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "fromIndex: ", " > toIndex: "));
        } else {
            throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
        }
    }

    public static double ᛸᛳᛱᛷ(double d, double d2) {
        if (d < 0.0d || d > 100.0d) {
            return -1.0d;
        }
        double d3 = ᛳᛴᛱᛸ.ᛶᛲᲈᲈ(d);
        double d4 = ((d3 + 5.0d) / d2) - 5.0d;
        if (d4 < 0.0d || d4 > 100.0d) {
            return -1.0d;
        }
        double d5 = ᛶᛱᛳᛸ(d3, d4);
        double dAbs = Math.abs(d5 - d2);
        if (d5 < d2 && dAbs > 0.04d) {
            return -1.0d;
        }
        double d6 = ((ᛳᛴᛱᛸ.ᲇᲈᛱᛵ(d4 / 100.0d) * 116.0d) - 16.0d) - 0.4d;
        if (d6 < 0.0d || d6 > 100.0d) {
            return -1.0d;
        }
        return d6;
    }

    public static final void ᛸᛳᛶᲁ(Logger logger, ᲁᛱᛷᛸ r2, ᛵᛲᛳᛵ r3, String str) {
        logger.fine(r3.ᲈᛵᲇᛶ + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + r2.ᛶᛴᛵᲁ);
    }

    public static final Object ᛸᛴᲈᛳ(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final int ᲀᛵᛵᲁ(int i, List list) {
        int i2;
        byte b;
        int i3 = ((ᛱᛵᲈᲀ) ᲈᛴᛱᛵ.ᛶᛵᛵᛷ(list)).ᲇᛲᛲᛳ;
        if (i > ((ᛱᛵᲈᲀ) ᲈᛴᛱᛵ.ᛶᛵᛵᛷ(list)).ᲇᛲᛲᛳ) {
            ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("Index " + i + " should be less or equal than last line's end " + i3);
        }
        int size = list.size() - 1;
        int i4 = 0;
        while (true) {
            if (i4 > size) {
                i2 = -(i4 + 1);
                break;
            }
            i2 = (i4 + size) >>> 1;
            ᛱᛵᲈᲀ r5 = (ᛱᛵᲈᲀ) list.get(i2);
            if (r5.ᲈᛵᲇᛶ > i) {
                b = 1;
            } else {
                b = r5.ᲇᛲᛲᛳ <= i ? (byte) -1 : (byte) 0;
            }
            if (b >= 0) {
                if (b <= 0) {
                    break;
                }
                size = i2 - 1;
            } else {
                i4 = i2 + 1;
            }
        }
        if (i2 >= 0 && i2 < list.size()) {
            return i2;
        }
        StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("Found paragraph index ", i2, " should be in range [0, ");
        sb.append(list.size());
        sb.append(").\nDebug info: index=");
        sb.append(i);
        sb.append(", paragraphs=[");
        sb.append(ᛶᛱᛸᛷ.ᛶᛴᛵᲁ(list, null, new ᲀᲁᛳᛷ((byte) 2), 31));
        sb.append(']');
        ᛲᛶᲈᛳ.ᛶᛴᛵᲁ(sb.toString());
        return i2;
    }

    public static final boolean ᲁᛱᲇᛳ(ᲀᛱᛳᛷ r4, float f, float f2) {
        ᲀᛸᛱᲇ r0 = new ᲀᛸᛱᲇ(f - 0.005f, f2 - 0.005f, f + 0.005f, f2 + 0.005f);
        ᲀᛱᛳᛷ r5 = ᛷᛲᛳᛷ.ᛶᛴᛵᲁ();
        ᲀᛱᛳᛷ.ᛶᛴᛵᲁ(r5, r0);
        ᲀᛱᛳᛷ r6 = ᛷᛲᛳᛷ.ᛶᛴᛵᲁ();
        Path.Op op = Path.Op.INTERSECT;
        Path path = r6.ᛶᛴᛵᲁ;
        if (!(r4 instanceof ᲀᛱᛳᛷ)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path2 = r4.ᛶᛴᛵᲁ;
        if (r5 == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path.op(path2, r5.ᛶᛴᛵᲁ, op);
        Path path3 = r6.ᛶᛴᛵᲁ;
        boolean zIsEmpty = path3.isEmpty();
        path3.reset();
        r5.ᛶᛴᛵᲁ.reset();
        return !zIsEmpty;
    }

    public static final ᛵᲀᛶᛸ ᲁᛵᛵᛶ(ᛱᛵᲁᲇ r4) {
        return new ᛵᲀᛶᛸ(r4.ᛶᛴᛵᲁ, r4.ᲈᛵᲇᛶ, r4.ᲇᛲᛲᛳ, r4.ᛸᛲᛵᲁ);
    }

    public static ᛸᛳᛸᛷ ᲁᛵᲀᛵ(ᲇᲁᛶᛱ r22, int i, int i2, int i3, int i4, int i5, ᛱ r28, List list, ᛳᛱ[] r30, int i6) {
        int i7;
        float f;
        int i8;
        int i9;
        List list2 = list;
        long j = i5;
        int[] iArr = new int[i6];
        int iMax = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int iMin = 0;
        float f2 = 0.0f;
        while (true) {
            if (i10 >= i6) {
                break;
            }
            ᛲᲈᲀᲇ r9 = (ᛲᲈᲀᲇ) list2.get(i10);
            long j2 = j;
            Object obj = r9.ᛲᛲᛸᲈ();
            ᛶᛸᛱᛸ r6 = obj instanceof ᛶᛸᛱᛸ ? (ᛶᛸᛱᛸ) obj : null;
            float f3 = r6 != null ? r6.ᛶᛴᛵᲁ : 0.0f;
            if (f3 > 0.0f) {
                f2 += f3;
                i11++;
            } else {
                int i13 = i3 - i12;
                ᛳᛱ r7 = r30[i10];
                if (r7 == null) {
                    if (i3 == Integer.MAX_VALUE) {
                        i8 = i13;
                        i9 = Integer.MAX_VALUE;
                    } else if (i13 < 0) {
                        i8 = i13;
                        i9 = 0;
                    } else {
                        i9 = i13;
                        i8 = i9;
                    }
                    r7 = r9.ᲇᛸᛵᛶ(r22.ᲇᛲᛲᛳ(0, i9, i4, false));
                } else {
                    i8 = i13;
                }
                int i14 = r22.ᲇᛸᛵᛶ(r7);
                int i15 = r22.ᛶᛴᛵᲁ(r7);
                iArr[i10] = i14;
                int i16 = i8 - i14;
                if (i16 < 0) {
                    i16 = 0;
                }
                iMin = Math.min(i5, i16);
                i12 += i14 + iMin;
                iMax = Math.max(iMax, i15);
                r30[i10] = r7;
            }
            i10++;
            j = j2;
        }
        long j3 = j;
        if (i11 == 0) {
            i12 -= iMin;
            i7 = 0;
        } else {
            long j4 = ((long) (i11 - 1)) * j3;
            long jRound = ((long) ((i3 != Integer.MAX_VALUE ? i3 : i) - i12)) - j4;
            if (jRound < 0) {
                jRound = 0;
            }
            float f4 = jRound / f2;
            for (int i17 = 0; i17 < i6; i17++) {
                Object obj2 = ((ᛲᲈᲀᲇ) list2.get(i17)).ᛲᛲᛸᲈ();
                ᛶᛸᛱᛸ r14 = obj2 instanceof ᛶᛸᛱᛸ ? (ᛶᛸᛱᛸ) obj2 : null;
                jRound -= (long) Math.round((r14 != null ? r14.ᛶᛴᛵᲁ : 0.0f) * f4);
            }
            int i18 = 0;
            int i19 = 0;
            while (i19 < i6) {
                if (r30[i19] == null) {
                    ᛲᲈᲀᲇ r15 = (ᛲᲈᲀᲇ) list2.get(i19);
                    Object obj3 = r15.ᛲᛲᛸᲈ();
                    f = f4;
                    ᛶᛸᛱᛸ r1 = obj3 instanceof ᛶᛸᛱᛸ ? (ᛶᛸᛱᛸ) obj3 : null;
                    float f5 = r1 != null ? r1.ᛶᛴᛵᲁ : 0.0f;
                    if (f5 <= 0.0f) {
                        ᛲᛱᛴᛵ.ᲈᛵᲇᛶ("All weights <= 0 should have placeables");
                    }
                    float f6 = f5;
                    int iSignum = Long.signum(jRound);
                    jRound -= (long) iSignum;
                    int iMax2 = Math.max(0, Math.round(f6 * f) + iSignum);
                    ᛳᛱ r3 = r15.ᲇᛸᛵᛶ(r22.ᲇᛲᛲᛳ((!(r1 != null ? r1.ᲈᛵᲇᛶ : true) || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i4, true));
                    int i20 = r22.ᲇᛸᛵᛶ(r3);
                    int i21 = r22.ᛶᛴᛵᲁ(r3);
                    iArr[i19] = i20;
                    i18 += i20;
                    int iMax3 = Math.max(iMax, i21);
                    r30[i19] = r3;
                    iMax = iMax3;
                } else {
                    f = f4;
                }
                i19++;
                list2 = list;
                f4 = f;
            }
            i7 = (int) (((long) i18) + j4);
            int i22 = i3 - i12;
            if (i7 < 0) {
                i7 = 0;
            }
            if (i7 > i22) {
                i7 = i22;
            }
        }
        int i23 = i7 + i12;
        if (i23 < 0) {
            i23 = 0;
        }
        int iMax4 = Math.max(i23, i);
        int iMax5 = Math.max(iMax, Math.max(i2, 0));
        int[] iArr2 = new int[i6];
        r22.ᛸᛲᛵᲁ(iMax4, r28, iArr, iArr2);
        return r22.ᲈᛵᲇᛶ(r30, r28, iArr2, iMax4, iMax5);
    }

    public static final String ᲁᲈᛳᛸ(long j) {
        String str;
        if (j <= -999500000) {
            str = ((j - 500000000) / 1000000000) + " s ";
        } else if (j <= -999500) {
            str = ((j - 500000) / 1000000) + " ms";
        } else if (j <= 0) {
            str = ((j - 500) / 1000) + " µs";
        } else if (j < 999500) {
            str = ((j + 500) / 1000) + " µs";
        } else if (j < 999500000) {
            str = ((j + 500000) / 1000000) + " ms";
        } else {
            str = ((j + 500000000) / 1000000000) + " s ";
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
    }

    public static final boolean ᲁᲈᲁᛶ(ᛶᛴᛱᛸ r10, long j) {
        if (!r10.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            return false;
        }
        ᛲᲁᲇᛲ r0 = (ᛲᲁᲇᛲ) ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r10).ᛶᲈᛸ.ᲁᲈᲁᛶ;
        if (!r0.ᲀᛱᛶ.ᲁᛵᲀᛵ) {
            return false;
        }
        long j2 = r0.ᛶᛶᛴᛶ(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        long j3 = r10.ᛸᛴᲈᛳ;
        float f = ((int) (j3 >> 32)) + fIntBitsToFloat;
        float f2 = ((int) (j3 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f2;
    }

    public static final void ᲇᛲᛲᛳ(View view) {
        ᲈᛴᛳᛲ r3 = ᛶᛵᲈ.ᲁᛵᲀᛵ(new ᛸᲀᲈᛱ(view, null));
        while (r3.hasNext()) {
            ArrayList arrayList = ᛶᛲᲁᲀ((View) r3.next()).ᛶᛴᛵᲁ;
            for (int i = ᛸᲁᛴᛵ.ᛵᛷᛶ(arrayList); -1 < i; i--) {
                ((ᲈᲈᲀᲁ) arrayList.get(i)).ᛶᛴᛵᲁ.ᛴᛱᛲᛵ();
            }
        }
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
  (r0v0 int) from 0x0007: SWITCH (r0v0 int)
 case -1811142716: goto B:96:0x0104
 case -1811142715: goto B:92:0x00f9
 case -1811142714: goto B:88:0x00ee
 case -1811142713: goto B:84:0x00e3
 case -1811142712: goto B:80:0x00d8
 case -1811142711: goto B:76:0x00cd
 case -1811142710: goto B:72:0x00c2
 case -1811142709: goto B:68:0x00b7
 case -1811142708: goto B:64:0x00ac
 case -1811142707: goto B:60:0x00a1
 default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
  (r0v0 int) from 0x000a: SWITCH (r0v0 int)
 case -1811142685: goto B:56:0x0096
 case -1811142684: goto B:52:0x008b
 case -1811142683: goto B:48:0x0080
 default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
  (r0v0 int) from 0x000d: SWITCH (r0v0 int)
 case 80123371: goto B:44:0x0075
 case 80123372: goto B:40:0x006a
 case 80123373: goto B:36:0x005f
 case 80123374: goto B:32:0x0054
 case 80123375: goto B:28:0x0049
 case 80123376: goto B:24:0x003e
 case 80123377: goto B:20:0x0033
 case 80123378: goto B:16:0x0028
 case 80123379: goto B:12:0x001d
 case 80123380: goto B:8:0x0012
 default: goto B:331:? A[RegionRef:SW:6] (LINE:14)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String ᲇᛸᛵᛶ(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "kotlin.Double.Companion";
            case "java.lang.Integer":
                return "kotlin.Int";
            case "java.lang.Cloneable":
                return "kotlin.Cloneable";
            case "java.lang.annotation.Annotation":
                return "kotlin.Annotation";
            case "java.lang.Comparable":
                return "kotlin.Comparable";
            case "java.util.Map":
                return "kotlin.collections.Map";
            case "java.util.Set":
                return "kotlin.collections.Set";
            case "double":
                return "kotlin.Double";
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "kotlin.Byte.Companion";
            case "java.lang.CharSequence":
                return "kotlin.CharSequence";
            case "java.util.Collection":
                return "kotlin.collections.Collection";
            case "java.lang.Float":
                return "kotlin.Float";
            case "java.lang.Short":
                return "kotlin.Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "kotlin.Char.Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "kotlin.Long.Companion";
            case "java.util.Map$Entry":
                return "kotlin.collections.Map.Entry";
            case "int":
                return "kotlin.Int";
            case "byte":
                return "kotlin.Byte";
            case "char":
                return "kotlin.Char";
            case "long":
                return "kotlin.Long";
            case "boolean":
                return "kotlin.Boolean";
            case "java.util.List":
                return "kotlin.collections.List";
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "kotlin.Short.Companion";
            case "float":
                return "kotlin.Float";
            case "short":
                return "kotlin.Short";
            case "java.lang.Character":
                return "kotlin.Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "kotlin.Enum.Companion";
            case "java.lang.Boolean":
                return "kotlin.Boolean";
            case "java.lang.Byte":
                return "kotlin.Byte";
            case "java.lang.Enum":
                return "kotlin.Enum";
            case "java.lang.Long":
                return "kotlin.Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "kotlin.Float.Companion";
            case "java.util.Iterator":
                return "kotlin.collections.Iterator";
            case "java.util.ListIterator":
                return "kotlin.collections.ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "kotlin.String.Companion";
            case "java.lang.Double":
                return "kotlin.Double";
            case "java.lang.Number":
                return "kotlin.Number";
            case "java.lang.Object":
                return "kotlin.Any";
            case "java.lang.String":
                return "kotlin.String";
            case "java.lang.Iterable":
                return "kotlin.collections.Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "kotlin.Boolean.Companion";
            case "java.lang.Throwable":
                return "kotlin.Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "kotlin.Int.Companion";
            default:
                switch (str) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (str) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (str) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static final Object ᲇᲀᛴᛸ(Object obj) {
        ᲀᛲᛵᛸ r0 = obj instanceof ᲀᛲᛵᛸ ? (ᲀᛲᛵᛸ) obj : null;
        return r0 != null ? r0.ᛶᛴᛵᲁ : obj;
    }

    public static String ᲇᲈᛱᛵ(String str, String str2, Iterable iterable) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(it.next());
        sb.append(str2);
        while (it.hasNext()) {
            sb.append(str);
            sb.append(str2);
            sb.append(it.next());
            sb.append(str2);
        }
        return sb.toString();
    }

    public static final void ᲇᲈᛷᲈ(Object[] objArr, int i, int i2) {
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    public static double ᲈᛴᛱᲇ(double d, double d2) {
        double d3 = (d + 16.0d) / 116.0d;
        double d4 = d3 * d3 * d3;
        if (d4 <= 0.008856451679035631d) {
            d4 = ((d3 * 116.0d) - 16.0d) / 903.2962962962963d;
        }
        double d5 = d4 * 100.0d;
        double d6 = (d2 + 16.0d) / 116.0d;
        double d7 = d6 * d6 * d6;
        if (d7 <= 0.008856451679035631d) {
            d7 = ((116.0d * d6) - 16.0d) / 903.2962962962963d;
        }
        return ᛶᛱᛳᛸ(d5, d7 * 100.0d);
    }

    public static final int ᲈᛵᲇᛶ(long[] jArr, int i, long j) {
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    public static void ᲈᛶᛱᛳ(CharSequence charSequence, String str) {
        if (charSequence == null || charSequence.length() == 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(str);
        }
    }
}

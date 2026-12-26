package yyds;

import android.content.Context;
import android.view.LayoutInflater;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract /* synthetic */ class ᲁᛸᛵᛴ {
    public static final /* synthetic */ int[] ᛶᛴᛵᲁ = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14};

    public static String ᛲᛲᛸᲈ(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static ᲇᲀᛲᛲ ᛲᛴᲁᛷ(long j) {
        ᲇᲀᛲᛲ r0 = new ᲇᲀᛲᛲ();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
        return r0;
    }

    public static /* synthetic */ int[] ᛳᲈᲁᛲ(int i) {
        int[] iArr = new int[i];
        System.arraycopy(ᛶᛴᛵᲁ, 0, iArr, 0, i);
        return iArr;
    }

    public static String ᛴᛱᛲᛵ(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static void ᛵᛷᛶ(String str, String str2, LinkedHashSet linkedHashSet) {
        linkedHashSet.add(new ᲇᲀᛶᛲ(str, str2));
    }

    public static /* synthetic */ String ᛵᲇᛴᲇ(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String ᛶᛱᛳᛸ(int i) {
        if (i == 1) {
            return "LOCAL";
        }
        if (i == 2) {
            return "REMOTE";
        }
        if (i == 3) {
            return "DATA_DISK_CACHE";
        }
        if (i != 4) {
            return i != 5 ? "null" : "MEMORY_CACHE";
        }
        return "RESOURCE_DISK_CACHE";
    }

    public static StringBuilder ᛶᛲᲁᲀ(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static /* synthetic */ int ᛶᛴᛵᲁ(int i, int i2) {
        if (i == 0 || i2 == 0) {
            throw null;
        }
        return i - i2;
    }

    public static String ᛷᲈᛸᲀ(StringBuilder sb, boolean z, char c) {
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    public static LayoutInflater ᛸᛲᛵᲁ(ᛴᲁᲀᛱ r0, Context context, Context context2) {
        r0.getClass();
        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
        return ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context2);
    }

    public static String ᛸᛳᛱᛷ(StringBuilder sb, long j, char c) {
        sb.append(j);
        sb.append(c);
        return sb.toString();
    }

    public static void ᛸᛳᛶᲁ(StringBuilder sb, WeakReference weakReference, long j) {
        sb.append(weakReference);
        sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j));
    }

    public static /* synthetic */ int ᛸᛴᲈᛳ(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static String ᲀᛵᛵᲁ(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static ᲀᛸᛳᲀ ᲁᛱᲇᛳ(String str) {
        ᛶᛵᲈᛵ.ᲇᛲᛲᛳ(str);
        return new ᲀᛸᛳᲀ();
    }

    public static void ᲁᛵᲀᛵ(ᛶᛳᲇᛵ r0, long j, long j2) {
        r0.getClass();
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
    }

    public static String ᲁᲈᛳᛸ(Object[] objArr, int i, String str, long j) {
        String str2 = String.format(str, Arrays.copyOf(objArr, i));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
        return str2;
    }

    public static String ᲁᲈᲁᛶ(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static int ᲇᛲᛲᛳ(long j, String str, long j2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
        return str.length();
    }

    public static String ᲇᛸᛵᛶ(long j, String str, long j2) {
        String strConcat = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j).concat(str);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j2);
        return strConcat;
    }

    public static /* synthetic */ void ᲇᲈᛱᛵ(Object obj) {
        if (obj == null) {
            return;
        }
        ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
    }

    public static /* synthetic */ String ᲇᲈᛷᲈ(int i) {
        switch (i) {
            case 1:
                return "INITIALIZE";
            case 2:
                return "RESOURCE_CACHE";
            case 3:
                return "DATA_CACHE";
            case 4:
                return "SOURCE";
            case 5:
                return "ENCODE";
            case 6:
                return "FINISHED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String ᲈᛴᛱᲇ(int i) {
        if (i == 1) {
            return "SUSPEND";
        }
        if (i != 2) {
            return i != 3 ? "null" : "DROP_LATEST";
        }
        return "DROP_OLDEST";
    }

    public static int ᲈᛵᲇᛶ(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void ᲈᛶᛱᛳ(ᛷᛱᲁᛵ r5) throws Exception {
        boolean zIsTerminated;
        if (r5 instanceof AutoCloseable) {
            r5.close();
            return;
        }
        if (!(r5 instanceof ExecutorService)) {
            ᛶᲀᲁᛲ.ᲈᛶᛱᛳ();
            return;
        }
        ExecutorService executorService = (ExecutorService) r5;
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

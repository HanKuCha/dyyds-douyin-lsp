package yyds;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛱᛴᛲ {
    public final ᲈᲇᛱᲁ ᛶᛴᛵᲁ;
    public static final ᲈᲇᛱᲈ ᲈᛵᲇᛶ = new ᲈᲇᛱᲈ(Arrays.copyOf(new byte[]{42}, 1));
    public static final List ᲇᛲᛲᛳ = Collections.singletonList("*");
    public static final ᛲᛱᛴᛲ ᛸᛲᛵᲁ = new ᛲᛱᛴᛲ(new ᲈᲇᛱᲁ((byte) 1));

    public ᛲᛱᛴᛲ(ᲈᲇᛱᲁ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public static List ᲈᛵᲇᛶ(String str) {
        List list = ᛷᛶᲈᛳ.ᛱᲀᛲᲀ(str, new char[]{'.'});
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲈᛴᛱᛵ.ᛶᛵᛵᛷ(list), "") ? ᲈᛴᛱᛵ.ᲇᛳᛸᛱ(list) : list;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    public final String ᛶᛴᛵᲁ(String str) {
        String str2;
        String str3;
        String str4;
        List list;
        List list2;
        int size;
        int size2;
        List list3 = ᲈᛵᲇᛶ(IDN.toUnicode(str));
        ᲈᲇᛱᲁ r11 = this.ᛶᛴᛵᲁ;
        AtomicBoolean atomicBoolean = (AtomicBoolean) r11.ᛲᛲᛸᲈ;
        if (atomicBoolean.get() || !atomicBoolean.compareAndSet(false, true)) {
            try {
                ((CountDownLatch) r11.ᲁᲈᲁᛶ).await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        try {
                            r11.ᛴᛱᛲᛵ();
                            break;
                        } catch (IOException e) {
                            r11.ᛷᲈᛸᲀ = e;
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    }
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (((ᲈᲇᛱᲈ) r11.ᛸᛳᛱᛷ) == null) {
            StringBuilder sb = new StringBuilder("Unable to load ");
            sb.append(r11.ᲁᲈᛳᛸ);
            sb.append(" resource.");
            IllegalStateException illegalStateException = new IllegalStateException(sb.toString());
            illegalStateException.initCause((IOException) r11.ᛷᲈᛸᲀ);
            throw illegalStateException;
        }
        int size3 = list3.size();
        ᲈᲇᛱᲈ[] r2 = new ᲈᲇᛱᲈ[size3];
        for (int i = 0; i < size3; i++) {
            String str5 = (String) list3.get(i);
            ᲈᲇᛱᲈ r7 = new ᲈᲇᛱᲈ(str5.getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ));
            r7.ᲁᲈᲁᛶ = str5;
            r2[i] = r7;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                str2 = null;
                break;
            }
            ᲈᲇᛱᲈ r8 = (ᲈᲇᛱᲈ) r11.ᛸᛳᛱᛷ;
            if (r8 == null) {
                r8 = null;
            }
            str2 = ᛸᛴᛷᛷ.ᲇᛲᛲᛳ(r8, r2, i2);
            if (str2 != null) {
                break;
            }
            i2++;
        }
        if (size3 <= 1) {
            str3 = null;
            break;
        }
        ᲈᲇᛱᲈ[] r5 = (ᲈᲇᛱᲈ[]) r2.clone();
        int length = r5.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str3 = null;
                break;
            }
            r5[i3] = ᲈᛵᲇᛶ;
            ᲈᲇᛱᲈ r10 = (ᲈᲇᛱᲈ) r11.ᛸᛳᛱᛷ;
            if (r10 == null) {
                r10 = null;
            }
            str3 = ᛸᛴᛷᛷ.ᲇᛲᛲᛳ(r10, r5, i3);
            if (str3 != null) {
                break;
            }
            i3++;
        }
        if (str3 == null) {
            str4 = null;
            break;
        }
        int i4 = size3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                str4 = null;
                break;
            }
            ᲈᲇᛱᲈ r9 = (ᲈᲇᛱᲈ) r11.ᲀᛵᛵᲁ;
            if (r9 == null) {
                r9 = null;
            }
            str4 = ᛸᛴᛷᛷ.ᲇᛲᛲᛳ(r9, r2, i5);
            if (str4 != null) {
                break;
            }
            i5++;
        }
        if (str4 != null) {
            list2 = ᛷᛶᲈᛳ.ᛱᲀᛲᲀ("!".concat(str4), new char[]{'.'});
        } else {
            List list4 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
            if (str2 != null) {
                list = ᛷᛶᲈᛳ.ᛱᲀᛲᲀ(str2, new char[]{'.'});
            } else if (str3 == null) {
                list2 = ᲇᛲᛲᛳ;
            } else {
                list = list4;
            }
            if (str3 != null) {
                list4 = ᛷᛶᲈᛳ.ᛱᲀᛲᲀ(str3, new char[]{'.'});
            }
            list2 = list.size() > list4.size() ? list : list4;
        }
        if (list3.size() == list2.size() && ((String) list2.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) list2.get(0)).charAt(0) == '!') {
            size = list3.size();
            size2 = list2.size();
        } else {
            size = list3.size();
            size2 = list2.size() + 1;
        }
        int i6 = size - size2;
        ᲁᛳᛷᛲ r12 = new ᛵᛴᛲᛷ(ᲈᛵᲇᛶ(str), (byte) 1);
        if (i6 < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("Requested element count ", i6, " is less than zero."));
            return null;
        }
        if (i6 != 0) {
            r12 = r12 instanceof ᛸᛱᛴᛱ ? ((ᛸᛱᛴᛱ) r12).ᲈᛵᲇᛶ(i6) : new ᛷᛸᛴᛲ(r12, i6);
        }
        return ᲇᛸᛴᲇ.ᛶᛷᛷᛶ(r12, ".");
    }
}

package yyds;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛲᲀᲇ implements Closeable {
    public static final Logger ᛸᛳᛱᛷ = Logger.getLogger(ᛴᛴᲁᛳ.class.getName());
    public final ᛵᲈᲇᛸ ᛲᛲᛸᲈ;
    public final ᲁᛴᛸᛳ ᛴᛱᛲᛵ;
    public final ᲀᛳᛶᛴ ᲁᲈᲁᛶ;

    public ᛶᛲᲀᲇ(ᲁᛴᛸᛳ r2) {
        this.ᛴᛱᛲᛵ = r2;
        ᛵᲈᲇᛸ r0 = new ᛵᲈᲇᛸ(r2);
        this.ᛲᛲᛸᲈ = r0;
        this.ᲁᲈᲁᛶ = new ᲀᛳᛶᛴ(r0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.ᛴᛱᛲᛵ.close();
    }

    public final void ᛴᛱᛲᛵ(ᲈᲁᲇᲀ r4, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ();
            byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int i5 = this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ() & Integer.MAX_VALUE;
        List list = ᛸᛲᛵᲁ(ᛳᛴᛱᛸ.ᛵᛷᛶ(i - 4, i2, i4), i4, i2, i3);
        ᲁᛵᲈᛶ r5 = r4.ᛲᛲᛸᲈ;
        synchronized (r5) {
            if (r5.ᛱᛸᛷᛸ.contains(Integer.valueOf(i5))) {
                r5.ᲁᛱᲇᛳ(i5, 2);
                return;
            }
            r5.ᛱᛸᛷᛸ.add(Integer.valueOf(i5));
            ᛵᛲᛳᛵ.ᲈᛵᲇᛶ(r5.ᲁᛱᲇᛳ, r5.ᲁᲈᲁᛶ + '[' + i5 + "] onRequest", new ᲀᛸᛵᛱ(r5, i5, list));
        }
    }

    public final List ᛸᛲᛵᲁ(int i, int i2, int i3, int i4) throws IOException {
        ᛵᲈᲇᛸ r0 = this.ᛲᛲᛸᲈ;
        r0.ᛸᛳᛱᛷ = i;
        r0.ᲀᛵᛵᲁ = i2;
        r0.ᛲᛲᛸᲈ = i3;
        r0.ᲁᲈᲁᛶ = i4;
        ᲀᛳᛶᛴ r2 = this.ᲁᲈᲁᛶ;
        ᲁᛴᛸᛳ r3 = r2.ᛸᛲᛵᲁ;
        while (!r3.ᲈᛵᲇᛶ()) {
            byte b = r3.ᛸᛲᛵᲁ();
            byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
            int i5 = b & 255;
            if (i5 == 128) {
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int i6 = r2.ᛴᛱᛲᛵ(i5, 127);
                int i7 = i6 - 1;
                if (i7 >= 0) {
                    ᲇᛷᲇᛸ[] r1 = ᛲᛵᲁᲇ.ᛶᛴᛵᲁ;
                    if (i7 <= r1.length - 1) {
                        r2.ᛶᛴᛵᲁ(r1[i7]);
                    }
                }
                int length = r2.ᛴᛱᛲᛵ + 1 + (i7 - ᛲᛵᲁᲇ.ᛶᛴᛵᲁ.length);
                if (length >= 0) {
                    ᲇᛷᲇᛸ[] r5 = r2.ᲇᛸᛵᛶ;
                    if (length < r5.length) {
                        r2.ᛶᛴᛵᲁ(r5[length]);
                    }
                }
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i6, "Header index too large "));
                return null;
            }
            if (i5 == 64) {
                ᲇᛷᲇᛸ[] r4 = ᛲᛵᲁᲇ.ᛶᛴᛵᲁ;
                ᲈᲇᛱᲈ r6 = r2.ᲇᛸᛵᛶ();
                ᛲᛵᲁᲇ.ᛶᛴᛵᲁ(r6);
                r2.ᛸᛲᛵᲁ(new ᲇᛷᲇᛸ(r6, r2.ᲇᛸᛵᛶ()));
            } else if ((b & 64) == 64) {
                r2.ᛸᛲᛵᲁ(new ᲇᛷᲇᛸ(r2.ᲇᛲᛲᛳ(r2.ᛴᛱᛲᛵ(i5, 63) - 1), r2.ᲇᛸᛵᛶ()));
            } else if ((b & 32) == 32) {
                int i8 = r2.ᛴᛱᛲᛵ(i5, 31);
                r2.ᛶᛴᛵᲁ = i8;
                if (i8 < 0 || i8 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + r2.ᛶᛴᛵᲁ);
                }
                int i9 = r2.ᲁᲈᲁᛶ;
                if (i8 < i9) {
                    if (i8 == 0) {
                        ᲁᲇᲁᲈ.ᛳᛱᲈᛳ(r2.ᲇᛸᛵᛶ);
                        r2.ᛴᛱᛲᛵ = r2.ᲇᛸᛵᛶ.length - 1;
                        r2.ᛲᛲᛸᲈ = 0;
                        r2.ᲁᲈᲁᛶ = 0;
                    } else {
                        r2.ᲈᛵᲇᛶ(i9 - i8);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                ᲇᛷᲇᛸ[] r7 = ᛲᛵᲁᲇ.ᛶᛴᛵᲁ;
                ᲈᲇᛱᲈ r8 = r2.ᲇᛸᛵᛶ();
                ᛲᛵᲁᲇ.ᛶᛴᛵᲁ(r8);
                r2.ᛶᛴᛵᲁ(new ᲇᛷᲇᛸ(r8, r2.ᲇᛸᛵᛶ()));
            } else {
                r2.ᛶᛴᛵᲁ(new ᲇᛷᲇᛸ(r2.ᲇᛲᛲᛳ(r2.ᛴᛱᛲᛵ(i5, 15) - 1), r2.ᲇᛸᛵᛶ()));
            }
        }
        ArrayList arrayList = r2.ᲈᛵᲇᛶ;
        List list = ᲈᛴᛱᛵ.ᛵᲈᛲᛴ(arrayList);
        arrayList.clear();
        r2.ᲇᛲᛲᛳ = 0L;
        return list;
    }

    public final void ᲇᛲᛲᛳ(ᲈᲁᲇᲀ r17, int i, int i2, final int i3) throws IOException {
        int i4;
        boolean z;
        boolean z2;
        if (i3 == 0) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        final boolean z3 = true;
        if ((i2 & 1) == 0) {
            z3 = false;
        }
        if ((i2 & 32) != 0) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ();
            byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        final int i5 = ᛳᛴᛱᛸ.ᛵᛷᛶ(i, i2, i4);
        ᲁᛴᛸᛳ r8 = this.ᛴᛱᛲᛵ;
        final ᲁᛵᲈᛶ r9 = r17.ᛲᛲᛸᲈ;
        if (i3 != 0 && (i3 & 1) == 0) {
            final ᲀᛷᛴᛴ r4 = new ᲀᛷᛴᛴ();
            long j = i5;
            r8.ᲇᲈᛱᛵ(j);
            r8.ᲈᛶᛱᛳ(j, r4);
            ᛵᛲᛳᛵ.ᲈᛵᲇᛶ(r9.ᲁᛱᲇᛳ, r9.ᲁᲈᲁᛶ + '[' + i3 + "] onData", new ᛷᛲᲁᛶ(i3, r4, i5, z3) { // from class: yyds.ᛵᛱᛵᛵ
                public final /* synthetic */ int ᛲᛲᛸᲈ;
                public final /* synthetic */ int ᛸᛳᛱᛷ;
                public final /* synthetic */ ᲀᛷᛴᛴ ᲁᲈᲁᛶ;

                @Override // yyds.ᛷᛲᲁᛶ
                public final Object ᲈᛵᲇᛶ() {
                    ᲁᛵᲈᛶ r0 = this.ᛴᛱᛲᛵ;
                    int i6 = this.ᛲᛲᛸᲈ;
                    ᲀᛷᛴᛴ r2 = this.ᲁᲈᲁᛶ;
                    int i7 = this.ᛸᛳᛱᛷ;
                    try {
                        r0.ᲇᲈᛱᛵ.getClass();
                        r2.ᛸᛴᲈᛳ(i7);
                        r0.ᲁᛵᛵᛶ.ᲁᛱᲇᛳ(i6, 9);
                        synchronized (r0) {
                            r0.ᛱᛸᛷᛸ.remove(Integer.valueOf(i6));
                        }
                    } catch (IOException unused) {
                    }
                    return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                }
            });
        } else {
            ᛸᛱᲇᛵ r10 = r9.ᲇᛲᛲᛳ(i3);
            if (r10 == null) {
                r17.ᛲᛲᛸᲈ.ᲁᛱᲇᛳ(i3, 2);
                long j2 = i5;
                r17.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ(j2);
                r8.ᛵᛷᛶ(j2);
            } else {
                TimeZone timeZone = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
                ᲇᛲᛴᛲ r1 = r10.ᛶᛲᲁᲀ;
                long j3 = i5;
                r1.getClass();
                long j4 = j3;
                while (true) {
                    ᛸᛱᲇᛵ r15 = r1.ᛷᲈᛸᲀ;
                    if (j4 <= 0) {
                        TimeZone timeZone2 = ᲀᛶᛱᛵ.ᛶᛴᛵᲁ;
                        r15.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ(j3);
                        r1.ᛷᲈᛸᲀ.ᛲᛲᛸᲈ.ᛵᲇᛴᲇ.getClass();
                        break;
                    }
                    synchronized (r15) {
                        z = r1.ᛲᛲᛸᲈ;
                        z2 = r1.ᛸᛳᛱᛷ.ᛲᛲᛸᲈ + j4 > r1.ᛴᛱᛲᛵ;
                    }
                    if (z2) {
                        r8.ᛵᛷᛶ(j4);
                        r1.ᛷᲈᛸᲀ.ᲇᛸᛵᛶ(4);
                        break;
                    }
                    if (z) {
                        r8.ᛵᛷᛶ(j4);
                        break;
                    }
                    long j5 = r8.ᲈᛶᛱᛳ(j4, r1.ᲁᲈᲁᛶ);
                    if (j5 == -1) {
                        throw new EOFException();
                    }
                    j4 -= j5;
                    ᛸᛱᲇᛵ r5 = r1.ᛷᲈᛸᲀ;
                    synchronized (r5) {
                        if (r1.ᲀᛵᛵᲁ) {
                            ᲀᛷᛴᛴ r6 = r1.ᲁᲈᲁᛶ;
                            r6.ᛸᛴᲈᛳ(r6.ᛲᛲᛸᲈ);
                        } else {
                            ᲀᛷᛴᛴ r7 = r1.ᛸᛳᛱᛷ;
                            boolean z4 = r7.ᛲᛲᛸᲈ == 0;
                            r7.ᲇᛵᲀᛷ(r1.ᲁᲈᲁᛶ);
                            if (z4) {
                                r5.notifyAll();
                            }
                        }
                    }
                }
                if (z3) {
                    r10.ᲀᛵᛵᲁ(ᛱᛳᛸᲈ.ᛲᛲᛸᲈ, true);
                }
            }
        }
        this.ᛴᛱᛲᛵ.ᛵᛷᛶ(i4);
    }

    public final void ᲇᛸᛵᛶ(ᲈᲁᲇᲀ r10, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte b = this.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ();
            byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            ᲁᛴᛸᛳ r3 = this.ᛴᛱᛲᛵ;
            r3.ᛴᛱᛲᛵ();
            r3.ᛸᛲᛵᲁ();
            byte[] bArr2 = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
            i -= 5;
        }
        List list = ᛸᛲᛵᲁ(ᛳᛴᛱᛸ.ᛵᛷᛶ(i, i2, i4), i4, i2, i3);
        ᲁᛵᲈᛶ r5 = r10.ᛲᛲᛸᲈ;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            ᛵᛲᛳᛵ.ᲈᛵᲇᛶ(r5.ᲁᛱᲇᛳ, r5.ᲁᲈᲁᛶ + '[' + i3 + "] onHeaders", new ᲀᛸᛵᛱ(r5, i3, list, z2));
            return;
        }
        synchronized (r5) {
            ᛸᛱᲇᛵ r11 = r5.ᲇᛲᛲᛳ(i3);
            if (r11 != null) {
                r11.ᲀᛵᛵᲁ(ᲀᛶᛱᛵ.ᲁᲈᲁᛶ(list), z2);
                return;
            }
            if (!r5.ᛷᲈᛸᲀ && i3 > r5.ᛸᛳᛱᛷ && i3 % 2 != r5.ᲀᛵᛵᲁ % 2) {
                ᛸᛱᲇᛵ r4 = new ᛸᛱᲇᛵ(i3, r5, false, z2, ᲀᛶᛱᛵ.ᲁᲈᲁᛶ(list));
                r5.ᛸᛳᛱᛷ = i3;
                r5.ᛲᛲᛸᲈ.put(Integer.valueOf(i3), r4);
                ᛵᛲᛳᛵ.ᲈᛵᲇᛶ(r5.ᲁᲈᛳᛸ.ᛸᛲᛵᲁ(), r5.ᲁᲈᲁᛶ + '[' + i3 + "] onStream", new ᲀᛶᛱᲀ((Object) r5, (Object) r4, (byte) 9));
            }
        }
    }

    public final boolean ᲈᛵᲇᛶ(boolean z, ᲈᲁᲇᲀ r15) throws Exception {
        int i;
        int i2;
        int i3;
        Object[] array;
        try {
            this.ᛴᛱᛲᛵ.ᲇᲈᛱᛵ(9L);
            int i4 = ᛷᲇᛱᛳ.ᲁᲈᛳᛸ(this.ᛴᛱᛲᛵ);
            if (i4 > 16384) {
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i4, "FRAME_SIZE_ERROR: "));
                return false;
            }
            int i5 = this.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ() & 255;
            byte b = this.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ();
            int i6 = b & 255;
            int i7 = this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ();
            int i8 = Integer.MAX_VALUE & i7;
            if (i5 != 8) {
                Logger logger = ᛸᛳᛱᛷ;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(ᛴᛴᲁᛳ.ᲈᛵᲇᛶ(true, i8, i4, i5, i6));
                }
            }
            if (z && i5 != 4) {
                ᛶᲀᲁᛲ.ᛵᛷᛶ(ᛴᛴᲁᛳ.ᛶᛴᛵᲁ(i5), "Expected a SETTINGS frame but was ");
                return false;
            }
            switch (i5) {
                case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                    ᲇᛲᛲᛳ(r15, i4, i6, i8);
                    return true;
                case 1:
                    ᲇᛸᛵᛶ(r15, i4, i6, i8);
                    return true;
                case 2:
                    if (i4 != 5) {
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("TYPE_PRIORITY length: ", i4, " != 5"));
                        return false;
                    }
                    if (i8 == 0) {
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("TYPE_PRIORITY streamId == 0");
                        return false;
                    }
                    ᲁᛴᛸᛳ r13 = this.ᛴᛱᛲᛵ;
                    r13.ᛴᛱᛲᛵ();
                    r13.ᛸᛲᛵᲁ();
                    return true;
                case 3:
                    if (i4 != 4) {
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᲁᛱᲇᛳ("TYPE_RST_STREAM length: ", i4, " != 4"));
                        return false;
                    }
                    if (i8 == 0) {
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("TYPE_RST_STREAM streamId == 0");
                        return false;
                    }
                    int i9 = this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ();
                    int[] iArr = ᲁᛸᛵᛴ.ᛳᲈᲁᛲ(14);
                    int length = iArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 < length) {
                            i = iArr[i10];
                            if (ᲁᛴᛸᛱ.ᛴᛱᛲᛵ(i) != i9) {
                                i10++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    if (i == 0) {
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i9, "TYPE_RST_STREAM unexpected error code: "));
                        return false;
                    }
                    ᲁᛵᲈᛶ r14 = r15.ᛲᛲᛸᲈ;
                    if (i8 != 0 && (i7 & 1) == 0) {
                        ᛵᛲᛳᛵ.ᲈᛵᲇᛶ(r14.ᲁᛱᲇᛳ, r14.ᲁᲈᲁᛶ + '[' + i8 + "] onReset", new ᲀᛸᛵᛱ(r14, i8, i));
                        return true;
                    }
                    ᛸᛱᲇᛵ r16 = r14.ᛸᛲᛵᲁ(i8);
                    if (r16 != null) {
                        synchronized (r16) {
                            if (r16.ᛴᛱᛲᛵ() == 0) {
                                r16.ᛵᛷᛶ = i;
                                r16.notifyAll();
                            }
                            break;
                        }
                        return true;
                    }
                    return true;
                case 4:
                    ᲁᛴᛸᛳ r17 = this.ᛴᛱᛲᛵ;
                    if (i8 != 0) {
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("TYPE_SETTINGS streamId != 0");
                        return false;
                    }
                    if ((b & 1) != 0) {
                        if (i4 != 0) {
                            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("FRAME_SIZE_ERROR ack frame should be empty!");
                            return false;
                        }
                        return true;
                    }
                    if (i4 % 6 != 0) {
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i4, "TYPE_SETTINGS length % 6 != 0: "));
                        return false;
                    }
                    ᲁᛸᛲᲀ r18 = new ᲁᛸᛲᲀ();
                    ᲇᛳᲇᛸ r1 = ᛲᛸᛸᛲ.ᛵᲇᛴᲇ(ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(0, i4), 6);
                    int i11 = r1.ᛴᛱᛲᛵ;
                    int i12 = r1.ᛲᛲᛸᲈ;
                    int i13 = r1.ᲁᲈᲁᛶ;
                    if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                        while (true) {
                            short s = r17.ᲁᛱᲇᛳ();
                            byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
                            int i14 = s & 65535;
                            i2 = r17.ᛴᛱᛲᛵ();
                            if (i14 != 2) {
                                if (i14 != 4) {
                                    if (i14 == 5 && (i2 < 16384 || i2 > 16777215)) {
                                    }
                                } else if (i2 < 0) {
                                    ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    return false;
                                }
                            } else if (i2 != 0 && i2 != 1) {
                                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                return false;
                            }
                            r18.ᲈᛵᲇᛶ(i14, i2);
                            if (i11 != i12) {
                                i11 += i13;
                            }
                        }
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i2, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                        return false;
                    }
                    ᲁᛵᲈᛶ r19 = r15.ᛲᛲᛸᲈ;
                    ᛵᛲᛳᛵ.ᲈᛵᲇᛶ(r19.ᛶᛲᲁᲀ, ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(), r19.ᲁᲈᲁᛶ, " applyAndAckSettings"), new ᲀᛶᛱᲀ((Object) r15, (Object) r18, (byte) 10));
                    return true;
                case 5:
                    ᛴᛱᛲᛵ(r15, i4, i6, i8);
                    return true;
                case 6:
                    if (i4 != 8) {
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i4, "TYPE_PING length != 8: "));
                        return false;
                    }
                    if (i8 != 0) {
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("TYPE_PING streamId != 0");
                        return false;
                    }
                    int i15 = this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ();
                    int i16 = this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ();
                    i = (b & 1) != 0 ? 1 : 0;
                    ᲁᛵᲈᛶ r2 = r15.ᛲᛲᛸᲈ;
                    if (i == 0) {
                        ᛵᛲᛳᛵ.ᲈᛵᲇᛶ(r2.ᛶᛲᲁᲀ, ᲁᛸᛵᛴ.ᲀᛵᛵᲁ(new StringBuilder(), r15.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ, " ping"), new ᛸᲁᛳ(r15.ᛲᛲᛸᲈ, i15, i16, (byte) 1));
                        return true;
                    }
                    synchronized (r2) {
                        try {
                            if (i15 == 1) {
                                r2.ᛵᛷᛶ++;
                            } else if (i15 == 2) {
                                r2.ᲁᛵᲀᛵ++;
                            } else if (i15 == 3) {
                                r2.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                case 7:
                    if (i4 < 8) {
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i4, "TYPE_GOAWAY length < 8: "));
                        return false;
                    }
                    if (i8 != 0) {
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("TYPE_GOAWAY streamId != 0");
                        return false;
                    }
                    int i17 = this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ();
                    int i18 = this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ();
                    int i19 = i4 - 8;
                    int[] iArr2 = ᲁᛸᛵᛴ.ᛳᲈᲁᛲ(14);
                    int length2 = iArr2.length;
                    int i20 = 0;
                    while (true) {
                        if (i20 < length2) {
                            i3 = iArr2[i20];
                            if (ᲁᛴᛸᛱ.ᛴᛱᛲᛵ(i3) != i18) {
                                i20++;
                            }
                        } else {
                            i3 = 0;
                        }
                    }
                    if (i3 == 0) {
                        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i18, "TYPE_GOAWAY unexpected error code: "));
                        return false;
                    }
                    ᲈᲇᛱᲈ r110 = ᲈᲇᛱᲈ.ᛸᛳᛱᛷ;
                    if (i19 > 0) {
                        r110 = this.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ(i19);
                    }
                    r110.ᲈᛵᲇᛶ();
                    ᲁᛵᲈᛶ r111 = r15.ᛲᛲᛸᲈ;
                    synchronized (r111) {
                        array = r111.ᛲᛲᛸᲈ.values().toArray(new ᛸᛱᲇᛵ[0]);
                        r111.ᛷᲈᛸᲀ = true;
                    }
                    for (ᛸᛱᲇᛵ r3 : (ᛸᛱᲇᛵ[]) array) {
                        if (r3.ᛴᛱᛲᛵ > i17 && r3.ᛲᛲᛸᲈ()) {
                            synchronized (r3) {
                                if (r3.ᛴᛱᛲᛵ() == 0) {
                                    r3.ᛵᛷᛶ = 8;
                                    r3.notifyAll();
                                }
                                break;
                            }
                            r15.ᛲᛲᛸᲈ.ᛸᛲᛵᲁ(r3.ᛴᛱᛲᛵ);
                        }
                    }
                    return true;
                case 8:
                    try {
                        if (i4 != 4) {
                            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i4);
                        }
                        long j = ((long) this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ()) & 2147483647L;
                        if (j == 0) {
                            throw new IOException("windowSizeIncrement was 0");
                        }
                        Logger logger2 = ᛸᛳᛱᛷ;
                        if (logger2.isLoggable(Level.FINE)) {
                            logger2.fine(ᛴᛴᲁᛳ.ᲇᛲᛲᛳ(true, i8, i4, j));
                        }
                        ᲁᛵᲈᛶ r112 = r15.ᛲᛲᛸᲈ;
                        if (i8 == 0) {
                            synchronized (r112) {
                                r112.ᛳᲈᲁᛲ += j;
                                r112.notifyAll();
                            }
                            return true;
                        }
                        ᛸᛱᲇᛵ r113 = r112.ᲇᛲᛲᛳ(i8);
                        if (r113 != null) {
                            synchronized (r113) {
                                r113.ᲀᛵᛵᲁ += j;
                                if (j > 0) {
                                    r113.notifyAll();
                                }
                                break;
                            }
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        ᛸᛳᛱᛷ.fine(ᛴᛴᲁᛳ.ᲈᛵᲇᛶ(true, i8, i4, 8, i6));
                        throw e;
                    }
                default:
                    this.ᛴᛱᛲᛵ.ᛵᛷᛶ(i4);
                    return true;
            }
        } catch (EOFException unused) {
        }
    }
}

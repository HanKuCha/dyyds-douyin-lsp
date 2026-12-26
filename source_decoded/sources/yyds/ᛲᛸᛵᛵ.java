package yyds;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛸᛵᛵ implements ᲇᛷᲁᛴ {
    public static final byte[] ᛶᛴᛵᲁ = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    public static final byte[] ᲈᛵᲇᛶ = "MPF".getBytes(Charset.forName("UTF-8"));
    public static final int[] ᲇᛲᛲᛳ = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int ᛲᛲᛸᲈ(ᛴᲁᛷ r7, ᛶᛸᲀᲀ r8) {
        try {
            int i = r7.ᲀᛵᛵᲁ();
            if ((i & 65496) == 65496 || i == 19789 || i == 18761) {
                int i2 = ᲁᲈᛳᛸ(r7, 225);
                if (i2 != -1) {
                    byte[] bArr = (byte[]) r8.ᲇᛲᛲᛳ(byte[].class, i2);
                    try {
                        return ᛶᛲᲁᲀ(r7, bArr, i2);
                    } finally {
                        r8.ᛲᛲᛸᲈ(bArr);
                    }
                }
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                    return -1;
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + i);
                return -1;
            }
        } catch (ᲁᲈᛱᲀ unused) {
        }
        return -1;
    }

    public static int ᛶᛲᲁᲀ(ᛴᲁᛷ r13, byte[] bArr, int i) {
        ByteOrder byteOrder;
        int i2 = r13.ᛶᛲᲁᲀ(i, bArr);
        if (i2 != i) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + i2);
                return -1;
            }
        } else if (ᲀᛵᛵᲁ(i, bArr, ᛶᛴᛵᲁ)) {
            ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
            short s = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
            if (s != 18761) {
                if (s != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) s));
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            byteBuffer.order(byteOrder);
            int i3 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
            int i4 = i3 + 6;
            short s2 = byteBuffer.remaining() - i4 >= 2 ? byteBuffer.getShort(i4) : (short) -1;
            for (int i5 = 0; i5 < s2; i5++) {
                int i6 = (i5 * 12) + i3 + 8;
                short s3 = byteBuffer.remaining() - i6 >= 2 ? byteBuffer.getShort(i6) : (short) -1;
                if (s3 == 274) {
                    int i7 = i6 + 2;
                    short s4 = byteBuffer.remaining() - i7 >= 2 ? byteBuffer.getShort(i7) : (short) -1;
                    if (s4 >= 1 && s4 <= 12) {
                        int i8 = i6 + 4;
                        int i9 = byteBuffer.remaining() - i8 >= 4 ? byteBuffer.getInt(i8) : -1;
                        if (i9 >= 0) {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Got tagIndex=" + i5 + " tagType=" + ((int) s3) + " formatCode=" + ((int) s4) + " componentCount=" + i9);
                            }
                            int i10 = i9 + ᲇᛲᛲᛳ[s4];
                            if (i10 <= 4) {
                                int i11 = i6 + 8;
                                if (i11 >= 0 && i11 <= byteBuffer.remaining()) {
                                    if (i10 >= 0 && i10 + i11 <= byteBuffer.remaining()) {
                                        if (byteBuffer.remaining() - i11 >= 2) {
                                            return byteBuffer.getShort(i11);
                                        }
                                        return -1;
                                    }
                                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) s3));
                                    }
                                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i11 + " tagType=" + ((int) s3));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) s4));
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Negative tiff component count");
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) s4));
                    }
                }
            }
        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
        }
        return -1;
    }

    public static boolean ᛷᲈᛸᲀ(int i) {
        return i == 1751476579 || i == 1751476600 || i == 1751479907 || i == 1751479928 || i == 1835623985 || i == 1836279345;
    }

    public static boolean ᛸᛳᛱᛷ(ᛴᲁᛷ r8, ᛶᛸᲀᲀ r9) {
        boolean z;
        if (ᲁᲈᲁᛶ(r8) == ImageHeaderParser$ImageType.JPEG) {
            int i = ᲁᲈᛳᛸ(r8, 226);
            while (i > 0) {
                byte[] bArr = (byte[]) r9.ᲇᛲᛲᛳ(byte[].class, i);
                try {
                    int i2 = r8.ᛶᛲᲁᲀ(i, bArr);
                    if (i2 != i) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Unable to read APP2 segment data, length: " + i + ", actually read: " + i2);
                        }
                        z = false;
                    } else {
                        z = ᲀᛵᛵᲁ(i, bArr, ᲈᛵᲇᛶ);
                    }
                    r9.ᛲᛲᛸᲈ(bArr);
                    if (z) {
                        return true;
                    }
                    i = ᲁᲈᛳᛸ(r8, 226);
                } catch (Throwable th) {
                    r9.ᛲᛲᛸᲈ(bArr);
                    throw th;
                }
            }
            if (Log.isLoggable("DfltImageHeaderParser", 2)) {
                Log.v("DfltImageHeaderParser", "hasMpf: Failed to parse APP2 segment length, or no APP2 segment with MPF metadata not found");
            }
        }
        return false;
    }

    public static boolean ᲀᛵᛵᲁ(int i, byte[] bArr, byte[] bArr2) {
        boolean z = (bArr == null || bArr2 == null || i <= bArr2.length) ? false : true;
        if (z) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                if (bArr[i2] != bArr2[i2]) {
                    return false;
                }
            }
        }
        return z;
    }

    public static ImageHeaderParser$ImageType ᲁᛱᲇᛳ(ᛴᲁᛷ r8, int i) {
        if (((r8.ᲀᛵᛵᲁ() << 16) | r8.ᲀᛵᛵᲁ()) != 1718909296) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int i2 = (r8.ᲀᛵᛵᲁ() << 16) | r8.ᲀᛵᛵᲁ();
        if (i2 == 1635150195) {
            return ImageHeaderParser$ImageType.ANIMATED_AVIF;
        }
        int i3 = 0;
        boolean z = i2 == 1635150182;
        boolean z2 = ᛷᲈᛸᲀ(i2);
        r8.skip(4L);
        int i4 = i - 16;
        if (i4 % 4 == 0) {
            while (i3 < 5 && i4 > 0) {
                int i5 = (r8.ᲀᛵᛵᲁ() << 16) | r8.ᲀᛵᛵᲁ();
                if (i5 == 1635150195) {
                    return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                }
                if (i5 == 1635150182) {
                    z = true;
                } else if (ᛷᲈᛸᲀ(i5)) {
                    z2 = true;
                }
                i3++;
                i4 -= 4;
            }
        }
        if (z) {
            return ImageHeaderParser$ImageType.AVIF;
        }
        return z2 ? ImageHeaderParser$ImageType.HEIF : ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static int ᲁᲈᛳᛸ(ᛴᲁᛷ r9, int i) {
        short s;
        int i2;
        long j;
        long jSkip;
        do {
            short s2 = r9.ᛲᛲᛸᲈ();
            if (s2 == 255) {
                s = r9.ᛲᛲᛸᲈ();
                if (s != 218) {
                    if (s != 217) {
                        i2 = r9.ᲀᛵᛵᲁ() - 2;
                        if (s == i) {
                            return i2;
                        }
                        j = i2;
                        jSkip = r9.skip(j);
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Found MARKER_EOI in " + i + " segment");
                        return -1;
                    }
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) s2));
                return -1;
            }
            return -1;
        } while (jSkip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to skip enough data, type: " + ((int) s) + ", wanted to skip: " + i2 + ", but actually skipped: " + jSkip);
        }
        return -1;
    }

    public static ImageHeaderParser$ImageType ᲁᲈᲁᛶ(ᛴᲁᛷ r5) {
        try {
            int i = r5.ᲀᛵᛵᲁ();
            if (i == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int i2 = (i << 8) | r5.ᛲᛲᛸᲈ();
            if (i2 == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int i3 = (i2 << 8) | r5.ᛲᛲᛸᲈ();
            if (i3 == -1991225785) {
                r5.skip(21L);
                try {
                    return r5.ᛲᛲᛸᲈ() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (ᲁᲈᛱᲀ unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (i3 != 1380533830) {
                return ᲁᛱᲇᛳ(r5, i3);
            }
            r5.skip(4L);
            if (((r5.ᲀᛵᛵᲁ() << 16) | r5.ᲀᛵᛵᲁ()) != 1464156752) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int i4 = (r5.ᲀᛵᛵᲁ() << 16) | r5.ᲀᛵᛵᲁ();
            if ((i4 & (-256)) != 1448097792) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int i5 = i4 & 255;
            if (i5 != 88) {
                if (i5 != 76) {
                    return ImageHeaderParser$ImageType.WEBP;
                }
                r5.skip(4L);
                return (r5.ᛲᛲᛸᲈ() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            r5.skip(4L);
            short s = r5.ᛲᛲᛸᲈ();
            if ((s & 2) != 0) {
                return ImageHeaderParser$ImageType.ANIMATED_WEBP;
            }
            return (s & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
        } catch (ᲁᲈᛱᲀ unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    @Override // yyds.ᲇᛷᲁᛴ
    public final ImageHeaderParser$ImageType ᛴᛱᛲᛵ(InputStream inputStream) {
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(inputStream, "Argument must not be null");
        return ᲁᲈᲁᛶ(new ᛶᲀᛸᛱ(inputStream, (byte) 13));
    }

    @Override // yyds.ᲇᛷᲁᛴ
    public final ImageHeaderParser$ImageType ᛶᛴᛵᲁ(ByteBuffer byteBuffer) {
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(byteBuffer, "Argument must not be null");
        return ᲁᲈᲁᛶ(new ᛴᛱᛲᛳ(byteBuffer, (byte) 1));
    }

    @Override // yyds.ᲇᛷᲁᛴ
    public final int ᛸᛲᛵᲁ(ByteBuffer byteBuffer, ᛶᛸᲀᲀ r3) {
        ᛴᛱᛲᛳ r1 = new ᛴᛱᛲᛳ(byteBuffer, (byte) 1);
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r3, "Argument must not be null");
        return ᛲᛲᛸᲈ(r1, r3);
    }

    @Override // yyds.ᲇᛷᲁᛴ
    public final boolean ᲇᛲᛲᛳ(InputStream inputStream, ᛶᛸᲀᲀ r3) {
        ᛶᲀᛸᛱ r1 = new ᛶᲀᛸᛱ(inputStream, (byte) 13);
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r3, "Argument must not be null");
        return ᛸᛳᛱᛷ(r1, r3);
    }

    @Override // yyds.ᲇᛷᲁᛴ
    public final int ᲇᛸᛵᛶ(InputStream inputStream, ᛶᛸᲀᲀ r4) {
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(inputStream, "Argument must not be null");
        ᛶᲀᛸᛱ r2 = new ᛶᲀᛸᛱ(inputStream, (byte) 13);
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r4, "Argument must not be null");
        return ᛲᛲᛸᲈ(r2, r4);
    }

    @Override // yyds.ᲇᛷᲁᛴ
    public final boolean ᲈᛵᲇᛶ(ByteBuffer byteBuffer, ᛶᛸᲀᲀ r3) {
        ᛴᛱᛲᛳ r1 = new ᛴᛱᛲᛳ(byteBuffer, (byte) 1);
        ᲀᛵᛴᛶ.ᲀᛵᛵᲁ(r3, "Argument must not be null");
        return ᛸᛳᛱᛷ(r1, r3);
    }
}

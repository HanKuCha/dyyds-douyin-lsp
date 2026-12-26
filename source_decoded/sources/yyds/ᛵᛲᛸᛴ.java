package yyds;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛲᛸᛴ {
    private static final int ᛲᛲᛸᲈ = 16;
    private static final int ᛲᛴᲁᛷ = 1;
    private static final int ᛴᛱᛲᛵ = 12;
    private static final int ᛵᛷᛶ = 0;
    private static final SecureRandom ᛵᲇᛴᲇ;
    private static final AtomicLong ᛶᛱᛳᛸ;
    private static final int ᛶᛲᲁᲀ = 2;
    public static final ᛵᛲᛸᛴ ᛶᛴᛵᲁ;
    private static final int ᛷᲈᛸᲀ = 2;
    private static final int ᛸᛲᛵᲁ = 12;
    private static final int ᛸᛳᛱᛷ = 4096;
    private static final int ᛸᛳᛶᲁ = 6;
    private static final byte[] ᛸᛴᲈᛳ;
    private static final long ᲀᛵᛵᲁ = 120000;
    private static final int ᲁᛱᲇᛳ = 1;
    private static final int ᲁᛵᲀᛵ = 8;
    private static final int ᲁᲈᛳᛸ = 1;
    private static final int ᲁᲈᲁᛶ = 2097152;
    private static final int ᲇᛲᛲᛳ = 8;
    private static final int ᲇᛸᛵᛶ = 16;
    private static final int ᲇᲈᛱᛵ = 2;
    public static final int ᲇᲈᛷᲈ;
    private static final byte[] ᲈᛴᛱᲇ;
    private static final int ᲈᛵᲇᛶ = 68;
    private static final byte[] ᲈᛶᛱᛳ;

    static {
        ᛵᛲᛸᛴ r0 = new ᛵᛲᛸᛴ();
        ᛶᛴᛵᲁ = r0;
        ᲈᛶᛱᛳ = "DYL2".getBytes(ᛱᛶᛵᛷ.ᛸᛲᛵᲁ);
        ᛵᲇᛴᲇ = new SecureRandom();
        ᛸᛴᲈᛳ = r0.ᲀᛵᛵᲁ(8);
        ᲈᛴᛱᲇ = r0.ᲀᛵᛵᲁ(4);
        ᛶᛱᛳᛸ = new AtomicLong(1L);
        ᲇᲈᛷᲈ = 8;
    }

    private ᛵᛲᛸᛴ() {
    }

    private final byte[] ᛲᛲᛸᲈ(byte[] bArr, byte[] bArr2) {
        if (bArr.length < 84 || bArr.length > 2097236) {
            throw ᛷᲈᛸᲀ();
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, 0, ᲈᛵᲇᛶ).order(ByteOrder.BIG_ENDIAN);
        byte[] bArr3 = new byte[4];
        byteBufferOrder.get(bArr3);
        int i = byteBufferOrder.get() & 255;
        int i2 = byteBufferOrder.get() & 255;
        int i3 = byteBufferOrder.getShort() & 65535;
        byte[] bArr4 = new byte[8];
        byteBufferOrder.get(bArr4);
        int i4 = byteBufferOrder.getInt();
        long j = byteBufferOrder.getLong();
        byte[] bArr5 = new byte[16];
        byteBufferOrder.get(bArr5);
        long j2 = byteBufferOrder.getLong();
        byte[] bArr6 = new byte[12];
        byteBufferOrder.get(bArr6);
        int i5 = byteBufferOrder.getInt();
        byte[] bArrCopyOf = Arrays.copyOf(new byte[]{123, 69, -102, -75, -87, 49, -58, -100, 6, -27, -118, 9, -3, -64, -126, -5}, 8);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-621319103713280L);
        ᛷᲇᛱᛷ r8 = ᲇᲀᲀᲀ.ᛶᛴᛵᲁ();
        if (!MessageDigest.isEqual(bArr3, ᲈᛶᛱᛳ) || i != 2 || i2 != 2 || i3 != ᲈᛵᲇᛶ || !MessageDigest.isEqual(bArr4, bArrCopyOf) || i4 <= 0 || j <= 0 || i4 != r8.ᛶᛴᛵᲁ || j != r8.ᲈᛵᲇᛶ || !MessageDigest.isEqual(bArr5, bArr2) || i5 < 16 || i5 > 2097168 || bArr.length != ((long) i5) + 68) {
            throw ᛷᲈᛸᲀ();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j2 < 0 || j2 < jCurrentTimeMillis - ᲀᛵᛵᲁ || j2 > jCurrentTimeMillis + ᲀᛵᛵᲁ) {
            throw ᛷᲈᛸᲀ();
        }
        try {
            Cipher cipher = ᲇᛲᛲᛳ(2, bArr5, bArr6, 2, ᲁᲈᲁᛶ(i4, j));
            cipher.updateAAD(bArr, 0, ᲈᛵᲇᛶ);
            return cipher.doFinal(bArr, ᲈᛵᲇᛶ, i5);
        } catch (RuntimeException unused) {
            throw ᛷᲈᛸᲀ();
        } catch (GeneralSecurityException unused2) {
            throw ᛷᲈᛸᲀ();
        }
    }

    private final long ᛴᛱᛲᛵ() {
        AtomicLong atomicLong;
        long j;
        do {
            atomicLong = ᛶᛱᛳᛸ;
            j = atomicLong.get();
            if (j <= 0 || j == Long.MAX_VALUE) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("secure native loader sequence exhausted");
                return 0L;
            }
        } while (!atomicLong.compareAndSet(j, 1 + j));
        return j;
    }

    private final void ᛶᛲᲁᲀ(DataOutputStream dataOutputStream, byte[] bArr) throws IOException {
        dataOutputStream.writeByte(ᛸᛳᛶᲁ);
        dataOutputStream.writeInt(bArr.length);
        dataOutputStream.write(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SecurityException ᛷᲈᛸᲀ() {
        return new SecurityException("secure native loader rejected response");
    }

    private final void ᛸᛳᛱᛷ(byte[] bArr, int i, long j) {
        ByteBuffer.wrap(bArr, i, 8).order(ByteOrder.BIG_ENDIAN).putLong(j);
    }

    private final byte[] ᲀᛵᛵᲁ(int i) {
        byte[] bArr = new byte[i];
        ᛵᲇᛴᲇ.nextBytes(bArr);
        return bArr;
    }

    private final byte[] ᲁᲈᛳᛸ(byte[] bArr, byte[] bArr2, long j, byte[] bArr3) {
        int iAddExact = Math.addExact(bArr3.length, 16);
        byte[] bArrCopyOf = Arrays.copyOf(new byte[]{123, 69, -102, -75, -87, 49, -58, -100, 6, -27, -118, 9, -3, -64, -126, -5}, 8);
        ᛷᲇᛱᛷ r3 = ᲇᲀᲀᲀ.ᛶᛴᛵᲁ();
        int i = r3.ᛶᛴᛵᲁ;
        long j2 = r3.ᲈᛵᲇᛶ;
        byte[] bArr4 = ᲁᲈᲁᛶ(i, j2);
        byte[] bArrArray = ByteBuffer.allocate(ᲈᛵᲇᛶ).order(ByteOrder.BIG_ENDIAN).put(ᲈᛶᛱᛳ).put((byte) 2).put((byte) 1).putShort((short) 68).put(bArrCopyOf).putInt(r3.ᛶᛴᛵᲁ).putLong(j2).put(bArr).putLong(j).put(bArr2).putInt(iAddExact).array();
        try {
            Cipher cipher = ᲇᛲᛲᛳ(1, bArr, bArr2, 1, bArr4);
            cipher.updateAAD(bArrArray);
            byte[] bArrDoFinal = cipher.doFinal(bArr3);
            if (bArrDoFinal.length == iAddExact) {
                return ᲁᲇᲁᲈ.ᛸᲁᲈᲀ(bArrArray, bArrDoFinal);
            }
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Check failed.");
            return null;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("secure native loader encryption failed", e);
        }
    }

    private final byte[] ᲁᲈᲁᛶ(int i, long j) {
        return ByteBuffer.allocate(12).order(ByteOrder.BIG_ENDIAN).putInt(i).putLong(j).array();
    }

    private final Cipher ᲇᛲᛲᛳ(int i, byte[] bArr, byte[] bArr2, int i2, byte[] bArr3) {
        String str;
        if (bArr.length != 16) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ("invalid native request id");
            return null;
        }
        if (bArr3.length != 12) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ("invalid native process binding");
            return null;
        }
        byte[] bArr4 = {-62, -55, 9, -37, 123, 44, -12, 82, -102, -35, 40, -78, -69, 81, 25, -73, 80, -105, 4, 11, 95, -48, -115, -13, -61, -38, -20, 6, -42, -119, 72, -117};
        byte[] bArr5 = {22, -44, -9, -115, -54, -116, 29, -67, -80, 57, 111, 82, -86, 58, -11, -71, -74, 53, -116, -101, 96, -35, 23, 14, 87, -17, 42, 34, 36, -2, 112, -96};
        byte[] bArr6 = new byte[32];
        for (int i3 = 0; i3 < 32; i3++) {
            bArr6[i3] = (byte) (bArr4[i3] ^ bArr5[i3]);
        }
        Arrays.fill(bArr4, 0, 32, (byte) 0);
        Arrays.fill(bArr5, 0, 32, (byte) 0);
        if (i2 == 1) {
            str = "dy-jni-loader/v2/request";
        } else {
            if (i2 != 2) {
                Arrays.fill(bArr6, 0, 32, (byte) 0);
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("invalid native transport direction");
                return null;
            }
            str = "dy-jni-loader/v2/response";
        }
        byte[] bytes = str.getBytes(ᛱᛶᛵᛷ.ᛸᛲᛵᲁ);
        byte[] bArrCopyOf = Arrays.copyOf(ᲀᛵᛴᛶ.ᲇᲀᛴᛸ(), 8);
        int length = bytes.length + bArrCopyOf.length + bArr3.length + bArr.length;
        byte[] bArr7 = new byte[length];
        ᲁᲇᲁᲈ.ᛳᲁᲇ(bytes, bArr7, 0, 0, 0, 12);
        int length2 = bytes.length;
        ᲁᲇᲁᲈ.ᛳᲁᲇ(bArrCopyOf, bArr7, length2, 0, 0, 12);
        int length3 = length2 + bArrCopyOf.length;
        ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr3, bArr7, length3, 0, 0, 12);
        ᲁᲇᲁᲈ.ᛳᲁᲇ(bArr, bArr7, length3 + bArr3.length, 0, 0, 12);
        byte[] bArr8 = ᲀᛵᛴᛶ.ᲇᲀᛴᛸ();
        try {
            byte[] bArr9 = ᲀᛵᛴᛶ.ᲈᛴᛱᲇ(bArr8, bArr6);
            Arrays.fill(bArr6, 0, 32, (byte) 0);
            Arrays.fill(bArr8, 0, 16, (byte) 0);
            byte[] bArrCopyOf2 = Arrays.copyOf(bArr7, length + 1);
            bArrCopyOf2[length] = 1;
            try {
                byte[] bArr10 = ᲀᛵᛴᛶ.ᲈᛴᛱᲇ(bArr9, bArrCopyOf2);
                Arrays.fill(bArr9, 0, bArr9.length, (byte) 0);
                Arrays.fill(bArrCopyOf2, 0, bArrCopyOf2.length, (byte) 0);
                Arrays.fill(bArr7, 0, length, (byte) 0);
                Arrays.fill(bytes, 0, bytes.length, (byte) 0);
                Arrays.fill(bArrCopyOf, 0, bArrCopyOf.length, (byte) 0);
                try {
                    Cipher cipher = Cipher.getInstance(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-689394335354880L));
                    cipher.init(i, new SecretKeySpec(bArr10, "AES"), new GCMParameterSpec(128, bArr2));
                    return cipher;
                } finally {
                    Arrays.fill(bArr10, 0, bArr10.length, (byte) 0);
                }
            } catch (Throwable th) {
                Arrays.fill(bArr9, 0, bArr9.length, (byte) 0);
                Arrays.fill(bArrCopyOf2, 0, bArrCopyOf2.length, (byte) 0);
                Arrays.fill(bArr7, 0, length, (byte) 0);
                Arrays.fill(bytes, 0, bytes.length, (byte) 0);
                Arrays.fill(bArrCopyOf, 0, bArrCopyOf.length, (byte) 0);
                throw th;
            }
        } catch (Throwable th2) {
            Arrays.fill(bArr6, 0, 32, (byte) 0);
            Arrays.fill(bArr8, 0, 16, (byte) 0);
            throw th2;
        }
    }

    public final ᛲᛲᲇᛸ ᲇᛸᛵᛶ(String str) throws IOException {
        Charset charset = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ;
        byte[] bytes = str.getBytes(charset);
        if (bytes.length != 0 && bytes.length <= ᛸᛳᛱᛷ) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeByte(1);
                dataOutputStream.writeByte(1);
                ᛵᛲᛸᛴ r6 = ᛶᛴᛵᲁ;
                r6.ᛶᛲᲁᲀ(dataOutputStream, "0x106".getBytes(charset));
                dataOutputStream.writeByte(8);
                dataOutputStream.writeInt(1);
                r6.ᛶᛲᲁᲀ(dataOutputStream, bytes);
                dataOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (byteArray.length <= ᲁᲈᲁᛶ) {
                    long j = ᛴᛱᛲᛵ();
                    byte[] bArr = new byte[16];
                    ᲁᲇᲁᲈ.ᛳᲁᲇ(ᛸᛴᲈᛳ, bArr, 0, 0, 0, 14);
                    r6.ᛸᛳᛱᛷ(bArr, 8, j);
                    byte[] bArr2 = new byte[12];
                    ᲁᲇᲁᲈ.ᛳᲁᲇ(ᲈᛴᛱᲇ, bArr2, 0, 0, 0, 14);
                    r6.ᛸᛳᛱᛷ(bArr2, 4, j);
                    return new ᛲᛲᲇᛸ(bArr, ᲁᲈᛳᛸ(bArr, bArr2, System.currentTimeMillis(), byteArray));
                }
                ᛱᛶᲁᛸ.ᛲᛲᛸᲈ("native loader payload is too large");
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(dataOutputStream, th);
                    throw th2;
                }
            }
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ("invalid application data directory");
        return null;
    }

    public final void ᛸᛲᛵᲁ(ᛲᛲᲇᛸ r6, byte[] bArr) {
        String string;
        boolean z = false;
        if (r6.ᲇᛲᛲᛳ.compareAndSet(false, true)) {
            ᛵᛴᲈᛲ r7 = new ᛵᛴᲈᛲ(ᛲᛲᛸᲈ(bArr, r6.ᛶᛴᛵᲁ), (byte) 1);
            byte[] bArr2 = r7.ᲈᛵᲇᛶ;
            if (r7.ᛷᲈᛸᲀ() == 1 && r7.ᛷᲈᛸᲀ() == 2) {
                int i = r7.ᛷᲈᛸᲀ();
                if (i != 0) {
                    if (i == 1) {
                        z = true;
                    } else {
                        throw ᛷᲈᛸᲀ();
                    }
                }
                int i2 = r7.ᛷᲈᛸᲀ();
                String str = null;
                if (i2 != 0) {
                    if (i2 == ᛸᛳᛶᲁ) {
                        int i3 = (r7.ᛷᲈᛸᲀ() << 24) | (r7.ᛷᲈᛸᲀ() << 16) | (r7.ᛷᲈᛸᲀ() << 8) | r7.ᛷᲈᛸᲀ();
                        if (i3 >= 0 && i3 <= ᲁᲈᲁᛶ) {
                            int length = bArr2.length;
                            int i4 = r7.ᲇᛲᛲᛳ;
                            if (i3 <= length - i4) {
                                byte[] bArr3 = ᲁᲇᲁᲈ.ᛶᛱᛸᛲ(bArr2, i4, i4 + i3);
                                r7.ᲇᛲᛲᛳ += i3;
                                try {
                                    CharsetDecoder charsetDecoderNewDecoder = ᛱᛶᛵᛷ.ᛶᛴᛵᲁ.newDecoder();
                                    CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                                    string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr3)).toString();
                                } catch (Exception unused) {
                                    throw ᛶᛴᛵᲁ.ᛷᲈᛸᲀ();
                                }
                            }
                        }
                        throw ᛶᛴᛵᲁ.ᛷᲈᛸᲀ();
                    }
                    throw ᛷᲈᛸᲀ();
                }
                string = null;
                if (r7.ᲇᛲᛲᛳ == bArr2.length) {
                    if (!z) {
                        if (string != null) {
                            str = string;
                        }
                        if (str == null) {
                            str = "native library loading failed";
                        }
                        throw new ᲀᛸᛳᲀ(str);
                    }
                    if (string == null) {
                        return;
                    } else {
                        throw ᛷᲈᛸᲀ();
                    }
                }
                throw ᛶᛴᛵᲁ.ᛷᲈᛸᲀ();
            }
            throw ᛷᲈᛸᲀ();
        }
        throw ᛶᛴᛵᲁ.ᛷᲈᛸᲀ();
    }

    public final void ᲈᛵᲇᛶ(String str, ᲀᛸᲁᛱ r4) throws IOException {
        ᛲᛲᲇᛸ r3 = ᲇᛸᛵᛶ(str);
        ᛸᛲᛵᲁ(r3, (byte[]) r4.ᲁᲈᲁᛶ(r3.ᲈᛵᲇᛶ));
    }
}

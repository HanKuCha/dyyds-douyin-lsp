package yyds;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲇᛴᛵ {
    public final byte[] ᛶᛴᛵᲁ = new byte[256];
    public int ᛸᛲᛵᲁ = 0;
    public ᛸᲁᛴᲈ ᲇᛲᛲᛳ;
    public ByteBuffer ᲈᛵᲇᛶ;

    public final void ᛴᛱᛲᛵ() {
        int i;
        do {
            i = ᲇᛲᛲᛳ();
            this.ᲈᛵᲇᛶ.position(Math.min(this.ᲈᛵᲇᛶ.position() + i, this.ᲈᛵᲇᛶ.limit()));
        } while (i > 0);
    }

    public final boolean ᛶᛴᛵᲁ() {
        return this.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ;
    }

    public final void ᛸᛲᛵᲁ() {
        int i = ᲇᛲᛲᛳ();
        this.ᛸᛲᛵᲁ = i;
        if (i <= 0) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            try {
                int i4 = this.ᛸᛲᛵᲁ;
                if (i2 >= i4) {
                    return;
                }
                i3 = i4 - i2;
                this.ᲈᛵᲇᛶ.get(this.ᛶᛴᛵᲁ, i2, i3);
                i2 += i3;
            } catch (Exception e) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i2 + " count: " + i3 + " blockSize: " + this.ᛸᛲᛵᲁ, e);
                }
                this.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ = true;
                return;
            }
        }
    }

    public final int ᲇᛲᛲᛳ() {
        try {
            return this.ᲈᛵᲇᛶ.get() & 255;
        } catch (Exception unused) {
            this.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ = true;
            return 0;
        }
    }

    public final int[] ᲇᛸᛵᛶ(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.ᲈᛵᲇᛶ.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = bArr[i3] & 255;
                int i5 = i3 + 2;
                int i6 = bArr[i3 + 1] & 255;
                i3 += 3;
                int i7 = i2 + 1;
                iArr[i2] = (i4 << 16) | (-16777216) | (i6 << 8) | (bArr[i5] & 255);
                i2 = i7;
            }
            return iArr;
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ = true;
            return iArr;
        }
    }

    public final ᛸᲁᛴᲈ ᲈᛵᲇᛶ() {
        byte[] bArr;
        if (this.ᲈᛵᲇᛶ == null) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("You must call setData() before parseHeader()");
            return null;
        }
        if (ᛶᛴᛵᲁ()) {
            return this.ᲇᛲᛲᛳ;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) ᲇᛲᛲᛳ());
        }
        boolean zStartsWith = sb.toString().startsWith("GIF");
        ᛸᲁᛴᲈ r3 = this.ᲇᛲᛲᛳ;
        if (zStartsWith) {
            r3.ᛴᛱᛲᛵ = this.ᲈᛵᲇᛶ.getShort();
            this.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ = this.ᲈᛵᲇᛶ.getShort();
            int i2 = ᲇᛲᛲᛳ();
            ᛸᲁᛴᲈ r4 = this.ᲇᛲᛲᛳ;
            r4.ᲁᲈᲁᛶ = (i2 & 128) != 0;
            r4.ᛸᛳᛱᛷ = (int) Math.pow(2.0d, (i2 & 7) + 1);
            this.ᲇᛲᛲᛳ.ᲀᛵᛵᲁ = ᲇᛲᛲᛳ();
            ᛸᲁᛴᲈ r0 = this.ᲇᛲᛲᛳ;
            ᲇᛲᛲᛳ();
            r0.getClass();
            if (this.ᲇᛲᛲᛳ.ᲁᲈᲁᛶ && !ᛶᛴᛵᲁ()) {
                ᛸᲁᛴᲈ r1 = this.ᲇᛲᛲᛳ;
                r1.ᛶᛴᛵᲁ = ᲇᛸᛵᛶ(r1.ᛸᛳᛱᛷ);
                ᛸᲁᛴᲈ r2 = this.ᲇᛲᛲᛳ;
                r2.ᛷᲈᛸᲀ = r2.ᛶᛴᛵᲁ[r2.ᲀᛵᛵᲁ];
            }
        } else {
            r3.ᲈᛵᲇᛶ = true;
        }
        if (!ᛶᛴᛵᲁ()) {
            boolean z = false;
            while (!z && !ᛶᛴᛵᲁ() && this.ᲇᛲᛲᛳ.ᲇᛲᛲᛳ <= Integer.MAX_VALUE) {
                int i3 = ᲇᛲᛲᛳ();
                if (i3 == 33) {
                    int i4 = ᲇᛲᛲᛳ();
                    if (i4 == 1) {
                        ᛴᛱᛲᛵ();
                    } else if (i4 == 249) {
                        this.ᲇᛲᛲᛳ.ᛸᛲᛵᲁ = new ᛶᛷᛸᛲ();
                        ᲇᛲᛲᛳ();
                        int i5 = ᲇᛲᛲᛳ();
                        ᛶᛷᛸᛲ r7 = this.ᲇᛲᛲᛳ.ᛸᛲᛵᲁ;
                        int i6 = (i5 & 28) >> 2;
                        r7.ᛲᛲᛸᲈ = i6;
                        if (i6 == 0) {
                            r7.ᛲᛲᛸᲈ = 1;
                        }
                        r7.ᛴᛱᛲᛵ = (i5 & 1) != 0;
                        short s = this.ᲈᛵᲇᛶ.getShort();
                        if (s < 2) {
                            s = 10;
                        }
                        ᛶᛷᛸᛲ r8 = this.ᲇᛲᛲᛳ.ᛸᛲᛵᲁ;
                        r8.ᛸᛳᛱᛷ = s * 10;
                        r8.ᲁᲈᲁᛶ = ᲇᛲᛲᛳ();
                        ᲇᛲᛲᛳ();
                    } else if (i4 == 254) {
                        ᛴᛱᛲᛵ();
                    } else if (i4 != 255) {
                        ᛴᛱᛲᛵ();
                    } else {
                        ᛸᛲᛵᲁ();
                        StringBuilder sb2 = new StringBuilder();
                        int i7 = 0;
                        while (true) {
                            bArr = this.ᛶᛴᛵᲁ;
                            if (i7 >= 11) {
                                break;
                            }
                            sb2.append((char) bArr[i7]);
                            i7++;
                        }
                        if (sb2.toString().equals("NETSCAPE2.0")) {
                            do {
                                ᛸᛲᛵᲁ();
                                if (bArr[0] == 1) {
                                    byte b = bArr[1];
                                    byte b2 = bArr[2];
                                    this.ᲇᛲᛲᛳ.getClass();
                                }
                                if (this.ᛸᛲᛵᲁ <= 0) {
                                    break;
                                }
                            } while (!ᛶᛴᛵᲁ());
                        } else {
                            ᛴᛱᛲᛵ();
                        }
                    }
                } else if (i3 == 44) {
                    ᛸᲁᛴᲈ r5 = this.ᲇᛲᛲᛳ;
                    ᛶᛷᛸᛲ r9 = r5.ᛸᛲᛵᲁ;
                    if (r9 == null) {
                        r9 = new ᛶᛷᛸᛲ();
                        r5.ᛸᛲᛵᲁ = r9;
                    }
                    r9.ᛶᛴᛵᲁ = this.ᲈᛵᲇᛶ.getShort();
                    this.ᲇᛲᛲᛳ.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ = this.ᲈᛵᲇᛶ.getShort();
                    this.ᲇᛲᛲᛳ.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ = this.ᲈᛵᲇᛶ.getShort();
                    this.ᲇᛲᛲᛳ.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ = this.ᲈᛵᲇᛶ.getShort();
                    int i8 = ᲇᛲᛲᛳ();
                    boolean z2 = (i8 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (i8 & 7) + 1);
                    ᛶᛷᛸᛲ r10 = this.ᲇᛲᛲᛳ.ᛸᛲᛵᲁ;
                    r10.ᲇᛸᛵᛶ = (i8 & 64) != 0;
                    if (z2) {
                        r10.ᛷᲈᛸᲀ = ᲇᛸᛵᛶ(iPow);
                    } else {
                        r10.ᛷᲈᛸᲀ = null;
                    }
                    this.ᲇᛲᛲᛳ.ᛸᛲᛵᲁ.ᲀᛵᛵᲁ = this.ᲈᛵᲇᛶ.position();
                    ᲇᛲᛲᛳ();
                    ᛴᛱᛲᛵ();
                    if (!ᛶᛴᛵᲁ()) {
                        ᛸᲁᛴᲈ r6 = this.ᲇᛲᛲᛳ;
                        r6.ᲇᛲᛲᛳ++;
                        r6.ᲇᛸᛵᛶ.add(r6.ᛸᛲᛵᲁ);
                    }
                } else if (i3 != 59) {
                    this.ᲇᛲᛲᛳ.ᲈᛵᲇᛶ = true;
                } else {
                    z = true;
                }
            }
            ᛸᲁᛴᲈ r11 = this.ᲇᛲᛲᛳ;
            if (r11.ᲇᛲᛲᛳ < 0) {
                r11.ᲈᛵᲇᛶ = true;
            }
        }
        return this.ᲇᛲᛲᛳ;
    }
}

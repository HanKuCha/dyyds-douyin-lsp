package yyds;

import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.ss.android.ugc.awemes.MainActivity;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲀᛸᛱ implements ᲇᛴᛳᛶ, ᲇᛸᲁᛷ, ᛱᲇᛷᛷ, ᛸᛶᛷᲈ, ᛵᲀᛷᛸ, ᛵᛱᲈᲀ, ᛴᲁᛷ, ᛷᛷᛳᛱ, ᛳᛶᛲ, ᛵᲁᲇᛶ, ᛶᲀᛸᛲ {
    public Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public static final Object ᲁᲈᲁᛶ = new Object();
    public static final ᛶᲀᛸᛱ ᛸᛳᛱᛷ = new ᛶᲀᛸᛱ((Object) new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f}, (byte) 1);
    public static final String[] ᲀᛵᛵᲁ = {"_data"};

    public ᛶᲀᛸᛱ(byte b) {
        this.ᛴᛱᛲᛵ = b;
        switch (b) {
            case 8:
                this.ᛲᛲᛸᲈ = new ArrayDeque(0);
                break;
            case 11:
                this.ᛲᛲᛸᲈ = new ᲈᛵᛱᲁ(ᛲᲇᲀᛲ.ᲁᲈᛳᛸ);
                break;
            case 12:
                this.ᛲᛲᛸᲈ = new ᛱᲇᛵ((byte) 24);
                break;
            case 14:
                this.ᛲᛲᛸᲈ = new ᛱᛸᛷᛵ(ᲀᛵᛴᛶ.ᲇᛸᛵᛶ);
                break;
            case 20:
                this.ᛲᛲᛸᲈ = new ᛶᲀᛸᛱ((byte) 26);
                break;
            case 22:
                ᲇᛶᛳᲇ r3 = new ᲇᛶᛳᲇ();
                this.ᛲᛲᛸᲈ = r3;
                if (!r3.ᛲᛲᛸᲈ) {
                    if (r3.ᲁᲈᲁᛶ) {
                        ᲈᲀᛸᲇ.ᛶᛴᛵᲁ("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    r3.ᛶᛴᛵᲁ();
                    r3.ᲁᲈᲁᛶ = true;
                }
                break;
            case 26:
                this.ᛲᛲᛸᲈ = new ᛳᛷᛶᲀ(500L);
                break;
            case 27:
                this.ᛲᛲᛸᲈ = new ByteArrayOutputStream();
                break;
            default:
                this.ᛲᛲᛸᲈ = (ᛸᲈᲈᲀ) ᛱᛸᛸ.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ;
                break;
        }
    }

    public static ᛶᲀᛸᛱ ᛵᲇᛴᲇ(boolean z, int i, int i2, int i3, int i4) {
        return new ᛶᲀᛸᛱ((Object) AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, false, z), (byte) 3);
    }

    @Override // yyds.ᛴᲁᛷ
    public final long skip(long j) throws IOException {
        InputStream inputStream = (InputStream) this.ᛲᛲᛸᲈ;
        if (j < 0) {
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            long jSkip = inputStream.skip(j2);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    break;
                }
                jSkip = 1;
            }
            j2 -= jSkip;
        }
        return j - j2;
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                return "Bradford";
            case 14:
                return ((ᛱᛸᛷᛵ) this.ᛲᛲᛸᲈ).toString();
            default:
                return super.toString();
        }
    }

    public final void ᛱᛸᛷᛸ(int i) {
        ᲇᲀᛴᛸ(i >>> 24);
        ᲇᲀᛴᛸ(i >>> 16);
        ᲇᲀᛴᛸ(i >>> 8);
        ᲇᲀᛴᛸ(i);
    }

    @Override // yyds.ᛴᲁᛷ
    public final short ᛲᛲᛸᲈ() throws IOException {
        int i = ((InputStream) this.ᛲᛲᛸᲈ).read();
        if (i != -1) {
            return (short) i;
        }
        throw new ᲁᲈᛱᲀ();
    }

    @Override // yyds.ᛵᛱᲈᲀ
    public final void ᛲᛴᲁᛷ(ᛳᛱᛶᲈ r8, ᛷᛲᛱ r9) {
        ᛲᛴᲇᛶ r0 = (ᛲᛴᲇᛶ) this.ᛲᛲᛸᲈ;
        Handler handler = r0.ᛷᲈᛸᲀ;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = r0.ᛶᛲᲁᲀ;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (r8 == ((ᛱᛴᲀᲀ) arrayList.get(i)).ᲈᛵᲇᛶ) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new ᛲᛱᲈᛲ(this, i2 < arrayList.size() ? (ᛱᛴᲀᲀ) arrayList.get(i2) : null, r9, r8), r8, SystemClock.uptimeMillis() + 200);
    }

    public final Iterable ᛲᲀᛳᛶ(Object obj) {
        if (obj instanceof List) {
            return (Iterable) obj;
        }
        new StringBuilder("Cannot iterate over ").append(obj);
        throw new ᲀᛸᛳᲀ(obj.getClass().getName());
    }

    public final void ᛳᲈᲁᛲ(Object obj, int i, Object obj2) {
        if (!(obj instanceof List)) {
            throw new UnsupportedOperationException();
        }
        List list = (List) obj;
        if (i == list.size()) {
            list.add(obj2);
        } else {
            list.set(i, obj2);
        }
    }

    @Override // yyds.ᛶᲀᛸᛲ
    public final void ᛴᛱᛲᛵ(ArrayList arrayList) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424755630444544L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424807170052096L);
        MainActivity mainActivity = (MainActivity) this.ᛲᛲᛸᲈ;
        if (mainActivity.isFinishing() || mainActivity.isDestroyed()) {
            return;
        }
        if (arrayList.isEmpty()) {
            mainActivity.ᲈᛶᛱᛳ();
        } else {
            mainActivity.ᛶᛲᲈᲈ.ᲁᲈᲁᛶ(new ᛴᛲᛱ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-409972353011712L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-409998122815488L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-410135561768960L), new ᛲᛴᲈᛱ(mainActivity, (byte) 1)));
        }
    }

    public final void ᛵᛷᛶ(ᲀᛷᲈᲁ r2) {
        if (!r2.ᲇᛵᲀᛷ()) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("DepthSortedSet.add called on an unattached node");
        }
        ((ᛱᛸᛷᛵ) this.ᛲᛲᛸᲈ).add(r2);
    }

    public final synchronized void ᛶᛱᛳᛸ(ᛴᲇᛴᛵ r2) {
        r2.ᲈᛵᲇᛶ = null;
        r2.ᲇᛲᛲᛳ = null;
        ((ArrayDeque) this.ᛲᛲᛸᲈ).offer(r2);
    }

    @Override // yyds.ᛴᲁᛷ
    public final int ᛶᛲᲁᲀ(int i, byte[] bArr) throws ᲁᲈᛱᲀ {
        int i2 = 0;
        int i3 = 0;
        while (i2 < i && (i3 = ((InputStream) this.ᛲᛲᛸᲈ).read(bArr, i2, i - i2)) != -1) {
            i2 += i3;
        }
        if (i2 == 0 && i3 == -1) {
            throw new ᲁᲈᛱᲀ();
        }
        return i2;
    }

    @Override // yyds.ᛷᛷᛳᛱ
    public final Object ᛶᛴᛵᲁ() {
        return this;
    }

    @Override // yyds.ᲇᛴᛳᛶ
    public final Cursor ᛷᲈᛸᲀ(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return ((ContentResolver) this.ᛲᛲᛸᲈ).query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, ᲀᛵᛵᲁ, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
    }

    @Override // yyds.ᛵᲀᛷᛸ
    public final void ᛸᛲᛵᲁ(ᲀᛲᲁᛸ r1) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1328133281681408L);
    }

    @Override // yyds.ᛸᛶᛷᲈ
    public final ᛴᛴᲁᛲ ᛸᛳᛱᛷ(AssetManager assetManager, String str) {
        return new ᲈᛸᲈᛳ(assetManager, str, (byte) 1);
    }

    public final void ᛸᛳᛶᲁ() {
        if (((ByteArrayOutputStream) this.ᛲᛲᛸᲈ).size() <= 2097152) {
            return;
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-821507529379840L));
    }

    public final void ᛸᛴᲈᛳ(int i, int i2) {
        ((ᲈᛵᛶᛴ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(i, i2);
    }

    @Override // yyds.ᛴᲁᛷ
    public final int ᲀᛵᛵᲁ() {
        return (ᛲᛲᛸᲈ() << 8) | ᛲᛲᛸᲈ();
    }

    public final void ᲀᲈᛳᲁ(int i, Object obj) throws IOException {
        if (i > 32) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-820816039645184L));
            return;
        }
        if (obj == null) {
            ᲇᲀᛴᛸ(0);
        } else if (obj.equals(Boolean.FALSE)) {
            ᲇᲀᛴᛸ(1);
        } else if (obj.equals(Boolean.TRUE)) {
            ᲇᲀᛴᛸ(2);
        } else if (obj instanceof Byte) {
            byte bByteValue = ((Number) obj).byteValue();
            ᲇᲀᛴᛸ(3);
            ᛱᛸᛷᛸ(bByteValue);
        } else if (obj instanceof Short) {
            short sShortValue = ((Number) obj).shortValue();
            ᲇᲀᛴᛸ(3);
            ᛱᛸᛷᛸ(sShortValue);
        } else if (obj instanceof Integer) {
            int iIntValue = ((Number) obj).intValue();
            ᲇᲀᛴᛸ(3);
            ᛱᛸᛷᛸ(iIntValue);
        } else {
            int i2 = 56;
            if (obj instanceof Long) {
                ᲇᲀᛴᛸ(4);
                long jLongValue = ((Number) obj).longValue();
                int i3 = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(56, 0, -8);
                if (i3 <= 56) {
                    while (true) {
                        ᲇᲀᛴᛸ((int) (jLongValue >>> i2));
                        if (i2 == i3) {
                            break;
                        } else {
                            i2 -= 8;
                        }
                    }
                }
            } else if (obj instanceof Float) {
                double dFloatValue = ((Number) obj).floatValue();
                ᲇᲀᛴᛸ(5);
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(dFloatValue);
                int i4 = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(56, 0, -8);
                if (i4 <= 56) {
                    while (true) {
                        ᲇᲀᛴᛸ((int) (jDoubleToRawLongBits >>> i2));
                        if (i2 == i4) {
                            break;
                        } else {
                            i2 -= 8;
                        }
                    }
                }
            } else if (obj instanceof Double) {
                double dDoubleValue = ((Number) obj).doubleValue();
                ᲇᲀᛴᛸ(5);
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(dDoubleValue);
                int i5 = ᲀᛷᛷᛱ.ᲈᛴᛱᲇ(56, 0, -8);
                if (i5 <= 56) {
                    while (true) {
                        ᲇᲀᛴᛸ((int) (jDoubleToRawLongBits2 >>> i2));
                        if (i2 == i5) {
                            break;
                        } else {
                            i2 -= 8;
                        }
                    }
                }
            } else if (obj instanceof String) {
                ᲇᲀᛴᛸ(6);
                byte[] bytes = ((String) obj).getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-820957773565952L);
                ᲇᛵᲀᛷ(bytes);
            } else if (obj instanceof byte[]) {
                ᲇᲀᛴᛸ(7);
                ᲇᛵᲀᛷ((byte[]) obj);
            } else if (obj instanceof List) {
                ᲇᲀᛴᛸ(8);
                int size = ((List) obj).size();
                if (size < 0 || size >= 10001) {
                    ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-821241241407488L));
                    return;
                }
                ᛱᛸᛷᛸ(size);
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    ᲀᲈᛳᲁ(i + 1, it.next());
                }
            } else if (obj instanceof Map) {
                ᲇᲀᛴᛸ(9);
                Map map = (Map) obj;
                int size2 = map.size();
                if (size2 < 0 || size2 >= 10001) {
                    ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-821241241407488L));
                    return;
                }
                ᛱᛸᛷᛸ(size2);
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    int i6 = i + 1;
                    ᲀᲈᛳᲁ(i6, key);
                    ᲀᲈᛳᲁ(i6, value);
                }
            } else {
                if (!(obj instanceof ᲇᲀᛶᛲ)) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-821017903108096L).concat(obj.getClass().getName()));
                    return;
                }
                ᲇᲀᛴᛸ(10);
                ᲇᲀᛶᛲ r8 = (ᲇᲀᛶᛲ) obj;
                int i7 = i + 1;
                ᲀᲈᛳᲁ(i7, r8.ᛴᛱᛲᛵ);
                ᲀᲈᛳᲁ(i7, r8.ᛲᛲᛸᲈ);
            }
        }
        ᛸᛳᛶᲁ();
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r3) {
        switch (this.ᛴᛱᛲᛵ) {
            case 6:
                return new ᲇᛲᛲᛷ((AssetManager) this.ᛲᛲᛸᲈ, this, (byte) 0);
            case 12:
                return new ᲀᛵᛷᛴ((ᛱᲇᛵ) this.ᛲᛲᛸᲈ, (byte) 1);
            default:
                return new ᛱᲈᛸᛳ((ᛶᲀᛸᛱ) this.ᛲᛲᛸᲈ);
        }
    }

    public final String ᲁᛵᛵᛶ(Object obj) {
        if (obj instanceof Map) {
            return ᛶᛴᛱᲀ.ᲇᛸᛵᛶ((Map) obj, ᛱᛳᛳᛶ.ᛴᛱᛲᛵ);
        }
        if (obj instanceof List) {
            return ᛲᲈᲇᛲ.ᲇᛸᛵᛶ((List) obj, ᛱᛳᛳᛶ.ᛴᛱᛲᛵ);
        }
        if (!(obj instanceof Number) && !(obj instanceof Boolean)) {
            throw new UnsupportedOperationException(obj.getClass().getName().concat(" can not be converted to JSON"));
        }
        ᛱᛳᛳᛶ r1 = ᛱᛸᛸ.ᛶᛴᛵᲁ;
        StringBuilder sb = new StringBuilder();
        try {
            ᛱᛸᛸ.ᛶᛴᛵᲁ(obj, sb, r1);
        } catch (IOException unused) {
        }
        return sb.toString();
    }

    public final Set ᲁᛵᲀᛵ(Object obj) {
        if (obj instanceof List) {
            throw new UnsupportedOperationException();
        }
        return ((Map) obj).keySet();
    }

    @Override // yyds.ᛵᲀᛷᛸ
    public final void ᲁᲈᛳᛸ(ᲀᛶᲀᛶ r3) {
        Object obj;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-958783274094592L);
        try {
            ((ᲀᛸᲁᛱ) this.ᛲᛲᛸᲈ).ᲁᲈᲁᛶ(r3);
            obj = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        } catch (Throwable th) {
            obj = new ᛴᲇᛴᛶ(th);
        }
        Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj);
        if (th2 != null) {
            ᛳᛲᛴᲀ.ᛱᛸᛷᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-958821928800256L) + th2.getMessage(), th2);
        }
    }

    @Override // yyds.ᛳᛶᛲ
    public final Object ᲁᲈᲁᛶ() {
        ᲁᲁᲁᛷ r8 = (ᲁᲁᲁᛷ) this.ᛲᛲᛸᲈ;
        return new ᛸᛷᛱᛸ((ᛷᛵᛳᛱ) r8.ᛲᛲᛸᲈ, (ᛷᛵᛳᛱ) r8.ᲁᲈᲁᛶ, (ᛷᛵᛳᛱ) r8.ᛸᛳᛱᛷ, (ᛷᛵᛳᛱ) r8.ᲀᛵᛵᲁ, (ᛱᛸᲈ) r8.ᛷᲈᛸᲀ, (ᛱᛸᲈ) r8.ᲁᲈᛳᛸ, (ᛸᲀᲈᛷ) r8.ᛶᛲᲁᲀ);
    }

    @Override // yyds.ᛷᛷᛳᛱ
    public final boolean ᲇᛲᛲᛳ(CharSequence charSequence, int i, int i2, ᛵᛸᲇᲇ r4) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), (String) this.ᛲᛲᛸᲈ)) {
            return true;
        }
        r4.ᲇᛲᛲᛳ = (r4.ᲇᛲᛲᛳ & 3) | 4;
        return false;
    }

    public final void ᲇᛵᲀᛷ(byte[] bArr) throws IOException {
        if (bArr.length > 2097152) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-821374385393664L));
            return;
        }
        ᛱᛸᛷᛸ(bArr.length);
        ((ByteArrayOutputStream) this.ᛲᛲᛸᲈ).write(bArr);
        ᛸᛳᛶᲁ();
    }

    @Override // yyds.ᲇᛸᲁᛷ
    public final boolean ᲇᛸᛵᛶ(ᛳᛱᛶᲈ r2) {
        ᛱᛳᲀᛳ r1 = (ᛱᛳᲀᛳ) this.ᛲᛲᛸᲈ;
        if (r2 == r1.ᲁᲈᲁᛶ) {
            return false;
        }
        ᛷᛲᛱ r0 = ((ᲀᛲᲁᛲ) r2).ᲀᲈᛳᲁ;
        ᲇᛸᲁᛷ r3 = r1.ᲀᛵᛵᲁ;
        if (r3 != null) {
            return r3.ᲇᛸᛵᛶ(r2);
        }
        return false;
    }

    public final void ᲇᲀᛴᛸ(int i) {
        ((ByteArrayOutputStream) this.ᛲᛲᛸᲈ).write(i & 255);
        ᛸᛳᛶᲁ();
    }

    @Override // yyds.ᛵᛱᲈᲀ
    public final void ᲇᲈᛱᛵ(ᛳᛱᛶᲈ r1, ᛷᛲᛱ r2) {
        ((ᛲᛴᲇᛶ) this.ᛲᛲᛸᲈ).ᛷᲈᛸᲀ.removeCallbacksAndMessages(r1);
    }

    public final boolean ᲇᲈᛷᲈ(ᲀᛷᲈᲁ r2) {
        if (!r2.ᲇᛵᲀᛷ()) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("DepthSortedSet.remove called on an unattached node");
        }
        return ((ᛱᛸᛷᛵ) this.ᛲᛲᛸᲈ).remove(r2);
    }

    public final void ᲈᛴᛱᲇ(int i, int i2) {
        ((ᲈᛵᛶᛴ) this.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(i, i2);
    }

    @Override // yyds.ᲇᛸᲁᛷ
    public final void ᲈᛵᲇᛶ(ᛳᛱᛶᲈ r3, boolean z) {
        if (r3 instanceof ᲀᛲᲁᛲ) {
            ((ᲀᛲᲁᛲ) r3).ᲇᛵᲀᛷ.ᛷᲈᛸᲀ().ᲇᛲᛲᛳ(false);
        }
        ᲇᛸᲁᛷ r2 = ((ᛱᛳᲀᛳ) this.ᛲᛲᛸᲈ).ᲀᛵᛵᲁ;
        if (r2 != null) {
            r2.ᲈᛵᲇᛶ(r3, z);
        }
    }

    public final int ᲈᛶᛱᛳ(Object obj) {
        if (obj instanceof List) {
            return ((List) obj).size();
        }
        if (obj instanceof Map) {
            return ᲁᛵᲀᛵ(obj).size();
        }
        if (obj instanceof String) {
            return ((String) obj).length();
        }
        throw new ᲀᛸᛳᲀ("length operation cannot be applied to ".concat(obj != null ? obj.getClass().getName() : "null"));
    }

    public /* synthetic */ ᛶᲀᛸᛱ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    public ᛶᲀᛸᛱ(ᲀᛸᲁᛱ r1, ᛳᛲᛴᲀ r2) {
        this.ᛴᛱᛲᛵ = (byte) 7;
        this.ᛲᛲᛸᲈ = r1;
    }
}

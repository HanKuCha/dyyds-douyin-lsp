package yyds;

import android.graphics.Bitmap;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛶᛶᲁ {
    public static final Bitmap.Config[] ᛲᛲᛸᲈ;
    public static final Bitmap.Config[] ᛴᛱᛲᛵ;
    public static final Bitmap.Config[] ᛸᛲᛵᲁ;
    public static final Bitmap.Config[] ᲁᲈᲁᛶ;
    public static final Bitmap.Config[] ᲇᛸᛵᛶ;
    public final ᲇᛴᛲᲇ ᛶᛴᛵᲁ = new ᲇᛴᛲᲇ((byte) 1);
    public final ᛸᛴᲇ ᲈᛵᲇᛶ = new ᛸᛴᲇ((byte) 28);
    public final HashMap ᲇᛲᛲᛳ = new HashMap();

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        ᛸᛲᛵᲁ = configArr;
        ᲇᛸᛵᛶ = configArr;
        ᛴᛱᛲᛵ = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        ᛲᛲᛸᲈ = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        ᲁᲈᲁᛶ = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String ᲇᛲᛲᛳ(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", sortedSizes=(");
        HashMap map = this.ᲇᛲᛲᛳ;
        for (Map.Entry entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!map.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }

    public final void ᛶᛴᛵᲁ(Integer num, Bitmap bitmap) {
        NavigableMap navigableMap = ᛸᛲᛵᲁ(bitmap.getConfig());
        Integer num2 = (Integer) navigableMap.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMap.remove(num);
                return;
            } else {
                navigableMap.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        StringBuilder sb = new StringBuilder("Tried to decrement empty size, size: ");
        sb.append(num);
        String str = ᲇᛲᛲᛳ(ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap), bitmap.getConfig());
        sb.append(", removed: ");
        sb.append(str);
        sb.append(", this: ");
        sb.append(this);
        throw new NullPointerException(sb.toString());
    }

    public final NavigableMap ᛸᛲᛵᲁ(Bitmap.Config config) {
        HashMap map = this.ᲇᛲᛲᛳ;
        NavigableMap navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    public final void ᲇᛸᛵᛶ(Bitmap bitmap) {
        int i = ᲀᛵᛴᛶ.ᛲᛴᲁᛷ(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        ᲇᛴᛲᲇ r2 = this.ᛶᛴᛵᲁ;
        ᛸᛱᲀᲇ r3 = (ᛸᛱᲀᲇ) ((ArrayDeque) r2.ᛴᛱᛲᛵ).poll();
        if (r3 == null) {
            r3 = r2.ᲀᛵᛵᲁ();
        }
        ᛵᛳᛵᛴ r4 = (ᛵᛳᛵᛴ) r3;
        r4.ᲈᛵᲇᛶ = i;
        r4.ᲇᛲᛲᛳ = config;
        this.ᲈᛵᲇᛶ.ᛷᲀᛴᛱ(r4, bitmap);
        NavigableMap navigableMap = ᛸᛲᛵᲁ(bitmap.getConfig());
        Integer num = (Integer) navigableMap.get(Integer.valueOf(r4.ᲈᛵᲇᛶ));
        navigableMap.put(Integer.valueOf(r4.ᲈᛵᲇᛶ), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final Bitmap ᲈᛵᲇᛶ(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int i3 = ᲀᛵᛴᛶ.ᛵᛷᛶ(config) * i * i2;
        ᲇᛴᛲᲇ r0 = this.ᛶᛴᛵᲁ;
        ArrayDeque arrayDeque = (ArrayDeque) r0.ᛴᛱᛲᛵ;
        ᛸᛱᲀᲇ r3 = (ᛸᛱᲀᲇ) arrayDeque.poll();
        if (r3 == null) {
            r3 = r0.ᲀᛵᛵᲁ();
        }
        ᛵᛳᛵᛴ r4 = (ᛵᛳᛵᛴ) r3;
        r4.ᲈᛵᲇᛶ = i3;
        r4.ᲇᛲᛲᛳ = config;
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = ᲇᛸᛵᛶ;
        } else {
            int i4 = ᛴᲀᛷᛳ.ᛶᛴᛵᲁ[config.ordinal()];
            if (i4 == 1) {
                configArr = ᛸᛲᛵᲁ;
            } else if (i4 == 2) {
                configArr = ᛴᛱᛲᛵ;
            } else if (i4 != 3) {
                configArr = i4 != 4 ? new Bitmap.Config[]{config} : ᲁᲈᲁᛶ;
            } else {
                configArr = ᛲᛲᛸᲈ;
            }
        }
        for (Bitmap.Config config2 : configArr) {
            Integer num = (Integer) ᛸᛲᛵᲁ(config2).ceilingKey(Integer.valueOf(i3));
            if (num != null && num.intValue() <= (i3 << 3)) {
                if (num.intValue() == i3 && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                r0.ᛴᛱᛲᛵ(r4);
                int iIntValue = num.intValue();
                ᛸᛱᲀᲇ r2 = (ᛸᛱᲀᲇ) arrayDeque.poll();
                if (r2 == null) {
                    r2 = r0.ᲀᛵᛵᲁ();
                }
                r4 = (ᛵᛳᛵᛴ) r2;
                r4.ᲈᛵᲇᛶ = iIntValue;
                r4.ᲇᛲᛲᛳ = config2;
                break;
            }
        }
        Bitmap bitmap = (Bitmap) this.ᲈᛵᲇᛶ.ᲈᛶᛱᛳ(r4);
        if (bitmap != null) {
            ᛶᛴᛵᲁ(Integer.valueOf(r4.ᲈᛵᲇᛶ), bitmap);
            bitmap.reconfigure(i, i2, config);
        }
        return bitmap;
    }
}

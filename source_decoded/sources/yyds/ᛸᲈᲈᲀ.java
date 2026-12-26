package yyds;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲈᲈᲀ extends ᛶᛶᛲᛵ {
    public final /* synthetic */ byte ᲈᛵᲇᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛸᲈᲈᲀ(ᛸᲀᲈᛷ r1, byte b) {
        super(r1);
        this.ᲈᛵᲇᛶ = b;
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final ᛶᛶᛲᛵ ᛲᛲᛸᲈ(String str) {
        switch (this.ᲈᛵᲇᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return (ᛸᲈᲈᲀ) this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ;
            case 1:
                return (ᛸᲈᲈᲀ) this.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ;
            default:
                return super.ᛲᛲᛸᲈ(str);
        }
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final ᛶᛶᛲᛵ ᛴᛱᛲᛵ(String str) {
        switch (this.ᲈᛵᲇᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return (ᛸᲈᲈᲀ) this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ;
            case 1:
                return (ᛸᲈᲈᲀ) this.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ;
            default:
                return super.ᛴᛱᛲᛵ(str);
        }
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final void ᛶᛴᛵᲁ(Object obj, Object obj2) {
        switch (this.ᲈᛵᲇᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛲᲈᲇᛲ) obj).add(obj2);
                break;
            case 1:
                ((ᛲᲈᲇᛲ) obj).add(obj2);
                break;
            default:
                super.ᛶᛴᛵᲁ(obj, obj2);
                break;
        }
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final Object ᛸᛲᛵᲁ() {
        switch (this.ᲈᛵᲇᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛶᛴᛱᲀ();
            case 1:
                return new LinkedHashMap();
            default:
                return super.ᛸᛲᛵᲁ();
        }
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final Object ᲇᛲᛲᛳ() {
        switch (this.ᲈᛵᲇᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛲᲈᲇᛲ();
            case 1:
                return new ᛲᲈᲇᛲ();
            default:
                return super.ᲇᛲᛲᛳ();
        }
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final void ᲇᛸᛵᛶ(Object obj, String str, Object obj2) {
        switch (this.ᲈᛵᲇᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛶᛴᛱᲀ) obj).put(str, obj2);
                break;
            case 1:
                ((Map) obj).put(str, obj2);
                break;
            default:
                super.ᲇᛸᛵᛶ(obj, str, obj2);
                break;
        }
    }

    @Override // yyds.ᛶᛶᛲᛵ
    public final Object ᲈᛵᲇᛶ(Object obj) {
        switch (this.ᲈᛵᲇᛶ) {
            case 2:
                if (obj != null) {
                    return new BigDecimal(obj.toString());
                }
                return null;
            case 3:
                if (obj != null) {
                    return new BigInteger(obj.toString());
                }
                return null;
            case 4:
                if (obj == null) {
                    return null;
                }
                if (Boolean.class.isAssignableFrom(obj.getClass())) {
                    return (Boolean) obj;
                }
                ᛶᲀᲁᛲ.ᛴᛱᛲᛵ(obj.getClass(), Boolean.class.getName());
                return null;
            case 5:
                if (obj == null) {
                    return null;
                }
                if (Date.class.isAssignableFrom(obj.getClass())) {
                    return (Date) obj;
                }
                if (Long.class.isAssignableFrom(obj.getClass())) {
                    return new Date(((Long) obj).longValue());
                }
                if (!String.class.isAssignableFrom(obj.getClass())) {
                    ᛶᲀᲁᛲ.ᛴᛱᛲᛵ(obj.getClass(), Date.class.getName());
                    return null;
                }
                try {
                    return DateFormat.getInstance().parse(obj.toString());
                } catch (ParseException e) {
                    throw new ᛲᛲᛴᛱ(e);
                }
            case 6:
                if (obj == null) {
                    return null;
                }
                if (Double.class.isAssignableFrom(obj.getClass())) {
                    return (Double) obj;
                }
                if (Integer.class.isAssignableFrom(obj.getClass())) {
                    return Double.valueOf(((Integer) obj).doubleValue());
                }
                if (Long.class.isAssignableFrom(obj.getClass())) {
                    return Double.valueOf(((Long) obj).doubleValue());
                }
                if (BigDecimal.class.isAssignableFrom(obj.getClass())) {
                    return Double.valueOf(((BigDecimal) obj).doubleValue());
                }
                if (Float.class.isAssignableFrom(obj.getClass())) {
                    return Double.valueOf(((Float) obj).doubleValue());
                }
                if (String.class.isAssignableFrom(obj.getClass())) {
                    return Double.valueOf(obj.toString());
                }
                ᛶᲀᲁᛲ.ᛴᛱᛲᛵ(obj.getClass(), Double.class.getName());
                return null;
            case 7:
                if (obj == null) {
                    return null;
                }
                if (Float.class.isAssignableFrom(obj.getClass())) {
                    return (Float) obj;
                }
                if (Integer.class.isAssignableFrom(obj.getClass())) {
                    return Float.valueOf(((Integer) obj).floatValue());
                }
                if (Long.class.isAssignableFrom(obj.getClass())) {
                    return Float.valueOf(((Long) obj).floatValue());
                }
                if (BigDecimal.class.isAssignableFrom(obj.getClass())) {
                    return Float.valueOf(((BigDecimal) obj).floatValue());
                }
                if (Double.class.isAssignableFrom(obj.getClass())) {
                    return Float.valueOf(((Double) obj).floatValue());
                }
                if (String.class.isAssignableFrom(obj.getClass())) {
                    return Float.valueOf(obj.toString());
                }
                ᛶᲀᲁᛲ.ᛴᛱᛲᛵ(obj.getClass(), Float.class.getName());
                return null;
            case 8:
                if (obj == null) {
                    return null;
                }
                if (Integer.class.isAssignableFrom(obj.getClass())) {
                    return (Integer) obj;
                }
                if (Long.class.isAssignableFrom(obj.getClass())) {
                    return Integer.valueOf(((Long) obj).intValue());
                }
                if (Double.class.isAssignableFrom(obj.getClass())) {
                    return Integer.valueOf(((Double) obj).intValue());
                }
                if (BigDecimal.class.isAssignableFrom(obj.getClass())) {
                    return Integer.valueOf(((BigDecimal) obj).intValue());
                }
                if (Float.class.isAssignableFrom(obj.getClass())) {
                    return Integer.valueOf(((Float) obj).intValue());
                }
                if (String.class.isAssignableFrom(obj.getClass())) {
                    return Integer.valueOf(obj.toString());
                }
                ᛶᲀᲁᛲ.ᛴᛱᛲᛵ(obj.getClass(), Integer.class.getName());
                return null;
            case 9:
                if (obj == null) {
                    return null;
                }
                if (Long.class.isAssignableFrom(obj.getClass())) {
                    return (Long) obj;
                }
                if (Integer.class.isAssignableFrom(obj.getClass())) {
                    return Long.valueOf(((Integer) obj).longValue());
                }
                if (Double.class.isAssignableFrom(obj.getClass())) {
                    return Long.valueOf(((Double) obj).longValue());
                }
                if (BigDecimal.class.isAssignableFrom(obj.getClass())) {
                    return Long.valueOf(((BigDecimal) obj).longValue());
                }
                if (Float.class.isAssignableFrom(obj.getClass())) {
                    return Long.valueOf(((Float) obj).longValue());
                }
                if (String.class.isAssignableFrom(obj.getClass())) {
                    return Long.valueOf(obj.toString());
                }
                ᛶᲀᲁᛲ.ᛴᛱᛲᛵ(obj.getClass(), Long.class.getName());
                return null;
            case 10:
                if (obj != null) {
                    return obj.toString();
                }
                return null;
            default:
                return obj;
        }
    }
}

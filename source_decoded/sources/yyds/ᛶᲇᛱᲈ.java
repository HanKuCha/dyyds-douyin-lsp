package yyds;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲇᛱᲈ extends ᛷᛳᲈᛲ {
    public final Serializable ᛴᛱᛲᛵ;

    public ᛶᲇᛱᲈ(Boolean bool) {
        this.ᛴᛱᛲᛵ = bool;
    }

    public static boolean ᛴᛱᛲᛵ(ᛶᲇᛱᲈ r1) {
        Serializable serializable = r1.ᛴᛱᛲᛵ;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ᛶᲇᛱᲈ.class != obj.getClass()) {
            return false;
        }
        ᛶᲇᛱᲈ r4 = (ᛶᲇᛱᲈ) obj;
        Serializable serializable = r4.ᛴᛱᛲᛵ;
        boolean z = ᛴᛱᛲᛵ(this);
        Serializable serializable2 = this.ᛴᛱᛲᛵ;
        if (z && ᛴᛱᛲᛵ(r4)) {
            if ((serializable2 instanceof BigInteger) || (serializable instanceof BigInteger)) {
                return ᛸᛲᛵᲁ().equals(r4.ᛸᛲᛵᲁ());
            }
            return ᲇᛸᛵᛶ().longValue() == r4.ᲇᛸᛵᛶ().longValue();
        }
        if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
            return serializable2.equals(serializable);
        }
        if ((serializable2 instanceof BigDecimal) && (serializable instanceof BigDecimal)) {
            return (serializable2 instanceof BigDecimal ? (BigDecimal) serializable2 : ᛳᛲᛵᲁ.ᛸᛴᲈᛳ(ᲇᛲᛲᛳ())).compareTo(serializable instanceof BigDecimal ? (BigDecimal) serializable : ᛳᛲᛵᲁ.ᛸᛴᲈᛳ(r4.ᲇᛲᛲᛳ())) == 0;
        }
        double dDoubleValue = serializable2 instanceof Number ? ᲇᛸᛵᛶ().doubleValue() : Double.parseDouble(ᲇᛲᛲᛳ());
        double dDoubleValue2 = serializable instanceof Number ? r4.ᲇᛸᛵᛶ().doubleValue() : Double.parseDouble(r4.ᲇᛲᛲᛳ());
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        if (ᛴᛱᛲᛵ(this)) {
            jDoubleToLongBits = ᲇᛸᛵᛶ().longValue();
        } else {
            Serializable serializable = this.ᛴᛱᛲᛵ;
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(ᲇᛸᛵᛶ().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    @Override // yyds.ᛷᛳᲈᛲ
    public final int ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ instanceof Number ? ᲇᛸᛵᛶ().intValue() : Integer.parseInt(ᲇᛲᛲᛳ());
    }

    public final BigInteger ᛸᛲᛵᲁ() {
        Serializable serializable = this.ᛴᛱᛲᛵ;
        if (serializable instanceof BigInteger) {
            return (BigInteger) serializable;
        }
        if (ᛴᛱᛲᛵ(this)) {
            return BigInteger.valueOf(ᲇᛸᛵᛶ().longValue());
        }
        String str = ᲇᛲᛲᛳ();
        ᛳᛲᛵᲁ.ᲇᛲᛲᛳ(str);
        return new BigInteger(str);
    }

    @Override // yyds.ᛷᛳᲈᛲ
    public final String ᲇᛲᛲᛳ() {
        Serializable serializable = this.ᛴᛱᛲᛵ;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return ᲇᛸᛵᛶ().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public final Number ᲇᛸᛵᛶ() {
        Serializable serializable = this.ᛴᛱᛲᛵ;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new ᛸᛲᲇᲈ((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public ᛶᲇᛱᲈ(Number number) {
        this.ᛴᛱᛲᛵ = number;
    }

    public ᛶᲇᛱᲈ(String str) {
        this.ᛴᛱᛲᛵ = str;
    }
}

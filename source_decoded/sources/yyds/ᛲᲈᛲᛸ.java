package yyds;

import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲈᛲᛸ {
    public static final ᲈᛲᛶᛱ ᲈᛵᲇᛶ = ᛸᛵᛱᛶ.ᲈᛵᲇᛶ(ᛲᲈᛲᛸ.class);
    public ᲁᛷᛸᛸ ᛶᛴᛵᲁ;

    public static boolean ᛶᛴᛵᲁ(char c) {
        return c == '<' || c == '>' || c == '=' || c == '~' || c == '!';
    }

    public final ᲀᛷᛱᛸ ᛲᛲᛸᲈ() {
        ᲁᛷᛸᛸ r4 = this.ᛶᛴᛵᲁ;
        int i = r4.ᛲᛲᛸᲈ;
        String str = (String) r4.ᛸᛳᛱᛷ;
        while (r4.ᛲᛴᲁᛷ(r4.ᛲᛲᛸᲈ)) {
            char cCharAt = str.charAt(r4.ᛲᛲᛸᲈ);
            if (!Character.isDigit(cCharAt) && cCharAt != '-' && cCharAt != '.' && cCharAt != 'E' && cCharAt != 'e') {
                break;
            }
            r4.ᲇᲈᛱᛵ(1);
        }
        CharSequence charSequenceSubSequence = str.subSequence(i, r4.ᛲᛲᛸᲈ);
        ᲈᛵᲇᛶ.ᛴᛱᛲᛵ("NumberLiteral from {} to {} -> [{}]", Integer.valueOf(i), Integer.valueOf(r4.ᛲᛲᛸᲈ), charSequenceSubSequence);
        return new ᲀᛷᛱᛸ(charSequenceSubSequence);
    }

    public final ᛲᛶᛴᲇ ᛴᛱᛲᛵ() {
        int i;
        ᲁᛷᛸᛸ r0 = this.ᛶᛴᛵᲁ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(ᛸᛲᛵᲁ());
        while (true) {
            i = r0.ᛲᛲᛸᲈ;
            if (!r0.ᲁᛱᲇᛳ("||")) {
                break;
            }
            arrayList.add(ᛸᛲᛵᲁ());
        }
        r0.ᛲᛲᛸᲈ = i;
        return 1 == arrayList.size() ? (ᛲᛶᛴᲇ) arrayList.get(0) : new ᛸᛴᲁᛳ(3, arrayList);
    }

    public final ᛸᛶᲁᛲ ᛷᲈᛸᲀ() {
        ᲁᛷᛸᛸ r0 = this.ᛶᛴᛵᲁ;
        r0.ᛳᲈᲁᛲ();
        char c = r0.ᲇᛸᛵᛶ();
        if (c == '!') {
            r0.ᲇᲈᛱᛵ(1);
            r0.ᛳᲈᲁᛲ();
            char c2 = r0.ᲇᛸᛵᛶ();
            if (c2 == '$') {
                return ᲁᲈᲁᛶ();
            }
            if (c2 == '@') {
                return ᲁᲈᲁᛶ();
            }
            throw new ᲁᛸᲇᛶ(String.format("Unexpected character: %c", '!'));
        }
        if (c == '$') {
            return ᲁᲈᲁᛶ();
        }
        if (c == '@') {
            return ᲁᲈᲁᛶ();
        }
        r0.ᛳᲈᲁᛲ();
        String str = (String) r0.ᛸᛳᛱᛷ;
        char c3 = r0.ᲇᛸᛵᛶ();
        if (c3 == '\"') {
            return ᲀᛵᛵᲁ('\"');
        }
        if (c3 == '\'') {
            return ᲀᛵᛵᲁ('\'');
        }
        if (c3 == '-') {
            return ᛲᛲᛸᲈ();
        }
        ᲈᛲᛶᛱ r4 = ᲈᛵᲇᛶ;
        if (c3 != '/') {
            if (c3 == '[') {
                return ᲇᛲᛲᛳ();
            }
            if (c3 == 'f') {
                return ᲈᛵᲇᛶ();
            }
            if (c3 != 'n') {
                if (c3 != 't') {
                    return c3 != '{' ? ᛲᛲᛸᲈ() : ᲇᛲᛲᛳ();
                }
                return ᲈᛵᲇᛶ();
            }
            int i = r0.ᛲᛲᛸᲈ;
            if (r0.ᲇᛸᛵᛶ() == 'n' && r0.ᛲᛴᲁᛷ(r0.ᛲᛲᛸᲈ + 3)) {
                int i2 = r0.ᛲᛲᛸᲈ;
                CharSequence charSequenceSubSequence = str.subSequence(i2, i2 + 4);
                if ("null".equals(charSequenceSubSequence.toString())) {
                    r4.ᛴᛱᛲᛵ("NullLiteral from {} to {} -> [{}]", Integer.valueOf(i), Integer.valueOf(r0.ᛲᛲᛸᲈ + 3), charSequenceSubSequence);
                    r0.ᲇᲈᛱᛵ(charSequenceSubSequence.length());
                    return ᛶᛵᛸᲀ.ᛶᛴᛵᲁ;
                }
            }
            throw new ᲁᛸᲇᛶ("Expected <null> value");
        }
        int i3 = r0.ᛲᛲᛸᲈ;
        int length = r0.ᛸᛴᲈᛳ('/', i3);
        if (length == -1) {
            ᛱᛶᲁᛸ.ᲁᲈᲁᛶ(r0, "Pattern not closed. Expected / in ");
            return null;
        }
        int i4 = length + 1;
        if (r0.ᛲᛴᲁᛷ(i4)) {
            int i5 = i4;
            while (r0.ᛲᛴᲁᛷ(i5) && ᲁᛴᛸᛱ.ᛶᛴᛵᲁ(new char[]{str.charAt(i5)}) > 0) {
                i5++;
            }
            if (i5 > length) {
                length += str.subSequence(i4, i5).length();
            }
        }
        int i6 = length + 1;
        r0.ᛲᛲᛸᲈ = i6;
        CharSequence charSequenceSubSequence2 = str.subSequence(i3, i6);
        r4.ᛴᛱᛲᛵ("PatternNode from {} to {} -> [{}]", Integer.valueOf(i3), Integer.valueOf(r0.ᛲᛲᛸᲈ), charSequenceSubSequence2);
        return new ᲇᛶᛶᲇ(charSequenceSubSequence2);
    }

    public final ᛲᛶᛴᲇ ᛸᛲᛵᲁ() {
        int i;
        ᲁᛷᛸᛸ r0 = this.ᛶᛴᛵᲁ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(ᲇᛸᛵᛶ());
        while (true) {
            i = r0.ᛲᛲᛸᲈ;
            if (!r0.ᲁᛱᲇᛳ("&&")) {
                break;
            }
            arrayList.add(ᲇᛸᛵᛶ());
        }
        r0.ᛲᛲᛸᲈ = i;
        return 1 == arrayList.size() ? (ᛲᛶᛴᲇ) arrayList.get(0) : new ᛸᛴᲁᛳ(1, arrayList);
    }

    public final ᛵᛲᲇᲁ ᛸᛳᛱᛷ() {
        ᲁᛷᛸᛸ r6 = this.ᛶᛴᛵᲁ;
        r6.ᛳᲈᲁᛲ();
        int i = r6.ᛲᛲᛸᲈ;
        if (ᛶᛴᛵᲁ(r6.ᲇᛸᛵᛶ())) {
            while (r6.ᛲᛴᲁᛷ(r6.ᛲᛲᛸᲈ) && ᛶᛴᛵᲁ(r6.ᲇᛸᛵᛶ())) {
                r6.ᲇᲈᛱᛵ(1);
            }
        } else {
            while (r6.ᛲᛴᲁᛷ(r6.ᛲᛲᛸᲈ) && r6.ᲇᛸᛵᛶ() != ' ') {
                r6.ᲇᲈᛱᛵ(1);
            }
        }
        CharSequence charSequenceSubSequence = ((String) r6.ᛸᛳᛱᛷ).subSequence(i, r6.ᛲᛲᛸᲈ);
        ᲈᛵᲇᛶ.ᛴᛱᛲᛵ("Operator from {} to {} -> [{}]", Integer.valueOf(i), Integer.valueOf(r6.ᛲᛲᛸᲈ - 1), charSequenceSubSequence);
        String string = charSequenceSubSequence.toString();
        String upperCase = string.toUpperCase(Locale.ROOT);
        for (ᛵᛲᲇᲁ r4 : ᛵᛲᲇᲁ.values()) {
            if (r4.ᛴᛱᛲᛵ.equals(upperCase)) {
                return r4;
            }
        }
        throw new ᲁᛸᲇᛶ(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Filter operator ", string, " is not supported!"));
    }

    public final ᛵᛳᲇᛸ ᲀᛵᛵᲁ(char c) {
        ᲁᛷᛸᛸ r3 = this.ᛶᛴᛵᲁ;
        int i = r3.ᛲᛲᛸᲈ;
        int i2 = r3.ᛸᛴᲈᛳ(c, i);
        if (i2 == -1) {
            throw new ᲁᛸᲇᛶ("String literal does not have matching quotes. Expected " + c + " in " + r3);
        }
        int i3 = i2 + 1;
        r3.ᛲᛲᛸᲈ = i3;
        CharSequence charSequenceSubSequence = ((String) r3.ᛸᛳᛱᛷ).subSequence(i, i3);
        ᲈᛵᲇᛶ.ᛴᛱᛲᛵ("StringLiteral from {} to {} -> [{}]", Integer.valueOf(i), Integer.valueOf(r3.ᛲᛲᛸᲈ), charSequenceSubSequence);
        return new ᛵᛳᲇᛸ(charSequenceSubSequence, true);
    }

    public final ᲀᛶᛱᛶ ᲁᲈᲁᛶ() {
        boolean z;
        int i;
        ᲁᛷᛸᛸ r11 = this.ᛶᛴᛵᲁ;
        int i2 = r11.ᛲᛲᛸᲈ;
        String str = (String) r11.ᛸᛳᛱᛷ;
        int i3 = r11.ᲁᛵᲀᛵ(i2);
        char cCharAt = i3 == -1 ? ' ' : str.charAt(i3);
        int i4 = r11.ᛲᛲᛸᲈ;
        r11.ᲇᲈᛱᛵ(1);
        while (r11.ᛲᛴᲁᛷ(r11.ᛲᛲᛸᲈ)) {
            if (r11.ᲇᛸᛵᛶ() == '[') {
                int i5 = r11.ᛵᛷᛶ(r11.ᛲᛲᛸᲈ, '[', ']', false);
                if (i5 == -1) {
                    ᛱᛶᲁᛸ.ᲁᲈᲁᛶ(r11, "Square brackets does not match in filter ");
                    return null;
                }
                r11.ᛲᛲᛸᲈ = i5 + 1;
            }
            if (r11.ᲇᛸᛵᛶ() != ')' || r11.ᲇᛸᛵᛶ() != ')' || (i = r11.ᲁᛵᲀᛵ(r11.ᛲᛲᛸᲈ)) == -1 || str.charAt(i) != '(') {
                z = false;
                break;
            }
            while (true) {
                i--;
                if (!r11.ᛲᛴᲁᛷ(i) || i <= i4) {
                    z = false;
                    break;
                }
                if (str.charAt(i) == '.') {
                    z = true;
                    break;
                }
            }
            boolean z2 = r11.ᲇᛸᛵᛶ() == ')' && !z;
            if (!r11.ᛲᛴᲁᛷ(r11.ᛲᛲᛸᲈ) || ᛶᛴᛵᲁ(r11.ᲇᛸᛵᛶ()) || r11.ᲇᛸᛵᛶ() == ' ' || z2) {
                break;
            }
            r11.ᲇᲈᛱᛵ(1);
        }
        return new ᲀᛶᛱᛶ(str.subSequence(i4, r11.ᛲᛲᛸᲈ), cCharAt != '!');
    }

    public final ᛷᛵᲈᲀ ᲇᛲᛲᛳ() {
        ᲁᛷᛸᛸ r5 = this.ᛶᛴᛵᲁ;
        int i = r5.ᛲᛲᛸᲈ;
        char c = r5.ᲇᛸᛵᛶ();
        int i2 = r5.ᛵᛷᛶ(r5.ᛲᛲᛸᲈ, c, c == '[' ? ']' : '}', false);
        if (i2 == -1) {
            ᛱᛶᲁᛸ.ᲁᲈᲁᛶ(r5, "String not closed. Expected ' in ");
            return null;
        }
        int i3 = i2 + 1;
        r5.ᛲᛲᛸᲈ = i3;
        CharSequence charSequenceSubSequence = ((String) r5.ᛸᛳᛱᛷ).subSequence(i, i3);
        ᲈᛵᲇᛶ.ᛴᛱᛲᛵ("JsonLiteral from {} to {} -> [{}]", Integer.valueOf(i), Integer.valueOf(r5.ᛲᛲᛸᲈ), charSequenceSubSequence);
        return new ᛷᛵᲈᲀ(charSequenceSubSequence);
    }

    public final ᛲᛶᛴᲇ ᲇᛸᛵᛶ() {
        ᲁᛷᛸᛸ r0 = this.ᛶᛴᛵᲁ;
        r0.ᛳᲈᲁᛲ();
        int i = r0.ᛲᛲᛸᲈ;
        r0.ᛳᲈᲁᛲ();
        if (r0.ᛷᲈᛸᲀ('!')) {
            r0.ᲇᲈᛷᲈ('!');
            r0.ᛳᲈᲁᛲ();
            char c = r0.ᲇᛸᛵᛶ();
            if (c != '$' && c != '@') {
                return new ᛸᛴᲁᛳ(ᲇᛸᛵᛶ());
            }
            r0.ᛲᛲᛸᲈ = i;
        }
        r0.ᛳᲈᲁᛲ();
        if (r0.ᛷᲈᛸᲀ('(')) {
            r0.ᲇᲈᛷᲈ('(');
            ᛲᛶᛴᲇ r5 = ᛴᛱᛲᛵ();
            r0.ᲇᲈᛷᲈ(')');
            return r5;
        }
        ᛸᛶᲁᛲ r1 = ᛷᲈᛸᲀ();
        try {
            return new ᲈᲀᲈ(r1, ᛸᛳᛱᛷ(), ᛷᲈᛸᲀ());
        } catch (ᲁᛸᲇᛶ unused) {
            r0.ᛲᛲᛸᲈ = r0.ᛲᛲᛸᲈ;
            ᲀᛶᛱᛶ r6 = r1.ᛴᛱᛲᛵ();
            boolean z = r6.ᲁᲈᲁᛶ;
            return new ᲈᲀᲈ(new ᲀᛶᛱᛶ(r6.ᛴᛱᛲᛵ, true, z), ᛵᛲᲇᲁ.ᛵᲇᛴᲇ, z ? ᛶᛵᛸᲀ.ᲈᛵᲇᛶ : ᛶᛵᛸᲀ.ᲇᛲᛲᛳ);
        }
    }

    public final ᛶᲈᛶᛶ ᲈᛵᲇᛶ() {
        ᲁᛷᛸᛸ r5 = this.ᛶᛴᛵᲁ;
        int i = r5.ᛲᛲᛸᲈ;
        char c = r5.ᲇᛸᛵᛶ();
        int i2 = r5.ᛲᛲᛸᲈ;
        int i3 = c == 't' ? i2 + 3 : i2 + 4;
        if (!r5.ᛲᛴᲁᛷ(i3)) {
            throw new ᲁᛸᲇᛶ("Expected boolean literal");
        }
        CharSequence charSequenceSubSequence = ((String) r5.ᛸᛳᛱᛷ).subSequence(i, i3 + 1);
        if (!charSequenceSubSequence.equals("true") && !charSequenceSubSequence.equals("false")) {
            throw new ᲁᛸᲇᛶ("Expected boolean literal");
        }
        r5.ᲇᲈᛱᛵ(charSequenceSubSequence.length());
        ᲈᛵᲇᛶ.ᛴᛱᛲᛵ("BooleanLiteral from {} to {} -> [{}]", Integer.valueOf(i), Integer.valueOf(i3), charSequenceSubSequence);
        return Boolean.parseBoolean(charSequenceSubSequence.toString()) ? ᛶᛵᛸᲀ.ᲈᛵᲇᛶ : ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
    }
}

package yyds;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛵᲈᲀ extends ᛸᛶᲁᛲ {
    public final boolean ᛲᛲᛸᲈ = false;
    public final Object ᛴᛱᛲᛵ;

    public ᛷᛵᲈᲀ(CharSequence charSequence) {
        this.ᛴᛱᛲᛵ = charSequence.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᛵᲈᲀ)) {
            return false;
        }
        Object obj2 = ((ᛷᛵᲈᲀ) obj).ᛴᛱᛲᛵ;
        Object obj3 = this.ᛴᛱᛲᛵ;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final String toString() {
        return this.ᛴᛱᛲᛵ.toString();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c  */
    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:58:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:0x010f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0112  */
    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Code duplicated, block: B:63:0x011f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0123  */
    /* JADX WARN: Code duplicated, block: B:77:0x0133 A[SYNTHETIC] */
    public final ᛸᛶᲁᛲ ᛷᲈᛸᲀ() {
        Object obj;
        Object obj2;
        String strTrim;
        char cCharAt;
        char cCharAt2;
        if (!(ᲁᲈᛳᛸ() instanceof List)) {
            return ᛶᛵᛸᲀ.ᛸᛲᛵᲁ;
        }
        List listUnmodifiableList = Collections.unmodifiableList((List) ᲁᲈᛳᛸ());
        ᛲᲁᲁᛵ r0 = new ᛲᲁᲁᛵ();
        r0.ᛴᛱᛲᛵ = new ArrayList();
        for (Object obj3 : listUnmodifiableList) {
            ArrayList arrayList = r0.ᛴᛱᛲᛵ;
            if (obj3 == null) {
                obj2 = ᛶᛵᛸᲀ.ᛶᛴᛵᲁ;
            } else if (obj3 instanceof ᛸᛶᲁᛲ) {
                obj2 = (ᛸᛶᲁᛲ) obj3;
            } else {
                if (obj3 instanceof Class) {
                    obj = new ᛱᲇᲈᲁ((Class) obj3);
                } else {
                    boolean z = obj3 instanceof String;
                    if (z) {
                        String strTrim2 = obj3.toString().trim();
                        if (strTrim2.length() > 0 && ((cCharAt2 = strTrim2.charAt(0)) == '@' || cCharAt2 == '$')) {
                            try {
                                ᲇᛱᛳᛶ.ᛶᛲᲁᲀ(strTrim2, new ᛶᲈᛷᛴ[0]);
                                obj = new ᲀᛶᛱᛶ(obj3.toString(), false);
                            } catch (Exception unused) {
                                if (z) {
                                    strTrim = obj3.toString().trim();
                                    if (strTrim.length() > 1) {
                                        cCharAt = strTrim.charAt(0);
                                        char cCharAt3 = strTrim.charAt(strTrim.length() - 1);
                                        if (cCharAt != '[') {
                                            if (z) {
                                                obj = new ᛵᛳᲇᛸ(obj3.toString(), true);
                                            } else if (obj3 instanceof Character) {
                                                obj = new ᛵᛳᲇᛸ(obj3.toString(), false);
                                            } else if (obj3 instanceof Number) {
                                                obj = new ᲀᛷᛱᛸ(obj3.toString());
                                            } else if (obj3 instanceof Boolean) {
                                                if (Boolean.parseBoolean(obj3.toString().toString())) {
                                                    obj2 = ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
                                                } else {
                                                    obj2 = ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
                                                }
                                            } else if (obj3 instanceof Pattern) {
                                                obj = new ᲇᛶᛶᲇ((Pattern) obj3);
                                            } else {
                                                if (obj3 instanceof OffsetDateTime) {
                                                    throw new ᲀᛸᛳᲀ("Could not determine value type");
                                                }
                                                obj = new ᛸᲁᛶᲇ(obj3.toString());
                                            }
                                        } else if (z) {
                                            obj = new ᛵᛳᲇᛸ(obj3.toString(), true);
                                        } else if (obj3 instanceof Character) {
                                            obj = new ᛵᛳᲇᛸ(obj3.toString(), false);
                                        } else if (obj3 instanceof Number) {
                                            obj = new ᲀᛷᛱᛸ(obj3.toString());
                                        } else if (obj3 instanceof Boolean) {
                                            if (Boolean.parseBoolean(obj3.toString().toString())) {
                                                obj2 = ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
                                            } else {
                                                obj2 = ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
                                            }
                                        } else if (obj3 instanceof Pattern) {
                                            obj = new ᲇᛶᛶᲇ((Pattern) obj3);
                                        } else {
                                            if (obj3 instanceof OffsetDateTime) {
                                                throw new ᲀᛸᛳᲀ("Could not determine value type");
                                            }
                                            obj = new ᛸᲁᛶᲇ(obj3.toString());
                                        }
                                    } else if (z) {
                                        obj = new ᛵᛳᲇᛸ(obj3.toString(), true);
                                    } else if (obj3 instanceof Character) {
                                        obj = new ᛵᛳᲇᛸ(obj3.toString(), false);
                                    } else if (obj3 instanceof Number) {
                                        obj = new ᲀᛷᛱᛸ(obj3.toString());
                                    } else if (obj3 instanceof Boolean) {
                                        if (Boolean.parseBoolean(obj3.toString().toString())) {
                                            obj2 = ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
                                        } else {
                                            obj2 = ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
                                        }
                                    } else if (obj3 instanceof Pattern) {
                                        obj = new ᲇᛶᛶᲇ((Pattern) obj3);
                                    } else {
                                        if (obj3 instanceof OffsetDateTime) {
                                            throw new ᲀᛸᛳᲀ("Could not determine value type");
                                        }
                                        obj = new ᛸᲁᛶᲇ(obj3.toString());
                                    }
                                } else if (z) {
                                    obj = new ᛵᛳᲇᛸ(obj3.toString(), true);
                                } else if (obj3 instanceof Character) {
                                    obj = new ᛵᛳᲇᛸ(obj3.toString(), false);
                                } else if (obj3 instanceof Number) {
                                    obj = new ᲀᛷᛱᛸ(obj3.toString());
                                } else if (obj3 instanceof Boolean) {
                                    if (Boolean.parseBoolean(obj3.toString().toString())) {
                                        obj2 = ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
                                    } else {
                                        obj2 = ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
                                    }
                                } else if (obj3 instanceof Pattern) {
                                    obj = new ᲇᛶᛶᲇ((Pattern) obj3);
                                } else {
                                    if (obj3 instanceof OffsetDateTime) {
                                        throw new ᲀᛸᛳᲀ("Could not determine value type");
                                    }
                                    obj = new ᛸᲁᛶᲇ(obj3.toString());
                                }
                                arrayList.add(obj2);
                            }
                        } else if (z) {
                            strTrim = obj3.toString().trim();
                            if (strTrim.length() > 1) {
                                cCharAt = strTrim.charAt(0);
                                char cCharAt4 = strTrim.charAt(strTrim.length() - 1);
                                if ((cCharAt != '[' && cCharAt4 == ']') || (cCharAt == '{' && cCharAt4 == '}')) {
                                    try {
                                        ᛸᛵᛸᲇ r7 = new ᛸᛵᛸᲇ(-8193);
                                        ᛵᛴᛲ r9 = r7.ᛶᛴᛵᲁ;
                                        if (r9 == null) {
                                            r9 = new ᛵᛴᛲ(-8193);
                                            r7.ᛶᛴᛵᲁ = r9;
                                        }
                                        r9.ᛸᛲᛵᲁ(strTrim, (ᛸᲈᲈᲀ) ᛱᛸᛸ.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ);
                                        obj = new ᛷᛵᲈᲀ((CharSequence) obj3.toString());
                                    } catch (Exception unused2) {
                                        if (z) {
                                            obj = new ᛵᛳᲇᛸ(obj3.toString(), true);
                                        } else if (obj3 instanceof Character) {
                                            obj = new ᛵᛳᲇᛸ(obj3.toString(), false);
                                        } else if (obj3 instanceof Number) {
                                            obj = new ᲀᛷᛱᛸ(obj3.toString());
                                        } else {
                                            if (obj3 instanceof Boolean) {
                                                if (Boolean.parseBoolean(obj3.toString().toString())) {
                                                    obj2 = ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
                                                } else {
                                                    obj2 = ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
                                                }
                                            } else if (obj3 instanceof Pattern) {
                                                obj = new ᲇᛶᛶᲇ((Pattern) obj3);
                                            } else {
                                                if (obj3 instanceof OffsetDateTime) {
                                                    throw new ᲀᛸᛳᲀ("Could not determine value type");
                                                }
                                                obj = new ᛸᲁᛶᲇ(obj3.toString());
                                            }
                                            arrayList.add(obj2);
                                        }
                                    }
                                } else if (z) {
                                    obj = new ᛵᛳᲇᛸ(obj3.toString(), true);
                                } else if (obj3 instanceof Character) {
                                    obj = new ᛵᛳᲇᛸ(obj3.toString(), false);
                                } else if (obj3 instanceof Number) {
                                    obj = new ᲀᛷᛱᛸ(obj3.toString());
                                } else if (obj3 instanceof Boolean) {
                                    if (Boolean.parseBoolean(obj3.toString().toString())) {
                                        obj2 = ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
                                    } else {
                                        obj2 = ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
                                    }
                                } else if (obj3 instanceof Pattern) {
                                    obj = new ᲇᛶᛶᲇ((Pattern) obj3);
                                } else {
                                    if (obj3 instanceof OffsetDateTime) {
                                        throw new ᲀᛸᛳᲀ("Could not determine value type");
                                    }
                                    obj = new ᛸᲁᛶᲇ(obj3.toString());
                                }
                            } else if (z) {
                                obj = new ᛵᛳᲇᛸ(obj3.toString(), true);
                            } else if (obj3 instanceof Character) {
                                obj = new ᛵᛳᲇᛸ(obj3.toString(), false);
                            } else if (obj3 instanceof Number) {
                                obj = new ᲀᛷᛱᛸ(obj3.toString());
                            } else if (obj3 instanceof Boolean) {
                                if (Boolean.parseBoolean(obj3.toString().toString())) {
                                    obj2 = ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
                                } else {
                                    obj2 = ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
                                }
                            } else if (obj3 instanceof Pattern) {
                                obj = new ᲇᛶᛶᲇ((Pattern) obj3);
                            } else {
                                if (obj3 instanceof OffsetDateTime) {
                                    throw new ᲀᛸᛳᲀ("Could not determine value type");
                                }
                                obj = new ᛸᲁᛶᲇ(obj3.toString());
                            }
                        } else if (z) {
                            obj = new ᛵᛳᲇᛸ(obj3.toString(), true);
                        } else if (obj3 instanceof Character) {
                            obj = new ᛵᛳᲇᛸ(obj3.toString(), false);
                        } else if (obj3 instanceof Number) {
                            obj = new ᲀᛷᛱᛸ(obj3.toString());
                        } else if (obj3 instanceof Boolean) {
                            if (Boolean.parseBoolean(obj3.toString().toString())) {
                                obj2 = ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
                            } else {
                                obj2 = ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
                            }
                        } else if (obj3 instanceof Pattern) {
                            obj = new ᲇᛶᛶᲇ((Pattern) obj3);
                        } else {
                            if (obj3 instanceof OffsetDateTime) {
                                throw new ᲀᛸᛳᲀ("Could not determine value type");
                            }
                            obj = new ᛸᲁᛶᲇ(obj3.toString());
                        }
                    } else if (z) {
                        strTrim = obj3.toString().trim();
                        if (strTrim.length() > 1) {
                            cCharAt = strTrim.charAt(0);
                            char cCharAt5 = strTrim.charAt(strTrim.length() - 1);
                            if (cCharAt != '[') {
                                if (z) {
                                    obj = new ᛵᛳᲇᛸ(obj3.toString(), true);
                                } else if (obj3 instanceof Character) {
                                    obj = new ᛵᛳᲇᛸ(obj3.toString(), false);
                                } else if (obj3 instanceof Number) {
                                    obj = new ᲀᛷᛱᛸ(obj3.toString());
                                } else if (obj3 instanceof Boolean) {
                                    if (Boolean.parseBoolean(obj3.toString().toString())) {
                                        obj2 = ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
                                    } else {
                                        obj2 = ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
                                    }
                                } else if (obj3 instanceof Pattern) {
                                    obj = new ᲇᛶᛶᲇ((Pattern) obj3);
                                } else {
                                    if (obj3 instanceof OffsetDateTime) {
                                        throw new ᲀᛸᛳᲀ("Could not determine value type");
                                    }
                                    obj = new ᛸᲁᛶᲇ(obj3.toString());
                                }
                            } else if (z) {
                                obj = new ᛵᛳᲇᛸ(obj3.toString(), true);
                            } else if (obj3 instanceof Character) {
                                obj = new ᛵᛳᲇᛸ(obj3.toString(), false);
                            } else if (obj3 instanceof Number) {
                                obj = new ᲀᛷᛱᛸ(obj3.toString());
                            } else if (obj3 instanceof Boolean) {
                                if (Boolean.parseBoolean(obj3.toString().toString())) {
                                    obj2 = ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
                                } else {
                                    obj2 = ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
                                }
                            } else if (obj3 instanceof Pattern) {
                                obj = new ᲇᛶᛶᲇ((Pattern) obj3);
                            } else {
                                if (obj3 instanceof OffsetDateTime) {
                                    throw new ᲀᛸᛳᲀ("Could not determine value type");
                                }
                                obj = new ᛸᲁᛶᲇ(obj3.toString());
                            }
                        } else if (z) {
                            obj = new ᛵᛳᲇᛸ(obj3.toString(), true);
                        } else if (obj3 instanceof Character) {
                            obj = new ᛵᛳᲇᛸ(obj3.toString(), false);
                        } else if (obj3 instanceof Number) {
                            obj = new ᲀᛷᛱᛸ(obj3.toString());
                        } else if (obj3 instanceof Boolean) {
                            if (Boolean.parseBoolean(obj3.toString().toString())) {
                                obj2 = ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
                            } else {
                                obj2 = ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
                            }
                        } else if (obj3 instanceof Pattern) {
                            obj = new ᲇᛶᛶᲇ((Pattern) obj3);
                        } else {
                            if (obj3 instanceof OffsetDateTime) {
                                throw new ᲀᛸᛳᲀ("Could not determine value type");
                            }
                            obj = new ᛸᲁᛶᲇ(obj3.toString());
                        }
                    } else if (z) {
                        obj = new ᛵᛳᲇᛸ(obj3.toString(), true);
                    } else if (obj3 instanceof Character) {
                        obj = new ᛵᛳᲇᛸ(obj3.toString(), false);
                    } else if (obj3 instanceof Number) {
                        obj = new ᲀᛷᛱᛸ(obj3.toString());
                    } else if (obj3 instanceof Boolean) {
                        if (Boolean.parseBoolean(obj3.toString().toString())) {
                            obj2 = ᛶᛵᛸᲀ.ᲈᛵᲇᛶ;
                        } else {
                            obj2 = ᛶᛵᛸᲀ.ᲇᛲᛲᛳ;
                        }
                    } else if (obj3 instanceof Pattern) {
                        obj = new ᲇᛶᛶᲇ((Pattern) obj3);
                    } else {
                        if (obj3 instanceof OffsetDateTime) {
                            throw new ᲀᛸᛳᲀ("Could not determine value type");
                        }
                        obj = new ᛸᲁᛶᲇ(obj3.toString());
                    }
                }
                obj2 = obj;
            }
            arrayList.add(obj2);
        }
        return r0;
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final Class ᲀᛵᛵᲁ(ᲈᛱᛶ r1) {
        if (ᲁᲈᛳᛸ() instanceof List) {
            return List.class;
        }
        if (ᲁᲈᛳᛸ() instanceof Map) {
            return Map.class;
        }
        if (ᲁᲈᛳᛸ() instanceof Number) {
            return Number.class;
        }
        if (ᲁᲈᛳᛸ() instanceof String) {
            return String.class;
        }
        return ᲁᲈᛳᛸ() instanceof Boolean ? Boolean.class : Void.class;
    }

    public final Object ᲁᲈᛳᛸ() {
        try {
            boolean z = this.ᛲᛲᛸᲈ;
            Object obj = this.ᛴᛱᛲᛵ;
            if (z) {
                return obj;
            }
            ᛸᛵᛸᲇ r0 = new ᛸᛵᛸᲇ(-8193);
            String string = obj.toString();
            ᛵᛴᛲ r2 = r0.ᛶᛴᛵᲁ;
            if (r2 == null) {
                r2 = new ᛵᛴᛲ(-8193);
                r0.ᛶᛴᛵᲁ = r2;
            }
            return r2.ᛸᛲᛵᲁ(string, (ᛸᲈᲈᲀ) ᛱᛸᛸ.ᲇᛲᛲᛳ.ᛲᛲᛸᲈ);
        } catch (ᛴᛷᛱᛷ e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final ᛷᛵᲈᲀ ᲇᛲᛲᛳ() {
        return this;
    }

    public ᛷᛵᲈᲀ(Object obj) {
        this.ᛴᛱᛲᛵ = obj;
    }
}

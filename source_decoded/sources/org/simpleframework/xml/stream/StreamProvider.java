package org.simpleframework.xml.stream;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Properties;
import yyds.ᛱᛲᲁᛳ;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛳᲈᛴᲈ;
import yyds.ᛴᲇᛸᛴ;
import yyds.ᲀᲈᲀᛳ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
class StreamProvider implements Provider {
    private final ᛳᲈᛴᲈ factory;

    /* JADX WARN: Code duplicated, block: B:27:0x0069 A[Catch: SecurityException -> 0x0076, TRY_LEAVE, TryCatch #3 {SecurityException -> 0x0076, blocks: (B:25:0x0063, B:27:0x0069), top: B:62:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a5 A[Catch: Exception -> 0x00ca, TryCatch #4 {Exception -> 0x00ca, blocks: (B:29:0x0076, B:31:0x00a5, B:33:0x00b8, B:35:0x00be), top: B:64:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4 A[Catch: Exception -> 0x010d, TRY_ENTER, TryCatch #0 {Exception -> 0x010d, blocks: (B:42:0x00d4, B:45:0x00df, B:47:0x00f9, B:49:0x0101, B:43:0x00d9), top: B:60:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9 A[Catch: Exception -> 0x010d, TryCatch #0 {Exception -> 0x010d, blocks: (B:42:0x00d4, B:45:0x00df, B:47:0x00f9, B:49:0x0101, B:43:0x00d9), top: B:60:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00df A[Catch: Exception -> 0x010d, TryCatch #0 {Exception -> 0x010d, blocks: (B:42:0x00d4, B:45:0x00df, B:47:0x00f9, B:49:0x0101, B:43:0x00d9), top: B:60:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9 A[Catch: Exception -> 0x010d, TryCatch #0 {Exception -> 0x010d, blocks: (B:42:0x00d4, B:45:0x00df, B:47:0x00f9, B:49:0x0101, B:43:0x00d9), top: B:60:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0113  */
    /* JADX WARN: Code duplicated, block: B:56:0x0120 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0121  */
    /* JADX WARN: Code duplicated, block: B:64:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public StreamProvider() {
        ClassLoader classLoader;
        Object obj;
        InputStream resourceAsStream;
        String line;
        File file;
        String property;
        String property2;
        Class<ᛱᛲᲁᛳ> cls = ᛱᛲᲁᛳ.class;
        boolean z = ᛱᛲᲁᛳ.ᛶᛴᛵᲁ;
        try {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                Class<ᛱᛲᲁᛳ> cls2 = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ;
                if (cls2 == null) {
                    ᛱᛲᲁᛳ.ᲈᛵᲇᛶ = cls;
                    cls2 = cls;
                }
                stringBuffer.append(cls2.getName());
                stringBuffer.append("$ClassLoaderFinderConcrete");
                if (Class.forName(stringBuffer.toString()).newInstance() == null) {
                    throw null;
                }
                throw new ClassCastException();
            } catch (Exception e) {
                throw new ᲀᲈᲀᛳ(e.toString(), e);
            }
        } catch (ClassNotFoundException unused) {
            Class<ᛱᛲᲁᛳ> cls3 = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ;
            if (cls3 == null) {
                ᛱᛲᲁᛳ.ᲈᛵᲇᛶ = cls;
            } else {
                cls = cls3;
            }
            classLoader = cls.getClassLoader();
            boolean z2 = ᛱᛲᲁᛳ.ᛶᛴᛵᲁ;
            try {
                property2 = System.getProperty("javax.xml.stream.XMLInputFactory");
                if (property2 != null) {
                    ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("found system property".concat(property2));
                    obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, property2);
                } else {
                    try {
                        String property3 = System.getProperty("java.home");
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append(property3);
                        String str = File.separator;
                        stringBuffer2.append(str);
                        stringBuffer2.append("lib");
                        stringBuffer2.append(str);
                        stringBuffer2.append("jaxp.properties");
                        file = new File(stringBuffer2.toString());
                        if (file.exists()) {
                            Properties properties = new Properties();
                            properties.load(new FileInputStream(file));
                            property = properties.getProperty("javax.xml.stream.XMLInputFactory");
                            if (property != null || property.length() <= 0) {
                                try {
                                    if (classLoader == null) {
                                        resourceAsStream = ClassLoader.getSystemResourceAsStream("META-INF/services/javax.xml.stream.XMLInputFactory");
                                    } else {
                                        resourceAsStream = classLoader.getResourceAsStream("META-INF/services/javax.xml.stream.XMLInputFactory");
                                    }
                                    if (resourceAsStream != null) {
                                        ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("found META-INF/services/javax.xml.stream.XMLInputFactory");
                                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(resourceAsStream, "UTF-8"));
                                        line = bufferedReader.readLine();
                                        bufferedReader.close();
                                        if (line != null || "".equals(line)) {
                                            ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                                            obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                                        } else {
                                            ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from services: ".concat(line));
                                            obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, line);
                                        }
                                    } else {
                                        ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                                        obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                                    }
                                } catch (Exception e2) {
                                    if (z2) {
                                        e2.printStackTrace();
                                    }
                                }
                            } else {
                                ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("found java.home property ".concat(property));
                                obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, property);
                            }
                        } else {
                            if (classLoader == null) {
                                resourceAsStream = ClassLoader.getSystemResourceAsStream("META-INF/services/javax.xml.stream.XMLInputFactory");
                            } else {
                                resourceAsStream = classLoader.getResourceAsStream("META-INF/services/javax.xml.stream.XMLInputFactory");
                            }
                            if (resourceAsStream != null) {
                                ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("found META-INF/services/javax.xml.stream.XMLInputFactory");
                                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(resourceAsStream, "UTF-8"));
                                line = bufferedReader2.readLine();
                                bufferedReader2.close();
                                if (line != null) {
                                    ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                                    obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                                } else {
                                    ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                                    obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                                }
                            } else {
                                ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                                obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                            }
                        }
                    } catch (Exception e3) {
                        if (z2) {
                            e3.printStackTrace();
                        }
                    }
                }
            } catch (SecurityException unused2) {
            }
            if (obj == null) {
                return;
            }
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
            throw null;
        } catch (LinkageError unused3) {
            Class<ᛱᛲᲁᛳ> cls4 = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ;
            if (cls4 == null) {
                ᛱᛲᲁᛳ.ᲈᛵᲇᛶ = cls;
            } else {
                cls = cls4;
            }
            classLoader = cls.getClassLoader();
            boolean z3 = ᛱᛲᲁᛳ.ᛶᛴᛵᲁ;
            property2 = System.getProperty("javax.xml.stream.XMLInputFactory");
            if (property2 != null) {
                ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("found system property".concat(property2));
                obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, property2);
            } else {
                String property4 = System.getProperty("java.home");
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(property4);
                String str2 = File.separator;
                stringBuffer3.append(str2);
                stringBuffer3.append("lib");
                stringBuffer3.append(str2);
                stringBuffer3.append("jaxp.properties");
                file = new File(stringBuffer3.toString());
                if (file.exists()) {
                    Properties properties2 = new Properties();
                    properties2.load(new FileInputStream(file));
                    property = properties2.getProperty("javax.xml.stream.XMLInputFactory");
                    if (property != null) {
                        if (classLoader == null) {
                            resourceAsStream = ClassLoader.getSystemResourceAsStream("META-INF/services/javax.xml.stream.XMLInputFactory");
                        } else {
                            resourceAsStream = classLoader.getResourceAsStream("META-INF/services/javax.xml.stream.XMLInputFactory");
                        }
                        if (resourceAsStream != null) {
                            ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("found META-INF/services/javax.xml.stream.XMLInputFactory");
                            BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(resourceAsStream, "UTF-8"));
                            line = bufferedReader3.readLine();
                            bufferedReader3.close();
                            if (line != null) {
                                ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                                obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                            } else {
                                ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                                obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                            }
                        } else {
                            ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                            obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                        }
                    } else {
                        if (classLoader == null) {
                            resourceAsStream = ClassLoader.getSystemResourceAsStream("META-INF/services/javax.xml.stream.XMLInputFactory");
                        } else {
                            resourceAsStream = classLoader.getResourceAsStream("META-INF/services/javax.xml.stream.XMLInputFactory");
                        }
                        if (resourceAsStream != null) {
                            ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("found META-INF/services/javax.xml.stream.XMLInputFactory");
                            BufferedReader bufferedReader4 = new BufferedReader(new InputStreamReader(resourceAsStream, "UTF-8"));
                            line = bufferedReader4.readLine();
                            bufferedReader4.close();
                            if (line != null) {
                                ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                                obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                            } else {
                                ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                                obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                            }
                        } else {
                            ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                            obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                        }
                    }
                } else {
                    if (classLoader == null) {
                        resourceAsStream = ClassLoader.getSystemResourceAsStream("META-INF/services/javax.xml.stream.XMLInputFactory");
                    } else {
                        resourceAsStream = classLoader.getResourceAsStream("META-INF/services/javax.xml.stream.XMLInputFactory");
                    }
                    if (resourceAsStream != null) {
                        ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("found META-INF/services/javax.xml.stream.XMLInputFactory");
                        BufferedReader bufferedReader5 = new BufferedReader(new InputStreamReader(resourceAsStream, "UTF-8"));
                        line = bufferedReader5.readLine();
                        bufferedReader5.close();
                        if (line != null) {
                            ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                            obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                        } else {
                            ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                            obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                        }
                    } else {
                        ᛱᛲᲁᛳ.ᛶᛴᛵᲁ("loaded from fallback value: com.bea.xml.stream.MXParserFactory");
                        obj = ᛱᛲᲁᛳ.ᲈᛵᲇᛶ(classLoader, "com.bea.xml.stream.MXParserFactory");
                    }
                }
            }
            if (obj == null) {
                return;
            }
            ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
            throw null;
        }
    }

    private EventReader provide(ᛴᲇᛸᛴ r1) {
        return new StreamReader(r1);
    }

    @Override // org.simpleframework.xml.stream.Provider
    public EventReader provide(Reader reader) {
        throw null;
    }

    @Override // org.simpleframework.xml.stream.Provider
    public EventReader provide(InputStream inputStream) {
        throw null;
    }
}

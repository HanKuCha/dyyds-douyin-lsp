package org.simpleframework.xml.stream;

import java.util.Iterator;
import yyds.ᛱᛶᲁᛸ;
import yyds.ᛲᛱᲇᲇ;
import yyds.ᛳᲀᛳᲁ;
import yyds.ᛴᛷᛳᛷ;
import yyds.ᛴᲇᛸᛴ;
import yyds.ᛸᛴᛳᛳ;
import yyds.ᲀᲇᛶ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
class StreamReader implements EventReader {
    private EventNode peek;
    private ᛴᲇᛸᛴ reader;

    /* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
    private static class End extends EventToken {
        private End() {
        }

        @Override // org.simpleframework.xml.stream.EventToken, org.simpleframework.xml.stream.EventNode
        public boolean isEnd() {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
    private static class Entry extends EventAttribute {
        private final ᲀᲇᛶ entry;

        public Entry(ᲀᲇᛶ r1) {
        }

        @Override // org.simpleframework.xml.stream.Attribute
        public String getName() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventAttribute, org.simpleframework.xml.stream.Attribute
        public String getPrefix() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventAttribute, org.simpleframework.xml.stream.Attribute
        public String getReference() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventAttribute, org.simpleframework.xml.stream.Attribute
        public Object getSource() {
            return null;
        }

        @Override // org.simpleframework.xml.stream.Attribute
        public String getValue() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventAttribute, org.simpleframework.xml.stream.Attribute
        public boolean isReserved() {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
    private static class Start extends EventElement {
        private final ᛲᛱᲇᲇ element;
        private final ᛳᲀᛳᲁ location;

        public Start(ᛴᛷᛳᛷ r1) {
            r1.ᲈᛵᲇᛶ();
            r1.ᲇᛲᛲᛳ();
        }

        public Iterator<ᲀᲇᛶ> getAttributes() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventElement, org.simpleframework.xml.stream.EventNode
        public int getLine() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventNode
        public String getName() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventNode
        public String getPrefix() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventNode
        public String getReference() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventNode
        public Object getSource() {
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
    private static class Text extends EventToken {
        private final ᛸᛴᛳᛳ text;

        public Text(ᛴᛷᛳᛷ r1) {
            r1.ᛶᛴᛵᲁ();
        }

        @Override // org.simpleframework.xml.stream.EventToken, org.simpleframework.xml.stream.EventNode
        public Object getSource() {
            return null;
        }

        @Override // org.simpleframework.xml.stream.EventToken, org.simpleframework.xml.stream.EventNode
        public String getValue() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventToken, org.simpleframework.xml.stream.EventNode
        public boolean isText() {
            return true;
        }
    }

    public StreamReader(ᛴᲇᛸᛴ r1) {
    }

    private Entry attribute(ᲀᲇᛶ r1) {
        return new Entry(r1);
    }

    private Start build(Start start) {
        Iterator<ᲀᲇᛶ> attributes = start.getAttributes();
        while (attributes.hasNext()) {
            if (attributes.next() != null) {
                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                return null;
            }
            Entry entryAttribute = attribute(null);
            if (!entryAttribute.isReserved()) {
                start.add(entryAttribute);
            }
        }
        return start;
    }

    private End end() {
        return new End();
    }

    private EventNode read() {
        throw null;
    }

    private Start start(ᛴᛷᛳᛷ r2) {
        Start start = new Start(r2);
        return start.isEmpty() ? build(start) : start;
    }

    private Text text(ᛴᛷᛳᛷ r1) {
        return new Text(r1);
    }

    @Override // org.simpleframework.xml.stream.EventReader
    public EventNode next() {
        EventNode eventNode = this.peek;
        if (eventNode == null) {
            return read();
        }
        this.peek = null;
        return eventNode;
    }

    @Override // org.simpleframework.xml.stream.EventReader
    public EventNode peek() {
        EventNode eventNode = this.peek;
        if (eventNode != null) {
            return eventNode;
        }
        EventNode next = next();
        this.peek = next;
        return next;
    }
}

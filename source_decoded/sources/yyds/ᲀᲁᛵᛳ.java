package yyds;

import com.thegrizzlylabs.sardineandroid.model.EntityWithAnyElement;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import org.simpleframework.xml.convert.Converter;
import org.simpleframework.xml.core.Persister;
import org.simpleframework.xml.stream.InputNode;
import org.simpleframework.xml.stream.OutputNode;
import org.w3c.dom.Element;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲁᛵᛳ implements Converter {
    public final Class ᛶᛴᛵᲁ;
    public final Persister ᲈᛵᲇᛶ;

    public ᲀᲁᛵᛳ(Persister persister, Class cls) {
        this.ᲈᛵᲇᛶ = persister;
        this.ᛶᛴᛵᲁ = cls;
    }

    @Override // org.simpleframework.xml.convert.Converter
    public final Object read(InputNode inputNode) throws IllegalAccessException, InvocationTargetException {
        HashMap map = ᛶᛴᛵᲁ();
        Class cls = this.ᛶᛴᛵᲁ;
        EntityWithAnyElement entityWithAnyElement = (EntityWithAnyElement) cls.newInstance();
        List<Element> any = entityWithAnyElement.getAny();
        while (true) {
            InputNode next = inputNode.getNext();
            if (next == null) {
                return entityWithAnyElement;
            }
            if (map.containsKey(next.getName())) {
                Field field = (Field) map.get(next.getName());
                String name = field.getName();
                cls.getMethod("set".concat(name.substring(0, 1).toUpperCase() + name.substring(1)), field.getType()).invoke(entityWithAnyElement, this.ᲈᛵᲇᛶ.read((Class) field.getType(), next));
            } else if (next.getPrefix() == null || next.getPrefix().isEmpty()) {
                while (next.getNext() != null) {
                }
            } else {
                any.add(ᛱᛵᲀᛸ.ᲇᲈᛷᲈ(next));
            }
        }
    }

    @Override // org.simpleframework.xml.convert.Converter
    public final void write(OutputNode outputNode, Object obj) throws IllegalAccessException, InvocationTargetException {
        EntityWithAnyElement entityWithAnyElement = (EntityWithAnyElement) obj;
        for (Element element : entityWithAnyElement.getAny()) {
            OutputNode child = outputNode.getChild(element.getNodeName());
            child.getNamespaces().setReference(element.getNamespaceURI(), element.getPrefix());
            child.setValue(element.getTextContent());
            child.commit();
        }
        HashMap map = ᛶᛴᛵᲁ();
        for (String str : map.keySet()) {
            String name = ((Field) map.get(str)).getName();
            Object objInvoke = this.ᛶᛴᛵᲁ.getMethod("get".concat(name.substring(0, 1).toUpperCase() + name.substring(1)), null).invoke(entityWithAnyElement, null);
            if (objInvoke != null) {
                if (objInvoke instanceof String) {
                    OutputNode child2 = outputNode.getChild(str);
                    child2.setReference("DAV:");
                    child2.setValue((String) objInvoke);
                } else {
                    this.ᲈᛵᲇᛶ.write(objInvoke, outputNode);
                }
            }
        }
    }

    public final HashMap ᛶᛴᛵᲁ() {
        HashMap map = new HashMap();
        for (Field field : this.ᛶᛴᛵᲁ.getDeclaredFields()) {
            org.simpleframework.xml.Element element = (org.simpleframework.xml.Element) field.getAnnotation(org.simpleframework.xml.Element.class);
            if (element != null) {
                map.put(element.name().equals("") ? field.getName() : element.name(), field);
            }
        }
        return map;
    }
}

package com.chinaunicom.ams.common.util;

import com.chinaunicom.ams.common.result.ParamMap;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import com.thoughtworks.xstream.io.xml.XmlFriendlyNameCoder;
import com.thoughtworks.xstream.mapper.MapperWrapper;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;


/**
 * Xml工具类
 *
 * @author: Caozhitong
 * @sice: Created by 2020-08-21 下午 6:50
 * @version: 1.0.0
 */
public class XmlUtil {

    public static String object2Xml(Object object) {
        if (null == object) {
            return null;
        }

        XStream stream = new XStream(new DomDriver("UTF-8", new XmlFriendlyNameCoder("-_", "_")));
        // 自动注解扫描，否则注解不生效
        stream.autodetectAnnotations(true);
        return stream.toXML(object);
    }

    public static <T> T xml2Object(String xml, Class<T> classType) {
        XStream xstream = new XStream() {
            @Override
            protected MapperWrapper wrapMapper(MapperWrapper next) {
                return new MapperWrapper(next) {
                    @Override
                    public boolean shouldSerializeMember(Class definedIn, String fieldName) {
                        if (definedIn == Object.class) {
                            return false;
                        }
                        return super.shouldSerializeMember(definedIn, fieldName);
                    }
                };
            }
        };
//        XStream xstream = new XStream(new DomDriver("UTF-8", new XmlFriendlyNameCoder("-_", "_")));
        xstream.allowTypeHierarchy(classType);
        xstream.allowTypes(new Class[]{classType});
        xstream.processAnnotations(classType);
        xstream.setClassLoader(classType.getClassLoader());
        T object = (T) xstream.fromXML(xml);
        return object;
    }


    public static ParamMap<String, Object> documentToMap(Document doc) {
        ParamMap<String, Object> map = new ParamMap<String, Object>();
        if (doc == null)
            return map;
        Element root = doc.getRootElement();
        for (Iterator iterator = root.elementIterator(); iterator.hasNext(); ) {
            Element e = (Element) iterator.next();
            //System.out.println(e.getName());
            List list = e.elements();
            if (list.size() > 0) {
                map.put(e.getName(), elementToMap(e));
            } else
                map.put(e.getName(), e.getText());
        }
        return map;
    }

    public static Map elementToMap(Element e) {
        ParamMap map = new ParamMap();
        List list = e.elements();
        if (list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                Element iter = (Element) list.get(i);
                List mapList = new ArrayList();
                if (iter.elements().size() > 0) {
                    Map m = elementToMap(iter);
                    if (map.get(iter.getName()) != null) {
                        Object obj = map.get(iter.getName());
                        if (!obj.getClass().getName().equals("java.util.ArrayList")) {
                            mapList = new ArrayList();
                            mapList.add(obj);
                            mapList.add(m);
                        }
                        if (obj.getClass().getName().equals("java.util.ArrayList")) {
                            mapList = (List) obj;
                            mapList.add(m);
                        }
                        map.put(iter.getName(), mapList);
                    } else
                        map.put(iter.getName(), m);
                } else {
                    if (map.get(iter.getName()) != null) {
                        Object obj = map.get(iter.getName());
                        if (!obj.getClass().getName().equals("java.util.ArrayList")) {
                            mapList = new ArrayList();
                            mapList.add(obj);
                            mapList.add(iter.getText());
                        }
                        if (obj.getClass().getName().equals("java.util.ArrayList")) {
                            mapList = (List) obj;
                            mapList.add(iter.getText());
                        }
                        map.put(iter.getName(), mapList);
                    } else
                        map.put(iter.getName(), iter.getText());//公共map resultCode=0
                }
            }
        } else
            map.put(e.getName(), e.getText());
        return map;
    }

    public static Map strToMap(String xml) {
        SAXReader saxReader = new SAXReader();
        Document document;
        ParamMap map = new ParamMap();
        try {
            document = saxReader.read(new ByteArrayInputStream(xml.getBytes("GBK")));
            map = documentToMap(document);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }


}

package com.example.kinopolka.util;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;

@Component
public class XmlWithXsl {

    private final XmlMapper xmlMapper;

    public XmlWithXsl(ObjectProvider<XmlMapper> xmlMapperProvider) {
        XmlMapper mapper = xmlMapperProvider.getIfAvailable();
        if (mapper == null) {
            mapper = new XmlMapper();
            mapper.findAndRegisterModules();
        }
        this.xmlMapper = mapper;
    }

    public String wrap(Object dto, String xslHref) {
        try {
            String body = xmlMapper.writeValueAsString(dto);

            // Если декларация уже есть — вставим stylesheet после неё
            if (body.startsWith("<?xml")) {
                int endDecl = body.indexOf("?>");
                if (endDecl != -1) {
                    String decl = body.substring(0, endDecl + 2);
                    String rest = body.substring(endDecl + 2).trim();
                    return decl + "\n"
                            + "<?xml-stylesheet type=\"text/xsl\" href=\"" + xslHref + "\"?>\n"
                            + rest;
                }
            }

            // Если декларации нет — добавим и декларацию, и stylesheet
            return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
                    + "<?xml-stylesheet type=\"text/xsl\" href=\"" + xslHref + "\"?>\n"
                    + body;

        } catch (Exception e) {
            throw new RuntimeException("XML serialization failed", e);
        }
    }
}

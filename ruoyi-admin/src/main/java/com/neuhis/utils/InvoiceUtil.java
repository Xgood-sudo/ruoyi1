package com.neuhis.utils;

import com.neuhis.his.domain.entity.his.FinOpbFeedetail;
import com.neuhis.his.domain.entity.his.FinOprRegister;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

public class InvoiceUtil {
    public static String getXmlStr(FinOprRegister finOprRegister)
    {
        String xmlStr="<?xml version=\"1.0\" encoding=\"gb2312\" standalone=\"yes\"?>\n" +
                "<Transferinfo>\n" +
                "  <Clinic_Code>{Clinic_Code}</Clinic_Code>\n" +
                "  <Place_No>006</Place_No>\n" +
                "  <User_Id>100006</User_Id>\n" +
                "</Transferinfo>";
        xmlStr = xmlStr.replace("{Clinic_Code}",finOprRegister.getClinicCode());
        return xmlStr;

    }

    public static String getXmlStr(FinOpbFeedetail finOpbFeedetail)
    {
        String xmlStr="<?xml version=\"1.0\" encoding=\"GBK\" standalone=\"yes\"?>\n" +
                "<Transferinfo>\n" +
                "<Card_No>{Card_No}</Card_No>\n" +
                "<Place_No>006</Place_No>\n" +
                "<User_Id>100006</User_Id>\n" +
                "<Sqldata><Recipe_No>{Recipe_No}</Recipe_No></Sqldata>\n" +
                "</Transferinfo>";
        xmlStr = xmlStr.replace("{Card_No}",finOpbFeedetail.getCardNo());
        xmlStr = xmlStr.replace("{Recipe_No}",finOpbFeedetail.getRecipeNo());
        return xmlStr;

    }

    public static void main(String[] args) {
//        FinOpbFeedetail finOpbFeedetail = new FinOpbFeedetail();
//        String xmlStr = InvoiceUtil.getXmlStr(finOpbFeedetail);
//        System.out.println(xmlStr);
        try {
            // 创建DocumentBuilderFactory对象
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

            // 创建DocumentBuilder对象
            DocumentBuilder builder = factory.newDocumentBuilder();

            // 创建Document对象
            Document document = builder.newDocument();

            // 创建根元素
            Element rootElement = document.createElement("Transferinfo");
            document.appendChild(rootElement);

            // 创建子元素
            Element childElement = document.createElement("Card_No");
            rootElement.appendChild(childElement);

            // 设置子元素的属性
            childElement.setAttribute("attr", "value");

            // 输出XML到控制台
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");

            DOMSource source = new DOMSource(document);
            StreamResult result = new StreamResult(System.out);
            transformer.transform(source, result);

        } catch (ParserConfigurationException | TransformerException e) {
            e.printStackTrace();
        }
    }
}

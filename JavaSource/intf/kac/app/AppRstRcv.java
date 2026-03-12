package intf.kac.app;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Enumeration;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.log4j.Logger;
import org.springframework.web.context.support.WebApplicationContextUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import common.struts.BaseAction;
import intf.kac.app.dto.IntfAppDTO;
import intf.kac.app.service.IntfAppService;

/**
 * Servlet implementation class SampleServlet
 */
public class AppRstRcv extends HttpServlet {
	private static final long serialVersionUID = 1L;
    /**
     * Logger for this class
     */
    private static final Logger logger = Logger.getLogger(AppRstRcv.class);
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AppRstRcv() {
        super();
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {

	       try 
	        {
	            interfaceEAI(request, response);
	        } 
	        catch (Exception e) 
	        { 
	            throw new ServletException(e.getMessage());
	        }	
	}

	protected void interfaceEAI(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
    {
        try
        {
            
            logger.debug("========================================");
            logger.debug("====== interface Servlet Start======");
            logger.debug("========================================");
            
            System.out.println("========================================");
            System.out.println("====== interface Servlet Start======");
            System.out.println("========================================");
            
            
            request.setCharacterEncoding("UTF-8");
            
            String xmlReturn = xmlMake();
            System.out.println("======XML 값======");
            System.out.println(xmlReturn);
            
            Enumeration<String> parameterNames = request.getParameterNames();
       
            
            while (parameterNames.hasMoreElements()) {
                String name = (String) parameterNames.nextElement();
                //System.out.println(name + "=" + request.getParameter(name));
            }
            
            response.setContentType("text/html");
            response.setCharacterEncoding("UTF-8");
            PrintWriter out = response.getWriter();
            
/*            out.println("<html>");
            out.println("<head>");
            out.println("<title></title>");
            out.println("</head>");
            out.println("<body>");*/
            out.println(xmlReturn);
       /*      out.println("POST Requ est Sucess!");
            out.println("protID : " + request.getParameter("protID") );
            out.println("userID : " + request.getParameter("userID") );
            out.println("jobID : " + request.getParameter("jobID") );
            out.println("docID : " + request.getParameter("docID") );
            out.println("Document : " + request.getParameter("Document") );*/
/*            out.println("</body>");
            out.println("</html>"); */
            
            if(null !=request.getParameter("docID")&&null !=request.getParameter("status"))
            {              
                String serialNum= request.getParameter("docID");
                String status= request.getParameter("status");
                String jobId= request.getParameter("jobID") ;
                
                if (BaseAction.ctx == null)
                {
                    BaseAction.ctx = WebApplicationContextUtils.getRequiredWebApplicationContext(getServletContext()); 
                }
                
                IntfAppService intfAppService = (IntfAppService) BaseAction.ctx.getBean("intfAppService");
                

                intfAppService.insertAppRslt(serialNum,status,jobId);
                
                //결재중
                if("accepted".equals(status)||"updated".equals(status)||"completed".equals(status)||
                        "rupdated".equals(status))
                {
                    status="P";
                }
                //결재완료
                else if("processed".equals(status))
                {
                    status="C";
                }
                else if("reject".equals(status)||"returned".equals(status))
                {
                    status="D";
                }
                
                System.out.println("스카이넷 결재 시 아무것도 안함");
//                intfAppService.updateWrkDayRpt(serialNum,status,jobId);
            }
            
            
        }
        catch (Exception e)
        {
            throw new ServletException(e.getMessage());
        }	    
    }
	
    public String xmlMake()
    {
        String xmldata = null;
/*        
        <?xml version="1.0" encoding="UTF-8"?>

        -<exchangeableDocument>
               -<documentInformation>

                    <firstname>Gildong</firstname>
            
                    <lastname>Hong</lastname>
            
                    <nickname>Mr.Hong</nickname>
            
                    <salary>100000</salary>

                </documentInformation>
        </exchangeableDocument>*/
        try
        {
        DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder docBuilder = docFactory.newDocumentBuilder();

        // 루트 엘리먼트
        Document doc = docBuilder.newDocument();
        
        Element rootElement = doc.createElement("ndata");
        doc.appendChild(rootElement);



        // firstname 엘리먼트
        Element documentType = doc.createElement("status");
        documentType.appendChild(doc.createTextNode("Success"));
        rootElement.appendChild(documentType);

        Element code = doc.createElement("code");
        code.appendChild(doc.createTextNode("0"));
        rootElement.appendChild(code);
        
        // XML 파일로 쓰기
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();

        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");    DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new FileOutputStream(new File("D:\\file.xml")));

        // 파일로 쓰지 않고 콘솔에 찍어보고 싶을 경우 다음을 사용 (디버깅용)
        // StreamResult result = new StreamResult(System.out);

        transformer.transform(source, result);
        String xmlResult =doc.toString();
        

        //줄바꿈(디버깅시 주석 해제)
        StringWriter writer = new StringWriter();
        transformer.transform(new DOMSource(doc), new StreamResult(writer));
        
        xmldata = writer.getBuffer().toString();
        
        
        //System.out.println("--------------XML결과");
        //System.out.println(xmldata);     
        //System.out.println("----------XML결과완료");
        return xmldata;
    }
    catch (ParserConfigurationException pce)
    {
        pce.printStackTrace();
    }
    catch (TransformerException tfe)
    {
        tfe.printStackTrace();
    }
        catch (FileNotFoundException e)
    {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
        return xmldata;

        
    }
    
    public String loadXml(String resultData, IntfAppDTO intfAppDTO)
    {     
        String itemName = null;
        String codeStr= null;
        try{

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

            DocumentBuilder builder = factory.newDocumentBuilder();

            InputStream istream = new ByteArrayInputStream(resultData.getBytes("utf-8"));

            Document doc = builder.parse(istream);

          

            Element order = doc.getDocumentElement();

            NodeList items = order.getElementsByTagName("status");

            Node item = items.item(0);

            Node text = item.getFirstChild();

            String ItemName = text.getNodeValue();
            
            
            NodeList codes = order.getElementsByTagName("code");

            Node code = codes.item(0);

            Node codetext = code.getFirstChild();
            codeStr = codetext.getNodeValue();
            
            System.out.println(ItemName);
            intfAppDTO.setReturnStatus(ItemName);
            intfAppDTO.setReturnCode(codeStr);
            System.out.println("실행함");
            //updateDetail(intfAppDTO);
            
            
         }

         catch (Exception e)
        { 
             e.printStackTrace();
        }
        return codeStr;
    }
    
    
}

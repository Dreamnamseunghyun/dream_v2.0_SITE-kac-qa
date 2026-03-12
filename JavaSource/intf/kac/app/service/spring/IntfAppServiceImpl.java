package intf.kac.app.service.spring;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.TransformerFactoryConfigurationError;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.CDATASection;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.ubidcs.report.preview.UbiViewer;

import common.bean.MwareConfig;
import common.bean.User;
import common.report.form.ReportForm;
import common.report.service.ReportService;
import common.util.DateUtil;
import dream.note.dayrpt.service.MaWoDayRptDetailService;
import dream.work.pm.list.service.MaPmMstrDetailService;
import intf.kac.app.dao.IntfAppDAO;
import intf.kac.app.dto.IntfAppDTO;
import intf.kac.app.service.IntfAppService;

/**
 * 관리검사 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: WorkMnginsDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="intfAppServiceTarget"
 * @spring.txbn id="intfAppService"
 * @spring.property name="intfAppDAO" ref="intfAppDAO"
 * @spring.property name="maWoDayRptDetailService" ref="maWoDayRptDetailService"
 */
public class IntfAppServiceImpl implements IntfAppService
{
    private IntfAppDAO intfAppDAO = null;
    
    private MaWoDayRptDetailService maWoDayRptDetailService = null;

    public MaWoDayRptDetailService getMaWoDayRptDetailService() {
		return maWoDayRptDetailService;
	}
	public void setMaWoDayRptDetailService(MaWoDayRptDetailService maWoDayRptDetailService) {
		this.maWoDayRptDetailService = maWoDayRptDetailService;
	}

	public IntfAppDAO getIntfAppDAO()
    {
        return intfAppDAO;
    }
    public void setIntfAppDAO(IntfAppDAO intfAppDAO)
    {
        this.intfAppDAO = intfAppDAO;
    }

    @SuppressWarnings("null")
    public String[] xmlMake(IntfAppDTO intfAppDTO, User user) throws FactoryConfigurationError, TransformerFactoryConfigurationError, Exception
    {
        String xmldata = null;

        String[] resultData = new String[2];
        
        String serialNum = intfAppDAO.getNextSequence("SQASERIAL_NUM");
        intfAppDTO.setSerialNum(serialNum);
        
        String[] reportNameArr = intfAppDTO.getReportNameArr().split(",");
        String[] urlArr = new String[reportNameArr.length];
        String[] fileName = new String[reportNameArr.length];
        
        //첨부파일 생성        
        System.out.println("-----------전자결재 첨부 레포트 경로-------------------");
        // 레포트 파일 임시폴더에 PDF로 만든다.
        for(int i=0; i<reportNameArr.length; i++)
        {
        	intfAppDTO.setReportName(reportNameArr[i]);
        	fileName[i] = makeAtatchFile(intfAppDTO);
        	urlArr[i] = MwareConfig.getAppAttachurl()+"/ubireport/tempUpload/"+fileName[i]+".pdf";
        	
        	System.out.println("URL["+i+"] : "+urlArr[i]);
        }
        System.out.println("-------------------------------------------");
        
        try
        {
	        DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
	        DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
	
	        // 루트 엘리먼트
	        Document doc = docBuilder.newDocument();
	        Element rootElement = doc.createElement("exchangeableDocument");
	        doc.appendChild(rootElement);
	
	        // staff 엘리먼트
	        Element documentInformation = doc.createElement("documentInformation");
	        rootElement.appendChild(documentInformation);
	        
	        // 속성값 정의
	      /*Attr attr = doc.createAttribute("id");
	        attr.setValue("1");
	        staff.setAttributeNode(attr);*/
	
	        // 속성값을 정의하는 더 쉬운 방법
	        // staff.setAttribute("id", "1");
	
	        //intfAppDTO.setCreator(user.getEmpName());
	        
	        
	        //intfAppDTO.setDocumentID(intfAppDTO.getSerialNum());
	        intfAppDTO.setAttachName(intfAppDTO.getFileName());
	        
	        //   2017/11/27 12:40:30
	        Calendar cal = Calendar.getInstance();
	        SimpleDateFormat currentTime = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss");
	        String datetime1 = currentTime.format(cal.getTime());
	
	        intfAppDTO.setCreateTime(datetime1);
	        intfAppDTO.setModifiedTime(datetime1);
	        // documentType 엘리먼트
	        Element documentType = doc.createElement("documentType");
	        documentType.appendChild(doc.createTextNode(MwareConfig.getAppJobid()));
	        documentInformation.appendChild(documentType);
	
	        // documentID 엘리먼트
	        Element documentID = doc.createElement("documentID");
	        documentID.appendChild(doc.createTextNode(intfAppDTO.getSerialNum()));
	        documentInformation.appendChild(documentID);
	
	        // createTime 엘리먼트
	        Element createTime = doc.createElement("createTime");
	        createTime.appendChild(doc.createTextNode(intfAppDTO.getCreateTime()));
	        documentInformation.appendChild(createTime);
	
	        // modifiedTime 엘리먼트
	        Element modifiedTime = doc.createElement("modifiedTime");
	        modifiedTime.appendChild(doc.createTextNode(intfAppDTO.getModifiedTime()));
	        documentInformation.appendChild(modifiedTime);
	        
	        // createSystem 엘리먼트
	        Element createSystem = doc.createElement("createSystem");
	        createSystem.appendChild(doc.createTextNode(intfAppDTO.getCreateSystem()));
	        documentInformation.appendChild(createSystem);
	
	        // createServer 엘리먼트
	        Element createServer = doc.createElement("createServer");
	        createServer.appendChild(doc.createTextNode(MwareConfig.getAppCreateserver()));
	        documentInformation.appendChild(createServer);
	
	        // gccOrganizationCode 엘리먼트
	        Element gccOrganizationCode = doc.createElement("gccOrganizationCode");
	        //createServer.appendChild(doc.createTextNode("Emaintec"));
	        documentInformation.appendChild(gccOrganizationCode);
	        
	        // creator 엘리먼트
	        Element creator = doc.createElement("creator");
	        creator.appendChild(doc.createTextNode(intfAppDTO.getCreator()));
	        documentInformation.appendChild(creator);
	        
	        // subject 엘리먼트
	        Element subject = doc.createElement("subject");
	        subject.appendChild(doc.createTextNode(intfAppDTO.getSubject()));
	        documentInformation.appendChild(subject);
	        
	        
	        // staff 엘리먼트
	        Element processInformation = doc.createElement("processInformation");
	        rootElement.appendChild(processInformation);
	        
	        // documentType 엘리먼트
	        Element destinationSystem = doc.createElement("destinationSystem");
	        destinationSystem.appendChild(doc.createTextNode(intfAppDTO.getDestinationSystem()));
	        processInformation.appendChild(destinationSystem);
	        
	        Element recipient = doc.createElement("recipient");
	        recipient.appendChild(doc.createTextNode(user.getUserNo()));
	        processInformation.appendChild(recipient);
	        
	        
	        Element documentStatus = doc.createElement("documentStatus");
	        documentStatus.appendChild(doc.createTextNode(intfAppDTO.getDocumentStatus()));
	        processInformation.appendChild(documentStatus);
	        
	        Element workflow  = doc.createElement("workflow");
	        processInformation.appendChild(workflow );
	        
	        Element documentDescription = doc.createElement("documentDescription");
	        rootElement.appendChild(documentDescription);
	        
	        Element work  = doc.createElement("work");
	        documentDescription.appendChild(work);
	        
	        
	        Element workManage  = doc.createElement("work_manage");
	        work.appendChild(workManage);
	        
	        
	        Element jobName = doc.createElement("job_name");
	        jobName.appendChild(doc.createTextNode(intfAppDTO.getJobName()));
	        workManage.appendChild(jobName);
	        
	        Element deptName = doc.createElement("dept_name");
	        jobName.appendChild(doc.createTextNode(intfAppDTO.getDeptName()));
	        workManage.appendChild(deptName);
	        
	        Element workRef  = doc.createElement("work_ref");
	        work.appendChild(workRef);
	        
	        
	        Element workItem  = doc.createElement("work_item");
	        workItem.setAttribute("work_item_code", "001");
	        workItem.setAttribute("work_item_name", intfAppDTO.getEmail());
	        workItem.setAttribute("work_item_type", "String");
	        work.appendChild(workItem);
	
	        
	        Element attachments  = doc.createElement("attachments");
	        rootElement.appendChild(attachments);
	        
	        for(int i=0; i<urlArr.length; i++)
	        {
	        	Element file  = doc.createElement("file");
	            attachments.appendChild(file);
	            
	            Element seq  = doc.createElement("seq");
	            seq.appendChild(doc.createTextNode(i+""));
	            file.appendChild(seq);
	            
	            // name 속성에는 파일확장자까지 작성 필요!
	            Element name  = doc.createElement("name");
	            CDATASection cData = doc.createCDATASection(fileName[i]+".pdf"); 
	            name.appendChild(cData);
	            file.appendChild(name);
	            
	            Element url  = doc.createElement("url");
	            url.appendChild(doc.createTextNode(urlArr[i]));
	            file.appendChild(url);
	        }
	        
	        // XML 파일로 쓰기
	        TransformerFactory transformerFactory = TransformerFactory.newInstance();
	        Transformer transformer = transformerFactory.newTransformer();
	
	        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
	        transformer.setOutputProperty(OutputKeys.INDENT, "yes");    DOMSource source = new DOMSource(doc);
	        //StreamResult result = new StreamResult(new FileOutputStream(new File("D:\\file.xml")));
	
	        // 파일로 쓰지 않고 콘솔에 찍어보고 싶을 경우 다음을 사용 (디버깅용)
	        // StreamResult result = new StreamResult(System.out);
	
	        // transformer.transform(source, result);
	        String xmlResult =doc.toString();
	
	        //줄바꿈(디버깅시 주석 해제)
	        StringWriter writer = new StringWriter();
	        transformer.transform(new DOMSource(doc), new StreamResult(writer));
	        
	        xmldata = writer.getBuffer().toString();
	        
	        System.out.println("--------------전자결재 인터페이스 XML결과-------------------");
	        System.out.println(xmldata);     
	        System.out.println("--------------전자결재 인터페이스 XML결과완료-----------------");
	        
	        
	         resultData[0]=requestIntf(xmldata,intfAppDTO,user);
	         resultData[1]=serialNum;
	
	         if(resultData[0].equals("1"))
	         {
	             if(intfAppDTO.getDocumentType().equals("woDayRpt"))
	             {
	                 intfAppDAO.woDayRptUpdate(intfAppDTO);
	             }
	         }
	         
//	        return resultData;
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
	        e.printStackTrace();
	    }
        
        return resultData;
    }
    
    
    

    public IntfAppDTO loadXml(String resultData, IntfAppDTO intfAppDTO)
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
         }

         catch (Exception e)
        {
             e.printStackTrace();
        }
        return intfAppDTO;
    }
    
    
    public String requestIntf(String xmlReturn, IntfAppDTO intfAppDTO, User user) throws Exception
    {
    	System.out.println("-----------전자결재 인터페이스 진행-------------------");
    	String xml_string_to_send = xmlReturn;
    	String resultData= "";
    	String code="";
    	HttpURLConnection connection = null;
    	OutputStream os =null;

    	try{
    		insertDetail(intfAppDTO);
           
    		//전송할 서버 url
    		URL searchUrl = new URL(MwareConfig.getAppAsurl());
    		//URL searchUrl = new URL("http://localhost:8081/xmlTest/SampleServlet");

    		connection = (HttpURLConnection)searchUrl.openConnection();

    		connection.setDoOutput(true);

    		connection.setRequestMethod("POST");

    		connection.setRequestProperty( "Content-Type", "application/x-www-form-urlencoded" );

    		connection.setRequestProperty( "Content-Length", Integer.toString(xml_string_to_send.length()) );

    		os = connection.getOutputStream();

    		os.write(("protID="+MwareConfig.getAppProtid()).getBytes());
    		os.write("&".getBytes());
    		os.write(("userID="+user.getUserNo()).getBytes());
    		os.write("&".getBytes());
    		os.write(("jobID="+MwareConfig.getAppJobid()).getBytes());
    		os.write("&".getBytes());
    		os.write(("docID="+intfAppDTO.getSerialNum()).getBytes());
    		os.write("&".getBytes());
    		os.write(("Document=" + URLEncoder.encode(xml_string_to_send,"UTF-8")).getBytes());
           
    		System.out.println("-----------------전자결재 인터페이스 파라미터----------------------------");
    		System.out.println("searchUrl : "+ searchUrl);
    		System.out.println("protID : "+ MwareConfig.getAppProtid());
    		System.out.println("userID : "+ user.getUserNo());
    		System.out.println("jobID : "+ MwareConfig.getAppJobid());
    		System.out.println("docID : "+ intfAppDTO.getSerialNum());
    		System.out.println("Document : "+ URLEncoder.encode(xml_string_to_send,"UTF-8"));
    		System.out.println(os);
    		System.out.println("-----------------전자결재 인터페이스 파라미터 종료-------------------------");

    		os.flush();
    		os.close();

    		// 응답 내용(BODY) 구하기
    		try (
    			InputStream in = connection.getInputStream();
    			ByteArrayOutputStream out = new ByteArrayOutputStream();) {
    			byte[] buf = new byte[1024 * 8];
    			int length = 0;
    			while ((length = in.read(buf)) != -1) {
    				out.write(buf, 0, length);
    				System.out.println(length);
    			}
    			System.out.println("-----------------결과값----------------------------");
    			System.out.println(new String(out.toByteArray(), "UTF-8"));
    			resultData=new String(out.toByteArray(), "UTF-8");
    			System.out.println("-----------------결과값종료----------------------------");

    			int idx = resultData.indexOf("<?xml");
    			resultData = resultData.substring(idx);
               
    			int idx2 = resultData.indexOf("</ndata>");
               
    			System.out.println(idx2+"값");
               
    			resultData= resultData.substring(0,idx2+8);

    			System.out.println("시작");
    			System.out.println(resultData);
    			System.out.println("종료");
               
               //서버로부터 xml 리턴받은값.. code 값이 담김.  
               //code : 0- 성공  ,   1 - 사용자 ID 존재하지않음 .   2- 업무 절차코드오류     3- 중복문서 ID     90-  XML validation fail     100- gw adaptor 내부오류
               intfAppDTO =loadXml(resultData,intfAppDTO);
               
               updateDetail(intfAppDTO);
               code=intfAppDTO.getReturnCode();
               System.out.println(code+"코드는얼마야");
           }
           // 접속 해제
           connection.disconnect();





       } catch( IOException e ){

           System.out.println("search URL connect failed: " + e.getMessage());

           e.printStackTrace();

       }finally{

           if(os!=null) os.close();

           connection.disconnect();

       }

        return code;

    }

    /*
     * 매개변수 설명
     * sender : 보내는사람(사번)
     * recUser : 받는사람(사번, 여러명인경우 사번^사번)
     * title : 제목
     * contents : 메일내용
     * type : 메일타입(default : 0)
     */
    public void sendMail(String sender, String recUser, String title, String contents, String type) throws Exception
    {
        IntfAppDTO intfAppDTO = new IntfAppDTO();
        
        intfAppDTO.setSenderId(sender);
        intfAppDTO.setMailUserId(recUser);
        intfAppDTO.setTitle("[메일연동 TEST입니다]" + title);
        intfAppDTO.setContent(contents);
        intfAppDTO.setType(type);
        
        System.out.println("-----------인터페이스Parameter------------");
        System.out.println("Sender : "+ sender);
        System.out.println("recUser : "+ recUser);
        System.out.println("title : "+ title);
        System.out.println("contents : "+ contents);
        System.out.println("type : "+ type);
        System.out.println("--------------------------------------");
        
        requestMailIntf(intfAppDTO);
    }
    
    public String requestMailIntf(IntfAppDTO intfAppDTO) throws Exception
    {
        System.out.println("-----------인터페이스진행-------------------");
           //String xml_string_to_send = xmlReturn;
           String resultData= "";
           String code="";
           HttpURLConnection connection = null;
           OutputStream os =null;

           try{
               
               String serialNum = intfAppDAO.getNextSequence("SQAMAILREQ_ID");
               intfAppDTO.setMailReqId(serialNum);
               insertTxMail(intfAppDTO);
               //전송할 서버 url
               
               URL searchUrl = new URL(MwareConfig.getMailAsurl());
               //URL searchUrl = new URL("http://localhost:8081/xmlTest/SampleServlet");

               connection = (HttpURLConnection)searchUrl.openConnection();

               connection.setDoOutput(true);

               connection.setRequestMethod("POST");


               connection.setRequestProperty( "Content-Type", "application/x-www-form-urlencoded" );

               //connection.setRequestProperty( "Content-Length", Integer.toString(xml_string_to_send.length()) );

               os = connection.getOutputStream();

               os.write(("sender_id="+intfAppDTO.getSenderId()).getBytes());
               os.write("&".getBytes());
               os.write(("user_list_string="+intfAppDTO.getMailUserId()).getBytes());
               os.write("&".getBytes());
               os.write(("title="+URLEncoder.encode(intfAppDTO.getTitle(),"UTF-8")).getBytes());
               os.write("&".getBytes());
               os.write(("content="+URLEncoder.encode(intfAppDTO.getContent(),"UTF-8")).getBytes());
               os.write("&".getBytes());
               os.write(("type=" + intfAppDTO.getType()).getBytes());

               os.flush();

               os.close();

               // 응답 내용(BODY) 구하기
               try (InputStream in = connection.getInputStream();
                       ByteArrayOutputStream out = new ByteArrayOutputStream()) {
                   byte[] buf = new byte[1024 * 8];
                   int length = 0;
                   while ((length = in.read(buf)) != -1) {
                       out.write(buf, 0, length);
                       System.out.println(length);
                   }
                   System.out.println("-----------------결과값시작----------------------------");
                   System.out.println(new String(out.toByteArray(), "UTF-8"));
                   resultData=new String(out.toByteArray(), "UTF-8");
                   System.out.println("-----------------결과값종료----------------------------");

                   int idx = resultData.indexOf("<?xml");
                   resultData = resultData.substring(idx);
                   
                   int idx2 = resultData.indexOf("</ndata>");
                   resultData= resultData.substring(0,idx2+8);

                   System.out.println("-----------------Result----------------------------");
                   System.out.println("idx2 : " +idx2+"값");
                   System.out.println("resultData : "+resultData);
                   System.out.println("Return Code :"+ code);
                   System.out.println("-----------------Result종료----------------------------");
                   
                   //서버로부터 xml 리턴받은값.. code 값이 담김.  
                   //code : 0- 성공  ,   1 - 사용자 ID 존재하지않음 .   2- 업무 절차코드오류     3- 중복문서 ID     90-  XML validation fail     100- gw adaptor 내부오류
                   intfAppDTO =loadXml(resultData,intfAppDTO);
                    
                   updateMailRslt(intfAppDTO);
               }
               // 접속 해제
               connection.disconnect();

           } catch( IOException e ){

               System.out.println("search URL connect failed: " + e.getMessage());

               e.printStackTrace();

           }finally{

               if(os!=null) os.close();

               connection.disconnect();

           }

        return code;

    }

    public int insertAppRslt(String serialNum,String status, String jobId) throws Exception
    {        
        return intfAppDAO.insertAppRslt(serialNum,status,jobId);
    }
    public int insertDetail(IntfAppDTO intfAppDTO) throws Exception
    {        
        return intfAppDAO.insertDetail(intfAppDTO);
    }
    
    public int updateDetail(IntfAppDTO intfAppDTO) throws Exception
    {        
        return intfAppDAO.updateDetail(intfAppDTO);
    }
    
    
    public int updateMailRslt(IntfAppDTO intfAppDTO) throws Exception
    {        
        return intfAppDAO.updateMailRslt(intfAppDTO);
    }
    
    public int updateWrkDayRpt(String serialNum,String status, String jobId) throws Exception
    {      
    	int rtnVal =0;
    	
    	//결재완료인 경우 프로세스
    	if("C".equals(status))
    	{
    		// Serial Num 으로 문서 종류와 ID를 조회한다. 
    		List<Map<String, Object>> appInfo = intfAppDAO.findAppInfo(serialNum);
    		
    		String docId = appInfo.get(0).get("DOCUMENTID").toString();
    		String docType = appInfo.get(0).get("DOCUMENTTYPE").toString();
    		
    		// 업무일지 결재인경우. User정보가 없으므로 comp_no, emp_id를  조회한다.
    		if("woDayRpt".equals(docType))
    		{
    			List<Map<String, Object>> resultMap = intfAppDAO.findWrkdayrptId(docId);
        		
        		User user = new User();
        		user.setCompNo(resultMap.get(0).get("COMPNO").toString());
        		user.setEmpId(resultMap.get(0).get("EMPID").toString());
        		
        		maWoDayRptDetailService.afterFlyinsAppComp(docId, user);
        		
        		rtnVal = intfAppDAO.updateWrkDayRpt(serialNum,status,jobId);
    		}
    	}
    	
        return rtnVal;
    }
    public int insertTxMail(IntfAppDTO intfAppDTO) throws Exception
    {
        return intfAppDAO.insertTxMail(intfAppDTO);
    }
    
    public String makeAtatchFile(IntfAppDTO intfAppDTO)
    {
//    	String serverPath = "http://"+MwareConfig.getServerName()+":"+MwareConfig.getServerPort()+MwareConfig.getContextPath();
    	String serverPath = "http://172.25.14.100:8080/dream";
        
        String fileURL=serverPath+"/UbiGateway";
        String servletURL1=serverPath+"/UbiForm";
        String servletURL2=serverPath+"/UbiData";
        String jrfFileDir=MwareConfig.getReportJrffiledir();
        String jrfFileName=intfAppDTO.getReportName()+".jrf";
        String dataSource="com.emaintec.datasource";
        String fileName=intfAppDTO.getReportName()+intfAppDTO.getSerialNum();
        String args=intfAppDTO.getArg();
        String exectype="TYPE6";
        String type="pdf";
        String exportFileName=MwareConfig.getWebAppPath()+"ubireport\\tempUpload\\"+fileName+".pdf";
        String serverDomain="";
        String fontPath="";
        
        intfAppDTO.setFileName(fileName+".pdf");
        
        System.out.println("----------------------전자결재 인터페이스 레포트 생성----------------------------");
        System.out.println("fileUrl : " + fileURL);
        System.out.println("servletURL1 : " + servletURL1);
        System.out.println("servletURL2 : " + servletURL2);
        System.out.println("웹앱 : " + MwareConfig.getWebAppPath());
        System.out.println("exportFileName : " + exportFileName);
        System.out.println("-------------------------------------------------------------------");
        
        /*
         *  type : 저장 파일의 TYPE(image,pdf,excel,excel_no,text,text_no,data)
- arg : Report 에 사용된 Argument 값
- fileURL : 웹에서 UbiGateway ROOT URL 경로
- servletURL1 : UbiForm Servlet URL 경로
- servletURL2 : UbiData Servlet URL 경로
- jrfFileDir : 서버상의 jrf 파일 위치 경로(절대경로)
- jrfFileName : 호출하는 Report File 명(확장자까지)
- dataSource : Report File 과 서버에 설정되어 있는 DB 연결정보(Report DB 연결 이름#서버 JNDI Name)
- exectype : 실행 Type (File Export 시 TYPE6)
- exportFileName : Export 하는 위치와 파일명 (ex. D:\\ubi_sample.pdf) 
         */

        UbiViewer ubiviewer = new UbiViewer(false, false);
        ubiviewer.setDebugMode (true);
        ubiviewer.setParameters (fileURL, servletURL1, servletURL2, jrfFileDir, jrfFileName, dataSource, args, exectype);
        ubiviewer.setExportParams (type, exportFileName);  //text,pdf,docx
        //ubiviewer.setServletRootURL (serverDomain + "/report/");
        //ubiviewer.setFontPath (fontPath);
        ubiviewer.fontRevision = true;
        ubiviewer.isDeflater = true;
        ubiviewer.isUnicode = false;
        ubiviewer.isBase64 = true;
        ubiviewer.isUTF8 = true;
         
        ubiviewer.loadReport();
        
        return fileName;
    }
    
    
    @SuppressWarnings("null")
    public String[] mailReq(IntfAppDTO intfAppDTO, User user) throws FactoryConfigurationError, TransformerFactoryConfigurationError, Exception
    {
        String xmldata = null;

        String[] resultData = new String[2];
        
        String serialNum = intfAppDAO.getNextSequence("SQASERIAL_NUM");
        intfAppDTO.setSerialNum(serialNum);

        return resultData;
    }
}
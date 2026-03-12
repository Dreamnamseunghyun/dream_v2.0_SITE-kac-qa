package intf.kac.sap.service.spring;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.sap.conn.jco.AbapException;
import com.sap.conn.jco.JCoDestination;
import com.sap.conn.jco.JCoException;
import com.sap.conn.jco.JCoFunction;
import com.sap.conn.jco.JCoTable;

import common.bean.User;
import common.util.DateUtil;
import dream.part.iss.wo.dao.MaPtIssDetailDAO;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;
import dream.part.rec.dao.MaPtRecDetailDAO;
import dream.part.rec.service.MaPtRecDetailService;
import intf.kac.sap.SapConnector;
import intf.kac.sap.SapConnector.MyDestinationDataProvider;
import intf.kac.sap.dao.KacSapIntfDAO;
import intf.kac.sap.service.KacSapIntfService;

/**
 * KAC SAP Interface serviceimpl 
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="kacSapIntfServiceTarget"
 * @spring.txbn id="kacSapIntfService"
 * @spring.property name="kacSapIntfDAO" ref="kacSapIntfDAO"
 * @spring.property name="maPtRecDetailDAO" ref="maPtRecDetailDAO"
 * @spring.property name="maPtIssDetailDAO" ref="maPtIssDetailDAO"
 * @spring.property name="maPtRecDetailService" ref="maPtRecDetailService"
 */
public class KacSapIntfServiceImpl implements KacSapIntfService
{
	private static final Logger logger = Logger.getLogger(KacSapIntfServiceImpl.class);
	
    private KacSapIntfDAO kacSapIntfDAO = null;
    
    private MaPtRecDetailDAO maPtRecDetailDAO = null;
    /** 자재출고확정 */
    private MaPtIssDetailDAO maPtIssDetailDAO = null;
    /** 자재입고 */
    private MaPtRecDetailService maPtRecDetailService = null;
    
    public MaPtRecDetailService getMaPtRecDetailService() {
		return maPtRecDetailService;
	}

	public void setMaPtRecDetailService(MaPtRecDetailService maPtRecDetailService) {
		this.maPtRecDetailService = maPtRecDetailService;
	}

	public MaPtIssDetailDAO getMaPtIssDetailDAO()
    {
        return maPtIssDetailDAO;
    }

    public void setMaPtIssDetailDAO(MaPtIssDetailDAO maPtIssDetailDAO)
    {
        this.maPtIssDetailDAO = maPtIssDetailDAO;
    }

    public MaPtRecDetailDAO getMaPtRecDetailDAO() 
    {
        return maPtRecDetailDAO;
    }

    public void setMaPtRecDetailDAO(MaPtRecDetailDAO maPtRecDetailDAO) 
    {
        this.maPtRecDetailDAO = maPtRecDetailDAO;
    }
    
	public KacSapIntfDAO getKacSapIntfDAO() {
		return kacSapIntfDAO;
	}

	public void setKacSapIntfDAO(KacSapIntfDAO kacSapIntfDAO) {
		this.kacSapIntfDAO = kacSapIntfDAO;
	}

	/**
	 * 자재마스터 Interface
	 */
	public void partMstrIntf(String compNo) throws JCoException 
	{
      	String destName = "SAP_PTMSTR";
        String functionName = "ZF_CMMS_IF_06";
        SapConnector dest;

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        //Execute!!
        try {
        	function.execute(destination);

        	String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        //결과 Status, Message
	        System.out.println("===================KAC Part Master Interface ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+function.getExportParameterList().getValue("E_RTNMSG").toString());
	        System.out.println("=============================================================");
	
	        if("S".equals(rtnType))
	        {	        	
	        	//결과 Table
	        	JCoTable table = function.getTableParameterList().getTable("T_ZSMM006");
	        	
	        	for (int i = 0; i < table.getNumRows(); i++) {
	        		table.setRow(i);
	        		
	        		System.out.println(table.getString("MATNR")); //자재번호
	        		System.out.println(table.getString("WERKS")); //플랜트
	        		System.out.println(table.getString("MAKTX")); //자재내역
	        		System.out.println(table.getString("BISMT")); //기존자재번호
	        		System.out.println(table.getString("MEINS")); //기본단위
	        		System.out.println(table.getString("MATKL")); //자재그룹
	        		System.out.println(table.getString("WGBEZ")); //자재그룹내역
	        		System.out.println(table.getString("GROES")); //크기/치수
	        		
	        		//자재마스터 정보를 자재마스터 인터페이스 테이블에 저장 
	        		kacSapIntfDAO.insertPartsIntfRst(table);
	        	}
	        	
	        	
	        	//인터페이스 자재마스터를 실자재쪽에 MERGE
	        	kacSapIntfDAO.updateParts(compNo);
	        }
	
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	        
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	    	
	        return;
	    }
	
	}

	/**
	 * 자재출고 (예비품)
	 */
	public Map<String, String> partIssueIntf(String I_MATNR, String I_WERKS, String I_LGORT, String I_CHARG, String I_MENGE, String I_BWART, User user, String title, String ptisslistId) throws JCoException 
	{
		String destName = "SAP_PT_ISSUE";
        String functionName = "ZF_CMMS_IF_07";
        SapConnector dest;
        Map<String,String> rtnMap = new HashMap<String,String>();

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        String I_GRUND = "0"; //이동사유
        String I_BUDAT = DateUtil.getDateTime("yyyyMMdd");
        //==========이동유형===========
//        String I_BWART = "965"; //소모품비 - 저장품
//        String perChr = I_CHARG.substring(0,1);
//        if("B".equals(perChr))  I_BWART = "981"; // 부외예비품 사용처리
//        else if("C".equals(perChr))  I_BWART = "983"; //비용재고 사용처리
        
        //Import Parameters...
        function.getImportParameterList().setValue("I_MATNR", I_MATNR); //자재번호 
        function.getImportParameterList().setValue("I_WERKS", I_WERKS); //플랜트
        function.getImportParameterList().setValue("I_LGORT", I_LGORT); //저장위치
        function.getImportParameterList().setValue("I_CHARG", I_CHARG); //배치번호
        function.getImportParameterList().setValue("I_WEMPF", user.getEmpName()); //자재수령인/납품처 (Emp No?)
        function.getImportParameterList().setValue("I_BUDAT", I_BUDAT); //전기일 (2016.01.02)
        function.getImportParameterList().setValue("I_MENGE", I_MENGE); //수량
        function.getImportParameterList().setValue("I_BWART", I_BWART); //이동유형(재고관리)
        function.getImportParameterList().setValue("I_BKTXT", title); //전표 헤더 텍스트
        function.getImportParameterList().setValue("I_GRUND", I_GRUND); //이동사유  (?, 0, 11)

        
        //Execute!!
        try {
        	function.execute(destination);


	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        //결과 Status, Message
	        System.out.println("===================KAC 자재출고 (예비품) Interface ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("I_MATNR : " + I_MATNR); //자재번호 
	        System.out.println("I_WERKS : " +  I_WERKS); //플랜트
	        System.out.println("I_LGORT : " +  I_LGORT); //저장위치
	        System.out.println("I_CHARG : " + I_CHARG); //배치번호
	        System.out.println("I_WEMPF : " + user.getEmpName()); //자재수령인/납품처 (Emp No?)
	        System.out.println("I_BUDAT : " + I_BUDAT); //전기일 (2016.01.02)
	        System.out.println("I_MENGE : " + I_MENGE); //수량
	        System.out.println("I_BWART : " + I_BWART); //이동유형(재고관리)
	        System.out.println("I_BKTXT : " + title); //전표 헤더 텍스트
	        System.out.println("I_GRUND : " + I_GRUND); //이동사유  (?, 0, 11)
	        System.out.println("=============================================================");
	
	        //결과값
	        String erpissNo = function.getExportParameterList().getValue("E_MBLNR").toString(); //자재문서번호
	        String erpYyyy  = function.getExportParameterList().getValue("E_MJAHR").toString(); //자재전표년도 
	        
	        //자재출고  Log Table에 저장
	        kacSapIntfDAO.insertPtIssLog(I_MATNR,I_WERKS,I_LGORT,I_CHARG,user.getEmpName(),I_BUDAT,I_MENGE,I_BWART, title, I_GRUND, erpissNo, erpYyyy);
	
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	        
	        rtnMap.put("rtnType", rtnType);
	        rtnMap.put("rtnMsg", rtnMsg);
	        rtnMap.put("erpissNo", erpissNo);
	        rtnMap.put("erpYyyy", erpYyyy);
	        rtnMap.put("budat", I_BUDAT);
        
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	    }
	
		return rtnMap;
	}
	

	/**
	 * 자재출고취소
	 */
	public Map<String,String> cancelPartIssueIntf(String I_MBLNR, String I_MJAHR, String I_BUDAT, User user, MaPtIssDetailDTO maPtIssDetailDTO) throws JCoException 
	{
		// TODO Auto-generated method stub
		String destName = "SAP_PT_CANCELISSUE";
        String functionName = "ZF_CMMS_IF_09";
        SapConnector dest;
        Map<String,String> rtnMap = new HashMap<String,String>();

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");
        
             
        //Import Parameters...
        function.getImportParameterList().setValue("I_MBLNR", I_MBLNR.trim()); //자재문서번호 
        function.getImportParameterList().setValue("I_MJAHR", I_MJAHR.trim()); //자재전표연도
        function.getImportParameterList().setValue("I_BUDAT", I_BUDAT.trim()); //전표의 전기일
        
        //Execute!!
        try {
        	function.execute(destination);
        

	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        //결과 Status, Message
	        System.out.println("===================KAC 예비품 자재출고취소 Interface ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("I_MBLNR : " + I_MBLNR.trim()); //자재문서번호 
	        System.out.println("I_MJAHR : " + I_MJAHR.trim()); //자재전표연도
	        System.out.println("I_BUDAT : " + I_BUDAT.trim()); //전표의 전기일
	        System.out.println("=============================================================");
	
	        //결과LOG Table에 저장
	        kacSapIntfDAO.insertCancelPtIssLog(I_MBLNR, I_MJAHR, I_BUDAT, rtnType, rtnMsg);
	        	
//			rtnMap.put("rtnType", rtnType);
//			rtnMap.put("I_MBLNR", I_MBLNR);
//			rtnMap.put("I_MJAHR", I_MJAHR);
			
			rtnMap.put("rtnType", rtnType);
	        rtnMap.put("rtnMsg", rtnMsg);
	        rtnMap.put("erpissNo", I_MBLNR);
	        rtnMap.put("erpYyyy", I_MJAHR);
	        rtnMap.put("budat", I_BUDAT);
	        
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	        
        } catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	    }
		
		return rtnMap;
	}

	/**
	 * 자재출고 (재활용품)
	 */
	public Map<String, String> recPartIssueIntf(String WERKS, String LGORT, String MATNR, String Z_SPDAT, String Z_SEQNO, String compNo) throws JCoException 
	{
		String destName = "SAP_RECPT_ISSUE";
        String functionName = "ZF_CMMS_IF_08";
        SapConnector dest;
        Map rtnMap = new HashMap();

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        String Z_STAT = "";
        String Z_USDAT = DateUtil.getDateTime("yyyyMMdd"); //재활용일자
        String Z_WERKS = WERKS;
        String Z_LGORT = LGORT;

        //Import Parameters...
        function.getImportParameterList().setValue("WERKS", WERKS); //key
        function.getImportParameterList().setValue("LGORT", LGORT); //key
        function.getImportParameterList().setValue("MATNR", MATNR); //key
        function.getImportParameterList().setValue("Z_SPDAT", Z_SPDAT); //
        function.getImportParameterList().setValue("Z_STAT", Z_STAT); //재활용상태('':재활용가능, B:재활용중,F:재활용완료)
        function.getImportParameterList().setValue("Z_USDAT", Z_USDAT); //재활용일자
        function.getImportParameterList().setValue("Z_WERKS", Z_WERKS); //
        function.getImportParameterList().setValue("Z_LGORT", Z_LGORT); //
        function.getImportParameterList().setValue("Z_SEQNO", Z_SEQNO); //순번 key

        
        //Execute!!
        try {
        	function.execute(destination);


	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        //결과 Status, Message
	        System.out.println("===================KAC 자재출고 (재활용품) ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("WERKS : " + WERKS); //key
	        System.out.println("LGORT : " + LGORT); //key
	        System.out.println("MATNR : " + MATNR); //key
	        System.out.println("Z_SPDAT : " + Z_SPDAT); //
	        System.out.println("Z_STAT : " + Z_STAT); //재활용상태('':재활용가능, B:재활용중,F:재활용완료)
	        System.out.println("Z_USDAT : " + Z_USDAT); //재활용일자
	        System.out.println("Z_WERKS : " + Z_WERKS); //
	        System.out.println("Z_LGORT : " + Z_LGORT); //
	        System.out.println("Z_SEQNO : " + Z_SEQNO); //순번 key
	        System.out.println("=============================================================");
	
	        //자재출고  Log Table에 저장
	        kacSapIntfDAO.insertRecPtIssLog(WERKS, LGORT, MATNR, Z_SPDAT, Z_SEQNO, rtnType, rtnMsg, compNo, Z_USDAT);
	        
	        //인터페이스가 성공하면 업뎃
	        if("S".equals(rtnType))
	        {
	
	        }
	
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	        
	        rtnMap.put("rtnType",rtnType);
	        rtnMap.put("rtnMsg",rtnMsg);
        
			} catch (AbapException e) {
		    	System.out.println("================Execute Error=================");
		    	System.out.println(e.toString());
		    	System.out.println("==============================================");
		    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
		
		    }
	
		return rtnMap;
	}
	

	//재활용품 출고취소
	public Map<String, String> cancelRecPartIssueIntf(String WERKS, String LGORT, String MATNR, String Z_SPDAT,
			String Z_SEQNO, String compNo) throws JCoException {
		String destName = "SAP_RECPT_CANCELISSUE";
        String functionName = "ZF_CMMS_IF_17";
        SapConnector dest;

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");
        
        //Import Parameters...
        function.getImportParameterList().setValue("WERKS", WERKS); //
        function.getImportParameterList().setValue("LGORT", LGORT); //
        function.getImportParameterList().setValue("MATNR", MATNR); //
        function.getImportParameterList().setValue("Z_SPDAT", Z_SPDAT); //
        function.getImportParameterList().setValue("Z_SEQNO", Z_SEQNO); //

        
        //Execute!!
        try {
        	function.execute(destination);
        

	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        //결과 Status, Message
	        System.out.println("===================KAC 재활용품출고취소 ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("WERKS : " + WERKS); 
	        System.out.println("LGORT : " + LGORT); 
	        System.out.println("MATNR : " + MATNR); 
	        System.out.println("Z_SPDAT : " + Z_SPDAT); 
	        System.out.println("Z_SEQNO : " + Z_SEQNO); 
	        System.out.println("=============================================================");
	
	        //자재출고  Log Table에 저장
	//        kacSapIntfDAO.insertRecPtIssLog(WERKS, LGORT, MATNR, Z_SPDAT, Z_SEQNO, rtnType, rtnMsg, compNo, Z_USDAT);
	        
	        //인터페이스가 성공하면 업뎃
	        if("S".equals(rtnType))
	        {
	
	        }
	
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	        
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	    }
	
		return null;
	}
	
	/**
	 * 현재고
	 */
	public void partSotckIntf(String I_MATNR, String I_WERKS, String I_LGORT, String compNo) throws JCoException 
	{
		String destName = "SAP_PT_STOCK";
        String functionName = "ZF_CMMS_IF_03";
        SapConnector dest;

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        //Import Parameters...
        function.getImportParameterList().setValue("I_MATNR", I_MATNR); //자재번호 
        function.getImportParameterList().setValue("I_WERKS", I_WERKS); //플랜트
        function.getImportParameterList().setValue("I_LGORT", I_LGORT); //저장위치 
		
        //자재재고조회 Log Table에 저장
        
        //Execute!!
        try {
        	function.execute(destination);

        	//결과 Status, Message
	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        System.out.println("===================KAC 현재고 Interface ================");
	        System.out.println("I_MATNR : "+ I_MATNR); //자재번호 
	        System.out.println("I_WERKS : "+ I_WERKS); //플랜트
	        System.out.println("I_LGORT : "+ I_LGORT); //저장위치 
	        System.out.println("RESULT TYPE : "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("=============================================================");
	
	        //결과 Table
	        JCoTable table = function.getTableParameterList().getTable("T_ZSMM003");
	        
	        kacSapIntfDAO.deletePtStockIntf();
	        
	        for (int i = 0; i < table.getNumRows(); i++) {
	            table.setRow(i);
	
	            table.getString("MATNR"); //자재번호
	            table.getString("MAKTX"); //자재내역
	            table.getString("WERKS"); //플랜트
	            table.getString("PSTAT"); //유지보수상태
	            table.getString("LGORT"); //저장위치
	            table.getString("LGOBE"); //저장위치내역
	            table.getString("LABST"); //평가된 사용가능재고 (저장위치별 자재량)
	            table.getString("VERPR"); //이동평균가/주기단위가격
	            table.getString("LGPBE"); //저장빈
	            table.getString("CHARG"); //배치번호
	            table.getString("CLABS"); //평가된 사용가능재고(배치번호별 자재량) 
	            table.getString("Z_UUSE"); //운용수준
	            table.getString("Z_USAFE"); //안전수준
	            table.getString("Z_GRD"); //등급
	            table.getString("Z_SEL"); //선정유무
	            table.getString("MEINS"); //기본단위
	            table.getString("WAERS"); //통화키
	            table.getString("FVDT1"); //취득일
	            table.getString("FVDT2"); //입고일
	            table.getString("Z_STD_C"); //표준코드
	            table.getString("Z_FCNM_S"); //시설명
	            table.getString("Z_EQNM"); //장비명
	            table.getString("STOCK"); //재고수준
	            table.getString("Z_FIXQ"); //장착수량
	            table.getString("VERPR_AVG"); //평균단가

	            /**
	             * Purchase Order 기준으로 재고가 들어온다.
	             * Purchase Order 기준으로 출고처리 해야 한다.
	             */
	            
	            //자재재고현황 정보를 자재재고현황 인터페이스 테이블에 저장 
	            kacSapIntfDAO.insertPtStockIntf(table, rtnType, rtnMsg);
	        }
	        
	        if(!"".equals(I_MATNR) && null != I_MATNR)
	        {
	        	kacSapIntfDAO.deleteStock(compNo, I_MATNR, I_WERKS, I_LGORT);
	        	kacSapIntfDAO.deleteSaftyStock(compNo, I_MATNR, I_WERKS, I_LGORT);
	        }
	        
	        //인터페이스 재고를 실자재쪽에 MERGE
	        kacSapIntfDAO.updateStock(compNo, I_MATNR, I_WERKS);
	        //안전재고 업데이트
	        kacSapIntfDAO.updateSafetyStock(compNo);
	
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	    }
	
	}

	/**
	 * 재고수준변경
	 */
	public Map<String,String> partSotckUpdateIntf(String I_WERKS, String I_LGORT, String I_MATNR, String I_GJAHR, String I_Z_UUSE, String I_Z_USAFE, String I_Z_FIXQ) throws JCoException 
	{
		// TODO Auto-generated method stub
		String destName = "SAP_PT_CANCELISSUE";
        String functionName = "ZF_CMMS_IF_13";
        SapConnector dest;
        Map<String,String> rtnMap = new HashMap();

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        
        //Import Parameters...
        function.getImportParameterList().setValue("I_WERKS", I_WERKS); //플랜트 
        function.getImportParameterList().setValue("I_LGORT", I_LGORT); //저장위치
        function.getImportParameterList().setValue("I_MATNR", I_MATNR); //자재번호
        //function.getImportParameterList().setValue("I_GJAHR", I_GJAHR); //회계연도
        function.getImportParameterList().setValue("I_Z_UUSE", I_Z_UUSE); //운용수준
        function.getImportParameterList().setValue("I_Z_USAFE", I_Z_USAFE); //안전수준
        function.getImportParameterList().setValue("I_Z_FIXQ", I_Z_FIXQ); //장착수량

        
        //Execute!!
        try {
        	function.execute(destination);
	
	
	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        rtnMap.put("rtnType", rtnType);
	        rtnMap.put("rtnMsg", rtnMsg);
	        
	        //결과 Status, Message
	        System.out.println("===================KAC 재고수준변경 Interface ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("I_WERKS : " + I_WERKS); //플랜트 
	        System.out.println("I_LGORT : " + I_LGORT); //저장위치
	        System.out.println("I_MATNR : " + I_MATNR); //자재번호
	        //System.out.println("I_GJAHR : " + I_GJAHR); //회계연도
	        System.out.println("I_Z_UUSE : " + I_Z_UUSE); //운용수준
	        System.out.println("I_Z_USAFE : " + I_Z_USAFE); //안전수준
	        System.out.println("I_Z_FIXQ : " + I_Z_FIXQ); //장착수량
	        System.out.println("=============================================================");
	
	        //결과LOG Table에 저장
			
			if("S".equals(rtnType))
	        {   
	          //완료 후 수량변경
	           
	        }
			
			com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
			
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	
	    }
	
		return rtnMap;
	}

	/**
	 * 자재입고(예비품)
	 * prreclistId, 자재번호, 플랜트, 전표의전기일, 수량, 회사번호
	 * @throws Exception 
	 */
	public Map<String,String> partRecIntf(String I_MATNR, String I_WERKS, String I_LGORT, String I_MENGE, String compNo) throws Exception 
	{
		String destName = "SAP_PT_REC";
        String functionName = "ZF_CMMS_IF_04";
        SapConnector dest;
        Map<String,String> rtnMap = new HashMap();
        
        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        String I_DANGA = "0";
        String I_BUDAT = DateUtil.getDateTime("yyyyMMdd");

        //Import Parameters...
        function.getImportParameterList().setValue("I_MATNR", I_MATNR.trim()); //자재번호 
        function.getImportParameterList().setValue("I_WERKS", I_WERKS.trim()); //플랜트
        function.getImportParameterList().setValue("I_LGORT", I_LGORT.trim()); //저장위치
        function.getImportParameterList().setValue("I_BUDAT", I_BUDAT.trim()); //전기일
        function.getImportParameterList().setValue("I_MENGE", I_MENGE.trim()); //수량
        function.getImportParameterList().setValue("I_DANGA", I_DANGA.trim()); //단가
        
        //Execute!!
        try {
        	function.execute(destination);


	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        //결과 Status, Message
	        System.out.println("===================KAC 입고(부외예비품) ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("I_MATNR : " + I_MATNR.trim()); //자재번호 
	        System.out.println("I_WERKS : " + I_WERKS.trim()); //플랜트
	        System.out.println("I_LGORT : " + I_LGORT.trim()); //저장위치
	        System.out.println("I_BUDAT : " + I_BUDAT.trim()); //전기일
	        System.out.println("I_MENGE : " + I_MENGE.trim()); //수량
	        System.out.println("I_DANGA : " + I_DANGA.trim()); //단가
	        System.out.println("=============================================================");
	
	        
	        rtnMap.put("rtnType", rtnType);
	        rtnMap.put("rtnMsg", rtnMsg);
	        //자재입고처리(예비품) Log Table에 저장
	//        kacSapIntfDAO.insertPtRecLog(I_MATNR,I_WERKS, I_LGORT,Z_FIXQ,Z_UUSE,Z_USAFE,Z_GRADE,
	//        		Z_STD_C,Z_UQTY1,Z_UQTY2,Z_UQTY3,rtnType, rtnMsg );
	        
	        //성공하면 입고처리 상태 변화(완료)
	        if("S".equals(rtnType))
	        { 
	//        	MaPtRecDetailDTO maPtRecDetailDTO =  maPtRecDetailDAO.findDetail(compNo, "ko", prreclistId);
	//
	//            String ptRecHistId = maPtRecDetailDAO.getNextSequence("SQAPTRECHIST_ID");
	//            maPtRecDetailDAO.insertRecHistory(ptRecHistId, maPtRecDetailDTO);
	//            maPtRecDetailDAO.executeSpPtInstock(compNo, ptRecHistId);
	        }
	        
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	        
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	
	    }
	
        return rtnMap;
	}

	/**
	 * 자재입고(재활용품)
	 */
	public Map<String,String> recPartRecIntf(String I_MATNR, String I_WERKS, String I_LGORT, String MENGE, String compNo) throws JCoException 
	{
		String destName = "SAP_REC_PT_REC";
        String functionName = "ZF_CMMS_IF_05";
        SapConnector dest;
        Map rtnMap = new HashMap();

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        String Z_SPDAT = DateUtil.getDateTime("yyyyMMdd");
        String Z_FRDAT = DateUtil.getDateTime("yyyyMMdd");
        String VERPR = "0";
        String Z_REMK = "";
        String Z_STAT = "";
        
        //Import Parameters...
        function.getImportParameterList().setValue("MATNR", I_MATNR.trim()); //자재번호 
        function.getImportParameterList().setValue("WERKS", I_WERKS.trim()); //플랜트
        function.getImportParameterList().setValue("LGORT", I_LGORT.trim()); //저장위치
        function.getImportParameterList().setValue("Z_SPDAT", Z_SPDAT.trim()); //등재일
        function.getImportParameterList().setValue("Z_FRDAT", Z_FRDAT.trim()); //취득일
        function.getImportParameterList().setValue("VERPR", VERPR.trim()); //단가
        function.getImportParameterList().setValue("MENGE", MENGE.trim()); //사용실적
        function.getImportParameterList().setValue("Z_REMK", Z_REMK.trim()); //비고
        function.getImportParameterList().setValue("Z_STAT", Z_STAT.trim()); //재활용상태

        
        //Execute!!
        try {
        	function.execute(destination);

	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        if("S".equals(rtnType))
	        { 	        	
	        	//결과 Table
	        	JCoTable table = function.getTableParameterList().getTable("T_ZSMM005");
	        	
	        	for (int i = 0; i < table.getNumRows(); i++) {
	        		table.setRow(i);
	        		
	        		System.out.println(table.getString("WERKS")); //플랜트
	        		System.out.println(table.getString("LGORT")); //저장위치
	        		System.out.println(table.getString("MATNR")); //자재번호
	        		System.out.println(table.getString("MAKTX")); //자재내역
	        		System.out.println(table.getString("Z_SPDAT")); //등재일
	        		System.out.println(table.getString("Z_SEQNO")); //순번
	        		System.out.println(table.getString("SAKTO")); //G/L계정번호
	        		System.out.println(table.getString("Z_FRDAT")); //취득일
	        		System.out.println(table.getString("Z_USDAT")); //재활용일자
	        		System.out.println(table.getString("Z_LGORT")); //저장위치
	        		System.out.println(table.getString("Z_WERKS")); //플랜트
	        		System.out.println(table.getString("Z_STAT")); //상태 ('' 재활용가능)
	        		System.out.println(table.getString("VERPR")); //단가
	        		System.out.println(table.getString("PEINH")); //가격단위
	        		System.out.println(table.getString("Z_REMK")); //비고
	        		
	        		//재활용자재목록 테이블에 저장 
	        		kacSapIntfDAO.insertRecPt(table, rtnType, rtnMsg, compNo);
	        		
	        	}
	        	
	        	rtnMap.put("rtnTable", table);
	        }

	        rtnMap.put("rtnType", rtnType);
	        rtnMap.put("rtnMsg", rtnMsg);
	        
	        //결과 Status, Message
	        System.out.println("===================KAC 자재입고(재활용품) Interface ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("MATNR : " + I_MATNR.trim()); //자재번호 
	        System.out.println("WERKS : " + I_WERKS.trim()); //플랜트
	        System.out.println("LGORT : " + I_LGORT.trim()); //저장위치
	        System.out.println("Z_SPDAT : " + Z_SPDAT.trim()); //등재일
	        System.out.println("Z_FRDAT : " + Z_FRDAT.trim()); //취득일
	        System.out.println("VERPR : " + VERPR.trim()); //단가
	        System.out.println("MENGE : " + MENGE.trim()); //사용실적
	        System.out.println("Z_REMK : " + Z_REMK.trim()); //비고
	        System.out.println("Z_STAT : " + Z_STAT.trim()); //재활용상태
	        System.out.println("=============================================================");
	
	        
	        //자재입고처리(예비품) Log Table에 저장
	        kacSapIntfDAO.insertRecPtRecLog(I_MATNR,I_WERKS, I_LGORT,Z_SPDAT,Z_FRDAT,VERPR,MENGE,
	        		Z_REMK, Z_STAT, rtnType, rtnMsg );
	        
	        //성공하면 입고처리 상태 변화(완료)
	        if("S".equals(rtnType))
	        { 
	        	
	        }
	        
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
			
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	
	    }
	
        return rtnMap;
	}

	/**
	 * 플랜트 인터페이스
	 * @throws JCoException 
	 */
	public void plantIntf(String compNo) throws JCoException 
	{
		String destName = "SAP_PLANT";
        String functionName = "ZF_CMMS_IF_01";
        SapConnector dest;

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        
        //Execute!!
        try {
        	function.execute(destination);


	        //결과 Status, Message
	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        System.out.println("===================KAC 플랜트 인터페이스 Interface ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("=============================================================");

	        if("S".equals(rtnType))
	        {	        	
	        	//결과 Table
	        	JCoTable table = function.getTableParameterList().getTable("T_ZSMM001");
	        	
	        	for (int i = 0; i < table.getNumRows(); i++) {
	        		table.setRow(i);
	        		
	        		System.out.println(table.getString("WERKS")); //플랜트
	        		System.out.println(table.getString("NAME1")); //유지보수상태
	        		
	        		//플랜트 정보를 플랜트 인터페이스 테이블에 저장 
	        		kacSapIntfDAO.insertPlant(table, rtnType, rtnMsg);
	        	}
	        	
	        	//인터페이스 플랜트 정보를 플랜트 테이블에 MERGE
	        	kacSapIntfDAO.updatePlant(compNo);
	        }
	
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	
	    }
	
	}

	/**
	 * 저장위치 인터페이스
	 * @throws JCoException 
	 */
	public void warehouseIntf(String compNo) throws JCoException 
	{
		String destName = "SAP_WAREHOUSE";
        String functionName = "ZF_CMMS_IF_02";
        SapConnector dest;

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        
        //Execute!!
        try {
        	function.execute(destination);


	        //결과 Status, Message
	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        System.out.println("===================KAC 저장위치 Interface ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("=============================================================");
	       
	        if("S".equals(rtnType))
	        {	        	
	        	//결과 Table
	        	JCoTable table = function.getTableParameterList().getTable("T_ZSMM002");
	        	
	        	for (int i = 0; i < table.getNumRows(); i++) {
	        		table.setRow(i);
	        		
	        		System.out.println(table.getString("WERKS")); //플랜트
	        		System.out.println(table.getString("LGORT")); //저장위치
	        		System.out.println(table.getString("LGOBE")); //저장위치내역
	        		
	        		//창고정보를 창고 인터페이스 테이블에 저장 
	        		kacSapIntfDAO.insertWarehouse(table,rtnType,rtnMsg );
	        	}
	        	
	        	//인터페이스 창고 정보를 창고 테이블에 MERGE
	        	kacSapIntfDAO.updateWarehouse(compNo);
	        }
	
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	        
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	    }
	}

	/**
	 * 인사정보
	 */
	public void empIntf(String compNo) throws JCoException 
	{
		String destName = "SAP_EMP";
        String functionName = "ZF_CMMS_IF_10";
        SapConnector dest;

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        //Execute!!
        try {
        	function.execute(destination);
	
	
	        //결과 Status, Message
	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        System.out.println("===================KAC 인사정보 Interface ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("=============================================================");
	
	        if("S".equals(rtnType))
	        {
	        	//결과 Table
	        	JCoTable table = function.getTableParameterList().getTable("T_ZSMM010");
	        	
	        	for (int i = 0; i < table.getNumRows(); i++) {
	        		table.setRow(i);
	        		
	        		System.out.println(table.getString("PERNR")); //사원번호
	        		System.out.println(table.getString("ENAME")); //사원또는 지원자의 포맷된 이름
	        		System.out.println(table.getString("ORGEH")); //조직단위
	        		System.out.println(table.getString("ORGEH_NM")); //조직명
	        		System.out.println(table.getString("ZRANK")); //직급
	        		System.out.println(table.getString("ZRANKID")); //직급명
	        		System.out.println(table.getString("ZPOS")); //직위
	        		System.out.println(table.getString("ZPOSID")); //직위명
	        		System.out.println(table.getString("ZJIKUN")); //직군
	        		System.out.println(table.getString("ZJIKUN_NM")); //직군명
	        		System.out.println(table.getString("ZJIKMU")); //직무
	        		System.out.println(table.getString("ZJIKMUID")); //직무명
	        		System.out.println(table.getString("ZMGK")); //직렬
	        		System.out.println(table.getString("ZMGKID")); //직렬명
	        		System.out.println(table.getString("ZMGKSUB")); //세부직렬
	        		System.out.println(table.getString("DAT01")); //최초입사일
	        		System.out.println(table.getString("DAT05")); //임용일
	        		System.out.println(table.getString("DAT02")); //승진일(현직급)
	        		System.out.println(table.getString("DAT03")); //보직일(현직급)
	        		System.out.println(table.getString("DAT06")); //근무지정일
	        		System.out.println(table.getString("SCHKZ")); //근무일정규칙
	        		System.out.println(table.getString("AWART")); //근무/휴무유형
	        		System.out.println(table.getString("ATEXT")); //근무/휴무 유형 텍스트
	        		System.out.println(table.getString("NUM01")); //통신번호
	        		System.out.println(table.getString("STAT2")); //고용상태
	        		System.out.println(table.getString("STAT2_NM")); //고용상태명
	        		System.out.println(table.getString("JIK_DAT")); //직위해제일
	        		System.out.println(table.getString("HU_DAT")); //휴무일
	        		System.out.println(table.getString("BOK_DAT")); //복직일
	        		
	        		//인사 정보를 인사 인터페이스 테이블에 저장 
	        		kacSapIntfDAO.insertEmp(table, rtnType, rtnMsg);
	        	}
	        	
	        	//인터페이스 인사 정보를 TAEMP 테이블에 MERGE
	        	kacSapIntfDAO.updateEmp(compNo);
	        	// TAEMP 정보를 TAUSER 테이블에 MERGE
	        	kacSapIntfDAO.updateUser(compNo);
	        	String[] chkUserNo = kacSapIntfDAO.checkUserNo(compNo);
	        	for(int i = 0; i<chkUserNo.length; i++) {
	        	    kacSapIntfDAO.updateUserPw(compNo, chkUserNo[i]);
	        	}
	        }
	
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
			
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	
	    }
	
	}

	/**
	 * 자격증
	 * @throws JCoException 
	 */
	public void empCertIntf(String compNo) throws JCoException 
	{
		String destName = "SAP_EMP";
        String functionName = "ZF_CMMS_IF_11";
        SapConnector dest;

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        
        //Execute!!
        try {
        	function.execute(destination);


	        //결과 Status, Message
	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        System.out.println("===================KAC Certi Interface ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("=============================================================");
	
	        //결과 Table
	        JCoTable table = function.getTableParameterList().getTable("T_ZSMM011");
	        
	        for (int i = 0; i < table.getNumRows(); i++) {
	            table.setRow(i);
	
	            System.out.println(table.getString("PERNR")); //사원번호
	            System.out.println(table.getString("BEGDA")); //시작일
	            System.out.println(table.getString("ZQSH")); //취득분야
	            System.out.println(table.getString("ZQSHID")); //취득분야명
	            System.out.println(table.getString("ZQITEM")); //자격종목
	            System.out.println(table.getString("ZQITEMID")); //자격종목명
	            System.out.println(table.getString("ZQGRADE")); //자격등급
	            System.out.println(table.getString("ZQGRADEID")); //자격등급명
	            System.out.println(table.getString("ZQDATE")); //신고일
	            System.out.println(table.getString("ZQVDATE")); //자격유효일
	            System.out.println(table.getString("ZQIDNO")); //자격번호
	            System.out.println(table.getString("ZQCHECK")); //자격가점여부
	            System.out.println(table.getString("ZQOFFORD")); //자격발령처
	            System.out.println(table.getString("ZDOCID")); //문서번호
	            
	            //자격증 정보를 자격증정보 인터페이스 테이블에 저장 
	            kacSapIntfDAO.insertEmpCert(table, rtnType, rtnMsg);
	        }
	        
	        //인터페이스 개인자격증 정보를 개인별자격증 테이블에 MERGE
	        //나중에...
	        
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	        
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	
	    }
	}

	/**
	 * 조직정보
	 * @throws JCoException 
	 */
	public void deptIntf(String compNo) throws JCoException 
	{
		String destName = "SAP_DEPT";
        String functionName = "ZF_CMMS_IF_12";
        SapConnector dest;

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");
        
        //Execute!!
        try {
        	function.execute(destination);


	        //결과 Status, Message
	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        System.out.println("===================KAC 조직정보 Interface ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("=============================================================");
	
	        //결과 Table
	        JCoTable table = function.getTableParameterList().getTable("T_ZSMM012");
	        
	        for (int i = 0; i < table.getNumRows(); i++) {
	            table.setRow(i);
	
	            System.out.println(table.getString("OBJID")); //부서코드
	            System.out.println(table.getString("ENDDA")); //
	            System.out.println(table.getString("BEGDA")); //
	            System.out.println(table.getString("STEXT")); //부서명
	            
	            //부서목록 테이블에 저장 
	            kacSapIntfDAO.insertErpDept(table, rtnType, rtnMsg);
	        }
	
	        //인터페이스 부서 정보를 TADEPT 테이블에 MERGE
        	kacSapIntfDAO.updateDept(compNo);
	        
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	        
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	
	    }
	}

	//재활용자재 Stock
	public void recPartStockIntf(String compNo) throws JCoException 
	{
		String destName = "SAP_RECPT";
        String functionName = "ZF_CMMS_IF_16";
        SapConnector dest;

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");
        
        //Execute!!
        try {
	        	function.execute(destination);
	
	
		        //결과 Status, Message
		        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
		        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
		        
		        System.out.println("===================KAC 재활용자재 Interface ================");
		        System.out.println("RESULT TYPE: "+rtnType);
		        System.out.println("RESULT MSG : "+rtnMsg);
		        System.out.println("=============================================================");
	
		        if("S".equals(rtnType))
		        {	      
		        	//Interface 재활용정보 삭제 
		        	kacSapIntfDAO.deleteRecPt();
		        	//결과 Table
		        	JCoTable table = function.getTableParameterList().getTable("T_ZSMM016");
		        	
		        	for (int i = 0; i < table.getNumRows(); i++) {
		        		table.setRow(i);
		        		
		        		System.out.println(table.getString("WERKS")); //플랜트
		        		System.out.println(table.getString("LGORT")); //저장위치
		        		System.out.println(table.getString("MATNR")); //자재번호
		        		System.out.println(table.getString("MAKTX")); //자재내역
		        		System.out.println(table.getString("Z_SPDAT")); //등재일
		        		System.out.println(table.getString("Z_SEQNO")); //순번
		        		System.out.println(table.getString("SAKTO")); //G/L계정번호
		        		System.out.println(table.getString("Z_FRDAT")); //취득일
		        		System.out.println(table.getString("Z_USDAT")); //재활용일자
		        		System.out.println(table.getString("Z_LGORT")); //저장위치
		        		System.out.println(table.getString("Z_WERKS")); //플랜트
		        		System.out.println(table.getString("Z_STAT")); //상태 ('' 재활용가능)
		        		System.out.println(table.getString("VERPR")); //단가
		        		System.out.println(table.getString("PEINH")); //가격단위
		        		System.out.println(table.getString("Z_REMK")); //비고
		        		
		        		//재활용자재목록 테이블에 저장 
		        		kacSapIntfDAO.insertRecPt(table, rtnType, rtnMsg, compNo);
		        		
		        		//자재마스터 업데이트 is_serial_part 'Y'
//		        		kacSapIntfDAO.updatePtMstr(table.getString("MATNR"), compNo);
		    
		        }
	        }
	
		    //TARECPTSTOCK Table에 재활용품 Merge
		    kacSapIntfDAO.updateRecPt(compNo);
		    
		    //등록(TAEQUIPMENT)되지 않은 재활용 Serial Part 조회(Serail은 없음)
		    List<Map<String,String>> resultMap = kacSapIntfDAO.findRecPt(compNo);
		    String partId;
		    String wcodeId;
		    String serialNo;
		    String recptstockId;
		    int cnt= 0;
		    
		    for(Map<String,String> rslt : resultMap)
		    {
		    	partId = rslt.get("partId");
		    	wcodeId = rslt.get("wcodeId");
        		//존재하지 않으면 현지 시간으로 serial_no 생성해서 입력.
		    	serialNo = System.currentTimeMillis()+""+cnt; 
		    	recptstockId = rslt.get("recptstockId");

        		String equipId = maPtRecDetailDAO.getNextSequence("SQAEQUIP_ID");
        		maPtRecDetailDAO.insertEquipment(serialNo, compNo, equipId,partId, "");
        		maPtRecDetailDAO.insertEqDevice(compNo, equipId, partId, wcodeId);
        			
        		maPtRecDetailDAO.updateEqRecPt(recptstockId, equipId, serialNo);
        		cnt++;
		    }
		        
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	        
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	
	    }
	}

	@Override
	public void getEduCrs(String compNo) {
		kacSapIntfDAO.getEduCrs(compNo);
	}

	@Override
	public void getEduOpenCrs(String compNo) {
		// TODO Auto-generated method stub
		kacSapIntfDAO.getEduOpenCrs(compNo);
	}

	@Override
	public void getEduUserHist(String compNo) {
		// TODO Auto-generated method stub
		kacSapIntfDAO.getEduUserHist(compNo);
	}

	@Override
	public String[] getWcode(String wcodeId) {
		// TODO Auto-generated method stub
		return kacSapIntfDAO.getWcode(wcodeId);
	}

	/**
	 * Serial Parts Stock
	 */
	public void getSerialParts(String compNo) throws JCoException 
	{
		String destName = "SAP_SERPT";
        String functionName = "ZF_CMMS_IF_18";
        SapConnector dest;

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        //Execute!!
        try {
        	function.execute(destination);

        	String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        //결과 Status, Message
	        System.out.println("===================KAC Serial Parts Info Interface ================");
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+function.getExportParameterList().getValue("E_RTNMSG").toString());
	        System.out.println("=============================================================");
	
	        if("S".equals(rtnType))
	        {	        	
	        	kacSapIntfDAO.deleteSerialParts();
	        	//결과 Table
	        	JCoTable table = function.getTableParameterList().getTable("T_ZSMM018");
	        	
	        	for (int i = 0; i < table.getNumRows(); i++) {
	        		table.setRow(i);
	        		
	        		//Serial Parts Information
	        		kacSapIntfDAO.insertSerialParts(table);
	        		
	        		//자재마스터 업데이트 is_serial_part 'Y'
	        		kacSapIntfDAO.updatePtMstr(table.getString("MATNR"), compNo);
	        	}
	        	
	        	
	        	//인터페이스  실자재쪽에 MERGE
	        	kacSapIntfDAO.updateSerialParts(compNo);
	        	
	        	//Sap에서 출고된? 자재를 처리 
	        	kacSapIntfDAO.updateIssedSerialParts(compNo);
	        	
	        	
	        	//taequipment에 등록안된 Serial 자재는 등록한다.
	        	List<Map<String,String>> resultMap = kacSapIntfDAO.findSerialParts(compNo);
			    String partId;
			    String wcodeId;
			    String serialNo;
			    
			    for(Map<String,String> rslt : resultMap)
			    {
			    	partId = rslt.get("partId");
			    	wcodeId = rslt.get("wcodeId");
			    	serialNo = rslt.get("sernr");

	        		String equipId = maPtRecDetailDAO.getNextSequence("SQAEQUIP_ID");
	        		maPtRecDetailDAO.insertEquipment(serialNo, compNo, equipId,partId, "");
	        		maPtRecDetailDAO.insertEqDevice(compNo, equipId, partId, wcodeId);
			    }
	        }
	
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	        
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	    	
	        return;
	    }
	}

	@Override
	public Map<String, String> serialPartIssueIntf(String I_MATNR, String I_WERKS, String I_LGORT, String I_CHARG, String I_MENGE, String I_BWART, String i_sernr, String i_serge, User user, String title) throws JCoException {
		
		String destName = "SAP_SERPT_ISSUE";
        String functionName = "ZF_CMMS_IF_19";

        Map<String,String> rtnMap = new HashMap<String,String>();

        //Connect!
        Map rstMap = SapConnector.connect(destName, functionName);
        
        JCoFunction function = (JCoFunction)rstMap.get("function");
        JCoDestination destination = (JCoDestination)rstMap.get("destnation");
        MyDestinationDataProvider myProvider = (MyDestinationDataProvider)rstMap.get("provider");

        String I_GRUND = "0"; //이동사유
        String I_BUDAT = DateUtil.getDateTime("yyyyMMdd");

        
        //자재출고  Log Table에 저장 (TXSERPTISSLOG)
        String serptisslogId = kacSapIntfDAO.getNextSequence("SQASERPTISSLOG_ID");
//        kacSapIntfDAO.insertSerPtIssLog(I_MATNR,I_WERKS,I_LGORT,I_CHARG,user.getEmpName(),I_BUDAT,I_MENGE,I_BWART, title, I_GRUND, i_sernr, i_serge, serptisslogId);

        i_sernr = i_sernr.substring(6);
        i_serge = i_serge.substring(6);
        
        //Import Parameters...
        function.getImportParameterList().setValue("I_MATNR", I_MATNR); //자재번호 
        function.getImportParameterList().setValue("I_WERKS", I_WERKS); //플랜트
        function.getImportParameterList().setValue("I_LGORT", I_LGORT); //저장위치
        function.getImportParameterList().setValue("I_CHARG", I_CHARG); //배치번호
        function.getImportParameterList().setValue("I_WEMPF", user.getEmpName()); //자재수령인/납품처 (Emp No?)
        function.getImportParameterList().setValue("I_BUDAT", I_BUDAT); //전기일 (2016.01.02)
        function.getImportParameterList().setValue("I_MENGE", I_MENGE); //수량
        function.getImportParameterList().setValue("I_BWART", I_BWART); //이동유형(재고관리)
        function.getImportParameterList().setValue("I_BKTXT", title); //전표 헤더 텍스트
        function.getImportParameterList().setValue("I_GRUND", I_GRUND); //이동사유  (?, 0, 11)
        function.getImportParameterList().setValue("I_SERNR", i_sernr); //일련번호
        function.getImportParameterList().setValue("I_SERGE", i_serge); //제조사일련번호
        
        //Execute!!
        try {
        	function.execute(destination);


	        String rtnType = function.getExportParameterList().getValue("E_RTNTYP").toString();
	        String rtnMsg  = function.getExportParameterList().getValue("E_RTNMSG").toString();
	        
	        //결과 Status, Message
	        System.out.println("===================KAC 자재출고 (예비품) Interface ================");
	        System.out.println("I_MATNR : "+ I_MATNR); //자재번호 
	        System.out.println("I_WERKS : "+ I_WERKS); //플랜트
	        System.out.println("I_LGORT : "+ I_LGORT); //저장위치
	        System.out.println("I_CHARG : "+ I_CHARG); //배치번호
	        System.out.println("I_WEMPF : "+ user.getEmpName()); //자재수령인/납품처 (Emp No?)
	        System.out.println("I_BUDAT : "+ I_BUDAT); //전기일 (2016.01.02)
	        System.out.println("I_MENGE : "+ I_MENGE); //수량
	        System.out.println("I_BWART : "+ I_BWART); //이동유형(재고관리)
	        System.out.println("I_BKTXT : "+ title); //전표 헤더 텍스트
	        System.out.println("I_GRUND : "+ I_GRUND); //이동사유  (?, 0, 11)
	        System.out.println("I_SERNR : "+ i_sernr); //일련번호
	        System.out.println("I_SERGE : "+ i_serge); //제조사일련번호
	        System.out.println("RESULT TYPE: "+rtnType);
	        System.out.println("RESULT MSG : "+rtnMsg);
	        System.out.println("=============================================================");
	
	        // 결과값
	        String erpissNo = function.getExportParameterList().getValue("E_MBLNR").toString(); //자재문서번호
	        String erpYyyy  = function.getExportParameterList().getValue("E_MJAHR").toString(); //자재전표년도 
	        
	        //Clear the properties and …
	        //myProvider.changeProperties(destName, null);
	        com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	        
//	        kacSapIntfDAO.updateSerPtIssLog(serptisslogId, rtnType, rtnMsg, erpissNo, erpYyyy);

	        rtnMap.put("rtnType", rtnType);
	        rtnMap.put("rtnMsg", rtnMsg);
	        rtnMap.put("erpissNo", erpissNo);
	        rtnMap.put("erpYyyy", erpYyyy);
	        rtnMap.put("budat", I_BUDAT);
        
		} catch (AbapException e) {
	    	System.out.println("================Execute Error=================");
	    	System.out.println(e.toString());
	    	System.out.println("==============================================");
	    	
	    	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
	
	    }
	
		return rtnMap;
	}								

}

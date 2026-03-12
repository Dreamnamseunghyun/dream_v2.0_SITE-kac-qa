package dream.scheduler.autoschedule.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.sap.conn.jco.JCoException;

import common.util.DateUtil;
import intf.enhance.dymos.erp.maerpeai.service.MaErpIfService;
import intf.kac.sap.service.KacSapIntfService;
import dream.scheduler.autoschedule.dao.MaBatchDAO;
import dream.scheduler.autoschedule.service.MaBatchService;

/**
 * Batch 서비스 구현
 * @author  kim21017
 * @version $Id: MaBatchServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maBatchServiceTarget"
 * @spring.txbn id="maBatchService"
 * @spring.property name="maBatchDAO" ref="maBatchDAO"
 * @spring.property name="maErpIfService" ref="maErpIfService"
 * @spring.property name="kacSapIntfService" ref="kacSapIntfService"
 */
public class MaBatchServiceImpl implements MaBatchService{
	
	String[] compNo;
	String userNo = "";
	String email  = "";

	private MaErpIfService maErpIfService = null;
	
	private KacSapIntfService kacSapIntfService	= null;
	
	private MaBatchDAO maBatchDAO = null;
	

	public KacSapIntfService getKacSapIntfService() {
		return kacSapIntfService;
	}

	public void setKacSapIntfService(KacSapIntfService kacSapIntfService) {
		this.kacSapIntfService = kacSapIntfService;
	}

	public MaErpIfService getMaErpIfService()
    {
        return maErpIfService;
    }

    public void setMaErpIfService(MaErpIfService maErpIfService)
    {
        this.maErpIfService = maErpIfService;
    }

    public MaBatchDAO getMaBatchDAO() {
		return maBatchDAO;
	}

	public void setMaBatchDAO(MaBatchDAO maBatchDAO) {
		this.maBatchDAO = maBatchDAO;
	}

	public void SP_PM_MAKE_SCHEDULE_BYALL() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		
		System.out.println("===================KAC PMI Schedule Byall ================");
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_PM_MAKE_SCHEDULE_BYALL(compNo[i], userNo);
		}
		System.out.println("===================KAC PMI Schedule Byall END=============");
	}
	public void SP_PM_MAKE_WO_BYALL() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		
		System.out.println("===================KAC PM Make WO Byall ==================");
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_PM_MAKE_WO_BYALL(compNo[i], userNo);
		}
		System.out.println("===================KAC PM Make WO Byall END===============");
	}
	public void SP_MAKE_USE_MONITORING() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_MAKE_USE_MONITORING(compNo[i], userNo);
		}
	}
	public void SP_MAKE_TAINVESTAMT() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_MAKE_TAINVESTAMT(compNo[i], userNo);
		}
	}
	public void SP_MAKE_TALNWRKTIME() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_MAKE_TALNWRKTIME(compNo[i], userNo);
		}
	}
	public void SP_SETDEFAULT_DUMYDAYS() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_SETDEFAULT_DUMYDAYS(compNo[i], userNo);
		}
	}
	public void SP_KPI_MAKE_TAKPIDLOCDN() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_KPI_MAKE_TAKPIDLOCDN(compNo[i], userNo);
		}
	}
	public void SP_KPI_MAKE_TAKPIMLOCDN() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_KPI_MAKE_TAKPIMLOCDN(compNo[i], userNo);
		}
	}
	public void SP_KPI_MAKE_TAKPIDLOCCTGDN() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_KPI_MAKE_TAKPIDLOCCTGDN(compNo[i], userNo);
		}
	}
	public void SP_KPI_MAKE_TAKPIMLOCCTGDN() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_KPI_MAKE_TAKPIMLOCCTGDN(compNo[i], userNo);
		}
	}
	public void SP_KPI_MAKE_TAKPIMMPOINT() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_KPI_MAKE_TAKPIMMPOINT(compNo[i], userNo);
		}
	}
	public void SP_KPI_MAKE_TAKPIWMPOINT() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_KPI_MAKE_TAKPIWMPOINT(compNo[i], userNo);
		}
	}
	public void SP_KPI_MAKE_TAKPIMEDU() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_KPI_MAKE_TAKPIMEDU(compNo[i], userNo);
		}
	}
	public void SP_KPI_MAKE_TAPTMONTHLYSTOCK() throws Exception {
		compNo = maBatchDAO.getIfCompNo();
		userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
			maBatchDAO.SP_KPI_MAKE_TAPTMONTHLYSTOCK(compNo[i], userNo);
		}
	}
    public void SP_IF_UPD_TAPARTS() throws Exception
    {
        compNo = maBatchDAO.getIfCompNo();
        userNo = maBatchDAO.getIfUserNo();
		for (int i = 0; i < compNo.length; i++) {
	        maBatchDAO.SP_IF_UPD_TAPARTS(compNo[i], userNo);
		}
    }
    public void SP_IF_UPD_TAPTSTOCK() throws Exception
    {
        compNo = maBatchDAO.getIfCompNo();
        userNo = maBatchDAO.getIfUserNo();

		for (int i = 0; i < compNo.length; i++) {
			List erpCodeList = maBatchDAO.getErpCode(compNo[i]);

	        for(Object obj : erpCodeList)
	        {
	            Map map = (Map)obj;

	            String lgort = String.valueOf(map.get("outWcode"));
	            String werks = String.valueOf(map.get("outPlant"));
	            String bukrs = String.valueOf(map.get("bukrs"));
	            String wcodeId = String.valueOf(map.get("wcodeId"));
	            String gsber = String.valueOf(map.get("gsber"));
	            
	            //LEGACY 창고 A등급 재고 0으로 업데이트 
	            maErpIfService.updateStock(wcodeId);
	            
	            maErpIfService.partStockIfWhErp(bukrs, werks, lgort, "", gsber);
	        }

	        maBatchDAO.SP_IF_UPD_TAPTSTOCK(compNo[i], userNo);
		}
    }

    public void SP_IF_UPD_TAERPISSHIST() throws Exception
    {
        compNo = maBatchDAO.getIfCompNo();
        userNo = maBatchDAO.getIfUserNo();
        for (int i = 0; i < compNo.length; i++) {
        	List erpCodeList = maBatchDAO.getErpCode(compNo[i]);

            for(Object obj : erpCodeList)
            {
                Map map = (Map)obj;

                String lgort = String.valueOf(map.get("outWcode"));
                String werks = String.valueOf(map.get("outPlant"));
                String gsber = String.valueOf(map.get("gsber"));

                maErpIfService.partIssHistIfWhErp(werks, lgort, gsber);

            }

            maBatchDAO.SP_IF_UPD_TAERPISSHIST(compNo[i], userNo);

        }
        
    }

    public void SP_IF_UPD_TXERPPRPOLIST() throws Exception
    {
        compNo = maBatchDAO.getIfCompNo();
        userNo = maBatchDAO.getIfUserNo();
        for (int i = 0; i < compNo.length; i++) {
            maBatchDAO.SP_IF_UPD_TXERPPRPOLIST(compNo[i], userNo);
        }
    }

    public void SP_IF_UPD_TXLNWRKTIME() throws Exception
    {
        compNo = maBatchDAO.getIfCompNo();
        userNo = maBatchDAO.getIfUserNo();
        for (int i = 0; i < compNo.length; i++) {
        	maBatchDAO.SP_IF_UPD_TXLNWRKTIME(compNo[i], userNo);
        }
    }

    public void SP_IF_UPD_TXLNNTWRKTIME() throws Exception
    {
        compNo = maBatchDAO.getIfCompNo();
        userNo = maBatchDAO.getIfUserNo();
        for (int i = 0; i < compNo.length; i++) {
        	maBatchDAO.SP_IF_UPD_TXLNNTWRKTIME(compNo[i], userNo);
        }
    }
    

    public void SP_IF_UPD_TXPTERPRECLIST() throws Exception
    {
        compNo = maBatchDAO.getIfCompNo();
        userNo = maBatchDAO.getIfUserNo();

		for (int i = 0; i < compNo.length; i++) {
			List erpCodeList = maBatchDAO.getErpCode(compNo[i]);

	        for(Object obj : erpCodeList)
	        {
	            Map map = (Map)obj;

	            String lgort = String.valueOf(map.get("outWcode"));
	            String werks = String.valueOf(map.get("outPlant"));
	            String bukrs = String.valueOf(map.get("bukrs"));
	            String wcodeId = String.valueOf(map.get("wcodeId"));
	            String gsber = String.valueOf(map.get("gsber"));

	            maErpIfService.stockInfoIf(gsber, werks, lgort, DateUtil.getDate(-1), DateUtil.getDate(), compNo[i]);
	        }
		}
    }
    
    
   public void GLOBAL_KPI() throws Exception
   {
	   compNo = maBatchDAO.getIfCompNo();
	   for (int i = 0; i < compNo.length; i++) 
	   {
		   List<Map> resultList = maBatchDAO.findGlobalApi(compNo[i]);
		   
		   for(Map map : resultList)
		   {
			   maBatchDAO.insertGlobalApi(map);
		   }
		   
		   List<Map> resultPartList = maBatchDAO.findGlobalApiParts(compNo[i]);
		   
		   String[] queryArr = new String[resultPartList.size()];

		   String queryForBatch = maBatchDAO.insertGlobalPartApi();
		   List<Object[]> paramList = new ArrayList<Object[]>();
		   Object[] objects = null;
		   
		   for(Map map : resultPartList)
           {
		       objects = new Object[] {
	                convertString(map.get("COMPNO")),
	                convertString(map.get("WCODE")),
	                convertString(map.get("PARTNO")),
	                convertString(map.get("ASTOCKQTY")),
	                convertString(map.get("BSTOCKQTY")),
	                convertString(map.get("WNAME")),
	                convertString(map.get("DESCRIPTION")),
	                convertString(map.get("PTSIZE")),
	                convertString(map.get("COMPNAME"))
		        };
		       
		       paramList.add(objects);
           }
		   
		   maBatchDAO.executeBatch(queryForBatch, paramList);
		   
	   }
   }
   
   public String convertString(Object obj)
   {
       String result = String.valueOf(obj);
       if(result == "null") result = "";
       
       return result;
   }
   
   public void SP_WOMAKE_4WP_BYALL() throws Exception
   {
       compNo = maBatchDAO.getIfCompNo();
       userNo = maBatchDAO.getIfUserNo();
       for (int i = 0; i < compNo.length; i++) {
       	maBatchDAO.SP_WOMAKE_4WP_BYALL(compNo[i]);
       }
   }

@Override
public void SP_IF_PLANT_KAC() throws Exception 
{
	compNo = maBatchDAO.getIfCompNo();

	for (int i = 0; i < compNo.length; i++) 
	{
		kacSapIntfService.plantIntf(compNo[i]);
	}
}

@Override
public void SP_IF_WAREHOUSE_KAC() throws Exception 
{
	compNo = maBatchDAO.getIfCompNo();

	for (int i = 0; i < compNo.length; i++) 
	{
		kacSapIntfService.warehouseIntf(compNo[i]);
	}
}

public void SP_IF_PTSTOCK_KAC() throws Exception {
	
	compNo = maBatchDAO.getIfCompNo();

	for (int i = 0; i < compNo.length; i++) 
	{
		//인터페이스 후 기존 재고 삭제
		maBatchDAO.deleteStock(compNo[i]);
        //인터페이스 후 기존 안전재고 삭제
		maBatchDAO.deleteSafetyStock(compNo[i]);
        
		List erpCodeList = maBatchDAO.getWarehouse(compNo[i]);

        for(Object obj : erpCodeList)
        {
            Map map = (Map)obj;

            String werks = String.valueOf(map.get("plant")); //Plant
            
            kacSapIntfService.partSotckIntf("", werks, "", compNo[i]);
        }
	}
}

//자재마스터
public void SP_IF_PTMSTR_KAC() throws Exception 
{
	compNo = maBatchDAO.getIfCompNo();

	for (int i = 0; i < compNo.length; i++) 
	{
		kacSapIntfService.partMstrIntf(compNo[i]);
	}
}

//인사정보
public void SP_IF_EMP_KAC() throws Exception 
{
	compNo = maBatchDAO.getIfCompNo();

	for (int i = 0; i < compNo.length; i++) 
	{
		kacSapIntfService.empIntf(compNo[i]);
	}
}

//자격증
public void SP_IF_EMPCERT_KAC() throws Exception 
{
	compNo = maBatchDAO.getIfCompNo();

	for (int i = 0; i < compNo.length; i++) 
	{
		kacSapIntfService.empCertIntf(compNo[i]);
	}
}

//조직정보
public void SP_IF_DEPT_KAC() throws Exception 
{
	compNo = maBatchDAO.getIfCompNo();

	for (int i = 0; i < compNo.length; i++) 
	{
		kacSapIntfService.deptIntf(compNo[i]);
	}
}

//재활용자재목록
public void SP_IF_RECPTSTOCK_KAC() throws Exception {
	compNo = maBatchDAO.getIfCompNo();

	for (int i = 0; i < compNo.length; i++) 
	{
		kacSapIntfService.recPartStockIntf(compNo[i]);
	}
}

@Override
public void SP_IF_EDUCRS_KAC() throws Exception 
{
	compNo = maBatchDAO.getIfCompNo();

	for (int i = 0; i < compNo.length; i++) 
	{
		kacSapIntfService.getEduCrs(compNo[i]);
	}
}

@Override
public void SP_IF_EDUOPENCRS() throws Exception 
{
	compNo = maBatchDAO.getIfCompNo();

	for (int i = 0; i < compNo.length; i++) 
	{
		kacSapIntfService.getEduOpenCrs(compNo[i]);
	}
}

@Override
public void SP_IF_EDUUSERHIST() throws Exception 
{
	compNo = maBatchDAO.getIfCompNo();

	for (int i = 0; i < compNo.length; i++) 
	{
		kacSapIntfService.getEduUserHist(compNo[i]);
	}
}

public void SP_EDU_MAKE_WORK_EQCTG_TABLE() throws Exception
{
    compNo = maBatchDAO.getIfCompNo();
    
    for (int i = 0; i < compNo.length; i++) 
    {
        maBatchDAO.SP_EDU_MAKE_WORK_EQCTG_TABLE(compNo[i]);
    }
}

public void SP_EDU_MAKE_WORK_TABLE_YEAR() throws Exception
{
    compNo = maBatchDAO.getIfCompNo();
    
    for (int i = 0; i < compNo.length; i++) 
    {
        maBatchDAO.SP_EDU_MAKE_WORK_TABLE_YEAR(compNo[i]);
    }
}

public void SP_EDU_CHECK_CERT() throws Exception
{
    compNo = maBatchDAO.getIfCompNo();
    
    for (int i = 0; i < compNo.length; i++) 
    {
        maBatchDAO.SP_EDU_CHECK_CERT(compNo[i]);
    }
}

public void SP_IF_SERIAL_PARTS() throws Exception
{
    compNo = maBatchDAO.getIfCompNo();
    
    for (int i = 0; i < compNo.length; i++) 
    {
    	kacSapIntfService.getSerialParts(compNo[i]);
    }
}

}

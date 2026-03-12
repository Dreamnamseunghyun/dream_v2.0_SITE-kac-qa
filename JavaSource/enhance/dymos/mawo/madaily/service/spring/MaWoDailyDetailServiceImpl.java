package enhance.dymos.mawo.madaily.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.dymos.mawo.madaily.dao.MaWoDailyDetailDAO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyCommonDTO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyDetailDTO;
import enhance.dymos.mawo.madaily.service.MaWoDailyDetailService;
import intf.kac.app.dto.IntfAppDTO;
import intf.kac.app.service.IntfAppService;

/**
 *  - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maWoDailyDetailServiceTarget"
 * @spring.txbn id="maWoDailyDetailService"
 * @spring.property name="maWoDailyDetailDAO" ref="maWoDailyDetailDAO"
 * @spring.property name="intfAppService" ref="intfAppService"
 */
public class MaWoDailyDetailServiceImpl implements MaWoDailyDetailService
{
    private MaWoDailyDetailDAO maWoDailyDetailDAO = null;

    private IntfAppService intfAppService = null;

    private IntfAppDTO intfAppDTO = new IntfAppDTO();


    public IntfAppService getIntfAppService()
    {
        return intfAppService;
    }

    public void setIntfAppService(IntfAppService intfAppService)
    {
        this.intfAppService = intfAppService;
    }


    public IntfAppDTO getIntfAppDTO()
    {
        return intfAppDTO;
    }

    public void setIntfAppDTO(IntfAppDTO intfAppDTO)
    {
        this.intfAppDTO = intfAppDTO;
    }

    public MaWoDailyDetailDAO getMaWoDailyDetailDAO() 
    {
		return maWoDailyDetailDAO;
	}

	public void setMaWoDailyDetailDAO(MaWoDailyDetailDAO maWoDailyDetailDAO) 
	{
		this.maWoDailyDetailDAO = maWoDailyDetailDAO;
	}

	public MaWoDailyDetailDTO findDetail(MaWoDailyCommonDTO maWoDailyCommonDTO, User loginUser)throws Exception
    {
	    String wodaylistId = "";
	    MaWoDailyDetailDTO maWoDailyDetailDTO = null;
	    if("".equals(maWoDailyCommonDTO.getWodaylistId()))
	    {
	        String cnt = maWoDailyDetailDAO.checkList(maWoDailyCommonDTO);

	        if(cnt == "")
	        {
	            //Create and 조회
    	        wodaylistId = maWoDailyDetailDAO.getNextSequence("SQAWODAYLIST_ID");
    	        
    	        maWoDailyCommonDTO.setWodaylistId(wodaylistId);
    	        maWoDailyDetailDAO.insertDetail(maWoDailyCommonDTO, loginUser);
    	        maWoDailyDetailDAO.insertBmActivities(maWoDailyCommonDTO, loginUser);
	        }
	        else
	            maWoDailyCommonDTO.setWodaylistId(cnt); 
	        
	    }

	    maWoDailyDetailDTO = maWoDailyDetailDAO.findDetail(maWoDailyCommonDTO, loginUser);

        return maWoDailyDetailDTO;
    }
	
	public int updateDetail(MaWoDailyDetailDTO maWoDailyDetailDTO) throws Exception
    {   
	    //String xmlReturn = intfAppService.xmlMake(intfAppDTO);
	    
        
/*        try
        {
            //String resultData=intfApp.requestIntf(xmlReturn);
            
            
            //서버에서 받은 xml 데이터결과값
            //String returnData =intfApp.loadXml(resultData);
            
            
        }
        catch (IOException e)
        {
            System.out.println("실패");
            // TODO Auto-generated catch block
            e.printStackTrace();
        }*/
        
	    int resultCnt = 0;
	    resultCnt = maWoDailyDetailDAO.updateDetail(maWoDailyDetailDTO);
        return resultCnt;
    }


    public void appProcess(AppReqDetailDTO appReqDetailDTO)
    {
        //maWoDailyDetailDAO.setStatus(appReqDetailDTO);
    }
    
    public void withdrawProcess(AppReqDetailDTO appReqDetailDTO)
    {
        //maWoDailyDetailDAO.setStatus(appReqDetailDTO);
    }
    

    public List getReportView(MaWoDailyDetailDTO maWoDailyDetailDTO, User user) {
		Map<String, Object> reportMap = null;
		List<Map<String, Object>> reportList = new ArrayList<Map<String, Object>>();
		
		List detailList = maWoDailyDetailDAO.findReportWoDetail(maWoDailyDetailDTO);
     	reportMap = (Map)detailList.get(0);
     	if ("140".equals(user.getCompNo())&&"SLP".equals(user.getPlant())) {
     		reportMap.put("WO_LIST1", maWoDailyDetailDAO.findReportSLPWorkList1(maWoDailyDetailDTO, user));
     		reportMap.put("WO_LIST2", maWoDailyDetailDAO.findReportSLPWorkList2(maWoDailyDetailDTO, user));
		}else{
			reportMap.put("WO_LIST", maWoDailyDetailDAO.findReportWorkList(maWoDailyDetailDTO));
		}
        
     	reportList.add((Map)reportMap);

	     return reportList;
	}
}

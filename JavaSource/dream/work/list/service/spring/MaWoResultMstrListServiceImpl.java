package dream.work.list.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.list.dao.MaWoResultMstrListDAO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.service.MaWoResultMstrListService;

/**
 * 작업결과 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaWoResultMstrListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoResultMstrListServiceTarget"
 * @spring.txbn id="maWoResultMstrListService"
 * @spring.property name="maWoResultMstrListDAO" ref="maWoResultMstrListDAO"
 */
public class MaWoResultMstrListServiceImpl implements MaWoResultMstrListService
{
    private MaWoResultMstrListDAO maWoResultMstrListDAO = null;

    public MaWoResultMstrListDAO getMaWoResultMstrListDAO() {
		return maWoResultMstrListDAO;
	}

	public void setMaWoResultMstrListDAO(MaWoResultMstrListDAO maWoResultMstrListDAO) {
		this.maWoResultMstrListDAO = maWoResultMstrListDAO;
	}

	public List findWoResultMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {      
        return maWoResultMstrListDAO.findWoResultMstrList(maWoResultMstrCommonDTO,user);
    }
	public List findWoResultPmiMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {      
        return maWoResultMstrListDAO.findWoResultPmiMstrList(maWoResultMstrCommonDTO,user);
    }
	public List findWoResultTrMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {      
        return maWoResultMstrListDAO.findWoResultTrMstrList(maWoResultMstrCommonDTO,user);
    }
	
	public List findWoBmResultMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {      
        return maWoResultMstrListDAO.findWoBmResultMstrList(maWoResultMstrCommonDTO,user);
    }
	public List findWoPmwResultMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {      
        return maWoResultMstrListDAO.findWoPmwResultMstrList(maWoResultMstrCommonDTO,user);
    }
	public List findWoPmcResultMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {      
        return maWoResultMstrListDAO.findWoPmcResultMstrList(maWoResultMstrCommonDTO,user);
    }
	public List findWoCmResultMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {      
        return maWoResultMstrListDAO.findWoCmResultMstrList(maWoResultMstrCommonDTO,user);
    }
	
	public int deleteWoResultMstr(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
            	
                result = result + maWoResultMstrListDAO.deleteWoResultMstr(id,compNo);
                result = result + maWoResultMstrListDAO.deleteWoFail(id,compNo);
                result = result + maWoResultMstrListDAO.deleteWoCraft(id,compNo);
                result = result + maWoResultMstrListDAO.deleteWoParts(id,compNo);
                result = result + maWoResultMstrListDAO.deleteWoPoint(id,compNo);
                result = result + maWoResultMstrListDAO.deleteWoEquip(id,compNo);
                
                //점검 더미 데이터 수정
                result = result + maWoResultMstrListDAO.create4wp(id,compNo);
                
                maWoResultMstrListDAO.updateEmgPart(id,compNo);
            }
        return result;
    }
	
	public List getReportView(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) {
		Map<String, Object> reportMap = null;
        List<Map<String, Object>> reportList = new ArrayList<Map<String, Object>>();
        
        String[] wkorId = maWoResultMstrCommonDTO.getSelectedWkorId().split(",");
        //맨앞은 빈칸이라 1부터
        for (int i = 1; i < wkorId.length; i++) {
        	List detailList = maWoResultMstrListDAO.findReportWoList(wkorId[i], maWoResultMstrCommonDTO);
        	
//        	List detalLabel = maWoResultMstrListDAO.findReportWoListLabel(wkorId[i], maWoResultMstrCommonDTO);
        	reportMap = (Map)detailList.get(0);
//        	reportMap.putAll((Map)detalLabel.get(0));
        	
        	reportMap.put("CRAFT_LIST", maWoResultMstrListDAO.findReportWoCraftList(wkorId[i], maWoResultMstrCommonDTO));
         	reportMap.put("PART_LIST", maWoResultMstrListDAO.findReportWoPartList(wkorId[i], maWoResultMstrCommonDTO));
         	reportMap.put("POINT_LIST", maWoResultMstrListDAO.findReportWoPointList(wkorId[i], maWoResultMstrCommonDTO));
         	reportMap.put("EQ_LIST", maWoResultMstrListDAO.findReportWoEqList(wkorId[i], maWoResultMstrCommonDTO));
         	//DYMOS에서는 작업필수 점검항목을 표시하지않음
//         	reportMap.put("STPOINT_LIST", maWoResultMstrListDAO.findReportWoStPointList(wkorId[i], maWoResultMstrCommonDTO));
        	reportList.add((Map)reportMap);
		}
        
		return reportList;
	}

    @Override
    public String findTotalCount( MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {
        return maWoResultMstrListDAO.findTotalCount(maWoResultMstrCommonDTO,user);
    }
}


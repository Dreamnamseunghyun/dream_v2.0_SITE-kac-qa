package enhance.kac.rpt.rins.edit.kacrptrinsedit.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dao.KacRptRinsEditListDAO;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.service.KacRptRinsEditListService;

/**
 * 
 * @spring.bean id="kacRptRinsEditListServiceTarget"
 * @spring.txbn id="kacRptRinsEditListService"
 * @spring.property name="kacRptRinsEditListDAO" ref="kacRptRinsEditListDAO"
 */
public class KacRptRinsEditListServiceImpl implements KacRptRinsEditListService
{
    private KacRptRinsEditListDAO kacRptRinsEditListDAO = null;
    
	public KacRptRinsEditListDAO getKacRptRinsEditListDAO() {
		return kacRptRinsEditListDAO;
	}
	public void setKacRptRinsEditListDAO(KacRptRinsEditListDAO kacRptRinsEditListDAO) {
		this.kacRptRinsEditListDAO = kacRptRinsEditListDAO;
	}

	public List findList(RptRinsEditDTO rptRinsEditDTO, User user)
    {      
        return kacRptRinsEditListDAO.findList(rptRinsEditDTO,user);
    }
	
	public String findTotalCount(RptRinsEditDTO rptRinsEditDTO, User user)
    {
        return kacRptRinsEditListDAO.findTotalCount(rptRinsEditDTO, user);
    }
	
	public int deleteList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null)){
        	for(String id : deleteRows)
            {
        		result += kacRptRinsEditListDAO.deleteList(id,compNo);
            }
        }
            
        return result;
    }
	
    @Override
    public RptRinsEditDTO findDetail(RptRinsEditDTO rptRinsEditDTO, User user)
    {
        return kacRptRinsEditListDAO.findDetail(rptRinsEditDTO, user);
    }

    @Override
    public int updateDetail(RptRinsEditDTO rptRinsEditDTO, User user)
    {     
        return kacRptRinsEditListDAO.updateDetail(rptRinsEditDTO, user);
    }
	@Override
	public String checkPoint(RptRinsEditDTO rptRinsEditDTO, User user) throws Exception {
		return kacRptRinsEditListDAO.checkPoint(rptRinsEditDTO, user);
	}
	@Override
	public int confirmDetail(RptRinsEditDTO findDetailDTO, User user) 
	{
		return kacRptRinsEditListDAO.confirmDetail(findDetailDTO, user);
	}

}


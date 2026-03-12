package enhance.kac.work.rpt.rinseditrptsub.service.spring;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import enhance.kac.work.rpt.rinseditrptsub.dao.KacRptRinsEditRptSubDAO;
import enhance.kac.work.rpt.rinseditrptsub.dto.KacRptRinsEditRptSubDTO;
import enhance.kac.work.rpt.rinseditrptsub.service.KacRptRinsEditRptSubService;


/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacRptRinsEditRptSubServiceTarget"
 * @spring.txbn id="kacRptRinsEditRptSubService"
 * @spring.property name="kacRptRinsEditRptSubDAO" ref="kacRptRinsEditRptSubDAO"
 */
public class KacRptRinsEditRptSubServiceImpl implements KacRptRinsEditRptSubService
{
    private KacRptRinsEditRptSubDAO kacRptRinsEditRptSubDAO = null;

    public KacRptRinsEditRptSubDAO getKacRptRinsEditRptSubDAO() {
		return kacRptRinsEditRptSubDAO;
	}

	public void setKacRptRinsEditRptSubDAO(KacRptRinsEditRptSubDAO kacRptRinsEditRptSubDAO)
	{
		this.kacRptRinsEditRptSubDAO = kacRptRinsEditRptSubDAO;
	}
	
	@Override
	public List findList(KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user)
    {      
        return kacRptRinsEditRptSubDAO.find(kacRptRinsEditRptSubDTO, user);
    }
	
	@Override
	public String findTotalCount(KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user) throws Exception 
	{
		return kacRptRinsEditRptSubDAO.findTotalCount(kacRptRinsEditRptSubDTO, user);
	}
	
	@Override
    public int deleteList( String[] deleteRows, KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user) throws Exception
    {
        int result = 0;
        String zinsupdrptpmId = kacRptRinsEditRptSubDTO.getZinsupdrptpmId();
        if(!CommonUtil.isNullCheck(deleteRows))
        {
        	for(String id : deleteRows)
        	{
        		result = result + kacRptRinsEditRptSubDAO.delete(id, user);
        	}
        }
        return result;
    }
	
	@Override
	public String validCheck(KacRptRinsEditRptSubDTO kacRptRinsEditRptSubDTO, User user) throws Exception
	{
		KacRptRinsEditRptSubDTO paramDTO = new KacRptRinsEditRptSubDTO();
		
		List<Map> list = this.findList(paramDTO, user); 
		
		return String.valueOf(list.size());
	}
}
package enhance.kac.work.rpt.rinseditrptsubcheck.service.spring;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import enhance.kac.work.rpt.rinseditrptsubcheck.dao.KacRptRinsEditRptSubCheckDAO;
import enhance.kac.work.rpt.rinseditrptsubcheck.dto.KacRptRinsEditRptSubCheckDTO;
import enhance.kac.work.rpt.rinseditrptsubcheck.service.KacRptRinsEditRptSubCheckService;


/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacRptRinsEditRptSubCheckServiceTarget"
 * @spring.txbn id="kacRptRinsEditRptSubCheckService"
 * @spring.property name="kacRptRinsEditRptSubCheckDAO" ref="kacRptRinsEditRptSubCheckDAO"
 */
public class KacRptRinsEditRptSubCheckServiceImpl implements KacRptRinsEditRptSubCheckService
{
    private KacRptRinsEditRptSubCheckDAO kacRptRinsEditRptSubCheckDAO = null;

    public KacRptRinsEditRptSubCheckDAO getKacRptRinsEditRptSubCheckDAO() {
		return kacRptRinsEditRptSubCheckDAO;
	}

	public void setKacRptRinsEditRptSubCheckDAO(KacRptRinsEditRptSubCheckDAO kacRptRinsEditRptSubCheckDAO)
	{
		this.kacRptRinsEditRptSubCheckDAO = kacRptRinsEditRptSubCheckDAO;
	}
	
	@Override
	public List findList(KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO, User user)
    {      
        return kacRptRinsEditRptSubCheckDAO.find(kacRptRinsEditRptSubCheckDTO, user);
    }
	
	@Override
	public String findTotalCount(KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO, User user) throws Exception 
	{
		return kacRptRinsEditRptSubCheckDAO.findTotalCount(kacRptRinsEditRptSubCheckDTO, user);
	}
	
	@Override
	public String validCheck(KacRptRinsEditRptSubCheckDTO kacRptRinsEditRptSubCheckDTO, User user) throws Exception
	{
		KacRptRinsEditRptSubCheckDTO paramDTO = new KacRptRinsEditRptSubCheckDTO();
		
		List<Map> list = this.findList(paramDTO, user); 
		
		return String.valueOf(list.size());
	}
}
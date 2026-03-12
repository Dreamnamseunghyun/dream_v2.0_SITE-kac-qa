package enhance.kac.work.report.hq.service.spring;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import enhance.kac.work.report.hq.dao.KacWorkReportHqDAO;
import enhance.kac.work.report.hq.dto.KacWorkReportHqDTO;
import enhance.kac.work.report.hq.service.KacWorkReportHqService;


/**
 * 근무보고(본사)
 * @author  js.lee
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacWorkReportHqServiceTarget"
 * @spring.txbn id="kacWorkReportHqService"
 * @spring.property name="kacWorkReportHqDAO" ref="kacWorkReportHqDAO"
 */
public class KacWorkReportHqServiceImpl implements KacWorkReportHqService
{
    private KacWorkReportHqDAO kacWorkReportHqDAO = null;

    public KacWorkReportHqDAO getKacWorkReportHqDAO() {
		return kacWorkReportHqDAO;
	}

	public void setKacWorkReportHqDAO(KacWorkReportHqDAO kacWorkReportHqDAO)
	{
		this.kacWorkReportHqDAO = kacWorkReportHqDAO;
	}
	
	@Override
	public List findList(KacWorkReportHqDTO kacWorkReportHqDTO, User user)
    {      
        return kacWorkReportHqDAO.find(kacWorkReportHqDTO, user);
    }
	
	@Override
	public String findTotalCount(KacWorkReportHqDTO kacWorkReportHqDTO, User user) throws Exception 
	{
		return kacWorkReportHqDAO.findTotalCount(kacWorkReportHqDTO, user);
	}
	
	@Override
    public int deleteList( String[] deleteRows, User user) throws Exception
    {
        int result = 0;

        if(!CommonUtil.isNullCheck(deleteRows))
        {
        	for(String id : deleteRows)
        	{
        		result = result + kacWorkReportHqDAO.delete(id, user);
        	}
        }
        return result;
    }
	
	@Override
    public int insert(KacWorkReportHqDTO kacWorkReportHqDTO, User user) throws Exception
    {
        return kacWorkReportHqDAO.insert(kacWorkReportHqDTO, user);
    }
	
	@Override
    public int update(KacWorkReportHqDTO kacWorkReportHqDTO, User user) throws Exception
    {
         return kacWorkReportHqDAO.update(kacWorkReportHqDTO, user);
    }

	@Override
	public String validCheck(KacWorkReportHqDTO kacWorkReportHqDTO, User user) throws Exception
	{
		KacWorkReportHqDTO paramDTO = new KacWorkReportHqDTO();
		paramDTO.setWorkDate(kacWorkReportHqDTO.getWorkDate());
		paramDTO.setWorkType(kacWorkReportHqDTO.getWorkType());
		paramDTO.setNotRptHqId(kacWorkReportHqDTO.getWrkRptHqId());
		
		List<Map> list = this.findList(paramDTO, user); 
		
		return String.valueOf(list.size());
	}
}
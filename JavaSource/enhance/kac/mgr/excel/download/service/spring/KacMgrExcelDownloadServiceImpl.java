package enhance.kac.mgr.excel.download.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.mgr.excel.download.dao.KacMgrExcelDownloadDAO;
import enhance.kac.mgr.excel.download.dto.KacMgrExcelDownloadDTO;
import enhance.kac.mgr.excel.download.service.KacMgrExcelDownloadService;


/**
 * 관리과학화자료다운로드  serviceimpl
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacMgrExcelDownloadServiceTarget"
 * @spring.txbn id="kacMgrExcelDownloadService"
 * @spring.property name="kacMgrExcelDownloadDAO" ref="kacMgrExcelDownloadDAO"
 */
public class KacMgrExcelDownloadServiceImpl implements KacMgrExcelDownloadService
{
    private KacMgrExcelDownloadDAO kacMgrExcelDownloadDAO = null;

    public KacMgrExcelDownloadDAO getKacMgrExcelDownloadDAO() {
		return kacMgrExcelDownloadDAO;
	}

	public void setKacMgrExcelDownloadDAO(KacMgrExcelDownloadDAO kacMgrExcelDownloadDAO) {
		this.kacMgrExcelDownloadDAO = kacMgrExcelDownloadDAO;
	}
	
	public List findPmimList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {      
        return kacMgrExcelDownloadDAO.findPmimList(kacMgrExcelDownloadDTO, user);
    }

	public String findPmimTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception 
	{
		return kacMgrExcelDownloadDAO.findPmimTotalCount(kacMgrExcelDownloadDTO, user);
	}
	
	public List findBdeqList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
	{      
	    return kacMgrExcelDownloadDAO.findBdeqList(kacMgrExcelDownloadDTO, user);
	}
	
	public String findBdeqTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception 
	{
	    return kacMgrExcelDownloadDAO.findBdeqTotalCount(kacMgrExcelDownloadDTO, user);
	}

    public List findPmilList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {
        return kacMgrExcelDownloadDAO.findPmilList(kacMgrExcelDownloadDTO, user);
    }

    public String findPmilTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception
    {
        return kacMgrExcelDownloadDAO.findPmilTotalCount(kacMgrExcelDownloadDTO, user);
    }
    
    public List findPmioList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {
        return kacMgrExcelDownloadDAO.findPmioList(kacMgrExcelDownloadDTO, user);
    }
    
    public String findPmioTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception
    {
        return kacMgrExcelDownloadDAO.findPmioTotalCount(kacMgrExcelDownloadDTO, user);
    }

    public List findPmirList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user)
    {
        return kacMgrExcelDownloadDAO.findPmirList(kacMgrExcelDownloadDTO, user);
    }

    public String findPmirTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception
    {
        return kacMgrExcelDownloadDAO.findPmirTotalCount(kacMgrExcelDownloadDTO, user);
    }
}
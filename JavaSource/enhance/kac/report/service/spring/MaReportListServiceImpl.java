package enhance.kac.report.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.report.dao.MaReportListDAO;
import enhance.kac.report.dto.MaReportListDTO;
import enhance.kac.report.service.MaReportListService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="maReportListServiceTarget"
 * @spring.txbn id="maReportListService"
 * @spring.property name="maReportListDAO" ref="maReportListDAO"
 */
public class MaReportListServiceImpl implements MaReportListService
{
    private MaReportListDAO maReportListDAO=null;
    
    public MaReportListDAO getMaReportListDAO()
    {
        return maReportListDAO;
    }

    public void setMaReportListDAO(MaReportListDAO maReportListDAO)
    {
        this.maReportListDAO = maReportListDAO;
    }

    public List findList(MaReportListDTO maReportListDTO, User user) throws RemoteException, ServiceException
    {
        return maReportListDAO.findList(maReportListDTO, user);
    }

    public String findTotalCount(MaReportListDTO maReportListDTO, User user)
    {
        return maReportListDAO.findTotalCount(maReportListDTO, user);
    }
}

package enhance.kac.report.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.report.dto.MaReportListDTO;

public interface MaReportListService
{     
    public List findList(MaReportListDTO maReportListDTO,User user) throws RemoteException, ServiceException;
    public String findTotalCount(MaReportListDTO maReportListDTO,User user);
}

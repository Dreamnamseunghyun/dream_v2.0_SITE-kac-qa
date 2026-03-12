package enhance.kac.edu.mng.tch.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.tch.dto.EduMngTchCertCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;

/**
 * 교관관리  - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduMngTchCertListService
{     
    public List findList(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchCertCommonDTO eduMngTchCertCommonDTO,User user) throws RemoteException, ServiceException;
    public String findTotalCount(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchCertCommonDTO eduMngTchCertCommonDTO,User user);
}

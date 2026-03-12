package enhance.kac.edu.cert.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.cert.dto.EduCertCommonDTO;

/**
 * 자격증마스터 목록 Service
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduCertListService
{     
    public List findList(EduCertCommonDTO eduCertCommonDTO,User user) throws RemoteException, ServiceException;
    public String findTotalCount(EduCertCommonDTO eduCertCommonDTO,User user);

    public int deleteKey(String[] deleteRows,String compNo);
}

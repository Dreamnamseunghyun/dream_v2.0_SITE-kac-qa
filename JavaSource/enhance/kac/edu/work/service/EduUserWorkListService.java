package enhance.kac.edu.work.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;

/**
 * 개인별근무표 목록 Service
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduUserWorkListService
{     
    public List findList(EduUserWorkCommonDTO eduUserWorkCommonDTO,User user) throws RemoteException, ServiceException;
    public String findTotalCount(EduUserWorkCommonDTO eduUserWorkCommonDTO,User user);

    public int deleteKey(String[] deleteRows,String compNo);
}

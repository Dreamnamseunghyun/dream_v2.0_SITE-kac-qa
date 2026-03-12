package enhance.kac.edu.user.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;

/**
 * 개인별훈련교과목 목록 Service
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduUserPlanContListService
{     
    public List findList(EduUserPlanCommonDTO eduUserPlanCommonDTO,User user) throws RemoteException, ServiceException;
    public String findTotalCount(EduUserPlanCommonDTO eduUserPlanCommonDTO,User user);

    public int deleteKey(String[] deleteRows,String compNo);
}

package enhance.kac.edu.treval.job.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;

/**
 * 직무교육훈련실기  - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduTrevalJobListService
{     
    public List findList(EduTrevalJobCommonDTO eduTrevalJobCommonDTO,User user) throws RemoteException, ServiceException;
    public String findTotalCount(EduTrevalJobCommonDTO eduTrevalJobCommonDTO,User user);

    public int deleteKey(String[] deleteRows,String compNo);
}

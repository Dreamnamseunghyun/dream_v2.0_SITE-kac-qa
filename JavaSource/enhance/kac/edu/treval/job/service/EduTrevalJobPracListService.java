package enhance.kac.edu.treval.job.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracCommonDTO;

/**
 * 직무교육훈련실기  - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduTrevalJobPracListService
{     
    public List findList(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO, User user) throws RemoteException, ServiceException;
    public String findTotalCount(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO, User user);

    public int deleteKey(String[] deleteRows,String compNo);
}

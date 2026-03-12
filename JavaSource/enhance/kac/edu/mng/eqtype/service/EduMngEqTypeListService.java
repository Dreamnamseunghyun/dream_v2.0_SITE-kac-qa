package enhance.kac.edu.mng.eqtype.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeCommonDTO;

public interface EduMngEqTypeListService
{     
    public List findList(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO,User user) throws RemoteException, ServiceException;
    public String findTotalCount(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO,User user);

    public int deleteKey(String[] deleteRows,String compNo);
}

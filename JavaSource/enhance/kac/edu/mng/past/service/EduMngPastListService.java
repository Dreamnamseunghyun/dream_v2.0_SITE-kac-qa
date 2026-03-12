package enhance.kac.edu.mng.past.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.past.dto.EduMngPastCommonDTO;

public interface EduMngPastListService
{     
    public List findList(EduMngPastCommonDTO eduMngPastCommonDTO,User user) throws RemoteException, ServiceException;
    public String findTotalCount(EduMngPastCommonDTO eduMngPastCommonDTO,User user);

    public int deleteKey(String[] deleteRows,String compNo);
}

package enhance.kac.edu.mng.tch.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoCommonDTO;

/**
 * 교관관리  - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduMngTchInfoListService
{     
    public List findList(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO,User user) throws RemoteException, ServiceException;
    public int deleteKey(String[] deleteRows,String compNo);
    public String findTotalCount(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO,User user);
}

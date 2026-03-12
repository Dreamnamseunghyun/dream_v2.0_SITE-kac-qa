package enhance.kac.edu.mng.prof.service;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import enhance.kac.edu.mng.prof.dto.EduMngProfCommonDTO;

/**
 * 교수목록  - 목록 service
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduMngProfListService
{     
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @param eduMngProfCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws ServiceException 
     * @throws RemoteException 
     * @throws Exception
     */
    public List findList(EduMngProfCommonDTO eduMngProfCommonDTO,User user) throws RemoteException, ServiceException;
    /**
     * 삭제
     * @author  hyosung
     * @version $Id:$
     * @param deleteRows
     * @param compNo
     * @since   1.0
     * 
     * @return 조회 결과 
     * 
     * */
    public int deleteKey(String[] deleteRows,String compNo);

    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @param eduMngProfCommonDTO
     * @param user
     * @since   1.0
     * 
     * @return 조회 결과 
     * 
     * */
    public String findTotalCount(EduMngProfCommonDTO eduMngProfCommonDTO,User user);
}

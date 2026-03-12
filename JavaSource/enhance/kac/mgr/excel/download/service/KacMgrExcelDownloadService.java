package enhance.kac.mgr.excel.download.service;

import java.util.List;

import common.bean.User;
import enhance.kac.mgr.excel.download.dto.KacMgrExcelDownloadDTO;


/**
 * 관리과학화자료다운로드 service
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 */
public interface KacMgrExcelDownloadService
{     
    /**
     *  grid find
     * @author  youngjoo38
     * @version $Id$
     * @param kacMgrExcelDownloadDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    //시설리스트
    public List findBdeqList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user);    
    public String findBdeqTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception;

    //성능확인점검
    public List findPmimList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user);    
    public String findPmimTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception;
    
    //성능확인점검계획및결과_List
    public List findPmilList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user);    
    public String findPmilTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception;

    //성능확인점검계획및결과_Header
    public List findPmirList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user);    
    public String findPmirTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception;
    
    //성능점검일지관리
    public List findPmioList(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user);    
    public String findPmioTotalCount(KacMgrExcelDownloadDTO kacMgrExcelDownloadDTO, User user) throws Exception;
}

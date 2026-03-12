package dream.consult.program.uploaddata.service;

import java.util.List;

import common.bean.User;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;

/**
 * 업로드데이타 - 목록 service
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 */
public interface ConsultProgramUploadDataListService
{     
    /**
     *  grid find
     * @author  youngjoo38
     * @version $Id$
     * @param consultProgramUploadDataCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, User user);
    
    /**
     * delete
     * @author youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param deleteRows
     * @return
     * @throws Exception
     */
    public int delete(String[] deleteRows) throws Exception;

    public String findTotalCount(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, User user) throws Exception;

}

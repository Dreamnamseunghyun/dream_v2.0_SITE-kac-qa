package dream.consult.program.uploaddata.service;

import java.util.List;

import common.bean.User;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColListDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;

/**
 * 컬럼 - List Service
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 */
public interface ConsultProgramUploadDataColListService
{
    /**
     * FIND ASS ASSET SCORE LIST
     * @param consultProgramUploadDataColListDTO
     * @param user
     * @return
     * @throws Exception
     */
    public List findList(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO, User user) throws Exception;
    /**
     * DELETE ASS ASSET SCORE LIST
     * @param deleteRows
     * @param user
     * @return
     * @throws Exception
     */
    public int deleteList(String[] deleteRows, User user) throws Exception;
    
    /**
     * find Total Count
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataColListDTO
     * @return
     */
    public String findTotalCount(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO, User user) throws Exception;
}

package dream.consult.program.uploaddata.dao;

import java.util.List;

import common.bean.User;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColListDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;

/**
 * 컬럼 - List DAO
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 *
 */
public interface ConsultProgramUploadDataColListDAO
{
    /**
     * FIND LIST
     * @param consultProgramUploadDataColListDTO
     * @param user
     * @return
     * @throws Exception
     */

    
    public List findList(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO, User user) throws Exception;
    
    /**
     * DELETE LIST
     * @param id
     * @param user
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception;
    /**
     * DELETE LIST
     * @param consultProgramUploadDataColListDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String findTotalCount(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO, ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO, User user) throws Exception;
    
}

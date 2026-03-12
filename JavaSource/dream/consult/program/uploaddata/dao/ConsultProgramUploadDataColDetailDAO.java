package dream.consult.program.uploaddata.dao;

import common.bean.User;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColDetailDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataColListDTO;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataCommonDTO;

/**
 * 컬럼 - Detail DAO
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 *
 */
public interface ConsultProgramUploadDataColDetailDAO
{
    /**
     * FIND DETAIL
     * @param consultProgramUploadDataCommonDTO
     * @param consultProgramUploadDataColListDTO
     * @param user
     * @return
     * @throws Exception
     */
    public ConsultProgramUploadDataColDetailDTO findDetail(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO,ConsultProgramUploadDataColListDTO consultProgramUploadDataColListDTO, User user) throws Exception;
    
    /**
     * INSERT DETAIL
     * @param consultProgramUploadDataCommonDTO
     * @param consultProgramUploadDataColDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int insertDetail(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO,ConsultProgramUploadDataColDetailDTO consultProgramUploadDataColDetailDTO, User user) throws Exception;
    
    /**
     * UPDATE DETAIL
     * @param consultProgramUploadDataCommonDTO
     * @param consultProgramUploadDataColDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int updateDetail(ConsultProgramUploadDataCommonDTO consultProgramUploadDataCommonDTO,ConsultProgramUploadDataColDetailDTO consultProgramUploadDataColDetailDTO, User user) throws Exception;
}
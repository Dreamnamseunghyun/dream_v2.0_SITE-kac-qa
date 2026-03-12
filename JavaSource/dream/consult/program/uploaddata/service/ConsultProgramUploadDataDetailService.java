package dream.consult.program.uploaddata.service;

import common.bean.User;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataDetailDTO;

/**
 * 업로드데이타 - 상세 service
 * 
 * @author youngjoo38
 * @version $Id:$
 * @since 1.0
 */
public interface ConsultProgramUploadDataDetailService
{    
    /**
     * detail find
     * @author youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @return
     * @throws Exception
     */
    public ConsultProgramUploadDataDetailDTO findDetail(String id, User user)throws Exception;
    /**
     * detail insert
     * @author youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user) throws Exception;
    /**
     * detail update
     * @author youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user) throws Exception;

    // 테이블 존재여부 확인
    public String checkTableExist(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user) throws Exception;

    // 확정(테이블생성)
    public int completeDetail(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user) throws Exception;
    // 취소(테이블삭제)
    public int dropTable(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user) throws Exception;
}

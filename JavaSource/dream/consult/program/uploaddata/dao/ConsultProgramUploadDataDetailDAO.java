package dream.consult.program.uploaddata.dao;

import common.bean.User;
import dream.consult.program.uploaddata.dto.ConsultProgramUploadDataDetailDTO;

/**
 * 업로드데이타 - 상세 dao
 * 
 * @author youngjoo38
 * @version $Id:$
 * @since 1.0
 */
public interface ConsultProgramUploadDataDetailDAO
{
    /**
     * detail find
     * @author youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public ConsultProgramUploadDataDetailDTO findDetail(String id, User user);
    
    /**
     * detail insert
     * @author youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataDetailDTO
     * @return
     */
    public int insertDetail(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user);

    /**
     * detail update
     * @author youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param consultProgramUploadDataDetailDTO
     * @return
     */
    public int updateDetail(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user);
    
    // 테이블 존재여부 확인
    public String checkTableExist(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user) throws Exception;
    
    // 확정(테이블생성)
    public int completeDetail(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user);
    // 코멘트 추가
    public int setComments(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user);
    // 상태 변경(테이블생성후)
    public int updateStatus(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user);
    // 취소(테이블삭제)
    public int dropTable(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user);
    // 상태 변경(테이블삭제후)
    public int updateStatusAsW(ConsultProgramUploadDataDetailDTO consultProgramUploadDataDetailDTO, User user);

}
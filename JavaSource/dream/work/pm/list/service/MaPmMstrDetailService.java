package dream.work.pm.list.service;

import common.bean.User;
import dream.work.pm.list.dto.MaPmMstrDetailDTO;

/**
 * 상세 service
 * 
 * @author jung7126
 * @version $Id: MaPmMstrDetailService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
 * @since 1.0
 */
public interface MaPmMstrDetailService
{    
    /**
     * detail find
     * @author jung7126
     * @version $Id: MaPmMstrDetailService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param eqCtgId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MaPmMstrDetailDTO findDetail(String eqCtgId,User user)throws Exception;
    /**
     * detail insert
     * @author jung7126
     * @version $Id: MaPmMstrDetailService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception;
    /**
     * detail update
     * @author jung7126
     * @version $Id: MaPmMstrDetailService.java,v 1.0 2015/12/02 09:12:40 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception;
    /**
     * 설비 있는지 없는지 확인
     * @author kim21017
     * @version $Id: MaPmMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * @param maPmMstrDetailDTO
     * @return
     * @throws Exception
     */
    public String checkDetail(MaPmMstrDetailDTO maPmMstrDetailDTO, User user) throws Exception;
    /**
     * 동일설비의 PM이 있는지 확인
     * @author kim21017
     * @version $Id: MaPmMstrDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * @param maPmMstrDetailDTO
     * @return
     * @throws Exception
     */
    public String checkEquip(MaPmMstrDetailDTO maPmMstrDetailDTO, User user) throws Exception;
    
    public void updatePointRefVal(String pmId, String pminslistId, User user);

    /**
     * 기술성능기록부 재개정 완료시 호출
     * 기술성능기록부의 점검 항목을 사용중인 '최신버전' 모든 기준서 개정 후 연결된 점검 항목에 업데이트한다.
     * @author  jung7126, jwchoi
     * @version $Id:2.0$
     * @since   1.0
     *
     * @param maPmMstrDetailDTO
     * @param user
     */
    public void updatePointRefValByPmMstr(MaPmMstrDetailDTO maPmMstrDetailDTO, User user) throws Exception;
    
    public String[] insertSchedDate(String equipId, String pmType, String workKind, String date, User user);
    
    public String insertPminsSched(String pmId, String date, String remark, String flyInsType, String pmType, User user);
    
    public String insertPminsSched(String pmId, String date, User user);
    
    public String insertPmSched(String pmId, String date, User user);
    
    public void updateFinfoPoint(MaPmMstrDetailDTO maPmMstrDetailDTO, User user);
    
    public String valNoPointWork(MaPmMstrDetailDTO maPmMstrDetailDTO, User user) throws Exception;
    
//    public WorkPmListDInsPointDetailDTO findZworkNumber(String pmId, User user);
    
}

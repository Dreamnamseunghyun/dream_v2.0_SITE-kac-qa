package dream.part.pur.req.service;

import java.util.List;

import common.bean.User;
import dream.part.pur.req.dto.MaPtReqCommonDTO;

/**
 * 부품수리 - 목록 service
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 */
public interface MaPtPurReqListService
{     
    /**
     *  grid find
     * @author  ssong
     * @version $Id:$
     * @param maPtReqCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaPtReqCommonDTO maPtReqCommonDTO,User user);
    
    /**
     * delete
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param deleteRows
     * @return
     * @throws Exception
     */
    public int deleteList(String compNo, String[] deleteRows) throws Exception;

    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @param maPtReqCommonDTO
     * @param user
     * @since   1.0
     * 
     * @return 조회 결과 
     * 
     * */
    public String findTotalCount(MaPtReqCommonDTO maPtReqCommonDTO,User user);
}

package dream.part.iss.wo.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.BODY;

/**
 * 자재출고확정 - 상세 dao
 * 
 * @author ssong
 * @version $Id: MaPtIssDetailDAO.java,v 1.0 2015/12/02 08:25:47 ssong Exp $
 * @since 1.0
 */
public interface MaPtIssDetailDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * detail find
     * @author ssong
     * @version $Id:$
     * @since   1.0
     *  
     * @param maPtIssCommonDTO
     * @return
     */
    public MaPtIssDetailDTO findDetail(MaPtIssCommonDTO maPtIssCommonDTO,User user);
    
    /**
     * detail insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public int insertPtIssList(MaPtIssDetailDTO maPtIssDetailDTO, User loginUser);
    
    /**
     * detail insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public int insertWoPart(MaPtIssDetailDTO maPtIssDetailDTO);
    
    public int updateWoPart(MaPtIssDetailDTO maPtIssDetailDTO);
    
    /**
     * detail stock
     * stock_qty는 업데이트 하지 않는다. 입고확정,취소시 프로시져 통해 변경됨. 
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public int updatePtStock(MaPtIssDetailDTO maPtIssDetailDTO);
    
    /**
     * detail stock
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public int updatePtSaftyStock(MaPtIssDetailDTO maPtIssDetailDTO);
    
    /**
     * valid check
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public String validPtIss(MaPtIssDetailDTO maPtIssDetailDTO);
    
    /**
     * find stockQty
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public String getStockQty(MaPtIssDetailDTO maPtIssDetailDTO);
    
    /**
     * valid check
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public String validPtSaftyIss(MaPtIssDetailDTO maPtIssDetailDTO);
    
    /**
     * 입고 History insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param recQty
     * @param maPtRecDetailDTO
     * @return
     */
    public int insertPtRecHistory(String ptRecHistId, String recQty,  
            MaPtIssDetailDTO maPtIssDetailDTO, User loginUser);
    
    /**
     * 출고  History insert
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param ptIssHistId
     * @param maPtRecDetailDTO
     * @return
     */
    public int insertPtIssHistory(String ptIssHistId, String issQty, 
            MaPtIssDetailDTO maPtIssDetailDTO, User loginUser);
    
    /**
     *  SP_PT_INSTOCK 프로시져 호출 
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param ptRecHistId
     * @return
     * @throws Exception
     */
    public int executeSpPtInStock(String compNo, String ptRecHistId) throws Exception;
    
    /**
     *  SP_PT_INSTOCK 프로시져 호출 
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param ptRecHistId
     * @return
     * @throws Exception
     */
    public int executeSpPtOutStock(String compNo, String ptIssHistId) throws Exception;

    /**
     * Interface Part Stock 
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param body
     * @return
     */
    public int updateStock(BODY body);
    
    /**
     * 자재 수량 업데이트
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public int updateStock(MaPtIssDetailDTO maPtIssDetailDTO);
    

    public int updatePtIssList(MaPtIssDetailDTO maPtIssDetailDTO);

    /**
     * 인터페이스 결과 업로드
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @param loginUser
     * @return
     */
    public int updateErpPtIssList(MaPtIssDetailDTO maPtIssDetailDTO, User loginUser);

    public int insertPtIssHist(MaPtIssDetailDTO maPtIssDetailDTO, String ptisshistId, String ptissMode);

    //구매요청 테이블에 insert (최상위 list의 테이블)
    public int insertTaptprList(MaPtIssDetailDTO maPtIssDetailDTO, String ptprlistId, User user);
    //구매요청 테이블에 insert (품목 tab의 list의 테이블)
    public int insertTaptprItem(MaPtIssDetailDTO maPtIssDetailDTO, String ptpritemId, String ptprlistId, User user);

    public int updateIssDate(MaPtIssDetailDTO maPtIssDetailDTO);

    public void execSP_PT_OUTSTOCK(MaPtIssDetailDTO maPtIssDetailDTO, String ptisshistId);

    public String[] getErpWcode(MaPtIssDetailDTO maPtIssDetailDTO);
    
    /**
     * 코스트 센터 조회
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public String findClnList(MaPtIssDetailDTO maPtIssDetailDTO);
    
    /**
     * valid check
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maPtIssDetailDTO
     * @return
     */
    public String validSerialCount(MaPtIssDetailDTO maPtIssDetailDTO);
    
    public List serialUnit(MaPtIssDetailDTO maPtIssDetailDTO, User loginUser);
    
    public int eqUpdateIss(MaPtIssDetailDTO maPtIssDetailDTO,String equipId);
    public int eqUpdateIssWc(String equipId);
    
    public int pequipStatus(String equipId);
    
    //취소
    public int eqCancleIss(MaPtIssDetailDTO maPtIssDetailDTO,String equipId);
    public int eqCancleIssWc(MaPtIssDetailDTO maPtIssDetailDTO,String equipId);
    
    public int serialPartDelete(MaPtIssDetailDTO maPtIssDetailDTO,User loginUser);
    
    
    public int eqHistory(MaPtIssDetailDTO maPtIssDetailDTO,User loginUser,String equipId,String status);

	/**
	 * 배치번호 조회
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param maPtIssDetailDTO
	 * @return
	 */
	public String getStockInfo(MaPtIssDetailDTO maPtIssDetailDTO);

	/**
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param ptisslistSerialId
	 * @param object
	 * @param object2
	 * @param object3
	 */
	public void updateResult(String ptisslistSerialId, String issNo, String issYyyy, String budat);

	public String[] getErpWcode(String wcodeId);

	public void updateSerialStatus(String ptisslistSerialId, String issStatus);

	public void updateNormalStatus(String ptisslistId, String string);

	public void updateRecycleStatus(String recptisslistId, String string);
	
	public void updateTotalStatus(String ptisslistId, String string);

	public void updatePtStock(String sPartId, String wcodeId, String charg, String string);

}
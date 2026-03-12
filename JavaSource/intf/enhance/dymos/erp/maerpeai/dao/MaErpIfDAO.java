package intf.enhance.dymos.erp.maerpeai.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.HEADER;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.RESULT;
import intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.BODY;
import dream.part.iss.wo.dto.MaPtIssCommonDTO;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;

/**
 * dao
 * 
 * @author ssong
 * @version $Id: MaErpIfDAO.java,v 1.0 2015/12/02 08:25:47 ssong Exp $
 * @since 1.0
 */
public interface MaErpIfDAO extends BaseJdbcDaoSupportIntf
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
    public MaPtIssDetailDTO findDetail(MaPtIssCommonDTO maPtIssCommonDTO);
    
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

    public int insertTxErpIssSnd(HEADER header, String erpisssndId, String ptisslistId);

    public int insertTxerpissSndLog(RESULT result, String erpisssndId, User loginUser);

    /**
     * 출고 취소 결과 로그
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param result
     * @param loginUser
     * @return
     */
    public int insertTxerpissCanLog(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.RESULT result, User loginUser);

    /**
     * 출고취소 
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param header
     * @return
     */
    public int insertTxerpissCan( intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.HEADER header);

    /**
     * 자재 현재고 조회 결과
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param body
     * @return
     */
    public int insertTxerpstkDay(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.BODY body);

    /**
     * 자재 현재고 Interface
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param header
     * @param result 
     * @param loginUser
     */
    public int insertTxerpstkDayLog(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.HEADER header, intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.RESULT result);

    /**
     * 자재 출고 내역 조회
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param header
     * @param result
     * @param loginUser
     */
    public int insertTxerpissueLog(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.HEADER header,intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.RESULT result);

    public int insertTxerpissue( intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.HEADER header,intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.BODY body);

    public void updateStock(String wcodeId);

	public int insertTxerpstkDayCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.BODY body);

	public int insertTxerpstkDayLogCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.czech.RESULT result);

	public int insertTxerpissueCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.BODY body); 

	public int insertTxerpissueLogCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.czech.RESULT result);

	public int insertTxerpstkDaySlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.BODY body);

	public int insertTxerpstkDayLogSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slova.RESULT result);

	public int insertTxerpissueSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.BODY body);

	public int insertTxerpissueLogSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slova.RESULT result);

	public int insertTxErpIssSndCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.czech.HEADER header,
			String erpisssndId, String ptisslistId);

	public int insertTxerpissSndLogCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.czech.RESULT result,
			String erpisssndId, User loginUser);

	public int insertTxErpIssSndSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slova.HEADER header,
			String erpisssndId, String ptisslistId);

	public int insertTxerpissSndLogSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slova.RESULT result,
			String erpisssndId, User loginUser);

	public int insertTxerpissCanCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.czech.HEADER header);

	public int insertTxerpissCanLogCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.czech.RESULT result,
			User loginUser);

	public int insertTxerpissCanSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slova.HEADER header);

	public int insertTxerpissCanLogSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slova.RESULT result,
			User loginUser);

	/**
	 * 부품입고이력
	 * @param body
	 * @param compNo 
	 * @param prreclistId 
	 */
	public int insertTxpterpreclistCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.BODY body, String compNo, String prreclistId); 

	/**
	 * 부품입고이력로그
	 * @param header
	 * @param result
	 * @return
	 */
	public int insertTxpterpreclistLogCzech(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.RESULT result);

	public int insertTxpterpreclistSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.BODY body, String compNo, String prreclistId);

	public int insertTxpterpreclistLogSlova(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.HEADER header,
			intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.RESULT result);

    /**
     * 입고이력
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param body
     * @param compNo
     * @param prreclistId
     */
    public void insertPtRecDetail(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.czech.BODY body, String compNo, String prreclistId);

    /**
     * 입고이력
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param body
     * @param compNo
     * @param prreclistId
     */
    public void insertPtRecDetailSlova( intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slova.BODY body,  String compNo, String prreclistId);

    public String isRecExist(String mblnr, String mjahr, String zeile);
  
    public int insertTxpterpreclistMonterrey(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.BODY body,
            String compNo, String fcreclistId);

    /**
     * GR vendor merge
     * @param compNo
     * @param vendorNo
     * @param vendorDesc
     * @return
     */
    public int insertGrVendor(String compNo, String vendorNo, String vendorDesc);

    /**
     * 몬테레이 무상입고입력(Writing)
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param body
     * @param compNo
     * @param prreclistId
     */
    public void insertPtRecDetailMonterrey(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.BODY body,
            String compNo, String fcreclistId);

    public int insertTxpterpreclistLogMonterrey(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.monterrey.RESULT result);

    /**
     * 몬테레이 자재싱크 결과
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param body
     */
    public int insertTxerpstkDaySlp(intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.BODY body);

    /**
     * 몬테레이 자재싱크 로그
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param header
     * @param value
     */
    public int insertTxerpstkDayLogSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.slp.RESULT result);

    /**
     * 자재 출고 History 결과
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param header
     * @param body
     */
    public int insertTxerpissueSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.BODY body);

    /**
     * 자재 출고 History 로그
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param header
     * @param value
     */
    public int insertTxerpissueLogSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.slp.RESULT result);

    public int insertTxErpIssSndSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slp.HEADER header,
            String erpisssndId, String ptisslistId);

    public int insertTxerpissSndLogSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.slp.RESULT result,
            String erpisssndId, User loginUser);

    public void insertTxerpissCanSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slp.HEADER header);

    public int insertTxerpissCanLogSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.slp.RESULT result,
            User loginUser);

    public int insertTxpterpreclistLogSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.RESULT result);

    public int insertTxpterpreclistSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.BODY body,
            String compNo, String prreclistId);

    public void insertPtRecDetailSlp(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.slp.BODY body,
            String compNo, String prreclistId);

    public String getCurrency(String compNo, String waers);
    
    public String checkPartType(String matnr);

    public int insertTxErpIssSndGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.georgia.HEADER header,
            String erpisssndId, String ptisslistId);

    public int insertTxerpissSndLogGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.georgia.RESULT result,
            String erpisssndId, User loginUser);

    public int insertTxerpissCanGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia.HEADER header);

    public int insertTxerpissCanLogGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.georgia.RESULT result,
            User loginUser);

    public int insertTxerpissueGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.BODY body);

    public int insertTxerpissueLogGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.georgia.RESULT result);

    public int insertTxerpstkDayGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.BODY body);

    public int insertTxerpstkDayLogGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.georgia.RESULT result);

    public int insertTxpterpreclistGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.BODY body,
            String compNo, String fcreclistId);

    public void insertPtRecDetailGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.BODY body,
            String compNo, String fcreclistId);

    public int insertTxpterpreclistLogGeorgia(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.georgia.RESULT result);

    public int insertTxErpIssSndBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.HEADER header,
            String erpisssndId, String ptisslistId);

    public int insertTxerpissSndLogBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDelivery.brazil.RESULT result,
            String erpisssndId, User loginUser);

    public void insertTxerpissCanBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.HEADER header);

    public int insertTxerpissCanLogBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryCancel.brazil.RESULT result,
            User loginUser);

    public int insertTxerpissueBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.BODY body);

    public int insertTxerpissueLogBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_PartDeliveryHist.brazil.RESULT result);

    public int insertTxerpstkDayBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.BODY body);

    public int insertTxerpstkDayLogBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.HEADER header,
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StorageStock.brazil.RESULT result);

    public int insertTxpterpreclistBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.BODY body,
            String compNo, String prreclistId);

    public void insertPtRecDetailBrazil(
            intf.enhance.dymos.erp.maerpeai.GMMS_WS_StockInfo.brazil.BODY body,
            String compNo, String prreclistId);
    
}
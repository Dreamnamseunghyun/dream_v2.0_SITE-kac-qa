package intf.kac.sap.service;

import java.util.Map;

import com.sap.conn.jco.JCoException;

import common.bean.User;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;

/**
 * ERP Interface service
 * 
 * @author ssong
 * @version $Id:$
 * @since 1.0
 */
public interface KacSapIntfService
{    
    /**
     * 자재마스터 Interface
     * @author  jung7126
     * @version $Id:$
     * @param compNo 
     * @throws JCoException 
     * @since   1.0
     * 
     */
    void partMstrIntf(String compNo) throws JCoException;

    /**
     * 자재출고
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param I_MATNR //자재번호
     * @param I_WERKS //플랜트
     * @param I_LGORT //저장위치
     * @param I_CHARG //배치번호
     * @param I_MENGE //사용량
     * @return
     * @throws JCoException 
     */
    Map<String,String> partIssueIntf(String I_MATNR, String I_WERKS, String I_LGORT, String I_CHARG, String I_MENGE,String I_BWART, User user, String title, String ptisslistId) throws JCoException;

    /**
     * 자재출고취소
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param I_MBLNR // 자재문서번호
     * @param I_MJAHR // 자재전표년도
     * @param I_BUDAT // 전표의 전기일
     * @return 
     * @throws JCoException 
     */
    Map<String, String> cancelPartIssueIntf(String I_MBLNR, String I_MJAHR, String I_BUDAT, User user, MaPtIssDetailDTO maPtIssDetailDTO) throws JCoException;
    
    
    /**
     * 자재재활용출고
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param WERKS
     * @param LGORT
     * @param MATNR
     * @param Z_SPDAT
     * @param Z_SEQNO
     * @param compNo
     * @return
     */
    Map<String,String> recPartIssueIntf(String WERKS, String LGORT, String MATNR, String Z_SPDAT, String Z_SEQNO, String compNo)throws JCoException;
    
    /**
     * 재활용품출고 취소 
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param WERKS
     * @param LGORT
     * @param MATNR
     * @param Z_SPDAT
     * @param Z_SEQNO
     * @param compNo
     * @return
     * @throws JCoException
     */
    Map<String,String> cancelRecPartIssueIntf(String WERKS, String LGORT, String MATNR, String Z_SPDAT, String Z_SEQNO, String compNo)throws JCoException;
    
    
    /**
     * 자재재고현황
     * @author  jung7126
     * @version $Id:$
     * @throws JCoException 
     * @since   1.0
     * @param I_MATNR // 자재번호 
     * @param I_WERKS // 플랜트 
     */
    void partSotckIntf(String I_MATNR, String I_WERKS, String I_LGORT, String compNo) throws JCoException;
    
    
    /**
     * 재고수준변경
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param I_WERKS  //플랜트
     * @param I_LGORT  //저장위치
     * @param I_MATNR //자재번호
     * 회계년도
     * 운용수준
     * 안전수준
     * @return 
     * @throws JCoException
     */
    Map<String, String> partSotckUpdateIntf(String I_WERKS, String I_LGORT, String I_MATNR, String I_GJAHR, String I_Z_UUSE, String I_Z_USAFE, String I_Z_FIXQ) throws JCoException;
    
    
    /**
     * 예비품 자재입고처리
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param I_MATNR //자재번호
     * @param I_WERKS //플랜트
     * @param I_LGORT //저장위치
     * @param Z_FIXQ //장착수량
     * @return 
     * @throws JCoException 
     * @throws Exception 
     */
    Map<String, String> partRecIntf(String I_MATNR, String I_WERKS, String I_LGORT, String I_MENGE, String compNo) throws JCoException, Exception;
    
    
    /**
     * 재활용품 자재입고처리
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param I_MATNR //자재번호
     * @param I_WERKS //플랜트
     * @param I_LGORT  //저장위치
     * @param MENGE  //사용실적
     * @param compNo 
     * @return 
     * @throws JCoException
     */
    Map<String, String> recPartRecIntf(String I_MATNR, String I_WERKS, String I_LGORT, String MENGE, String compNo) throws JCoException;
    
    /**
     * 플랜트 정보 Interface
     * @author  jung7126
     * @version $Id:$
     * @throws JCoException 
     * @since   1.0
     * 
     */
    void plantIntf(String compNo) throws JCoException;
    
    
    /**
     * 저장위치 Interface
     * @author  jung7126
     * @version $Id:$
     * @throws JCoException 
     * @since   1.0
     * 
     */
    void warehouseIntf(String compNo) throws JCoException;
    
    
    /**
     * 인사정보
     * @author  jung7126
     * @version $Id:$
     * @throws JCoException 
     * @since   1.0
     * 
     */
    void empIntf(String compNo) throws JCoException;
    
    /**
     * 자격증(개인)
     * @author  jung7126
     * @version $Id:$
     * @param compNo 
     * @since   1.0
     * 
     * @throws JCoException
     */
    void empCertIntf(String compNo) throws JCoException;
    
    /**
     * 조직정보
     * @author  jung7126
     * @version $Id:$
     * @throws JCoException 
     * @since   1.0
     * 
     */
    void deptIntf(String compNo) throws JCoException;
    
    
    /**
     * 재활용품목록
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @throws JCoException 
     */
    void recPartStockIntf(String compNo) throws JCoException;

	/**
	 * 교육마스터
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 */
	void getEduCrs(String compNo);

	/**
	 * 개설과목
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 */
	void getEduOpenCrs(String compNo);

	/**
	 * 히스토리
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 */
	void getEduUserHist(String compNo);
	
	/**
	 * Wcode, Plant Code
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param wcodeId
	 * @return
	 */
	String[] getWcode(String wcodeId);
	
	
	/**
	 * Serial Parts Information
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @throws JCoException
	 */
	void getSerialParts(String compNo) throws JCoException;
	
	/**
     * Serial 자재출고
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param I_MATNR //자재번호
     * @param I_WERKS //플랜트
     * @param I_LGORT //저장위치
     * @param I_CHARG //배치번호
     * @param I_MENGE //사용량
     * @return
     * @throws JCoException 
     */
    Map<String,String> serialPartIssueIntf(String I_MATNR, String I_WERKS, String I_LGORT, String I_CHARG, String I_MENGE,String I_BWART, String sernr, String serge, User user, String title ) throws JCoException;

}

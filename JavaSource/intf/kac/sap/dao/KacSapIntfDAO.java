package intf.kac.sap.dao;

import java.util.List;
import java.util.Map;

import com.sap.conn.jco.JCoTable;

import common.spring.BaseJdbcDaoSupportIntf;

/**
 * dao
 * 
 * @author ssong
 * @version $Id: MaErpIfDAO.java,v 1.0 2015/12/02 08:25:47 ssong Exp $
 * @since 1.0
 */
public interface KacSapIntfDAO extends BaseJdbcDaoSupportIntf
{

	/**
	 * SAP 자재마스터 결과 입력
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param table
	 */
	void insertPartsIntfRst(JCoTable table);

	/**
	 * 자재싱크
	 * @author  jung7126
	 * @version $Id:$
	 * @param compNo 
	 * @since   1.0
	 * 
	 */
	void updateParts(String compNo);

	/**
	 * 자재출고 (예비품)
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param i_MATNR
	 * @param i_WERKS
	 * @param i_LGORT
	 * @param i_CHARG
	 * @param empName
	 * @param i_BUDAT
	 * @param i_MENGE
	 * @param i_BWART
	 * @param title
	 * @param i_GRUND
	 */
	void insertPtIssLog(String i_MATNR, String i_WERKS, String i_LGORT, String i_CHARG, String empName, String i_BUDAT,
			String i_MENGE, String i_BWART, String title, String i_GRUND,String MBLNR, String MJAHR);

	/**
	 * 자재출고취소
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param i_MBLNR
	 * @param i_MJAHR
	 * @param i_BUDAT
	 * @param rtnType
	 * @param rtnMsg
	 */
	void insertCancelPtIssLog(String i_MBLNR, String i_MJAHR, String i_BUDAT, String rtnType, String rtnMsg);

	/**
	 * SAP 자재재고현황및 단가 결과 저장
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param table
	 * @param rtnMsg 
	 * @param rtnType 
	 */
	void insertPtStockIntf(JCoTable table, String rtnType, String rtnMsg);

	/**
	 * Spare Parts Stock Update
	 * @author  jung7126
	 * @version $Id:$
	 * @param i_WERKS 
	 * @param i_MATNR 
	 * @since   1.0
	 * 
	 */
	void updateStock(String compNo, String i_MATNR, String i_WERKS);

	/**
	 * SAP 부외예비품 입고
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param i_MATNR //자재번호
	 * @param i_WERKS //플랜트
	 * @param i_LGORT //저장위치
	 * @param z_FIXQ //장착수량
	 * @param z_UUSE //운용수준
	 * @param z_USAFE //안전수준
	 * @param z_GRADE //등급
	 * @param z_STD_C //표준코드
	 * @param z_UQTY1 //1년전사용이력
	 * @param z_UQTY2 //2년전사용이력
	 * @param z_UQTY3 //3년전사용이력
	 * @param rtnType //결과Type
	 * @param rtnMsg  //결과 Message
	 */
	void insertPtRecLog(String i_MATNR, String i_WERKS, String i_LGORT, String z_FIXQ, String z_UUSE, String z_USAFE,
			String z_GRADE, String z_STD_C, String z_UQTY1, String z_UQTY2, String z_UQTY3, String rtnType,
			String rtnMsg);

	/**
	 * SAP 재활용품 입고
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param i_MATNR
	 * @param i_WERKS
	 * @param i_LGORT
	 * @param z_SPDAT
	 * @param z_FRDAT
	 * @param vERPR
	 * @param mENGE
	 * @param z_REMK
	 * @param z_STAT
	 * @param rtnType
	 * @param rtnMsg
	 */
	void insertRecPtRecLog(String i_MATNR, String i_WERKS, String i_LGORT, String z_SPDAT, String z_FRDAT, String vERPR,
			String mENGE, String z_REMK, String z_STAT, String rtnType, String rtnMsg);

	/**
	 * 플랜트 정보
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param table
	 * @param rtnType
	 * @param rtnMsg
	 */
	void insertPlant(JCoTable table, String rtnType, String rtnMsg);

	/**
	 * Update Plant to DB
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 */
	void updatePlant(String compNo);

	/**
	 * Intf Warehouse
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param table
	 * @param rtnType
	 * @param rtnMsg
	 */
	void insertWarehouse(JCoTable table, String rtnType, String rtnMsg);

	/**
	 * update Warehouse
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param compNo
	 */
	void updateWarehouse(String compNo);

	/**
	 * 사원정보 입력
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param table
	 * @param rtnType
	 * @param rtnMsg
	 */
	void insertEmp(JCoTable table, String rtnType, String rtnMsg);

	/**
	 * 사원정보 DB 업데이트
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param compNo
	 */
	void updateEmp(String compNo);

	/**
	 * 개인별 자격증 정보 
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param table
	 * @param rtnType
	 * @param rtnMsg
	 */
	void insertEmpCert(JCoTable table, String rtnType, String rtnMsg);

	/**
	 * 
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param table
	 * @param rtnType
	 * @param rtnMsg
	 */
	void insertRecPt(JCoTable table, String rtnType, String rtnMsg, String compNo);

	/**
	 * 재활용품 출고
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param wERKS
	 * @param lGORT
	 * @param mATNR
	 * @param z_SPDAT
	 * @param z_SEQNO
	 * @param rtnType
	 * @param rtnMsg
	 * @param compNo 
	 * @param z_USDAT 
	 */
	void insertRecPtIssLog(String wERKS, String lGORT, String mATNR, String z_SPDAT, String z_SEQNO, String rtnType,
			String rtnMsg, String compNo, String z_USDAT);

	void getEduCrs(String compNo);

	void getEduOpenCrs(String compNo);

	void getEduUserHist(String compNo);

	/**
	 * plant,wcode
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param wcodeId
	 * @return
	 */
	String[] getWcode(String wcodeId);

	/**
	 * 안전재고 수량 업데이트
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param compNo
	 */
	void updateSafetyStock(String compNo);

	/**
	 * Issuing Serial Parts Log
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param i_MATNR
	 * @param i_WERKS
	 * @param i_LGORT
	 * @param i_CHARG
	 * @param empName
	 * @param i_BUDAT
	 * @param i_MENGE
	 * @param i_BWART
	 * @param title
	 * @param i_GRUND
	 * @param i_sernr
	 * @param i_serge
	 * @param serptisslogId
	 */
	void insertSerPtIssLog(String i_MATNR, String i_WERKS, String i_LGORT, String i_CHARG, String empName,String i_BUDAT, String i_MENGE, String i_BWART, String title, String i_GRUND, String i_sernr,String i_serge, String serptisslogId);

	/**
	 * Update issue Serial Part Log
	 * @author  jung7126
	 * @version $Id:$
	 * @since   1.0
	 * 
	 * @param serptisslogId
	 * @param rtnType
	 * @param rtnMsg
	 * @param erpissNo
	 * @param erpYyyy
	 */
	void updateSerPtIssLog(String serptisslogId, String rtnType, String rtnMsg, String erpissNo, String erpYyyy);

	void insertSerialParts(JCoTable table);

	void updateSerialParts(String compNo);

	void deleteSerialParts();

	void deleteRecPt();

	void updateRecPt(String compNo);

	List<Map<String, String>> findRecPt(String compNo);

	void updatePtMstr(String string, String compNo);

	List<Map<String, String>> findSerialParts(String compNo);

	void insertErpDept(JCoTable table, String rtnType, String rtnMsg);

	void updateIssedSerialParts(String compNo);

	void updateDept(String compNo);
    
	void deletePtStockIntf();
	
	void deleteStock(String compNo, String I_MATNR, String I_WERKS, String I_LGORT);
	void deleteSaftyStock(String compNo, String I_MATNR, String I_WERKS, String I_LGORT);
	
	void updateUser(String compNo);
	
	String[] checkUserNo(String compNo);
	
	void updateUserPw(String compNo, String userNo);
}
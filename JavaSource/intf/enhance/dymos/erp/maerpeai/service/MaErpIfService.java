package intf.enhance.dymos.erp.maerpeai.service;

import common.bean.User;
import dream.part.iss.wo.dto.MaPtIssDetailDTO;


/**
 * ERP Interface service
 * 
 * @author ssong
 * @version $Id:$
 * @since 1.0
 */
public interface MaErpIfService
{    
    /**
     * 부품 출고
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param bwart 이동유형 201
     * @param budat 전기일 20160726
     * @param werks 플랜트 S111
     * @param lgort 저장위치 1190
     * @param gsber 사업영역 S110
     * @param kostl 코스트센터 현업문의-->  S21032
     * @param matnr 품번 BDMZ-00061
     * @param menge 수량
     * @param meins 수량단위 EA
     * @param loginUser
     * @param ptisslist_id 
     * @return
     */
    String[] partDelivery(String bwart, String budat, String werks, String lgort, String gsber, String kostl, String matnr,String menge, String meins, User loginUser, String ptisslist_id);
       
    /**
     * 출고 취소
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param MJAHR 생성년
     * @param MBLNR 문서번호
     * @param BUDAT 전기일
     * @param loginUser
     * @param gsber 
     * @return
     */
    String[] partDeliveryCancel(String MJAHR, String MBLNR, String BUDAT, User loginUser, String[] erpArr, MaPtIssDetailDTO maPtIssDetailDTO);
       
    /**
     * 부품 출고 이력
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param werks  플랜트 S111
     * @param lgort  보전저장위치 1190
     * @param gsber 
     */
    void partIssHistIfWhErp(String werks, String lgort, String gsber);
       
    /**
     * 창고별 현 재고
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo 회사코드 S110
     * @param wCodeNo 플랜트 S111
     * @param binNo 저장위치 1190
     * @param partNo 품번, gsber : 사업영역(회사코드)
     * @param gsber 
     */
    void partStockIfWhErp(String compNo, String wCodeNo, String binNo, String partNo, String gsber);

    /**
     * ERP 동기화할 창고의 A등급 자재 수량 0
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param wcodeId
     */
    void updateStock(String wcodeId);  
    
    
    /**
     * ERP 자재입고내역 (GR)
     * @param gsber
     * @param werks
     * @param lgort
     * @param budatF
     * @param budatT
     * @param compNo 
     * @throws Exception 
     */
    void stockInfoIf(String gsber, String werks, String lgort, String budatF, String budatT, String compNo) throws Exception;
}

package intf.enhance.dymos.pda.maworesult.dao;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportIntf;

/**
 * 작업결과 - 목록 dao
 * @author  kim21017
 * @version $Id: IfWoResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface IfWoResultMstrListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: IfWoResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param map
     * @return List
     */
    public List findWoResultMstrList(Map map);

    /**
     * 리포트 작업자
     * @author kim21017
     * @version $Id: IfWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param ifWoResultMstrCommonDTO
     * @return
     */
    public List findWoCraftList(Map map);

    /**
     * 리포트 투입부품
     * @author kim21017
     * @version $Id: IfWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param ifWoResultMstrCommonDTO
     * @return
     */
    public List findWoPartList(Map map);

    /**
     * Work Order 입력
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @param wkorId
     * @return
     */
    public int insertWoResult(Map map, String wkorId);
 
    /**
     * Work Order Update
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @return
     */
    public int updateWoResult(Map map);

    
    /**
     * 작업 설비 입력
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @param wkorId
     * @return
     */
    public int insertEquip(Map map, String wkorId);
    
    public int saveWoResult(Map map);
    
    public int saveWoFail(Map map, String wkorId);

    public int insertWoPart(Map map, String wkorId, String woPartId);
    
    public int updateWoPart(Map map);
    
    /**
     * 작업지시서 설비 조회
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param objMap
     * @return
     */
    public List findWoEquipList(Map map);

    /**
     * Craft Save
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @param woMap 
     * @param wkorId
     * @return
     */
    public int saveWoCraft(Map map, Map woMap, String wkorId);

    /**
     * 출고자재인지 확인
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param woPartId
     * @return
     */
    public String[] checkPtIss(String woPartId);

    /**
     * 자재출고 대기 업데이트
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @param ptisslistId
     * @return
     */
    public int updatePtIssList(Map map, String ptisslistId);

    public int insertPtIssList(Map map, String wkorId, String woPartId);
    
    public String convertString(Object obj);

    /**
     * Work Order LOG
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @param wkorId 
     * @return 
     */
    public int insertTxWorkOrder(Map map, String wkorId);

    public int insertTxPart(Map map, String wkorId);

    public int insertTxCraft(Map map, String wkorId);
}
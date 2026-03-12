package intf.enhance.dymos.pda.maeqmstr.service.spring;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import intf.enhance.dymos.pda.maeqmstr.dao.IfEqMstrListDAO;
import intf.enhance.dymos.pda.maeqmstr.service.IfEqMstrListService;
import enhance.dymos.mamolds.dao.MaMoldsDetailDAO;


/**
 * 설비마스터 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: IfEqMstrListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="ifEqMstrListServiceTarget"
 * @spring.txbn id="ifEqMstrListService"
 * @spring.property name="ifEqMstrListDAO" ref="ifEqMstrListDAO"
 * @spring.property name="maMoldsDetailDAO" ref="maMoldsDetailDAO"
 */
public class IfEqMstrListServiceImpl implements IfEqMstrListService
{
    private IfEqMstrListDAO ifEqMstrListDAO = null;
    private MaMoldsDetailDAO maMoldsDetailDAO = null;
    
    public MaMoldsDetailDAO getMaMoldsDetailDAO() 
    {
		return maMoldsDetailDAO;
	}

	public void setMaMoldsDetailDAO(MaMoldsDetailDAO maMoldsDetailDAO) 
	{
		this.maMoldsDetailDAO = maMoldsDetailDAO;
	}
	
    public IfEqMstrListDAO getIfEqMstrListDAO() {
		return ifEqMstrListDAO;
	}

	public void setIfEqMstrListDAO(IfEqMstrListDAO ifEqMstrListDAO) {
		this.ifEqMstrListDAO = ifEqMstrListDAO;
	}

	public List findEqMstrList(Map map)
    {
        return ifEqMstrListDAO.findEqMstrList(map);
    }
	
	public List findEqMstrMoldList(Map map)
	{
		return ifEqMstrListDAO.findEqMstrMoldList(map);
	}
	
	public int saveEqStrLocList(List list, User loginUser)
	{
		
        int resultQty  = 0;
        for(Object obj : list)
        {
            Map map = (Map)obj;

            //금형이동 로그 생성  TXTAEQSTRLOC
            //Insert PDA Log
            String eqTaEqStrLocId = ifEqMstrListDAO.getNextSequence("SQATAEQSTRLOC_ID");
            ifEqMstrListDAO.insertTxTaEqStrLoc(map, eqTaEqStrLocId, loginUser);
            
            //금형이동 변경 남기기
            String eqStrLocHistId = ifEqMstrListDAO.getNextSequence("SQAEQSTRLOCHIST_ID");
            ifEqMstrListDAO.insertTaEqStrLocHist(map, eqStrLocHistId, loginUser);
            
            
            //일정 재조정하기
            loginUser.setCompNo(CommonUtil.convertString(map.get("compNo")));
            loginUser.setUserNo(CommonUtil.convertString(map.get("userNo")));
            
            //설비마스터에 위치 변경하기.
            ifEqMstrListDAO.updateTaEqStrLoc(map, loginUser);
            
            maMoldsDetailDAO.SP_RESET_MOLDEQ_PMWRK(loginUser);

        }
        return resultQty;
		
	}
	
	
}


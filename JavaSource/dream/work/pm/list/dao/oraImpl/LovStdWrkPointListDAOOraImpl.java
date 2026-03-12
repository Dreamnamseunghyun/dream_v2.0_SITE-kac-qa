package dream.work.pm.list.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.LovStdWrkPointListDAO;
import dream.work.pm.list.dto.LovStdWrkPointListDTO;

/**
 * 표준점검항목 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovStdWrkPointListDAOTarget"
 * @spring.txbn id="lovStdWrkPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovStdWrkPointListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovStdWrkPointListDAO
{
    /**
     * 검색
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovStdWrkPointListDTO
     * @param loginUser
     * @return
     */
    public List findStdCheckPointList(LovStdWrkPointListDTO lovStdWrkPointListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT																		");
        query.append("		x.stwrk_point_id stwrk_point_id,										");
        query.append("		x.stwrk_point_no stdCheckPointNo,										");
        query.append("		(SELECT description FROM TASTWRKLST WHERE comp_no = x.comp_no AND stwrk_id = x.stwrk_id) stwrkDesc,		");
        query.append("		x.step_num stepNum,														");
        query.append("		x.check_point check_point,												");
        query.append("		x.check_method checkMethod,												");
        query.append("		x.fit_basis fitBasis,													");
        query.append("		SFACODE_TO_DESC(x.check_type,'CHECK_TYPE','SYS','','"+user.getLangId()+"') checkTypeDesc,		");
        query.append("      x.check_type checkType,                                                 ");
        query.append("      x.eqasmb_id eqasmbId,                                                   ");
        query.append("      x.eqasmb_desc eqAsmbDesc,                                               ");
        query.append("      x.fit_basis fitBasis,                                                   ");
        query.append("      x.check_min checkMin,                                                   ");
        query.append("      x.check_max checkMax,                                                   ");
        query.append("      x.uom,                                                                  ");
        query.append("      x.check_basis_val checkBasisVal,                                        ");
        query.append("      x.is_active isActive,                                                   ");
        query.append("		x.remark remark,														");
        query.append("		x.schedule_type scheduleType,											");
        query.append("      SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') scheduleTypeDesc,    ");
        query.append("      x.cycle,                                                      			");
        query.append("      x.period_type 								periodType,      			");
        query.append("      SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') periodTypeDesc,          ");
        query.append("      x.USAGE,                                                      			");
        query.append("		x.is_force isForce,														");
        query.append("		NVL(x.is_stopeq, 'N') isStopEq,											");
        query.append("      SFACODE_TO_DESC(x.fins_type, 'FINS_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') isFins,          ");
//        query.append("		NVL(x.is_fins, 'N') isFins,												");
        query.append("		NVL(x.is_funcins, 'N') isFuncins,										");
        query.append("		x.eqasmb_id eqasmbId,													");
        query.append("		x.std_check_point_id stdCheckPointId									");
        query.append("FROM   TASTWRKPOINT x															");
        query.append("	INNER JOIN TASTWRKLST y ON x.comp_no = y.comp_no AND x.stwrk_id = y.stwrk_id	");
        query.append("WHERE 1=1																		");
        query.append("	AND	y.is_last_version = 'Y'													");
        query.append("WHERE  1=1																	");
        query.append(this.getWhere(lovStdWrkPointListDTO,user));
        
        return getJdbcTemplate().queryForList(query.toString());
        
    }

	@Override
	public List findStdCheckPointAcList(LovStdWrkPointListDTO lovStdWrkPointListDTO, User user, Map<String, String> conditionMap) {
		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT																		");
        query.append("		x.stwrk_point_id stwrk_point_id,										");
        query.append("		x.stwrk_point_no stdCheckPointNo,										");
        query.append("		y.description  		stwrkDesc,											");
        query.append("		x.step_num stepNum,														");
        query.append("		x.check_point check_point,												");
        query.append("		x.check_method checkMethod,												");
        query.append("		x.fit_basis fitBasis,													");
        query.append("		SFACODE_TO_DESC(x.check_type,'CHECK_TYPE','SYS','','"+user.getLangId()+"') checkTypeDesc,		");
        query.append("      x.check_type checkType,                                                 ");
        query.append("      x.eqasmb_id eqasmbId,                                                   ");
        query.append("      x.eqasmb_desc eqAsmbDesc,                                               ");
        query.append("      x.fit_basis fitBasis,                                                   ");
        query.append("      x.check_min checkMin,                                                   ");
        query.append("      x.check_max checkMax,                                                   ");
        query.append("      x.uom,                                                                  ");
        query.append("      x.check_basis_val checkBasisVal,                                        ");
        query.append("      x.is_active isActive,                                                   ");
        query.append("		x.remark remark,														");
        query.append("		x.schedule_type scheduleType,											");
        query.append("      SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') scheduleTypeDesc,    ");
        query.append("      x.cycle,                                                      			");
        query.append("      x.period_type 								periodType,      			");
        query.append("      SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') periodTypeDesc,          ");
        query.append("      x.USAGE,                                                      			");
        query.append("		x.is_force isForce,														");
        query.append("		NVL(x.is_stopeq, 'N') isStopEq,											");
        query.append("      SFACODE_TO_DESC(x.fins_type, 'FINS_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') isFins, 	");
        query.append("		NVL(x.is_funcins, 'N') isFuncins,										");
        query.append("		x.eqasmb_id eqasmbId,													");
        query.append("		x.std_check_point_id stdCheckPointId									");
        query.append("FROM  TASTWRKPOINT x															");
        query.append("	INNER JOIN TASTWRKLST y ON x.comp_no = y.comp_no AND x.stwrk_id = y.stwrk_id	");
        query.append("WHERE 1=1																		");
        query.append("	AND	y.is_last_version = 'Y'													");
        query.append(this.getWhere(lovStdWrkPointListDTO,user));
        
        if(null != conditionMap.get("pm_id")  && !"null".equals(conditionMap.get("pm_id")) && !"".equals(conditionMap.get("pm_id")))
        {
        	String pmId =conditionMap.get("pm_id");
        	
        	query.append("AND y.eqctg_id = (SELECT b.eqctg_id 										");
        	query.append("                    FROM TAPMEQUIP a	INNER JOIN TAEQUIPMENT b			");
        	query.append("                     	  ON a.comp_no=b.comp_no AND a.equip_id=b.equip_id	");
        	query.append("                   WHERE a.pm_id='"+pmId+"')								");

//            query.append("AND x.stwrk_id IN (SELECT y.stwrk_id FROM TASTWRKLST y WHERE y.eqctg_id IN ( SELECT (SELECT y.eqctg_id FROM TAEQUIPMENT y WHERE x.equip_id=y.equip_id AND x.comp_no=y.comp_no)eqctgId FROM TAPMEQUIP x WHERE x.pm_id='"+pmId+"'))		");
        }
        else if(null != conditionMap.get("item_no") && !"null".equals(conditionMap.get("item_no")) && !"".equals(conditionMap.get("item_no")))
        {
        	String itemNo =conditionMap.get("item_no");
        	
        	query.append("AND y.eqctg_id = (SELECT b.eqctg_id  					");
        	query.append("                    FROM TAEQUIPMENT b				");
        	query.append("                   WHERE b.is_last_version = 'Y'		");
        	query.append("                     AND b.item_no='"+itemNo+"' 		");
        	query.append("                  ) 									");
        	
//            query.append("AND x.stwrk_id IN (SELECT y.stwrk_id FROM TASTWRKLST y INNER JOIN TAEQUIPMENT z ON y.comp_no = z.comp_no AND y.eqctg_id = z.eqctg_id AND y.is_last_version = 'Y' AND z.is_last_version = 'Y' WHERE z.item_no = '"+itemNo+"') 		");
        }
        else if(null != conditionMap.get("eqctg_id") && !"null".equals(conditionMap.get("eqctg_id")) && !"".equals(conditionMap.get("eqctg_id")))
        {
        	String eqCtgId =conditionMap.get("eqctg_id");
        	
        	query.getAndQuery("y.eqctg_id", eqCtgId);
//          query.append("AND x.stwrk_id IN (SELECT y.stwrk_id FROM TASTWRKLST y WHERE y.is_last_version = 'Y' AND y.eqctg_id = '"+eqCtgId+"')	");
        }
        
        conditionMap.clear();
        
        return getJdbcTemplate().queryForList(query.toString());
	}
	
	private String getWhere(LovStdWrkPointListDTO lovStdWrkPointListDTO, User user)
    {
		QueryBuffer query = new QueryBuffer();
		
		query.getAndQuery("x.comp_no", user.getCompNo());
        query.getLikeQuery("x.check_point", lovStdWrkPointListDTO.getCheckPoint());
        query.getLikeQuery("x.stwrk_point_no", lovStdWrkPointListDTO.getStdCheckPointNo());
        query.getEqCtgLevelQuery("y.eqctg_id", lovStdWrkPointListDTO.getEqCtgId(), lovStdWrkPointListDTO.getEqCtgDesc(), user.getCompNo());
        //운영중지
        query.getAndQuery("x.is_stopeq", lovStdWrkPointListDTO.getIsStopEq());
        
        return query.toString();
    }
}

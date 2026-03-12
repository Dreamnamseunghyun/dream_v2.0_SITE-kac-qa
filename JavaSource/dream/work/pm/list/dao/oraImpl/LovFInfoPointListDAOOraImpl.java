package dream.work.pm.list.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.LovFInfoPointListDAO;
import dream.work.pm.list.dto.LovFInfoPointListDTO;

/**
 * 기술성능기록부 점검항목 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovFInfoPointListDAOTarget"
 * @spring.txbn id="lovFInfoPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovFInfoPointListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovFInfoPointListDAO
{
    /**
     * 검색
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovFInfoPointListDTO
     * @param loginUser
     * @return
     */
    public List findStdCheckPointList(LovFInfoPointListDTO lovFInfoPointListDTO, User user)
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
        // 소수점 다음에 반영 예정
//        query.append("        CASE WHEN NVL(x.check_min_dp,0)>0      							");
//        query.append("             THEN TO_CHAR( x.check_min, 'FM9999999990.' || RPAD('0', x.check_min_dp, '0') )          ");
//        query.append("             ELSE TO_CHAR(x.check_min)         							");
//        query.append("         END                   						checkMin        	");
//        query.append("      , CASE WHEN NVL(x.check_basis_val_dp,0)>0      						");
//        query.append("             THEN TO_CHAR( x.check_basis_val, 'FM9999999990.' || RPAD('0', x.check_basis_val_dp, '0') )          ");
//        query.append("             ELSE TO_CHAR(x.check_basis_val)         						");
//        query.append("         END                   						checkBasisVal       ");
//        query.append("      , CASE WHEN NVL(x.check_max_dp,0)>0      							");
//        query.append("             THEN TO_CHAR( x.check_max, 'FM9999999990.' || RPAD('0', x.check_max_dp, '0') )          ");
//        query.append("             ELSE TO_CHAR(x.check_max)         							");
//        query.append("         END                   						checkMax,        	");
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
        query.append(this.getWhere(lovFInfoPointListDTO,user));
        
        return getJdbcTemplate().queryForList(query.toString());
        
    }

	@Override
	public List findStdCheckPointAcList(LovFInfoPointListDTO lovFInfoPointListDTO, User user, Map<String, String> conditionMap) {
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                                                               		");
		query.append("        x.pm_point_id stwrkpointid,                                        			");
		query.append("        x.pm_point_no stdCheckPointNo,                                        		");
		query.append("        y.description          stwrkDesc,                                            		");
		query.append("        x.step_num stepNum,                                                        		");
		query.append("        x.check_point checkPoint,                                                		");
		query.append("        x.check_method checkMethod,                                                		");
        query.append("        NVL(x.fit_basis, x.first_fit_basis) fitBasis,                                                    		");
		query.append("        SFACODE_TO_DESC(x.check_type,'CHECK_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"') checkTypeDesc,        		");
		query.append("      x.check_type checkType,                                                 		");
		query.append("      x.eqasmb_id eqasmbId,                                                   		");
		query.append("      x.eqasmb_desc eqAsmbDesc,                                               		");
        query.append("      NVL((select xx.MIN_ARITH_VAL from TASTEQPOINT xx where x.comp_no = xx.comp_no and x.pm_point_id = xx.pm_point_id) ,x.check_min) checkMin, ");
        query.append("      NVL(x.check_basis_val, x.first_std_value) checkBasisVal,   ");
        query.append("      NVL((select xx.MAX_ARITH_VAL from TASTEQPOINT xx where x.comp_no = xx.comp_no and x.pm_point_id = xx.pm_point_id) ,x.check_max) checkMax, ");
		query.append("      x.uom,                                                                  		");
		query.append("      x.is_active isActive,                                                   		");
        // 소수점 다음에 반영 예정
//        query.append("        CASE WHEN NVL(x.check_min_dp,0)>0      							");
//        query.append("             THEN TO_CHAR( x.check_min, 'FM9999999990.' || RPAD('0', x.check_min_dp, '0') )          ");
//        query.append("             ELSE TO_CHAR(x.check_min)         							");
//        query.append("         END                   						checkMin        	");
//        query.append("      , CASE WHEN NVL(x.check_basis_val_dp,0)>0      						");
//        query.append("             THEN TO_CHAR( x.check_basis_val, 'FM9999999990.' || RPAD('0', x.check_basis_val_dp, '0') )          ");
//        query.append("             ELSE TO_CHAR(x.check_basis_val)         						");
//        query.append("         END                   						checkBasisVal       ");
//        query.append("      , CASE WHEN NVL(x.check_max_dp,0)>0      							");
//        query.append("             THEN TO_CHAR( x.check_max, 'FM9999999990.' || RPAD('0', x.check_max_dp, '0') )          ");
//        query.append("             ELSE TO_CHAR(x.check_max)         							");
//        query.append("         END                   						checkMax,        	");
        query.append("      x.is_active isActive,                                                   		");
		query.append("        x.remark remark,                                                        		");
		query.append("        z.schedule_type scheduleType,                                            		");
		query.append("      SFACODE_TO_DESC(z.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') scheduleTypeDesc,    		");
		query.append("      z.CYCLE,                                                                  		");
		query.append("      z.period_type                                 periodType,                  		");
		query.append("      SFACODE_TO_DESC(z.period_type, 'PERIOD_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') periodTypeDesc,          		");
		query.append("      z.USAGE,                                                                  		");
		query.append("        z.is_force isForce,                                                        		");
		query.append("        NVL(z.is_stopeq, 'N') isStopEq,                                            		");
		query.append("      SFACODE_TO_DESC(z.fins_type, 'FINS_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') isFins,     		");
		query.append("        NVL(z.is_funcins, 'N') isFuncins,                                                                                    		");
		query.append("        x.std_check_point_id stdCheckPointId                                    		");
		query.append("FROM  TAPMPOINT x                                                            		");
		query.append("    INNER JOIN TAPMLST y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id  AND y.work_kind='FUNCINFO'  AND y.is_last_version = 'Y'              		");
		query.append("    INNER JOIN TAPMEQUIP c ON y.pm_id = c.pm_id AND c.comp_no = y.comp_no		");
		query.append("    LEFT OUTER JOIN TASTEQPOINT z ON x.pm_point_id = z.pm_point_id AND x.comp_no = y.comp_no		");
		query.append("WHERE 1=1                                                                                                                    		");
        query.append(this.getWhere(lovFInfoPointListDTO,user));
        
        if(null != conditionMap.get("pm_id")  && !"null".equals(conditionMap.get("pm_id")) && !"".equals(conditionMap.get("pm_id")))
        {
        	String pmId =conditionMap.get("pm_id");
        	
        	query.append("  AND EXISTS (SELECT 1							");
        	query.append("              FROM   TAPMEQUIP d					");
        	query.append("              WHERE  d.equip_id = c.equip_id		");
        	query.append("                AND  d.pm_id = '"+pmId+"'			");
        	query.append("             )									");

        }
/*        else if(null != conditionMap.get("item_no") && !"null".equals(conditionMap.get("item_no")) && !"".equals(conditionMap.get("item_no")))
        {
        	String itemNo =conditionMap.get("item_no");
        	
        	query.append("AND y.eqctg_id IN (SELECT b.eqctg_id AS eqctgId 		");
        	query.append("                     FROM TAEQUIPMENT b				");
        	query.append("                    WHERE b.is_last_version = 'Y'		");
        	query.append("                      AND b.item_no='"+itemNo+"' 		");
        	query.append("                  ) 									");
        	
//            query.append("AND x.stwrk_id IN (SELECT y.stwrk_id FROM TASTWRKLST y INNER JOIN TAEQUIPMENT z ON y.comp_no = z.comp_no AND y.eqctg_id = z.eqctg_id AND y.is_last_version = 'Y' AND z.is_last_version = 'Y' WHERE z.item_no = '"+itemNo+"') 		");
        }
        else if(null != conditionMap.get("eqctg_id") && !"null".equals(conditionMap.get("eqctg_id")) && !"".equals(conditionMap.get("eqctg_id")))
        {
        	String eqCtgId =conditionMap.get("eqctg_id");
        	
        	query.getAndQuery("y.eqctg_id", eqCtgId);
//          query.append("AND x.stwrk_id IN (SELECT y.stwrk_id FROM TASTWRKLST y WHERE y.is_last_version = 'Y' AND y.eqctg_id = '"+eqCtgId+"')	");
        }*/
        
        conditionMap.clear();
        
        return getJdbcTemplate().queryForList(query.toString());
	}
	
	private String getWhere(LovFInfoPointListDTO lovFInfoPointListDTO, User user)
    {
		QueryBuffer query = new QueryBuffer();
		
		query.getAndQuery("x.comp_no", user.getCompNo());
        query.getLikeQuery("x.check_point", lovFInfoPointListDTO.getCheckPoint());
        //운영중지
        String isStop = (lovFInfoPointListDTO.getIsStopEq()=="")?"N":lovFInfoPointListDTO.getIsStopEq();
//        if(!"".equals(isStop) || null != isStop)
//        {
        	query.append("AND NVL(y.is_stopeq,'N') = '"+isStop+"'	");
//        }
        
//        query.getLikeQuery("x.pm_point_no", lovFInfoPointListDTO.getStdCheckPointNo());
//        query.getEqCtgLevelQuery("y.eqctg_id", lovFInfoPointListDTO.getEqCtgId(), lovFInfoPointListDTO.getEqCtgDesc(), user.getCompNo());
//        query.getAndQuery("y.is_stopeq", lovFInfoPointListDTO.getIsStopEq());
        
        return query.toString();
    }
}

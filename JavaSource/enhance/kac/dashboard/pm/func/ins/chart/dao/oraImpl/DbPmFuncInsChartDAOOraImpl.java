package enhance.kac.dashboard.pm.func.ins.chart.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.dashboard.pm.func.ins.chart.dao.DbPmFuncInsChartDAO;
import enhance.kac.dashboard.pm.func.ins.chart.dto.DbPmFuncInsChartDTO;

/**
 * 대시보드 - 성능확인점검현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 * @spring.bean id="dbPmFuncInsChartDAOTarget"
 * @spring.txbn id="dbPmFuncInsChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DbPmFuncInsChartDAOOraImpl extends BaseJdbcDaoSupportOra implements DbPmFuncInsChartDAO
{

	@Override
	public String[][] findGraphList(DbPmFuncInsChartDTO dbPmFuncInsChartDTO, User user) {
		QueryBuffer query = new QueryBuffer();
		
		query.append("select																						");
		query.append("      SUM(NVL(a.planP, 0) ) + SUM(NVL(a.planS, 0) ) + SUM(NVL(a.complete, 0))   	plan		");
		query.append("      ,SUM(NVL(a.complete, 0))        											complete	");
		query.append("      ,SUM(NVL(a.planP, 0) ) + SUM(NVL(a.planS, 0) )       						incomplete	");
		query.append("from (																						");
		query.append("                SELECT  DECODE(x.pmsched_status, 'P', COUNT(1))  					planP		");
		query.append("                       ,DECODE(x.pmsched_status, 'S', COUNT(1))  					planS		");
		query.append("                       ,DECODE(x.pmsched_status, 'C', COUNT(1))   				complete	");
		query.append("                FROM TAPMINSSCHED x															");
		query.append("                                inner join TAPMLST y  on x.comp_no = y.comp_no and x.pm_id=y.pm_id		");
		query.append("                                inner join TAEQUIPMENT  e on x.equip_id = e.equip_id			");
		query.append("                WHERE 1=1																		");
		query.append("                  AND x.comp_no       = "+user.getCompNo()+"									");
        if (!CommonUtil.isNullCheck(user.getEqLocId()))
        {
        	query.append("                  AND e.eqloc_id  IN (													");
        	query.append("                    SELECT eqloc_id														");
        	query.append("                                        FROM TAEQLOC										");
        	query.append("                                        WHERE comp_no = "+user.getCompNo()+"				");
        	query.append("                                        START wITH eqloc_id = "+user.getEqLocId()+" 		");
        	query.append("                                        CONNECT BY PRIOR eqloc_id = p_eqloc_id			");
        	query.append("                                    )														");
		}
		query.append("                  AND SUBSTR(x.plan_date,0,4) = TO_CHAR(SYSDATE,'YYYY')						");
		query.append("                AND NVL(y.work_kind,'N')  = 'FUNCINS'											");
		query.append("                AND x.is_eins = 'N'															");
		query.append("                GROUP BY x.pmsched_status														");
		query.append("        ) a																					");

		return QueryBuffer.toStringArray(getJdbcTemplate().queryForList(query.toString()));
	}

	@Override
	public List findPmPieList(DbPmFuncInsChartDTO dbPmFuncInsChartDTO, User user) {
		QueryBuffer query = new QueryBuffer();
		
		query.append("with  t_inspoint as																		");
		query.append("(																							");
		query.append("select																					");
		query.append("            SUM(NVL(DECODE(a.rslt_status, 'GD', COUNT(1)),0))    		pass   --합격건수		");
		query.append("            ,SUM(NVL(DECODE(a.rslt_status, 'BD', COUNT(1)),0))		fail   --불합격건수	");
		query.append("            ,SUM(NVL(DECODE(a.rslt_status, 'GD', COUNT(1)),0)) + SUM(NVL(DECODE(a.rslt_status, 'BD', COUNT(1)),0))  total		");
		query.append("from (																					");
		query.append("            SELECT																		");
		query.append("                  x.pminslist_id    pminslist_id											");
		query.append("                 ,MIN(NVL(a.pm_point_rslt_status, 'BD'))  rslt_status    --성능확인 점검 완료건중 점검항모에 이상건이 존재하는 성능확인 점검 (헤더기준) 건수.		");
		query.append("            FROM TAPMINSSCHED x															");
		query.append("                inner join TAPMLST y  on 1=1												");
		query.append("                  and x.comp_no = y.comp_no												");
		query.append("                    and x.pm_id   = y.pm_id												");
		query.append("                inner join TAPMINSPOINT a  on 1=1											");
		query.append("                  and x.pminslist_id = a.pminslist_id										");
		query.append("                inner join TAEQUIPMENT  e on 1=1											");
		query.append("                      and x.equip_id = e.equip_id											");
		query.append("            WHERE 1=1																		");
		query.append("            AND x.comp_no                  = "+user.getCompNo()+"							");
		query.append("            AND y.work_kind        = 'FUNCINS' --성능확인 점검중								");
		query.append("            AND x.pmsched_status   = 'C'       --완료된										");
		query.append("            AND e.eqloc_id  IN (															");
		query.append("                   SELECT eqloc_id														");
		query.append("                                    FROM TAEQLOC											");
		query.append("                                    WHERE comp_no = "+user.getCompNo()+"					");
		query.append("                                    START wITH eqloc_id = "+user.getEqLocId()+"    --조건1 :  현장  eqloc_id    [필터에서 선택]		");
		query.append("                                    CONNECT BY PRIOR eqloc_id = p_eqloc_id				");
		query.append("                                )															");
		query.append("            AND SUBSTR(x.plan_date,0,4) = TO_CHAR(SYSDATE,'YYYY')							");
		query.append("            group by x.pminslist_id														");
		query.append("            )  a																			");
		query.append("group by a.rslt_status																	");
		query.append(") 																						");
		query.append("select  '불합격'       								as title								");
		query.append("        , NVL(ROUND(x.fail/NVL(x.total,1) * 100,3),0)  	as rate									");
		query.append("        , '#E0391E'                				as color								");
		query.append("from t_inspoint x																			");
		query.append("union all																					");
		query.append("select  '합격'        								as title								");
//		query.append("    ,NVL(ROUND(x.pass/NVL(x.total,1) * 100,3),0)   		ngrate									");
		query.append("    ,100 - NVL(ROUND(x.fail/NVL(x.total,1) * 100,3),0)   		ngrate									");
		query.append("    ,'#99BDF1'                  					as color								");
		query.append("from t_inspoint x																			");


		
		return getJdbcTemplate().queryForList(query.toString());
	}

}
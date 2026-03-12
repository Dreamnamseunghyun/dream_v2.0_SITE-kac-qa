package enhance.kac.dashboard.pm.ins.chart.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.dashboard.pm.ins.chart.dao.DbPmInsChartDAO;
import enhance.kac.dashboard.pm.ins.chart.dto.DbPmInsChartDTO;

/**
 * 대시보드 - 성능점검현황
 * @author  js.lee
 * @version $Id$
 * @since   1.0
 * @spring.bean id="dbPmInsChartDAOTarget"
 * @spring.txbn id="dbPmInsChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class DbPmInsChartDAOOraImpl extends BaseJdbcDaoSupportOra implements DbPmInsChartDAO
{
	@Override
	public String[][] findGraphList(DbPmInsChartDTO dbPmInsChartDTO, User user) {
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT																							");
		query.append("      SUM(NVL(a.planP, 0) ) + SUM(NVL(a.planS, 0) ) + SUM(NVL(a.complete, 0))   	PLAN			");
		query.append("      ,SUM(NVL(a.complete, 0))        											COMPLETE		");
		query.append("      ,SUM(NVL(a.planP, 0) ) + SUM(NVL(a.planS, 0) )        						INCOMPLETE		");
		query.append("from (  --|| 일일점검(일상)을 제외한 성능점검																");
		query.append("                SELECT  DECODE(x.pmsched_status, 'P', COUNT(1))  planP  --pmsched_status (P : 계획 + C :계획후 완료 +  S : 계획후 미완료 = 전체계획건 )		");
		query.append("                       ,DECODE(x.pmsched_status, 'S', COUNT(1))  planS							");
		query.append("                       ,DECODE(x.pmsched_status, 'C', COUNT(1))   complete						");
		query.append("                FROM TAPMINSSCHED x																");
		query.append("                    inner join TAPMLST y      on x.comp_no = y.comp_no and x.pm_id=y.pm_id		");
		query.append("                    inner join TAEQUIPMENT  e on x.equip_id = e.equip_id							");
		query.append("                WHERE 1=1																			");
		query.append("                  AND x.comp_no      = "+user.getCompNo()+"										");
        if (!CommonUtil.isNullCheck(user.getEqLocId()))
        {
        	query.append("                  AND e.eqloc_id  IN (																");
        	query.append("                    SELECT eqloc_id																	");
        	query.append("                                        FROM TAEQLOC													");
        	query.append("                                        WHERE comp_no = "+user.getCompNo()+"							");
        	query.append("                                        START wITH eqloc_id = "+user.getEqLocId()+" 					");
        	query.append("                                        CONNECT BY PRIOR eqloc_id = p_eqloc_id						");
        	query.append("                                    )																	");
		}
		query.append("                  AND SUBSTR(x.plan_date,0,4) = TO_CHAR(SYSDATE,'YYYY')							");
		query.append("                AND NVL(y.work_kind,'N') = 'N'		");
		query.append("                AND NVL(y.ordinary_insp,'N') !='Y'		");
		query.append("                AND NVL(x.is_eins,'N') != 'Y'		");
		query.append("                GROUP BY x.pmsched_status		");
		query.append("        ) a		");

		return QueryBuffer.toStringArray(getJdbcTemplate().queryForList(query.toString()));
	}

	@Override
	public List findWoPieList(DbPmInsChartDTO dbPmInsChartDTO, User user) {
		QueryBuffer query = new QueryBuffer();
		
		query.append("with t_ngrate as																				");
		query.append("(																								");
		query.append("select 																						");
		query.append("(																								");
		query.append("SELECT COUNT(*)																				");
		query.append("FROM  (																						");
		query.append("SELECT    																					");
		query.append("         x.wongpoint_id                                                  AS woNgPointId		");
		query.append("FROM TAWONGPOINT x, TAPMINSLIST y, TAPMPOINT z, TAPMLST w, TAEQUIPMENT  e						");
		query.append("WHERE x.comp_no = y.comp_no																	");
		query.append("AND y.comp_no = z.comp_no																		");
		query.append("AND x.pm_point_id = z.pm_point_id																");
		query.append("AND x.pminslist_id = y.pminslist_id															");
		query.append("and y.equip_id = e.equip_id																	");
		query.append("AND y.pm_id = w.pm_id																			");
		query.append("AND  x.comp_no = "+user.getCompNo()+"															");
		query.append("AND y.pmsched_status = 'C'																	");
		query.append("AND x.pm_point_rslt_status = 'BD'   --점검결과 이상												");
		query.append("AND x.pmi_type in ( 'INS', 'RINS', 'DINS', 'PINS')											");
		query.append("AND NVL(W.work_kind, '성능점검') <> 'FUNCINS'   --일반 점검중 이상만 count 하고 성능확인은 별도로 COUNT		");
		query.append("AND SUBSTR(x.actual_date,0,4) = TO_CHAR(SYSDATE,'YYYY')										");
		query.append("AND  e.eqloc_id  IN (																			");
		query.append("                    SELECT eqloc_id															");
		query.append("                                        FROM TAEQLOC											");
		query.append("                                        WHERE comp_no = "+user.getCompNo()+"					");
		query.append("                                        START wITH eqloc_id = "+user.getEqLocId()+"    --조건1 :  현장  eqloc_id    [필터에서 선택]		");
		query.append("                                        CONNECT BY PRIOR eqloc_id = p_eqloc_id				");
		query.append("                                    )															");
		query.append(")																								");
		query.append(") /																							");
		query.append("NVL((select																					");
		query.append("      SUM(a.complete)        								complete					");
		query.append("from (  --|| 일일점검(일상)을 제외한 성능점검															");
		query.append("                SELECT  DECODE(x.pmsched_status, 'P', COUNT(1))  	planP  --pmsched_status (P : 계획 + C :계획후 완료 +  S : 계획후 미완료 = 전체계획건 )		");
		query.append("                       ,DECODE(x.pmsched_status, 'S', COUNT(1))  	planS						");
		query.append("                       ,DECODE(x.pmsched_status, 'C', COUNT(1))   complete					");
		query.append("                FROM TAPMINSSCHED x															");
		query.append("                                inner join TAPMLST y      on x.comp_no = y.comp_no and x.pm_id=y.pm_id		");
		query.append("                                inner join TAEQUIPMENT  e on x.equip_id = e.equip_id			");
		query.append("                WHERE 1=1																		");
		query.append("                  AND x.comp_no      = "+user.getCompNo()+"									");
		query.append("                  AND e.eqloc_id  IN (														");
		query.append("                    SELECT eqloc_id															");
		query.append("                                        FROM TAEQLOC											");
		query.append("                                        WHERE comp_no = "+user.getCompNo()+"					");
		query.append("                                        START wITH eqloc_id = "+user.getEqLocId()+"    --조건1 :  현장  eqloc_id    [필터에서 선택]		");
		query.append("                                        CONNECT BY PRIOR eqloc_id = p_eqloc_id				");
		query.append("                                    )															");
		query.append("                  AND SUBSTR(x.plan_date,0,4) = TO_CHAR(SYSDATE,'YYYY')						");
		query.append("                AND NVL(y.work_kind,'N') = 'N'												");
		query.append("                AND NVL(y.ordinary_insp,'N') !='Y'											");
		query.append("                AND NVL(x.is_eins,'N') != 'Y'													");
		query.append("                GROUP BY x.pmsched_status														");
		query.append("        ) a),1)*100           											as NGRATE			");
		query.append("        from dual																				");
		query.append(")																								");
		query.append("select  '이상'       					as title	");
		query.append("        , ROUND(x.NGRATE,3)   		as rate		");
		query.append("        , '#E0391E'                	as color	");
		query.append("from t_ngrate x									");
		query.append("union all											");
		query.append("select  '정상'        					as title	");
		query.append("    ,ROUND(100-x.NGRATE,3)   			ngrate		");
		query.append("    ,'#99BDF1'                  		as color	");
		query.append("from t_ngrate x									");


		
		return getJdbcTemplate().queryForList(query.toString());
	}

}
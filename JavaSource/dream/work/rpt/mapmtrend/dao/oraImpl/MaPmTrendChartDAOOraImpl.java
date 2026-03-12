package dream.work.rpt.mapmtrend.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.rpt.mapmtrend.dao.MaPmTrendChartDAO;
import dream.work.rpt.mapmtrend.dto.MaPmTrendChartDTO;

/**
 * 예방점검경향분석 DAO
 * @author  kim21017
 * @version $Id: MaPmTrendChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPmTrendChartDAOTarget"
 * @spring.txbn id="maPmTrendChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmTrendChartDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPmTrendChartDAO
{
    /**
     * 예방점검경향분석 find grid
     * @author  kim21017
     * @version $Id: MaPmTrendChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPmTrendChartDTO
     * @return List
     */
    public List findPmList(MaPmTrendChartDTO maPmTrendChartDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT             															    ");
        query.append("      DISTINCT																    ");
        query.append("      ''                                                         AS seqNo         ");
        query.append("      ,x.pm_point_id                                             AS pmPointId 	");
        query.append("      ,x.pm_point_no                                             AS pmPointNo 	");
        query.append("      ,y.pm_no                                                   AS pmNo 	        ");
        query.append("		,(SELECT c.full_desc										");
        query.append("		  FROM TAEQLOC c											");
        query.append("		  WHERE x.comp_no = c.comp_no								");
        query.append("			AND b.eqloc_id = c.eqloc_id) 						   AS eqLocDesc			");
        query.append("		,(SELECT c.full_desc										");
        query.append("		  FROM TAEQCTG c											");
        query.append("		  WHERE x.comp_no = c.comp_no								");
        query.append("			 AND b.eqctg_id = c.eqctg_id) 						   AS eqCtgDesc			");
        query.append("		,b.description		 									   AS equipDesc			");
        query.append("      ,b.equip_id    											   AS equipId  			");
        query.append("		,( SELECT description									                    ");
        query.append("		     FROM TAEQASMB										                    ");
        query.append("			WHERE comp_no = x.comp_no AND eqasmb_id = x.eqasmb_id)||'/'||		    ");
        query.append("		 x.check_point AS asmbPoint												    ");
        query.append("		,x.check_min||' / '||x.check_basis_val||' / '||x.check_max AS checkVal	    ");
        query.append("		,x.check_min 			                                   AS checkMin		");
        query.append("		,x.check_basis_val 		                                   AS checkBasisVal	");
        query.append("		,x.check_max 			                                   AS checkMax		");
        query.append("		,x.uom 																	    ");
        query.append("		,(SELECT description													    ");
        query.append("		    FROM 	 TACDSYSD 														");
        query.append("		   WHERE  list_type = 'AIRPORT_CODE'										");
        query.append("		     AND 	 cdsysd_no = (													");
        query.append("		    SELECT MAX(airport_code) 										        ");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b, TAEQLOC c							    ");
        query.append("			WHERE a.comp_no = b.comp_no											    ");
        query.append("				AND a.equip_id = b.equip_id										    ");
        query.append("				AND b.eqloc_id = c.eqloc_id										    ");
        query.append("				AND a.pm_id = y.pm_id											    ");
        query.append("				AND a.comp_no = y.comp_no										    ");
        query.append("			)) 					AS airportDesc									    ");
        query.append("		,y.description			AS pmDesc										    ");
//        query.append("      ,y.cycle||y.period_type                                    AS cycle      	");
        query.append("       ,(SELECT                                                                               ");
	    query.append("               NVL((SELECT                                                                    ");
	    query.append("                          bb.key_name                                                         ");
	    query.append("                    FROM TALANG bb                                                            ");
	    query.append("                    WHERE 1=1                                                                 ");
	    query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
	    query.append("                    AND   bb.key_type = 'CODESET'			                                    ");
	    query.append("                    AND   bb.key_no = 'CYCLE_TYPE.'||y.cycle 	                                ");
	    query.append("                   ), aa.description)                                                         ");
	    query.append("         FROM  TACDSYSD aa                                                                    ");
	    query.append("         WHERE 1=1                                                                            ");
	    query.append("         AND   aa.is_use = 'Y'                                                                ");
	    query.append("         AND   aa.cdsysd_no = y.cycle                                              		    ");
	    query.append("         AND   aa.list_type = 'CYCLE_TYPE'                                            		");
	    query.append("       )                                                                 	AS cycle     	");
        query.append("      ,y.pm_type                                                 AS pmType        ");
//        query.append("FROM TAPMPOINT x, TAPMLST y													    ");
//        query.append("WHERE x.comp_no = y.comp_no													    ");
//        query.append("  AND x.pm_id = y.pm_id														    ");
        query.append("FROM TAPMPOINT x INNER JOIN TAPMLST y                             ");
        query.append("ON x.comp_no = y.comp_no                                          ");
        query.append(" AND x.pm_id = y.pm_id                                           	");
        query.append("	INNER JOIN TAPMEQUIP a                                          ");
        query.append("	ON y.comp_no = a.comp_no                                        ");
        query.append("	 AND y.pm_id = a.pm_id                                          ");
        query.append("		INNER JOIN TAEQUIPMENT b                                    ");
        query.append("		ON a.comp_no = b.comp_no                                    ");
        query.append("		 AND a.equip_id = b.equip_id                                ");
        query.append("WHERE 1=1        					                                ");
        query.append("  AND y.is_last_version = 'Y'													    ");
        query.append("  AND nvl(y.work_kind,'N') NOT IN ('FUNCINFO')								    ");
        query.append(this.getWhere(maPmTrendChartDTO, user));
//        query.getOrderByQuery("x.pm_point_id", maPmTrendChartDTO.getOrderBy(), maPmTrendChartDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPmTrendChartDTO.getIsLoadMaxCount(), maPmTrendChartDTO.getFirstRow()));
    }
    
    public String  findTotalCount(MaPmTrendChartDTO maPmTrendChartDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT							             ");
    	query.append("		count(1)					             ");
        query.append("FROM TAPMPOINT x INNER JOIN TAPMLST y                             ");
        query.append("ON x.comp_no = y.comp_no                                          ");
        query.append(" AND x.pm_id = y.pm_id                                           	");
        query.append("	INNER JOIN TAPMEQUIP a                                          ");
        query.append("	ON y.comp_no = a.comp_no                                        ");
        query.append("	 AND y.pm_id = a.pm_id                                          ");
        query.append("		INNER JOIN TAEQUIPMENT b                                    ");
        query.append("		ON a.comp_no = b.comp_no                                    ");
        query.append("		 AND a.equip_id = b.equip_id                                ");
        query.append("WHERE 1=1        					                                ");
        query.append("  AND y.is_last_version = 'Y'                  ");
        query.append("  AND nvl(y.work_kind,'N') NOT IN ('FUNCINFO') ");
    	query.append(this.getWhere(maPmTrendChartDTO, user));

    	List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * 예방점검경향분석 find chartwfww
     * @author  kim21017
     * @version $Id: MaPmTrendChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPmTrendChartDTO
     * @return List
     */
    public List findPmChart(MaPmTrendChartDTO maPmTrendChartDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT ROW_NUMBER() OVER(ORDER BY y.end_date) AS ID    			");
        query.append("        ,TO_CHAR(TO_DATE(y.end_date,'yyyymmdd'),'mm/dd') days		");
        query.append("        ,x.result_value cnt                                		");
        query.append("        ,z.check_min minval                                		");
        query.append("        ,z.check_max maxval                                		");
        query.append("FROM TAPMINSPOINT x, TAPMINSLIST y , TAPMPOINT z, TAPMLST w  		");
        query.append("WHERE x.comp_no = y.comp_no                            			");
        query.append("  AND y.comp_no = z.comp_no                            			");
        query.append("  AND x.pminslist_id = y.pminslist_id                            	");
        query.append("  AND x.pm_point_id = z.pm_point_id    							");
        query.append("  AND x.pm_id = w.pm_id				   							");
        query.append("  AND x.PM_POINT_RSLT_STATUS <> 'CG'                     			");
        query.append("  AND y.pmsched_status ='C'										");
        query.getAndNumKeyQuery("y.equip_id", maPmTrendChartDTO.getEquipId());
        query.getAndQuery("z.pm_point_no", maPmTrendChartDTO.getPmPointNo());
        query.getAndQuery("w.pm_no", maPmTrendChartDTO.getPmNo());
        query.getAndDateQuery("y.end_date", maPmTrendChartDTO.getFilterStartDate(), maPmTrendChartDTO.getFilterEndDate());
        query.getAndQuery("x.comp_no", maPmTrendChartDTO.getCompNo());
        query.append("ORDER BY y.end_date							                    ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 예방점검경향분석 find chart(일상점검)
     * @author  nhkim8548
     * @version $Id: MaPmTrendChartDAO.java,v 1.0 2018/10/05 18:28:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   maPmTrendChartDTO
     * @return  List
     */
    public List findDpmChart(MaPmTrendChartDTO maPmTrendChartDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append(" SELECT ROW_NUMBER() OVER(ORDER BY y.end_date)          AS ID    ");
        query.append("      , TO_CHAR(TO_DATE(y.end_date,'yyyymmdd'),'mm/dd') || '(' || y.work_number || ')' AS days  ");
        query.append("      , x.result_value cnt                                       ");
        query.append("      , z.check_min minval                                       ");
        query.append("      , z.check_max maxval                                       ");
        query.append("   FROM TAPMINSDPOINT x, TAPMINSDLIST y , TAPMPOINT z, TAPMLST w ");
        query.append("  WHERE x.comp_no = y.comp_no                                    ");
        query.append("    AND y.comp_no = z.comp_no                                    ");
        query.append("    AND x.pminsdlist_id = y.pminsdlist_id                        ");
        query.append("    AND x.pm_point_id = z.pm_point_id                            ");
        query.append("    AND x.pm_id = w.pm_id                                        ");
        query.append("    AND y.pmsched_status ='C'                                    ");
       
        query.getAndNumKeyQuery("y.equip_id", maPmTrendChartDTO.getEquipId());
        query.getAndQuery("z.pm_point_no", maPmTrendChartDTO.getPmPointNo());
        query.getAndQuery("w.pm_no", maPmTrendChartDTO.getPmNo());
        query.getAndDateQuery("y.end_date", maPmTrendChartDTO.getFilterStartDate(), maPmTrendChartDTO.getFilterEndDate());
        query.getAndQuery("x.comp_no", maPmTrendChartDTO.getCompNo());
        query.append("ORDER BY y.end_date, y.work_number                                ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaPmTrendChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPmTrendChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPmTrendChartDTO maPmTrendChartDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", maPmTrendChartDTO.getCompNo());
        query.getAndQuery("x.check_type", "VAL");
        query.getCodeLikeQuery("x.pm_point_no", "x.check_point", maPmTrendChartDTO.getPmPointNo(), maPmTrendChartDTO.getFilterStwrkPointDesc());
        
        query.append("AND EXISTS (SELECT 1 		");
        query.append("            FROM   TAPMEQUIP z INNER JOIN TAEQUIPMENT c ON z.equip_id = c.equip_id		");
        query.append("            WHERE  z.pm_id = y.pm_id		");
        query.getCodeLikeQuery("c.equip_id", "c.description", maPmTrendChartDTO.getFilterEquipId(), maPmTrendChartDTO.getFilterEquipDesc());
        query.getEqLocLevelQuery("c.eqloc_id", maPmTrendChartDTO.getFilterEqLocId(), maPmTrendChartDTO.getFilterEqLocDesc(), maPmTrendChartDTO.getCompNo());
        query.getEqCtgLevelQuery("c.eqctg_id", maPmTrendChartDTO.getFilterEqCtgId(), maPmTrendChartDTO.getFilterEqCtgDesc(), maPmTrendChartDTO.getCompNo());
        query.getSysCdQuery("c.plf_type", maPmTrendChartDTO.getFilterPlfTypeId(), maPmTrendChartDTO.getFilterPlfTypeDesc(), "PLF_TYPE", maPmTrendChartDTO.getCompNo(),user.getLangId());
        query.getLikeQuery("c.is_law_eq", maPmTrendChartDTO.getFilterIsLawEq());
        query.getLikeQuery("c.maker", maPmTrendChartDTO.getFilterMaker());
        query.getLikeQuery("c.model_no", maPmTrendChartDTO.getFilterModelNo());
        query.getCodeLikeQuery("c.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = main_mng_id AND a.comp_no='"+maPmTrendChartDTO.getCompNo()+"')", 
        		maPmTrendChartDTO.getFilterMainMngId(), maPmTrendChartDTO.getFilterMainMngName());
        query.getCodeLikeQuery("c.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = sub_mng_id AND a.comp_no='"+maPmTrendChartDTO.getCompNo()+"')", 
        		maPmTrendChartDTO.getFilterSubMngId(), maPmTrendChartDTO.getFilterSubMngName());
        query.append("            )		");

        // 점검항목명
        query.getLikeQuery("x.check_point", maPmTrendChartDTO.getFilterCheckPoint());
        //작업종류
        query.getCodeLikeQuery("y.wo_type", "SFACODE_TO_DESC(y.wo_type,'WO_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')", maPmTrendChartDTO.getFilterWoTypeId(), maPmTrendChartDTO.getFilterWoTypeDesc());
        //작업종류
        query.getCodeLikeQuery("y.pm_type", "SFACODE_TO_DESC(y.pm_type,y.wo_type||'_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')", maPmTrendChartDTO.getFilterPmTypeId(), maPmTrendChartDTO.getFilterPmTypeDesc());
        //작업분류
        query.getCodeLikeQuery("(SELECT work_kind FROM TAPMLST WHERE y.pm_id=pm_id)", "SFACODE_TO_DESC((SELECT work_kind FROM TAPMLST WHERE y.pm_id=pm_id),'WORK_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')", maPmTrendChartDTO.getFilterWorkKindId(), maPmTrendChartDTO.getFilterWorkKindDesc());
        
        query.getDeptLevelQuery("y.dept_id", maPmTrendChartDTO.getFilterDeptId(),maPmTrendChartDTO.getFilterDeptDesc(), maPmTrendChartDTO.getCompNo());
        // 주기
        query.getAndQuery("y.cycle", maPmTrendChartDTO.getFilterCycle());
        // 주기타입
        query.getAndQuery("y.period_type", maPmTrendChartDTO.getFilterPeriodType());
        
        return query.toString();
    }
    
}
package dream.work.cal.pmyear.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.work.cal.pmyear.dao.MaWoYearSchedListDAO;
import dream.work.cal.pmyear.dto.MaWoYearSchedCommonDTO;

/**
 * 연간작업일정 - 목록 dao
 * @author  kim21017
 * @version $Id: MaWoYearSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoYearSchedListDAOTarget"
 * @spring.txbn id="maWoYearSchedListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoYearSchedListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoYearSchedListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoYearSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoYearSchedCommonDTO
     * @return List
     */
    public List findSchedList(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO,User user)
    {
    	String yyyymm      = maWoYearSchedCommonDTO.getYyyymm();
        String compNo      = maWoYearSchedCommonDTO.getCompNo();
        String deptId      = maWoYearSchedCommonDTO.getDeptId();
        String deptDesc    = maWoYearSchedCommonDTO.getDeptDesc();
    	String type        = maWoYearSchedCommonDTO.getSchedType();
        String eqLocId     = maWoYearSchedCommonDTO.getEqLocId();
        String eqLocDesc   = maWoYearSchedCommonDTO.getEqLocDesc();
        String eqCtgId     = maWoYearSchedCommonDTO.getEqCtgId();
        String eqCtgDesc   = maWoYearSchedCommonDTO.getEqCtgDesc();
        String eqCtgTypeId     = maWoYearSchedCommonDTO.getEqCtgTypeId();
        String eqCtgTypeDesc   = maWoYearSchedCommonDTO.getEqCtgTypeDesc();
        String mainMngId   = maWoYearSchedCommonDTO.getMainMngId();
        String mainMngName = maWoYearSchedCommonDTO.getMainMngName();
        String subMngId    = maWoYearSchedCommonDTO.getSubMngId();
        String subMngName  = maWoYearSchedCommonDTO.getSubMngName();
        String isLawEq     = maWoYearSchedCommonDTO.getIsLawEq();
        String plfTypeId   = maWoYearSchedCommonDTO.getPlfTypeId();
        String plfTypeDesc = maWoYearSchedCommonDTO.getPlfTypeDesc();
        String woTypeId    = maWoYearSchedCommonDTO.getWoTypeId();
        String woTypeDesc  = maWoYearSchedCommonDTO.getWoTypeDesc();
        String pmTypeId    = maWoYearSchedCommonDTO.getPmTypeId();
        String pmTypeDesc  = maWoYearSchedCommonDTO.getPmTypeDesc();
        String wkCtrId     = maWoYearSchedCommonDTO.getWkCtrId();
        String wkCtrDesc   = maWoYearSchedCommonDTO.getWkCtrDesc();
        String equipId     = maWoYearSchedCommonDTO.getEquipId();
        String equipDesc   = maWoYearSchedCommonDTO.getEquipDesc();
        String pmNo        = maWoYearSchedCommonDTO.getPmNo();
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.append("SELECT                   															");
        query.append("       '' seqNo,																	");
        query.append("		 '' isDelCheck,																");
        query.append("       x.pmsched_id pmSchedId,      												");
        query.append("       x.pmsched_id id,                                                           ");
        query.getDate("x.plan_date", "planDate");
        query.append(",																					");
//        query.getDate("x.sched_date", "schedDate");
//        query.append(",																					");
        query.getDate("x.actual_date", "completeDate");
        query.append(",																					");
        query.append("       x.sched_date schedDate,                                                              ");
        query.append("       y.pm_no pmNo,        														");
        query.append("       dbo.SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') pmSchedStatus,	");
        query.append("       y.description pmDesc,														");
        query.append("		STUFF((SELECT ',' + (CASE b.eqctg_type WHEN 'MD' THEN '('+b.old_eq_no+')'+b.description ELSE b.description END)									");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b											");
        query.append("			WHERE a.comp_no = b.comp_no												");
        query.append("				AND a.equip_id = b.equip_id											");
        query.append("				AND a.pm_id = y.pm_id												");
        query.append("				AND a.comp_no = y.comp_no											");
        query.append("			FOR XML PATH('')), 1, 1, '') AS equipDesc,								");
        query.append("       (SELECT description														");
        query.append("          FROM TADEPT																");
        query.append("         WHERE comp_no = y.comp_no												");
        query.append("           AND dept_id = y.dept_id) deptDesc,										");
        query.append("		 (SELECT description														");
        query.append("		  FROM TAWKCTR																");
        query.append("		  WHERE comp_no = y.comp_no													");
        query.append("		  AND wkctr_id = y.wkctr_id) 					wkCtrDesc,					");
        query.append("       dbo.SFACODE_TO_DESC(y.pm_type,y.wo_type+'_TYPE','SYS','','"+user.getLangId()+"') pmTypeDesc,			");
        query.append("       y.pm_type 									 pmType,						");
        query.append("       dbo.SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"') scheduleTypeDesc,	");
        query.append("       CONVERT(NVARCHAR, y.cycle)+y.period_type cycle,												");
        query.append("       y.USAGE USAGE,                                                             ");
        query.append("       (SELECT wo_status                                                          ");
        query.append("          FROM TAWORKORDER                                                        ");
        query.append("         WHERE comp_no = x.comp_no                                                ");
        query.append("           AND wkor_id = x.wkor_id) woStatus,                                     ");
        query.append("        x.pmsched_status pmStatusCode,                                            ");
        query.append("        y.pm_id pmId,                                                             ");
        query.append("       (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type+'_TYPE') param,  ");
        query.append("		(SELECT (SELECT b.param1 FROM TACDSYSD b WHERE b.list_type=a.wo_type+'_TYPE' AND b.cdsysd_no= a.pm_type)	");
        query.append("		FROM TAWORKORDER a															");
        query.append("		WHERE a.comp_no = x.comp_no													");
        query.append("		AND a.wkor_id = x.wkor_id	)										woparam,");
        query.append("       x.wkor_id wkorId                                                           ");
        query.append("	FROM TAPMSCHED x, TAPMLST y														");
        query.append("	WHERE x.comp_no  = y.comp_no													");
        query.append("	  AND x.pm_id    = y.pm_id														");
        query.append(this.getWhere(yyyymm,type,compNo,deptId,deptDesc, eqLocId, eqLocDesc
        		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
        		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId, equipDesc,pmNo,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc,user));
        if("S".equals(type)){
        	query.append("  AND x.wkor_id IN (SELECT wkor_id												");
        	query.append("		   FROM TAWORKORDER															");
        	query.append("		  WHERE comp_no = x.comp_no													");
        	//작업종류
        	query.getSysCdQuery("wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo,user.getLangId());
        	query.append("			)																		");
        }
        if("C".equals(type)){
        	query.append("AND (SELECT wo_status																");
        	query.append("		   FROM TAWORKORDER															");
        	query.append("		  WHERE comp_no = x.comp_no													");
        	//작업종류
        	query.getSysCdQuery("wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo,user.getLangId());
        	query.append("			AND wkor_id = x.wkor_id) = 'C'											");
        }
//        query.append("ORDER by x.sched_date, y.description       										");
        query.getOrderByQuery("x.sched_date, y.description", maWoYearSchedCommonDTO.getOrderBy(), maWoYearSchedCommonDTO.getDirection());
        
//        return getJdbcTemplate().queryForList(query.toString());
        return getJdbcTemplate().queryForList(query.toString(maWoYearSchedCommonDTO.getIsLoadMaxCount(), maWoYearSchedCommonDTO.getFirstRow()));

    }
    
    /**
     * find Schedule
     * @author  kim21017
     * @version $Id: MaWoYearSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoYearSchedCommonDTO
     * @return List
     */
    public String[][] findSchedule(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String yyyy        = maWoYearSchedCommonDTO.getFilterYear().substring(0, 4);
        String compNo      = maWoYearSchedCommonDTO.getCompNo();
        String deptId      = maWoYearSchedCommonDTO.getFilterDeptId();
        String deptDesc    = maWoYearSchedCommonDTO.getFilterDeptDesc();
        String eqLocId     = maWoYearSchedCommonDTO.getFilterEqLocId();
        String eqLocDesc   = maWoYearSchedCommonDTO.getFilterEqLocDesc();
        String eqCtgId     = maWoYearSchedCommonDTO.getFilterEqCtgId();
        String eqCtgDesc   = maWoYearSchedCommonDTO.getFilterEqCtgDesc();
        String eqCtgTypeId     = maWoYearSchedCommonDTO.getFilterEqCtgTypeId();
        String eqCtgTypeDesc   = maWoYearSchedCommonDTO.getFilterEqCtgTypeDesc();
        String mainMngId   = maWoYearSchedCommonDTO.getFilterMainMngId();
        String mainMngName = maWoYearSchedCommonDTO.getFilterMainMngName();
        String subMngId    = maWoYearSchedCommonDTO.getFilterSubMngId();
        String subMngName  = maWoYearSchedCommonDTO.getFilterSubMngName();
        String isLawEq     = maWoYearSchedCommonDTO.getFilterIsLawEq();
        String plfTypeId   = maWoYearSchedCommonDTO.getFilterPlfTypeId();
        String plfTypeDesc = maWoYearSchedCommonDTO.getFilterPlfTypeDesc();
        String woTypeId    = maWoYearSchedCommonDTO.getFilterWoTypeId();
        String woTypeDesc  = maWoYearSchedCommonDTO.getFilterWoTypeDesc();
        String pmTypeId    = maWoYearSchedCommonDTO.getFilterPmTypeId();
        String pmTypeDesc  = maWoYearSchedCommonDTO.getFilterPmTypeDesc();
        String wkCtrId     = maWoYearSchedCommonDTO.getFilterWkCtrId();
        String wkCtrDesc   = maWoYearSchedCommonDTO.getFilterWkCtrDesc();
        String equipId     = maWoYearSchedCommonDTO.getFilterEquipId();
        String equipDesc   = maWoYearSchedCommonDTO.getFilterEquipDesc();
        String pmNo       = maWoYearSchedCommonDTO.getFilterPmNo();
        
        String planned   = "P";
        String scheduled = "S";
        String completed = "C";
        
        query.append("SELECT yyyymm,											");
    	query.append("		 sum(CASE pmSchedStatus WHEN 'P' THEN cnt END) P,	");
    	query.append("		 sum(CASE pmSchedStatus WHEN 'S' THEN cnt END) S,	");
    	query.append("		 sum(CASE pmSchedStatus WHEN 'C' THEN cnt END) C	");
    	query.append("FROM (													");
        for (int i = 1; i <= 13; i++) {
        	String index = i+"";
        	if(i<10)index = "0"+index;
        	
        	String yyyymm = yyyy+index;
        	
        	if(i!=1)query.append("UNION ALL");
        	
        	query.append("SELECT '"+yyyymm+"' 			yyyymm,								");
        	query.append("		 '"+planned+"'			pmSchedStatus,						");
        	query.append("		 count(1)				cnt									");
            query.append("FROM TAPMSCHED x, TAPMLST y										");
            query.append("WHERE x.comp_no  = y.comp_no										");
            query.append("  AND x.pm_id    = y.pm_id										");
            query.append(this.getWhere(yyyymm,planned,compNo,deptId,deptDesc, eqLocId, eqLocDesc
            		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
            		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId, equipDesc,pmNo,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc,user));
            query.append("UNION ALL															");
            query.append("SELECT '"+yyyymm+"' 			yyyymm,								");
        	query.append("		 '"+scheduled+"'		pmSchedStatus,						");
        	query.append("		 count(1)				cnt									");
            query.append("FROM TAPMSCHED x, TAPMLST y										");
            query.append("WHERE x.comp_no  = y.comp_no										");
            query.append("  AND x.pm_id    = y.pm_id										");
        	query.append("  AND x.wkor_id IN (SELECT wkor_id								");
        	query.append("		   FROM TAWORKORDER											");
        	query.append("		  WHERE comp_no = x.comp_no									");
        	query.append("			)														");
            query.append(this.getWhere(yyyymm,scheduled,compNo,deptId,deptDesc, eqLocId, eqLocDesc
            		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
            		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId, equipDesc,pmNo,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc,user));
            query.append("UNION ALL															");
            query.append("SELECT '"+yyyymm+"' 			yyyymm,								");
        	query.append("		 '"+completed+"'		pmSchedStatus,						");
        	query.append("		 count(1)				cnt									");
            query.append("FROM TAPMSCHED x, TAPMLST y										");
            query.append("WHERE x.comp_no  = y.comp_no										");
            query.append("  AND x.pm_id    = y.pm_id										");
        	query.append("  AND (SELECT wo_status											");
        	query.append("		   FROM TAWORKORDER											");
        	query.append("		  WHERE comp_no = x.comp_no									");
        	//작업종류
        	query.append("			AND wkor_id = x.wkor_id) = 'C'							");
            query.append(this.getWhere(yyyymm,completed,compNo,deptId,deptDesc, eqLocId, eqLocDesc
            		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
            		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId, equipDesc,pmNo,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc,user));
		}
        query.append(") 						");
        query.append("GROUP BY yyyymm			");
        query.append("ORDER BY yyyymm			");
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.toStringArray(resultList);
    }
    
    public List findSchedule2(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO,User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        String yyyy        = maWoYearSchedCommonDTO.getFilterYear().substring(0, 4);
        String compNo      = maWoYearSchedCommonDTO.getCompNo();
        String deptId      = maWoYearSchedCommonDTO.getFilterDeptId();
        String deptDesc    = maWoYearSchedCommonDTO.getFilterDeptDesc();
        String eqLocId     = maWoYearSchedCommonDTO.getFilterEqLocId();
        String eqLocDesc   = maWoYearSchedCommonDTO.getFilterEqLocDesc();
        String eqCtgId     = maWoYearSchedCommonDTO.getFilterEqCtgId();
        String eqCtgDesc   = maWoYearSchedCommonDTO.getFilterEqCtgDesc();
        String eqCtgTypeId     = maWoYearSchedCommonDTO.getFilterEqCtgTypeId();
        String eqCtgTypeDesc   = maWoYearSchedCommonDTO.getFilterEqCtgTypeDesc();
        String mainMngId   = maWoYearSchedCommonDTO.getFilterMainMngId();
        String mainMngName = maWoYearSchedCommonDTO.getFilterMainMngName();
        String subMngId    = maWoYearSchedCommonDTO.getFilterSubMngId();
        String subMngName  = maWoYearSchedCommonDTO.getFilterSubMngName();
        String isLawEq     = maWoYearSchedCommonDTO.getFilterIsLawEq();
        String plfTypeId   = maWoYearSchedCommonDTO.getFilterPlfTypeId();
        String plfTypeDesc = maWoYearSchedCommonDTO.getFilterPlfTypeDesc();
        String woTypeId    = maWoYearSchedCommonDTO.getFilterWoTypeId();
        String woTypeDesc  = maWoYearSchedCommonDTO.getFilterWoTypeDesc();
        String pmTypeId    = maWoYearSchedCommonDTO.getFilterPmTypeId();
        String pmTypeDesc  = maWoYearSchedCommonDTO.getFilterPmTypeDesc();
        String wkCtrId     = maWoYearSchedCommonDTO.getFilterWkCtrId();
        String wkCtrDesc   = maWoYearSchedCommonDTO.getFilterWkCtrDesc();
        String equipId     = maWoYearSchedCommonDTO.getFilterEquipId();
        String equipDesc   = maWoYearSchedCommonDTO.getFilterEquipDesc();
        String pmNo       = maWoYearSchedCommonDTO.getFilterPmNo();
        
        query.append("SELECT 		");
        query.append("        b.code,      ");
        query.append("        ISNULL(a.d01,0) m01,      ");
        query.append("        ISNULL(a.d02,0) m02,      ");
        query.append("        ISNULL(a.d03,0) m03,      ");
        query.append("        ISNULL(a.d04,0) m04,      ");
        query.append("        ISNULL(a.d05,0) m05,      ");
        query.append("        ISNULL(a.d06,0) m06,      ");
        query.append("        ISNULL(a.d07,0) m07,      ");
        query.append("        ISNULL(a.d08,0) m08,      ");
        query.append("        ISNULL(a.d09,0) m09,      ");
        query.append("        ISNULL(a.d10,0) m10,     ");
        query.append("        ISNULL(a.d11,0) m11,      ");
        query.append("        ISNULL(a.d12,0) m12,      ");
        query.append("        ISNULL(a.d13,0) m13      ");
        query.append("FROM (     ");
        query.append("SELECT      ");
//        query.append("         x.pmsched_status                               ");
        query.append("         CASE grouping_id(x.pmsched_status) WHEN '1' THEN 'P' ELSE 			");
        query.append("         (CASE x.pmsched_status WHEN 'P' THEN 'X' ELSE x.pmsched_status END) END pmsched_status		");
        query.append("         ,COUNT(CASE SUBSTRING(x.plan_date,5,2) WHEN '01' THEN 1 END) d01     ");
        query.append("         ,COUNT(CASE SUBSTRING(x.plan_date,5,2) WHEN '02' THEN 1 END) d02     ");
        query.append("         ,COUNT(CASE SUBSTRING(x.plan_date,5,2) WHEN '03' THEN 1 END) d03     ");
        query.append("         ,COUNT(CASE SUBSTRING(x.plan_date,5,2) WHEN '04' THEN 1 END) d04     ");
        query.append("         ,COUNT(CASE SUBSTRING(x.plan_date,5,2) WHEN '05' THEN 1 END) d05     ");
        query.append("         ,COUNT(CASE SUBSTRING(x.plan_date,5,2) WHEN '06' THEN 1 END) d06     ");
        query.append("         ,COUNT(CASE SUBSTRING(x.plan_date,5,2) WHEN '07' THEN 1 END) d07     ");
        query.append("         ,COUNT(CASE SUBSTRING(x.plan_date,5,2) WHEN '08' THEN 1 END) d08     ");
        query.append("         ,COUNT(CASE SUBSTRING(x.plan_date,5,2) WHEN '09' THEN 1 END) d09     ");
        query.append("         ,COUNT(CASE SUBSTRING(x.plan_date,5,2) WHEN '10' THEN 1 END) d10     ");
        query.append("         ,COUNT(CASE SUBSTRING(x.plan_date,5,2) WHEN '11' THEN 1 END) d11     ");
        query.append("         ,COUNT(CASE SUBSTRING(x.plan_date,5,2) WHEN '12' THEN 1 END) d12     ");
        query.append("         ,COuNT(1) d13                   ");
        query.append("FROM TAPMSCHED x, TAPMLST y                                             ");
        query.append("WHERE x.comp_no  = y.comp_no                                             ");
        query.append("  AND x.pm_id    = y.pm_id                                             ");
      //query.append("  AND SUBSTRING(x.plan_date,0,4) = '2016'                     ");
        query.append(this.getWhere2(yyyy, compNo,deptId,deptDesc, eqLocId, eqLocDesc
        		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
        		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId, equipDesc,pmNo,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc,user));
        query.append("  group by rollup(x.pmsched_status) ) a RIGHT OUTER JOIN (SELECT                                                    ");
        query.append("       x.CDSYSD_NO            code,                     ");
        query.append("       ISNULL((SELECT aa.key_name							");
        query.append("            FROM TALANG aa								");
        query.append("            WHERE  lang = '"+user.getLangId()+"'		");
        query.append("            AND x.key_type = aa.key_type					");
        query.append("            AND x.key_no = aa.key_no), x.description)		");
        query.append("       codeDesc,										");
        query.append("       ord_no                                   ");
        query.append("FROM   TACDSYSD x         ");
        query.append("WHERE list_type ='PMSCHED_STATUS') b     ");
        query.append("ON a.pmsched_status = b.code     ");
        query.append("WHERE 1=1     ");
        query.append("ORDER by b.ord_no		");

        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaWoYearSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param yyyymm
     * @param status
     * @param compNo
     * @param deptId
     * @param deptDesc
     * @return
     * @throws Exception
     */
    private String getWhere(String yyyymm, String status, String compNo, String deptId, String deptDesc,
    		String eqLocId, String eqLocDesc, String eqCtgId, String eqCtgDesc, String mainMngId, String mainMngName,
    		String subMngId, String subMngName,String plfTypeId, String plfTypeDesc, String isLawEq,String woTypeId, String woTypeDesc,String pmTypeId, String pmTypeDesc
    		,String equipId, String equipDesc, String pmNo, String wkCtrId, String wkCtrDesc, String eqCtgTypeId, String eqCtgTypeDesc,User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        if(yyyymm.substring(4, yyyymm.length()).equals("13")){
        	query.append("  AND SUBSTRING(x.plan_date,1,4) = '"+yyyymm.substring(0, 4)+"'				");
        }else{
        	query.append("  AND SUBSTRING(x.plan_date,1,6) = '"+yyyymm+"'				");
        }
        
        if(!"P".equals(status))
    	query.append("  AND x.pmsched_status 		= '"+status+"'				");
        
    	query.append("  AND x.comp_no 				= '"+compNo+"'				");
//    	query.append("  AND y.is_active = 'Y'									");
    	//법정설비여부
        if(!"".equals(isLawEq)){
        	query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getLikeQuery("b.is_law_eq", isLawEq);
            query.append("									)					");
        }
    	//pmNo
    	query.getAndQuery("y.pm_no", pmNo);
    	//부서
    	query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//위치
    	if(!"".equals(eqLocId)||!"".equals(eqLocDesc)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqLocLevelQuery("b.eqloc_id", eqLocId, eqLocDesc, compNo);
            query.append("									)					");
        }
    	//종류
    	if(!"".equals(eqCtgId)||!"".equals(eqCtgDesc)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqCtgLevelQuery("b.eqctg_id", eqCtgId, eqCtgDesc, compNo);
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(mainMngId)||!"".equals(mainMngName)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')", 
        			mainMngId, mainMngName);
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(subMngId)||!"".equals(subMngName)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')", 
        			subMngId, subMngName);
            query.append("									)					");
        }
    	//설비
    	if(!"".equals(equipId)||!"".equals(equipDesc)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.equip_id", "b.description+b.item_no", 
        			equipId, equipDesc);
            query.append("									)					");
        }
    	//내/외자 구분
    	if(!"".equals(plfTypeId)||!"".equals(plfTypeDesc)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.plf_type", plfTypeId, plfTypeDesc, "PLF_TYPE", compNo,user.getLangId());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
            query.append("									)					");
        }
    	query.getSysCdQuery("y.wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo,user.getLangId());
    	//작업형태
    	query.getSysCdQuery("y.pm_type", pmTypeId, pmTypeDesc, "y.wo_type+_TYPE", compNo,user.getLangId());
    	//작업그룹
    	query.getWkCtrLevelQuery("y.wkctr_id", wkCtrId, wkCtrDesc, compNo);
        
        return query.toString();
    }
    
    private String getWhere2(String yyyymm,String compNo, String deptId, String deptDesc,
    		String eqLocId, String eqLocDesc, String eqCtgId, String eqCtgDesc, String mainMngId, String mainMngName,
    		String subMngId, String subMngName,String plfTypeId, String plfTypeDesc, String isLawEq,String woTypeId, String woTypeDesc,String pmTypeId, String pmTypeDesc
    		,String equipId, String equipDesc, String pmNo, String wkCtrId, String wkCtrDesc, String eqCtgTypeId, String eqCtgTypeDesc,User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndQuery("SUBSTRING(x.plan_date,1,4)", yyyymm);
    	query.append("  AND x.comp_no 				= '"+compNo+"'				");
//    	query.append("  AND y.is_active = 'Y'									");
    	//법정설비여부
        if(!"".equals(isLawEq)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getAndQuery("is_law_eq", isLawEq);
        	query.append("									))					");
        }
    	//pmNo
    	query.getAndQuery("y.pm_no", pmNo);
    	//부서
    	query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//위치
    	if(!"".equals(eqLocId)||!"".equals(eqLocDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqloc_id", eqLocId, eqLocDesc, compNo);
        	query.append("									))					");
        }
    	//종류
    	if(!"".equals(eqCtgId)||!"".equals(eqCtgDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqCtgLevelQuery("eqctg_id", eqCtgId, eqCtgDesc, compNo); 
        	query.append("									))					");
        }
    	//담당자(정)
    	if(!"".equals(mainMngId)||!"".equals(mainMngName)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("main_mng_id", 
        			"(SELECT emp_name FROM TAEMP WHERE emp_id = main_mng_id AND comp_no = '"+compNo+"')", mainMngId, mainMngName);
        	query.append("									))					");
        }
    	//담당자(부)
    	if(!"".equals(subMngId)||!"".equals(subMngName)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("sub_mng_id", 
        			"(SELECT emp_name FROM TAEMP WHERE emp_id = sub_mng_id AND comp_no = '"+compNo+"')", subMngId, subMngName);
        	query.append("									))					");
        }
    	//설비
    	if(!"".equals(equipId)||!"".equals(equipDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("equip_id", 
        			"description+item_no", equipId, equipDesc);
        	query.append("									))					");
        }
    	//내/외자 구분
    	if(!"".equals(plfTypeId)||!"".equals(plfTypeDesc)){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("plf_type", plfTypeId, plfTypeDesc, "PLF_TYPE", compNo,user.getLangId());
        	query.append("									))					");
        }

    	//설비유형
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
    		query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
    		query.append("				WHERE equip_id IN (SELECT equip_id		");
    		query.append("									FROM TAEQUIPMENT	");
    		query.append("									WHERE 1=1			");
    		query.getSysCdQuery("eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
    		query.append("									))					");
    	}
    	//작업형태
    	query.getSysCdQuery("y.pm_type", pmTypeId, pmTypeDesc, "y.wo_type+'_TYPE'", compNo,user.getLangId());
    	query.getSysCdQuery("y.wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo,user.getLangId());
    	//작업그룹
    	query.getWkCtrLevelQuery("y.wkctr_id", wkCtrId, wkCtrDesc, compNo);
        
        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoYearSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSched(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	String pmSchedId = id;
    	
    	query.append("DELETE FROM TAPMSCHED					");
    	query.append("WHERE pmsched_id = '"+pmSchedId+"'	");
    	query.append("  AND comp_no    = '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }

    public String findTotalCount(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO,User user)
    {
        String yyyymm      = maWoYearSchedCommonDTO.getYyyymm();
        String compNo      = maWoYearSchedCommonDTO.getCompNo();
        String deptId      = maWoYearSchedCommonDTO.getDeptId();
        String deptDesc    = maWoYearSchedCommonDTO.getDeptDesc();
        String type        = maWoYearSchedCommonDTO.getSchedType();
        String eqLocId     = maWoYearSchedCommonDTO.getEqLocId();
        String eqLocDesc   = maWoYearSchedCommonDTO.getEqLocDesc();
        String eqCtgId     = maWoYearSchedCommonDTO.getEqCtgId();
        String eqCtgDesc   = maWoYearSchedCommonDTO.getEqCtgDesc();
        String eqCtgTypeId     = maWoYearSchedCommonDTO.getEqCtgTypeId();
        String eqCtgTypeDesc   = maWoYearSchedCommonDTO.getEqCtgTypeDesc();
        String mainMngId   = maWoYearSchedCommonDTO.getMainMngId();
        String mainMngName = maWoYearSchedCommonDTO.getMainMngName();
        String subMngId    = maWoYearSchedCommonDTO.getSubMngId();
        String subMngName  = maWoYearSchedCommonDTO.getSubMngName();
        String isLawEq     = maWoYearSchedCommonDTO.getIsLawEq();
        String plfTypeId   = maWoYearSchedCommonDTO.getPlfTypeId();
        String plfTypeDesc = maWoYearSchedCommonDTO.getPlfTypeDesc();
        String woTypeId    = maWoYearSchedCommonDTO.getWoTypeId();
        String woTypeDesc  = maWoYearSchedCommonDTO.getWoTypeDesc();
        String pmTypeId    = maWoYearSchedCommonDTO.getPmTypeId();
        String pmTypeDesc  = maWoYearSchedCommonDTO.getPmTypeDesc();
        String wkCtrId     = maWoYearSchedCommonDTO.getWkCtrId();
        String wkCtrDesc   = maWoYearSchedCommonDTO.getWkCtrDesc();
        String equipId     = maWoYearSchedCommonDTO.getEquipId();
        String equipDesc   = maWoYearSchedCommonDTO.getEquipDesc();
        String pmNo        = maWoYearSchedCommonDTO.getPmNo();
        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.append("SELECT                                                                            ");
        query.append("       COUNT(1)                                                                   ");
        query.append("  FROM TAPMSCHED x, TAPMLST y                                                     ");
        query.append("  WHERE x.comp_no  = y.comp_no                                                    ");
        query.append("    AND x.pm_id    = y.pm_id                                                      ");
        query.append(this.getWhere(yyyymm,type,compNo,deptId,deptDesc, eqLocId, eqLocDesc
                ,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
                ,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId, equipDesc,pmNo,wkCtrId,wkCtrDesc,eqCtgTypeId,eqCtgTypeDesc,user));
        if("S".equals(type)){
            query.append("  AND x.wkor_id IN (SELECT wkor_id                                                ");
            query.append("         FROM TAWORKORDER                                                         ");
            query.append("        WHERE comp_no = x.comp_no                                                 ");
            //작업종류
            query.getSysCdQuery("wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo,user.getLangId());
            query.append("          )                                                                       ");
        }
        if("C".equals(type)){
            query.append("AND (SELECT wo_status                                                             ");
            query.append("         FROM TAWORKORDER                                                         ");
            query.append("        WHERE comp_no = x.comp_no                                                 ");
            //작업종류
            query.getSysCdQuery("wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo,user.getLangId());
            query.append("          AND wkor_id = x.wkor_id) = 'C'                                          ");
        }

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.listToString(resultList);
    }
}
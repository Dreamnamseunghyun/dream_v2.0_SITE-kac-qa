package dream.work.cal.pmrinsyear.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.cal.pmrinsyear.dao.WorkCalPmRInsYearListDAO;
import dream.work.cal.pmrinsyear.dto.WorkCalPmRInsYearCommonDTO;

/**
 * 연간작업일정 - 목록 dao
 * @author  kim21017
 * @version $Id: WorkCalPmRInsYearListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmRInsYearListDAOTarget"
 * @spring.txbn id="workCalPmRInsYearListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkCalPmRInsYearListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkCalPmRInsYearListDAO
{
	
	/**
     * find Schedule
     * @author  kim21017
     * @version $Id: WorkCalPmRInsYearListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsYearCommonDTO
     * @return List
     */
    public List findTotalCountByMonthly(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        String yyyy        = workCalPmRInsYearCommonDTO.getFilterYear();
        
        query.append("select                                                                                           ");
        query.append("    b.cdsysd_no as code                                                                          ");
        query.append("    ,nvl(m01,0)  as m01                                                                          ");
        query.append("    ,nvl(m02,0)  as m02                                                                          ");
        query.append("    ,nvl(m03,0)  as m03                                                                          ");
        query.append("    ,nvl(m04,0)  as m04                                                                          ");
        query.append("    ,nvl(m05,0)  as m05                                                                          ");
        query.append("    ,nvl(m06,0)  as m06                                                                          ");
        query.append("    ,nvl(m07,0)  as m07                                                                          ");
        query.append("    ,nvl(m08,0)  as m08                                                                          ");
        query.append("    ,nvl(m09,0)  as m09                                                                          ");
        query.append("    ,nvl(m10,0)  as m10                                                                          ");
        query.append("    ,nvl(m11,0)  as m11                                                                          ");
        query.append("    ,nvl(m12,0)  as m12                                                                          ");
        query.append("    ,nvl(m13,0)  as m13                                                                          ");
        query.append("from (                                                                                          ");
        query.append("        select                                                                                  ");
        query.append("            case when   grouping_id(x.pmsched_status) = '1' then 'P'                            ");
        query.append("                    else (case when x.pmsched_status = 'P' then 'X' else x.pmsched_status end)  ");
        query.append("             end as code                                                                        ");
        query.append("           ,sum(case when SUBSTR(x.plan_date,1,6) = '"+ yyyy + "' || '01' then 1 else 0 end) as m01    ");
        query.append("           ,sum(case when SUBSTR(x.plan_date,1,6) = '"+ yyyy + "' || '02' then 1 else 0 end) as m02    ");
        query.append("           ,sum(case when SUBSTR(x.plan_date,1,6) = '"+ yyyy + "' || '03' then 1 else 0 end) as m03    ");
        query.append("           ,sum(case when SUBSTR(x.plan_date,1,6) = '"+ yyyy + "' || '04' then 1 else 0 end) as m04    ");
        query.append("           ,sum(case when SUBSTR(x.plan_date,1,6) = '"+ yyyy + "' || '05' then 1 else 0 end) as m05    ");
        query.append("           ,sum(case when SUBSTR(x.plan_date,1,6) = '"+ yyyy + "' || '06' then 1 else 0 end) as m06    ");
        query.append("           ,sum(case when SUBSTR(x.plan_date,1,6) = '"+ yyyy + "' || '07' then 1 else 0 end) as m07    ");
        query.append("           ,sum(case when SUBSTR(x.plan_date,1,6) = '"+ yyyy + "' || '08' then 1 else 0 end) as m08    ");
        query.append("           ,sum(case when SUBSTR(x.plan_date,1,6) = '"+ yyyy + "' || '09' then 1 else 0 end) as m09    ");
        query.append("           ,sum(case when SUBSTR(x.plan_date,1,6) = '"+ yyyy + "' || '10' then 1 else 0 end) as m10    ");
        query.append("           ,sum(case when SUBSTR(x.plan_date,1,6) = '"+ yyyy + "' || '11' then 1 else 0 end) as m11    ");
        query.append("           ,sum(case when SUBSTR(x.plan_date,1,6) = '"+ yyyy + "' || '12' then 1 else 0 end) as m12    ");
        query.append("           ,count(1) as m13                                                                     ");
        query.append("        FROM TAPMINSSCHED x, TAPMLST y                                                          ");
        query.append("        WHERE x.comp_no  = y.comp_no                                                            ");
        query.append("          AND x.pm_id    = y.pm_id                                                              ");
        query.append(this.getWhereByTotalCount(workCalPmRInsYearCommonDTO,user));
        query.append("        group by rollup(x.pmsched_status)                                                       ");
        query.append("      ) a right outer join (SELECT x.CDSYSD_NO, x.ord_no from  TACDSYSD x  where list_type ='PMSCHED_STATUS' ) b ");
        query.append("           on a.code = b.cdsysd_no                                                              ");
        query.append("where 1=1                                                                                       ");
        query.append("order by b.ord_no                                                                               ");


        return getJdbcTemplate().queryForList(query.toString());
    }

    public List findYearlyList(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO,User user)
    {
    	
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                                                                                   	");
        query.append("       x.pminssched_id as pmInsSchedId 													");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id   ");
        query.append("WHERE 1=1                                                                                 ");
        query.append("  AND pmsched_status = 'P'                                                                                 ");
        query.append(this.getWhereByTotalCount(workCalPmRInsYearCommonDTO,user));
        
        return getJdbcTemplate().queryForList(query.toString(workCalPmRInsYearCommonDTO.getIsLoadMaxCount(), workCalPmRInsYearCommonDTO.getFirstRow()));
    }
    
    
    private String getWhereByTotalCount(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String yyyy        	= workCalPmRInsYearCommonDTO.getFilterYear();
        String deptId      	= workCalPmRInsYearCommonDTO.getFilterDeptId();
        String deptDesc    	= workCalPmRInsYearCommonDTO.getFilterDeptDesc();
        String eqLocId     	= workCalPmRInsYearCommonDTO.getFilterEqLocId();
        String eqLocDesc   	= workCalPmRInsYearCommonDTO.getFilterEqLocDesc();
        String eqCtgId     	= workCalPmRInsYearCommonDTO.getFilterEqCtgId();
        String eqCtgDesc   	= workCalPmRInsYearCommonDTO.getFilterEqCtgDesc();
        String eqCtgTypeId   = workCalPmRInsYearCommonDTO.getFilterEqCtgTypeId();
        String eqCtgTypeDesc = workCalPmRInsYearCommonDTO.getFilterEqCtgTypeDesc();
        String mainMngId   	= workCalPmRInsYearCommonDTO.getFilterMainMngId();
        String mainMngName 	= workCalPmRInsYearCommonDTO.getFilterMainMngName();
        String subMngId    	= workCalPmRInsYearCommonDTO.getFilterSubMngId();
        String subMngName  	= workCalPmRInsYearCommonDTO.getFilterSubMngName();
        String isLawEq     	= workCalPmRInsYearCommonDTO.getFilterIsLawEq();
        String plfTypeId   	= workCalPmRInsYearCommonDTO.getFilterPlfTypeId();
        String plfTypeDesc 	= workCalPmRInsYearCommonDTO.getFilterPlfTypeDesc();
        String wkCtrId     	= workCalPmRInsYearCommonDTO.getFilterWkCtrId();
        String wkCtrDesc   	= workCalPmRInsYearCommonDTO.getFilterWkCtrDesc();
        String equipId     	= workCalPmRInsYearCommonDTO.getFilterEquipId();
        String equipDesc   	= workCalPmRInsYearCommonDTO.getFilterEquipDesc();
        String pmNo        	= workCalPmRInsYearCommonDTO.getFilterPmNo();
        String mngIns      	= workCalPmRInsYearCommonDTO.getFilterMngIns();
        String workKindGrp 	= workCalPmRInsYearCommonDTO.getWorkKindGrp();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
//        query.getStringEqualQuery("y.is_active", "Y");
        query.append("  AND substr(x.plan_date,1,4) = '"+yyyy+"'			");
    	//법정설비여부
        if(!"".equals(isLawEq)){
        	query.append("AND EXISTS (SELECT 1								");
        	query.append("				FROM TAEQUIPMENT a            		");
        	query.append("			   WHERE 1=1                    		");
        	query.append("				 AND a.equip_id = x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getLikeQuery("a.is_law_eq", isLawEq);
            query.append("									)					");
        }
    	//pmNo
    	query.getAndQuery("y.pm_no", pmNo);
    	//부서
    	query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, user.getCompNo());
        //위치
        if(!"".equals(eqLocId) && eqLocId != null)
        {
//            query.append("AND EXISTS (SELECT 1                          ");
//            query.append("                  FROM TAPMEQUIP a, TAEQUIPMENT b     ");
//            query.append("                  WHERE a.comp_no = b.comp_no         ");
//            query.append("                    AND a.equip_id = b.equip_id       ");
//            query.append("                    AND a.pm_id   = y.pm_id       ");
//            query.getStringEqualQuery("a.comp_no", user.getCompNo());
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH aa.eqloc_id = '" + eqLocId + "'  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
            
//          query.getEqLocLevelQuery("b.eqloc_id", eqLocId, eqLocDesc, user.getCompNo());
//            query.append("                                  )                   ");
        }
        else if(!"".equals(eqLocDesc) && eqLocDesc != null)
        {
//            query.append("AND EXISTS (SELECT 1                          ");
//            query.append("                  FROM TAPMEQUIP a, TAEQUIPMENT b     ");
//            query.append("                  WHERE a.comp_no = b.comp_no         ");
//            query.append("                    AND a.equip_id = b.equip_id       ");
//            query.append("                    AND a.pm_id   = y.pm_id       ");
//            query.getStringEqualQuery("a.comp_no", user.getCompNo());
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH UPPER(aa.full_desc) LIKE UPPER('%' || '" + eqLocDesc + "' || '%')  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
            
//          query.getEqLocLevelQuery("b.eqloc_id", eqLocId, eqLocDesc, compNo);
//            query.append("                                  )                   ");
        }
    	//종류
    	if(!"".equals(eqCtgId)||!"".equals(eqCtgDesc)){
    		query.append("AND EXISTS (SELECT 1								");
        	query.append("				FROM TAEQUIPMENT a            		");
        	query.append("			   WHERE 1=1                    		");
        	query.append("				 AND a.equip_id = x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqCtgLevelQuery("a.eqctg_id", eqCtgId, eqCtgDesc, user.getCompNo());
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(mainMngId)||!"".equals(mainMngName)){
    		query.append("AND EXISTS (SELECT 1								");
        	query.append("				FROM TAEQUIPMENT a            		");
        	query.append("			   WHERE 1=1                    		");
        	query.append("				 AND a.equip_id = x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.main_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			mainMngId, mainMngName);
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(subMngId)||!"".equals(subMngName)){
    		query.append("AND EXISTS (SELECT 1								");
        	query.append("				FROM TAEQUIPMENT a            		");
        	query.append("			   WHERE 1=1                    		");
        	query.append("				 AND a.equip_id = x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.sub_mng_id", "(SELECT aa.emp_name FROM TAEMP aa WHERE aa.emp_id = a.sub_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			subMngId, subMngName);
            query.append("									)					");
        }
    	//설비
    	if(!"".equals(equipId)||!"".equals(equipDesc)){
    		query.append("AND EXISTS (SELECT 1								");
        	query.append("				FROM TAEQUIPMENT a            		");
        	query.append("			   WHERE 1=1                    		");
        	query.append("				 AND a.equip_id = x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.equip_id", "a.description",equipId, equipDesc);
            query.append("									)				");
        }
    	//내/외자 구분
    	if(!"".equals(plfTypeId)||!"".equals(plfTypeDesc)){
    		query.append("AND EXISTS (SELECT 1								");
        	query.append("				FROM TAEQUIPMENT a            		");
        	query.append("			   WHERE 1=1                    		");
        	query.append("				 AND a.equip_id = x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.plf_type", plfTypeId, plfTypeDesc, "PLF_TYPE", user.getCompNo()  ,user.getLangId());
            query.append("									)				");
        }

    	//설비유형
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
    		query.append("AND EXISTS (SELECT 1								");
        	query.append("				FROM TAEQUIPMENT a            		");
        	query.append("			   WHERE 1=1                    		");
        	query.append("				 AND a.equip_id = x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)				");
        }
    	
    	//관리검사
    	if("Y".equals(mngIns)){
    		query.append("AND EXISTS (SELECT 1									");
        	query.append("				FROM TAMNGINSEQUIP a        			");
        	query.append("		 	   WHERE 1=1                    			");
        	query.append("		 	     AND a.pminssched_id=x.pminssched_id 	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.append("						 )								");
        }
    	
    	// 점검분류별 검색
    	if("RINS".equals(workKindGrp))
        {
        	query.append("AND NVL(y.work_kind, 'N') = 'N'							");
        }
        else if(!"".equals(workKindGrp))
        {
        	query.append("AND y.work_kind IN (SELECT cdsysd_no						");
        	query.append("						FROM TACDSYSD						");
        	query.append("					   WHERE list_type = 'WORK_KIND'		");
        	query.append("						 AND param1 = '"+workKindGrp+"'		");
        	query.append("					 )										");
        }
    	
    	//작업그룹
    	query.getWkCtrLevelQuery("y.wkctr_id", wkCtrId, wkCtrDesc, user.getCompNo());
    	
        //작업종류
        query.getSysCdQuery("y.wo_type", workCalPmRInsYearCommonDTO.getFilterWoTypeId(),workCalPmRInsYearCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(), user.getLangId());
        //작업형태
        if("EINS".equals(workCalPmRInsYearCommonDTO.getFilterPmTypeId())){
            query.getAndQuery("X.IS_EINS", "Y");
        }else {
            query.getSysCdQuery("y.pm_type", workCalPmRInsYearCommonDTO.getFilterPmTypeId(), workCalPmRInsYearCommonDTO.getFilterPmTypeDesc(), "y.wo_type||'_TYPE'", user.getCompNo(), user.getLangId());
        }
        //작업분류
        query.getSysCdQuery("y.work_kind", workCalPmRInsYearCommonDTO.getFilterWorkKindId(),workCalPmRInsYearCommonDTO.getFilterWorkKindDesc(), "WORK_KIND", user.getCompNo(), user.getLangId());
        // 운영중지작업 여부
        query.getAndQuery("NVL(y.is_stopeq, 'N')", workCalPmRInsYearCommonDTO.getFilterIsStopEq());
        // 주기
        query.getAndQuery("y.cycle", workCalPmRInsYearCommonDTO.getFilterCycle());
        // 주기타입
        query.getAndQuery("y.period_type", workCalPmRInsYearCommonDTO.getFilterPeriodType());
        
        return query.toString();
    }
    
    
    
    
	/**
     * grid find
     * @author  kim21017
     * @version $Id: WorkCalPmRInsYearListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsYearCommonDTO
     * @return List
     */
    public List findSchedMonthlyList(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO,User user)
    {
    	
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                                                                                   	");
        query.append("        ''                                                               as seqNo        	");
        query.append("       ,''                                                               as isDelCheck   	");
        query.append("       ,x.pminssched_id                                                  as pmInsSchedId 	");
        query.append("       ,x.plan_init_date                                                 as planDate     	");
        query.append("       ,x.plan_date                                                      as schedDate    	");
//        query.append("       ,x.plan_date                                                      as planDate     	");
//        query.append("       ,x.sched_date                                                     as schedDate    	");
//        query.append("       ,x.actual_date                                                    as completeDate 	");
        query.append("       ,z.wkor_date                                                      as wkorDate    	");
        query.append("       ,z.close_date                                                     as completeDate 	");
        query.append("       ,y.pm_no                                                          as pmNo         	");
        query.append("       ,y.work_kind                                                      as workKindId   	");
//        query.append("       ,SFACODE_TO_DESC(y.work_kind,'WORK_KIND','SYS','','"+user.getLangId()+"') as workKind	");
        query.append("       ,y.description                                                    as pmDesc       	");
        query.append("       ,x.pmsched_status                                                 as pmStatusCode 	");
//        query.append("       ,(SELECT                                                                               ");
//        query.append("               NVL((SELECT                                                                    ");
//        query.append("                          bb.key_name                                                         ");
//        query.append("                    FROM TALANG bb                                                            ");
//        query.append("                    WHERE 1=1                                                                 ");
//        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
//        query.append("                    AND   bb.key_type = 'PMSCHED_STATUS'                                           ");
//        query.append("                    AND   bb.key_no = x.pmsched_status                                             ");
//        query.append("                   ), aa.description)                                                         ");
//        query.append("         FROM  TACDSYSD aa                                                                    ");
//        query.append("         WHERE 1=1                                                                            ");
//        query.append("         AND   aa.is_use = 'Y'                                                                ");
//        query.append("         AND   aa.cdsysd_no = x.pmsched_status                                                        ");
//        query.append("         AND   aa.list_type = 'PMSCHED_STATUS'                                                     ");
//        query.append("       )                                                                 AS pmSchedStatus          ");
        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmSchedStatus ");
        query.append("       ,(SELECT MAX(aa.eqasmb_desc) 					                                    ");
        query.append("       	 FROM TAPMPOINT aa                          					                ");
        query.append("          WHERE x.comp_no = aa.comp_no                                                    ");
        query.append("            AND x.pm_id = aa.pm_id)			                           as eqasmbDesc    ");
        query.append("       ,(SELECT cc.description                                        					");
        query.append("       	 FROM TACDSYSD cc                                         						");
        query.append("          WHERE cc.list_type = 'AIRPORT_CODE'                                             ");
        query.append("         	  AND cc.cdsysd_no = (SELECT bb.airport_code                                    ");
        query.append("       	 						FROM TAEQUIPMENT aa, TAEQLOC bb                         ");
        query.append("          					   WHERE aa.comp_no = bb.comp_no                            ");
        query.append("            						 AND aa.eqloc_id = bb.eqloc_id			    			");
        query.append("            						 AND aa.equip_id = x.equip_id))		  as airportDesc    ");
        query.append("       ,(SELECT bb.full_desc                                           					");
        query.append("       	 FROM TAEQUIPMENT aa, TAEQLOC bb                                          		");
        query.append("          WHERE aa.comp_no = bb.comp_no                                                   ");
        query.append("            AND aa.eqloc_id = bb.eqloc_id			    									");
        query.append("            AND aa.equip_id = x.equip_id)          	                  as eqlocDesc	    ");
        query.append("       ,(SELECT aa.description from TAEQUIPMENT aa                                        ");
        query.append("          WHERE x.comp_no = aa.comp_no                                                    ");
        query.append("                AND x.equip_id = aa.equip_id)                            as equipDesc     ");
        query.append("       ,(SELECT aa.description FROM TADEPT aa                                             ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                     ");
        query.append("           AND y.dept_id = aa.dept_id)                                   as deptDesc      ");
        query.append("       ,(SELECT aa.description FROM TAWKCTR aa                                            ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                     ");
        query.append("              AND y.wkctr_id = aa.wkctr_id)                              as wkCtrDesc     ");
//        query.append("      ,SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"')    as scheduleTypeDesc");
        query.append("      ,y.cycle||y.period_type                                            as cycle         ");
//        query.append("       ,(SELECT                                                                               ");
//	    query.append("               NVL((SELECT                                                                    ");
//	    query.append("                          bb.key_name                                                         ");
//	    query.append("                    FROM TALANG bb                                                            ");
//	    query.append("                    WHERE 1=1                                                                 ");
//	    query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
//	    query.append("                    AND   bb.key_type = 'CODESET'			                                    ");
//	    query.append("                    AND   bb.key_no = 'CYCLE_TYPE.'||y.cycle 	                                ");
//	    query.append("                   ), aa.description)                                                         ");
//	    query.append("         FROM  TACDSYSD aa                                                                    ");
//	    query.append("         WHERE 1=1                                                                            ");
//	    query.append("         AND   aa.is_use = 'Y'                                                                ");
//	    query.append("         AND   aa.cdsysd_no = y.cycle                                              		    ");
//	    query.append("         AND   aa.list_type = 'CYCLE_TYPE'                                            		");
//	    query.append("       )                                                                 	AS cycle     	");
        query.append("      ,y.USAGE                                                           as USAGE         ");
        query.append("      ,y.pm_id                                                           as pmId          ");
        query.append("      ,x.PMINSLIST_ID                                                    as pmInsListId   ");
        query.append("      ,x.equip_id                                                    	   as equipId     	");
        query.append("		,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param  ");
        query.append("FROM TAPMINSSCHED x     																	");
        query.append("	INNER JOIN TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id     				");
        query.append("	LEFT OUTER JOIN TAPMINSLIST z ON x.comp_no = z.comp_no AND x.pminssched_id = z.pminssched_id	");
        query.append("WHERE 1=1                                                                                 ");
        query.append(this.getWhere(workCalPmRInsYearCommonDTO,user));
        query.getOrderByQuery("x.plan_date, y.description", workCalPmRInsYearCommonDTO.getOrderBy(), workCalPmRInsYearCommonDTO.getDirection());

        return getJdbcTemplate().queryForList(query.toString(workCalPmRInsYearCommonDTO.getIsLoadMaxCount(), workCalPmRInsYearCommonDTO.getFirstRow()));
    }
    public List findSchedMonthlyFlyinsList(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO,User user)
    {
    	
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                                                                     	              	");
        query.append("        ''                                                               	as seqNo        	");
        query.append("       ,''                                                               	as isDelCheck   	");
        query.append("       ,x.pminssched_id                                                  	as pmInsSchedId 	");
        query.append("       ,x.plan_date                                                      	as planDate     	");
        query.append("       ,x.sched_date                                                     	as schedDate		");
        query.append("       ,z.wkor_date                                                      	as wkorDate    		");
        query.append("       ,(SELECT cc.description                                        					");
        query.append("       	 FROM TACDSYSD cc                                         						");
        query.append("          WHERE cc.list_type = 'AIRPORT_CODE'                                             ");
        query.append("         	  AND cc.cdsysd_no = (SELECT bb.airport_code                                    ");
        query.append("       	 						FROM TAEQUIPMENT aa, TAEQLOC bb                         ");
        query.append("          					   WHERE aa.comp_no = bb.comp_no                            ");
        query.append("            						 AND aa.eqloc_id = bb.eqloc_id			    			");
        query.append("            						 AND aa.equip_id = x.equip_id))		as airportDesc      ");
        query.append("       ,(SELECT bb.full_desc                                           					");
        query.append("       	 FROM TAEQUIPMENT aa, TAEQLOC bb                                          		");
        query.append("          WHERE aa.comp_no = bb.comp_no                                                   ");
        query.append("            AND aa.eqloc_id = bb.eqloc_id			    									");
        query.append("            AND aa.equip_id = x.equip_id)          	                  as eqlocDesc	    ");
        
        query.append("       ,(SELECT aa.sched_date                                                					");
        query.append("           FROM TAPMINSSCHED aa                      					    					");
        query.append("              INNER JOIN TAPMLST bb ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id            ");
        query.append("          WHERE aa.comp_no = x.comp_no                                     					");
        query.append("            AND aa.p_pminssched_id = x.pminssched_id                       					");
        query.append("            AND bb.work_kind = 'FPREINS')									AS fPreDate			");
        query.append("       ,x.sched_date														AS fRegDate			");
        query.append("       ,(SELECT aa.sched_date                                                					");
        query.append("           FROM TAPMINSSCHED aa                     					    					");
        query.append("            	INNER JOIN TAPMLST bb ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id            ");
        query.append("          WHERE aa.comp_no = x.comp_no                                     					");
        query.append("            AND aa.p_pminssched_id = x.pminssched_id                       					");
        query.append("            AND bb.work_kind = 'FPOSINS')									AS fPosDate			");
        query.append("       ,(SELECT aa.sched_date                                                					");
        query.append("           FROM TAPMINSSCHED aa                    					    					");
        query.append("            	INNER JOIN TAPMLST bb ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id            ");
        query.append("          WHERE aa.comp_no = x.comp_no                                     					");
        query.append("            AND aa.p_pminssched_id = x.pminssched_id                       					");
        query.append("            AND bb.work_kind = 'FRSTINS')									AS fRstDate			");
        
        query.append("       ,(SELECT cc.description                                                				");
        query.append("           FROM TAPMINSSCHED aa                      											");
        query.append("         		INNER JOIN TAPMLST bb ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id            ");
        query.append("          	INNER JOIN TACDSYSD cc ON aa.pmsched_status=cc.cdsysd_no						");
        query.append("          WHERE aa.comp_no = x.comp_no                                     					");
        query.append("            AND aa.p_pminssched_id = x.pminssched_id                       					");
        query.append("            AND cc.list_type='PMSCHED_STATUS'                       							");
        query.append("            AND bb.work_kind = 'FPREINS')									AS fPreStatus		");
        query.append("       ,(SELECT cc.description                                                				");
        query.append("           FROM TAPMINSSCHED aa                      											");
        query.append("         		INNER JOIN TAPMLST bb ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id            ");
        query.append("          	INNER JOIN TACDSYSD cc ON aa.pmsched_status=cc.cdsysd_no						");
        query.append("          WHERE aa.comp_no = x.comp_no                                     					");
        query.append("            AND aa.p_pminssched_id = x.pminssched_id                       					");
        query.append("            AND cc.list_type='PMSCHED_STATUS'                       							");
        query.append("            AND bb.work_kind = 'FPOSINS')									AS fPosStatus		");
        query.append("       ,(SELECT cc.description                                                				");
        query.append("           FROM TAPMINSSCHED aa                      											");
        query.append("         		INNER JOIN TAPMLST bb ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id            ");
        query.append("          	INNER JOIN TACDSYSD cc ON aa.pmsched_status=cc.cdsysd_no						");
        query.append("          WHERE aa.comp_no = x.comp_no                                     					");
        query.append("            AND aa.p_pminssched_id = x.pminssched_id                       					");
        query.append("            AND cc.list_type='PMSCHED_STATUS'                       							");
        query.append("            AND bb.work_kind = 'FRSTINS')									AS fRstStatus		");
        
        /*
        query.append("		 ,(CASE y.work_kind WHEN 'FREGINS'  												");
        query.append("               THEN (SELECT aa.sched_date                                                 ");
        query.append("               	     FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id                   ");
        query.append("                      WHERE aa.comp_no = x.comp_no                                        ");
        query.append("                        AND aa.p_pminssched_id = x.pminssched_id                          ");
        query.append("                        AND bb.work_kind = 'FPREINS') 									");
        query.append("               ELSE (SELECT aa.sched_date 												");
        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
        query.append("                      WHERE aa.comp_no = x.comp_no 										");
        query.append("                        AND aa.p_pminssched_id = x.p_pminssched_id 						");
        query.append("                        AND bb.work_kind='FPREINS') END) 					AS fPreDate		");
        query.append("       ,(CASE y.work_kind WHEN 'FREGINS'  												");
        query.append("               THEN x.sched_date 															");
        query.append("               ELSE (SELECT aa.sched_date 												");
        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
        query.append("                      WHERE aa.comp_no = x.comp_no 										");
        query.append("                        AND aa.pminssched_id = x.p_pminssched_id 							");
        query.append("                        AND bb.work_kind='FREGINS') END)   				AS fRegDate		");
        query.append("		 ,(CASE y.work_kind WHEN 'FREGINS'  												");
        query.append("               THEN (SELECT aa.sched_date                                                 ");
        query.append("               	     FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id                   ");
        query.append("                      WHERE aa.comp_no = x.comp_no                                        ");
        query.append("                        AND aa.p_pminssched_id = x.pminssched_id                          ");
        query.append("                        AND bb.work_kind = 'FPOSINS') 									");
        query.append("               ELSE (SELECT aa.sched_date 												");
        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
        query.append("                      WHERE aa.comp_no = x.comp_no 										");
        query.append("                        AND aa.p_pminssched_id = x.p_pminssched_id 						");
        query.append("                        AND bb.work_kind='FPOSINS') END)  				AS fPosDate		");
        query.append("		 ,(CASE y.work_kind WHEN 'FREGINS'  												");
        query.append("               THEN (SELECT aa.sched_date                                                 ");
        query.append("               	     FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id                   ");
        query.append("                      WHERE aa.comp_no = x.comp_no                                        ");
        query.append("                        AND aa.p_pminssched_id = x.pminssched_id                          ");
        query.append("                        AND bb.work_kind = 'FRSTINS') 									");
        query.append("               ELSE (SELECT aa.sched_date 												");
        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
        query.append("                      WHERE aa.comp_no = x.comp_no 										");
        query.append("                        AND aa.p_pminssched_id = x.p_pminssched_id 						");
        query.append("                        AND bb.work_kind='FRSTINS')  END)					AS fRstDate		");
        */
        
        query.append("       ,x.actual_date                                                    as completeDate 	");
        query.append("       ,y.pm_no                                                          as pmNo         	");
        query.append("       ,y.work_kind                                                      as workKindId   	");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'WORK_KIND'                                           ");
        query.append("                    AND   bb.key_no = y.work_kind                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.work_kind                                                        ");
        query.append("         AND   aa.list_type = 'WORK_KIND'                                                     ");
        query.append("       )                                                                 AS workKind          ");
//        query.append("       ,SFACODE_TO_DESC(y.work_kind,'WORK_KIND','SYS','','"+user.getLangId()+"') as workKind	");
        query.append("       ,y.description                                                    as pmDesc       	");
        query.append("       ,x.pmsched_status                                                 as pmStatusCode 	");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'PMSCHED_STATUS'                                           ");
        query.append("                    AND   bb.key_no = x.pmsched_status                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.pmsched_status                                                        ");
        query.append("         AND   aa.list_type = 'PMSCHED_STATUS'                                                     ");
        query.append("       )                                                                 AS pmSchedStatus          ");
//        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmSchedStatus ");
        query.append("       ,(SELECT aa.description from TAEQUIPMENT aa                                          ");
        query.append("          WHERE x.comp_no = aa.comp_no                                                      ");
        query.append("                AND x.equip_id = aa.equip_id)                            as equipDesc       ");
        query.append("       ,(SELECT aa.description FROM TADEPT aa                                               ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("           AND y.dept_id = aa.dept_id)                                   as deptDesc        ");
        query.append("       ,(SELECT aa.description FROM TAWKCTR aa                                              ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("              AND y.wkctr_id = aa.wkctr_id)                              as wkCtrDesc       ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                           ");
        query.append("                    AND   bb.key_no = y.schedule_type                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.schedule_type                                                        ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                     ");
        query.append("       )                                                                 AS scheduleTypeDesc          ");
//        query.append("      ,SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"')    as scheduleTypeDesc");
        query.append("      ,y.cycle||y.period_type                                            as cycle           ");
        query.append("      ,y.USAGE                                                           as USAGE           ");
        query.append("      ,y.pm_id                                                           as pmId            ");
        query.append("      ,x.PMINSLIST_ID                                                    as pmInsListId     ");
        query.append("      ,x.equip_id                                                    	   as equipId     	  ");
        query.append("		,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param  ");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id     ");
        query.append("		LEFT OUTER JOIN TAPMINSLIST z ON x.comp_no = z.comp_no AND x.pminssched_id = z.pminssched_id	");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmRInsYearCommonDTO,user));
        query.getOrderByQuery("x.plan_date, y.description", workCalPmRInsYearCommonDTO.getOrderBy(), workCalPmRInsYearCommonDTO.getDirection());

        return getJdbcTemplate().queryForList(query.toString(workCalPmRInsYearCommonDTO.getIsLoadMaxCount(), workCalPmRInsYearCommonDTO.getFirstRow()));
    }
    public List findSchedMonthlyRadioinsList(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO,User user)
    {
    	
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                                                                                   	");
        query.append("        ''                                                               as seqNo        	");
        query.append("       ,''                                                               as isDelCheck   	");
        query.append("       ,x.pminssched_id                                                  as pmInsSchedId 	");
        query.append("       ,x.plan_date                                                      as planDate     	");
        query.append("       ,x.sched_date                                                     as schedDate    	");
        query.append("       ,z.wkor_date                                                      as wkorDate    	");
        query.append("       ,(SELECT cc.description                                        					");
        query.append("       	 FROM TACDSYSD cc                                         						");
        query.append("          WHERE cc.list_type = 'AIRPORT_CODE'                                             ");
        query.append("         	  AND cc.cdsysd_no = (SELECT bb.airport_code                                    ");
        query.append("       	 						FROM TAEQUIPMENT aa, TAEQLOC bb                         ");
        query.append("          					   WHERE aa.comp_no = bb.comp_no                            ");
        query.append("            						 AND aa.eqloc_id = bb.eqloc_id			    			");
        query.append("            						 AND aa.equip_id = x.equip_id))		as airportDesc      ");
        query.append("       ,(SELECT bb.full_desc                                           					");
        query.append("       	 FROM TAEQUIPMENT aa, TAEQLOC bb                                          		");
        query.append("          WHERE aa.comp_no = bb.comp_no                                                   ");
        query.append("            AND aa.eqloc_id = bb.eqloc_id			    									");
        query.append("            AND aa.equip_id = x.equip_id)          	                  as eqlocDesc	    ");
        query.append("		 ,(CASE y.work_kind WHEN 'RREGINS'  												");
        query.append("               THEN (SELECT aa.sched_date                                                 ");
        query.append("               	     FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id                   ");
        query.append("                      WHERE aa.comp_no = x.comp_no                                        ");
        query.append("                        AND aa.p_pminssched_id = x.pminssched_id                          ");
        query.append("                        AND bb.work_kind = 'RPREINS') 									");
        query.append("               ELSE (SELECT aa.sched_date 												");
        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
        query.append("                      WHERE aa.comp_no = x.comp_no 										");
        query.append("                        AND aa.p_pminssched_id = x.p_pminssched_id 						");
        query.append("                        AND bb.work_kind='RPREINS') END) 					AS fPreDate		");
        query.append("       ,(CASE y.work_kind WHEN 'RREGINS'  												");
        query.append("               THEN x.sched_date 															");
        query.append("               ELSE (SELECT aa.sched_date 												");
        query.append("                       FROM TAPMINSSCHED aa INNER JOIN TAPMLST bb                         ");
        query.append("                         ON  aa.comp_no=bb.comp_no AND aa.pm_id=bb.pm_id 					");
        query.append("                      WHERE aa.comp_no = x.comp_no 										");
        query.append("                        AND aa.pminssched_id = x.p_pminssched_id 							");
        query.append("                        AND bb.work_kind='RREGINS') END)   				AS fRegDate		");
        query.append("       ,x.actual_date                                                    as completeDate 	");
        query.append("       ,y.pm_no                                                          as pmNo         	");
        query.append("       ,y.work_kind                                                      as workKindId   	");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'WORK_KIND'                                           ");
        query.append("                    AND   bb.key_no = y.work_kind                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.work_kind                                                        ");
        query.append("         AND   aa.list_type = 'WORK_KIND'                                                     ");
        query.append("       )                                                                 AS workKind          ");
//        query.append("       ,SFACODE_TO_DESC(y.work_kind,'WORK_KIND','SYS','','"+user.getLangId()+"') as workKind	");
        query.append("       ,y.description                                                    as pmDesc       	");
        query.append("       ,x.pmsched_status                                                 as pmStatusCode 	");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'PMSCHED_STATUS'                                           ");
        query.append("                    AND   bb.key_no = x.pmsched_status                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = x.pmsched_status                                                        ");
        query.append("         AND   aa.list_type = 'PMSCHED_STATUS'                                                     ");
        query.append("       )                                                                 AS pmSchedStatus          ");
//        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmSchedStatus ");
        query.append("       ,(SELECT aa.description from TAEQUIPMENT aa                                          ");
        query.append("          WHERE x.comp_no = aa.comp_no                                                      ");
        query.append("                AND x.equip_id = aa.equip_id)                            as equipDesc       ");
        query.append("       ,(SELECT aa.description FROM TADEPT aa                                               ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("           AND y.dept_id = aa.dept_id)                                   as deptDesc        ");
        query.append("       ,(SELECT aa.description FROM TAWKCTR aa                                              ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("              AND y.wkctr_id = aa.wkctr_id)                              as wkCtrDesc       ");
        query.append("       ,(SELECT                                                                               ");
        query.append("               NVL((SELECT                                                                    ");
        query.append("                          bb.key_name                                                         ");
        query.append("                    FROM TALANG bb                                                            ");
        query.append("                    WHERE 1=1                                                                 ");
        query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
        query.append("                    AND   bb.key_type = 'SCHEDULE_TYPE'                                           ");
        query.append("                    AND   bb.key_no = y.schedule_type                                             ");
        query.append("                   ), aa.description)                                                         ");
        query.append("         FROM  TACDSYSD aa                                                                    ");
        query.append("         WHERE 1=1                                                                            ");
        query.append("         AND   aa.is_use = 'Y'                                                                ");
        query.append("         AND   aa.cdsysd_no = y.schedule_type                                                        ");
        query.append("         AND   aa.list_type = 'SCHEDULE_TYPE'                                                     ");
        query.append("       )                                                                 AS scheduleTypeDesc          ");
//        query.append("      ,SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"')    as scheduleTypeDesc");
        query.append("      ,y.cycle||y.period_type                                            as cycle           ");
        query.append("      ,y.USAGE                                                           as USAGE           ");
        query.append("      ,y.pm_id                                                           as pmId            ");
        query.append("      ,x.PMINSLIST_ID                                                    as pmInsListId     ");
        query.append("      ,x.equip_id                                                    	   as equipId     	  ");
        query.append("		,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param  ");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id     ");
        query.append("		LEFT OUTER JOIN TAPMINSLIST z ON x.comp_no = z.comp_no AND x.pminssched_id = z.pminssched_id	");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmRInsYearCommonDTO,user));
        query.getOrderByQuery("x.plan_date, y.description", workCalPmRInsYearCommonDTO.getOrderBy(), workCalPmRInsYearCommonDTO.getDirection());

        return getJdbcTemplate().queryForList(query.toString(workCalPmRInsYearCommonDTO.getIsLoadMaxCount(), workCalPmRInsYearCommonDTO.getFirstRow()));
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: WorkCalPmRInsYearListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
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
    private String getWhere(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO,User user)
    {
        
    	QueryBuffer query = new QueryBuffer();
    	
    	String yyyymm      = workCalPmRInsYearCommonDTO.getYyyymm();
    	if("13".equals(yyyymm.substring(4))) yyyymm = yyyymm.substring(0, 4);
    			
        String compNo      = user.getCompNo();
        String deptId      = workCalPmRInsYearCommonDTO.getDeptId();
        String deptDesc    = workCalPmRInsYearCommonDTO.getDeptDesc();
        String eqLocId     = workCalPmRInsYearCommonDTO.getEqLocId();
        String eqLocDesc   = workCalPmRInsYearCommonDTO.getEqLocDesc();
        String eqCtgId     = workCalPmRInsYearCommonDTO.getEqCtgId();
        String eqCtgDesc   = workCalPmRInsYearCommonDTO.getEqCtgDesc();
        String eqCtgTypeId     = workCalPmRInsYearCommonDTO.getEqCtgTypeId();
        String eqCtgTypeDesc   = workCalPmRInsYearCommonDTO.getEqCtgTypeDesc();
        String mainMngId   = workCalPmRInsYearCommonDTO.getMainMngId();
        String mainMngName = workCalPmRInsYearCommonDTO.getMainMngName();
        String subMngId    = workCalPmRInsYearCommonDTO.getSubMngId();
        String subMngName  = workCalPmRInsYearCommonDTO.getSubMngName();
        String isLawEq     = workCalPmRInsYearCommonDTO.getIsLawEq();
        String plfTypeId   = workCalPmRInsYearCommonDTO.getPlfTypeId();
        String plfTypeDesc = workCalPmRInsYearCommonDTO.getPlfTypeDesc();
        String wkCtrId     = workCalPmRInsYearCommonDTO.getWkCtrId();
        String wkCtrDesc   = workCalPmRInsYearCommonDTO.getWkCtrDesc();
        String equipId     = workCalPmRInsYearCommonDTO.getEquipId();
        String equipDesc   = workCalPmRInsYearCommonDTO.getEquipDesc();
        String pmNo        = workCalPmRInsYearCommonDTO.getPmNo();
        String mngIns      = workCalPmRInsYearCommonDTO.getFilterMngIns();
        String workKindGrp = workCalPmRInsYearCommonDTO.getWorkKindGrp();
        
    	query.append("  AND x.comp_no 				= '"+compNo+"'				");
    	query.append("  AND substr(x.plan_date,1,6)  = '"+yyyymm+"'				");
//    	query.getStringEqualQuery("y.is_active", "Y");
    	
    	if("S".equals(workCalPmRInsYearCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'S'																");
        }
        if("C".equals(workCalPmRInsYearCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'C'																");
        }
        
    	//법정설비여부
        if(!"".equals(isLawEq)){
        	query.append("AND EXISTS (SELECT 1  						");
        	query.append("				FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.append("					  AND a.pm_id = y.pm_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
            query.append("									)					");
        }
    	//pmNo
    	query.getAndQuery("y.pm_no", pmNo);
    	//부서
    	query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//위치
    	if(!"".equals(eqLocId) && eqLocId != null)
    	{
//    		query.append("AND EXISTS (SELECT 1  						");
//        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
//        	query.append("					WHERE a.comp_no = b.comp_no			");
//        	query.append("					  AND a.equip_id = b.equip_id		");
//        	query.append("					  AND a.pm_id   = y.pm_id		");
//        	query.getStringEqualQuery("a.comp_no", compNo);
        	
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH aa.eqloc_id = '" + eqLocId + "'  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
        	
//        	query.getEqLocLevelQuery("b.eqloc_id", eqLocId, eqLocDesc, compNo);
//            query.append("									)					");
        }
    	if(("".equals(eqLocId) || eqLocId == null ) && !"".equals(eqLocDesc) && eqLocDesc != null)
    	{
//    	    query.append("AND EXISTS (SELECT 1  						");
//    	    query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
//    	    query.append("					WHERE a.comp_no = b.comp_no			");
//    	    query.append("					  AND a.equip_id = b.equip_id		");
//    	    query.append("					  AND a.pm_id   = y.pm_id		");
//    	    query.getStringEqualQuery("a.comp_no", compNo);
    	    
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
    	    query.append("            START WITH UPPER(aa.full_desc) LIKE UPPER('%' || '" + eqLocDesc + "' || '%')  ");
    	    query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
    	    query.append("           )                                         ");
    	    
//        	query.getEqLocLevelQuery("b.eqloc_id", eqLocId, eqLocDesc, compNo);
//    	    query.append("									)					");
    	}
    	//종류
    	if(!"".equals(eqCtgId)||!"".equals(eqCtgDesc)){
    		query.append("AND EXISTS (SELECT 1  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.append("					  AND a.pm_id = y.pm_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqCtgLevelQuery("b.eqctg_id", eqCtgId, eqCtgDesc, compNo);
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(mainMngId)||!"".equals(mainMngName)){
    		query.append("AND EXISTS (SELECT 1  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.append("					  AND a.pm_id = y.pm_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')",
        			mainMngId, mainMngName);
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(subMngId)||!"".equals(subMngName)){
    		query.append("AND EXISTS (SELECT 1  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.append("					  AND a.pm_id = y.pm_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')",
        			subMngId, subMngName);
            query.append("									)					");
        }
    	//설비
    	if(!"".equals(equipId)||!"".equals(equipDesc)){
    		query.append("AND EXISTS (SELECT 1  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.append("					  AND a.pm_id = y.pm_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.equip_id", "b.description", equipId, equipDesc);
            query.append("									)					");
        }
    	//내/외자 구분
    	if(!"".equals(plfTypeId)||!"".equals(plfTypeDesc)){
    		query.append("AND EXISTS (SELECT 1  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.append("					  AND a.pm_id = y.pm_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.plf_type", plfTypeId, plfTypeDesc, "PLF_TYPE", compNo,user.getLangId());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
    		query.append("AND EXISTS (SELECT 1  						");
        	query.append("				FROM TAPMEQUIP a, TAEQUIPMENT b	");
        	query.append("			   WHERE a.comp_no 	= b.comp_no		");
        	query.append("				 AND a.equip_id = b.equip_id	");
        	query.append("				 AND a.pm_id   	= y.pm_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
            query.append("			  )									");
        }
    	//관리검사
    	if("Y".equals(mngIns)){
    		query.append("AND  EXISTS (SELECT 1							");
        	query.append("				 FROM TAMNGINSEQUIP a        	");
        	query.append("				WHERE 1=1                    	");
        	query.append("				  AND a.pminssched_id = x.pminssched_id 	");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.append("			  )									");
        }
    	// 점검분류별 검색
    	if("RINS".equals(workKindGrp))
        {
        	query.append("AND NVL(y.work_kind,'N') = 'N'						");
        }
        else if(!"".equals(workKindGrp))
        {
        	query.append("AND y.work_kind IN (SELECT cdsysd_no					");
        	query.append("						FROM TACDSYSD					");
        	query.append("					   WHERE list_type = 'WORK_KIND'	");
        	query.append("						 AND param1 = '"+workKindGrp+"'	");
        	query.append("					 )									");
        }
    	//작업그룹
    	query.getWkCtrLevelQuery("y.wkctr_id", wkCtrId, wkCtrDesc, compNo);
    	//작업종류
    	query.getSysCdQuery("y.wo_type", workCalPmRInsYearCommonDTO.getFilterWoTypeId(),workCalPmRInsYearCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", compNo, user.getLangId());
    	//작업형태
        if("EINS".equals(workCalPmRInsYearCommonDTO.getFilterPmTypeId())){
            query.getAndQuery("X.IS_EINS", "Y");
        }else{
    	    query.getSysCdQuery("y.pm_type", workCalPmRInsYearCommonDTO.getFilterPmTypeId(),workCalPmRInsYearCommonDTO.getFilterPmTypeDesc(), "y.wo_type||'_TYPE'", compNo, user.getLangId());
        }
    	//작업분류
    	query.getSysCdQuery("y.work_kind", workCalPmRInsYearCommonDTO.getFilterWorkKindId(),workCalPmRInsYearCommonDTO.getFilterWorkKindDesc(), "WORK_KIND", compNo, user.getLangId());
    	// 운영중지작업
        query.getAndQuery("NVL(y.is_stopeq, 'N')", workCalPmRInsYearCommonDTO.getFilterIsStopEq());
        // 주기
        query.getAndQuery("y.cycle", workCalPmRInsYearCommonDTO.getFilterCycle());
        // 주기타입
        query.getAndQuery("y.period_type", workCalPmRInsYearCommonDTO.getFilterPeriodType());

        return query.toString();
    }

    public String findTotalCount(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO,User user)
    {

        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                                                                                       ");
        query.append("       COUNT(1)                                                                              ");
        query.append("  FROM TAPMINSSCHED x inner join TAPMLST y  on x.comp_no = y.comp_no and x.pm_id=y.pm_id     ");
        query.append("  WHERE 1=1                                                                                  ");
        query.append(this.getWhere(workCalPmRInsYearCommonDTO,user));
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkCalPmRInsYearListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSched(String id,User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	String pmInsSchedId = id;
    	
    	int result = 0;
        query.append("DELETE FROM TAPMINSPOINT      ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminssched_id =  ?      ");
        query.append("  AND pmsched_status <> 'C'   ");
        
        Object[] objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM TAPMINSLIST       ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminssched_id =  ?      ");
        query.append("  AND pmsched_status <> 'C'   ");
        
        objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM TAPMINSSCHED      ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminssched_id =  ?      ");
        query.append("  AND pmsched_status <> 'C'   ");
        
        objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        
        return  this.getJdbcTemplate().update(query.toString(),objects);
    }
    
    /**
     * update
     * @author kim21017
     * @version $Id: WorkCalPmRInsYearListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param id
     * @param compNo
     * @return
     */
    public int updatePlanDetail(String id, String scheDate, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
        String pmInsSchedId = id;
    	
        query.append("UPDATE TAPMINSSCHED  SET      ");
        query.append("     PLAN_DATE = ?           	");
        query.append("     ,SCHED_DATE = ?          ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminssched_id =  ?      ");
        
        Object[] objects = new Object[]{
        		scheDate
        		,scheDate
        		,user.getCompNo()
        		,pmInsSchedId
        };
        
        return this.getJdbcTemplate().update(query.toString(),objects);
    }
    
    public int updateWkorDetail(String id, String wkorDate, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
        String pmInsSchedId = id;
    	
        query.append("UPDATE TAPMINSLIST  SET      	");
        query.append("     WKOR_DATE 		= ?     ");
        query.append("WHERE comp_no 		= ? 	");
        query.append("  AND pminssched_id 	= ?		");
        
        Object[] objects = new Object[]{
        		wkorDate
        		,user.getCompNo()
        		,pmInsSchedId
        };
        
        return this.getJdbcTemplate().update(query.toString(),objects);
        
    }
    
    
    
}
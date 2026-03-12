package dream.work.pm.past.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.past.dao.WorkCalPmPastDInsMonthListDAO;
import dream.work.pm.past.dto.WorkCalPmPastDInsMonthCommonDTO;

/**
 * 월간예방일정 - 목록 dao
 * @author  kim21017
 * @version $Id: WorkCalPmPastDInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmPastDInsMonthListDAOTarget"
 * @spring.txbn id="workCalPmPastDInsMonthListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkCalPmPastDInsMonthListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkCalPmPastDInsMonthListDAO
{
    public List findSchedList(WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        
    	query.append("SELECT                                                                                   ");
        query.append("        ''                                                               as seqNo        ");
        query.append("       ,''                                                               as isDelCheck   ");
        query.append("       ,x.pminsdsched_id                                                 as pmInsDSchedId");
        query.append("       ,x.plan_date                                                      as planDate     ");
        query.append("       ,x.sched_date                                                     as schedDate    ");
        query.append("       ,x.actual_date                                                    as completeDate ");
        query.append("       ,y.pm_no                                                          as pmNo         ");
        query.append("       ,y.description                                                    as pmDesc       ");
        query.append("       ,x.pmsched_status                                                 as pmStatusCode ");
        query.append(" ,(SELECT cc.description                                                            		");
        query.append("            FROM TACDSYSD cc                                                                 		");
        query.append("          WHERE cc.list_type = 'AIRPORT_CODE'                                             		");
        query.append("               AND cc.cdsysd_no = (SELECT bb.airport_code                                    		");
        query.append("                                    FROM TAEQUIPMENT aa, TAEQLOC bb                         		");
        query.append("                                 WHERE aa.comp_no = bb.comp_no                            		");
        query.append("                                     AND aa.eqloc_id = bb.eqloc_id                            		");
        query.append("                                     AND aa.equip_id = x.equip_id))          AS airportDesc    		");
        query.append("       ,(SELECT bb.full_desc                                                               		");
        query.append("            FROM TAEQUIPMENT aa, TAEQLOC bb                                                  		");
        query.append("          WHERE aa.comp_no = bb.comp_no                                                   		");
        query.append("            AND aa.eqloc_id = bb.eqloc_id                                                    		");
        query.append("            AND aa.equip_id = x.equip_id)                                AS eqlocDesc		");
        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmSchedStatus ");
        query.append("       ,(SELECT aa.description from TAEQUIPMENT aa                                          ");
        query.append("          WHERE x.comp_no = aa.comp_no                                                      ");
        query.append("                AND x.equip_id = aa.equip_id)                            as equipDesc       ");
        query.append("       ,x.work_number                                                    as workNumber       ");
        query.append("       ,(SELECT aa.description FROM TADEPT aa                                               ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("           AND y.dept_id = aa.dept_id)                                   as deptDesc        ");
        query.append("       ,(SELECT aa.description FROM TAWKCTR aa                                              ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("              AND y.wkctr_id = aa.wkctr_id)                              as wkCtrDesc       ");
        query.append("      ,y.pm_id                                                           as pmId            ");
        query.append("      ,x.PMINSDLIST_ID                                                   as pmInsDListId     ");
        query.append("      ,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param  ");
        query.append("FROM VWPMINSDSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id       ");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getFilterWhere(workCalPmPastDInsMonthCommonDTO,user));
        
        query.getOrderByQuery("x.plan_date, y.description", workCalPmPastDInsMonthCommonDTO.getOrderBy(), workCalPmPastDInsMonthCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workCalPmPastDInsMonthCommonDTO.getIsLoadMaxCount(), workCalPmPastDInsMonthCommonDTO.getFirstRow()));
    }
    public String  findTotalCount(WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workCalPmPastDInsMonthCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM VWPMINSDSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id       ");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getFilterWhere(workCalPmPastDInsMonthCommonDTO,user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    public String[][] findSchedule(WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String yyyymm      = workCalPmPastDInsMonthCommonDTO.getFilterYyyymm().substring(0, 6);
        
        query.append("select                                                                                         ");
        query.append("         a.tday                                                                        as  day ");
        query.append("        ,CEIL((TO_NUMBER(SUBSTR(a.tday, 7, 2)) + 7 - to_number(a.dow))/7)              as week ");
        query.append("        ,a.dow                                                                         as dow  ");
        query.append("        ,nvl(b.pCnt,0)                                                                 as pCnt ");
        query.append("        ,nvl(b.sCnt,0)                                                                 as sCnt ");
        query.append("        ,nvl(b.cCnt,0)                                                                 as cCnt ");
        query.append("from TADAY a left outer join                                                                   ");
        query.append("       (select                                                                                 ");
        query.append("               x.plan_date                                                                    ");
        query.append("              ,sum(1) pCnt                  ");
        query.append("              ,sum((case when x.pmsched_status = 'S' then 1 else 0 end)) sCnt                  ");
        query.append("              ,sum((case when x.pmsched_status = 'C' then 1 else 0 end)) cCnt                  ");
        query.append("        from VWPMINSDSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id");
        query.append("        where 1=1                                                                               ");
        query.append(this.getFilterWhere(workCalPmPastDInsMonthCommonDTO,user));
        query.append("            and x.plan_date like '"+yyyymm +"%'     ");
        query.append("       group by x.plan_date                         ");
        query.append("       ) b on a.tday = b.plan_date                  ");
        query.append("where 1=1                                            ");
        query.append("    and a.tday like '"+yyyymm +"%'                   ");
        query.append("order by a.tday                                      ");

        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.toStringArray(resultList);
    }

    private String getFilterWhere(WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO ,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String yyyymmdd    = workCalPmPastDInsMonthCommonDTO.getYyyymmdd();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getStringEqualQuery("y.is_active", "Y");
        
        query.append("AND  NVL(y.work_kind,'N') ='N' 		");
        query.getAndQuery("x.plan_date", yyyymmdd);
    	query.getAndQuery("y.pm_no", workCalPmPastDInsMonthCommonDTO.getFilterPmNo());
    	query.getDeptLevelQuery("y.dept_id", workCalPmPastDInsMonthCommonDTO.getFilterDeptId(), workCalPmPastDInsMonthCommonDTO.getFilterDeptDesc(), user.getCompNo());
        query.getWkCtrLevelQuery("y.wkctr_id", workCalPmPastDInsMonthCommonDTO.getFilterWkCtrId(), workCalPmPastDInsMonthCommonDTO.getFilterWkCtrDesc(), user.getCompNo());
    	
    	if("S".equals(workCalPmPastDInsMonthCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'S'																");
        }
        if("C".equals(workCalPmPastDInsMonthCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'C'																");
        }
    	//법정설비여부
        if(!"".equals(workCalPmPastDInsMonthCommonDTO.getFilterIsLawEq())){
        	query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getLikeQuery("a.is_law_eq", workCalPmPastDInsMonthCommonDTO.getFilterIsLawEq());
            query.append("			 )									");
        }
        //설비
    	if(!"".equals(workCalPmPastDInsMonthCommonDTO.getFilterEquipId())||!"".equals(workCalPmPastDInsMonthCommonDTO.getFilterEquipDesc())){
    		query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.equip_id", "a.description",workCalPmPastDInsMonthCommonDTO.getFilterEquipId(), workCalPmPastDInsMonthCommonDTO.getFilterEquipDesc());
            query.append("									)					");
        }
        //위치
        if(!"".equals(workCalPmPastDInsMonthCommonDTO.getFilterEqLocId()) && workCalPmPastDInsMonthCommonDTO.getFilterEqLocId() != null)
        {
//          query.append("AND EXISTS (SELECT 1                          ");
//          query.append("              FROM TAEQUIPMENT a              ");
//          query.append("             WHERE a.equip_id=x.equip_id      ");
//          query.getStringEqualQuery("a.comp_no", user.getCompNo());
//          query.getEqLocLevelQuery("a.eqloc_id", workCalPmPastDInsMonthCommonDTO.getFilterEqLocId(), workCalPmPastDInsMonthCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//          query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH aa.eqloc_id = '" + workCalPmPastDInsMonthCommonDTO.getFilterEqLocId() + "'  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
            
//          query.getEqLocLevelQuery("b.eqloc_id", workCalPmPastDInsMonthCommonDTO.getFilterEqLocId(), eqLocDesc, compNo);
//            query.append("                                    )                   ");
        }
        if(("".equals(workCalPmPastDInsMonthCommonDTO.getFilterEqLocId()) || workCalPmPastDInsMonthCommonDTO.getFilterEqLocId() == null ) && !"".equals(workCalPmPastDInsMonthCommonDTO.getFilterEqLocDesc()) && workCalPmPastDInsMonthCommonDTO.getFilterEqLocDesc() != null)
        {
//            query.append("AND EXISTS (SELECT 1                          ");
//            query.append("              FROM TAEQUIPMENT a              ");
//            query.append("             WHERE a.equip_id=x.equip_id      ");
//            query.getStringEqualQuery("a.comp_no", user.getCompNo());
//            query.getEqLocLevelQuery("a.eqloc_id", workCalPmPastDInsMonthCommonDTO.getFilterEqLocId(), workCalPmPastDInsMonthCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//            query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH UPPER(aa.full_desc) LIKE UPPER('%' || '" + workCalPmPastDInsMonthCommonDTO.getFilterEqLocDesc() + "' || '%')  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
        }
    	//종류
    	if(!"".equals(workCalPmPastDInsMonthCommonDTO.getFilterEqCtgId())||!"".equals(workCalPmPastDInsMonthCommonDTO.getFilterEqCtgDesc())){
    		query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqCtgLevelQuery("a.eqctg_id", workCalPmPastDInsMonthCommonDTO.getFilterEqCtgId(), workCalPmPastDInsMonthCommonDTO.getFilterEqCtgDesc(), user.getCompNo());
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(workCalPmPastDInsMonthCommonDTO.getFilterMainMngId())||!"".equals(workCalPmPastDInsMonthCommonDTO.getFilterMainMngName())){
    		query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.main_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmPastDInsMonthCommonDTO.getFilterMainMngId(), workCalPmPastDInsMonthCommonDTO.getFilterMainMngName());
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(workCalPmPastDInsMonthCommonDTO.getFilterSubMngId())||!"".equals(workCalPmPastDInsMonthCommonDTO.getFilterSubMngName())){
    		query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.sub_mng_id", "(SELECT aa.emp_name FROM TAEMP aa WHERE aa.emp_id = a.sub_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmPastDInsMonthCommonDTO.getFilterSubMngId(), workCalPmPastDInsMonthCommonDTO.getFilterSubMngName());
            query.append("									)					");
        }
    	//내/외자 구분
    	if(!"".equals(workCalPmPastDInsMonthCommonDTO.getPlfTypeId())||!"".equals(workCalPmPastDInsMonthCommonDTO.getPlfTypeDesc())){
    		query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.plf_type", workCalPmPastDInsMonthCommonDTO.getPlfTypeId(), workCalPmPastDInsMonthCommonDTO.getPlfTypeDesc(), "PLF_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(workCalPmPastDInsMonthCommonDTO.getFilterEqCtgTypeId())||!"".equals(workCalPmPastDInsMonthCommonDTO.getFilterEqCtgTypeDesc())){
    		query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.eqctg_type", workCalPmPastDInsMonthCommonDTO.getFilterEqCtgTypeId(), workCalPmPastDInsMonthCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	 //작업종류
        query.getSysCdQuery("y.wo_type", workCalPmPastDInsMonthCommonDTO.getFilterWoTypeId(),workCalPmPastDInsMonthCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(), user.getLangId());
        //작업형태
        query.getSysCdQuery("y.pm_type", workCalPmPastDInsMonthCommonDTO.getFilterPmTypeId(),workCalPmPastDInsMonthCommonDTO.getFilterPmTypeDesc(), "y.wo_type||'_TYPE'", user.getCompNo(), user.getLangId());
        //작업분류
        query.getSysCdQuery("y.work_kind", workCalPmPastDInsMonthCommonDTO.getFilterWorkKindId(),workCalPmPastDInsMonthCommonDTO.getFilterWorkKindDesc(), "WORK_KIND", user.getCompNo(), user.getLangId());

        return query.toString();
    }
}

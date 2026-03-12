package dream.work.cal.pmdinsmonth.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.cal.pmdinsmonth.dao.WorkCalPmDInsMonthListDAO;
import dream.work.cal.pmdinsmonth.dto.WorkCalPmDInsMonthCommonDTO;

/**
 * 월간예방일정 - 목록 dao
 * @author  kim21017
 * @version $Id: WorkCalPmDInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmDInsMonthListDAOTarget"
 * @spring.txbn id="workCalPmDInsMonthListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkCalPmDInsMonthListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkCalPmDInsMonthListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkCalPmDInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmDInsMonthCommonDTO
     * @return List
     */
    public List findSchedList(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        
    	query.append("SELECT                                                                                   ");
        query.append("        ''                                                               as seqNo        ");
        query.append("       ,''                                                               as isDelCheck   ");
        query.append("       ,x.pminsdsched_id                                                 as pmInsDSchedId");
        query.append("       ,x.plan_date                                                      as planDate     ");
        query.append("       ,x.sched_date                                                     as schedDate    ");
        query.append("       ,z.close_date	                                                   as completeDate ");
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
        query.append("FROM TAPMINSDSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id       ");
        query.append("		LEFT OUTER JOIN TAPMINSDLIST z ON x.comp_no = z.comp_no AND x.pminsdsched_id = z.pminsdsched_id	");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getFilterWhere(workCalPmDInsMonthCommonDTO,user));
        
        query.getOrderByQuery("x.plan_date, y.description", workCalPmDInsMonthCommonDTO.getOrderBy(), workCalPmDInsMonthCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workCalPmDInsMonthCommonDTO.getIsLoadMaxCount(), workCalPmDInsMonthCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workCalPmDInsMonthCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM TAPMINSDSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id       ");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getFilterWhere(workCalPmDInsMonthCommonDTO,user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    /**
     * find Schedule
     * @author  kim21017
     * @version $Id: WorkCalPmDInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmDInsMonthCommonDTO
     * @return List
     */
    public String[][] findSchedule(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String yyyymm      = workCalPmDInsMonthCommonDTO.getFilterYyyymm().substring(0, 6);
        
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
        query.append("        from TAPMINSDSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id");
        query.append("        where 1=1                                                                               ");
        query.append(this.getFilterWhere(workCalPmDInsMonthCommonDTO,user));
        //query.append("            and x.plan_date like '"+yyyymm +"%'     ");
        query.append("       group by x.plan_date                         ");
        query.append("       ) b on a.tday = b.plan_date                  ");
        query.append("where 1=1                                            ");
        query.append("    and a.tday like '"+yyyymm +"%'                   ");
        query.append("order by a.tday                                      ");

        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.toStringArray(resultList);
    }

    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: WorkCalPmDInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param day
     * @param status
     * @param compNo
     * @param deptId
     * @param deptDesc
     * @return
     * @throws Exception
     */
    private String getFilterWhere(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO ,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String yyyymmdd    = workCalPmDInsMonthCommonDTO.getYyyymmdd();
        String yyyymm      = workCalPmDInsMonthCommonDTO.getFilterYyyymm();

        if(!"".equals(yyyymmdd) && yyyymmdd != null)
        {
        	query.getAndQuery("x.plan_date", yyyymmdd);
        }
        else
        {        	
        	query.append("  AND SUBSTR(x.plan_date, 1, 6)	= '"+yyyymm+"'				");
        }
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
//        query.getStringEqualQuery("y.is_active", "Y");
        
        query.append("AND  NVL(y.work_kind,'N') ='N' 		");
    	query.getAndQuery("y.pm_no", workCalPmDInsMonthCommonDTO.getFilterPmNo());
    	query.getDeptLevelQuery("y.dept_id", workCalPmDInsMonthCommonDTO.getFilterDeptId(), workCalPmDInsMonthCommonDTO.getFilterDeptDesc(), user.getCompNo());
        query.getWkCtrLevelQuery("y.wkctr_id", workCalPmDInsMonthCommonDTO.getFilterWkCtrId(), workCalPmDInsMonthCommonDTO.getFilterWkCtrDesc(), user.getCompNo());
    	
    	if("S".equals(workCalPmDInsMonthCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'S'																");
        }
        if("C".equals(workCalPmDInsMonthCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'C'																");
        }
    	//법정설비여부
        if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterIsLawEq())){
        	query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getLikeQuery("a.is_law_eq", workCalPmDInsMonthCommonDTO.getFilterIsLawEq());
            query.append("			 )									");
        }
        //설비
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterEquipId())||!"".equals(workCalPmDInsMonthCommonDTO.getFilterEquipDesc())){
    		query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.equip_id", "a.description",workCalPmDInsMonthCommonDTO.getFilterEquipId(), workCalPmDInsMonthCommonDTO.getFilterEquipDesc());
            query.append("									)					");
        }
        //위치
        if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterEqLocId()) && workCalPmDInsMonthCommonDTO.getFilterEqLocId() != null)
        {
//          query.append("AND EXISTS (SELECT 1                          ");
//          query.append("              FROM TAEQUIPMENT a              ");
//          query.append("             WHERE a.equip_id=x.equip_id      ");
//          query.getStringEqualQuery("a.comp_no", user.getCompNo());
//          query.getEqLocLevelQuery("a.eqloc_id", workCalPmDInsMonthCommonDTO.getFilterEqLocId(), workCalPmDInsMonthCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//          query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH aa.eqloc_id = '" + workCalPmDInsMonthCommonDTO.getFilterEqLocId() + "'  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
            
//          query.getEqLocLevelQuery("b.eqloc_id", workCalPmDInsMonthCommonDTO.getFilterEqLocId(), eqLocDesc, compNo);
//            query.append("                                    )                   ");
        }
        if(("".equals(workCalPmDInsMonthCommonDTO.getFilterEqLocId()) || workCalPmDInsMonthCommonDTO.getFilterEqLocId() == null ) && !"".equals(workCalPmDInsMonthCommonDTO.getFilterEqLocDesc()) && workCalPmDInsMonthCommonDTO.getFilterEqLocDesc() != null)
        {
//            query.append("AND EXISTS (SELECT 1                          ");
//            query.append("              FROM TAEQUIPMENT a              ");
//            query.append("             WHERE a.equip_id=x.equip_id      ");
//            query.getStringEqualQuery("a.comp_no", user.getCompNo());
//            query.getEqLocLevelQuery("a.eqloc_id", workCalPmDInsMonthCommonDTO.getFilterEqLocId(), workCalPmDInsMonthCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//            query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH UPPER(aa.full_desc) LIKE UPPER('%' || '" + workCalPmDInsMonthCommonDTO.getFilterEqLocDesc() + "' || '%')  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
        }
    	//종류
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterEqCtgId())||!"".equals(workCalPmDInsMonthCommonDTO.getFilterEqCtgDesc())){
    		query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqCtgLevelQuery("a.eqctg_id", workCalPmDInsMonthCommonDTO.getFilterEqCtgId(), workCalPmDInsMonthCommonDTO.getFilterEqCtgDesc(), user.getCompNo());
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterMainMngId())||!"".equals(workCalPmDInsMonthCommonDTO.getFilterMainMngName())){
    		query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.main_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmDInsMonthCommonDTO.getFilterMainMngId(), workCalPmDInsMonthCommonDTO.getFilterMainMngName());
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterSubMngId())||!"".equals(workCalPmDInsMonthCommonDTO.getFilterSubMngName())){
    		query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.sub_mng_id", "(SELECT aa.emp_name FROM TAEMP aa WHERE aa.emp_id = a.sub_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmDInsMonthCommonDTO.getFilterSubMngId(), workCalPmDInsMonthCommonDTO.getFilterSubMngName());
            query.append("									)					");
        }
    	//내/외자 구분
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getPlfTypeId())||!"".equals(workCalPmDInsMonthCommonDTO.getPlfTypeDesc())){
    		query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.plf_type", workCalPmDInsMonthCommonDTO.getPlfTypeId(), workCalPmDInsMonthCommonDTO.getPlfTypeDesc(), "PLF_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterEqCtgTypeId())||!"".equals(workCalPmDInsMonthCommonDTO.getFilterEqCtgTypeDesc())){
    		query.append("AND EXISTS (SELECT 1							");
        	query.append("			    FROM TAEQUIPMENT a            	");
        	query.append("			   WHERE a.equip_id=x.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.eqctg_type", workCalPmDInsMonthCommonDTO.getFilterEqCtgTypeId(), workCalPmDInsMonthCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	 //작업종류
        query.getSysCdQuery("y.wo_type", workCalPmDInsMonthCommonDTO.getFilterWoTypeId(),workCalPmDInsMonthCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(), user.getLangId());
        //작업형태
        query.getSysCdQuery("y.pm_type", workCalPmDInsMonthCommonDTO.getFilterPmTypeId(),workCalPmDInsMonthCommonDTO.getFilterPmTypeDesc(), "y.wo_type||'_TYPE'", user.getCompNo(), user.getLangId());
        //작업분류
        query.getSysCdQuery("y.work_kind", workCalPmDInsMonthCommonDTO.getFilterWorkKindId(),workCalPmDInsMonthCommonDTO.getFilterWorkKindDesc(), "WORK_KIND", user.getCompNo(), user.getLangId());

        return query.toString();
    }

    private String getMakeSchedWhere(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO ,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String yyyymmdd    = workCalPmDInsMonthCommonDTO.getYyyymmdd();
        String yyyymm      = workCalPmDInsMonthCommonDTO.getFilterYyyymm();

        if(!"".equals(yyyymmdd) && yyyymmdd != null)
        {
        	query.getAndQuery("x.plan_date", yyyymmdd);
        }
        else
        {        	
        	query.append("  AND SUBSTR(x.plan_date, 1, 6)	= '"+yyyymm+"'				");
        }
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getStringEqualQuery("y.is_active", "Y");
        
        query.append("AND  NVL(y.work_kind,'N') ='N' 		");
        //query.getAndQuery("x.plan_date", yyyymm);
        query.getAndQuery("y.pm_no", workCalPmDInsMonthCommonDTO.getFilterPmNo());
        query.getDeptLevelQuery("y.dept_id", workCalPmDInsMonthCommonDTO.getFilterDeptId(), workCalPmDInsMonthCommonDTO.getFilterDeptDesc(), user.getCompNo());
        query.getWkCtrLevelQuery("y.wkctr_id", workCalPmDInsMonthCommonDTO.getFilterWkCtrId(), workCalPmDInsMonthCommonDTO.getFilterWkCtrDesc(), user.getCompNo());
        
        if("S".equals(workCalPmDInsMonthCommonDTO.getSchedType())){
            query.append("  AND x.pmsched_status = 'S'																");
        }
        if("C".equals(workCalPmDInsMonthCommonDTO.getSchedType())){
            query.append("  AND x.pmsched_status = 'C'																");
        }
        //법정설비여부
        if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterIsLawEq())){
            query.append("AND EXISTS (SELECT 1							");
            query.append("			    FROM TAEQUIPMENT a            	");
            query.append("			   WHERE a.equip_id=x.equip_id		");
            query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.getLikeQuery("a.is_law_eq", workCalPmDInsMonthCommonDTO.getFilterIsLawEq());
            query.append("			 )									");
        }
        //설비
        if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterEquipId())||!"".equals(workCalPmDInsMonthCommonDTO.getFilterEquipDesc())){
            query.append("AND EXISTS (SELECT 1							");
            query.append("			    FROM TAEQUIPMENT a            	");
            query.append("			   WHERE a.equip_id=x.equip_id		");
            query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.getCodeLikeQuery("a.equip_id", "a.description",workCalPmDInsMonthCommonDTO.getFilterEquipId(), workCalPmDInsMonthCommonDTO.getFilterEquipDesc());
            query.append("									)					");
        }
        //위치
        if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterEqLocId()) && workCalPmDInsMonthCommonDTO.getFilterEqLocId() != null)
        {
//          query.append("AND EXISTS (SELECT 1                          ");
//          query.append("              FROM TAEQUIPMENT a              ");
//          query.append("             WHERE a.equip_id=x.equip_id      ");
//          query.getStringEqualQuery("a.comp_no", user.getCompNo());
//          query.getEqLocLevelQuery("a.eqloc_id", workCalPmDInsMonthCommonDTO.getFilterEqLocId(), workCalPmDInsMonthCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//          query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH aa.eqloc_id = '" + workCalPmDInsMonthCommonDTO.getFilterEqLocId() + "'  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
            
//          query.getEqLocLevelQuery("b.eqloc_id", workCalPmDInsMonthCommonDTO.getFilterEqLocId(), eqLocDesc, compNo);
//            query.append("                                    )                   ");
        }
        if(("".equals(workCalPmDInsMonthCommonDTO.getFilterEqLocId()) || workCalPmDInsMonthCommonDTO.getFilterEqLocId() == null ) && !"".equals(workCalPmDInsMonthCommonDTO.getFilterEqLocDesc()) && workCalPmDInsMonthCommonDTO.getFilterEqLocDesc() != null)
        {
//            query.append("AND EXISTS (SELECT 1                          ");
//            query.append("              FROM TAEQUIPMENT a              ");
//            query.append("             WHERE a.equip_id=x.equip_id      ");
//            query.getStringEqualQuery("a.comp_no", user.getCompNo());
//            query.getEqLocLevelQuery("a.eqloc_id", workCalPmDInsMonthCommonDTO.getFilterEqLocId(), workCalPmDInsMonthCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//            query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH UPPER(aa.full_desc) LIKE UPPER('%' || '" + workCalPmDInsMonthCommonDTO.getFilterEqLocDesc() + "' || '%')  ");
            query.append("            CONNECT BY PRIOR aa.eqloc_id = aa.p_eqloc_id   ");
            query.append("           )                                         ");
        }
        //종류
        if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterEqCtgId())||!"".equals(workCalPmDInsMonthCommonDTO.getFilterEqCtgDesc())){
            query.append("AND EXISTS (SELECT 1							");
            query.append("			    FROM TAEQUIPMENT a            	");
            query.append("			   WHERE a.equip_id=x.equip_id		");
            query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.getEqCtgLevelQuery("a.eqctg_id", workCalPmDInsMonthCommonDTO.getFilterEqCtgId(), workCalPmDInsMonthCommonDTO.getFilterEqCtgDesc(), user.getCompNo());
            query.append("									)					");
        }
        //담당자(정)
        if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterMainMngId())||!"".equals(workCalPmDInsMonthCommonDTO.getFilterMainMngName())){
            query.append("AND EXISTS (SELECT 1							");
            query.append("			    FROM TAEQUIPMENT a            	");
            query.append("			   WHERE a.equip_id=x.equip_id		");
            query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.getCodeLikeQuery("a.main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.main_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
                    workCalPmDInsMonthCommonDTO.getFilterMainMngId(), workCalPmDInsMonthCommonDTO.getFilterMainMngName());
            query.append("									)					");
        }
        //담당자(부)
        if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterSubMngId())||!"".equals(workCalPmDInsMonthCommonDTO.getFilterSubMngName())){
            query.append("AND EXISTS (SELECT 1							");
            query.append("			    FROM TAEQUIPMENT a            	");
            query.append("			   WHERE a.equip_id=x.equip_id		");
            query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.getCodeLikeQuery("a.sub_mng_id", "(SELECT aa.emp_name FROM TAEMP aa WHERE aa.emp_id = a.sub_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
                    workCalPmDInsMonthCommonDTO.getFilterSubMngId(), workCalPmDInsMonthCommonDTO.getFilterSubMngName());
            query.append("									)					");
        }
        //내/외자 구분
        if(!"".equals(workCalPmDInsMonthCommonDTO.getPlfTypeId())||!"".equals(workCalPmDInsMonthCommonDTO.getPlfTypeDesc())){
            query.append("AND EXISTS (SELECT 1							");
            query.append("			    FROM TAEQUIPMENT a            	");
            query.append("			   WHERE a.equip_id=x.equip_id		");
            query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.getSysCdQuery("a.plf_type", workCalPmDInsMonthCommonDTO.getPlfTypeId(), workCalPmDInsMonthCommonDTO.getPlfTypeDesc(), "PLF_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
        //설비유형
        if(!"".equals(workCalPmDInsMonthCommonDTO.getFilterEqCtgTypeId())||!"".equals(workCalPmDInsMonthCommonDTO.getFilterEqCtgTypeDesc())){
            query.append("AND EXISTS (SELECT 1							");
            query.append("			    FROM TAEQUIPMENT a            	");
            query.append("			   WHERE a.equip_id=x.equip_id		");
            query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.getSysCdQuery("a.eqctg_type", workCalPmDInsMonthCommonDTO.getFilterEqCtgTypeId(), workCalPmDInsMonthCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
        //작업종류
        query.getSysCdQuery("y.wo_type", workCalPmDInsMonthCommonDTO.getFilterWoTypeId(),workCalPmDInsMonthCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(), user.getLangId());
        //작업형태
        query.getSysCdQuery("y.pm_type", workCalPmDInsMonthCommonDTO.getFilterPmTypeId(),workCalPmDInsMonthCommonDTO.getFilterPmTypeDesc(), "y.wo_type||'_TYPE'", user.getCompNo(), user.getLangId());
        //작업분류
        query.getSysCdQuery("y.work_kind", workCalPmDInsMonthCommonDTO.getFilterWorkKindId(),workCalPmDInsMonthCommonDTO.getFilterWorkKindDesc(), "WORK_KIND", user.getCompNo(), user.getLangId());
        
        return query.toString();
    }
    
    
    public int deleteSched(String id, User user)
    {
    	
    	QueryBuffer query = new QueryBuffer();
    	
    	String pmInsSchedId = id;
    	
    	int result = 0;
        query.append("DELETE FROM TAPMINSDPOINT     ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminsdsched_id =  ?     ");
        query.append("  AND pmsched_status <> 'C'	");
        Object[] objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM TAPMINSDLIST      ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminsdsched_id =  ?     ");
        query.append("  AND pmsched_status <> 'C'	");
        objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        
        
        query.setClear();
        query.append("DELETE FROM TAPMINSDSCHED      ");
        query.append("WHERE comp_no = ?              ");
        query.append("  AND pminsdsched_id =  ?      ");
        query.append("  AND pmsched_status <> 'C'	");
        objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        
        return  this.getJdbcTemplate().update(query.toString(),objects);
    }

    /**
     * 다음 스케쥴 생성할 리스트
     * @author kim21017
     * @version $Id: WorkCalPmDInsMonthListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmDInsMonthCommonDTO
     * @return
     */
    public String[] nextSchedList(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("SELECT x.pminsdsched_id        				                                              ");
        query.append("FROM TAPMINSDSCHED x INNER JOIN TAPMLST y on x.comp_no = y.comp_no AND x.pm_id = y.pm_id    ");
        query.append("WHERE 1=1                                                                     			  ");
        query.append(this.getMakeSchedWhere(workCalPmDInsMonthCommonDTO,user));

    	return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString()));
    }
    
    
    public void SP_PM_MAKE_TO_PMIDAY(String pminsdschedId, User user ) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("begin                                                       		");
        query.append("SP_PM_MAKE_TO_PMIDAY('"+user.getCompNo()+"',"+pminsdschedId+");	");
        query.append("end;                                                        		");

        this.getJdbcTemplate().execute(query.toString());
    }
}
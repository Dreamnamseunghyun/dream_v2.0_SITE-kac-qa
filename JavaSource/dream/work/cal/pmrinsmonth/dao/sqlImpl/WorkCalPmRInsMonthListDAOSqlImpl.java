package dream.work.cal.pmrinsmonth.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import dream.work.cal.pmrinsmonth.dao.WorkCalPmRInsMonthListDAO;
import dream.work.cal.pmrinsmonth.dto.WorkCalPmRInsMonthCommonDTO;

/**
 * 월간예방일정 - 목록 dao
 * @author  kim21017
 * @version $Id: WorkCalPmRInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmRInsMonthListDAOTarget"
 * @spring.txbn id="workCalPmRInsMonthListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkCalPmRInsMonthListDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkCalPmRInsMonthListDAO
{
	/**
     * grid find
     * @author  kim21017
     * @version $Id: WorkCalPmRInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsMonthCommonDTO
     * @return List
     */
    public List findSchedList(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
    {

        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                   ");
        query.append("        ''                                                               as seqNo        ");
        query.append("       ,''                                                               as isDelCheck   ");
        query.append("       ,x.pminssched_id                                                  as pmInsSchedId ");
        query.append("       ,x.plan_date                                                      as planDate     ");
        query.append("       ,x.sched_date                                                     as schedDate    ");
        query.append("       ,x.actual_date                                                    as actualDate   ");
        query.append("       ,y.pm_no                                                          as pmNo         ");
        query.append("       ,y.description                                                    as pmDesc       ");
        query.append("       ,x.pmsched_status                                                 as pmInsStatusCode ");
        query.append("       ,dbo.SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmInsStatusName ");
        query.append("       ,(SELECT aa.description from TAEQUIPMENT aa                                          ");
        query.append("          WHERE x.comp_no = aa.comp_no                                                      ");
        query.append("                AND x.equip_id = aa.equip_id)                            as equipDesc       ");
        query.append("       ,(SELECT aa.description FROM TADEPT aa                                               ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("           AND y.dept_id = aa.dept_id)                                   as deptDesc        ");
        query.append("       ,(SELECT aa.description FROM TAWKCTR aa                                              ");
        query.append("         WHERE y.comp_no = aa.comp_no                                                       ");
        query.append("              AND y.wkctr_id = aa.wkctr_id)                              as wkCtrDesc       ");
        query.append("      ,dbo.SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"')    as scheduleTypeDesc");
        query.append("      ,y.cycle||y.period_type                                            as cycle           ");
        query.append("      ,y.USAGE                                                           as USAGE           ");
        query.append("      ,y.pm_id                                                           as pmId            ");
        query.append("      ,x.PMINSLIST_ID                                                    as pmInsListId     ");
        query.append("		,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type+'_TYPE') param  ");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id       ");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmRInsMonthCommonDTO,user));
        query.getOrderByQuery("x.sched_date, y.description", workCalPmRInsMonthCommonDTO.getOrderBy(), workCalPmRInsMonthCommonDTO.getDirection());

        return getJdbcTemplate().queryForList(query.toString());
    }
@Override
public String findTotalCount(
        WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
{
    // TODO Auto-generated method stub
    return null;
}
    /**
     * find Schedule
     * @author  kim21017
     * @version $Id: WorkCalPmRInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsMonthCommonDTO
     * @return List
     */
    public String[][] findSchedule(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String yyyymm      = workCalPmRInsMonthCommonDTO.getFilterYyyymm().substring(0, 6);
        
        query.append("select                                                                                                   ");
        query.append("         a.tday                                                                                  as  day ");
        query.append("        ,CEILING((convert(numeric,SUBSTRING(a.tday, 7, 2)) + 7 - convert(numeric,a.dow))/7)      as week ");
        query.append("        ,a.dow                                                                                   as dow  ");
        query.append("        ,isnull(b.pCnt,0)                                                                        as pCnt ");
        query.append("        ,isnull(b.sCnt,0)                                                                        as sCnt ");
        query.append("        ,isnull(b.cCnt,0)                                                                        as cCnt ");
        query.append("from TADAY a left outer join                                                                             ");
        query.append("       (select                                                                                           ");
        query.append("               x.plan_date                                                                               ");
        query.append("              ,sum(1) pCnt                  ");
        query.append("              ,sum((case when x.pmsched_status = 'S' then 1 else 0 end)) sCnt                            ");
        query.append("              ,sum((case when x.pmsched_status = 'C' then 1 else 0 end)) cCnt                            ");
        query.append("        from TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id          ");
        query.append("        where 1=1                                                                                        ");
        query.append(this.getFilterWhere(workCalPmRInsMonthCommonDTO,user));
        query.append("            and x.plan_date like '"+yyyymm +"%'                                                          ");
        query.append("       group by x.plan_date                                                                              ");
        query.append("       ) b on a.tday = b.plan_date                                                                       ");
        query.append("where 1=1                                                                                                ");
        query.append("    and a.tday like '"+yyyymm +"%'                                                                       ");
        query.append("order by a.tday                                                                                          ");

        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.toStringArray(resultList);
    }

    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: WorkCalPmRInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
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
    private String getWhere(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String yyyymmdd    = workCalPmRInsMonthCommonDTO.getYyyymmdd();
        String deptId      = workCalPmRInsMonthCommonDTO.getDeptId();
        String deptDesc    = workCalPmRInsMonthCommonDTO.getDeptDesc();
        String eqLocId     = workCalPmRInsMonthCommonDTO.getEqLocId();
        String eqLocDesc   = workCalPmRInsMonthCommonDTO.getEqLocDesc();
        String eqCtgId     = workCalPmRInsMonthCommonDTO.getEqCtgId();
        String eqCtgDesc   = workCalPmRInsMonthCommonDTO.getEqCtgDesc();
        String eqCtgTypeId     = workCalPmRInsMonthCommonDTO.getEqCtgTypeId();
        String eqCtgTypeDesc   = workCalPmRInsMonthCommonDTO.getEqCtgTypeDesc();
        String mainMngId   = workCalPmRInsMonthCommonDTO.getMainMngId();
        String mainMngName = workCalPmRInsMonthCommonDTO.getMainMngName();
        String subMngId    = workCalPmRInsMonthCommonDTO.getSubMngId();
        String subMngName  = workCalPmRInsMonthCommonDTO.getSubMngName();
        String isLawEq     = workCalPmRInsMonthCommonDTO.getIsLawEq();
        String plfTypeId   = workCalPmRInsMonthCommonDTO.getPlfTypeId();
        String plfTypeDesc = workCalPmRInsMonthCommonDTO.getPlfTypeDesc();
        String wkCtrId     = workCalPmRInsMonthCommonDTO.getWkCtrId();
        String wkCtrDesc   = workCalPmRInsMonthCommonDTO.getWkCtrDesc();
        String equipId     = workCalPmRInsMonthCommonDTO.getEquipId();
        String equipDesc   = workCalPmRInsMonthCommonDTO.getEquipDesc();
        String pmNo        = workCalPmRInsMonthCommonDTO.getPmNo();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getStringEqualQuery("y.is_active", "Y");
        query.getAndQuery("y.cycle", workCalPmRInsMonthCommonDTO.getCycle());
        query.getAndQuery("y.period_type", workCalPmRInsMonthCommonDTO.getPeriodType());
    	query.append("  AND x.plan_date like        '"+yyyymmdd+"%'				");
    	
    	if("S".equals(workCalPmRInsMonthCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'S'																");
        }
        if("C".equals(workCalPmRInsMonthCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'C'																");
        }
        
    	//법정설비여부
        if(!"".equals(isLawEq)){
        	query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getLikeQuery("a.is_law_eq", isLawEq);
            query.append("									)					");
        }
    	//예방점검기준 번호
    	query.getAndQuery("y.pm_no", pmNo);
    	//부서
    	query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, user.getCompNo());
    	//위치
    	if(!"".equals(eqLocId)||!"".equals(eqLocDesc)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqLocLevelQuery("a.eqloc_id", eqLocId, eqLocDesc, user.getCompNo());
            query.append("									)					");
        }
    	//종류
    	if(!"".equals(eqCtgId)||!"".equals(eqCtgDesc)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqCtgLevelQuery("a.eqctg_id", eqCtgId, eqCtgDesc, user.getCompNo());
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(mainMngId)||!"".equals(mainMngName)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.main_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			mainMngId, mainMngName);
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(subMngId)||!"".equals(subMngName)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.sub_mng_id", "(SELECT aa.emp_name FROM TAEMP aa WHERE aa.emp_id = a.sub_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			subMngId, subMngName);
            query.append("									)					");
        }
    	//설비
    	if(!"".equals(equipId)||!"".equals(equipDesc)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.equip_id", "a.description",equipId, equipDesc);
            query.append("									)					");
        }

    	//내/외자 구분
    	if(!"".equals(plfTypeId)||!"".equals(plfTypeDesc)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.plf_type", plfTypeId, plfTypeDesc, "PLF_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }

    	
    	
        query.getAndQuery("y.cycle", workCalPmRInsMonthCommonDTO.getCycle());
        query.getAndQuery("y.period_type", workCalPmRInsMonthCommonDTO.getPeriodType());
        query.getWkCtrLevelQuery("y.wkctr_id", wkCtrId, wkCtrDesc, user.getCompNo());

        return query.toString();
    }
    private String getFilterWhere(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String yyyymmdd    = workCalPmRInsMonthCommonDTO.getYyyymmdd();
        String deptId      = workCalPmRInsMonthCommonDTO.getFilterDeptId();
        String deptDesc    = workCalPmRInsMonthCommonDTO.getFilterDeptDesc();
        String eqLocId     = workCalPmRInsMonthCommonDTO.getFilterEqLocId();
        String eqLocDesc   = workCalPmRInsMonthCommonDTO.getFilterEqLocDesc();
        String eqCtgId     = workCalPmRInsMonthCommonDTO.getFilterEqCtgId();
        String eqCtgDesc   = workCalPmRInsMonthCommonDTO.getFilterEqCtgDesc();
        String eqCtgTypeId     = workCalPmRInsMonthCommonDTO.getFilterEqCtgTypeId();
        String eqCtgTypeDesc   = workCalPmRInsMonthCommonDTO.getFilterEqCtgTypeDesc();
        String mainMngId   = workCalPmRInsMonthCommonDTO.getFilterMainMngId();
        String mainMngName = workCalPmRInsMonthCommonDTO.getFilterMainMngName();
        String subMngId    = workCalPmRInsMonthCommonDTO.getFilterSubMngId();
        String subMngName  = workCalPmRInsMonthCommonDTO.getFilterSubMngName();
        String isLawEq     = workCalPmRInsMonthCommonDTO.getFilterIsLawEq();
        String plfTypeId   = workCalPmRInsMonthCommonDTO.getFilterPlfTypeId();
        String plfTypeDesc = workCalPmRInsMonthCommonDTO.getFilterPlfTypeDesc();
        String wkCtrId     = workCalPmRInsMonthCommonDTO.getFilterWkCtrId();
        String wkCtrDesc   = workCalPmRInsMonthCommonDTO.getFilterWkCtrDesc();
        String equipId     = workCalPmRInsMonthCommonDTO.getFilterEquipId();
        String equipDesc   = workCalPmRInsMonthCommonDTO.getFilterEquipDesc();
        String pmNo        = workCalPmRInsMonthCommonDTO.getFilterPmNo();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getStringEqualQuery("y.is_active", "Y");
        
        query.getAndQuery("y.cycle", workCalPmRInsMonthCommonDTO.getFilterCycle());
        query.getAndQuery("y.period_type", workCalPmRInsMonthCommonDTO.getFilterPeriodType());
        
    	//법정설비여부
        if(!"".equals(isLawEq)){
        	query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getLikeQuery("a.is_law_eq", isLawEq);
            query.append("									)					");
        }
    	//예방점검기준 번호
    	query.getAndQuery("y.pm_no", pmNo);
    	//부서
    	query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, user.getCompNo());
    	//위치
    	if(!"".equals(eqLocId)||!"".equals(eqLocDesc)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqLocLevelQuery("a.eqloc_id", eqLocId, eqLocDesc, user.getCompNo());
            query.append("									)					");
        }
    	//종류
    	if(!"".equals(eqCtgId)||!"".equals(eqCtgDesc)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqCtgLevelQuery("a.eqctg_id", eqCtgId, eqCtgDesc, user.getCompNo());
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(mainMngId)||!"".equals(mainMngName)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.main_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			mainMngId, mainMngName);
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(subMngId)||!"".equals(subMngName)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.sub_mng_id", "(SELECT aa.emp_name FROM TAEMP aa WHERE aa.emp_id = a.sub_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			subMngId, subMngName);
            query.append("									)					");
        }
    	//설비
    	if(!"".equals(equipId)||!"".equals(equipDesc)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.equip_id", "a.description",equipId, equipDesc);
            query.append("									)					");
        }

    	//내/외자 구분
    	if(!"".equals(plfTypeId)||!"".equals(plfTypeDesc)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.plf_type", plfTypeId, plfTypeDesc, "PLF_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }

    	
    	
        query.getAndQuery("y.cycle", workCalPmRInsMonthCommonDTO.getCycle());
        query.getAndQuery("y.period_type", workCalPmRInsMonthCommonDTO.getPeriodType());
        query.getWkCtrLevelQuery("y.wkctr_id", wkCtrId, wkCtrDesc, user.getCompNo());

        return query.toString();
    }
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkCalPmRInsMonthListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSched(String id, User user)
    {
    	
    	QueryBuffer query = new QueryBuffer();
    	
    	String pmInsSchedId = id;
    	
    	int result = 0;
        query.append("DELETE FROM TAPMINSPOINT      ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminssched_id =  ?      ");
        Object[] objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM TAPMINSLIST       ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminssched_id =  ?      ");
        objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        
        
        query.setClear();
        query.append("DELETE FROM TAPMINSSCHED      ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminssched_id =  ?      ");
        objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        
        return  this.getJdbcTemplate().update(query.toString(),objects);
    }

    /**
     * 다음 스케쥴 생성할 리스트
     * @author kim21017
     * @version $Id: WorkCalPmRInsMonthListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsMonthCommonDTO
     * @return
     */
    public String[] nextSchedList(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("SELECT x.pminssched_id        				                                              ");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id     ");
        query.append("WHERE 1=1                                                                     			  ");
        query.append(this.getWhere(workCalPmRInsMonthCommonDTO,user));

    	return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString()));
    }
    
    
    public void SP_PM_MAKE_TO_PMI(String pminsschedId, User user ) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("begin                                                           ");
        query.append(" dbo.SP_PM_MAKE_TO_PMI '"+user.getCompNo()+"',"+pminsschedId+"  ");
        query.append("end;                                                            ");

        this.getJdbcTemplate().execute(query.toString());
    }
    
    
  
   public int updateScheduleDate(String id, String scheDate, User user)
   {
   	QueryBuffer query = new QueryBuffer();
   	
       String pmInsSchedId = id;
   	
       query.append("UPDATE TAPMINSPOINT  SET      ");
       query.append("     SCHED_DATE = ?           ");
       query.append("WHERE comp_no = ?             ");
       query.append("  AND pminssched_id =  ?      ");
       Object[] objects = new Object[]{
       		 scheDate
       		,user.getCompNo()
       		,pmInsSchedId
       };
       
       return this.getJdbcTemplate().update(query.toString(),objects);
       
   }
@Override
public List findSchedFlyinsList(
		WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user) {
	// TODO Auto-generated method stub
	return null;
}
@Override
public List findSchedRadioinsList(
		WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user) {
	// TODO Auto-generated method stub
	return null;
}
    
}
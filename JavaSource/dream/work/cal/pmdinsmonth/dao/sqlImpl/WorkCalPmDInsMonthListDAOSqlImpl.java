package dream.work.cal.pmdinsmonth.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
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
public class WorkCalPmDInsMonthListDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkCalPmDInsMonthListDAO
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
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                                                   ");
        query.append("        ''                                                               as seqNo        ");
        query.append("       ,''                                                               as isDelCheck   ");
        query.append("       ,x.pminsdsched_id                                                 as pmInsDSchedId ");
        query.append("       ,x.plan_date                                                      as planDate     ");
        query.append("       ,x.sched_date                                                     as schedDate    ");
        query.append("       ,x.actual_date                                                    as actualDate   ");
        query.append("       ,y.pm_no                                                          as pmNo         ");
        query.append("       ,y.description                                                    as pmDesc       ");
        query.append("       ,x.pmsched_status                                                 as pmInsStatusCode ");
        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmInsStatusName ");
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
        query.append("      ,SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"')    as scheduleTypeDesc");
        query.append("      ,y.cycle||y.period_type                                            as cycle           ");
        query.append("      ,y.USAGE                                                           as USAGE           ");
        query.append("      ,y.pm_id                                                           as pmId            ");
        query.append("      ,x.PMINSDLIST_ID                                                   as pmInsDListId     ");
        query.append("      ,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param  ");
        query.append("FROM TAPMINSDSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id       ");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmDInsMonthCommonDTO,user));
        query.getOrderByQuery("x.plan_date, y.description", workCalPmDInsMonthCommonDTO.getOrderBy(), workCalPmDInsMonthCommonDTO.getDirection());

        return getJdbcTemplate().queryForList(query.toString());
    }
  
    @Override
    public String findTotalCount(
            WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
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
        QuerySqlBuffer query = new QuerySqlBuffer();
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
        query.append("        where 1=1                                    ");
        query.append(this.getWhere(workCalPmDInsMonthCommonDTO,user));
        query.append("            and x.comp_no=   '"+user.getCompNo()+"'  ");
        query.append("            and x.plan_date like '"+yyyymm +"%'     ");
        query.append("       group by x.plan_date                         ");
        query.append("       ) b on a.tday = b.plan_date                  ");
        query.append("where 1=1                                            ");
        query.append("    and a.tday like '"+yyyymm +"%'                   ");
        query.append("order by a.tday                                      ");

        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.toStringArray(resultList);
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
    private String getWhere(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO ,User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        String yyyymmdd    = workCalPmDInsMonthCommonDTO.getYyyymmdd();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getStringEqualQuery("y.is_active", "Y");
        
    	query.append("  AND x.sched_date like        '"+yyyymmdd+"%'				");
    	query.getAndQuery("y.pm_no", workCalPmDInsMonthCommonDTO.getPmNo());
    	query.getDeptLevelQuery("y.dept_id", workCalPmDInsMonthCommonDTO.getDeptId(), workCalPmDInsMonthCommonDTO.getDeptDesc(), user.getCompNo());
        query.getWkCtrLevelQuery("y.wkctr_id", workCalPmDInsMonthCommonDTO.getWkCtrId(), workCalPmDInsMonthCommonDTO.getWkCtrDesc(), user.getCompNo());
        
    	
    	if("S".equals(workCalPmDInsMonthCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'S'																");
        }
        if("C".equals(workCalPmDInsMonthCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'C'																");
        }
    	//법정설비여부
        if(!"".equals(workCalPmDInsMonthCommonDTO.getIsLawEq())){
        	query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getLikeQuery("a.is_law_eq", workCalPmDInsMonthCommonDTO.getIsLawEq());
            query.append("									)					");
        }
        //설비
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getEquipId())||!"".equals(workCalPmDInsMonthCommonDTO.getEquipDesc())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.equip_id", "a.description",workCalPmDInsMonthCommonDTO.getEquipId(), workCalPmDInsMonthCommonDTO.getEquipDesc());
            query.append("									)					");
        }
    	//위치
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getEqLocId())||!"".equals(workCalPmDInsMonthCommonDTO.getEqLocDesc())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqLocLevelQuery("a.eqloc_id", workCalPmDInsMonthCommonDTO.getEqLocId(), workCalPmDInsMonthCommonDTO.getEqLocDesc(), user.getCompNo());
            query.append("									)					");
        }
    	//종류
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getEqCtgId())||!"".equals(workCalPmDInsMonthCommonDTO.getEqCtgDesc())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqCtgLevelQuery("a.eqctg_id", workCalPmDInsMonthCommonDTO.getEqCtgId(), workCalPmDInsMonthCommonDTO.getEqCtgDesc(), user.getCompNo());
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getMainMngId())||!"".equals(workCalPmDInsMonthCommonDTO.getMainMngName())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.main_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmDInsMonthCommonDTO.getMainMngId(), workCalPmDInsMonthCommonDTO.getMainMngName());
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getSubMngId())||!"".equals(workCalPmDInsMonthCommonDTO.getSubMngName())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.sub_mng_id", "(SELECT aa.emp_name FROM TAEMP aa WHERE aa.emp_id = a.sub_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmDInsMonthCommonDTO.getSubMngId(), workCalPmDInsMonthCommonDTO.getSubMngName());
            query.append("									)					");
        }
    	//내/외자 구분
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getPlfTypeId())||!"".equals(workCalPmDInsMonthCommonDTO.getPlfTypeDesc())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.plf_type", workCalPmDInsMonthCommonDTO.getPlfTypeId(), workCalPmDInsMonthCommonDTO.getPlfTypeDesc(), "PLF_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(workCalPmDInsMonthCommonDTO.getEqCtgTypeId())||!"".equals(workCalPmDInsMonthCommonDTO.getEqCtgTypeDesc())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.eqctg_type", workCalPmDInsMonthCommonDTO.getEqCtgTypeId(), workCalPmDInsMonthCommonDTO.getEqCtgTypeDesc(), "EQCTG_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }

        return query.toString();
    }
    
    
    public int deleteSched(String id, User user)
    {
    	
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	String pmInsSchedId = id;
    	
    	int result = 0;
        query.append("DELETE FROM TAPMINSDPOINT      ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminsdsched_id =  ?      ");
        Object[] objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM TAPMINSDLIST       ");
        query.append("WHERE comp_no = ?             ");
        query.append("  AND pminsdsched_id =  ?      ");
        objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        
        
        query.setClear();
        query.append("DELETE FROM TAPMINSDSCHED      ");
        query.append("WHERE comp_no = ?              ");
        query.append("  AND pminsdsched_id =  ?      ");
        objects = new Object[]{
        		user.getCompNo()
        		,pmInsSchedId
        };
        
        return  this.getJdbcTemplate().update(query.toString(),objects);
    }

	@Override
	public String[] nextSchedList(
			WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void SP_PM_MAKE_TO_PMIDAY(String pminsdschedId, User user)
			throws Exception {
		// TODO Auto-generated method stub
		
	}
    
}
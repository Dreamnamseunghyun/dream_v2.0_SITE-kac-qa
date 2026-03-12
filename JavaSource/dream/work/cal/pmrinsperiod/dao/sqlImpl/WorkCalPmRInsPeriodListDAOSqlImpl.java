package dream.work.cal.pmrinsperiod.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import dream.work.cal.pmrinsperiod.dao.WorkCalPmRInsPeriodListDAO;
import dream.work.cal.pmrinsperiod.dto.WorkCalPmRInsPeriodCommonDTO;

/**
 * 예방작업일정(기간) - 목록 dao
 * @author  kim21017
 * @version $Id: WorkCalPmRInsPeriodListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workCalPmRInsPeriodListDAOTarget"
 * @spring.txbn id="workCalPmRInsPeriodListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkCalPmRInsPeriodListDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkCalPmRInsPeriodListDAO
{
	/**
     * grid find
     * @author  kim21017
     * @version $Id: WorkCalPmRInsPeriodListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsPeriodCommonDTO
     * @return List
     */
    public List findSchedList(WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user)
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
        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmInsStatusName ");
        query.append("       ,(SELECT aa.description from TAEQUIPMENT aa                                          ");
        query.append("          WHERE x.comp_no = aa.comp_no                                                      ");
        query.append("                AND x.equip_id = aa.equip_id)                            as equipDesc       ");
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
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id     ");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmRInsPeriodCommonDTO, user));
        query.getOrderByQuery("x.plan_date, y.description", workCalPmRInsPeriodCommonDTO.getOrderBy(), workCalPmRInsPeriodCommonDTO.getDirection());

        return getJdbcTemplate().queryForList(query.toString());
    }
    @Override
    public String findTotalCount(
            WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO,
            User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: WorkCalPmRInsPeriodListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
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
    private String getWhere(WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getStringEqualQuery("y.is_active", "Y");
        //날짜 전체 검색(리스트조회 사용)
        query.getAndDateQuery("x.plan_date", workCalPmRInsPeriodCommonDTO.getFilterStartDate(), workCalPmRInsPeriodCommonDTO.getFilterEndDate());
    	query.getAndQuery("y.pm_no", workCalPmRInsPeriodCommonDTO.getFilterPmNo());
    	query.getDeptLevelQuery("y.dept_id", workCalPmRInsPeriodCommonDTO.getFilterDeptId(), workCalPmRInsPeriodCommonDTO.getFilterDeptDesc(), user.getCompNo());
        query.getWkCtrLevelQuery("y.wkctr_id", workCalPmRInsPeriodCommonDTO.getFilterWkCtrId(), workCalPmRInsPeriodCommonDTO.getFilterWkCtrDesc(), user.getCompNo());
        
    	
    	//법정설비여부
        if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterIsLawEq())){
        	query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getLikeQuery("a.is_law_eq", workCalPmRInsPeriodCommonDTO.getFilterIsLawEq());
            query.append("									)					");
        }
        //설비
    	if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEquipId())||!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEquipDesc())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.equip_id", "a.description",workCalPmRInsPeriodCommonDTO.getFilterEquipId(), workCalPmRInsPeriodCommonDTO.getFilterEquipDesc());
            query.append("									)					");
        }
    	//위치
    	if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEqLocId())||!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEqLocDesc())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqLocLevelQuery("a.eqloc_id", workCalPmRInsPeriodCommonDTO.getFilterEqLocId(), workCalPmRInsPeriodCommonDTO.getFilterEqLocDesc(), user.getCompNo());
            query.append("									)					");
        }
    	//종류
    	if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEqCtgId())||!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEqCtgDesc())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqCtgLevelQuery("a.eqctg_id", workCalPmRInsPeriodCommonDTO.getFilterEqCtgId(), workCalPmRInsPeriodCommonDTO.getFilterEqCtgDesc(), user.getCompNo());
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterMainMngId())||!"".equals(workCalPmRInsPeriodCommonDTO.getFilterMainMngName())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.main_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmRInsPeriodCommonDTO.getFilterMainMngId(), workCalPmRInsPeriodCommonDTO.getFilterMainMngName());
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterSubMngId())||!"".equals(workCalPmRInsPeriodCommonDTO.getFilterSubMngName())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getCodeLikeQuery("a.sub_mng_id", "(SELECT aa.emp_name FROM TAEMP aa WHERE aa.emp_id = a.sub_mng_id AND aa.comp_no='"+user.getCompNo()+"')",
        			workCalPmRInsPeriodCommonDTO.getFilterSubMngId(), workCalPmRInsPeriodCommonDTO.getFilterSubMngName());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEqCtgTypeId())||!"".equals(workCalPmRInsPeriodCommonDTO.getFilterEqCtgTypeDesc())){
    		query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getSysCdQuery("a.eqctg_type", workCalPmRInsPeriodCommonDTO.getFilterEqCtgTypeId(), workCalPmRInsPeriodCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", user.getCompNo(),user.getLangId());
            query.append("									)					");
        }
        
        return query.toString();
    }



    /**
     * delete
     * @author kim21017
     * @version $Id: WorkCalPmRInsPeriodListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param id
     * @param compNo
     * @return
     */
    public boolean canDeleteWorkOrder(String id, String compNo)
    {

    	QueryBuffer query = new QueryBuffer();

    	String pmSchedId = id;

    	query.append("select 1                                                ");
    	query.append("from taworkorder                                        ");
    	query.append("where comp_no = ?                                       ");
    	query.append("      and wo_status = 'P'                               ");
    	query.append("      and wkor_id = (select wkor_id                     ");
    	query.append("                     from TAPMSCHED                     ");
    	query.append("                     where comp_no = ?                  ");
    	query.append("                          and pmsched_id = ?            ");
    	query.append("                     )                                  ");


        Object[] objects = new Object[] {
        		compNo
        		,compNo
        		,pmSchedId
        };

        List resultList = this.getJdbcTemplate().queryForList(query.toString(), objects);
        return QueryBuffer.haveData(resultList);

    }


    /**
     * delete
     * @author kim21017
     * @version $Id: WorkCalPmRInsPeriodListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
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

        return result;

        

    }
    
    public int updateDetail(String id, String scheDate, User user)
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
			WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public List findSchedRadioinsList(
			WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}

}
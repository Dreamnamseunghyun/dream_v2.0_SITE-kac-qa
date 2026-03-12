package dream.work.cal.pmrinsyear.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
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
public class WorkCalPmRInsYearListDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkCalPmRInsYearListDAO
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
        query.append("           ,sum(case when x.plan_date like '"+ yyyy + "' || '01%' then 1 else 0 end) as m01    ");
        query.append("           ,sum(case when x.plan_date like '"+ yyyy + "' || '02%' then 1 else 0 end) as m02    ");
        query.append("           ,sum(case when x.plan_date like '"+ yyyy + "' || '03%' then 1 else 0 end) as m03    ");
        query.append("           ,sum(case when x.plan_date like '"+ yyyy + "' || '04%' then 1 else 0 end) as m04    ");
        query.append("           ,sum(case when x.plan_date like '"+ yyyy + "' || '05%' then 1 else 0 end) as m05    ");
        query.append("           ,sum(case when x.plan_date like '"+ yyyy + "' || '06%' then 1 else 0 end) as m06    ");
        query.append("           ,sum(case when x.plan_date like '"+ yyyy + "' || '07%' then 1 else 0 end) as m07    ");
        query.append("           ,sum(case when x.plan_date like '"+ yyyy + "' || '08%' then 1 else 0 end) as m08    ");
        query.append("           ,sum(case when x.plan_date like '"+ yyyy + "' || '09%' then 1 else 0 end) as m09    ");
        query.append("           ,sum(case when x.plan_date like '"+ yyyy + "' || '10%' then 1 else 0 end) as m10    ");
        query.append("           ,sum(case when x.plan_date like '"+ yyyy + "' || '11%' then 1 else 0 end) as m11    ");
        query.append("           ,sum(case when x.plan_date like '"+ yyyy + "' || '12%' then 1 else 0 end) as m12    ");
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

    
    private String getWhereByTotalCount(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String yyyy        = workCalPmRInsYearCommonDTO.getFilterYear();
        String deptId      = workCalPmRInsYearCommonDTO.getFilterDeptId();
        String deptDesc    = workCalPmRInsYearCommonDTO.getFilterDeptDesc();
        String eqLocId     = workCalPmRInsYearCommonDTO.getFilterEqLocId();
        String eqLocDesc   = workCalPmRInsYearCommonDTO.getFilterEqLocDesc();
        String eqCtgId     = workCalPmRInsYearCommonDTO.getFilterEqCtgId();
        String eqCtgDesc   = workCalPmRInsYearCommonDTO.getFilterEqCtgDesc();
        String eqCtgTypeId     = workCalPmRInsYearCommonDTO.getFilterEqCtgTypeId();
        String eqCtgTypeDesc   = workCalPmRInsYearCommonDTO.getFilterEqCtgTypeDesc();
        String mainMngId   = workCalPmRInsYearCommonDTO.getFilterMainMngId();
        String mainMngName = workCalPmRInsYearCommonDTO.getFilterMainMngName();
        String subMngId    = workCalPmRInsYearCommonDTO.getFilterSubMngId();
        String subMngName  = workCalPmRInsYearCommonDTO.getFilterSubMngName();
        String isLawEq     = workCalPmRInsYearCommonDTO.getFilterIsLawEq();
        String plfTypeId   = workCalPmRInsYearCommonDTO.getFilterPlfTypeId();
        String plfTypeDesc = workCalPmRInsYearCommonDTO.getFilterPlfTypeDesc();
        String wkCtrId     = workCalPmRInsYearCommonDTO.getFilterWkCtrId();
        String wkCtrDesc   = workCalPmRInsYearCommonDTO.getFilterWkCtrDesc();
        String equipId     = workCalPmRInsYearCommonDTO.getFilterEquipId();
        String equipDesc   = workCalPmRInsYearCommonDTO.getFilterEquipDesc();
        String pmNo       = workCalPmRInsYearCommonDTO.getFilterPmNo();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getStringEqualQuery("y.is_active", "Y");
        query.append("  AND x.plan_date like '"+yyyy+"%'				        ");
    	//법정설비여부
        if(!"".equals(isLawEq)){
        	query.append("AND x.equip_id IN (SELECT a.equip_id						");
        	query.append("					 FROM  TAEQUIPMENT a            		");
        	query.append("					 WHERE 1=1                    			");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getLikeQuery("a.is_law_eq", isLawEq);
            query.append("									)					");
        }
    	//pmNo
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
        	query.getSysCdQuery("a.plf_type", plfTypeId, plfTypeDesc, "PLF_TYPE", user.getCompNo()  ,user.getLangId());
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
    	//작업그룹
    	query.getWkCtrLevelQuery("y.wkctr_id", wkCtrId, wkCtrDesc, user.getCompNo());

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
        query.append("SELECT                                                                                   ");
        query.append("        ''                                                               as seqNo        ");
        query.append("       ,''                                                               as isDelCheck   ");
        query.append("       ,x.pminssched_id                                                  as pmInsSchedId ");
        query.append("       ,x.plan_date                                                      as planDate     ");
        query.append("       ,x.sched_date                                                     as schedDate    ");
        query.append("       ,x.actual_date                                                    as completeDate ");
        query.append("       ,y.pm_no                                                          as pmNo         ");
        query.append("       ,y.description                                                    as pmDesc       ");
        query.append("       ,x.pmsched_status                                                 as pmStatusCode ");
        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') as pmSchedStatus ");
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
        query.append("      ,x.PMINSLIST_ID                                                    as pmInsListId     ");
        query.append("		,(SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type+'_TYPE') param  ");
        query.append("FROM TAPMINSSCHED x inner join TAPMLST y on x.comp_no = y.comp_no and x.pm_id = y.pm_id     ");
        query.append("WHERE 1=1                                                                                   ");
        query.append(this.getWhere(workCalPmRInsYearCommonDTO,user));
        query.getOrderByQuery("x.plan_date, y.description", workCalPmRInsYearCommonDTO.getOrderBy(), workCalPmRInsYearCommonDTO.getDirection());

//        return getJdbcTemplate().queryForList(query.toString());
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
        
        
    	query.append("  AND x.comp_no 				= '"+compNo+"'				");
    	query.append("  AND x.plan_date like        '"+yyyymm+"%'				");
    	
    	if("S".equals(workCalPmRInsYearCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'S'																");
        }
        if("C".equals(workCalPmRInsYearCommonDTO.getSchedType())){
        	query.append("  AND x.pmsched_status = 'C'																");
        }
        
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
        	query.getCodeLikeQuery("b.equip_id", "b.description", equipId, equipDesc);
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
    	//작업그룹
    	query.getWkCtrLevelQuery("y.wkctr_id", wkCtrId, wkCtrDesc, compNo);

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
     * delete
     * @author kim21017
     * @version $Id: WorkCalPmRInsYearListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param id
     * @param compNo
     * @return
     */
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
	public List findSchedMonthlyFlyinsList(
			WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public List findSchedMonthlyRadioinsList(
			WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public List<Map> findYearlyList(WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public int updatePlanDetail(String id, String scheDate, User user) {
		// TODO Auto-generated method stub
		return 0;
	}


	@Override
	public int updateWkorDetail(String id, String wkorDate, User user) {
		// TODO Auto-generated method stub
		return 0;
	}
    
    
}
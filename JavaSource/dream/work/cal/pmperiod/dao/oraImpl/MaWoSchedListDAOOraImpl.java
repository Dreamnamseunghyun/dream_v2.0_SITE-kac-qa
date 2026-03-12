package dream.work.cal.pmperiod.dao.oraImpl;

import java.util.ArrayList;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.cal.pmperiod.dao.MaWoSchedListDAO;
import dream.work.cal.pmperiod.dto.MaWoSchedCommonDTO;

/**
 * 예방작업일정(기간) - 목록 dao
 * @author  kim21017
 * @version $Id: MaWoSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoSchedListDAOTarget"
 * @spring.txbn id="maWoSchedListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoSchedListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoSchedListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoSchedCommonDTO
     * @return List
     */
    public List findSchedList(MaWoSchedCommonDTO maWoSchedCommonDTO, User user)
    {

        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                   															");
        query.append("       '' seqNo,																	");
        query.append("		 '' isDelCheck,																");
        query.append("       x.pmsched_id pmSchedId,      												");
        query.getDate("x.plan_date", "planDate");
        query.append(",																					");
        query.getDate("x.sched_date", "schedDate");
        query.append(",																					");
        query.getDate("x.actual_date", "completeDate");
        query.append(",																					");
        query.append("       y.pm_no pmNo,        														");
        query.append("       SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') pmSchedStatus,	");
        query.append("       y.description pmDesc,														");
        query.append("		(SELECT TO_CHAR(WM_CONCAT(DECODE(b.eqctg_type,'MD','('||b.old_eq_no||')'||b.description,b.description)))									");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b											");
        query.append("			WHERE a.comp_no = b.comp_no												");
        query.append("				AND a.equip_id = b.equip_id											");
        query.append("				AND a.pm_id = y.pm_id												");
        query.append("				AND a.comp_no = y.comp_no											");
        query.append("			GROUP By a.comp_no, a.pm_id	) AS equipDesc,								");
        query.append("       (SELECT description														");
        query.append("          FROM TADEPT																");
        query.append("         WHERE comp_no = y.comp_no												");
        query.append("           AND dept_id = y.dept_id) deptDesc,										");
        query.append("		 (SELECT description														");
        query.append("		  FROM TAWKCTR																");
        query.append("		  WHERE comp_no = y.comp_no													");
        query.append("		  AND wkctr_id = y.wkctr_id) 						wkCtrDesc,				");
        query.append("       SFACODE_TO_DESC(y.pm_type,y.wo_type||'_TYPE','SYS','','"+user.getLangId()+"') pmTypeDesc,			");
        query.append("       y.pm_type pmType,															");
        query.append("       SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"') scheduleTypeDesc,	");
        query.append("       y.cycle||y.period_type cycle,												");
        query.append("       y.USAGE USAGE,                                                             ");
        query.append("       (SELECT wo_status                                                          ");
        query.append("           FROM TAWORKORDER                                                       ");
        query.append("          WHERE comp_no = x.comp_no                                               ");
        query.append("            AND wkor_id = x.wkor_id) woStatus,                                    ");
        query.append("       x.pmsched_status pmStatusCode,                                             ");
        query.append("        y.pm_id pmId,                                                             ");
        query.append("       (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param,  ");
        query.append("		(SELECT (SELECT b.param1 FROM TACDSYSD b WHERE b.list_type=a.wo_type||'_TYPE' AND b.cdsysd_no= a.pm_type)	");
        query.append("		FROM TAWORKORDER a															");
        query.append("		WHERE a.comp_no = x.comp_no													");
        query.append("		AND a.wkor_id = x.wkor_id	)										woparam,");
        query.append("       x.wkor_id wkorId                                                           ");
        query.append("FROM TAPMSCHED x, TAPMLST y														");
        query.append("WHERE x.comp_no  = y.comp_no														");
        query.append("  AND x.pm_id    = y.pm_id														");
        query.append(this.getWhere(maWoSchedCommonDTO, user));
        
        query.getOrderByQuery("x.sched_date, y.description", maWoSchedCommonDTO.getOrderBy(), maWoSchedCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maWoSchedCommonDTO.getIsLoadMaxCount(), maWoSchedCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(MaWoSchedCommonDTO maWoSchedCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoSchedCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM TAPMSCHED x, TAPMLST y                                                      ");
        query.append("WHERE x.comp_no  = y.comp_no                                                      ");
        query.append("  AND x.pm_id    = y.pm_id                                                        ");
        query.append(this.getWhere(maWoSchedCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaWoSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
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
    private String getWhere(MaWoSchedCommonDTO maWoSchedCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        //날짜 전체 검색(리스트조회 사용)
        query.getAndDateQuery("x.plan_date", maWoSchedCommonDTO.getFilterStartDate(), maWoSchedCommonDTO.getFilterEndDate());
        
        //예방점검기준 번호
    	query.getAndQuery("y.pm_no", maWoSchedCommonDTO.getFilterPmNo());
    	
    	//부서
    	query.getDeptLevelQuery("y.dept_id", maWoSchedCommonDTO.getFilterDeptId(), maWoSchedCommonDTO.getFilterDeptDesc(), maWoSchedCommonDTO.getCompNo());
    	
    	//설비
    	if(!"".equals(maWoSchedCommonDTO.getFilterEquipId())||!"".equals(maWoSchedCommonDTO.getFilterEquipDesc())){
        	query.append("AND y.pm_id IN (SELECT a.pm_id  						");
	    	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
	    	query.append("					WHERE a.comp_no = b.comp_no			");
	    	query.append("					  AND a.equip_id = b.equip_id		");
	    	query.getStringEqualQuery("a.comp_no", maWoSchedCommonDTO.getCompNo());
	    	query.getCodeLikeQuery("b.equip_id", "b.description", maWoSchedCommonDTO.getFilterEquipId(), maWoSchedCommonDTO.getFilterEquipDesc());
	        query.append("									)					");
	    }
    	
    	//위치
    	if(!"".equals(maWoSchedCommonDTO.getFilterEqLocId())||!"".equals(maWoSchedCommonDTO.getFilterEqLocDesc())){
        	query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", maWoSchedCommonDTO.getCompNo());
        	query.getEqLocLevelQuery("b.eqloc_id", maWoSchedCommonDTO.getFilterEqLocId(), maWoSchedCommonDTO.getFilterEqLocDesc(), maWoSchedCommonDTO.getCompNo());
            query.append("									)					");
        }
    	
    	//종류
    	if(!"".equals(maWoSchedCommonDTO.getFilterEqCtgId())||!"".equals(maWoSchedCommonDTO.getFilterEqCtgDesc())){
        	query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", maWoSchedCommonDTO.getCompNo());
        	query.getEqCtgLevelQuery("b.eqctg_id", maWoSchedCommonDTO.getFilterEqCtgId(), maWoSchedCommonDTO.getFilterEqCtgDesc(), maWoSchedCommonDTO.getCompNo());
            query.append("									)					");
        }

    	//설비유형 
    	if(!"".equals(maWoSchedCommonDTO.getFilterEqCtgTypeId())||!"".equals(maWoSchedCommonDTO.getFilterEqCtgTypeDesc())){
        	query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", maWoSchedCommonDTO.getCompNo());
        	query.getSysCdQuery("b.eqctg_type", maWoSchedCommonDTO.getFilterEqCtgTypeId(), maWoSchedCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", maWoSchedCommonDTO.getCompNo(),user.getLangId());
            query.append("									)					");
        }
    	//법정설비여부
        if(!"".equals(maWoSchedCommonDTO.getFilterIsLawEq())){
        	query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", maWoSchedCommonDTO.getCompNo());
        	query.getLikeQuery("b.is_law_eq", maWoSchedCommonDTO.getFilterIsLawEq());
            query.append("									)					");
        }
        
      //담당자(정)
    	if(!"".equals(maWoSchedCommonDTO.getFilterMainMngId())||!"".equals(maWoSchedCommonDTO.getFilterMainMngName())){
        	query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", maWoSchedCommonDTO.getCompNo());
        	query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+maWoSchedCommonDTO.getCompNo()+"')", 
        			maWoSchedCommonDTO.getFilterMainMngId(), maWoSchedCommonDTO.getFilterMainMngName());
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(maWoSchedCommonDTO.getFilterSubMngId())||!"".equals(maWoSchedCommonDTO.getFilterSubMngName())){
        	query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", maWoSchedCommonDTO.getCompNo());
        	query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+maWoSchedCommonDTO.getCompNo()+"')", 
        			maWoSchedCommonDTO.getFilterSubMngId(), maWoSchedCommonDTO.getFilterSubMngName());
            query.append("									)					");
        }
    	
    	//작업형태
    	query.getSysCdQuery("y.pm_type", maWoSchedCommonDTO.getFilterPmTypeId(), maWoSchedCommonDTO.getFilterPmTypeDesc(), "y.wo_type||'_TYPE'", maWoSchedCommonDTO.getCompNo(),user.getLangId());
    	
    	//작업종류
    	query.getSysCdQuery("y.wo_type", maWoSchedCommonDTO.getFilterWoTypeId(), maWoSchedCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", maWoSchedCommonDTO.getCompNo(),user.getLangId());
    	//작업그룹
    	query.getWkCtrLevelQuery("y.wkctr_id", maWoSchedCommonDTO.getFilterWkCtrId(), maWoSchedCommonDTO.getFilterWkCtrDesc(), maWoSchedCommonDTO.getCompNo());
        return query.toString();
    }
    
    
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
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
     * @version $Id: MaWoSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSched(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	String pmSchedId = id;
    	int result = 0;
        query.append("DELETE FROM tawopoint      ");
        query.append("WHERE comp_no = ?          ");
        query.append("  AND wkor_id = (select wkor_id from TAPMSCHED    ");
        query.append("                 where comp_no = ?                ");
        query.append("                     and pmsched_id = ?           ");
        query.append("                )                                 ");
        Object[] objects = new Object[]{
        		compNo
        		,compNo
        		,pmSchedId
        };

        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        
        query.setClear();
        query.append("DELETE FROM TAWOSTPOINT    ");
        query.append("WHERE comp_no = ?          ");
        query.append("  AND wkor_id = (select wkor_id from TAPMSCHED    ");
        query.append("                 where comp_no = ?                ");
        query.append("                     and pmsched_id = ?           ");
        query.append("                )                                 ");
        objects = new Object[]{
        		compNo
        		,compNo
        		,pmSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM tawoparts      ");
        query.append("WHERE comp_no = ?          ");
        query.append("  AND wkor_id = (select wkor_id from TAPMSCHED    ");
        query.append("                 where comp_no = ?                ");
        query.append("                     and pmsched_id = ?           ");
        query.append("                )                                 ");
        objects = new Object[]{
        		compNo
        		,compNo
        		,pmSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM tawoequip      ");
        query.append("WHERE comp_no = ?          ");
        query.append("  AND wkor_id = (select wkor_id from TAPMSCHED    ");
        query.append("                 where comp_no = ?                ");
        query.append("                     and pmsched_id = ?           ");
        query.append("                )                                 ");
        objects = new Object[]{
        		compNo
        		,compNo
        		,pmSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM tawocraft      ");
        query.append("WHERE comp_no = ?          ");
        query.append("  AND wkor_id = (select wkor_id from TAPMSCHED    ");
        query.append("                 where comp_no = ?                ");
        query.append("                     and pmsched_id = ?           ");
        query.append("                )                                 ");
        objects = new Object[]{
        		compNo
        		,compNo
        		,pmSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM taworkorder      ");
        query.append("WHERE comp_no = ?          ");
        query.append("  AND wkor_id = (select wkor_id from TAPMSCHED    ");
        query.append("                 where comp_no = ?                ");
        query.append("                     and pmsched_id = ?           ");
        query.append("                )                                 ");
        objects = new Object[]{
        		compNo
        		,compNo
        		,pmSchedId
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        query.setClear();
        query.append("DELETE FROM TAPMSCHED      ");
        query.append("WHERE pmsched_id = ?       ");
        query.append("  AND comp_no    = ?	     ");
        objects = new Object[]{
        		pmSchedId
                ,compNo
        };
        result = this.getJdbcTemplate().update(query.toString(),objects);
        
        return result;
        
        
    }
    

    
    /**
     * 작업일정계획상태 변경
     * @author kim21017
     * @version $Id: MaWoSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmschedList
     * @param maWoSchedCommonDTO
     * @param type
     * @param id
     * @return
     */
    public int updatePmSchedStatus(ArrayList<String> pmschedList, MaWoSchedCommonDTO maWoSchedCommonDTO, String type, String id)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAPMSCHED x SET x.pmsched_status = 'S'								");
    	query.append("						,x.wkor_id = (SELECT wkor_id						");
    	query.append("										FROM TAWORKORDER					");
    	query.append("									   WHERE comp_no = x.comp_no			");
    	query.append("									     AND pmsched_id = x.pmsched_id)		");
    	query.append("WHERE 1=1 																");
    	if("DAILY".equals(type)){
        	query.append("		   AND x.pmsched_id = "+id+"										");
    	}else{
        	query.append("  AND x.pmsched_id IN (																				");
        	if(pmschedList!=null&&pmschedList.size()>0){
        		for (int i = 0; i < pmschedList.size(); i++) {
        			if(i!=0)query.append(",");
        			
        			query.append(""+pmschedList.get(i));
    			}
        	}else{
        		query.append("-1");
        	}
        	query.append("		)																							");
    	}
    	query.append("  AND (SELECT is_active 													");
    	query.append("		   FROM TAPMLST														");
    	query.append("		   WHERE comp_no = x.comp_no										");
    	query.append("			 AND pm_id = x.pm_id) = 'Y'										");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
}
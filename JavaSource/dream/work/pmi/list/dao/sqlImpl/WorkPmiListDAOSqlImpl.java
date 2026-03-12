package dream.work.pmi.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.work.pmi.list.dao.WorkPmiListDAO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;

/**
 * 점검작업 - 목록 dao
 * @author  kim21017
 * @version $Id: WorkPmiListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workPmiListDAOTarget"
 * @spring.txbn id="workPmiListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiListDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkPmiListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkPmiListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @return List
     */
    public List findList(WorkPmiCommonDTO workPmiCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = workPmiCommonDTO.getCompNo();
        
        query.append("SELECT																		");
        query.append("		''															seqNo		");
        query.append("		,''															isDelCheck	");
        query.append("      ,x.description         													");
        query.append("		,x.wkor_date												wkorDate	");
        query.append("		,(SELECT item_no														");
        query.append("		   FROM TAEQUIPMENT														");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND equip_id = x.equip_id) 								itemNo		");
        query.append("		,(SELECT description													");
        query.append("		    FROM TAEQUIPMENT													");
        query.append("		   WHERE comp_no = x.comp_no											");
        query.append("			 AND equip_id = x.equip_id) 							equipDesc	");
        query.append("		,dbo.SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"')			shiftDesc			");
        query.append("		,(SELECT description													");
        query.append("		    FROM TADEPT															");
        query.append("		   WHERE comp_no = x.comp_no											");
        query.append("			 AND dept_id = x.dept_id) 								deptDesc	");
        query.append("		,dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+user.getLangId()+"') 				pmTypeDesc			");
        query.append("		,dbo.SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"')	pmschedStatusDesc	");
        query.append("		,x.work_time												wkorTime	");
        query.append("		,(SELECT emp_name														");
        query.append("		   FROM TAEMP															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND emp_id = x.emp_id) 									empDesc		");
        query.append("		,x.remark																");
        query.append("		,x.pminslist_id												pminslistId	");
        query.append("FROM  TAPMINSLIST x															");
        query.append("WHERE 1=1																		");
        query.append("  AND x.comp_no = '"+compNo+"'												");
        query.append(this.getWhere(workPmiCommonDTO,user));
//        query.append("ORDER by x.wo_no																");
        query.getOrderByQuery("4 DESC", workPmiCommonDTO.getOrderBy(), workPmiCommonDTO.getDirection());
        
//        return getJdbcTemplate().queryForList(query.toString());        
        return getJdbcTemplate().queryForList(query.toString(workPmiCommonDTO.getIsLoadMaxCount(), workPmiCommonDTO.getFirstRow()));
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkPmiListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
		
    	query.append("DELETE FROM TAPMINSLIST				");
    	query.append("WHERE pminslist_id = '"+id+"'			");
    	query.append("  AND comp_no		 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deletePoint(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAPMINSPOINT				");
    	query.append("WHERE pminslist_id	= '"+id+"'		");
    	query.append("  AND comp_no			= '"+compNo+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }

    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: WorkPmiListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(WorkPmiCommonDTO workPmiCommonDTO, User user)
    {        
    	String lang = user.getLangId();
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        String startDate = workPmiCommonDTO.getFilterStartDate();
        String endDate = workPmiCommonDTO.getFilterEndDate();
        String compNo  =workPmiCommonDTO.getCompNo();

        if (!"".equals(workPmiCommonDTO.getPminslistId()))
        {
            query.getAndQuery("x.pminslist_id", workPmiCommonDTO.getPminslistId());
            return query.toString();
        }
        //점검일자
        query.getAndDateQuery("x.wkor_date", startDate, endDate);
        //법정설비
        if(!"".equals(workPmiCommonDTO.getFilterIsLawEq())){
        	query.append("AND EXISTS (SELECT 1  					");
        	query.append("				FROM TAEQUIPMENT			");
        	query.append("			   WHERE 1=1					");
        	query.append("			   	 AND equip_id = x.equip_id	");
        	query.getStringEqualQuery("comp_no", compNo);
        	query.getAndQuery("is_law_eq", workPmiCommonDTO.getFilterIsLawEq());
        	query.append("			  )								");
        }
    	//작업종류
    	query.getSysCdQuery("x.wo_type", workPmiCommonDTO.getFilterWoTypeId(), workPmiCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", compNo,lang);
    	//작업형태
    	query.getSysCdQuery("x.pm_type", workPmiCommonDTO.getFilterPmTypeId(), workPmiCommonDTO.getFilterPmTypeDesc(), "x.wo_type+'_TYPE'", compNo,lang);
        //예방작업번호
    	if(!"".equals(workPmiCommonDTO.getFilterPmNo())){
    		query.append("AND EXISTS (SELECT 1  			");
        	query.append("				FROM TAPMLST		");
        	query.append("			   WHERE 1=1			");
        	query.append("			   	 AND pm_id=x.pm_id	");
        	query.getStringEqualQuery("comp_no", compNo);
        	query.getAndQuery("pm_no", workPmiCommonDTO.getFilterPmNo());
        	query.append("			 )						");
    	}
        //부서
        query.getDeptLevelQuery("x.dept_id", workPmiCommonDTO.getFilterDeptId(), workPmiCommonDTO.getFilterDeptDesc(), compNo);
        //설비
        if(!"".equals(workPmiCommonDTO.getFilterEquipId())||!"".equals(workPmiCommonDTO.getFilterEquipDesc())){
        	query.append("AND x.equip_id = (SELECT a.equip_id  						");
        	query.append("					FROM TAEQUIPMENT 						");
        	query.append("					WHERE 1=1								");
        	query.getStringEqualQuery("comp_no", compNo);
        	query.getCodeLikeQuery("b.equip_id", "b.description+b.item_no", workPmiCommonDTO.getFilterEquipId(), workPmiCommonDTO.getFilterEquipDesc());
            query.append("					)										");
        }
        //관리자(정)
        if(!"".equals(workPmiCommonDTO.getFilterMainMngId())||!"".equals(workPmiCommonDTO.getFilterMainMngName())){
        	query.append("AND x.equip_id IN (SELECT b.equip_id  					");
        	query.append("					   FROM TAEQUIPMENT	b					");
        	query.getStringEqualQuery("b.comp_no", compNo);
        	query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')", 
            		workPmiCommonDTO.getFilterMainMngId(), workPmiCommonDTO.getFilterMainMngName());
            query.append("					)										");
        }
        //관리자(부)
        if(!"".equals(workPmiCommonDTO.getFilterSubMngId())||!"".equals(workPmiCommonDTO.getFilterSubMngName())){
        	query.append("AND x.equip_id IN (SELECT b.equip_id  					");
        	query.append("					   FROM TAEQUIPMENT	b					");
        	query.getStringEqualQuery("b.comp_no", compNo);
        	query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')", 
            		workPmiCommonDTO.getFilterSubMngId(), workPmiCommonDTO.getFilterSubMngName());
            query.append("					)										");
        }
        
        //설비유형
        if(!"".equals(workPmiCommonDTO.getFilterEqCtgTypeId())||!"".equals(workPmiCommonDTO.getFilterEqCtgTypeDesc())){
        	query.append("AND x.equip_id IN (SELECT b.equip_id  					");
        	query.append("					   FROM TAEQUIPMENT	b					");
        	query.getStringEqualQuery("b.comp_no", compNo);
        	query.getSysCdQuery("b.eqctg_type", workPmiCommonDTO.getFilterEqCtgTypeId(), workPmiCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", compNo,lang);
            query.append("					)										");
        }
        //위치
        if(!"".equals(workPmiCommonDTO.getFilterEqLocId())||!"".equals(workPmiCommonDTO.getFilterEqLocDesc())){
        	query.append("AND x.equip_id IN (SELECT b.equip_id  					");
        	query.append("					   FROM TAEQUIPMENT	b					");
        	query.getStringEqualQuery("b.comp_no", compNo);
        	query.getEqLocLevelQuery("b.eqloc_id", workPmiCommonDTO.getFilterEqLocId(), workPmiCommonDTO.getFilterEqLocDesc(), compNo);
            query.append("					)										");
        }
        //종류
        if(!"".equals(workPmiCommonDTO.getFilterEqCtgId())||!"".equals(workPmiCommonDTO.getFilterEqCtgDesc())){
        	query.append("AND x.equip_id IN (SELECT b.equip_id  					");
        	query.append("					   FROM TAEQUIPMENT	b					");
        	query.getStringEqualQuery("b.comp_no", compNo);
        	query.getEqCtgLevelQuery("b.eqctg_id", workPmiCommonDTO.getFilterEqCtgId(), workPmiCommonDTO.getFilterEqCtgDesc(), compNo);
            query.append("					)										");
        }
        
        query.getWkCtrLevelQuery("x.wkctr_id", workPmiCommonDTO.getFilterWkCtrId(), workPmiCommonDTO.getFilterWkCtrDesc(), compNo);
        
        return query.toString();
    }

    public String findTotalCount(WorkPmiCommonDTO workPmiCommonDTO,User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = workPmiCommonDTO.getCompNo();
        
        query.append("SELECT                                                                        ");
        query.append("      COUNT(1)                                                                ");
        query.append("FROM TAWORKORDER x                                                            ");
        query.append("WHERE 1=1                                                                     ");
        query.append("  AND  x.comp_no = '"+compNo+"'                                               ");
        query.append(this.getWhere(workPmiCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.listToString(resultList);
    }

	@Override
	public List pmCklistExcelExport(String selectId, String compNo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List getPmCklistHeader(String[] id, int[] width, String[] value) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List pmCkresultExcelExport(WorkPmiCommonDTO workPmiCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}
}
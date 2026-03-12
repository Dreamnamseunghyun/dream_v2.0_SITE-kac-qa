package dream.work.pmi.list.dao.sqlImpl;

import java.util.List;

import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.work.pmi.list.dao.WorkPmiDetailDAO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiDetailDTO;
import dream.work.pmi.list.dto.WorkPmiFInsDetailDTO;

/**
 * 점검작업 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: WorkPmiDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="workPmiDetailDAOTarget"
 * @spring.txbn id="workPmiDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkPmiDetailDAO
{
	/**
     * detail find
     * @author kim21017
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @return
     */
    public WorkPmiDetailDTO findDetail(WorkPmiCommonDTO workPmiCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        String lang = workPmiCommonDTO.getUserLang();
        
        query.append("SELECT																			");
        query.append("		x.pminslist_id												pminslistId		");
        query.append("		,x.pmsched_status 											pmschedStatusId		");
        query.append("		,dbo.SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+lang+"')	pmschedStatusDesc	");
        query.append("		,x.wo_type													woTypeId		");
        query.append("		,dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+lang+"')	woTypeDesc		");
        query.append("		,x.pm_type													pmTypeId		");
        query.append("		,dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+lang+"')		pmTypeDesc			");
        query.append("		,x.equip_id													equipId			");
        query.append("		,(SELECT description														");
        query.append("			FROM TAEQUIPMENT a														");
        query.append("		   WHERE a.comp_no = x.comp_no												");
        query.append("			 AND a.equip_id = x.equip_id) 							AS equipDesc	");
        query.append("		,(SELECT a.eqloc_id															");
        query.append("			FROM TAEQUIPMENT a														");
        query.append("		   WHERE a.comp_no = x.comp_no												");
        query.append("			 AND a.equip_id = x.equip_id) 							AS eqlocId		");
        query.append("		,(SELECT b.full_desc														");
        query.append("			FROM TAEQUIPMENT a, TAEQLOC b											");
        query.append("		   WHERE a.comp_no = b.comp_no												");
        query.append("			 AND a.eqloc_id = b.eqloc_id											");
        query.append("			 AND a.comp_no = x.comp_no												");
        query.append("			 AND a.equip_id = x.equip_id) 							AS eqLocDesc	");
        query.append("		,x.description												pmiDesc			");
        query.append("		,x.wkor_date												wkorDate		");
        query.append("		,x.dept_id													deptId			");
        query.append("		,(SELECT description														");
        query.append("		    FROM TADEPT																");
        query.append("		   WHERE comp_no = x.comp_no												");
        query.append("			 AND dept_id = x.dept_id)								deptDesc		");
        query.append("       ,x.wkctr_id	                             				wkCtrId			");
        query.append("		 ,(SELECT description														");
        query.append("		  	 FROM TAWKCTR															");
        query.append("		  	WHERE comp_no = x.comp_no												");
        query.append("		  	  AND wkctr_id = x.wkctr_id) 			 				wkCtrDesc		");
        query.append("		,x.shift_type												shiftTypeId		");
        query.append("		,dbo.SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+lang+"')	shiftTypeDesc	");
        query.append("		,x.emp_id													empId			");
        query.append("		,(SELECT emp_name															");
        query.append("		    FROM TAEMP																");
        query.append("		   WHERE comp_no = x.comp_no												");
        query.append("			 AND emp_id = x.emp_id)									empDesc			");
        query.append("		,x.start_date												startDate		");
        query.append("		,x.start_time												startTime		");
        query.append("		,x.end_date													endDate			");
        query.append("		,x.end_time													endTime			");
        query.append("		,x.work_time												workTime		");
        query.append("		,x.remark													remark			");
        query.append("		,x.pminssched_id										    pmInscchedId    ");
        query.append("		,x.pm_id										            pmId    		");
        query.append("FROM TAPMINSLIST x																");
        query.append("WHERE 1=1																			");
        query.append("  AND x.pminslist_id = ?															");
        query.append("  AND x.comp_no = ?																");
    
        Object[] objects = new Object[] {
        		workPmiCommonDTO.getPminslistId()
        		,workPmiCommonDTO.getCompNo()
    	};
        
        WorkPmiDetailDTO workPmiDetailDTO = 
        		(WorkPmiDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkPmiDetailDTO()));
        
        return workPmiDetailDTO;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @return
     */
    public int updateDetail(WorkPmiDetailDTO workPmiDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSLIST SET		");
    	query.append("	description			= ?,	");
    	query.append("	wo_type				= ?,	");
    	query.append("	dept_id				= ?,	");
    	query.append("	pm_type				= ?,	");
    	query.append("	emp_id				= ?,	");
    	query.append("	start_date			= ?,	");
    	query.append("	start_time			= ?,	");
    	query.append("	end_date			= ?,	");
    	query.append("	end_time			= ?,	");
    	query.append("	work_time			= ?,	");
    	query.append("	wkor_date			= ?,	");
    	query.append("	shift_type			= ?,	");
    	query.append("	eqquip_id			= ?,	");
    	query.append("	wkctr_id			= ?,	");
    	query.append("	remark				= ?		");
    	query.append("WHERE wkor_id	 		= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			workPmiDetailDTO.getPmiDesc()
    			,workPmiDetailDTO.getWoTypeId()
    			,workPmiDetailDTO.getDeptId()
    			,workPmiDetailDTO.getPmTypeId()
    			,workPmiDetailDTO.getEmpId()
    			,workPmiDetailDTO.getStartDate()
    			,workPmiDetailDTO.getStartTime()
    			,workPmiDetailDTO.getEndDate()
    			,workPmiDetailDTO.getEndTime()
    			,workPmiDetailDTO.getWorkTime()
    			,workPmiDetailDTO.getWkorDate()
    			,workPmiDetailDTO.getShiftTypeId()
    			,workPmiDetailDTO.getEquipId()
    			,workPmiDetailDTO.getWkCtrId()
    			,workPmiDetailDTO.getRemark()
    			,workPmiDetailDTO.getPminslistId()
    			,workPmiDetailDTO.getCompNo()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @return
     */
    public int completeDetail(WorkPmiDetailDTO workPmiDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSLIST SET		");
    	query.append("	pmsched_status		= 'C',	");
    	query.append("	close_id			= ?,  	");
    	query.append("	close_date			= CONVERT(VARCHAR, GETDATE(), 112)  	");
    	query.append("WHERE pminslist_id	= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			workPmiDetailDTO.getEnterBy(),
    			workPmiDetailDTO.getPminslistId(),
    			workPmiDetailDTO.getCompNo()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    public String checkPoint(WorkPmiDetailDTO workPmiDetailDTO,User user) {

		QueryBuffer query = new QueryBuffer();
		query.append("SELECT NVL(val,0)												");
		query.append("	FROM (SELECT CONVERT(VARCHAR, SUM(CASE (CASE y.check_type WHEN 'SEN' THEN x.pm_point_rslt_status WHEN 'VAL' THEN x.result_value END) WHEN null THEN 1 ELSE 0 END))) val	"); 
		query.append("			FROM TAPMINSPOINT x RIGHT OUTER JOIN TAPMPOINT y	");
		query.append("		   	  ON x.comp_no = y.comp_no							");
		query.append("			 AND x.pm_point_id = y.pm_point_id					");
		query.append("		   WHERE 1=1											");
		query.getStringEqualQuery("x.comp_no", user.getCompNo());
		query.getStringEqualQuery("x. pminslist_id", workPmiDetailDTO.getPminslistId());
		query.append("		  )														");
		
		return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @return
     */
    public int completeSched(WorkPmiDetailDTO workPmiDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSSCHED SET		");
    	query.append("	pmsched_status		= 'C',	");
    	query.append("	actual_date			= ?,  	");
    	query.append("	actual_time			= ?,  	");
    	query.append("	check_by			= ? 	");
    	query.append("WHERE pminslist_id	= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			workPmiDetailDTO.getStartDate()
    			,workPmiDetailDTO.getStartTime()
    			,workPmiDetailDTO.getEmpId()
    			,workPmiDetailDTO.getPminslistId()
    			,workPmiDetailDTO.getCompNo()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    /**
     *  SP_PT_INSTOCK 프로시져 호출 
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param ptRecHistId
     * @return
     * @throws Exception
     */
    public int executePmUpdate(WorkPmiDetailDTO workPmiDetailDTO) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("begin                                                     ");
        query.append("SP_PM_UPDATE_LASTCPLT_DATE('"+workPmiDetailDTO.getCompNo()+"', '"+workPmiDetailDTO.getPmId()+"','"+workPmiDetailDTO.getPmInscchedId()+"' );          ");
        query.append("end;                                                      ");
      
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }

	@Override
	public int updateFRegInsDetail(WorkPmiDetailDTO workPmiDetailDTO,
			WorkPmiFInsDetailDTO workPmiFInsDetailDTO) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updateFRstInsDetail(WorkPmiDetailDTO workPmiDetailDTO,
			WorkPmiFInsDetailDTO workPmiFInsDetailDTO) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updatePmPointRslt(WorkPmiDetailDTO workPmiDetailDTO,
			String Status) {
		// TODO Auto-generated method stub
		return 0;
	}

    @Override
    public int cancelComplete(WorkPmiDetailDTO workPmiDetailDTO, User user)
    {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int updatePmschedStatus(WorkPmiDetailDTO workPmiDetailDTO, User user)
    {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int cancelCompleteSched(WorkPmiDetailDTO workPmiDetailDTO, User user)
    {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public String checkEqLoc(WorkPmiDetailDTO workPmiDetailDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public WorkPmiDetailDTO findDetail(WorkPmiCommonDTO workPmiCommonDTO,
            User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public WorkPmiDetailDTO findDetailWithPoint(
            WorkPmiCommonDTO workPmiCommonDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public WorkPmiFInsDetailDTO findFRegInsDetail(
            WorkPmiCommonDTO workPmiCommonDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public WorkPmiFInsDetailDTO findFRstInsDetail(
            WorkPmiCommonDTO workPmiCommonDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int insertDataChangeLog(String objectId, User user,
            String dataChangeLogId, String dataCudType, String procType,
            String procSubType, String changeReason)
    {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public List findDataMap(String objectKey, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List findDataDtlMap(String objectKey, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List findFieldLang(String fileName, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int insertDataChangeLogDtlHdr(String dataChangeLogId,
            String dataTitle, String fieldLocType, String fieldId,
            String fieldValue, String currantPage, String dtoName,
            String objectDtlId)
    {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int insertDataChangeLogDtlPoint(String dataChangeLogId,
            String dataTitle, String fieldLocType, String fieldId,
            String fieldValue, String currantPage, String dtoName,
            String objectDtlId)
    {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public List<ListOrderedMap> valWorkResultApprStatus(
            WorkPmiDetailDTO workPmiDetailDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
}
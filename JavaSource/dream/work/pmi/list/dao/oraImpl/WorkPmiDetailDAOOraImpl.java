package dream.work.pmi.list.dao.oraImpl;

import java.util.List;

import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.CommonUtil;
import common.util.QueryBuffer;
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
public class WorkPmiDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmiDetailDAO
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
    public WorkPmiDetailDTO findDetail(WorkPmiCommonDTO workPmiCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String lang = user.getLangId();
        
        query.append("SELECT																			");
        query.append("		x.pminslist_id												pminslistId		");
        query.append("		,x.pmsched_status 											pmschedStatusId	");
        query.append("      ,(SELECT a.bdlst_id                                                         ");
        query.append("         FROM TABDLST a                                                           ");
        query.append("         WHERE a.comp_no=x.comp_no                                                ");
        query.append("         AND a.ref_id=x.pminslist_id                                              ");
        query.getAndQuery("a.ref_type", workPmiCommonDTO.getRefType());
        query.append("        )                                                         bdlstId         ");
        query.append("		,(SELECT SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+lang+"') FROM DUAL)	pmschedStatusDesc	");
        query.append("		,x.wo_type													woTypeId		");
        query.append("		,(SELECT SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+lang+"') FROM DUAL)	woTypeDesc		");
        query.append("		,x.pm_type													pmTypeId		");
        query.append("		,(SELECT SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+lang+"') FROM DUAL)		pmTypeDesc			");
        query.append("		,x.equip_id													equipId			");
        query.append("		,(SELECT a.description														");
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
        query.append("		,(SELECT a.description														");
        query.append("		    FROM TADEPT a															");
        query.append("		   WHERE a.comp_no = x.comp_no												");
        query.append("			 AND a.dept_id = x.dept_id)								deptDesc		");
        query.append("       ,x.wkctr_id	                             				wkCtrId			");
        query.append("		 ,(SELECT a.description														");
        query.append("		  	 FROM TAWKCTR a															");
        query.append("		  	WHERE a.comp_no = x.comp_no												");
        query.append("		  	  AND a.wkctr_id = x.wkctr_id) 			 				wkCtrDesc		");
        query.append("		,x.shift_type												shiftTypeId		");
        query.append("		,(SELECT SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+lang+"') FROM DUAL)	shiftTypeDesc	");
        query.append("		,x.emp_id													empId			");
        query.append("		,(SELECT a.emp_name															");
        query.append("		    FROM TAEMP a															");
        query.append("		   WHERE a.comp_no = x.comp_no												");
        query.append("			 AND a.emp_id = x.emp_id)								empDesc			");
        query.append("		,(SELECT a.emp_no															");
        query.append("		    FROM TAEMP a															");
        query.append("		   WHERE a.comp_no = x.comp_no												");
        query.append("			 AND a.emp_id = x.emp_id)								empEmpNo		");
        query.append("		,(SELECT b.description														");
        query.append("		    FROM TAEMP a, TADEPT b													");
        query.append("		   WHERE a.dept_id = b.dept_id												");
        query.append("		   	 AND a.comp_no = x.comp_no												");
        query.append("			 AND a.emp_id = x.emp_id)								empDeptDesc		");
        query.append("		,(SELECT c.full_desc 														");
        query.append("			FROM TAEDUWORKTABLE a  													");
        query.append("    		  	INNER JOIN TADAILYWORKTABLE b ON a.comp_no = b.comp_no AND a.worktable_id = b.worktable_id  ");
        query.append("			 	INNER JOIN TAEQLOC c ON a.comp_no = c.comp_no AND a.eqloc_id = c.eqloc_id					");
        query.append(" 		   WHERE b.emp_id = x.emp_id  												");
        query.append(" 	 	 	 AND b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')		 					");
        query.append(" 	 	 	 AND b.comp_no = x.comp_no)								empEqlocDesc	");
        query.append("		,x.start_date												startDate		");
        query.append("		,x.start_time												startTime		");
        query.append("		,x.end_date													endDate			");
        query.append("		,x.end_time													endTime			");
        query.append("		,x.work_time												workTime		");
        query.append("		,x.is_limitpass												isLimitPass		");
        query.append("		,x.remark													remark			");
        query.append("		,x.pminssched_id										    pmInscchedId    ");
        query.append("		,x.change_reason										    changeReason    ");
        query.append("		,x.pm_id										            pmId    		");
        query.append("      ,(SELECT a.work_kind                                                        ");    
        query.append("        FROM TAPMLST a                                                            ");
        query.append("        WHERE a.comp_no=x.comp_no AND a.pm_id=x.pm_id)            workKind        ");
        query.append("      , (SELECT SFACODE_TO_DESC((SELECT a.work_kind FROM TAPMLST a WHERE a.comp_no=x.comp_no AND a.pm_id= x.pm_id),'WORK_KIND','SYS','"+workPmiCommonDTO.getCompNo()+"','"+lang+"') FROM DUAL)    workKindDesc     ");
        query.append("      ,(SELECT a.MODEL_no                                                         ");
        query.append("      FROM TAEQUIPMENT a                                                          ");
        query.append("      WHERE a.comp_no=x.comp_no                                                   ");
        query.append("      AND a.equip_id=x.equip_id)                                  MODEL           ");
        query.append("  	,(SELECT A.bdlst_id                                                         ");
        query.append("         FROM TABDLST A                                                           ");
        query.append("         WHERE A.comp_no=x.comp_no                                                ");
        query.append("         AND A.ref_id=x.pminslist_id                                              ");
        query.append("  	   AND  A.ref_type = 'PMI'													");
        query.append("        )                                                         bdlstId 		");
        query.append("       , x.appr_date                                              apprDate        ");
        query.append("       , x.appr_by                                                apprBy          ");
        query.append("       , x.review_date                                            reviewDate      ");
        query.append("       , x.review_by                                              reviewBy        ");
        query.append("       , (select aa.emp_name from taemp aa where aa.comp_no = x.comp_no and aa.emp_id = x.appr_by) appqrByName   ");
        query.append("       , (select aa.emp_name from taemp aa where aa.comp_no = x.comp_no and aa.emp_id = x.review_by) reviewByName    ");
        query.append("FROM TAPMINSLIST x																");
        query.append("WHERE 1=1																			");
        query.append("  AND x.pminslist_id = ?															");
        query.append("  AND x.comp_no = ?																");
    
        Object[] objects = new Object[] {
        		workPmiCommonDTO.getPminslistId()
        		,user.getCompNo()
    	};
        
        WorkPmiDetailDTO workPmiDetailDTO = 
        		(WorkPmiDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkPmiDetailDTO()));
        
        return workPmiDetailDTO;
    }
    public WorkPmiDetailDTO findDetailWithPoint(WorkPmiCommonDTO workPmiCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String lang = user.getLangId();
        
        query.append("SELECT																			");
        query.append("		x.pminslist_id												pminslistId		");
        query.append("		,x.pmsched_status 											pmschedStatusId	");
        query.append("      ,(SELECT a.bdlst_id                                                         ");
        query.append("         FROM TABDLST a                                                           ");
        query.append("         WHERE a.comp_no=x.comp_no                                                ");
        query.append("         AND a.ref_id=x.pminslist_id                                              ");
        query.getAndQuery("a.ref_type", workPmiCommonDTO.getRefType());
        query.append("        )                                                         bdlstId         ");
        query.append("		,(SELECT SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+lang+"') FROM DUAL)	pmschedStatusDesc	");
        query.append("		,x.wo_type													woTypeId		");
        query.append("		,(SELECT SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+lang+"')   FROM DUAL)	woTypeDesc		");
        query.append("		,x.pm_type													pmTypeId		");
        query.append("		,(SELECT SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+lang+"')  FROM DUAL)		pmTypeDesc			");
        query.append("		,x.equip_id													equipId			");
        query.append("		,(SELECT a.description														");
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
        query.append("		,(SELECT a.description														");
        query.append("		    FROM TADEPT	a															");
        query.append("		   WHERE a.comp_no = x.comp_no												");
        query.append("			 AND a.dept_id = x.dept_id)								deptDesc		");
        query.append("       ,x.wkctr_id	                             				wkCtrId			");
        query.append("		 ,(SELECT a.description														");
        query.append("		  	 FROM TAWKCTR a															");
        query.append("		  	WHERE a.comp_no = x.comp_no												");
        query.append("		  	  AND a.wkctr_id = x.wkctr_id) 			 				wkCtrDesc		");
        query.append("		,x.shift_type												shiftTypeId		");
        query.append("		,(SELECT SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+lang+"') FROM DUAL)	shiftTypeDesc	");
        query.append("		,x.emp_id													empId			");
        query.append("		,(SELECT a.emp_name															");
        query.append("		    FROM TAEMP a															");
        query.append("		   WHERE a.comp_no = x.comp_no												");
        query.append("			 AND a.emp_id = x.emp_id)								empDesc			");
        query.append("      ,(SELECT a.pm_point_rslt_status   											");
        query.append("       	FROM TAPMINSPOINT a   													");
        query.append("         WHERE a.comp_no = x.comp_no 												");
        query.append("        	 AND a.pminslist_id = x.pminslist_id)					pmPointRsltStatus   ");
        query.append("      ,(SELECT a.description                                                      ");    
        query.append("          FROM TACDSYSD a                                                         ");
        query.append("         WHERE a.list_type = 'PM_POINT_RSLT_STATUS'    							");
        query.append("        	 AND a.cdsysd_no =(SELECT b.pm_point_rslt_status   						");
        query.append("        					   FROM TAPMINSPOINT b   								");
        query.append("        					  WHERE b.comp_no = x.comp_no   						");
        query.append("        					    AND b.pminslist_id = x.pminslist_id))	pmPointRsltStatusDesc   ");
        query.append("		,x.start_date												startDate		");
        query.append("		,x.start_time												startTime		");
        query.append("		,x.end_date													endDate			");
        query.append("		,x.end_time													endTime			");
        query.append("		,x.work_time												workTime		");
        query.append("		,x.is_limitpass												isLimitPass		");
        query.append("		,x.remark													remark			");
        query.append("		,x.pminssched_id										    pmInscchedId    ");
        query.append("		,x.pm_id										            pmId    		");
        query.append("      ,(SELECT a.work_kind                                                        ");    
        query.append("        FROM TAPMLST a                                                            ");
        query.append("        WHERE a.comp_no=x.comp_no AND a.pm_id=x.pm_id)            workKind        ");
        query.append("      , (SELECT SFACODE_TO_DESC((SELECT a.work_kind FROM TAPMLST a WHERE a.comp_no=x.comp_no AND a.pm_id= x.pm_id),'WORK_KIND','SYS','"+workPmiCommonDTO.getCompNo()+"','"+lang+"')   FROM DUAL)    workKindDesc     ");
        query.append("      ,(SELECT a.MODEL_no                                                         ");
        query.append("      FROM TAEQUIPMENT a                                                          ");
        query.append("      WHERE a.comp_no=x.comp_no                                                   ");
        query.append("      AND a.equip_id=x.equip_id)                                  MODEL           ");
        query.append("  	,(SELECT A.bdlst_id                                                         ");
        query.append("         FROM TABDLST A                                                           ");
        query.append("         WHERE A.comp_no=x.comp_no                                                ");
        query.append("         AND A.ref_id=x.pminslist_id                                              ");
        query.append("  	   AND  A.ref_type = 'PMI'													");
        query.append("        )                                                         bdlstId 		");
        query.append("       , x.appr_date                                              apprDate        ");
        query.append("       , x.appr_by                                                apprBy          ");
        query.append("       , x.review_date                                            reviewDate      ");
        query.append("       , x.review_by                                              reviewBy        ");
        query.append("       , (select aa.emp_name from taemp aa where aa.comp_no = x.comp_no and aa.emp_id = x.appr_by) appqrByName   ");
        query.append("       , (select aa.emp_name from taemp aa where aa.comp_no = x.comp_no and aa.emp_id = x.review_by) reviewByName    ");
        query.append("FROM TAPMINSLIST x																");
        query.append("WHERE 1=1																			");
        query.append("  AND x.pminslist_id = ?															");
        query.append("  AND x.comp_no = ?																");
    
        Object[] objects = new Object[] {
        		workPmiCommonDTO.getPminslistId()
        		,user.getCompNo()
    	};
        
        WorkPmiDetailDTO workPmiDetailDTO = 
        		(WorkPmiDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkPmiDetailDTO()));
        
        return workPmiDetailDTO;
    }
    public WorkPmiFInsDetailDTO findFRegInsDetail(WorkPmiCommonDTO workPmiCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT										");
        query.append("		x.start_date			AS startDate	");
        query.append("		,x.start_time			AS startTime	");
        query.append("		,x.end_date				AS endDate		");
        query.append("		,x.end_time				AS endTime		");
        query.append("		,x.fly_time				AS flyTime		");
        query.append("		,x.examiner								");
        query.append("		,x.aircraft								");
        query.append("		,x.uniqueness							");
        query.append("FROM TAPMFINSLIST x							");
        query.append("WHERE 1=1										");
        query.append("  AND x.pminslist_id = ?						");
        query.append("  AND x.comp_no = ?							");
    
        Object[] objects = new Object[] {
        		workPmiCommonDTO.getPminslistId()
        		,user.getCompNo()
    	};
        
        WorkPmiFInsDetailDTO workPmiFInsDetailDTO = 
        		(WorkPmiFInsDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkPmiFInsDetailDTO()));
        
        return workPmiFInsDetailDTO;
    }
    public WorkPmiFInsDetailDTO findFRstInsDetail(WorkPmiCommonDTO workPmiCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT									");
        query.append("		x.identification					");
        query.append("		,x.owner							");
        query.append("		,x.limitation						");
        query.append("		,x.inspector						");
        query.append("		,x.pilot							");
        query.append("		,x.next_due_date	AS nextDueDate	");
        query.append("		,x.general							");
        query.append("		,x.fc_inspected		AS fcInspected	");
        query.append("FROM TAPMFINSLIST x						");
        query.append("WHERE 1=1									");
        query.append("  AND x.pminslist_id = ?					");
        query.append("  AND x.comp_no = ?						");
    
        Object[] objects = new Object[] {
        		workPmiCommonDTO.getPminslistId()
        		,user.getCompNo()
    	};
        
        WorkPmiFInsDetailDTO workPmiFInsDetailDTO = 
        		(WorkPmiFInsDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkPmiFInsDetailDTO()));
        
        return workPmiFInsDetailDTO;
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
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSLIST SET	");
    	query.append("	description			= ?	");
    	query.append("	,wo_type			= ?	");
    	query.append("	,dept_id			= ?	");
    	query.append("	,pm_type			= ?	");
    	query.append("	,emp_id				= ?	");
    	query.append("	,start_date			= ?	");
    	query.append("	,start_time			= ?	");
    	query.append("	,end_date			= ?	");
    	query.append("	,end_time			= ?	");
    	query.append("	,work_time			= ?	");
    	query.append("	,wkor_date			= ?	");
    	query.append("	,shift_type			= ?	");
    	query.append("	,equip_id			= ?	");
    	query.append("	,wkctr_id			= ?	");
    	query.append("	,is_limitpass		= ?	");
    	query.append("	,change_reason		= ?	");
    	query.append("	,remark				= ?	");
        query.append("  ,appr_date          = ? ");
        query.append("  ,appr_by            = ? ");
        query.append("  ,review_date        = ? ");
        query.append("  ,review_by          = ? ");
    	query.append("WHERE pminslist_id	= ?	");
    	query.append("  AND comp_no			= ?	");
    	
    	Object[] objects = new Object[] {
    			workPmiDetailDTO.getPmiDesc()
    			,workPmiDetailDTO.getWoTypeId()
    			,workPmiDetailDTO.getDeptId()
    			,workPmiDetailDTO.getPmTypeId()
    			,workPmiDetailDTO.getEmpId()
    			,CommonUtil.getRowDateToNum(workPmiDetailDTO.getStartDate())
    			,CommonUtil.getRowDateToNum(workPmiDetailDTO.getStartTime())
    			,CommonUtil.getRowDateToNum(workPmiDetailDTO.getEndDate())
    			,CommonUtil.getRowDateToNum(workPmiDetailDTO.getEndTime())
    			,CommonUtil.getRowMoneyToNum(workPmiDetailDTO.getWorkTime())
       			,CommonUtil.getRowDateToNum(workPmiDetailDTO.getWkorDate())
    			,workPmiDetailDTO.getShiftTypeId()
    			,workPmiDetailDTO.getEquipId()
    			,workPmiDetailDTO.getWkCtrId()
    			,workPmiDetailDTO.getIsLimitPass()
    			,workPmiDetailDTO.getChangeReason()
    			,workPmiDetailDTO.getRemark()
                ,workPmiDetailDTO.getApprDate()
                ,workPmiDetailDTO.getApprBy()
                ,workPmiDetailDTO.getReviewDate()
                ,workPmiDetailDTO.getReviewBy()
    			,workPmiDetailDTO.getPminslistId()
    			,workPmiDetailDTO.getCompNo()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    public int updateFRegInsDetail(WorkPmiDetailDTO workPmiDetailDTO, WorkPmiFInsDetailDTO workPmiFInsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("MERGE INTO TAPMFINSLIST a                                                         ");
    	query.append("USING(SELECT  ? compNo                                                            ");
    	query.append("             ,? pminslistId 														");
    	query.append("             ,? pminsschedId 														");
    	query.append("             ,? pmId 																");
    	query.append("             ,? equipId 															");
    	query.append("             ,? startDate 														");
    	query.append("             ,? startTime 														");
    	query.append("             ,? endDate 															");
    	query.append("             ,? endTime 															");
    	query.append("             ,? flyTime 															");
    	query.append("             ,? aircraft 															");
    	query.append("             ,? examiner 															");
    	query.append("             ,? uniqueness                                            			");
    	query.append("        FROM DUAL) b                                                              ");
    	query.append("ON( 	  a.comp_no = b.compNo                                                      ");
    	query.append("    AND a.pminslist_id = b.pminslistId  )                                         ");
    	query.append("WHEN MATCHED THEN                                                                 ");
    	query.append("    UPDATE SET  a.start_date 	= b.startDate                                      	");
    	query.append("               ,a.end_date 	= b.endDate 										");
    	query.append("               ,a.start_time 	= b.startTime 										");
    	query.append("               ,a.end_time 	= b.endTime 										");
    	query.append("               ,a.fly_time 	= b.flyTime 										");
    	query.append("               ,a.aircraft 	= b.aircraft 										");
    	query.append("               ,a.examiner 	= b.examiner 										");
    	query.append("               ,a.uniqueness 	= b.uniqueness                                      ");
    	query.append("WHEN NOT MATCHED THEN                                                             ");
    	query.append("    INSERT (a.comp_no,	a.pminslist_id,		a.pminssched_id,	a.pm_id,     	");
    	query.append("            a.equip_id,   a.start_date,       a.end_date,         a.aircraft, 	");
    	query.append("            a.examiner,   a.uniqueness,		a.start_time,		a.end_time,		");
    	query.append("            a.fly_time															");
    	query.append("           )         																");
    	query.append("    VALUES (b.compNo,     b.pminslistId,      b.pminsschedId,     b.pmId,     	");
    	query.append("            b.equipId,    b.startDate,        b.endDate,          b.aircraft,		");
    	query.append("            b.examiner,   b.uniqueness,		b.startTime,		b.endTime,		");
    	query.append("            b.flyTime																");
    	query.append("           ) 																		");

    	
    	Object[] objects = new Object[] {
    			workPmiDetailDTO.getCompNo()
    			,workPmiDetailDTO.getPminslistId()
    			,workPmiDetailDTO.getPmInscchedId()
    			,workPmiDetailDTO.getPmId()
    			,workPmiDetailDTO.getEquipId()
    			,CommonUtil.getRowDateToNum(workPmiFInsDetailDTO.getStartDate())
    			,CommonUtil.getRowDateToNum(workPmiFInsDetailDTO.getStartTime())
    			,CommonUtil.getRowDateToNum(workPmiFInsDetailDTO.getEndDate())
    			,CommonUtil.getRowDateToNum(workPmiFInsDetailDTO.getEndTime())
    			,workPmiFInsDetailDTO.getFlyTime()
    			,workPmiFInsDetailDTO.getAircraft()
    			,workPmiFInsDetailDTO.getExaminer()
    			,workPmiFInsDetailDTO.getUniqueness()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int updateFRstInsDetail(WorkPmiDetailDTO workPmiDetailDTO, WorkPmiFInsDetailDTO workPmiFInsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("MERGE INTO TAPMFINSLIST a                                                         ");
    	query.append("USING(SELECT  ? compNo                                                            ");
    	query.append("             ,? pminslistId 														");
    	query.append("             ,? pminsschedId 														");
    	query.append("             ,? pmId 																");
    	query.append("             ,? equipId 															");
    	query.append("             ,? identification 													");
    	query.append("             ,? owner 															");
    	query.append("             ,? limitation														");
    	query.append("             ,? inspector 														");
    	query.append("             ,? pilot		                                            			");
    	query.append("             ,? nextDueDate														");
    	query.append("             ,? fcInspected 														");
    	query.append("             ,? general	                                            			");
    	query.append("        FROM DUAL) b                                                              ");
    	query.append("ON( 	  a.comp_no = b.compNo                                                      ");
    	query.append("    AND a.pminslist_id = b.pminslistId  )                                         ");
    	query.append("WHEN MATCHED THEN                                                                 ");
    	query.append("    UPDATE SET  a.identification 	= b.identification                              ");
    	query.append("               ,a.owner 			= b.owner 										");
    	query.append("               ,a.limitation 		= b.limitation 									");
    	query.append("               ,a.inspector 		= b.inspector 									");
    	query.append("               ,a.pilot 			= b.pilot                                      	");
    	query.append("               ,a.next_due_date 	= b.nextDueDate                                	");
    	query.append("               ,a.fc_inspected 	= b.fcInspected                                	");
    	query.append("               ,a.general 		= b.general                                    	");
    	query.append("WHEN NOT MATCHED THEN                                                             ");
    	query.append("    INSERT (a.comp_no,	a.pminslist_id,		a.pminssched_id,	a.pm_id,     	");
    	query.append("            a.equip_id,   a.identification,   a.owner,         	a.limitation, 	");
    	query.append("            a.inspector,  a.pilot, 			a.next_due_date,	a.fc_inspected,	");
    	query.append("            a.general																");
    	query.append("           )         																");
    	query.append("    VALUES (b.compNo,     b.pminslistId,      b.pminsschedId,     b.pmId,     	");
    	query.append("            b.equipId,    b.identification,   b.owner,          	b.limitation,	");
    	query.append("            b.inspector,  b.pilot, 			b.nextDueDate,		b.fcInspected,	");
    	query.append("            b.general																");
    	query.append("           ) 																		");

    	
    	Object[] objects = new Object[] {
    			workPmiDetailDTO.getCompNo()
    			,workPmiDetailDTO.getPminslistId()
    			,workPmiDetailDTO.getPmInscchedId()
    			,workPmiDetailDTO.getPmId()
    			,workPmiDetailDTO.getEquipId()
    			,workPmiFInsDetailDTO.getIdentification()
    			,workPmiFInsDetailDTO.getOwner()
    			,workPmiFInsDetailDTO.getLimitation()
    			,workPmiFInsDetailDTO.getInspector()
    			,workPmiFInsDetailDTO.getPilot()
    			,workPmiFInsDetailDTO.getNextDueDate()
    			,workPmiFInsDetailDTO.getFcInspected()
    			,workPmiFInsDetailDTO.getGeneral()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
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
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSLIST SET		");
    	query.append("	pmsched_status		= 'C',	");
    	query.append("	close_id			= ?,  	");
    	query.append("	close_date			= to_char(sysdate,'yyyymmdd')  	");
    	query.append("  , pm_point_rslt_status = ?  ");
    	query.append("WHERE pminslist_id	= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			workPmiDetailDTO.getEmpId(),
    			workPmiDetailDTO.getListPmPointRsltStatus(),
    			workPmiDetailDTO.getPminslistId(),
    			workPmiDetailDTO.getCompNo()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    public String checkPoint(WorkPmiDetailDTO workPmiDetailDTO,User user) {

		QueryBuffer query = new QueryBuffer();
		query.append("SELECT NVL(val,0)												");
		query.append("	FROM (SELECT TO_CHAR(SUM(DECODE(DECODE(y.check_type,'SEN',x.pm_point_rslt_status,'VAL',x.result_value),null,1,0))) val	");
		query.append("			FROM TAPMINSPOINT x RIGHT OUTER JOIN TAPMPOINT y	"); 
		query.append("		   	  ON x.comp_no = y.comp_no							");
		query.append("			 AND x.pm_point_id = y.pm_point_id					"); //똑같네
		query.append("		   WHERE 1=1											");
		query.getStringEqualQuery("x.comp_no", user.getCompNo());
		query.getStringEqualQuery("x. pminslist_id", workPmiDetailDTO.getPminslistId()); //and y.is_active 필요
		query.getAndQuery("y.is_active", "Y");
		query.append("AND x.pm_point_rslt_status IN ('GD','BD')"); // 정상, 이상 결과값인 경우만 체크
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
     * update Pm Point Rslt
     * @author kim21017
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @return
     */
    public int updatePmPointRslt(WorkPmiDetailDTO workPmiDetailDTO, String Status)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSPOINT SET			");
    	query.append("	pm_point_rslt_status	= ?,	");
    	query.append("	pmsched_status			= 'C'	");
    	query.append("WHERE pminslist_id		= ?		");
    	query.append("  AND comp_no				= ?		");
    	
    	Object[] objects = new Object[] {
    			Status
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
    
    /**
     * cancel complete
     * @author  nhkim8548
     * @version $Id: WorkPmiDetailDAOOraImpl.java,v 1.0 2018/10/03 09:05:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @param user
     * @return
     */
    public int cancelComplete(WorkPmiDetailDTO workPmiDetailDTO, User user )
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append(" UPDATE TAPMINSLIST SET      ");
        query.append("        pmsched_status  = ?  ");
        query.append("      , close_id        = '' ");
        query.append("      , close_date      = '' ");
        query.append("      , is_datachanged  = 'Y' ");
        query.append("      , pm_point_rslt_status = ? ");
        query.append("  WHERE pminslist_id    = ?  ");
        query.append("    AND comp_no         = ?  ");
        
        Object[] objects = new Object[] {
                 workPmiDetailDTO.getPmschedStatusId()
               , workPmiDetailDTO.getListPmPointRsltStatus()
               , workPmiDetailDTO.getPminslistId()
               , user.getCompNo()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    public int updatePmschedStatus(WorkPmiDetailDTO workPmiDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append(" UPDATE TAPMINSPOINT SET   ");
        query.append("        pmsched_status = ? ");
        query.append("  WHERE pminslist_id   = ? ");
        query.append("    AND comp_no        = ? ");
        
        Object[] objects = new Object[] {
                 workPmiDetailDTO.getPmschedStatusId()
               , workPmiDetailDTO.getPminslistId()
               , user.getCompNo()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    public int cancelCompleteSched(WorkPmiDetailDTO workPmiDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("UPDATE TAPMINSSCHED SET    ");
        query.append("       pmsched_status = ?  ");
        query.append("     , actual_date    = '' ");
        query.append("     , actual_time    = '' ");
        query.append("     , check_by       = '' ");
        query.append("WHERE pminslist_id    = ?  ");
        query.append("  AND comp_no         = ?  ");
        
        Object[] objects = new Object[] {
                 workPmiDetailDTO.getPmschedStatusId()
               , workPmiDetailDTO.getPminslistId()
               , user.getCompNo()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    /**
     * equip Location check
     * @author  nhkim8548
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 2018/10/04 19:50:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @param user
     * @return
     */
    public String checkEqLoc(WorkPmiDetailDTO workPmiDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append(" SELECT CASE WHEN b.eqloc_id IN ( SELECT c.eqloc_id                       ");
        query.append("                                    FROM TAEQLOC c                        ");
        query.append("                                   WHERE c.comp_no = a.comp_no            ");
        query.append("                                   START WITH eqloc_id = ?                ");
        query.append("                                 CONNECT BY PRIOR eqloc_id = p_eqloc_id ) ");
        query.append("             THEN '1'                                                     ");
        query.append("             ELSE '0'                                                     ");
        query.append("              END               AS chkEqLocId                             ");
        query.append("   FROM TAPMINSLIST a                                                     ");
        query.append("  INNER JOIN TAEQUIPMENT b                                                ");
        query.append("          ON a.comp_no  = b.comp_no                                       ");
        query.append("         AND a.equip_id = b.equip_id                                      ");
        query.append("  WHERE a.comp_no      = ?                                                ");
        query.append("    AND a.pminslist_id = ?                                                ");

        Object[] objects = new Object[] {
                 user.getEqLocId()
               , user.getCompNo()
               , workPmiDetailDTO.getPminslistId()
        };
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(), objects));
    }
    
    /**
     * data Change Log
     * @author  hankyul
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 2018/10/04 19:50:00 hankyul Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @param user
     * @return
     */
    public int insertDataChangeLog(String objectId, User user, String dataChangeLogId, String dataCudType, String procType, String procSubType, String changeReason)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO TADATACHANGELOG    ");
        query.append("(															");
        query.append("	DATACHANGELOG_ID, 	UPDATE_TIME, 	USER_NO, 			");
        query.append("	EMP_NO, 			DEPT_NO, 		DATA_CUD_TYPE, 		");
        query.append("	PROC_TYPE, 			PROC_SUB_TYPE, 	COMP_NO,			");
        query.append("	OBJECT_ID,			CHANGE_REASON						");
        query.append(" )  														");
        query.append("VALUES (    												");
        query.append("     	?,		TO_CHAR(SYSDATE,'YYYYmmddHH24MISS'),		");
        query.append("     	(SELECT user_no FROM TAUSER 						");
        query.append("     	  WHERE comp_no = ? AND user_id = ?),				");
        query.append("     	(SELECT b.emp_no FROM TAUSER a 						");
        query.append("     		INNER JOIN TAEMP b ON a.emp_id = b.emp_id		");
        query.append("     	  WHERE a.comp_no = ? AND a.user_id = ?),			");
        query.append("     	(SELECT c.dept_no FROM TAUSER a  					");
        query.append("     		INNER JOIN TAEMP b ON a.emp_id = b.emp_id 		");
        query.append("     		INNER JOIN TADEPT c ON b.dept_id = c.dept_id 	");
        query.append("     	  WHERE a.comp_no = ? AND a.user_id = ?),			");
        query.append("     	?,		?,						?,					");
        query.append("     	?,		?,						?					");
        query.append(")							  								");
        
        Object[] objects = new Object[] {
        		dataChangeLogId
        		,user.getCompNo()
        		,user.getUserId()
        		,user.getCompNo()
        		,user.getUserId()
        		,user.getCompNo()
        		,user.getUserId()
        		,dataCudType
        		,procType
        		,procSubType
        		,user.getCompNo()
        		,objectId
        		,changeReason
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public List findDataMap(String objectKey, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 											");
        query.append(" 		*											");
        query.append("FROM 	TAPMINSLIST									");
        query.append("WHERE comp_no 		= '"+user.getCompNo()+"'	");
        query.append("  AND pminslist_id 	= '"+objectKey+"'			");
     
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findDataDtlMap(String objectKey, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 											");
        query.append(" 		pminspoint_id as PMINSPOINTID				");
        query.append(" 		,pm_point_id as PMPOINTID					");
        query.append("FROM 	TAPMINSPOINT								");
        query.append("WHERE comp_no 		= '"+user.getCompNo()+"'	");
        query.append("  AND pminslist_id 	= '"+objectKey+"'			");
     
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findFieldLang(String fileName, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        
    	query.append("SELECT 													");
    	query.append("		 d.page_id		AS PAGEID							");
    	query.append("		 ,d.field_id	AS FIELDID							");
    	query.append("		 ,d.key_type	AS KEYTYPE							");
    	query.append("		 ,d.key_no		AS KEYNO							");
    	query.append("		 ,d.file_name	AS FILENAME							");
    	query.append("	FROM TAPGPAGE A  										");
    	query.append("		INNER JOIN TAPAGE b ON A.page_id = b.page_id 		");
    	query.append("		INNER JOIN TAPGPAGE c ON A.c_page_id = c.page_id 	");
    	query.append("		INNER JOIN TAPGFIELD d ON c.c_page_id = d.page_id 	");
    	query.append(" WHERE 1=1 												");
    	query.append("   AND b.file_name = '"+fileName+"' 						");
    	query.append("   AND A.key_no NOT IN ('maDocLibList') 					");
     
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public int insertDataChangeLogDtlHdr(String dataChangeLogId, String dataTitle, String fieldLocType, String fieldId, String fieldValue, String currantPage, String dtoName, String objectDtlId)
    {
        QueryBuffer query = new QueryBuffer();
        String dtoFieldId = "";
        
        if(fieldId == "startTime") dtoFieldId = dtoName + "." + "startDate";
        else if(fieldId == "endTime") dtoFieldId = dtoName + "." + "endDate";
        else dtoFieldId = dtoName + "." + fieldId;
        
        query.append(" INSERT INTO TADATACHANGELOGDTL( 										");
        query.append("            DATACHANGELOGDTL_ID, DATACHANGELOG_ID, DATA_TITLE,  		");
        query.append("            FIELD_LOC_TYPE,FIELD_ID, FIELD_VALUE, OBJECT_DTL_ID, 		");
        query.append("            KEY_TYPE, KEY_NO											");
        query.append(" ) VALUES ( 															");
        query.append("            SQADATACHANGELOGDTL_ID.NEXTVAL, 							");
        query.append("            ?,			?,			?, 								");
        query.append("            ?,			?, 			?,								");
        query.append("            (SELECT d.key_type 										");
        query.append("            	 FROM TAPAGE b  										");
        query.append("               	INNER JOIN TAPGFIELD d ON b.page_id = d.page_id 	");
        query.append("          	WHERE 1=1 												");
        query.append("          	AND b.file_name = ?					 					");
        query.append("          	AND d.field_id = ?) , 									");
        query.append("            (SELECT d.key_no	 										");
        query.append("            	 FROM TAPAGE b  										");
        query.append("               	INNER JOIN TAPGFIELD d ON b.page_id = d.page_id 	");
        query.append("          	WHERE 1=1 												");
        query.append("          	AND b.file_name = ?					 					");
        query.append("          	AND d.field_id = ?)  									");
        query.append(" ) 																	");

        
        Object[] objects = new Object[] {
        		dataChangeLogId
        		,dataTitle
        		,fieldLocType
        		,dtoName + "." + fieldId
        		,fieldValue
        		,objectDtlId
        		,currantPage
        		,dtoFieldId
        		,currantPage
        		,dtoFieldId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int insertDataChangeLogDtlPoint(String dataChangeLogId, String dataTitle, String fieldLocType, String fieldId, String fieldValue, String currantPage, String dtoName, String objectDtlId)
    {
        QueryBuffer query = new QueryBuffer();
        String dtoFieldId = "";
        
        if(fieldId == "startTime") dtoFieldId = dtoName + "." + "startDate";
        else if(fieldId == "endTime") dtoFieldId = dtoName + "." + "endDate";
        else dtoFieldId = dtoName + "." + fieldId;
        
        query.append(" INSERT INTO TADATACHANGELOGDTL( 										");
        query.append("            DATACHANGELOGDTL_ID, DATACHANGELOG_ID, DATA_TITLE,  		");
        query.append("            FIELD_LOC_TYPE,FIELD_ID, FIELD_VALUE, OBJECT_DTL_ID,		");
        query.append("            KEY_TYPE, KEY_NO 											");
        query.append(" ) VALUES ( 															");
        query.append("            SQADATACHANGELOGDTL_ID.NEXTVAL, 							");
        query.append("            ?,			?,			?, 								");
        query.append("            ?,			?, 			?,								");
        query.append("            (SELECT d.key_type 										");
        query.append("            	FROM TAPGPAGE A  										");
        query.append("                INNER JOIN TAPAGE b ON A.page_id = b.page_id 			");
        query.append("                INNER JOIN TAPGPAGE c ON A.c_page_id = c.page_id 		");
        query.append("                INNER JOIN TAPGFIELD d ON c.c_page_id = d.page_id 	");
        query.append("          	WHERE 1=1 												");
        query.append("          	AND A.key_no NOT IN ('maDocLibList') 					");
        query.append("          	AND b.file_name = ?					 					");
        query.append("          	AND d.field_id = ?) , 									");
        query.append("            (SELECT d.key_no	 										");
        query.append("            	FROM TAPGPAGE A  										");
        query.append("                INNER JOIN TAPAGE b ON A.page_id = b.page_id 			");
        query.append("                INNER JOIN TAPGPAGE c ON A.c_page_id = c.page_id 		");
        query.append("                INNER JOIN TAPGFIELD d ON c.c_page_id = d.page_id 	");
        query.append("          	WHERE 1=1 												");
        query.append("          	AND A.key_no NOT IN ('maDocLibList') 					");
        query.append("          	AND b.file_name = ?					 					");
        query.append("          	AND d.field_id = ?)									  	");
        query.append(" ) 																	");

        
        Object[] objects = new Object[] {
        		dataChangeLogId
        		,dataTitle
        		,fieldLocType
        		,dtoName + "." + fieldId
        		,fieldValue
        		,objectDtlId
        		,currantPage
        		,dtoFieldId
        		,currantPage
        		,dtoFieldId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    @Override
    public List<ListOrderedMap> valWorkResultApprStatus(WorkPmiDetailDTO workPmiDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT x.WRKDAYRPT_STATUS                                     ");
        query.append("FROM TAWRKDAYRPT x                                            ");
        query.append("INNER JOIN TAWRKDAYRPTPM y ON x.WRKDAYRPT_ID = y.WRKDAYRPT_ID ");
        query.append("INNER JOIN TAPMINSLIST z ON y.PMINS_ID = z.PMINSLIST_ID     ");       
        query.append("WHERE 1=1                                                     ");
        query.getAndQuery("x.comp_no", user.getCompNo()                          );
        query.getAndNumKeyQuery("z.PMINSLIST_ID", workPmiDetailDTO.getPminslistId());
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}

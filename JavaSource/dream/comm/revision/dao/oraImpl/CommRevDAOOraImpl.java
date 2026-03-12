package dream.comm.revision.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.comm.revision.dao.CommRevDAO;
import dream.comm.revision.dto.CommRevCommonDTO;

/**
 * 상세 dao
 * 
 * @author jung7126
 * @version $Id: CommRevDAO.java,v 1.0 2015/12/02 08:25:47 jung7126 Exp $
 * @since 1.0
 * @spring.bean id="commRevDAOTarget"
 * @spring.txbn id="commRevDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class CommRevDAOOraImpl extends BaseJdbcDaoSupportOra implements CommRevDAO
{
	/**
     * Detail 조희
     * @author jung7126
     * @version $Id: CommRevDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param woType
     * @param pmType
     * @return
     * @throws Exception
     */
    public CommRevCommonDTO findDetail(CommRevCommonDTO commRevCommonDTO, User user) throws Exception
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("	SELECT 	  											");
    	query.append("			x.object_id			AS oldObjectId  		");
    	query.append("			,x.revisionhist_id 	AS oldRevisionhistId	");
    	query.append("			,? 					AS description  		");
    	query.append("			,x.object_no		AS objectNo		  		");
    	query.append("			,x.doc_no 			AS docNo  				");
    	query.append("			,x.revision_object_type AS revisionObjType	");
    	query.append("			,x.revision_gen_type AS revisionGenType		");
    	query.append("			,x.rev_no 			AS oldRevNo  			");
    	query.append("			,? 					AS param				");
    	query.append("	FROM 	TAREVISIONHIST x 							");
    	query.append("	WHERE 	x.comp_no			= ?						");
    	query.append("	AND		x.revisionhist_id 	= ? 					");
    	
    	Object[] objects = new Object[] {
    			commRevCommonDTO.getDescription()
    			,commRevCommonDTO.getParam()
    			,user.getCompNo()
    			,commRevCommonDTO.getOldRevisionhistId()
    	};
    	
    	CommRevCommonDTO resultDTO = 
        		(CommRevCommonDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new CommRevCommonDTO()));
        
        return resultDTO;
    }
    
    /**
     * revision insert
     * @author jung7126
     * @version $Id: CommRevDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param commRevCommonDTO
     * @return
     */
    public int insertRevHist(CommRevCommonDTO commRevCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAREVISIONHIST               				");
    	query.append("(                                        				");
    	query.append("  revisionhist_id,			comp_no,            	");
    	query.append("  object_id,  				object_no,       		");
    	query.append("	revision_object_type,      	doc_no,                 ");
    	query.append("  revision_status,         	revision_step_status,	");
    	query.append("  revision_type,           	rev_no,        			");
    	query.append("  wrk_date,           		wrk_id,         		");
    	query.append("  revision_gen_type,			rev_desc,      			");
    	query.append("  object_desc							       			");
    	query.append(")VALUES                                  				");
    	query.append("(                                        				");
    	query.append("    ?,               ?,                  				");
    	query.append("    ?,               ?,                  				");
    	query.append("    ?,               ?,                    			");
    	query.append("    ?,               ?,                  				");
    	query.append("    ?,               ?,                  				");
    	query.append("    ?,               ?,                  				");
    	query.append("    ?,			   ?,                  				");
    	query.append("    ?			         	            				");
    	query.append(")                                        				");

    	
    	Object[] objects = new Object[] {
    			commRevCommonDTO.getRevisionhistId()
    			,commRevCommonDTO.getCompNo()
    	        ,commRevCommonDTO.getObjectId()
    	        ,commRevCommonDTO.getObjectNo()
    	        ,commRevCommonDTO.getRevisionObjType()
    	        ,commRevCommonDTO.getDocNo()
    	        ,commRevCommonDTO.getRevisionStatusId()
    	        ,"WRT"
    	        ,commRevCommonDTO.getRevisionType()
    	        ,commRevCommonDTO.getRevNo()
    	        ,commRevCommonDTO.getWrkDate()
    	        ,commRevCommonDTO.getWrkEmpId()
    	        ,commRevCommonDTO.getRevisionObjType()
    	        ,commRevCommonDTO.getRevDesc()
    	        ,commRevCommonDTO.getDescription()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int insertPm(CommRevCommonDTO commRevCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAPMLST		               	");
    	query.append("(                                        	");
    	query.append("  pm_id,				comp_no,            ");
    	query.append("  pm_no,  			description,       	");
    	query.append("	revisionhist_id,	revision_status,    ");
    	query.append("  is_last_version,    dept_id, 			");
    	query.append("  pm_type,           	is_active,        	");
    	query.append("  wo_type,			work_number,		");
    	query.append("  schedule_type							");
    	query.append(")VALUES                                  	");
    	query.append("(                                        	");
    	query.append("    ?,               ?,                  	");
    	query.append("    ?,               ?,                  	");
    	query.append("    ?,               ?,                   ");
    	query.append("    ?,               ?,                  	");
    	query.append("    ?,               ?,                  	");
    	query.append("    ?,               ?,                 	");
    	query.append("    ?                                 	");
    	query.append(")                                        	");
    	
    	Object[] objects = new Object[] {
    			commRevCommonDTO.getObjectId()
    			,commRevCommonDTO.getCompNo()
    	        ,commRevCommonDTO.getObjectNo()
    	        ,commRevCommonDTO.getDescription()
    	        ,commRevCommonDTO.getRevisionhistId()
    	        ,commRevCommonDTO.getRevisionStatusId()
    	        ,"N"
    	        ,commRevCommonDTO.getWrkDeptId()
    	        ,commRevCommonDTO.getSelectedPmType()
    	        ,"Y"
    	        ,commRevCommonDTO.getSelectedWoType()
    	        ,"1"
    	        ,"T"
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int insertPmPoint(CommRevCommonDTO commRevCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAPMPOINT		               	");
    	query.append("(                                        	");
    	query.append("  pm_point_id,		 					");
    	query.append("  comp_no,			pm_id,				");
    	query.append("	check_type,			check_point,		");
    	query.append("  check_method,		is_active, 			");
    	query.append("  is_funcinsrslt,    	is_print,        	");
    	query.append("  pm_group_no,		step_num			");
    	query.append(")                                  		");
    	query.append("SELECT 									");
    	query.append("		 SQAPM_POINT_ID.NEXTVAL				");
    	query.append("		 ,x.compNo			,x.pmId			");
    	query.append("		 ,x.checkType		,x.checkPoint	");
    	query.append("		 ,x.checkMethod		,x.isActive		");
    	query.append("		 ,x.isFuncinsRslt	,x.isPrint		");
    	query.append("		 ,x.cdsysdNo		,x.cdsysdNo		");
    	query.append("FROM	 (									");
    	query.append("SELECT 									");
        query.append(" 		? AS compNo,	? AS pmId,			");
        query.append(" 		? AS checkType,	description AS checkPoint,	");
        query.append(" 		? AS checkMethod,	? AS isActive,	");
        query.append(" 		? AS isFuncinsRslt,	? AS isPrint,	");
        query.append(" 		cdsysd_no AS cdsysdNo		 		");
        query.append("FROM TACDSYSD 							");
        query.append("WHERE  list_type = 'FUNCINS_GEN_POINT'	");
        query.append("ORDER BY ord_no							");
        query.append(") x                                 		");
    	
    	Object[] objects = new Object[] {
    			commRevCommonDTO.getCompNo()
    			,commRevCommonDTO.getObjectId()
    			,"SEN"
    			,"판정"
    			,"Y"
    			,"Y"
    			,"Y"
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int insertAsset(CommRevCommonDTO commRevCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQUIPMENT				");
    	query.append("	(comp_no,		equip_id,			");
    	query.append("	 item_no,		description,		");
    	query.append("	 eq_status,		dept_id,			");
    	query.append("	 main_mng_id,	eqctg_type,			");
    	query.append("	 is_last_version,revisionhist_id,	");
    	query.append("	 revision_status,eqctg_id			");
    	query.append("	)	VALUES							");
    	query.append("	(?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?					");
    	query.append("	)									");
    	
    	Object[] objects = new Object[] {
    			commRevCommonDTO.getCompNo()
    			,commRevCommonDTO.getObjectId()
    			,commRevCommonDTO.getObjectNo()
    			,commRevCommonDTO.getDescription()
    			,"R"
    			,commRevCommonDTO.getWrkDeptId()
    			,commRevCommonDTO.getWrkEmpId()
    			,commRevCommonDTO.getEqCtgTypeId()
    			,"N"
    			,commRevCommonDTO.getRevisionhistId()
    			,commRevCommonDTO.getRevisionStatusId()
    			,commRevCommonDTO.getEqCtgId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int insertMold(CommRevCommonDTO commRevCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQMOLD								");
    	query.append("	(comp_no,		equip_id						");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?								");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			commRevCommonDTO.getCompNo()
    			,commRevCommonDTO.getObjectId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int insertTool(CommRevCommonDTO commRevCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQTOOL								");
    	query.append("	(comp_no,		equip_id						");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?								");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			commRevCommonDTO.getCompNo()
    			,commRevCommonDTO.getObjectId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int insertBuilding(CommRevCommonDTO commRevCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQBUILDING							");
    	query.append("	(comp_no,		equip_id						");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?								");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			commRevCommonDTO.getCompNo()
    			,commRevCommonDTO.getObjectId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int insertDevice(CommRevCommonDTO commRevCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQDEVICE							");
    	query.append("	(comp_no,		equip_id						");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?								");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			commRevCommonDTO.getCompNo()
    			,commRevCommonDTO.getObjectId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int insertStwrk(CommRevCommonDTO commRevCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TASTWRKLST                ");
    	query.append("    (comp_no,         stwrk_id,       ");
    	query.append("     stwrk_no,		description,	");
    	query.append("     reg_date,    	reg_by,			");
    	query.append("	   is_last_version, revisionhist_id,");
    	query.append("	   revision_status					");
    	query.append("    )    VALUES                       ");
    	query.append("    (?,               ?,             	");
    	query.append("     ?,               ?,              ");
    	query.append("     ?,               ?,              ");
    	query.append("     ?,               ?, 				");
    	query.append("     ?  								");
    	query.append("    )                                 ");
    	
    	Object[] objects = new Object[] {
    			commRevCommonDTO.getCompNo()
    			,commRevCommonDTO.getObjectId()
    			,commRevCommonDTO.getObjectNo()
    			,commRevCommonDTO.getDescription()
    	        ,commRevCommonDTO.getWrkDate()
    	        ,commRevCommonDTO.getEnterBy()
    	        ,"N"
    	        ,commRevCommonDTO.getRevisionhistId()
    	        ,commRevCommonDTO.getRevisionStatusId()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int insertEduYear(CommRevCommonDTO commRevCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TAEDUYEARPLAN                ");
        query.append("    (comp_no,         eduyearplan_id,       ");
        query.append("     eduyearplan_no,  eduyearplan_status,    ");
        query.append("     description,     is_last_version,         ");
        query.append("     revisionhist_id, revision_status");
        query.append("                       ");
        query.append("    )    VALUES                       ");
        query.append("    (?,               ?,              ");
        query.append("     ?,               ?,              ");
        query.append("     ?,               ?,              ");
        query.append("     ?,               ?               ");
        query.append("    )                                 ");
        
        Object[] objects = new Object[] {
                commRevCommonDTO.getCompNo()
                ,commRevCommonDTO.getObjectId()
                ,commRevCommonDTO.getObjectNo()
                ,"W"
                ,commRevCommonDTO.getDescription()
                ,"N"
                ,commRevCommonDTO.getRevisionhistId()
                ,commRevCommonDTO.getRevisionStatusId()
        };
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertEduCourse(CommRevCommonDTO commRevCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO TAEDUCRSLST(  ");
        query.append("        comp_no           ");
        query.append("        ,educrslst_id     ");
        query.append("        ,educrslst_no     ");
        query.append("        ,educrslst_type   ");
        query.append("        ,description      ");
        query.append("        ,is_use           ");
        query.append("        ,is_last_version  ");
        query.append("        ,revisionhist_id  ");
        query.append("        ,revision_status  ");
        query.append(") VALUES (                ");
        query.append("        ?                 ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append(")                         ");
        
        
        Object[] objects = new Object[] {
                commRevCommonDTO.getCompNo()
                ,commRevCommonDTO.getObjectId()
                ,commRevCommonDTO.getObjectNo()
                ,commRevCommonDTO.getParam()
                ,commRevCommonDTO.getDescription()
                ,"Y"
                ,"N"
                ,commRevCommonDTO.getRevisionhistId()
                ,commRevCommonDTO.getRevisionStatusId()
        };
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateRevHist(String revisionhistId, String revStat, String revStepStatus, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAREVISIONHIST SET	        ");
    	query.append("  revision_status			= ?		");
    	query.append("  ,revision_step_status	= ?		");
    	query.append("WHERE comp_no 			= ?     ");
    	query.append("AND	revisionhist_id 	= ?     ");
    	
    	Object[] objects = new Object[] {
    			revStat
    			,revStepStatus
    			,compNo
    			,revisionhistId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int updatePm(String objectId, String compNo, String isLastVersion, String revStat)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMLST SET	        ");
    	query.append("  is_last_version		= ?		");
    	query.append("  ,revision_status	= ?		");
    	query.append("WHERE comp_no = ?             ");
    	query.append("AND	pm_id 	= ?             ");
    	
    	Object[] objects = new Object[] {
    			isLastVersion
    			,revStat
    			,compNo
    			,objectId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int updatePmEquip(String objectId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMEQUIP SET	        					");
    	query.append("  last_sch_date	= TO_CHAR(SYSDATE, 'YYYYMMDD')	");
    	query.append("  ,next_sch_date	= TO_CHAR(SYSDATE, 'YYYYMMDD')	");
    	query.append("WHERE comp_no 	= ?             				");
    	query.append("AND	pmequip_id 	= ?								");
    	
    	Object[] objects = new Object[] {
    			compNo
    			,objectId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int updatePmiSched(String oldObjectId, String newObjectId, String pmEquipId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMINSSCHED SET	        ");
    	query.append("  	pm_id		= ?				");
    	query.append("  	,pmequip_id	= ?				");
    	query.append("WHERE comp_no 	= ?             ");
    	query.append("AND	pm_id 		= ?             ");
    	query.append("AND 	pmsched_status <> 'C' 		");

    	
    	Object[] objects = new Object[] {
    			newObjectId
    			,pmEquipId
    			,compNo
    			,oldObjectId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int updatePminsList(String oldObjectId, String newObjectId, String pmEquipId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMINSLIST SET	        ");
    	query.append("  	pm_id		= ?				");
    	query.append("WHERE comp_no 	= ?             ");
    	query.append("AND	pm_id 		= ?             ");
    	query.append("AND 	pmsched_status <> 'C' 		");

    	
    	Object[] objects = new Object[] {
    			newObjectId
    			,compNo
    			,oldObjectId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int updatePminsPoint(String oldObjectId, String newObjectId, String pmEquipId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMINSPOINT SET	        ");
    	query.append("  	pm_id		= ?				");
    	query.append("  	,pmequip_id	= ?				");
    	query.append("WHERE comp_no 	= ?             ");
    	query.append("AND	pm_id 		= ?             ");
    	query.append("AND 	pmsched_status <> 'C' 		");

    	
    	Object[] objects = new Object[] {
    			newObjectId
    			,pmEquipId
    			,compNo
    			,oldObjectId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int updateAsset(String objectId, String compNo, String isActive, String revStat)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAEQUIPMENT SET		");
    	query.append("	is_last_version = ?			");
    	query.append("	,revision_status = ?		");
    	query.append("WHERE 1=1						");
    	query.append("AND comp_no 	= ?				");
    	query.append("AND equip_id 	= ?				");
    	
    	Object[] objects = new Object[] {
    			isActive
    			,revStat
    			,compNo
    			,objectId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int updateStwrk(String objectId, String compNo, String isActive, String revStat)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TASTWRKLST SET			");
    	query.append("	is_last_version = ?			");
    	query.append("	,revision_status = ?		");
    	query.append("WHERE 1=1						");
    	query.append("AND comp_no 	= ?				");
    	query.append("AND stwrk_id 	= ?				");
    	
    	Object[] objects = new Object[] {
    			isActive
    			,revStat
    			,compNo
    			,objectId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateEduYear(String objectId, String compNo, String isActive, String revStat)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAEDUYEARPLAN SET         ");
        query.append("  is_last_version = ?         ");
        query.append("  ,revision_status = ?        ");
        query.append("WHERE 1=1                     ");
        query.append("AND comp_no   = ?             ");
        query.append("AND eduyearplan_id  = ?             ");
        
        Object[] objects = new Object[] {
                isActive
                ,revStat
                ,compNo
                ,objectId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateEduCourse(String objectId, String compNo, String isActive, String revStat)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAEDUCRSLST SET        ");
        query.append("  is_last_version = ?         ");
        query.append("  ,revision_status = ?        ");
        query.append("WHERE 1=1                     ");
        query.append("AND comp_no   = ?             ");
        query.append("AND educrslst_id  = ?         ");
        
        Object[] objects = new Object[] {
                isActive
                ,revStat
                ,compNo
                ,objectId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int updateEduPlan(String objectId, String compNo, String isActive, String revStat)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAEDUYEARPLAN SET      ");
        query.append("  is_last_version = ?         ");
        query.append("  ,revision_status = ?        ");
        query.append("WHERE 1=1                     ");
        query.append("AND comp_no   = ?             ");
        query.append("AND eduyearplan_id  = ?       ");
        
        Object[] objects = new Object[] {
                isActive
                ,revStat
                ,compNo
                ,objectId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int deletePmins(String oldObjectId, String newObjectId, String pmEquipId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                                 				");
        query.append("SP_PM_MAKE_TO_ONESCHED_DELETE(?, ?, ?, TO_CHAR(SYSDATE,'YYYYMMDD'));	");
        query.append("end;                                                  				");
    	
    	Object[] objects = new Object[] {
    			compNo
    			,newObjectId
    			,pmEquipId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int createPmins(String oldObjectId, String newObjectId, String pmEquipId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                             ");
        query.append("SP_PM_MAKE_TO_ONESCHED(?, ?);		");
        query.append("end;                              ");
    	
    	Object[] objects = new Object[] {
    			compNo
    			,newObjectId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * Delete Event Pm Sched Relation
     * @author hankyul
     * @version $Id: CommRevCommonDTO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param commRevCommonDTO
     * @param user
     * @return
     */
    public int deleteEvtPmMstr(String oldObjectId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPMINSLIST  									");
    	query.append("WHERE pminslist_id IN ( 									");
    	query.append("	SELECT 	x.pminslist_id 									");
    	query.append("	FROM 	TAPMINSSCHED x LEFT OUTER JOIN TAPMINSSCHED y	");
    	query.append("			ON x.comp_no = y.comp_no 						");
    	query.append("			AND x.p_pminssched_id = y.pminssched_id 		");
    	query.append("	WHERE 	1=1 											");
    	query.append("	AND	 	y.comp_no 	= ?									");
    	query.append("	AND	 	y.pm_id 	= ?									");
    	query.append("	AND 	x.pmsched_status <> 'C' 						");
    	query.append(") 														");

    	
    	Object[] objects = new Object[] {
    			compNo
    			,oldObjectId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int deleteEvtPmPoint(String oldObjectId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPMINSPOINT  								");
    	query.append("WHERE pminssched_id IN ( 									");
    	query.append("	SELECT 	x.pminssched_id 								");
    	query.append("	FROM 	TAPMINSSCHED x LEFT OUTER JOIN TAPMINSSCHED y	");
    	query.append("			ON x.comp_no = y.comp_no 						");
    	query.append("			AND x.p_pminssched_id = y.pminssched_id 		");
    	query.append("	WHERE 	1=1 											");
    	query.append("	AND	 	y.comp_no 	= ?									");
    	query.append("	AND	 	y.pm_id 	= ?									");
    	query.append("	AND 	x.pmsched_status <> 'C' 						");
    	query.append(") 														");

    	
    	Object[] objects = new Object[] {
    			compNo
    			,oldObjectId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int deleteEvtPmESched(String oldObjectId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPMEVENTSCHED  								");
    	query.append("WHERE pminssched_id IN ( 									");
    	query.append("	SELECT 	x.pminssched_id 								");
    	query.append("	FROM 	TAPMINSSCHED x LEFT OUTER JOIN TAPMINSSCHED y	");
    	query.append("			ON x.comp_no = y.comp_no 						");
    	query.append("			AND x.p_pminssched_id = y.pminssched_id 		");
    	query.append("	WHERE 	1=1 											");
    	query.append("	AND	 	y.comp_no 	= ?									");
    	query.append("	AND	 	y.pm_id 	= ?									");
    	query.append("	AND 	x.pmsched_status <> 'C' 						");
    	query.append(") 														");

    	
    	Object[] objects = new Object[] {
    			compNo
    			,oldObjectId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int deleteEvtPmSched(String oldObjectId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPMINSSCHED  								");
    	query.append("WHERE pminssched_id IN ( 									");
    	query.append("	SELECT 	x.pminssched_id 								");
    	query.append("	FROM 	TAPMINSSCHED x LEFT OUTER JOIN TAPMINSSCHED y	");
    	query.append("			ON x.comp_no = y.comp_no 						");
    	query.append("			AND x.p_pminssched_id = y.pminssched_id 		");
    	query.append("	WHERE 	1=1 											");
    	query.append("	AND	 	y.comp_no 	= ?									");
    	query.append("	AND	 	y.pm_id 	= ?									");
    	query.append("	AND 	x.pmsched_status <> 'C' 						");
    	query.append(") 														");

    	
    	Object[] objects = new Object[] {
    			compNo
    			,oldObjectId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * Validation
     * 저장시 각종 Validation
     * @author hankyul
     * @version $Id: CommRevCommonDTO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param commRevCommonDTO
     * @param user
     * @return
     */
    public String validRevNo(CommRevCommonDTO commRevCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT count(*) 			");
    	query.append("FROM TAREVISIONHIST		");
    	query.append("WHERE 1=1					");
    	query.getAndQuery("comp_no", user.getCompNo());
    	query.getAndQuery("revision_object_type", commRevCommonDTO.getRevisionObjType());
    	query.getAndQuery("object_no", commRevCommonDTO.getObjectNo());
    	query.getAndQuery("rev_no", commRevCommonDTO.getRevNo());
    	
    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    public String validPmNo(CommRevCommonDTO commRevCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT count(*) 			");
    	query.append("FROM TAPMLST			");
    	query.append("WHERE 1=1					");
    	query.getAndQuery("comp_no", user.getCompNo());
    	query.getAndQuery("pm_no", commRevCommonDTO.getObjectNo());
    	
    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    public String validItemNo(CommRevCommonDTO commRevCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT count(*) 			");
    	query.append("FROM TAEQUIPMENT			");
    	query.append("WHERE 1=1					");
    	query.getAndQuery("comp_no", user.getCompNo());
    	query.getAndQuery("item_no", commRevCommonDTO.getObjectNo());
    	
    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    public String validStwrkNo(CommRevCommonDTO commRevCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT count(*) 			");
    	query.append("FROM TASTWRKLST			");
    	query.append("WHERE 1=1					");
    	query.getAndQuery("comp_no", user.getCompNo());
    	query.getAndQuery("stwrk_no", commRevCommonDTO.getObjectNo());
    	
    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    public String validEduNo(CommRevCommonDTO commRevCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT count(*)           ");
        query.append("FROM TAEDUYEARPLAN           ");
        query.append("WHERE 1=1                 ");
        query.getAndQuery("comp_no", user.getCompNo());
        query.getAndQuery("eduyearplan_no", commRevCommonDTO.getObjectNo());
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    public String validEduCourseNo(CommRevCommonDTO commRevCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT count(*)           ");
        query.append("FROM TAEDUCRSLST          ");
        query.append("WHERE 1=1                 ");
        query.getAndQuery("comp_no", user.getCompNo());
        query.getAndQuery("educrslst_no", commRevCommonDTO.getObjectNo());
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    public String chedkPendSched(CommRevCommonDTO commRevCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT sum(cnt) 					");
    	query.append("FROM (							");
    	query.append("SELECT count(*) AS cnt			");
    	query.append("FROM 	 TAPMINSLIST				");
    	query.append("WHERE  1=1						");
    	query.getAndQuery("comp_no", user.getCompNo());
    	query.append("AND 	 pm_id = (SELECT object_id FROM TAREVISIONHIST WHERE revisionhist_id = '"+commRevCommonDTO.getOldRevisionhistId()+"')	");
    	query.append("AND	 wkor_date <= TO_CHAR(SYSDATE, 'YYYYMMDD')	");
    	query.append("AND 	 pmsched_status <> 'C'		");
    	query.append("UNION ALL							");
    	query.append("SELECT count(*) AS cnt			");
    	query.append("FROM 	 TAPMINSDLIST				");
    	query.append("WHERE  1=1						");
    	query.getAndQuery("comp_no", user.getCompNo());
    	query.append("AND 	 pm_id = (SELECT object_id FROM TAREVISIONHIST WHERE revisionhist_id = '"+commRevCommonDTO.getOldRevisionhistId()+"')	");
    	query.append("AND	 wkor_date <= TO_CHAR(SYSDATE, 'YYYYMMDD')	");
    	query.append("AND 	 pmsched_status <> 'C'		");
    	query.append(")									");
    	
    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    /**
     * 현재 가장 최신버전의 ID값 조회
     * @author hankyul
     * @version $Id: CommRevCommonDTO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param objectNo
     * @param compNo
     * @return
     */ 
    public List findOldPm(String objectNo, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 								");
        query.append(" 		pm_id 	 		AS objId		");
        query.append(" 		,wo_type		AS woType 		");
        query.append(" 		,pm_type		AS pmType 		");
        query.append(" 		,work_kind		AS workKind		");
        query.append(" 		,cycle		 					");
        query.append(" 		,period_type	AS periodType 	");
        query.append(" 		,dow	 						");
        query.append(" 		,week_nd		AS weekNd 		");
        query.append(" 		,init_wrk_date	AS initWrkDate 	");
        query.append(" 		,work_number	AS workNumber 	");
        query.append(" 		,wrkcallist_id	AS wrkCalListId ");
        query.append(" 		,is_active		AS isActive		");
        query.append("FROM TAPMLST 							");
        query.append("WHERE  comp_no = '"+compNo+"'			");
        query.append("  AND  pm_no = '"+objectNo+"'			");
        query.append("  AND  is_last_version = 'Y'			");
     
        return getJdbcTemplate().queryForList(query.toString());
    }
    public List findNewPm(String objectId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 								");
        query.append(" 		cycle		 					");
        query.append(" 		,period_type	AS periodType 	");
        query.append(" 		,dow	 						");
        query.append(" 		,week_nd		AS weekNd 		");
        query.append(" 		,init_wrk_date	AS initWrkDate 	");
        query.append(" 		,work_number	AS workNumber 	");
        query.append(" 		,wrkcallist_id	AS wrkCalListId ");
        query.append(" 		,is_active		AS isActive		");
        query.append("FROM TAPMLST 							");
        query.append("WHERE  comp_no = '"+compNo+"'			");
        query.append("  AND  pm_id = '"+objectId+"'			");
     
        return getJdbcTemplate().queryForList(query.toString());
    }
    public String findOldAsset(String objectNo, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT equip_id FROM TAEQUIPMENT 		");
        query.append("WHERE comp_no = '"+compNo+"'			");
        query.append("  AND item_no = '"+objectNo+"'		");
        query.append("  AND is_last_version = 'Y'			");
     
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    public String findOldStwrk(String objectNo, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT stwrk_id FROM TASTWRKLST		");
        query.append("WHERE comp_no = '"+compNo+"'			");
        query.append("  AND stwrk_no = '"+objectNo+"'		");
        query.append("  AND is_last_version = 'Y'			");
     
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    public String findOldEduCourse(String objectNo, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                ");
        query.append("      educrslst_id                    ");
        query.append("FROM  TAEDUCRSLST	                    ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no = '"+compNo+"'		    ");
        query.append("AND   educrslst_no = '"+objectNo+"'   ");
        query.append("AND   is_last_version = 'Y'			");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }

    public String findOldEduYear(String objectNo, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                ");
        query.append("      eduyearplan_id                  ");
        query.append("FROM  TAEDUYEARPLAN	                ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no = '"+compNo+"'		    ");
        query.append("AND   eduyearplan_no = '"+objectNo+"' ");
        query.append("AND   is_last_version = 'Y'			");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    /**
     * 표준작업(STWRK) 항목변경
     * @author hankyul
     * @version $Id: CommRevCommonDTO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param oldObjectId
     * @param newObjectId
     * @return
     */
    public String[][] findChangePointId(String oldObjectId, String newObjectId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
        
    	query.append("SELECT												            ");
    	query.append("		 old.stwrk_point_id 	AS oldPointId			            ");
    	query.append("		,new.stwrk_point_id 	AS newPointId  			            ");
    	query.append("		,new.stwrk_point_no 	AS newPointNo  			            ");
    	query.append("		,new.check_method 		AS checkMethod  		            ");
    	query.append("		,new.check_point 		AS checkPoint  			            ");
    	query.append("		,new.eqasmb_id 			AS eqasmbId  			            ");
    	query.append("		,new.fit_basis 			AS fitBasis  			            ");
    	query.append("		,new.check_type 		AS checkType  			            ");
    	query.append("		,new.check_min 			AS checkMin  			            ");
    	query.append("		,new.check_max 			AS checkMax  			            ");
    	query.append("		,new.check_basis_val 	AS checkBasisVal  			        ");
    	query.append("		,new.uom 				AS uom  			            	");
    	query.append("	FROM  												            ");
    	query.append("		(SELECT comp_no, 		stwrk_point_no, 	stwrk_point_id,	");
    	query.append("	    		check_method,	check_point, 		eqasmb_id,		");
    	query.append("				fit_basis, 		check_type, 		check_min,		");
    	query.append("				check_max, 		check_basis_val,	uom				");
    	query.append("		   FROM TASTWRKPOINT										");
    	query.append("		  WHERE stwrk_id =?) old 									");
    	query.append("		INNER JOIN 													");
    	query.append("		(SELECT comp_no, 		stwrk_point_no, 	stwrk_point_id,	");
    	query.append("	    		check_method,	check_point, 		eqasmb_id,		");
    	query.append("				fit_basis, 		check_type, 		check_min,		");
    	query.append("				check_max, 		check_basis_val,	uom				");
    	query.append("		   FROM TASTWRKPOINT 							            ");
    	query.append("		  WHERE stwrk_id =?) new 						            ");
    	query.append("		ON 	old.comp_no = new.comp_no 					            ");
    	query.append("		AND old.stwrk_point_no = new.stwrk_point_no  	            ");
    	query.append("WHERE new.comp_no = ? 								            ");
    	query.append("	AND ( 												            ");
    	query.append("		old.check_method != new.check_method  			            ");
    	query.append("		OR old.check_point != new.check_point  			            ");
    	query.append("		OR old.eqasmb_id != new.eqasmb_id 				            ");
    	query.append("		OR old.fit_basis != new.fit_basis 				            ");
    	query.append("		OR old.check_type != new.check_type 			            ");
    	query.append("		OR old.check_min != new.check_min 				            ");
    	query.append("		OR old.check_max != new.check_max 				            ");
    	query.append("		OR old.check_basis_val != new.check_basis_val 	            ");
    	query.append("		OR old.uom != new.uom 							            ");
    	query.append("		) 												            ");
    	

    	Object[] objects = new Object[] {
    			oldObjectId
                ,newObjectId
                ,compNo
        };
     
        return QueryBuffer.toStringArray(getJdbcTemplate().queryForList(query.toString(), objects));
    }
    public String[] findChangePmId(String oldObjectId, String newObjectId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
        
    	query.append("SELECT DISTINCT x.pm_id  												");
    	query.append("  FROM TAPMLST x INNER JOIN TAPMPOINT y 								");
    	query.append("	  ON x.comp_no = y.comp_no 											");
    	query.append("   AND x.pm_id = Y.pm_id 												");
    	query.append(" WHERE 1=1 															");
    	query.append("   AND x.is_active = 'Y' 												");
    	query.append("	 AND x.is_last_version = 'Y' 										");
    	query.append("	 AND stwrk_point_id IN ( 											");
    	query.append("    SELECT                                                            ");
    	query.append("              OLD.stwrk_point_id     AS oldPointId 					");
    	query.append("     	FROM  												            ");
    	query.append("     		(SELECT comp_no, 		stwrk_point_no, 	stwrk_point_id,	");
    	query.append("     	    		check_method,	check_point, 		eqasmb_id,		");
    	query.append("     				fit_basis, 		check_type, 		check_min,		");
    	query.append("     				check_max, 		check_basis_val,	uom				");
    	query.append("     		   FROM TASTWRKPOINT										");
    	query.append("     		  WHERE stwrk_id =?) old 									");
    	query.append("     		INNER JOIN 													");
    	query.append("     		(SELECT comp_no, 		stwrk_point_no, 	stwrk_point_id,	");
    	query.append("     	    		check_method,	check_point, 		eqasmb_id,		");
    	query.append("     				fit_basis, 		check_type, 		check_min,		");
    	query.append("     				check_max, 		check_basis_val,	uom				");
    	query.append("     		   FROM TASTWRKPOINT 							            ");
    	query.append("     		  WHERE stwrk_id =?) new 						            ");
    	query.append("     		ON 	old.comp_no = new.comp_no 					            ");
    	query.append("     		AND old.stwrk_point_no = new.stwrk_point_no  	            ");
    	query.append("    WHERE new.comp_no = ? 								            ");
    	query.append("     	AND ( 												            ");
    	query.append("     		old.check_method != new.check_method  			            ");
    	query.append("     		OR old.check_point != new.check_point  			            ");
    	query.append("     		OR old.eqasmb_id != new.eqasmb_id 				            ");
    	query.append("     		OR old.fit_basis != new.fit_basis 				            ");
    	query.append("     		OR old.check_type != new.check_type 			            ");
    	query.append("     		OR old.check_min != new.check_min 				            ");
    	query.append("     		OR old.check_max != new.check_max 				            ");
    	query.append("     		OR old.check_basis_val != new.check_basis_val 	            ");
    	query.append("     		OR old.uom != new.uom 							            ");
    	query.append("     		) 												            ");
    	query.append("		) 												            	");
    	

    	Object[] objects = new Object[] {
    			oldObjectId
                ,newObjectId
                ,compNo
        };
     
        return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString(), objects));
    }
    
    public int updatePmPoint(String[] pmPoint, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMPOINT SET			");
    	query.append("	check_method 		= ?		");
    	query.append("	,check_point 		= ?		");
    	query.append("	,eqasmb_id 			= ?		");
    	query.append("	,fit_basis 			= ?		");
    	query.append("	,check_type 		= ?		");
    	query.append("	,check_min 			= ?		");
    	query.append("	,check_max 			= ?		");
    	query.append("	,check_basis_val	= ?		");
    	query.append("	,uom				= ?		");
    	query.append("	,stwrk_point_id		= ?		");
    	query.append("	,pm_point_no		= ?		");
    	query.append("WHERE 1=1						");
    	query.append("AND comp_no 			= ?		");
    	query.append("AND stwrk_point_id	= ?		");
    	query.append("AND pm_id IN (				");
    	query.append("				SELECT 	pm_id FROM 	TAPMLST		");
    	query.append("				WHERE 	comp_no	= ? 			");
    	query.append("				AND 	is_last_version = 'Y'	");
    	query.append("				AND	 	is_active = 'Y' 	  	");
    	query.append("			   ) 				");

    	
    	Object[] objects = new Object[] {
    			pmPoint[3]	//점검방법
    			,pmPoint[4]	//점검항목
    			,pmPoint[5]	//작업부위
    			,pmPoint[6]	//적정기준
    			,pmPoint[7]	//판정구분				
    			,pmPoint[8]	//최소값
    			,pmPoint[9]	//최대값
    			,pmPoint[10] //기준값
    			,pmPoint[11] //단위
    			,pmPoint[1]	//new점검항목ID
    			,pmPoint[2]	//new점검항목No
    			,compNo
    			,pmPoint[0]	//old점검항목ID
    			,compNo
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * revision insert
     * @author jung7126
     * @version $Id: CommRevDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param commRevCommonDTO
     * @return
     */
    public int copyRevHist(CommRevCommonDTO commRevCommonDTO, String oldObjectId)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAREVISIONHIST               				");
    	query.append("(                                        				");
    	query.append("  revisionhist_id,			comp_no,            	");
    	query.append("  object_id,  				object_no,       		");
    	query.append("	revision_object_type,      	doc_no,                 ");
    	query.append("  revision_status,         	revision_step_status,	");
    	query.append("  revision_type,           	rev_no,        			");
    	query.append("  wrk_date,           		wrk_id,         		");
    	query.append("  revision_gen_type,			rev_desc       			");
    	query.append(")		                                  				");
    	query.append("SELECT                                   				");
    	query.append("    ?,							comp_no,            ");
    	query.append("    ?,               				object_no,          ");
    	query.append("    revision_object_type,         doc_no,             ");
    	query.append("    ?,               				?,                  ");
    	query.append("    ?,               				?,             		");
    	query.append("    TO_CHAR(SYSDATE,'YYYYMMDD'),  ?,                  ");
    	query.append("    ?,							?		            ");
    	query.append("FROM   TAREVISIONHIST                                 ");
    	query.append("WHERE  comp_no = ?        	                        ");
    	query.append("AND	 object_id = ?                            		");
    	query.append("AND	 revision_object_type = ?                       ");

    	
    	Object[] objects = new Object[] {
    			commRevCommonDTO.getRevisionhistId()
    	        ,commRevCommonDTO.getObjectId()
    	        ,commRevCommonDTO.getRevisionStatusId()
    	        ,"WRT"
    	        ,commRevCommonDTO.getRevisionType()
    	        ,commRevCommonDTO.getRevNo()
    	        ,commRevCommonDTO.getWrkEmpId()
    	        ,commRevCommonDTO.getRevisionGenType()
    	        ,commRevCommonDTO.getRevDesc()
    	        ,commRevCommonDTO.getCompNo()
    	        ,oldObjectId
    	        ,commRevCommonDTO.getRevisionObjType()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }

    public int deleteRevHist(String revisionhistId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAREVISIONHIST 	    ");
    	query.append("WHERE comp_no 			= ?     ");
    	query.append("AND	revisionhist_id 	= ?     ");
    	
    	Object[] objects = new Object[] {
    			compNo
    			,revisionhistId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }

	@Override
	public List<Map<String, String>> findPmList(String stwrkId, String stwrkNo, String compNo) 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT																				");
		query.append("       TO_CHAR(x.pm_id) pmId												    		");
		query.append("       ,x.pm_no pmNo																	");
		query.append("       ,x.pm_type pmType																");
		query.append("       ,x.work_kind workKind															");
		query.append("       ,TO_CHAR(y.pmequip_id) pmequipId												");
		query.append("FROM   TAPMLST x INNER JOIN TAPMEQUIP y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id");
		query.append("WHERE  y.equip_id IN (																");
		query.append("						SELECT															");
		query.append("     					 	   x.equip_id												");
		query.append("						FROM   TAEQUIPMENT x  LEFT OUTER JOIN TAEQNAVIGATION y ON x.comp_no = y.comp_no AND x.equip_id = y.equip_id	");
		query.append("						WHERE 1=1														");
		query.append("    					  AND x.comp_no = ?												");
		query.append("    					  AND x.is_last_version = 'Y'									");
		query.append("    					  AND x.eq_status = 'R'											");
		query.append("    					  AND x.eqctg_type IN ('AS', 'BD', 'IT', 'UT') 					");
		query.append("   					  AND x.eqctg_id IN (SELECT a.eqctg_id							");
		query.append("                                           FROM   TAEQCTG a 							");
		query.append("                                			 START WITH eqctg_id = (SELECT c.eqctg_id FROM TASTWRKLST c WHERE c.comp_no = ? AND c.stwrk_id = ? )");
		query.append("                                			 CONNECT BY PRIOR eqctg_id = a.p_eqctg_id	");
		query.append("                              		    )											");
		query.append(")																						");
		query.append("AND pm_type = 'EINS'																	");
		query.append("AND work_kind IN ('FPREINS','FPOSINS','FRSTINS','TECHINFO') --사전,사후,결과,기술성능기록부	");
		query.append("AND stwrk_no = ?																		");


		Object[] objects = new Object[] {
				compNo,
				compNo,
				stwrkId,
				stwrkNo				
    	};
		
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
	}

	@Override
	public List<Map<String, String>> findAddedPointList(String oldObjectId, String newObjectId, String compNo) 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT 														");
		query.append("       TO_CHAR(x.stwrk_id) stwrkId,    						");
		query.append("       TO_CHAR(x.stwrk_point_id) stwrkPointId,				");
		query.append("       x.stwrk_point_no stwrkPointNo,							");
		query.append("       x.check_point checkPoint,								");
//		query.append("       NVL(x.is_fins_rslt,'N') isFinsRslt,					");
//		query.append("       NVL(x.is_fins,'N') isFins, 							");
		query.append("       COUNT(1) OVER (PARTITION BY step_num, cycle, period_type, usage,  schedule_type) cnt	");
		query.append("FROM   TASTWRKPOINT x 										");
		query.append("WHERE  1 = 1													");
		query.append("  AND  x.stwrk_id = ?											");
		query.append("  AND  x.stwrk_point_no NOT IN (SELECT 						");
		query.append("                                       y.stwrk_point_no		");
		query.append("                                FROM   tastwrkpoint y			");
		query.append("                                WHERE  y.stwrk_id = ?			");
		query.append("                                )								");
		query.append("ORDER BY step_num, cycle, period_type, usage,  schedule_type 	");


		Object[] objects = new Object[] {
				newObjectId,
				oldObjectId
    	};

        return getJdbcTemplate().queryForList(query.toString(), objects);
	}

	@Override
	public void execSP_PM_MAKE_MASTER_BYSTDPOINT(String compNo, String stwrkPointId) {
		QueryBuffer query = new QueryBuffer();
        
		System.out.println("!!!!"+stwrkPointId);
		
        query.append("begin                                                 			");
        query.append("SP_PM_MAKE_MASTER_BYSTDPOINT('"+compNo+"','"+stwrkPointId+"'); 	");
        query.append("end;                                                  			");
        
        this.getJdbcTemplate().execute(query.toString());
	}

	@Override
	public void addPmPoint(String newPmId, String stwrkPointId, String compNo, String pmPointId, String pmequipId) 
	{
		QueryBuffer query = new QueryBuffer();
    	
		query.append("INSERT INTO TAPMPOINT                             													");
		query.append("    (comp_no,          pm_point_id,               pm_id,               pmequip_id,                	");
		query.append("     step_num,         eqasmb_id,                 check_point,         check_method,              	");
		query.append("     fit_basis,        check_type,                check_min,           check_basis_val,           	");
		query.append("     check_max,        uom,                       is_active,           REMARK,                    	");
		query.append("     eqasmb_desc,      pm_point_no                                          							");
		query.append("    )    																								");
		query.append("SELECT																								");
		query.append("      ?,               ?,                        ?,                    ?,							");
		query.append("      y.step_num,      y.eqasmb_id,              y.check_point,        y.check_method,				");
		query.append("      y.fit_basis,     y.check_type,             y.check_min ,         y.check_basis_val,				");
		query.append("      y.check_max,     y.uom,                    'Y',                  '',							");
		query.append("      '',              y.stwrk_point_no  																");
		query.append("FROM  TASTWRKPOINT y 																					");
		query.append("WHERE 1=1      																						");
		query.append("  AND comp_no 		=  ?																			");
		query.append("  AND stwrk_point_id 	= ?               																");

    	
    	Object[] objects = new Object[] {
    			compNo
    			,pmPointId
    			,newPmId
    			,pmequipId
    			,compNo
    			,stwrkPointId
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public void addPmPointToRslt(String pmPointId, String newPmId, String compNo, String pminsschedId, String pminslistId) 
	{
		QueryBuffer query = new QueryBuffer();
    	
		query.append("insert into TAPMINSPOINT(							");
		query.append("            comp_no								");
		query.append("            ,pminspoint_id						");
		query.append("            ,pminslist_id							");
		query.append("            ,pminssched_id						");
		query.append("            ,pm_id								");
		query.append("            ,pmequip_id							");
		query.append("            ,equip_id								");
		query.append("            ,pmsched_status						");
		query.append("            ,pm_point_id							");
		query.append("            ,pm_point_rslt_status					");
		query.append("            ,remark								");
		query.append("          )										");
		query.append("select ? as comp_no								");
		query.append("       ,sqapminspoint_id.nextval as pminspoint_id	");
		query.append("       ,? as pminslist_id							");
		query.append("       ,? as pminssched_id						");
		query.append("       ,a.pm_id									");
		query.append("       ,a.pmequip_id								");
		query.append("       ,(SELECT k.equip_id FROM TAPMEQUIP k WHERE k.pmequip_id = a.pmequip_id)					");
		query.append("       ,(SELECT x.pmsched_status FROM TAPMINSSCHED x WHERE pminssched_id = ? ) as pmsched_status	");
		query.append("       ,a.pm_point_id                as pm_point_id												");
		query.append("       ,(select cdsysd_no from 										");
		query.append("                            (select * from tacdsysd					");
		query.append("                             where list_type='PM_POINT_RSLT_STATUS'	");
		query.append("                               and is_use = 'Y'						");
		query.append("                            order by ord_no)							");
		query.append("                          where rownum=1)as pm_point_rslt_status		");
		query.append("       ,a.remark														");
		query.append("from  tapmpoint a														");
		query.append("where 1=1																");
		query.append("  and a.comp_no = ?													");
		query.append("  and a.pm_id =  ?													");
		query.append("  and a.is_active = 'Y'												");

    	
    	Object[] objects = new Object[] {
    			compNo
    			,pminslistId
    			,pminsschedId
    			,pminsschedId
    			,compNo
    			,newPmId
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public List<Map<String,String>> findSchedListId(String newPmId, String compNo) 
	{
		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT pminssched_id, pminslist_id FROM tapminssched		");
        query.append("WHERE comp_no = '"+compNo+"'								");
        query.append("  AND pm_id = '"+newPmId+"'								");
     
        return getJdbcTemplate().queryForList(query.toString());
	}
	
	public List getDocInfo(String objectId, String objectType, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 									");
        query.append("    	  x.doc_id 			AS docId  		");
        query.append("	FROM TADOCUMENT x INNER JOIN TAOBJDOC z	");
        query.append("    ON x.comp_no = z.comp_no  			");
        query.append(" 	 AND x.doc_id = z.doc_id 				");
        query.append(" WHERE 1=1 								");
        query.append("	 AND x.comp_no = ? 						");
        query.append("	 AND z.object_type = ? 					");
        query.append("	 AND z.object_id = ? 					");

        Object[] objects = new Object[] {
        		user.getCompNo()
    			,objectType
    			,objectId
    	};
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
    }
	
	public List getDocDataInfo(String oldDocId, String objectType, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 									");
        query.append("    	 y.docdata_id		AS docDataId 	");
        query.append("    	 ,y.nf_file_path	AS nfFilePath 	");
        query.append("	FROM TADOCDATA y 						");
        query.append(" WHERE 1=1 								");
        query.append("	 AND y.comp_no = ? 						");
        query.append("	 AND y.doc_id = ? 						");

        Object[] objects = new Object[] {
        		user.getCompNo()
    			,oldDocId
    	};
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
    }

	public int insertCopyObjDoc(String oldDocId, String newDocId, String newObjectId, String compNo) 
	{
		QueryBuffer query = new QueryBuffer();
    	
		query.append("INSERT INTO TAOBJDOC						");
		query.append("SELECT 									");
		query.append("       x.comp_no							");
		query.append("       ,SQAOBJDOC_ID.NEXTVAL				");
		query.append("       ,x.object_type						");
		query.append("       ,?									");
		query.append("       ,?									");
		query.append("FROM  TAOBJDOC x							");
		query.append("WHERE 1=1									");
		query.append("  AND x.comp_no = ?						");
		query.append("  and x.doc_id =  ?						");

    	
    	Object[] objects = new Object[] {
    			newObjectId
    			,newDocId
    			,compNo
    			,oldDocId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
	}

	public int insertCopyDocument(String oldDocId, String newDocId, String compNo) 
	{
		QueryBuffer query = new QueryBuffer();
    	
		query.append("INSERT INTO TADOCUMENT					");
		query.append("SELECT 									");
		query.append("       x.comp_no							");
		query.append("       ,?									");
		query.append("       ,x.doc_no							");
		query.append("       ,x.description						");
		query.append("       ,x.doc_categ						");
		query.append("       ,x.secur_grade						");
		query.append("       ,x.dept_id							");
		query.append("       ,x.reg_id							");
		query.append("       ,x.reg_date						");
		query.append("       ,x.object_type						");
		query.append("       ,x.docctg_id						");
		query.append("       ,x.pubdoc_yn						");
		query.append("FROM  TADOCUMENT x						");
		query.append("WHERE 1=1									");
		query.append("  AND x.comp_no = ?						");
		query.append("  and x.doc_id =  ?						");

    	
    	Object[] objects = new Object[] {
    			newDocId
    			,compNo
    			,oldDocId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
	}

	public int insertCopyDocData(String newDocId, String oldDocDataId, String newDocDataId, String compNo) 
	{
		QueryBuffer query = new QueryBuffer();
    	
		query.append("INSERT INTO TADOCDATA						");
		query.append("SELECT 									");
		query.append("       x.comp_no							");
		query.append("       ,?									");
		query.append("       ,?									");
		query.append("       ,x.file_name						");
		query.append("       ,x.file_ext						");
		query.append("       ,x.file_size						");
		query.append("       ,x.nf_file_name					");
		query.append("       ,x.nf_file_path					");
		query.append("FROM  TADOCDATA x							");
		query.append("WHERE 1=1									");
		query.append("  AND x.comp_no = ?						");
		query.append("  and x.docdata_id =  ?					");

    	
    	Object[] objects = new Object[] {
    			newDocDataId
    			,newDocId
    			,compNo
    			,oldDocDataId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
	}
}


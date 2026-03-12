package dream.work.pm.list.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.work.pm.list.dao.MaPmMstrDetailDAO;
import dream.work.pm.list.dto.MaPmMstrDetailDTO;

/**
 * 상세 dao
 * 
 * @author jung7126
 * @version $Id: MaPmMstrDetailDAO.java,v 1.0 2015/12/02 08:25:47 jung7126 Exp $
 * @since 1.0
 * @spring.bean id="maPmMstrDetailDAOTarget"
 * @spring.txbn id="maPmMstrDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmMstrDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPmMstrDetailDAO
{
    /**
     * detail find
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param eqCtgId
     * @param compNo
     * @return
     */
    public MaPmMstrDetailDTO findDetail(String pmId, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                                                            ");
        query.append("        x.pm_no pmNo,                                                                             ");
        query.append("        x.description,                                                                            ");
        query.append("        x.dept_id deptId,                                                                         ");
        query.append("        dbo.SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+compNo+"') deptDesc,                           ");
        query.append("        x.wkctr_id wkCtrId,                                                                       ");
        query.append("		 (SELECT description																		");
        query.append("		  FROM TAWKCTR																				");
        query.append("		  WHERE comp_no = x.comp_no																	");
        query.append("		  AND wkctr_id = x.wkctr_id) 					 								wkCtrDesc,	");
        query.append("        x.pm_type pmType,                                                                         ");
        query.append("        dbo.SFACODE_TO_DESC(x.pm_type, x.wo_type+'_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmTypeDesc,             ");
        query.append("        x.schedule_type scheduleType,                                                             ");
        query.append("        dbo.SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') scheduleTypeDesc,    ");
        query.append("        x.cycle,                                                                                  ");
        query.append("        x.period_type periodType,                                                                 ");
        query.append("        dbo.SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') periodTypeDesc,          ");
        query.append("        x.USAGE,                                                                                  ");
        query.append("        x.init_wrk_date initWrkDate,                                                              ");
        query.append("        x.is_active isActive,                                                                     ");
        query.append("        x.wo_res_bef woResBef,                                                                    ");
        query.append("        x.REMARK,                                                                                 ");
        query.append("        x.pm_categ pmCateg,                                                       ");
        query.append("        dbo.SFACODE_TO_DESC(x.pm_categ, 'PM_CATEG', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmCategDesc,   ");
        query.append("        x.wo_type woType,                                                         ");
        query.append("        dbo.SFACODE_TO_DESC(x.wo_type, 'WO_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') woTypeDesc,      ");
        query.append("        x.emp_id empId,                                                           ");
        query.append("        (SELECT emp_name                                                          ");
        query.append("         FROM   TAEMP a                                                           ");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                                     ");
        query.append("        pm_id pmId ,                                                                               ");
        query.append("        eqloc_id eqLocId,                                                                          ");
        query.append("		   (SELECT full_desc											");
        query.append("		     FROM TAEQLOC												");
        query.append("		     WHERE comp_no = x.comp_no									");
        query.append("		      AND eqloc_id = x.eqloc_id)				eqLocDesc,		");
        query.append("        wrkcallist_id 								wrkcalListId,	");
        query.append("		   (SELECT description											");
        query.append("		     FROM TAWRKCALLIST											");
        query.append("		     WHERE comp_no = x.comp_no									");
        query.append("		      AND wrkcallist_id = x.wrkcallist_id)		wrkcalListDesc,	");
        query.append("		   (SELECT max(last_sch_date)									");
        query.append("		      FROM TAPMEQUIP											");
        query.append("		     WHERE comp_no = x.comp_no									");
        query.append("		       AND pm_id = x.pm_id)						lastSchDate		");
        query.append("        ,x.courselist_id                                      courselistId     ");
        query.append("        ,(SELECT description FROM TACOURSELIST WHERE courselist_id=x.courselist_id)     trainDesc        ");
        query.append("        ,x.work_number                            workNumber   ");
        query.append("FROM    TAPMLST x                                                                                 ");
        query.append("WHERE  x.pm_id = '"+pmId+"'								                                        ");
        query.append("  AND  x.comp_no  = '"+compNo+"'								                                    ");
    
        MaPmMstrDetailDTO maPmMstrDetailDTO = 
        		(MaPmMstrDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaPmMstrDetailDTO()));
        
        return maPmMstrDetailDTO;
    }
    
    /**
     * detail insert
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrDetailDTO
     * @return
     */
    public int insertDetail(MaPmMstrDetailDTO maPmMstrDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("INSERT INTO TAPMLST                      ");
    	query.append("(                                        ");
    	query.append("    pm_id,           comp_no,            ");
    	query.append("    pm_no,           description,        ");
    	query.append("    dept_id,                             ");
    	query.append("    pm_type,         schedule_type,      ");
    	query.append("    cycle,           period_type,        ");
    	query.append("    USAGE,           wo_res_bef,         ");
    	query.append("    init_wrk_date,   					   ");
    	query.append("    wo_type,         pm_categ,           ");
    	query.append("    emp_id,          eqloc_id,           ");
    	query.append("    is_active,       remark,             ");
    	query.append("    wkctr_id,           wrkcallist_id,       ");
        query.append("    courselist_id,    work_number         ");
    	query.append(")VALUES                                  ");
    	query.append("(                                        ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,                                   ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               		               ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,                 ?,                  ");
        query.append("    ?,                ?                     ");
    	query.append(")                                        ");

    	
    	Object[] objects = new Object[] {
    	        maPmMstrDetailDTO.getPmId(),
    	        maPmMstrDetailDTO.getCompNo(),
    	        maPmMstrDetailDTO.getPmNo(),
    	        maPmMstrDetailDTO.getDescription(),
    	        maPmMstrDetailDTO.getDeptId(),
    	        maPmMstrDetailDTO.getPmType(),
    	        maPmMstrDetailDTO.getScheduleType(),
    	        maPmMstrDetailDTO.getCycle(),
    	        maPmMstrDetailDTO.getPeriodType(),
    	        maPmMstrDetailDTO.getUsage(),
    	        maPmMstrDetailDTO.getWoResBef(),
    	        maPmMstrDetailDTO.getInitWrkDate(),
    	        maPmMstrDetailDTO.getWoType(),
    	        maPmMstrDetailDTO.getPmCateg(),
    	        maPmMstrDetailDTO.getEmpId(),
    	        maPmMstrDetailDTO.getEqLocId(),
    	        maPmMstrDetailDTO.getIsActive(),
    	        maPmMstrDetailDTO.getRemark(),
    	        maPmMstrDetailDTO.getWkCtrId(),
    	        maPmMstrDetailDTO.getWrkcalListId(),
    	        maPmMstrDetailDTO.getCourseListId(),
    	        maPmMstrDetailDTO.getWorkNumber()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail update
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrDetailDTO
     * @return
     */
    public int updateDetail(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMLST SET               ");
    	query.append("       pm_no            = ?,     ");
    	query.append("       description      = ?,     ");
    	query.append("       dept_id          = ?,     ");
    	query.append("       pm_type          = ?,     ");
    	query.append("       schedule_type    = ?,     ");
    	query.append("       cycle            = ?,     ");
    	query.append("       period_type      = ?,     ");
    	query.append("       USAGE            = ?,     ");
    	query.append("       wo_res_bef       = ?,     ");
    	query.append("       init_wrk_date    = ?,     ");
    	query.append("       wo_type          = ?,     ");
    	query.append("       pm_categ         = ?,     ");
    	query.append("       emp_id           = ?,     ");
    	query.append("       is_active        = ?,     ");
    	query.append("       remark           = ?,     ");
    	query.append("       eqloc_id         = ?,     ");
    	query.append("       wkctr_id         = ?,     ");
    	query.append("       wrkcallist_id    = ?,      ");
    	query.append("       courselist_id    = ?,     ");
    	query.append("       work_number    = ?     ");
    	query.append("WHERE  pm_id            = ?      ");
    	query.append("  AND  comp_no          = ?      ");

        Object[] objects = new Object[] {
                maPmMstrDetailDTO.getPmNo(),
                maPmMstrDetailDTO.getDescription(),
                maPmMstrDetailDTO.getDeptId(),
                maPmMstrDetailDTO.getPmType(),
                maPmMstrDetailDTO.getScheduleType(),
                maPmMstrDetailDTO.getCycle(),
                maPmMstrDetailDTO.getPeriodType(),
                maPmMstrDetailDTO.getUsage(),
                maPmMstrDetailDTO.getWoResBef(),
                maPmMstrDetailDTO.getInitWrkDate(),
                maPmMstrDetailDTO.getWoType(),
                maPmMstrDetailDTO.getPmCateg(),
                maPmMstrDetailDTO.getEmpId(),
                maPmMstrDetailDTO.getIsActive(),
                maPmMstrDetailDTO.getRemark(),
                maPmMstrDetailDTO.getEqLocId(),
                maPmMstrDetailDTO.getWkCtrId(),
                maPmMstrDetailDTO.getWrkcalListId(),
                maPmMstrDetailDTO.getCourseListId(),
                maPmMstrDetailDTO.getWorkNumber(),
                maPmMstrDetailDTO.getPmId(),
                maPmMstrDetailDTO.getCompNo()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);

		query = new QuerySqlBuffer();
		
		query.append("UPDATE TAPMEQUIP SET 		");
		query.append("	init_wrk_date = ?,		");
		query.append("	last_sch_date = ?		");
		query.append("WHERE comp_no = ?			");
		query.append("  AND pm_id   = ?			");
		Object[] objects1 = new Object[] {
    	        maPmMstrDetailDTO.getInitWrkDate(),
    	        ((maPmMstrDetailDTO.getLastSchDate()).equals(maPmMstrDetailDTO.getInitWrkDate()))?maPmMstrDetailDTO.getLastSchDate():maPmMstrDetailDTO.getInitWrkDate(),
    	        maPmMstrDetailDTO.getCompNo(),
    	        maPmMstrDetailDTO.getPmId()
    	};
    	rtnValue = this.getJdbcTemplate().update(query.toString(), objects1);
    	
    	return rtnValue;
    }
    public int updateWorkOrder(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAWORKORDER SET          ");
    	query.append("       dept_id         = ?,     ");
    	query.append("       wkctr_id        = ?,     ");
    	query.append("       emp_id          = ?      ");
    	query.append("WHERE  pm_id           = ?      ");
    	query.append("  AND  comp_no         = ?      ");
    	query.append("  AND  wo_status       = ?      ");
    	
    	Object[] objects = new Object[] {
    			maPmMstrDetailDTO.getDeptId(),
    			maPmMstrDetailDTO.getWkCtrId(),
    			maPmMstrDetailDTO.getEmpId(),
    			maPmMstrDetailDTO.getPmId(),
    			maPmMstrDetailDTO.getCompNo(),
    			"P"
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), getObject(objects));
    	return rtnValue;
    }

    /**
     * 오늘날짜 이후 wo미발행 스케쥴 삭제
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrDetailDTO
     * @return
     */
    public int deletePmSched(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TAPMSCHED									");
    	query.append("WHERE  plan_date > CONVERT(VARCHAR, GETDATE(), 112)	");
    	query.append("  AND  pm_id 		= ?									");
    	query.append("  AND  comp_no	= ?									");
    	query.append("  AND  wkor_id	IS NULL								");
    	
    	Object[] objects = new Object[] {
    			maPmMstrDetailDTO.getPmId(),
    			maPmMstrDetailDTO.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    public int createPmSchedule(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DECLARE @plusdate VARCHAR 											");
        query.append("SET @plusdate = CONVERT(VARCHAR, dateadd(MONTH, +12, getdate()), 112)	");
        query.append("EXEC dbo.SP_PM_MAKE_SCHEDULE_BYONE                             		");
        query.append("                  '"+maPmMstrDetailDTO.getCompNo()+"'          		");
        query.append("                 ,'"+maPmMstrDetailDTO.getPmId()+"'            		");
        query.append("                 ,'"+maPmMstrDetailDTO.getEnterBy()+"'         		");
        query.append("                 ,@plusdate											");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    public int createWorkOrder(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("EXEC dbo.SP_PM_MAKE_TO_ONESCHED	                             ");
    	query.append("                  '"+maPmMstrDetailDTO.getCompNo()+"'          ");
    	query.append("                 ,'"+maPmMstrDetailDTO.getPmId()+"'	         ");
    	
    	this.getJdbcTemplate().execute(query.toString());
    	
    	return 0;
    }
    public String checkDetail(MaPmMstrDetailDTO maPmMstrDetailDTO, User user)
    {
        
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	String pmId = maPmMstrDetailDTO.getPmId();
        
        query.append("SELECT count(1) FROM TAPMEQUIP 			");
        query.append("WHERE comp_no = '"+user.getCompNo()+"'	");
        query.append("  AND pm_id = '"+pmId+"'					");
     
        return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    
    }

    public String[] findPmEquipIdList(String compNo, String oldPmId)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT pmequip_id FROM TAPMEQUIP 	");
        query.append(" WHERE comp_no 	= ?				");
        query.append("   AND pm_id 		= ?				");
     
        Object[] objects = new Object[] {
        		compNo
    			,oldPmId
    	};
        
        return QuerySqlBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString(), objects));
    
    }
    
    /**
     * 오늘날짜 이후 wo, 스케쥴 삭제
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrDetailDTO
     * @return
     */
    public int deletePmWo(String compNo, String oldPmId, String equipId) throws Exception
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("EXEC dbo.SP_PM_MAKE_SCHEDWO_DELETE                ");
        query.append("                  '"+compNo+"'         			");
        query.append("                 ,'"+oldPmId+"'            		");
        query.append("                 ,'"+equipId+"'         			");
        query.append("                 ,TO_CHAR(SYSDATE,'yyyymmdd')		");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    
    /**
     * 오늘날짜 이후 PMI, 스케쥴 삭제
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrDetailDTO
     * @return
     */
    public int deletePmIns(String compNo, String pmId, String id) throws Exception
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("EXEC dbo.SP_PM_MAKE_SCHEDPMI_DELETE           ");
        query.append("                  '"+compNo+"'          		");
        query.append("                 ,'"+pmId+"'            		");
        query.append("                 ,'"+id+"'         			");
        query.append("                 ,TO_CHAR(SYSDATE,'yyyymmdd')	");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }

	@Override
	public String checkEquip(MaPmMstrDetailDTO maPmMstrDetailDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Map> findPmList(String equipId, String pminslistId, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Map<String, String>> findPointRsltList(String pminslistId, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Map<String, String>> findPointList(String newPmId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updatePmMstrPointRefVal(String newPmId, String string, Map<String, String> rsltPoint) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Map<String, String>> findOldPointList(String pmId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String[] findEquipList(String pmId, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int createPminsSched(String pminsSchedId, User user) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String[] findPmIdArr(String equipId, String pmType, String workKind,
			User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int insertEventSched(String pmId, String pminsSchedId, String date, String compNo) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void updatePminslist(String pminsSchedId, String remark) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int insertPmSched(String pmSchedId, String pmId, String date,
			User user) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int createPmSched(String pmSchedId, User user) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void updatePmMstrPointBasisValBack(String newPmId, String string,
			Map<String, String> rsltPoint) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int insertPminsSched(String pminsSchedId, String pmId, String date,
			String flyInsType, User user) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updatePointWithEquip(String string, String string2, String equipId) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deletePmInsD(String compNo, String pmId, String pmEquipId)
			throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int updateLastSchedDate(String compNo, String pmId) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

    @Override
    public List<ListOrderedMap> findZworkNumList(String pmId, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

	@Override
	public int updateStEqPointRefVal(String newPmId, String pmPointNo, Map<String, String> rsltPoint, User user) {
		// TODO Auto-generated method stub
		return 0;
	}
}
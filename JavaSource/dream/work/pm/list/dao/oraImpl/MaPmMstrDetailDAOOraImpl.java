package dream.work.pm.list.dao.oraImpl;


import java.util.List;
import java.util.Map;

import common.util.CommonUtil;
import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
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
public class MaPmMstrDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPmMstrDetailDAO
{
    /**
     * detail find
     * @author jung7126
     * @version $Id: MaPmMstrDetailDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param user
     * @return
     */
    public MaPmMstrDetailDTO findDetail(String pmId, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                                ");
        query.append("        x.pm_no 										pmNo            ");
        query.append("        ,x.description                                                ");
        query.append("        ,x.dept_id 									deptId          ");
        query.append("        ,SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+compNo+"') deptDesc   ");
        query.append("        ,x.wkctr_id 									wkCtrId         ");
        query.append("		  ,(SELECT description											");
        query.append("		  	  FROM TAWKCTR												");
        query.append("		  	 WHERE comp_no = x.comp_no									");
        query.append("		  	   AND wkctr_id = x.wkctr_id) 				wkCtrDesc		");
        query.append("        ,x.pm_type 									pmType          ");
        query.append("        ,SFACODE_TO_DESC(x.pm_type, x.wo_type||'_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmTypeDesc             ");
        query.append("        ,x.schedule_type 								scheduleType    ");
        query.append("        ,SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') scheduleTypeDesc    ");
        query.append("        ,x.cycle                                                      ");
//        query.append("        ,SFACODE_TO_DESC(x.cycle, 'CYCLE_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') cycleDesc          ");
        query.append("        ,x.period_type 								periodType      ");
        query.append("        ,SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') periodTypeDesc          ");
        query.append("        ,x.USAGE                                                      ");
        query.append("        ,x.init_wrk_date 								initWrkDate     ");
        query.append("        ,x.is_active 									isActive        ");
        query.append("        ,x.wo_res_bef 								woResBef        ");
        query.append("        ,x.REMARK                                                     ");
        query.append("        ,x.pm_categ 									pmCateg         ");
        query.append("        ,SFACODE_TO_DESC(x.pm_categ, 'PM_CATEG', 'SYS', '"+compNo+"','"+user.getLangId()+"') pmCategDesc   	");
        query.append("        ,x.wo_type woType                                             ");
        query.append("        ,SFACODE_TO_DESC(x.wo_type, 'WO_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') woTypeDesc			");
        query.append("        ,x.emp_id empId                                               ");
        query.append("        ,(SELECT emp_name                                             ");
        query.append("         FROM   TAEMP a                                               ");
        query.append("         WHERE  a.emp_id = x.emp_id) empName                          ");
        query.append("        ,pm_id 										pmId           	");
        query.append("        ,eqloc_id 									eqLocId			");
        query.append("		  ,(SELECT full_desc											");
        query.append("		      FROM TAEQLOC												");
        query.append("		     WHERE comp_no = x.comp_no									");
        query.append("		       AND eqloc_id = x.eqloc_id)				eqLocDesc		");
        query.append("        ,wrkcallist_id 								wrkcalListId	");
        query.append("		  ,(SELECT description											");
        query.append("		      FROM TAWRKCALLIST											");
        query.append("		     WHERE comp_no = x.comp_no									");
        query.append("		       AND wrkcallist_id = x.wrkcallist_id)		wrkcalListDesc	");
        query.append("		  ,(SELECT max(last_sch_date)									");
        query.append("		      FROM TAPMEQUIP											");
        query.append("		     WHERE comp_no = x.comp_no									");
        query.append("		       AND pm_id = x.pm_id)						lastSchDate		");
        query.append("        ,x.courselist_id                                      courselistId     ");
        query.append("        ,(SELECT description FROM TACOURSELIST WHERE courselist_id=x.courselist_id)     trainDesc        ");
        query.append("        ,x.revisionhist_id 							revisionhistId	");
        query.append("        ,x.revision_status 							revisionStatusId");
        query.append("        ,SFACODE_TO_DESC(x.revision_status, 'REVISION_STATUS', 'SYS', '"+compNo+"','"+user.getLangId()+"') revisionStatusDesc			");
        query.append("        ,x.is_last_version 							isLastVersion	");
        query.append("        ,x.work_P_kind 							workPKind				");
        query.append("        ,SFACODE_TO_DESC(x.work_P_kind, 'WORK_P_KIND', 'SYS', '"+compNo+"','"+user.getLangId()+"') workPKindDesc			");
        query.append("        ,x.work_kind 							workKind				");
        query.append("        ,SFACODE_TO_DESC(x.work_kind, 'WORK_KIND', 'SYS', '"+compNo+"','"+user.getLangId()+"') workKindDesc			");
        query.append("        ,x.period_date                              periodDate     	");
        query.append("        ,x.is_stopeq                                isStopEq     		");
        query.append("        ,x.ordinary_insp                            ordinaryInsp 		");
        query.append("        ,x.work_number                              workNumber   		");
        query.append("        ,x.dow                              						  	");
        query.append("        ,x.start_time startTime                              		 	");
        query.append("        ,x.end_time endTime                              			 	");
        query.append("        ,x.week_nd 									weekNd 		 	");
        query.append("        ,x.step_num									stepNum		 	");
        query.append("        ,SFACODE_TO_DESC(x.dow, 'DOW', 'SYS', '"+compNo+"','"+user.getLangId()+"') dowDesc	");
        query.append("FROM    TAPMLST x                                                     ");
        query.append("WHERE  x.pm_id = ?								                    ");
        query.append("  AND  x.comp_no  = ?							                        ");
        
        Object[] objects = new Object[] {
        		pmId
        		,compNo
        };
    
        MaPmMstrDetailDTO maPmMstrDetailDTO = 
        		(MaPmMstrDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MaPmMstrDetailDTO()));
        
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
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAPMLST                      ");
    	query.append("(                                        ");
    	query.append("    pm_id,           comp_no,            ");
    	query.append("    pm_no,           description,        ");
    	query.append("    dept_id,         ordinary_insp,      ");
    	query.append("    pm_type,         schedule_type,      ");
    	query.append("    cycle,           period_type,        ");
    	query.append("    USAGE,           wo_res_bef,         ");
    	query.append("    init_wrk_date,   period_date,    	   ");
    	query.append("    wo_type,         pm_categ,           ");
    	query.append("    emp_id,          eqloc_id,           ");
    	query.append("    is_active,       remark,             ");
    	query.append("    wkctr_id,		   wrkcallist_id,      ");
    	query.append("    work_number,     work_kind,          ");
    	query.append("    start_time,      end_time,           ");
    	query.append("    is_stopeq,       dow,         	   ");
    	query.append("    week_nd,		   step_num			   ");
    	query.append(")VALUES                                  ");
    	query.append("(                                        ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,			   ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,			   ?                   ");
    	query.append(")                                        ");

    	
    	Object[] objects = new Object[] {
    	        maPmMstrDetailDTO.getPmId(),
    	        maPmMstrDetailDTO.getCompNo(),
    	        maPmMstrDetailDTO.getPmNo(),
    	        maPmMstrDetailDTO.getDescription(),
    	        maPmMstrDetailDTO.getDeptId(),
    	        maPmMstrDetailDTO.getOrdinaryInsp(),
    	        maPmMstrDetailDTO.getPmType(),
    	        maPmMstrDetailDTO.getScheduleType(),
    	        maPmMstrDetailDTO.getCycle(),
    	        maPmMstrDetailDTO.getPeriodType(),
    	        maPmMstrDetailDTO.getUsage(),
    	        maPmMstrDetailDTO.getWoResBef(),
    	        maPmMstrDetailDTO.getInitWrkDate(),
    	        maPmMstrDetailDTO.getPeriodDate(),
    	        maPmMstrDetailDTO.getWoType(),
    	        maPmMstrDetailDTO.getPmCateg(),
    	        maPmMstrDetailDTO.getEmpId(),
    	        maPmMstrDetailDTO.getEqLocId(),
    	        maPmMstrDetailDTO.getIsActive(),
    	        maPmMstrDetailDTO.getRemark(),
    	        maPmMstrDetailDTO.getWkCtrId(),
    	        maPmMstrDetailDTO.getWrkcalListId(),
    	        maPmMstrDetailDTO.getWorkNumber(),
    	        maPmMstrDetailDTO.getWorkKind(),
    	        maPmMstrDetailDTO.getStartTime(),
    	        maPmMstrDetailDTO.getEndTime(),
    	        maPmMstrDetailDTO.getIsStopEq(),
    	        maPmMstrDetailDTO.getDow(),
    	        maPmMstrDetailDTO.getWeekNd(),
				CommonUtil.getRowMoneyToNum(maPmMstrDetailDTO.getStepNum())
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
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
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMLST SET               ");
    	query.append("       pm_no             = ?     ");
    	query.append("       ,description      = ?     ");
    	query.append("       ,dept_id          = ?     ");
    	query.append("       ,pm_type          = ?     ");
    	query.append("       ,schedule_type    = ?     ");
    	query.append("       ,cycle            = ?     ");
    	query.append("       ,period_type      = ?     ");
    	query.append("       ,USAGE            = ?     ");
    	query.append("       ,wo_res_bef       = ?     ");
    	query.append("       ,init_wrk_date    = ?     ");
    	query.append("       ,wo_type          = ?     ");
    	query.append("       ,pm_categ         = ?     ");
    	query.append("       ,emp_id           = ?     ");
    	query.append("       ,is_active        = ?     ");
    	query.append("       ,remark           = ?     ");
    	query.append("       ,eqloc_id         = ?     ");
    	query.append("       ,wkctr_id         = ?     ");
    	query.append("       ,wrkcallist_id    = ?     ");
    	query.append("       ,work_number      = ?     ");
    	query.append("       ,work_kind        = ?     ");
    	query.append("       ,period_date      = ?     ");
    	query.append("       ,is_stopeq        = ?     ");
    	query.append("       ,dow		       = ?     ");
    	query.append("       ,start_time       = ?     ");
    	query.append("       ,end_time         = ?     ");
    	query.append("       ,week_nd          = ?     ");
    	query.append("       ,ordinary_insp    = ?     ");
    	query.append("       ,step_num		   = ?     ");
    	query.append("WHERE  pm_id             = ?     ");
    	query.append("  AND  comp_no           = ?     ");

        Object[] objects = new Object[] {
                maPmMstrDetailDTO.getPmNo()
                ,maPmMstrDetailDTO.getDescription()
                ,maPmMstrDetailDTO.getDeptId()
                ,maPmMstrDetailDTO.getPmType()
                ,maPmMstrDetailDTO.getScheduleType()
                ,maPmMstrDetailDTO.getCycle()
                ,maPmMstrDetailDTO.getPeriodType()
                ,maPmMstrDetailDTO.getUsage()
                ,maPmMstrDetailDTO.getWoResBef()
                ,maPmMstrDetailDTO.getInitWrkDate()
                ,maPmMstrDetailDTO.getWoType()
                ,maPmMstrDetailDTO.getPmCateg()
                ,maPmMstrDetailDTO.getEmpId()
                ,maPmMstrDetailDTO.getIsActive()
                ,maPmMstrDetailDTO.getRemark()
                ,maPmMstrDetailDTO.getEqLocId()
                ,maPmMstrDetailDTO.getWkCtrId()
                ,maPmMstrDetailDTO.getWrkcalListId()
                ,maPmMstrDetailDTO.getWorkNumber()
                ,maPmMstrDetailDTO.getWorkKind()
                ,maPmMstrDetailDTO.getPeriodDate()
                ,maPmMstrDetailDTO.getIsStopEq()
                ,maPmMstrDetailDTO.getDow()
                ,maPmMstrDetailDTO.getStartTime()
                ,maPmMstrDetailDTO.getEndTime()
                ,maPmMstrDetailDTO.getWeekNd()
                ,maPmMstrDetailDTO.getOrdinaryInsp()
				,CommonUtil.getRowMoneyToNum(maPmMstrDetailDTO.getStepNum())
                ,maPmMstrDetailDTO.getPmId()
                ,maPmMstrDetailDTO.getCompNo()
        };
        
        rtnValue += getJdbcTemplate().update(query.toString(), objects);
        
//        QueryBuffer query1 = new QueryBuffer();
//        query1.append("UPDATE TAPMLST SET               ");
//        query1.append("       is_active         = ?     ");
//        query1.append("WHERE  pm_no             = ?     ");
//        query1.append("  AND  comp_no           = ?     ");
//
//        Object[] objects1 = new Object[] {
//                maPmMstrDetailDTO.getIsActive()
//                ,maPmMstrDetailDTO.getPmNo()
//                ,maPmMstrDetailDTO.getCompNo()
//        };
//
//        rtnValue += getJdbcTemplate().update(query1.toString(), objects1);
        
        QueryBuffer childQuery = new QueryBuffer();
        childQuery.append("UPDATE TAPMPOINT ");
        childQuery.append("SET ZWORK_NUMBER = ? ");
        childQuery.append("WHERE comp_no = ?");
        childQuery.append("AND PM_ID = ?");
        childQuery.append("AND ZWORK_NUMBER > ?");

        Object[] childObjects = new Object[] {
                maPmMstrDetailDTO.getWorkNumber(),
                maPmMstrDetailDTO.getCompNo(),
                maPmMstrDetailDTO.getPmId(),
                maPmMstrDetailDTO.getWorkNumber()
        };

        rtnValue += getJdbcTemplate().update(childQuery.toString(), childObjects);
        
    	return rtnValue;
    }
    
    public int updateWorkOrder(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAWORKORDER SET         ");
    	query.append("       dept_id         = ?     ");
    	query.append("       ,wkctr_id       = ?     ");
    	query.append("       ,emp_id         = ?     ");
    	query.append("WHERE  pm_id           = ?     ");
    	query.append("  AND  comp_no         = ?     ");
    	query.append("  AND  wo_status       = ?     ");
    	
    	Object[] objects = new Object[] {
    			maPmMstrDetailDTO.getDeptId(),
    			maPmMstrDetailDTO.getWkCtrId(),
    			maPmMstrDetailDTO.getEmpId(),
    			maPmMstrDetailDTO.getPmId(),
    			maPmMstrDetailDTO.getCompNo(),
    			"P"
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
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
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAPMSCHED x								");
    	query.append("WHERE  x.plan_date > TO_CHAR(SYSDATE,'yyyymmdd')		");
    	query.append("  AND  x.pm_id = ?									");
    	query.append("  AND  x.comp_no	= ?									");
    	query.append("  AND  x.wkor_id	IS NULL								");
    	
    	Object[] objects = new Object[] {
    			maPmMstrDetailDTO.getPmId(),
    			maPmMstrDetailDTO.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int createPmSchedule(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("begin                                                          ");
        query.append("SP_PM_MAKE_SCHEDULE_BYONE(                                     ");
        query.append("                  '"+maPmMstrDetailDTO.getCompNo()+"'          ");
        query.append("                 ,'"+maPmMstrDetailDTO.getPmId()+"'            ");
        query.append("                 ,'"+maPmMstrDetailDTO.getEnterBy()+"'         ");
        query.append("                 ,TO_CHAR(ADD_MONTHS(SYSDATE,12),'YYYY')||'1231'	");
//        query.append("                 ,TO_CHAR(ADD_MONTHS(SYSDATE,12),'YYYYMMDD')	");
        query.append("                 );                                            ");
        query.append("end;                                                           ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    public int createWorkOrder(MaPmMstrDetailDTO maPmMstrDetailDTO) throws Exception
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                                          ");
    	query.append("SP_PM_MAKE_TO_ONESCHED(                                        ");
    	query.append("                  '"+maPmMstrDetailDTO.getCompNo()+"'          ");
    	query.append("                 ,'"+maPmMstrDetailDTO.getPmId()+"'	         ");
    	query.append("                 );                                            ");
    	query.append("end;                                                           ");
    	
    	this.getJdbcTemplate().execute(query.toString());
    	
    	return 0;
    }
    public String checkDetail(MaPmMstrDetailDTO maPmMstrDetailDTO, User user)
    {
        
    	QueryBuffer query = new QueryBuffer();
    	String pmId = maPmMstrDetailDTO.getPmId();
        
        query.append("SELECT count(1) FROM TAPMEQUIP 			");
        query.append("WHERE comp_no = '"+user.getCompNo()+"'	");
        query.append("  AND pm_id = '"+pmId+"'					");
     
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    public String checkEquip(MaPmMstrDetailDTO maPmMstrDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        
    	query.append("SELECT NVL(SUM(COUNT(1)),0)					");
    	query.append("	FROM TAPMLST x INNER JOIN TAPMEQUIP y      	");
    	query.append("    ON x.comp_no = y.comp_no                  ");
    	query.append("   AND x.pm_id = y.pm_id 						");
    	query.append(" WHERE 1=1 									");
    	query.append("	 AND x.is_last_version = 'Y' 				");
    	query.append("	 AND x.comp_no 	= ? 						");
    	query.append("	 AND x.work_kind = ? 						");
    	query.append("	 AND x.pm_no <> ? 							");
    	query.append("	 AND y.equip_id = (SELECT max(equip_id)		");
    	query.append("	 					 FROM TAPMEQUIP 		");
    	query.append("	 					WHERE pm_id = ?) 		");
    	query.append("GROUP BY x.pm_no, x.work_kind, y.equip_id 	");
    	
//    	query.append("SELECT count(1)  																");
//    	query.append("	FROM TAPMLST x INNER JOIN TAPMEQUIP y 										");
//    	query.append("    ON x.comp_no = y.comp_no 													");
//    	query.append("   AND x.pm_id = y.pm_id 														");
//    	query.append(" WHERE 1=1 																	");
//    	query.append("	 AND x.is_active = 'Y' 														");
//    	query.append("	 AND x.is_last_version = 'Y' 												");
//    	query.append("	 AND x.pm_id <> ? 															");
//    	query.append("	 AND (x.work_kind,y.equip_id) = ( 											");
//    	query.append("									 SELECT  									");
//    	query.append("    										x.work_kind 						");
//    	query.append("    										,y.equip_id 						");
//    	query.append("									   FROM TAPMLST x INNER JOIN TAPMEQUIP y 	");
//    	query.append("        								 ON x.comp_no = y.comp_no 				");
//    	query.append("        								AND x.pm_id = y.pm_id 					");
//    	query.append("									  WHERE 1=1 								");
//    	query.append("										AND x.comp_no = ?	 					");
//    	query.append("										AND x.pm_id = ?	 						");
//    	query.append("									) 											");

    	Object[] objects = new Object[] {
    			user.getCompNo()
    			,maPmMstrDetailDTO.getWorkKind()
    			,maPmMstrDetailDTO.getPmNo()
    			,maPmMstrDetailDTO.getPmId()
    	};
     
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(), objects));
    }
    
    public String[] findPmEquipIdList(String compNo, String oldPmId)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT  					");
        query.append("		  pmequip_id 		");
        query.append("FROM 	 TAPMEQUIP 			");
        query.append("WHERE  comp_no 	= ?		");
        query.append("AND 	 pm_id 		= ?		");
     
        Object[] objects = new Object[] {
        		compNo
    			,oldPmId
    	};
        
        return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString(), objects));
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
    public int deletePmWo(String compNo, String pmId, String pmEquipId) throws Exception
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                             ");
        query.append("SP_PM_MAKE_SCHEDWO_DELETE(                        ");
        query.append("                  '"+compNo+"'         			");
        query.append("                 ,'"+pmId+"'            			");
        query.append("                 ,'"+pmEquipId+"'         		");
        query.append("                 ,TO_CHAR(SYSDATE,'yyyymmdd')		");
        query.append("                 );                               ");
        query.append("end;                                              ");
        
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
    public int deletePmIns(String compNo, String pmId, String pmEquipId) throws Exception
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                             ");
        query.append("SP_PM_MAKE_SCHEDPMI_DELETE(                       ");
        query.append("                  '"+compNo+"'          			");
        query.append("                 ,'"+pmId+"'            			");
        query.append("                 ,'"+pmEquipId+"'         		");
        query.append("                 ,TO_CHAR(SYSDATE,'yyyymmdd')  	");
        query.append("                 );                               ");
        query.append("end;                                              ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    
    public int deletePmInsD(String compNo, String pmId, String pmEquipId) throws Exception
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                             ");
        query.append("SP_PM_MAKE_SCHEDDAY_DELETE(                       ");
        query.append("                  '"+compNo+"'          			");
        query.append("                 ,'"+pmId+"'            			");
        query.append("                 ,'"+pmEquipId+"'         		");
        query.append("                 ,TO_CHAR(SYSDATE,'yyyymmdd')  	");
        query.append("                 );                               ");
        query.append("end;                                              ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    
	@Override
	public List<Map> findPmList(String equipId, String pminslistId, User user) {
		
		QueryBuffer query = new QueryBuffer();

		query.append(" SELECT 									 ");
		query.append("        x.pm_id	as pmId					 ");
		query.append("        ,x.pm_no	as pmNo					 ");
		query.append("        ,x.work_kind	as workKind			 ");
		query.append("        ,x.is_active	as isActive			 ");
		query.append(" FROM TAPMLST x INNER JOIN TAPMEQUIP y ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id	");
		query.append(" WHERE 1=1								 ");
		query.getAndQuery("x.comp_no", user.getCompNo());
		query.append(" AND x.is_last_version = 'Y'				 ");
		query.append(" AND x.revision_status = 'C'				 ");
		query.getAndNumKeyQuery("y.equip_id", equipId );
		if(!CommonUtil.isNullCheck(pminslistId)) { // 비행검사 사후점검
			query.append(" AND EXISTS (SELECT 1						  ");
			query.append("               FROM   TAPMINSPOINT a INNER JOIN TAPMPOINT b ON a.comp_no = b.comp_no AND a.pm_point_no = b.pm_point_no	");
			query.append("               WHERE  1=1 				  ");
			query.append("                 AND  a.comp_no = x.comp_no ");
			query.append("                 AND  b.pm_id = x.pm_id	  ");
			query.getAndNumKeyQuery("a.pminslist_id", pminslistId);
			query.append("              )								");
		}

        return getJdbcTemplate().queryForList(query.toString());
	}

	@Override
	public List<Map<String, String>> findPointRsltList(String pminslistId, User user) {

		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                                                            ");
		query.append("        x.pminspoint_id                     	pmInsPointId        ");
		query.append("        ,x.result_value                     	resultValue         ");
		query.append("        ,y.uom                              	uom                	");
		query.append("        ,y.is_active                        	isActive            ");
		query.append("        ,y.pm_point_id                      	pmPointId          	");
		query.append("        ,x.equip_id                         	equipId          	");
		query.append("        ,x.pm_id                            	pmId                ");
		query.append("        ,x.pm_point_no                      	pmPointNo      		");
		query.append("        ,z.min_arith_type 					minArithType    	");
		query.append("        ,z.max_arith_type 					maxArithType        ");
		query.append("        ,z.min_arith 							minArith    		");
		query.append("        ,z.max_arith 							maxArith    		");
		query.append("        ,NVL(NVL2(x.result_value,CASE z.min_arith_type     		");
		query.append("        WHEN 'T' THEN x.result_value * min_arith    				");
		query.append("        WHEN 'P' THEN x.result_value + min_arith    				");
		query.append("        WHEN 'M' THEN x.result_value - min_arith					");
		query.append("        WHEN 'D' THEN x.result_value / min_arith					");
		query.append("        ELSE y.check_min        									");
		query.append("        END, x.result_value), y.check_min)  	 checkMin			");
		query.append("        ,NVL(NVL2(x.result_value, CASE z.max_arith_type     		");
		query.append("        WHEN 'T' THEN x.result_value * max_arith    				");
		query.append("        WHEN 'P' THEN x.result_value + max_arith    				");
		query.append("        WHEN 'M' THEN x.result_value - max_arith					");
		query.append("        WHEN 'D' THEN x.result_value / max_arith					");
		query.append("        ELSE y.check_max        									");
		query.append("        END, x.result_value), y.check_max)     checkMax  			");
		query.append("        ,NVL(x.result_value,y.check_basis_val) checkBasisVal		");
		query.append("FROM TAPMINSPOINT x                   							");
		query.append("	RIGHT OUTER JOIN TAPMPOINT y ON x.comp_no = y.comp_no AND x.pm_point_id = y.pm_point_id		");
		query.append("  INNER JOIN TASTEQPOINT z ON y.comp_no = z.comp_no AND y.pm_point_no = z.pm_point_no 		");
		query.append("  INNER JOIN TAPMLST aa ON aa.comp_no = z.comp_no AND aa.pm_id = z.pm_id AND aa.is_last_version = 'Y'	");
		query.append("WHERE 1=1      													");
		query.getAndQuery("x.comp_no", user.getCompNo());
		query.getAndNumKeyQuery("x.pminslist_id", pminslistId);
		query.append("AND 	NVL(z.fins_type,'N') IN ('FR')      						");

        return getJdbcTemplate().queryForList(query.toString());
	}

	@Override
	public List<Map<String, String>> findPointList(String newPmId) {
		
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                                        ");
		query.append("       x.pm_point_id      pmPointId           ");
		query.append("       ,x.pm_id           pmId               	");
		query.append("       ,x.pm_point_no		pmPointNo      		");
		query.append("FROM   TAPMPOINT x       						");
		query.append("WHERE  1=1      								");
		query.getAndNumKeyQuery("x.pm_id", newPmId);
        
        return getJdbcTemplate().queryForList(query.toString());
	}

	@Override
	public void updatePmMstrPointRefVal(String newPmId, String pmPointNo, Map<String, String> rsltPoint) {
		
		QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMPOINT SET               	");
    	query.append("       check_min          = ?     	");
    	query.append("       ,check_max      	= ?     	");
    	query.append("       ,check_basis_val   = ?     	");
    	query.append("WHERE  pm_id             	= ?    		");
    	query.append("  AND  pm_point_no 		= ?			");


        Object[] objects = new Object[] {
        		rsltPoint.get("checkMin"),
        		rsltPoint.get("checkMax"),
        		rsltPoint.get("checkBasisVal"),
        		newPmId,
        		pmPointNo
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}
	
	public void updatePmMstrPointBasisValBack(String newPmId, String pmPointNo, Map<String, String> rsltPoint) {
		
		QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMPOINT SET               	");
    	query.append("       mod_val          	= check_basis_val     	");
    	query.append("       ,mod_reason      	= ?     	");
    	query.append("       ,mod_date   		= TO_CHAR(SYSDATE, 'YYYYMMDD')	");
    	query.append("       ,check_basis_val   = ?     	");
    	query.append("WHERE  pm_id             	= ?    		");
    	query.append("  AND  pm_point_no 		= ?			");


        Object[] objects = new Object[] {
        		"FLYINS"
				,rsltPoint.get("checkBasisVal")
        		,newPmId
        		,pmPointNo
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public List<Map<String, String>> findOldPointList(String pmId) {
		
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                                                            ");
		query.append("        y.check_min                         checkMin             ");
		query.append("        ,y.check_basis_val                     checkBasisVal      ");
		query.append("        ,y.check_max                         checkMax             ");
		query.append("        ,y.uom                                 uom                ");
		query.append("        ,y.is_active                         isActive             ");
		query.append("        ,y.pm_point_id                         pmPointId          ");
		query.append("        ,y.pm_id                             pmId                 ");
		query.append("        ,y.pm_point_no                         pmPointNo      	");
		query.append("FROM    TAPMPOINT y                  								");
		query.append("WHERE 1=1      													");
		query.getAndNumKeyQuery("x.pm_id", pmId);
        
        return getJdbcTemplate().queryForList(query.toString());
	}

	@Override
	public String[] findEquipList(String pmId, User user) {
		
		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT equip_id FROM TAPMEQUIP 	");
        query.append(" WHERE 1 = 1						");
		query.getAndQuery("COMP_NO", user.getCompNo());
		query.getAndKeyQuery("pm_id", pmId);
        
        return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString()));
	}
	
	public int insertPminsSched(String pminsSchedId, String pmId, String date, String flyInsType, User user) 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("INSERT INTO TAPMINSSCHED (                                       		");
		query.append("	 comp_no,		pminssched_id,		pm_id,		pmequip_id,         ");
		query.append("   equip_id,		plan_init_date, 	plan_date,	pmsched_status,		");
		query.append("   is_approved,	is_deleted,         sched_date, is_eins,            ");
		query.append("   flyins_type            											");
		query.append(")                                                             		");
		query.append("SELECT                                                            	");
		query.append("       x.comp_no            											");
		query.append("       ,?              												");
		query.append("       ,x.pm_id                               						");
		query.append("       ,y.pmequip_id                               					");
		query.append("       ,y.equip_id                               						");
		query.append("       ,?                               								");
		query.append("       ,?                               								");
		query.append("       ,'P'                               							");
		query.append("       ,'N'                               							");
		query.append("       ,'N'                               							");
		query.append("       ,?                                  							");
		query.append("       ,'Y'                                  							");
		query.append("       ,?                                  							");
		query.append("	FROM TAPMLST x INNER JOIN TAPMEQUIP y								");
		query.append("	  ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id					");
		query.append(" WHERE 1=1       														");
		query.append("	 AND x.comp_no = ?													");
		query.append("   AND x.pm_id   = ?													");
		query.append("   AND rownum   = 1													");

        
		Object[] objects = new Object[] {
				pminsSchedId
        		,date
        		,date
        		,date
        		,flyInsType
        		,user.getCompNo()
        		,pmId
    	};
		
        return getJdbcTemplate().update(query.toString(), objects);
	}
	
	public int createPminsSched(String pminsSchedId, User user)
	{
		QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                             ");
        query.append("SP_PM_MAKE_TO_PMI(                       			");
        query.append("                  '"+user.getCompNo()+"'          ");
        query.append("                 ,'"+pminsSchedId+"'            	");
        query.append("                 );                               ");
        query.append("end;                                              ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
	}
	
	public int insertPmSched(String pmSchedId, String pmId, String date, User user) 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("INSERT INTO TAPMSCHED (                                       		");
		query.append("	 comp_no,		pmsched_id,			pm_id,		pmequip_id,         ");
		query.append("   equip_id,		plan_init_date, 	plan_date,	pmsched_status,		");
		query.append("   is_approved,	is_deleted,         sched_date             			");
		query.append(")                                                             		");
		query.append("SELECT                                                            	");
		query.append("       x.comp_no            											");
		query.append("       ,?              												");
		query.append("       ,x.pm_id                               						");
		query.append("       ,y.pmequip_id                               					");
		query.append("       ,y.equip_id                               						");
		query.append("       ,?                               								");
		query.append("       ,?                               								");
		query.append("       ,'P'                               							");
		query.append("       ,'N'                               							");
		query.append("       ,'N'                               							");
		query.append("       ,?                                  							");
		query.append("       ,'Y'                                  							");
		query.append("	FROM TAPMLST x INNER JOIN TAPMEQUIP y								");
		query.append("	  ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id					");
		query.append(" WHERE 1=1       														");
		query.append("	 AND x.comp_no = ?													");
		query.append("   AND x.pm_id   = ?													");
        
		Object[] objects = new Object[] {
				pmSchedId
        		,date
        		,date
        		,date
        		,user.getCompNo()
        		,pmId
    	};
		
        return getJdbcTemplate().update(query.toString(), objects);
	}
	
	public int createPmSched(String pmSchedId, User user)
	{
		QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                             ");
        query.append("SP_PM_MAKE_TO_WO(                       			");
        query.append("                  '"+user.getCompNo()+"'          ");
        query.append("                 ,'"+pmSchedId+"'            		");
        query.append("                 );                               ");
        query.append("end;                                              ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
	}
	
	public String[] findPmIdArr(String equipId, String pmType, String workKind, User user) {
		
		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT x.pm_id  										");
        query.append("	FROM TAPMEQUIP x INNER JOIN TAPMLST y 				");
        query.append(" 	  ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id	");
        query.append(" WHERE 1 = 1											");
        query.append("   AND y.is_active 		= 'Y'						");
        query.append("   AND y.is_last_version 	= 'Y'						");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndNumKeyQuery("x.equip_id", equipId);
        query.getAndQuery("y.pm_type", pmType);
        query.getAndQuery("y.work_kind", workKind);
     
        return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString()));
	}
	
	public int insertEventSched(String pmId, String pminsSchedId, String date, String compNo)
    {
    	
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAPMEVENTSCHED 		");
    	query.append("	(comp_no, 	pmeventsched_id, 	");
    	query.append("	 pm_id, 	plan_date,		 	");
    	query.append("	 pminssched_id		 			");
    	query.append(") VALUES (  						");
    	query.append("   ?,			SQAPMEVENTSCHED_ID.NEXTVAL,	");
    	query.append("   ?, 		?,					");
    	query.append("   ?								");
    	query.append(")									");

        Object[] objects = new Object[]{
        		compNo
        		,pmId
        		,date
        		,pminsSchedId
        };
        
        return  this.getJdbcTemplate().update(query.toString(),objects);
    }

	@Override
	public void updatePminslist(String pminsSchedId, String remark) 
	{
		QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMINSLIST SET           ");
    	query.append("       remark            = ?     ");
    	query.append("WHERE  pminssched_id     = ?     ");

        Object[] objects = new Object[] {
        		remark
                ,pminsSchedId
        };
        
        getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public int updatePointWithEquip(String pmPointId, String pmPointNo, String equipId) 
	{
		QueryBuffer query = new QueryBuffer();
    	Object[] objects;
    	
    	query.append("UPDATE TAPMPOINT x 								"); // 마스터
    	query.append("      SET (x.check_point, x.check_type,           ");
    	query.append("           x.fit_basis,  							");
    	query.append("           x.check_min, x.check_basis_val, 		");
    	query.append("           x.check_max, x.uom,					");
    	query.append("           x.is_active, x.eqasmb_desc				");
    	query.append("          )										");
    	query.append("      = (SELECT 									");
    	query.append("                y.check_point, y.check_type,      ");
										// 최종값 없으면 최초값 세팅
    	query.append("                NVL(y.fit_basis, y.FIRST_FIT_BASIS), 			");
    	query.append("                NVL((SELECT yy.MIN_ARITH_VAL FROM TASTEQPOINT yy WHERE YY.COMP_NO = Y.COMP_NO AND YY.PM_POINT_ID = Y.PM_POINT_ID), y.check_min), ");
    	query.append("                NVL(y.check_basis_val, y.FIRST_STD_VALUE), 	");
    	query.append("                NVL((SELECT yy.MAX_ARITH_VAL FROM TASTEQPOINT yy WHERE YY.COMP_NO = Y.COMP_NO AND YY.PM_POINT_ID = Y.PM_POINT_ID), y.check_max), ");
    	query.append("                y.uom,				");
    	query.append("                y.is_active, y.eqasmb_desc		");
    	query.append("         FROM   TAPMPOINT y						"); // 기술성능기록부
    	query.append("         WHERE  y.comp_no = x.comp_no				");
    	query.append("           AND  y.pm_point_id = ?					");
    	query.append("         )										");
    	query.append("WHERE EXISTS  									");
    	query.append("            (										");
    	query.append("				SELECT 1							"); // 마스터
    	query.append("              FROM   TAPMPOINT a                  ");
    	query.append("              			INNER JOIN TAPMEQUIP b ON a.comp_no = b.comp_no AND a.PM_ID = b.PM_ID ");
    	query.append("              			INNER JOIN TAPMLST c ON a.comp_no = c.comp_no AND a.PM_ID = c.PM_ID   ");
    	query.append("              								AND c.IS_LAST_VERSION = 'Y' "); // 최신버전만 반영
		query.append("              								AND (c.WORK_KIND IS NULL OR c.WORK_KIND != 'FUNCINFO') ");
    	query.append("              WHERE  a.comp_no = x.comp_no		");
    	query.append("                AND  a.pm_point_no = ?			");
    	query.append("                AND  b.equip_id = ?				");
    	query.append("                AND  a.pm_point_id = x.pm_point_id");
    	query.append("            )										");

    	
        	objects = new Object[] {
        			pmPointId,
        			pmPointNo,
        			equipId
        	};

    	
    	return getJdbcTemplate().update(query.toString(), objects);
	}
	
	public int updateLastSchedDate(String compNo, String pmId)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAPMEQUIP SET				            ");
    	query.append("	   last_sch_date		= init_wrk_date	    ");
    	query.append("    ,next_sch_date        = init_wrk_date     ");
    	query.append("WHERE comp_no		        = ?	                ");
    	query.append("  AND pm_id			    = ?		            ");
    	
    	Object[] objects = new Object[] {
    			compNo
    			,pmId
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }

    public List<ListOrderedMap> findZworkNumList(String pmId,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT x.ZWORK_NUMBER                 ");
        query.append("FROM TAPMPOINT x                      ");
        query.append(" WHERE 1 = 1                          ");
        query.getAndQuery("x.comp_no", user.getCompNo()      );
        query.getAndNumKeyQuery("x.pm_id", pmId);
        
        return getJdbcTemplate().queryForList(query.toString());
    }

	@Override
	public int updateStEqPointRefVal(String newPmId, String pmPointNo, Map<String, String> rsltPoint, User user) {

		QueryBuffer query = new QueryBuffer();

		query.append("UPDATE TASTEQPOINT SET               	");
		query.append("       MIN_ARITH_VAL      = ?     	");
		query.append("       ,MAX_ARITH_VAL     = ?     	");
		query.append("WHERE  1=1				    		");
		query.append("  AND  comp_no          	= ?    		");
		query.append("  AND  PM_ID 				= ?			");
		query.append("  AND  pm_point_no 		= ?			");

		Object[] objects = new Object[] {
				rsltPoint.get("checkMin")
				,rsltPoint.get("checkMax")
				,user.getCompNo()
				,newPmId
				,pmPointNo
		};
		return getJdbcTemplate().update(query.toString(), objects);
	}

}
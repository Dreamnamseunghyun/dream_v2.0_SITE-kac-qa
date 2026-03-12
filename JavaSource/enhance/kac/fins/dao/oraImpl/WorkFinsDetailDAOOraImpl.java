package enhance.kac.fins.dao.oraImpl;

import java.util.List;

import com.fins.org.json.JSONObject;

import common.bean.MwareConfig;
import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.part.rec.dto.MaPtRecDetailDTO;
import enhance.kac.fins.dao.WorkFinsDetailDAO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsDetailDTO;

/**
 * 비행검사 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="workFinsDetailDAOTarget"
 * @spring.txbn id="workFinsDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkFinsDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkFinsDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsCommonDTO
     * @return
     */
    public WorkFinsDetailDTO findDetail(WorkFinsCommonDTO workFinsCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 		");
        query.append("       x.finslst_id finslstId		");
        query.append("       ,description finsDesc		");
        query.append("		 ,SFACODE_TO_DESC(x.finslst_status,'FINSLST_STATUS','SYS','','"+user.getLang()+"')				finsStatusDesc	");
        query.append("       ,finslst_status finsStatus		");
        query.append("       ,(SELECT y.description FROM TAEQUIPMENT y WHERE x.comp_no=y.comp_no AND x.equip_id=y.equip_id)equipDesc		");
        query.append("       ,equip_id equipId		");
        query.append("       ,(SELECT y.full_desc FROM TAEQLOC y WHERE x.comp_no=y.comp_no AND x.eqloc_id=y.eqloc_id)eqLocDesc		");
        query.append("       ,eqloc_id eqLocId		");
        query.append("       ,aircraft_type finsType		");
        query.append("       ,dept_id	deptId	");
        query.append("	     ,(SELECT description															");
        query.append("		   FROM TADEPT																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("			AND dept_id = x.dept_id)	deptDesc		");
        query.append("       ,main_plan_date mainPlanDate		");
        query.append("       ,min_plan_date minPlanDate		");
        query.append("       ,start_date startDate		");
        query.append("       ,start_time startTime		");
        query.append("       ,end_date endDate		");
        query.append("       ,end_time endTime		");
        query.append("       ,(SELECT user_name                                                             ");
        query.append("           FROM TAUSER                                                                 ");
        query.append("          WHERE comp_no = x.comp_no                                                     ");
        query.append("            AND user_id = x.examiner_id)                               examByName   ");
        query.append("       ,examiner_id examBy		");
        query.append("       ,remark         		");
        query.append("       ,ins_plan_date insPlanDate         		");
        query.append("       ,plan_update_date planUpdateDate         		");
        query.append("       ,fins_pass_status finsPassStatus        ");
        query.append("       ,SFACODE_TO_DESC(x.fins_pass_status,'FINS_PASS_STATUS','SYS','','"+user.getLang()+"')              finsPassStatusDesc  ");
        query.append("FROM   TAFINSLST x		");

        query.append("WHERE  x.comp_no = '"+workFinsCommonDTO.getCompNo()+"' 	");
        query.append("  AND  x.finslst_id = '"+workFinsCommonDTO.getFinslstId()+"'");
    
        WorkFinsDetailDTO workFinsDetailDTO = 
        		(WorkFinsDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new WorkFinsDetailDTO()));
        
        return workFinsDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int insertDetail(WorkFinsDetailDTO workFinsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAFINSLST							");
    	query.append("	(comp_no,		finslst_id,	description,	");
    	query.append("	 finslst_status,	equip_id,eqloc_id,		");
    	query.append("	 aircraft_type,		dept_id,		main_plan_date,			");
    	query.append("	 min_plan_date,     start_date,    	start_time,									");
    	query.append("	 end_date,     end_time,    	examiner_id,									");
    	query.append("	 remark,       	fins_pass_status								");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?								");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			workFinsDetailDTO.getCompNo()
    			,workFinsDetailDTO.getFinslstId()
    			,workFinsDetailDTO.getFinsDesc()
    			,workFinsDetailDTO.getFinsStatus()
    			,workFinsDetailDTO.getEquipId()
    			,workFinsDetailDTO.getEqLocId()
    			,workFinsDetailDTO.getFinsType()
    			,workFinsDetailDTO.getDeptId()
    			,workFinsDetailDTO.getMainPlanDate()
    			,workFinsDetailDTO.getMinPlanDate()
    			,workFinsDetailDTO.getStartDate()
    			,workFinsDetailDTO.getStartTime()
    			,workFinsDetailDTO.getEndDate()
    			,workFinsDetailDTO.getEndTime()
    			,workFinsDetailDTO.getExamBy()
    			,workFinsDetailDTO.getRemark()
    			,workFinsDetailDTO.getFinsPassStatus()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int updateDetail(WorkFinsDetailDTO workFinsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAFINSLST SET			");
    	query.append("	description			    = ?,	");
    	query.append("	finslst_status			= ?,	");
    	query.append("	equip_id				= ?,	");
    	query.append("	eqloc_id			    = ?,	");
    	query.append("	aircraft_type			= ?,	");
    	query.append("	dept_id				    = ?,		");
    	query.append("	main_plan_date		    = ?,		");
    	query.append("	min_plan_date			= ?,		");
    	query.append("	start_date				= ?,		");
    	query.append("	start_time				= ?,		");
    	query.append("	end_date				= ?,		");
    	query.append("	end_time				= ?,		");
    	query.append("	examiner_id				= ?,		");
    	query.append("	remark				    = ?,		");    	
    	query.append("	ins_plan_date		    = ?,		");    	
    	query.append("	plan_update_date	    = ?, 		");    	
    	query.append("  fins_pass_status        = ?         ");
    	query.append("WHERE finslst_id		= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	Object[] objects = new Object[] {
    			workFinsDetailDTO.getFinsDesc()
    			,workFinsDetailDTO.getFinsStatus()
    			,workFinsDetailDTO.getEquipId()
    			,workFinsDetailDTO.getEqLocId()
    			,workFinsDetailDTO.getFinsType()
    			,workFinsDetailDTO.getDeptId()
    			,workFinsDetailDTO.getMainPlanDate()
    			,workFinsDetailDTO.getMinPlanDate()
    			,workFinsDetailDTO.getStartDate()
    			,workFinsDetailDTO.getStartTime()
    			,workFinsDetailDTO.getEndDate()
    			,workFinsDetailDTO.getEndTime()
    			,workFinsDetailDTO.getExamBy()
    			,workFinsDetailDTO.getRemark()
    			,workFinsDetailDTO.getInsPlanDate()
    			,workFinsDetailDTO.getPlanUpdateDate()
    			,workFinsDetailDTO.getFinsPassStatus()
    			,workFinsDetailDTO.getFinslstId()
    			,workFinsDetailDTO.getCompNo()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int confirmDetail(WorkFinsDetailDTO workFinsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAFINSLST SET			");
    	query.append("	finslst_status		= ? 	");
    	query.append("WHERE finslst_id		= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	Object[] objects = new Object[] {
    			"C"
    			,workFinsDetailDTO.getFinslstId()
    			,workFinsDetailDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int createDetail(WorkFinsDetailDTO workFinsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAFINSLST SET			");
    	query.append("	finslst_status		= ? 	");
    	query.append("WHERE finslst_id		= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	Object[] objects = new Object[] {
    			"S"//진행중
    			,workFinsDetailDTO.getFinslstId()
    			,workFinsDetailDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int insertPoList(WorkFinsDetailDTO workFinsDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String pocreateAfterPrcomp = MwareConfig.getPocreateAfterPrcomp();
    	
    	String status = "P";
    	if (!"Y".equals(pocreateAfterPrcomp)) {
    		status = "W";
		}
    	query.append("INSERT INTO TAPTPOLIST (                                  ");
    	query.append("  comp_no,   polist_id,    polist_no,    polist_status,   ");
    	query.append("  dept_id,   vendor_id,    po_date,      part_id,         ");
    	query.append("  part_grade,req_qty,      po_qty,       rec_qty, 	    ");
    	query.append("	unit_price,tot_price,    remark,       ptpritem_id,     ");
    	query.append("	wcode_id,  is_fcrec_yn							        ");
    	query.append(")															");
    	query.append("  SELECT ?, SQAPOLIST_ID.nextval,SQAPOLIST_ID.currval,?,  ");
    	query.append("		   ?, ?,             ?,            x.part_id,		");
    	query.append("		   'B',x.rec_qty,    								");
    	if ("Y".equals(pocreateAfterPrcomp)) {
        	query.append("		    x.rec_qty,   									");
    	}else{
        	query.append("		    0,   											");
    	}
    	
    	query.append("		    0,			");
    	query.append("		   (SELECT a.last_price 							");
    	query.append("			FROM TAPARTS a 									");
    	query.append("			WHERE a.comp_no = x.comp_no						");
    	query.append("			AND   a.part_id = x.part_id),					");
    	query.append("		   (SELECT a.last_price*x.rec_qty 					");
    	query.append("			FROM TAPARTS a 									");
    	query.append("			WHERE a.comp_no = x.comp_no						");
    	query.append("			AND   a.part_id = x.part_id),					");
    	query.append("			x.remark,										");
    	query.append("			x.ptpritem_id,									");
    	query.append("			(SELECT a.wcode_id								");
    	query.append("			FROM TADEPT a									");
    	query.append("			WHERE a.comp_no = x.comp_no						");
    	query.getAndQuery("a.dept_id", user.getDeptId());
    	query.append("			),?												");
    	query.append("	FROM TAPTPRITEM x										");
    	query.append("	WHERE 1=1												");
    	query.getAndQuery("x.comp_no", workFinsDetailDTO.getCompNo());
    	//query.getAndQuery("x.ptprlist_id", workFinsDetailDTO.getPtPrListId());
    	
    	Object[] objects = new Object[] {
    			workFinsDetailDTO.getCompNo(),
    			status,
    			workFinsDetailDTO.getDeptId(),
    			"N"
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * detail check
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public String checkDetail(WorkFinsDetailDTO workFinsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT count(NVL(rec_qty,0))			");
    	query.append("FROM TAPTPRITEM						");
    	query.append("WHERE comp_no 		= '"+workFinsDetailDTO.getCompNo()+"'");
    	//query.getAndQuery("ptprlist_id", workFinsDetailDTO.getPtPrListId());
    	query.append("AND (rec_qty <=0 OR rec_qty is null)	");
    	
    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    public List findReportPtDetail(WorkFinsDetailDTO workFinsDetailDTO) {

		QueryBuffer query = new QueryBuffer();
		String lang = workFinsDetailDTO.getUserLang();
		
        query.append("SELECT ptprlist_no ptNo,																									");
        query.append("		(SELECT description																									");
        query.append("			FROM TADEPT																										");
        query.append("			WHERE comp_no = x.comp_no																						");
        query.append("			AND dept_id = x.dept_id) deptDesc,																				");
        query.append("		x.description 			ptBuyReqTitle,																				");
        query.append("		(SELECT user_name																									");
        query.append("			FROM TAUSER																										");
        query.append("			WHERE comp_no = x.comp_no																						");
        query.append("			AND user_id = x.user_id) empName,																				");
        query.append("		(SELECT SUM((NVL(a.unit_price,0)*a.rec_qty))																		");
        query.append("			FROM TAPTPRITEM a																								");
        query.append("			WHERE a.comp_no = x.comp_no																						");
        query.append("			AND a.ptprlist_id = x.ptprlist_id) totalPrice,																	");
        query.append("		TO_CHAR(TO_DATE(x.req_date,'yyyymmdd'),'yyyy/mm') yyyymm,															");
        query.append("		TO_CHAR(TO_DATE(x.req_date,'yyyymmdd'),'yyyy-mm-dd') yyyymmdd,														");
        query.append("		TO_CHAR(sysdate,'/mm/yyyy') mmyyyy,																					");
        query.append("		TO_CHAR(sysdate,'yyyy-mm-dd HH24:mi') TODAY,																		");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='ptReqBuyList' AND key_type='LABEL') ptReqBuyList,	");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='number' AND key_type='LABEL') no,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='title' AND key_type='LABEL') title,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') manager,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='ptBuyReqTitle' AND key_type='LABEL') ptBuyReqTitle1,	");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='requestDate' AND key_type='LABEL') requestDate,		");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNo' AND key_type='LABEL') partNo,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNameSize' AND key_type='LABEL') partNameSize,	");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='model' AND key_type='LABEL') model,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='uom' AND key_type='LABEL') uom,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='reqQty' AND key_type='LABEL') reqQty,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='stockQty' AND key_type='LABEL') STOCKQTY,			");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='maxSaftyQty' AND key_type='LABEL') maxSaftyQty,		");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='minSaftyQty' AND key_type='LABEL') minSaftyQty,		");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='price' AND key_type='LABEL') price,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') remark,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='seqNo' AND key_type='LABEL') seqNo					");
        query.append("FROM TAPTPRLIST x																											");
        query.append("WHERE 1=1																													");
        query.getAndQuery("x.comp_no", workFinsDetailDTO.getCompNo());
        //query.getAndQuery("x.ptprlist_id", workFinsDetailDTO.getPtPrListId());

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    public List findReportPartList(WorkFinsDetailDTO workFinsDetailDTO) {

		QueryBuffer query = new QueryBuffer();

		query.append("SELECT											");
		query.append("		ROWNUM seqNum,								");
		query.append("		(SELECT part_no 							");
		query.append("		   FROM TAPARTS								");
		query.append("		WHERE comp_no = x.comp_no					");
		query.append("		AND part_id = x.part_id) partNum,			");
		
		query.append("		DECODE(x.part_id,'', x.description, (SELECT description||', '||pt_size 			");
		query.append("		   FROM TAPARTS								");
		query.append("		WHERE comp_no = x.comp_no					");
		query.append("		AND part_id = x.part_id)) ptNameSize,		");
		
		query.append("		(SELECT model 								");
		query.append("		   FROM TAPARTS								");
		query.append("		WHERE comp_no = x.comp_no					");
		query.append("		AND part_id = x.part_id) ptmodel,			");
		
		query.append("		(SELECT uom 								");
		query.append("		   FROM TAPARTS								");
		query.append("		WHERE comp_no = x.comp_no					");
		query.append("		AND part_id = x.part_id) uomea,				");
		query.append("		x.rec_qty recQty,							");
		query.append("		x.remark reqRemark,							");
		query.append("		(SELECT NVL(SUM(a.stock_qty),0)				");
		query.append("			FROM TAPTSTOCK a						");
		query.append("			WHERE a.comp_no = x.comp_no				");
		query.append("			AND a.part_id = x.part_id ) reqStockQty,");
		query.append("		(SELECT NVL(SUM(a.max_safty_qty),0)			");
		query.append("			FROM taptsaftystock a					");
		query.append("			WHERE a.comp_no = x.comp_no				");
		query.append("			AND a.part_id = x.part_id ) reqMaxSaftyQty,	");
		query.append("		(SELECT NVL(SUM(a.safty_qty),0)				");
		query.append("			FROM taptsaftystock a					");
		query.append("			WHERE a.comp_no = x.comp_no				");
		query.append("			AND a.part_id = x.part_id ) reqMinSaftyQty,	");
		query.append("		(NVL(x.unit_price,0) * x.rec_qty) reqPrice	");
        query.append("FROM TAPTPRITEM x									");
        query.append("WHERE 1=1											");
        query.getAndQuery("x.comp_no", workFinsDetailDTO.getCompNo());
        //query.getAndQuery("x.ptprlist_id", workFinsDetailDTO.getPtPrListId());
        query.append("ORDER BY ptpritem_id desc 						");
		return getJdbcTemplate().queryForList(query.toString());
	}
    
    /**
     * 시리얼 리스트를 조회한다.
     * @author  javaworker
     * @version $Id: ConfigDAO.java,v 1.1 2013/08/30 09:14:38 javaworker Exp $
     * @since   1.0
     * 
     * @return
     */
    public List findEquipList(WorkFinsDetailDTO workFinsDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("  SELECT 		");
        query.append("         x.equip_id equipId		");
        query.append("         ,y.eqctg_id eqctgId		");
        query.append("         ,pre_ins_date preInsDate		");
        query.append("         ,pos_ins_date posInsDate		");
        query.append("         ,rslt_ins_date rsltInsDate		");
        query.append("   FROM TAFINSEQLST x, TAEQUIPMENT y		");
        query.append("   WHERE x.equip_id=y.equip_id		");
        query.append("   AND x.comp_no=y.comp_no		");
        query.append("AND  x.finslst_id = '"+workFinsDetailDTO.getFinslstId()+"'                 ");

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 시리얼 리스트를 조회한다.
     * @author  javaworker
     * @version $Id: ConfigDAO.java,v 1.1 2013/08/30 09:14:38 javaworker Exp $
     * @since   1.0
     * 
     * @return
     */
    public List findStdList(WorkFinsDetailDTO workFinsDetailDTO, String eqCtgId, String workKind)
    {
        QueryBuffer query = new QueryBuffer();

        query.append(" SELECT x.stwrk_id stwrkId 		");
        query.append("   FROM TASTWRKLST x		");
        query.append("  WHERE 1=1		");
        
        //결과레포트 일때는 설비종류 구분없이 작업표준을 조회한다.
        if(!"FRSTINS".contentEquals(workKind))
        {
            query.append("AND  x.eqctg_id = '"+eqCtgId+"'                ");
        }

        //query.append("AND  x.work_kind = '"+workKind+"'                ");

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 시리얼 리스트를 조회한다.
     * @author  javaworker
     * @version $Id: ConfigDAO.java,v 1.1 2013/08/30 09:14:38 javaworker Exp $
     * @since   1.0
     * 
     * @return
     */
    public String findPmList(WorkFinsDetailDTO workFinsDetailDTO, String equipId, String workKind)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT 		");
        query.append("       x.pm_id pmId		");
        query.append("FROM TAPMEQUIP x, TAPMLST y 		");
        query.append("WHERE x.pm_id=y.pm_id 		");
        query.append("AND x.comp_no=y.comp_no		");
        query.append("AND  x.equip_id = '"+equipId+"'                ");
        query.append("AND  y.work_kind = '"+workKind+"'                ");
        query.append("AND  y.pm_type='EINS'               ");
        query.append("AND  y.is_sys_gen='Y'               ");

    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int insertPmDetail(WorkFinsDetailDTO workFinsDetailDTO, String pmId, String equipId, String workKind, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	
    	query.append("INSERT INTO TAPMLST                      ");
    	query.append("(                                        ");
    	query.append("    pm_id,           comp_no,            ");
    	query.append("    pm_no,           description,        ");
    	query.append("    dept_id,         is_sys_gen,         ");
    	query.append("    pm_type,         schedule_type,      ");
    	query.append("    cycle,           period_type,        ");
    	query.append("    USAGE,           wo_res_bef,         ");
    	query.append("    init_wrk_date,       				   ");
    	query.append("    wo_type,         pm_categ,           ");
    	query.append("    emp_id,          eqloc_id,           ");
    	query.append("    is_active,       remark,             ");
    	query.append("    wkctr_id,		   wrkcallist_id,      ");
    	query.append("    work_number,     work_kind           ");
    	query.append(")VALUES                                  ");
    	query.append("(                                        ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               (SELECT y.description FROM TAEQUIPMENT y WHERE y.comp_no=? AND y.equip_id=?)||' '||SFACODE_TO_DESC('"+workKind+"','WORK_KIND','SYS','','"+user.getLang()+"'),                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,                                   ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,               ?,                  ");
    	query.append("    ?,			   ?,                  ");
    	query.append("    ?,               ?                   ");
    	query.append(")                                        ");

    	
    	Object[] objects = new Object[] {
    			pmId
    			,workFinsDetailDTO.getCompNo()
    			,pmId
    			,workFinsDetailDTO.getCompNo()
    			,equipId
    			,workFinsDetailDTO.getDeptId()
    			,"Y"
    			,"EINS"//특별점검
    			,""
    			,""
    			,""
    			,""
    			,""
    			,""
    			,"PMI"
    			,""
    			,workFinsDetailDTO.getEnterBy()
    			,""
    			,"Y"
    			,""
    			,""
    			,""
    			,"1"
    			,workKind
    			
    			
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int insertPmEquipDetail(WorkFinsDetailDTO workFinsDetailDTO, String pmId, String equipId,String pmEquipId, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAPMEQUIP							");
    	query.append("	(comp_no,	pmequip_id,		pm_id,			");
    	query.append("	 equip_id,	description,	init_wrk_date,	");
    	query.append("	 last_sch_date								");
    	query.append("	)VALUES										");
    	query.append("	(?,				?,			?,				");
    	query.append("	 ?,				?,			?,				");
    	query.append("	 TO_CHAR(SYSDATE,'YYYYMMDD')				");
    	query.append("	)											");
    	
    	Object[] objects = new Object[] {
    			workFinsDetailDTO.getCompNo()
    			,pmEquipId
    			,pmId
    			, equipId
    			,""
    			,""
    			
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int insertPmPointDetail(WorkFinsDetailDTO workFinsDetailDTO, String pmId, String stwrkId,String pmEquipId, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAPMPOINT                                		");
    	query.append("    (comp_no,           pm_point_id,                 		");
    	query.append("     pm_id,             pmEquip_id,                		");
    	query.append("     step_num,          eqasmb_id,                   		");
    	query.append("     check_point,       check_method,                		");
    	query.append("     fit_basis,         check_type,               		");
    	query.append("     check_min,         check_basis_val,             		");
    	query.append("     check_max,         uom,                          		");
    	query.append("     is_active,         REMARK,                       		");
    	query.append("     eqasmb_desc,       stwrk_point_id,                		");
    	query.append("     pm_point_no,       std_check_point_id              		");
    	query.append("    )                                       		");
    	query.append("    (SELECT 							");
    	query.append("     comp_no,           SQAPM_POINT_ID.NEXTVAL,		");
    	query.append("     ?,                 ?,			");
    	query.append("     step_num,          eqasmb_id,		");
    	query.append("     check_point,       check_method,		");
    	query.append("     fit_basis,         check_type,		");
    	query.append("     check_min,         check_basis_val,             		");
    	query.append("     check_max,         uom,  			");
    	query.append("     ?,                 remark,		");
    	query.append("     ?,                 stwrk_point_id,  		");
    	query.append("     stwrk_point_no,    std_check_point_id 					");
    	query.append("     FROM                     		");
    	query.append("     TASTWRKPOINT x                      		");
    	query.append("     WHERE stwrk_id= ?                 		");
    	query.append("     AND comp_no= ?                 		");
    	query.append("     AND x.is_fins='Y'               		");
    	query.append("    )          		");


    	
    	Object[] objects = new Object[] {
    			pmId
    			,pmEquipId
    			,"Y"
    			,""
    			,stwrkId
    			,workFinsDetailDTO.getCompNo()
    	        
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int insertPmSchedDetail(WorkFinsDetailDTO workFinsDetailDTO, String pmId, String equipId,  String workKind,String schedId,User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAPMEVENTSCHED                                        		");
    	query.append("    (comp_no,           pmeventsched_id,              		");
    	query.append("     pm_id,             plan_date                        		");
    	query.append("    ) VALUES                                              		");
    	query.append("    (    ?,            ?,        		");
    	query.append("         ?,            DECODE('"+workKind+"','FPREINS',(SELECT MAX(y.pre_ins_date) FROM TAFINSEQLST y WHERE y.comp_no=? AND y.finslst_id=? AND y.equip_id=?)  		");
    	query.append("                                            ,'FPOSINS',(SELECT MAX(y.pos_ins_date) FROM TAFINSEQLST y WHERE y.comp_no=? AND y.finslst_id=? AND y.equip_id=?)  		");
    	query.append("                                            ,'FRSTINS',(SELECT MAX(y.rslt_ins_date) FROM TAFINSEQLST y WHERE y.comp_no=? AND y.finslst_id=? AND y.equip_id=?)    		");
    	query.append("            )  )            		");


    	
    	Object[] objects = new Object[] {
    			workFinsDetailDTO.getCompNo()
    			,schedId
    			,pmId
    			,workFinsDetailDTO.getCompNo()
    			,workFinsDetailDTO.getFinslstId()
    			,equipId
    			,workFinsDetailDTO.getCompNo()
    			,workFinsDetailDTO.getFinslstId()
    			,equipId
    			,workFinsDetailDTO.getCompNo()
    			,workFinsDetailDTO.getFinslstId()
    			,equipId
    			

    	        
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }

    
    
    public void mergePmPointDetail(WorkFinsDetailDTO workFinsDetailDTO, String pmId, String stwrkId, String workKind, String pmEquipId,User user)
    {
        QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAPMPOINT                                		");
    	query.append("    (comp_no,           pm_point_id,                 		");
    	query.append("     pm_id,             pmEquip_id,                		");
    	query.append("     step_num,          eqasmb_id,                   		");
    	query.append("     check_point,       check_method,                		");
    	query.append("     fit_basis,         check_type,               		");
    	query.append("     check_min,         check_basis_val,             		");
    	query.append("     check_max,         uom,                          		");
    	query.append("     is_active,         REMARK,                       		");
    	query.append("     eqasmb_desc,       stwrk_point_id,                		");
    	query.append("     pm_point_no,       std_check_point_id         		");
    	query.append("    )                                       		");
    	query.append("    (SELECT 		");
    	query.append("     comp_no,           SQAPM_POINT_ID.NEXTVAL,		");
    	query.append("     ?,                 ?,			");
    	query.append("     step_num,          eqasmb_id,		");
    	query.append("     check_point,       check_method,		");
    	query.append("     fit_basis,         check_type,		");
    	query.append("     check_min,         check_basis_val,             		");
    	query.append("     check_max,         uom,  				");
    	query.append("     ?,                 remark,		");
    	query.append("     ?,                 stwrk_point_id,  		");
    	query.append("     stwrk_point_no,    std_check_point_id 					");
    	query.append("     FROM                     		");
    	query.append("     TASTWRKPOINT x                   ");
    	query.append("WHERE x.stwrk_id=?					");
    	query.append("AND  (SELECT y.pm_point_no FROM TAPMPOINT y WHERE y.pm_point_no=x.stwrk_point_no AND y.pm_id=?) IS NULL		");
    	query.append("AND  x.comp_no=?		");

    	query.append("    )          		");

        
        Object[] objects = new Object[] {
    			pmId
    			,pmEquipId
    			,"Y"
    			,""
    			,stwrkId
    			,pmId
    			,workFinsDetailDTO.getCompNo()
        };
        
        getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    public int createPmSchedule(WorkFinsDetailDTO workFinsDetailDTO, String pmId,User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("begin                                                          ");
        query.append("SP_PM_MAKE_SCHEDULE_BYONE(                                     ");
        query.append("                  '"+workFinsDetailDTO.getCompNo()+"'          ");
        query.append("                 ,'"+pmId+"'            ");
        query.append("                 ,'"+user.getEmpId()+"'         ");
//        query.append("                 ,to_char(add_months(sysdate,+12),'yyyymmdd')  ");
        query.append("                 ,TO_CHAR(ADD_MONTHS(SYSDATE,12),'YYYY')||'1231'	");
        query.append("                 );                                            ");
        query.append("end;                                                           ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    public int createWorkOrder(WorkFinsDetailDTO workFinsDetailDTO, String pmId,User user) throws Exception
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                                          ");
    	query.append("SP_PM_MAKE_TO_ONESCHED(                                        ");
    	query.append("                  '"+workFinsDetailDTO.getCompNo()+"'          ");
    	query.append("                 ,'"+pmId+"'	         ");
    	query.append("                 );                                            ");
    	query.append("end;                                                           ");
    	
    	this.getJdbcTemplate().execute(query.toString());
    	
    	return 0;
    }
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int updateFinsEq(WorkFinsDetailDTO workFinsDetailDTO, String pmId,String workKind,String schedId, String equipId, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAFINSEQLST SET			");
    	
    	if("FPREINS".equals(workKind))
    	{
    		query.append("	pre_pminssched_id =	(SELECT pminssched_id FROM TAPMINSSCHED WHERE pm_id=? AND pminslist_id=?)		    	");
    	}
    	else if("FPOSINS".equals(workKind))
    	{
    		query.append("	pos_pminssched_id =	(SELECT pminssched_id FROM TAPMINSSCHED WHERE pm_id=? AND pminslist_id=?)		    	");
    	}
    	else if("FRSTINS".equals(workKind))
    	{
    		query.append("	rslt_pminssched_id =	(SELECT pminssched_id FROM TAPMINSSCHED WHERE pm_id=?AND pminslist_id=?)		    	");
    	}

    	query.append("WHERE finslst_id		= ?		");
    	query.append("  AND equip_id 		= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	Object[] objects = new Object[] {
    			pmId
    			,schedId
    			,workFinsDetailDTO.getFinslstId()
    			,equipId
    			,user.getCompNo()
    			
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int updatePmDetail(WorkFinsDetailDTO workFinsDetailDTO, String pmId, String equipId, String workKind, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAPMLST SET			");
    	query.append("	description			    =  (SELECT y.description FROM TAEQUIPMENT y WHERE y.comp_no=? AND y.equip_id=?)||' '||SFACODE_TO_DESC(?,'WORK_KIND','SYS','','"+user.getLang()+"'),	");
    	query.append("	pm_type			= 'EINS',	");
    	query.append("	is_active		= 'Y',	");
    	query.append("	wo_type			= 'PMI',	");
    	query.append("	is_last_version	= 'Y',	");
    	query.append("	work_kind	    = ? 	");
    	query.append("WHERE pm_id		= ?		");
    	query.append("  AND comp_no 	= ?		");
    	
    	Object[] objects = new Object[] {
    			user.getCompNo()
    			,equipId
    			,workKind
    			,workKind
    			,pmId
    			,user.getCompNo()
    			

    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
}

package enhance.kac.mngins.dao.oraImpl;

import java.util.List;


import common.bean.MwareConfig;
import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.mngins.dao.WorkMnginsDetailDAO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsDetailDTO;

/**
 * 관리검사 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="workMnginsDetailDAOTarget"
 * @spring.txbn id="workMnginsDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMnginsDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMnginsDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsCommonDTO
     * @return
     */
    public WorkMnginsDetailDTO findDetail(WorkMnginsCommonDTO workMnginsCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 		");
        query.append("     x.mnginslst_id mngInsLstId		");
        query.append("     ,x.mngins_status  mngInsStatus		");
        query.append("     ,x.mnginslst_status mngStatus		");
        query.append("     ,x.equip_id equipId		");
        query.append("     ,x.eqloc_id eqLocId		");
        query.append("     ,x.mngins_grade mngInsGrade		");
        query.append("     ,x.dept_id deptId		");
        query.append("     ,x.description mngDesc		");
        query.append("	   ,SFACODE_TO_DESC(x.mnginslst_status,'MNGINSLST_STATUS','SYS','','"+user.getLangId()+"')				mngStatusDesc	");
        query.append("     ,(SELECT y.description FROM TAEQUIPMENT y WHERE x.comp_no=y.comp_no AND x.equip_id=y.equip_id)equipDesc		");
        query.append("	   ,SFACODE_TO_DESC(x.mngins_status,'MNGINS_STATUS','SYS','','"+user.getLangId()+"')				mngInsStatusDesc	");
        query.append("     ,(SELECT y.full_desc FROM TAEQLOC y WHERE x.comp_no=y.comp_no AND x.eqloc_id=y.eqloc_id)eqLocDesc		");
        query.append("     ,x.regulation regulation		");
        query.append("	   ,SFACODE_TO_DESC(x.mngins_grade,'MNGINS_GRADE','SYS','','"+user.getLangId()+"')				mngInsGradeDesc	");
        query.append("     ,x.team_leader teamLeader		");
        query.append("	    ,(SELECT description															");
        query.append("		  FROM TADEPT																");
        query.append("		 WHERE comp_no = x.comp_no													");
        query.append("		AND dept_id = x.dept_id)	deptDesc		");
        query.append("     ,x.examiner examiner		");
        query.append("     ,x.mngins_date mnginsDate		");
        query.append("     ,x.mocddesc mocdDesc		");
        query.append("     ,x.sucddesc sucdDesc		");
        query.append("     ,x.recddesc recdDesc		");
        query.append("     ,x.remark remark		");
        query.append("     ,x.reg_id writeBy		");
        query.append("       ,(SELECT user_name                                                             ");
        query.append("           FROM TAUSER                                                                 ");
        query.append("          WHERE comp_no = x.comp_no                                                     ");
        query.append("            AND user_id = x.reg_id)                               writeByDesc   ");
        query.append("     ,x.reg_date updDate		");
        query.append("FROM TAMNGINSLST x		");


        query.append("WHERE  x.comp_no = '"+workMnginsCommonDTO.getCompNo()+"' 	");
        query.append("  AND  x.mnginslst_id = '"+workMnginsCommonDTO.getMngInsLstId()+"'");
    
        WorkMnginsDetailDTO workMnginsDetailDTO = 
        		(WorkMnginsDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new WorkMnginsDetailDTO()));
        
        return workMnginsDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertDetail(WorkMnginsDetailDTO workMnginsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAMNGINSLST							");
    	query.append("	(comp_no,		mnginslst_id,	mnginslst_status,	");
    	query.append("	 equip_id,	    eqloc_id,       mngins_grade,		");
    	query.append("	 dept_id,		description,	regulation,			");
    	query.append("	 team_leader,   examiner,    	mngins_date,								");
    	query.append("	 mocddesc,      sucddesc,    	recddesc,									");
    	query.append("	 remark,        reg_id,         reg_date,									");
    	query.append("	 mngins_status								");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?,				?,				?,				");
    	query.append("	 ?												");
    	query.append("	)												");
    	
    	Object[] objects = new Object[] {
    			workMnginsDetailDTO.getCompNo()
    			,workMnginsDetailDTO.getMngInsLstId()
    			,workMnginsDetailDTO.getMngStatus()
    			,workMnginsDetailDTO.getEquipId()
    			,workMnginsDetailDTO.getEqLocId()
    			,workMnginsDetailDTO.getMngInsGrade()
    			,workMnginsDetailDTO.getDeptId()
    			,workMnginsDetailDTO.getMngDesc()
    			,workMnginsDetailDTO.getRegulation()
    			,workMnginsDetailDTO.getTeamLeader()
    			,workMnginsDetailDTO.getExaminer()
    			,workMnginsDetailDTO.getMnginsDate()
    			,workMnginsDetailDTO.getMocdDesc()
    			,workMnginsDetailDTO.getSucdDesc()
    			,workMnginsDetailDTO.getRecdDesc()
    			,workMnginsDetailDTO.getRemark()
    			,workMnginsDetailDTO.getWriteBy()
    			,workMnginsDetailDTO.getUpdDate()
    			,workMnginsDetailDTO.getMngInsStatus()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int updateDetail(WorkMnginsDetailDTO workMnginsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAMNGINSLST SET			");
    	query.append("	equip_id			    = ?,	");
    	query.append("	eqloc_id				= ?,	");
    	query.append("	mngins_grade		    = ?,	");
    	query.append("	dept_id			        = ?,	");
    	query.append("	description				= ?,	");
    	query.append("	regulation		        = ?,		");
    	query.append("	team_leader			    = ?,		");
    	query.append("	examiner				= ?,		");
    	query.append("	mngins_date				= ?,		");
    	query.append("	mocddesc				= ?,		");
    	query.append("	sucddesc				= ?,		");
    	query.append("	recddesc				= ?,		");
    	query.append("	remark				    = ?,		");    	
    	query.append("	mngins_status		    = ?		");
    	query.append("WHERE mnginslst_id		= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	Object[] objects = new Object[] {
    			workMnginsDetailDTO.getEquipId()
    			,workMnginsDetailDTO.getEqLocId()
    			,workMnginsDetailDTO.getMngInsGrade()
    			,workMnginsDetailDTO.getDeptId()
    			,workMnginsDetailDTO.getMngDesc()
    			,workMnginsDetailDTO.getRegulation()
    			,workMnginsDetailDTO.getTeamLeader()
    			,workMnginsDetailDTO.getExaminer()
    			,workMnginsDetailDTO.getMnginsDate()
    			,workMnginsDetailDTO.getMocdDesc()
    			,workMnginsDetailDTO.getSucdDesc()
    			,workMnginsDetailDTO.getRecdDesc()
    			,workMnginsDetailDTO.getRemark()
    			,workMnginsDetailDTO.getMngInsStatus()
    			,workMnginsDetailDTO.getMngInsLstId()
    			,workMnginsDetailDTO.getCompNo()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int confirmDetail(WorkMnginsDetailDTO workMnginsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAMNGINSLST SET			");
    	query.append("	mnginslst_status		= ? 	");
    	query.append("WHERE mnginslst_id		= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	Object[] objects = new Object[] {
    			"C"
    			,workMnginsDetailDTO.getMngInsLstId()
    			,workMnginsDetailDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int createDetail(WorkMnginsDetailDTO workMnginsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAMNGINSLST SET			");
    	query.append("	mnginslst_status		= ? 	");
    	query.append("WHERE mnginslst_id		= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	Object[] objects = new Object[] {
    			"P"//진행중
    			,workMnginsDetailDTO.getMngInsLstId()
    			,workMnginsDetailDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int insertPoList(WorkMnginsDetailDTO workMnginsDetailDTO, User user)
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
    	query.getAndQuery("x.comp_no", workMnginsDetailDTO.getCompNo());
    	//query.getAndQuery("x.ptprlist_id", workMnginsDetailDTO.getPtPrListId());
    	
    	Object[] objects = new Object[] {
    			workMnginsDetailDTO.getCompNo(),
    			status,
    			workMnginsDetailDTO.getDeptId(),
    			"N"
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * detail check
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public String checkDetail(WorkMnginsDetailDTO workMnginsDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT count(NVL(rec_qty,0))			");
    	query.append("FROM TAPTPRITEM						");
    	query.append("WHERE comp_no 		= '"+workMnginsDetailDTO.getCompNo()+"'");
    	//query.getAndQuery("ptprlist_id", workMnginsDetailDTO.getPtPrListId());
    	query.append("AND (rec_qty <=0 OR rec_qty is null)	");
    	
    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    public List findReportPtDetail(WorkMnginsDetailDTO workMnginsDetailDTO) {

		QueryBuffer query = new QueryBuffer();
		String lang = workMnginsDetailDTO.getUserLang();
		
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
        query.getAndQuery("x.comp_no", workMnginsDetailDTO.getCompNo());
        //query.getAndQuery("x.ptprlist_id", workMnginsDetailDTO.getPtPrListId());

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    public List findReportPartList(WorkMnginsDetailDTO workMnginsDetailDTO) {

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
        query.getAndQuery("x.comp_no", workMnginsDetailDTO.getCompNo());
        //query.getAndQuery("x.ptprlist_id", workMnginsDetailDTO.getPtPrListId());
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
    public List findEquipList(WorkMnginsDetailDTO workMnginsDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("  SELECT 		");
        query.append("         x.equip_id equipId		");
        query.append("         ,y.eqctg_id eqctgId		");
        query.append("         ,fir_ins_date firInsDate		");
        query.append("         ,sec_ins_date secInsDate		");
        query.append("         ,perf_ins_date perfInsDate		");
        query.append("   FROM TAMNGINSEQLST x, TAEQUIPMENT y		");
        query.append("   WHERE x.equip_id=y.equip_id		");
        query.append("   AND x.comp_no=y.comp_no		");
        query.append("AND  x.mnginslst_id = '"+workMnginsDetailDTO.getMngInsLstId()+"'                 ");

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
    public List findStdList(WorkMnginsDetailDTO workMnginsDetailDTO, String eqCtgId, String workKind)
    {
        QueryBuffer query = new QueryBuffer();

        query.append(" SELECT x.stwrk_id stwrkId 		");
        query.append("   FROM TASTWRKLST x		");
        query.append("  WHERE 1=1		");
        
        //결과레포트 일때는 설비종류 구분없이 작업표준을 조회한다.
        if(!"MNGFINS".contentEquals(workKind)&&!"MNGSINS".contentEquals(workKind))
        {
            query.append("AND  x.eqctg_id = '"+eqCtgId+"'                ");
        }

        query.append("AND  x.work_kind = '"+workKind+"'                ");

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
    public String findPmList(WorkMnginsDetailDTO workMnginsDetailDTO, String equipId, String workKind)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT 		");
        query.append("       x.pm_id pmId		");
        query.append("FROM TAPMEQUIP x, TAPMLST y 		");
        query.append("WHERE x.pm_id=y.pm_id 		");
        query.append("AND x.comp_no=y.comp_no		");
        query.append("AND  x.equip_id = '"+equipId+"'                ");
        query.append("AND  y.work_kind = '"+workKind+"'                ");
        query.append("AND  y.is_sys_gen='Y'               ");

    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertPmDetail(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId, String equipId, String workKind, User user)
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
    			,workMnginsDetailDTO.getCompNo()
    			,pmId
    			,workMnginsDetailDTO.getCompNo()
    			,equipId
    			,workMnginsDetailDTO.getDeptId()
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
    			,workMnginsDetailDTO.getEnterBy()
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
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertPmEquipDetail(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId, String equipId,String pmEquipId, User user)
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
    			workMnginsDetailDTO.getCompNo()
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
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertPmPointDetail(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId, String stwrkId,String pmEquipId, User user)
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
    	query.append("     pm_point_no              		");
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
    	query.append("     stwrk_point_no 					");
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
    			,workMnginsDetailDTO.getCompNo()
    	        
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertPmSchedDetail(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId, String equipId,  String workKind,String schedId,User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAPMEVENTSCHED                                        		");
    	query.append("    (comp_no,           pmeventsched_id,              		");
    	query.append("     pm_id,             plan_date                        		");
    	query.append("    ) VALUES                                              		");
    	query.append("    (    ?,            ?,        		");
    	query.append("         ?,            DECODE('"+workKind+"','MNGFINS',(SELECT MAX(y.fir_ins_date) FROM TAMNGINSEQLST y WHERE y.comp_no=? AND y.mnginslst_id=? AND y.equip_id=?)  		");
    	query.append("                                            ,'MNGSINS',(SELECT MAX(y.sec_ins_date) FROM TAMNGINSEQLST y WHERE y.comp_no=? AND y.mnginslst_id=? AND y.equip_id=?)  		");
    	query.append("                                            ,'MNGPINS',(SELECT MAX(y.perf_ins_date) FROM TAMNGINSEQLST y WHERE y.comp_no=? AND y.mnginslst_id=? AND y.equip_id=?)    		");
    	query.append("            )  )            		");


    	
    	Object[] objects = new Object[] {
    			workMnginsDetailDTO.getCompNo()
    			,schedId
    			,pmId
    			,workMnginsDetailDTO.getCompNo()
    			,workMnginsDetailDTO.getMngInsLstId()
    			,equipId
    			,workMnginsDetailDTO.getCompNo()
    			,workMnginsDetailDTO.getMngInsLstId()
    			,equipId
    			,workMnginsDetailDTO.getCompNo()
    			,workMnginsDetailDTO.getMngInsLstId()
    			,equipId
    			

    	        
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }

    
    
    public void mergePmPointDetail(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId, String stwrkId, String workKind, String pmEquipId,User user)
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
    	query.append("     pm_point_no              		");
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
    	query.append("     stwrk_point_no 					");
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
    			,workMnginsDetailDTO.getCompNo()
        };
        
        getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    public int createPmSchedule(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId,User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("begin                                                          ");
        query.append("SP_PM_MAKE_SCHEDULE_BYONE(                                     ");
        query.append("                  '"+workMnginsDetailDTO.getCompNo()+"'          ");
        query.append("                 ,'"+pmId+"'            ");
        query.append("                 ,'"+user.getEmpId()+"'         ");
//        query.append("                 ,to_char(add_months(sysdate,+12),'yyyymmdd')  ");
        query.append("                 ,TO_CHAR(ADD_MONTHS(SYSDATE,12),'YYYY')||'1231'	");
        query.append("                 );                                            ");
        query.append("end;                                                           ");
        
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }
    public int createWorkOrder(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId,User user) throws Exception
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                                          ");
    	query.append("SP_PM_MAKE_TO_ONESCHED(                                        ");
    	query.append("                  '"+workMnginsDetailDTO.getCompNo()+"'          ");
    	query.append("                 ,'"+pmId+"'	         ");
    	query.append("                 );                                            ");
    	query.append("end;                                                           ");
    	
    	this.getJdbcTemplate().execute(query.toString());
    	
    	return 0;
    }
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int updateMnginsEq(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId,String workKind,String schedId, String equipId, User user,String firInsDate,String secInsDate,String perfInsDate)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAMNGINSEQLST SET			");
    	
    	if("MNGFINS".equals(workKind))
    	{
    		query.append("	fir_pminssched_id =	(SELECT pminssched_id FROM TAPMINSSCHED WHERE pm_id=? AND plan_date=?)		    	");
    	}
    	else if("MNGSINS".equals(workKind))
    	{
    		query.append("	sec_pminssched_id =	(SELECT pminssched_id FROM TAPMINSSCHED WHERE pm_id=? AND plan_date=?)		    	");
    	}
    	else if("MNGPINS".equals(workKind))
    	{
    		query.append("	perf_pminssched_id =	(SELECT pminssched_id FROM TAPMINSSCHED WHERE pm_id=?AND plan_date=?)		    	");
    	}

    	query.append("WHERE mnginslst_id		= ?		");
    	query.append("  AND equip_id 		= ?		");
    	query.append("  AND comp_no 		= ?		");
    	
    	
    	String planDate = null;
    	if("MNGFINS".equals(workKind))
        {
    	    planDate=firInsDate;
        }
    	else if("MNGSINS".equals(workKind))
        {
    	    planDate=secInsDate;
        }
    	else if("MNGPINS".equals(workKind))
        {
    	    planDate=perfInsDate;
        }
    	Object[] objects = new Object[] {
    			pmId
    			,planDate
                ,workMnginsDetailDTO.getMngInsLstId()
                ,equipId
                ,workMnginsDetailDTO.getCompNo()
    			
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int updatePmDetail(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId, String equipId, String workKind, User user)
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

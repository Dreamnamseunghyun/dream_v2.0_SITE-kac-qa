package dream.req.work.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.req.work.dao.ReqWorkDetailDAO;
import dream.req.work.dto.ReqWorkCommonDTO;
import dream.req.work.dto.ReqWorkDetailDTO;

/**
 * 작업요청 - 상세 dao
 *
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @spring.bean id="reqWorkDetailDAOTarget"
 * @spring.txbn id="reqWorkDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class ReqWorkDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements ReqWorkDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     *
     * @param reqWorkCommonDTO
     * @param loginUser
     * @return
     */
    public ReqWorkDetailDTO findDetail(ReqWorkCommonDTO reqWorkCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        String compNo = user.getCompNo();
        String lang = user.getLangId();

        query.append("SELECT									");
        query.append("      x.woreq_id	woReqId					");
        query.append("      ,x.woreq_no	woReqNo					");
        query.append("      ,x.woreq_status woReqStatusId		");
        query.append("		,SFACODE_TO_DESC(x.woreq_status,'WOREQ_STATUS','SYS','','"+lang+"')	woReqStatusDesc	");
        query.append("      ,x.req_date reqDate					");
        query.append("      ,x.req_emp_id reqEmpId				");
        query.append("      ,x.req_dept_id reqDeptId			");
        query.append("		,(SELECT a.emp_name					");
        query.append("			FROM TAEMP a					");
        query.append("			WHERE a.comp_no = x.comp_no		");
        query.append("			AND a.emp_id = x.req_emp_id		");
        query.append("			)||'/'||						");
        query.append("			(SELECT a.description			");
        query.append("			FROM TADEPT a					");
        query.append("			WHERE a.comp_no = x.comp_no		");
        query.append("			AND a.dept_id = x.req_dept_id	");
        query.append("			)				reqEmpDesc		");
        query.append("      ,x.req_phone reqPhone				");
        query.append("      ,x.req_email reqEmail				");
        query.append("      ,x.equip_id reqEquipId				");
        query.append("		,(SELECT a.description				");
        query.append("			FROM TAEQUIPMENT a				");
        query.append("			WHERE a.comp_no = x.comp_no		");
        query.append("			AND	a.equip_id = x.equip_id)	");
        query.append("							reqEquipDesc	");
        query.append("      ,x.eqloc_id reqEqLocId				");
        query.append("		,(SELECT a.full_desc				");
        query.append("			FROM TAEQLOC a					");
        query.append("			WHERE a.comp_no = x.comp_no		");
        query.append("			AND	a.eqloc_id = x.eqloc_id)	");
        query.append("							reqEqLocDesc	");
        query.append("      ,x.description reqDesc				");
        query.append("      ,x.request reqRequest				");
        query.append("      ,x.rec_dept_id  as recDeptId        ");
        query.append("      ,(SELECT a.description              ");
        query.append("            FROM TADEPT a                 ");
        query.append("            WHERE a.comp_no = x.comp_no   ");
        query.append("            AND a.dept_id = x.rec_dept_id ");
        query.append("            )             as recDeptDesc  ");
        query.append("      ,x.rec_wkctr_id as recWkCtrId       ");
        query.append("		,SFACODE_TO_DESC(x.rec_wkctr_id,'WRK_GROUP','SYS','','"+lang+"')	recWkCtrDesc	");
        query.append("      ,x.rec_emp_id  as recEmpId          ");
        query.append("      ,(SELECT a.emp_name                 ");
        query.append("            FROM TAEMP a                  ");
        query.append("            WHERE a.comp_no = x.comp_no   ");
        query.append("            AND a.emp_id = x.rec_emp_id   ");
        query.append("            ) as recEmpName               ");
        query.append("      ,x.req_priority reqPriorityId		");
        query.append("		,SFACODE_TO_DESC(x.req_priority,'REQ_PRIORITY','SYS','','"+lang+"')	reqPriorityDesc	");
        query.append("      ,x.req_com_date reqComDate			");
        query.append("FROM TAWOREQ x							");
        query.append("WHERE 1=1									");
        query.append("    and 	x.comp_no = ?					");
        query.append("    and 	x.woreq_id = ?					");
        
        Object[] objects = new Object[] {
        		compNo
        		,reqWorkCommonDTO.getWoReqId()
    	};
        
        ReqWorkDetailDTO resultDTO =
        		(ReqWorkDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new ReqWorkDetailDTO()));

        return resultDTO;
    }

    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     *
     * @param reqWorkDetailDTO
     * @return
     */
    public int updateDetail(ReqWorkDetailDTO reqWorkDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAWOREQ SET					");
    	query.append("	     req_phone			= ?			");
    	query.append("	     ,req_email			= ?			");
    	query.append("	     ,eqloc_id			= ?			");
    	query.append("	     ,equip_id			= ?			");
    	query.append("	     ,description		= ?			");
    	query.append("	     ,request			= ?			");
    	query.append("	     ,rec_dept_id		= ?			");
    	query.append("	     ,rec_wkctr_id		= ?			");
    	query.append("	     ,rec_emp_id		= ?			");
    	query.append("	     ,req_priority		= ?			");
    	query.append("	     ,req_com_date		= ?			");
    	query.append("WHERE  woreq_id			= ?			");
    	query.append("  AND  comp_no			= ?			");

    	Object[] objects = new Object[] {
    			reqWorkDetailDTO.getReqPhone()
    			,reqWorkDetailDTO.getReqEmail()
    			,reqWorkDetailDTO.getReqEqLocId()
    			,reqWorkDetailDTO.getReqEquipId()
    			,reqWorkDetailDTO.getReqDesc()
    			,reqWorkDetailDTO.getReqRequest()
    			,reqWorkDetailDTO.getRecDeptId()
    			,reqWorkDetailDTO.getRecWkCtrId()
    			,reqWorkDetailDTO.getRecEmpId()
    			,reqWorkDetailDTO.getReqPriorityId()
    			,reqWorkDetailDTO.getReqComDate()
    			,reqWorkDetailDTO.getWoReqId()
    			,user.getCompNo()
    	};

    	return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertDetail(ReqWorkDetailDTO reqWorkDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;

        query.append("INSERT INTO TAWOREQ								");
        query.append("  (comp_no,       woreq_id,       woreq_no,		");
        query.append("   description,   eqloc_id,       equip_id,		");
        query.append("   woreq_status,  req_date,       req_dept_id,	");
        query.append("   req_emp_id,    req_phone,      req_email,		");
        query.append("   request        ,rec_dept_id    ,rec_wkctr_id   ");
        query.append("   ,rec_emp_id,   req_priority,   req_com_date    ");
        query.append("  )   VALUES                                      ");
        query.append("  (?,				?,				?,				");
        query.append("   ?,				?,				?,				");
        query.append("   ?,				?,				?,				");
        query.append("   ?,				?,				?,				");
        query.append("   ?,				?,				?,				");
        query.append("   ?,				?,				?				");
        query.append("   )												");

        Object[] objects = new Object[] {
                user.getCompNo()
                ,reqWorkDetailDTO.getWoReqId()
                ,reqWorkDetailDTO.getWoReqNo()
                ,reqWorkDetailDTO.getReqDesc()
                ,reqWorkDetailDTO.getReqEqLocId()
                ,reqWorkDetailDTO.getReqEquipId()
                ,reqWorkDetailDTO.getWoReqStatusId()
                ,reqWorkDetailDTO.getReqDate()
                ,reqWorkDetailDTO.getReqDeptId()
                ,reqWorkDetailDTO.getReqEmpId()
                ,reqWorkDetailDTO.getReqPhone()
                ,reqWorkDetailDTO.getReqEmail()
                ,reqWorkDetailDTO.getReqRequest()
                ,reqWorkDetailDTO.getRecDeptId()
    			,reqWorkDetailDTO.getRecWkCtrId()
    			,reqWorkDetailDTO.getRecEmpId()
    			,reqWorkDetailDTO.getReqPriorityId()
    			,reqWorkDetailDTO.getReqComDate()
        };
        rtnValue = getJdbcTemplate().update(query.toString(), objects);

        return rtnValue;
    }

    

    public int insertRadioReqDetail(ReqWorkDetailDTO reqWorkDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        query.append("INSERT INTO TARADIOINTRREQ			");
        query.append("(       comp_no						");
        query.append("        ,radiointrreq_id				");
        query.append("        ,radiointrmng_id				");
        query.append("        ,woreq_id						");
        query.append(")VALUES(								");
        query.append("        ?								");
        query.append("        ,?							");
        query.append("        ,?							");
        query.append("        ,?							");
        query.append(")										");
        
        Object[] objects = new Object[] {
                user.getCompNo()
                ,reqWorkDetailDTO.getRadiointrreqId()
                ,reqWorkDetailDTO.getRadiointrmngId()
                ,reqWorkDetailDTO.getWoReqId()
        };
        rtnValue = getJdbcTemplate().update(query.toString(), objects);

        return rtnValue;
    }
    
    @Override
    public int updateStatus(ReqWorkDetailDTO reqWorkDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TAWOREQ SET                    ");
        query.append("       woreq_status          = 'REQ'         ");
        query.append("WHERE  woreq_id           = ?         ");
        query.append("  AND  comp_no            = ?         ");

        Object[] objects = new Object[] {
                reqWorkDetailDTO.getWoReqId()
                ,user.getCompNo()
        };

        return this.getJdbcTemplate().update(query.toString(), objects);
    }

}
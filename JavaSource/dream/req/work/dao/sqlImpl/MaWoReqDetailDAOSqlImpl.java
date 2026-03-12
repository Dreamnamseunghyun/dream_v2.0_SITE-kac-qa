package dream.req.work.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.req.work.dao.MaWoReqDetailDAO;
import dream.req.work.dto.MaWoReqCommonDTO;
import dream.req.work.dto.MaWoReqDetailDTO;

/**
 * 작업요청 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @spring.bean id="maWoReqDetailDAOTarget"
 * @spring.txbn id="maWoReqDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoReqDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoReqDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoReqCommonDTO
     * @param loginUser
     * @return
     */
    public MaWoReqDetailDTO findDetail(MaWoReqCommonDTO maWoReqCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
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
        query.append("      ,(SELECT a.description              ");
        query.append("        FROM TAWKCTR a                    ");
        query.append("        WHERE a.comp_no = x.comp_no        ");
        query.append("            AND a.wkctr_id = x.rec_wkctr_id");
        query.append("            )             as recWkCtrDesc ");
        query.append("      ,x.rec_emp_id  as recEmpId          ");
        query.append("      ,(SELECT a.emp_name                 ");
        query.append("            FROM TAEMP a                  ");
        query.append("            WHERE a.comp_no = x.comp_no   ");
        query.append("            AND a.emp_id = x.rec_emp_id   ");
        query.append("            ) as recEmpName               ");
        query.append("      ,x.req_priority reqPriorityId		");
        query.append("		,dbo.SFACODE_TO_DESC(x.req_priority,'REQ_PRIORITY','SYS','','"+lang+"')	reqPriorityDesc	");
        query.append("      ,x.req_com_date reqComDate			");
        query.append("FROM TAWOREQ x							");
        query.append("WHERE 1=1									");
        query.append("    and 	x.comp_no = ?					");
        query.append("    and 	x.woreq_id = ?					");
        
        Object[] objects = new Object[] {
        		compNo
        		,maWoReqCommonDTO.getWoReqId()
    	};
        MaWoReqDetailDTO resultDTO = 
        		(MaWoReqDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MaWoReqDetailDTO()));
        
        return resultDTO;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoReqDetailDTO
     * @return
     */
    public int updateDetail(MaWoReqDetailDTO maWoReqDetailDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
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
    	query.append("WHERE  woreq_id			= ?			");
    	query.append("  AND  comp_no			= ?			");
    	
    	Object[] objects = new Object[] {
    			maWoReqDetailDTO.getReqPhone()
    			,maWoReqDetailDTO.getReqEmail()
    			,maWoReqDetailDTO.getReqEqLocId()
    			,maWoReqDetailDTO.getReqEquipId()
    			,maWoReqDetailDTO.getReqDesc()
    			,maWoReqDetailDTO.getReqRequest()
    			,maWoReqDetailDTO.getRecDeptId()
    			,maWoReqDetailDTO.getRecWkCtrId()
    			,maWoReqDetailDTO.getRecEmpId()
    			,maWoReqDetailDTO.getWoReqId()
    			,user.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertDetail(MaWoReqDetailDTO maWoReqDetailDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        
        query.append("INSERT INTO TAWOREQ								");
        query.append("  (comp_no,       woreq_id,       woreq_no,		");
        query.append("   description,   eqloc_id,       equip_id,		");
        query.append("   woreq_status,  req_date,       req_dept_id,	");
        query.append("   req_emp_id,    req_phone,      req_email,		");
        query.append("   request        ,rec_dept_id    ,rec_wkctr_id   ");
        query.append("   ,rec_emp_id                                    ");
        query.append("  )   VALUES                                      ");
        query.append("  (?,				?,				?,				");
        query.append("   ?,				?,				?,				");
        query.append("   ?,				?,				?,				");
        query.append("   ?,				?,				?,				");
        query.append("   ?,				?,				?,				");
        query.append("   ?												");
        query.append("   )												");
        
        Object[] objects = new Object[] {
                user.getCompNo()
                ,maWoReqDetailDTO.getWoReqId()
                ,maWoReqDetailDTO.getWoReqNo()
                ,maWoReqDetailDTO.getReqDesc()
                ,maWoReqDetailDTO.getReqEqLocId()
                ,maWoReqDetailDTO.getReqEquipId()
                ,maWoReqDetailDTO.getWoReqStatusId()
                ,maWoReqDetailDTO.getReqDate()
                ,maWoReqDetailDTO.getReqDeptId()
                ,maWoReqDetailDTO.getReqEmpId()
                ,maWoReqDetailDTO.getReqPhone()
                ,maWoReqDetailDTO.getReqEmail()
                ,maWoReqDetailDTO.getReqRequest()
                ,maWoReqDetailDTO.getRecDeptId()
    			,maWoReqDetailDTO.getRecWkCtrId()
    			,maWoReqDetailDTO.getRecEmpId()
        };
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    @Override
    public int updateStatus(MaWoReqDetailDTO maWoReqDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TAWOREQ SET                    ");
        query.append("       woreq_status          = 'REC'         ");
        query.append("WHERE  woreq_id           = ?         ");
        query.append("  AND  comp_no            = ?         ");

        Object[] objects = new Object[] {
                maWoReqDetailDTO.getWoReqId()
                ,user.getCompNo()
        };

        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}
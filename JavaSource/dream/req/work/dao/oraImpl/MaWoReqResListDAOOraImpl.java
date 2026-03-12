package dream.req.work.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.req.work.dao.MaWoReqResListDAO;
import dream.req.work.dto.MaWoReqCommonDTO;
import dream.req.work.dto.MaWoReqResListDTO;

/**
 * 작업요청-처리사항 - 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maWoReqResListDAOTarget"
 * @spring.txbn id="maWoReqResListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoReqResListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoReqResListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoReqCommonDTO
     * @return List
     */
    public List findList(MaWoReqCommonDTO maWoReqCommonDTO,MaWoReqResListDTO maWoReqResListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
            query.append("SELECT												");
            query.append("        ''						seqNo,				");
            query.append("        ''						isDelCheck,			");
            query.append("        x.woreqres_id				woReqResId,			");
	        query.getDate("x.res_date", "resDate,");
	        query.append("		  (SELECT a.emp_name							");
	        query.append("			FROM TAEMP a								");
	        query.append("			WHERE a.comp_no = x.comp_no					");
	        query.append("			AND a.emp_id = x.emp_id						");
	        query.append("			)||'/'||									");
	        query.append("			(SELECT a.description						");
	        query.append("			FROM TADEPT a								");
	        query.append("			WHERE a.comp_no = x.comp_no					");
	        query.append("			AND a.dept_id = x.dept_id					");
	        query.append("			)						resBy,				");
	        query.append("			wkor_id					wkorId,				");
	        query.append("		  SFACODE_TO_DESC(x.wores_status,'WORES_STATUS','SYS','','"+user.getLangId()+"') woresStatusDesc,");
            query.append("        x.response				response			");
            query.append("FROM TAWOREQRES x 									");
            query.append("WHERE 1=1												");
            query.append(this.getWhere(maWoReqCommonDTO,maWoReqResListDTO,user));
            query.append("ORDER BY  x.woreqres_id desc							");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    

    public int deleteList(String id, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("DELETE FROM TAWOREQRES               ");
        query.append("WHERE woreqres_id     = "+id+"       ");
        query.append("  AND comp_no  = '"+compNo+"'        ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;

    }
    private String getWhere(MaWoReqCommonDTO maWoReqCommonDTO,MaWoReqResListDTO maWoReqResListDTO, User user){
    	QueryBuffer query = new QueryBuffer();
    	
    	query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getAndNumKeyQuery("x.woreq_id", maWoReqCommonDTO.getWoReqId());
        
        if (!"".equals(maWoReqResListDTO.getWoReqResId()))
        {
            query.getAndQuery("x.woreqres_id", maWoReqResListDTO.getWoReqResId());
            return query.toString();
        }
        
        return query.toString();
    }
    
    public int insertEvent(MaWoReqResListDTO maWoReqResListDTO,User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAWOREQRES				");
    	query.append("	(comp_no,		woreq_id,			");
    	query.append("	 woreqres_id,	res_date,			");
    	query.append("	 wores_status,	dept_id,			");
    	query.append("	 emp_id,		response			");
    	query.append("	)	VALUES							");
    	query.append("	(?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,	 			?,		 		    ");
    	query.append("	 ?,				?					");
    	query.append("	)									");
    	
    	Object[] objects = new Object[] {
    			maWoReqResListDTO.getCompNo()
    			,maWoReqResListDTO.getEventWoreqId()
    			,maWoReqResListDTO.getWoReqResId()
    			,maWoReqResListDTO.getEventDate()
    			,"REV"
    			,user.getDeptId()
    			,user.getEmpId()
    			,maWoReqResListDTO.getEventRemark()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
}
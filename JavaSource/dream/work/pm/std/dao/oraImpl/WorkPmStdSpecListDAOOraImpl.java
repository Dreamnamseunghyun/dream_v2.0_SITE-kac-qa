package dream.work.pm.std.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.std.dao.WorkPmStdSpecListDAO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecListDTO;


/**
 * 설비제원(스펙) 목록 dao
 * @author  kim21017
 * @version $Id: WorkPmStdSpecListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workPmStdSpecListDAOTarget"
 * @spring.txbn id="workPmStdSpecListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmStdSpecListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmStdSpecListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkPmStdSpecListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmStdCommonDTO
     * @param workPmStdSpecListDTO
     * @param loginUser
     * @return List
     */
    public List findSpecList(MaStdPointCommonDTO maStdPointCommonDTO, WorkPmStdSpecListDTO workPmStdSpecListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            		");
        query.append("       ''                        seqNo,                	");
        query.append("       '' isDelCheck,                                		");
        query.append("       x.stwrk_id           equipId,            			");
        query.append("       x.stdeqspec_id       eqSpecId,            			");
        query.append("       x.categ                 categ,                		");
        query.append("       x.prompt                 prompt,                	");
        query.append("       x.response             response,            		");
        query.append("       x.uom                     uom                    	");
        query.append("FROM   TASTDEQSPEC x                                    	");
        query.append("WHERE 1=1                       	");
        query.append(this.getWhere(maStdPointCommonDTO,workPmStdSpecListDTO,loginUser));
        query.append("ORDER BY x.ord_no									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkPmStdSpecListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TASTDEQSPEC						");
    	query.append("WHERE  stdeqspec_id 		= '"+id+"'			");
    	query.append("  AND  comp_no			= '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaStdPointCommonDTO maStdPointCommonDTO, WorkPmStdSpecListDTO workPmStdSpecListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.stwrk_id", maStdPointCommonDTO.getStWrkId());
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(workPmStdSpecListDTO.getStdeqSpecId()))
        {
            query.getAndQuery("x.stdeqspec_id", workPmStdSpecListDTO.getStdeqSpecId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}
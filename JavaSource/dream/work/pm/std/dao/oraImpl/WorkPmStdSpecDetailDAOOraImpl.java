package dream.work.pm.std.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.pm.std.dao.WorkPmStdSpecDetailDAO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecDetailDTO;


/**
 * 설비제원(스펙) 상세 dao
 * @author  kim21017
 * @version $Id: WorkPmStdSpecDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workPmStdSpecDetailDAOTarget"
 * @spring.txbn id="workPmStdSpecDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmStdSpecDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmStdSpecDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkPmStdSpecDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param compNo
     * @return
     */
    public WorkPmStdSpecDetailDTO findDetail(String equipId, String eqSpecId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
        
    	query.append("SELECT                                        	");
    	query.append("       x.stwrk_id            equipId,            	");
    	query.append("       x.stdeqspec_id        stdeqSpecId,         ");
    	query.append("       x.categ            categ,                	");
    	query.append("       x.prompt            prompt,                ");
    	query.append("       x.response            response,            ");
    	query.append("       x.uom                uom,                	");
    	query.append("       x.ord_no            ordNo                	");
    	query.append("FROM   TASTDEQSPEC x                              ");
        query.append("WHERE	 x.stdeqspec_id 		= '"+eqSpecId+"'	");
        query.append("  AND  x.comp_no			= '"+compNo+"'			");
    
        WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO = 
        		(WorkPmStdSpecDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new WorkPmStdSpecDetailDTO()));
        
        return workPmStdSpecDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkPmStdSpecDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmStdSpecDetailDTO
     * @param workPmStdCommonDTO
     * @return
     */
    public int updateDetail(WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO, MaStdPointCommonDTO maStdPointCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TASTDEQSPEC SET		");
    	query.append("	categ				= ?,	");
    	query.append("	prompt				= ?,	");
    	query.append("	response			= ?,	");
    	query.append("	uom					= ?,	");
    	query.append("	ord_no				= ?		");
    	query.append("WHERE stdeqspec_id	= ?		");
    	query.append("  AND comp_no			= ?		");
    	
    	Object[] objects = new Object[] {
    			workPmStdSpecDetailDTO.getCateg(),
    			workPmStdSpecDetailDTO.getPrompt(),
    			workPmStdSpecDetailDTO.getResponse(),
    			workPmStdSpecDetailDTO.getUom(),
    			workPmStdSpecDetailDTO.getOrdNo(),
    			workPmStdSpecDetailDTO.getStdeqSpecId(),
    			maStdPointCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkPmStdSpecDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmStdSpecDetailDTO
     * @param workPmStdCommonDTO
     * @return
     */
    public int insertDetail(WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO, MaStdPointCommonDTO maStdPointCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TASTDEQSPEC			");
    	query.append("	(comp_no,		stdeqspec_id,	");
    	query.append("	 stwrk_id,		categ,			");
    	query.append("	 prompt,		response,		");
    	query.append("	 uom,			ord_no			");
    	query.append("	)	VALUES						");
    	query.append("	(?,				?,				");
    	query.append("	 ?,				?,				");
    	query.append("	 ?,				?,				");
    	query.append("	 ?,				?				");
    	query.append("	)								");
    	
    	Object[] objects = new Object[] {
    			maStdPointCommonDTO.getCompNo(),
    			workPmStdSpecDetailDTO.getStdeqSpecId(),
    			maStdPointCommonDTO.getStWrkId(),
    			workPmStdSpecDetailDTO.getCateg(),
    			workPmStdSpecDetailDTO.getPrompt(),
    			workPmStdSpecDetailDTO.getResponse(),
    			workPmStdSpecDetailDTO.getUom(),
    			workPmStdSpecDetailDTO.getOrdNo()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}
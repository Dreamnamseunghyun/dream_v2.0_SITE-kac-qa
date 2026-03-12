package enhance.kac.fins.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.fins.dao.WorkFinsExDetailDAO;
import enhance.kac.fins.dto.WorkFinsExDetailDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsExListDTO;

/**
 * 비행검사 item 상세 dao
 * @author  kim21017
 * @version $Id: WorkFinsExDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workFinsExDetailDAOTarget"
 * @spring.txbn id="workFinsExDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkFinsExDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkFinsExDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkFinsExDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsExListDTO
     * @param workFinsCommonDTO
     * @return
     */
    public WorkFinsExDetailDTO findDetail(WorkFinsExListDTO workFinsExListDTO, WorkFinsCommonDTO workFinsCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workFinsCommonDTO.getCompNo();
        
        query.append("SELECT         		");
        query.append("        y.user_name empName        		");
        query.append("        ,x.EXAMEMP_ID empId		");
        query.append("         ,(SELECT description                                                                    		");
        query.append("           FROM TADEPT                                                                        		");
        query.append("          WHERE comp_no = x.comp_no                                                            		");
        query.append("            AND dept_id = (SELECT z.dept_id FROM TAEMP z WHERE y.emp_id=z.emp_id))    deptName               		");
        query.append("         ,x.remark        		");
        query.append("         ,x.tafinsexer_id finsExerId        		");
        query.append("         ,x.finslst_id finsLstId        		");
        query.append("FROM TAFINSEXER x, TAUSER y        		");
        query.append("WHERE X.EXAMEMP_ID = y.emp_id        		");
        query.append("AND x.comp_no=y.comp_no       		");
        query.append("AND x.comp_no= y.comp_no								");
        query.append("AND x.comp_no = '"+compNo+"'						    ");
        
        query.getAndQuery("x.finslst_id", workFinsCommonDTO.getFinslstId());
        query.getAndQuery("x.tafinsexer_id", workFinsExListDTO.getFinsExId());
    
        WorkFinsExDetailDTO workFinsExDetailDTO1 = 
        		(WorkFinsExDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new WorkFinsExDetailDTO()));
        
        return workFinsExDetailDTO1;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkFinsExDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsExDetailDTO
     * @param workFinsCommonDTO
     * @return
     */
    public int updateDetail(WorkFinsExDetailDTO workFinsExDetailDTO, WorkFinsCommonDTO workFinsCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAFINSEXER SET				");
    	query.append("	examemp_id					= ?	,	");
    	query.append("	remark				     	= ?,		");
    	query.append("WHERE finslst_id 		= ?		");
    	query.append("  AND tafinsexer_id			= ? 	");
    	query.append("  AND comp_no				= ? 	");
    	
    	Object[] objects = new Object[] {
    			workFinsExDetailDTO.getEmpId()
    			,
    			
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsExDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsExDetailDTO
     * @param workFinsCommonDTO
     * @return
     */
    public int insertDetail(WorkFinsExDetailDTO workFinsExDetailDTO, WorkFinsCommonDTO workFinsCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAFINSEXER (								");
    	query.append("	comp_no,		tafinsexer_id,	    finslst_id,		");
    	query.append("	examemp_id,    remark		");
    	query.append("	)	VALUES				(							");
    	query.append("	?,				?,					?,				");
    	query.append("	?,				?									");
    	query.append("	)													");
    	
    	Object[] objects = new Object[] {
    			workFinsCommonDTO.getCompNo()
    			,workFinsExDetailDTO.getFinsExId()
    			,workFinsCommonDTO.getFinslstId()
    			,workFinsExDetailDTO.getEmpId()
    			,workFinsExDetailDTO.getRemark()
    			
    			
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
	@Override
	public void deleteGarbageLocation(WorkFinsExDetailDTO workFinsExDetailDTO,
			WorkFinsCommonDTO workFinsCommonDTO) {
		QueryBuffer query = new QueryBuffer();

		query.append("DELETE														");
		query.append("FROM  TAFINSEQLST x										");
		query.append("WHERE x.eqloc_id != ?");
		query.append("AND   x.finslst_id= ?");
		query.append("AND   x.comp_no= ?");


    	
    	Object[] objects = new Object[] {
    			workFinsCommonDTO.getEqlocId()
    			,workFinsCommonDTO.getFinslstId()
    			,workFinsCommonDTO.getCompNo()
    	};
    	getJdbcTemplate().update(query.toString(), objects);
		
	}
}
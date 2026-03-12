package enhance.kac.edu.mng.dept.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.dept.dao.EduMngDeptDetailDAO;
import enhance.kac.edu.mng.dept.dto.EduMngDeptCommonDTO;
import enhance.kac.edu.mng.dept.dto.EduMngDeptDetailDTO;

/**
 * 교육조직관리 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="eduMngDeptDetailDAOTarget"
 * @spring.txbn id="eduMngDeptDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngDeptDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduMngDeptDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngDeptCommonDTO
     * @param user
     * @return
     */
    public EduMngDeptDetailDTO findDetail(EduMngDeptCommonDTO eduMngDeptCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String compNo = user.getCompNo();
        
        query.append("SELECT								                                      ");
        query.append("        x.comp_no                                             compNo        ");
        query.append("       ,x.edudept_id                                          eduDeptId     ");
        query.append("       ,x.edudept_no                                          eduDeptNo     ");
        query.append("       ,x.description	                                        description   ");
        query.append("       ,x.p_edudept_id                                        pEduDeptId    ");
        query.append("       ,(SELECT a.description                                               ");
        query.append("       FROM TAEDUDEPT a                                                     ");
        query.append("       WHERE a.comp_no=x.comp_no                                            ");
        query.append("       AND   a.edudept_id= x.p_edudept_id)                    pEduDeptDesc  ");
        query.append("       ,x.ord_no                                              ordNo         ");
        query.append("       ,x.is_use			                                    isUse         ");
        query.append("       ,x.remark                                              remark        ");
        query.append("FROM   TAEDUDEPT x						                                  ");
        query.append("WHERE  1=1                                                                  ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.edudept_id", eduMngDeptCommonDTO.getEduDeptId());
    
        EduMngDeptDetailDTO eduMngDeptDetailDTO = 
        		(EduMngDeptDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduMngDeptDetailDTO()));
      
        return eduMngDeptDetailDTO;
    }
    
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngDeptDetailDTO
     * @return
     */
    public int insertDetail(EduMngDeptDetailDTO eduMngDeptDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("INSERT INTO TAEDUDEPT(                                                ");
    	query.append("   comp_no           ,edudept_id     ,edudept_no    ,description		");
    	query.append("	 ,p_edudept_id     ,is_use         ,ord_no        ,remark           ");
    	query.append(")VALUES(							                                    ");
    	query.append("	 ?                 ,?              ,?             ,?                ");
    	query.append("	 ,NVL(?, '0')      ,?              ,?             ,?                ");
    	query.append(")													                    ");
    	
    	Object[] objects = new Object[] {
    			eduMngDeptDetailDTO.getCompNo()
    			,eduMngDeptDetailDTO.getEduDeptId()
    			,eduMngDeptDetailDTO.getEduDeptNo()
    			,eduMngDeptDetailDTO.getDescription()
    			,eduMngDeptDetailDTO.getPeduDeptId()
    			,eduMngDeptDetailDTO.getIsUse()
    			,eduMngDeptDetailDTO.getOrdNo()
    			,eduMngDeptDetailDTO.getRemark()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	
    	
    	return rtnValue;
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngDeptDetailDTO
     * @return
     */
    public int updateDetail(EduMngDeptDetailDTO eduMngDeptDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	int rtnValue  = 0;

    	query.append("UPDATE TAEDUDEPT SET	                    ");
    	query.append("	     description    = ?	                ");
    	query.append("	    ,p_edudept_id   = NVL(?, 0)	        ");
    	query.append("	    ,is_use	        = ? 	            ");
    	query.append("	    ,ord_no         = ?		            ");
    	query.append("      ,remark         = ?                 ");
    	query.append("WHERE  comp_no        = ?	                ");
    	query.append("  AND  edudept_id     = ?	                ");
    	
    	Object[] objects = new Object[] {
    			eduMngDeptDetailDTO.getDescription()
    			,eduMngDeptDetailDTO.getPeduDeptId()
    			,eduMngDeptDetailDTO.getIsUse()
    			,eduMngDeptDetailDTO.getOrdNo()
    			,eduMngDeptDetailDTO.getRemark()
    			,eduMngDeptDetailDTO.getCompNo()
    			,eduMngDeptDetailDTO.getEduDeptId()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
        
    	
    	return rtnValue;
    }
    
    /**
     * valid deptNo
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param eduMngDeptDetailDTO
     * @return
     */
    public String validDeptNo(EduMngDeptDetailDTO eduMngDeptDetailDTO)
    {
        
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT COUNT(*)                                                   ");
        query.append("FROM   TAEDUDEPT x                                                ");
        query.append("WHERE  x.comp_no = '" + eduMngDeptDetailDTO.getCompNo() + "'      ");
        query.append("AND    x.edudept_no = '" + eduMngDeptDetailDTO.getEduDeptNo()+ "' ");
       
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    
    }
}
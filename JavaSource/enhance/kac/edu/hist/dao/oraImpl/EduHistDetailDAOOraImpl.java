package enhance.kac.edu.hist.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.hist.dao.EduHistDetailDAO;
import enhance.kac.edu.hist.dto.EduHistDetailDTO;

/**
 * 교육훈련기록 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="eduHistDetailDAOTarget"
 * @spring.txbn id="eduHistDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduHistDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduHistDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param empId
     * @return
     */
    public EduHistDetailDTO findDetail(User user, String id)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT								                    		");
        query.append("       x.emp_id                              		empId			");
        query.append("       ,x.emp_name		                    	empName	    	");
        query.append("       ,SFAIDTODESC(x.dept_id, '', 'DEPT' , ?)	deptDesc   		");
        query.append("       ,''                          				empPosiDesc		");
        query.append("       ,x.grade                       			empGradeDesc	");
        query.append("       ,''                       					hireDate		");
        query.append("       ,x.is_join                      			isJoin			");
        query.append("FROM   TAEMP x						                    		");
        query.append("WHERE  x.comp_no = ?												");
        query.append("  AND  x.emp_id  = ?												");
        
        Object[] objects = new Object[] {   
        		user.getCompNo()
        		,user.getCompNo()
        		,id
                };
    
        EduHistDetailDTO eduHistDetailDTO = 
        		(EduHistDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new EduHistDetailDTO()));
        
        return eduHistDetailDTO;
    }
}
package enhance.kac.edu.hist.dao.oraImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.hist.dao.EduHistListDAO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;

/**
 * 교육훈련기록 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduHistListDAOTarget"
 * @spring.txbn id="eduHistListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduHistListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduHistListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @return List
     * @throws IOException 
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, User user) throws IOException
    { 
        QueryBuffer query = new QueryBuffer(); 

        query.append("SELECT 														");
        query.append("		 ''                                     	isDelCheck	");
        query.append("       ,''                                     	seqNo		");
        query.append("       ,x.emp_name                           		empName  	");
        query.append("       ,SFAIDTODESC(x.dept_id, '', 'DEPT' , ?)	deptDesc   	"); 
        query.append("       ,''                             			position   	"); 
        query.append("       ,x.grade                               	empGrade   	");
        query.append("       ,x.emp_id                           		empId  		");
        query.append("FROM   TAEMP x                                        		");
        query.append("WHERE  1=1                                                	"); 
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append(this.getWhere(eduHistCommonDTO, user));
        
        Object[] objects = new Object[] {   
        		user.getCompNo()
                };
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(EduHistCommonDTO eduHistCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        if (!"".equals(eduHistCommonDTO.getEmpId()))
        {
            query.getAndQuery("x.emp_id", eduHistCommonDTO.getEmpId());
            return query.toString();
        }
        
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.emp_id AND a.comp_no='"+user.getCompNo()+"')", 
        			eduHistCommonDTO.getFilterEmpId(), eduHistCommonDTO.getFilterEmpName());
        //관리부서
        query.getDeptLevelQuery("x.dept_id", eduHistCommonDTO.getFilterDeptId(), eduHistCommonDTO.getFilterDeptDesc(), user.getCompNo());
        
        return query.toString();
    }
}
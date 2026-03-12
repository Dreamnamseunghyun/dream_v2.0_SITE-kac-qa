package enhance.kac.edu.mng.cert.dao.sqlImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.mng.cert.dao.EduMngCertListDAO;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;

/**
 * 자격증관리 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduMngCertListDAOTarget"
 * @spring.txbn id="eduMngCertListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngCertListDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduMngCertListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngCertCommonDTO
     * @return List
     * @throws IOException 
     */
    public List findList(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("SELECT 														");
        query.append("		 ''                                     	isDelCheck	");
        query.append("       ,''                                     	seqNo		");
        query.append("       ,x.emp_name                           		empName  	");
        query.append("       ,SFAIDTODESC(x.dept_id, '', 'DEPT' , ?)	deptDesc   	");
        query.append("       ,x.duty_job                       			dutyJob   	");
        query.append("       ,y.description                        				   	");
        query.append("       ,SFACODE_TO_DESC(y.eduusrcert_type,'EDUUSRCERT_TYPE','SYS','',?)    eduUsrcertType    ");
        query.append("       ,SFACODE_TO_DESC(y.eduusrcert_status,'EDUUSRCERT_STATUS','SYS','',?)    eduUsrcertStatus    ");
        query.append("       ,y.issue_date 								issueDate	");
        query.append("       ,y.ext_date 								expDate		");
        query.append("       ,y.eduusrcert_id 							eduUsrcertId");
        query.append("FROM   TAEMP x INNER JOIN TAEDUUSRCERT y                      ");
        query.append("			ON  x.comp_no = y.comp_no                           ");
        query.append("			AND x.emp_id = y.emp_id                             ");
        query.append("WHERE  1=1                                                	"); 
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append(this.getWhere(eduMngCertCommonDTO, user));
        
        Object[] objects = new Object[] {   
        		user.getCompNo()
        		,user.getLangId()
        		,user.getLangId()
                };
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduMngCertCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(EduMngCertCommonDTO eduMngCertCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        /*
        if (!"".equals(eduMngCertCommonDTO.getEduUsrcertId()))
        {
            query.getAndQuery("y.eduusrcert_id", eduMngCertCommonDTO.getEduUsrcertId());
            return query.toString();
        }
        
        // 성명 
        query.getLikeQuery("y.emp_id", eduMngCertCommonDTO.getFilterEmpId());
        // 부서 
        query.getLikeQuery("x.dept_id", eduMngCertCommonDTO.getFilterDeptId());
        // 직위
        query.getLikeQuery("x.grade", eduMngCertCommonDTO.getFilterEmpGradeDesc());
        // 직무 
        query.getLikeQuery("x.duty_job", eduMngCertCommonDTO.getFilterDutyJob());
        // 직급
        query.getLikeQuery("x.position", eduMngCertCommonDTO.getFilterEmpPosiDesc());
        // 자격증
        if(!"".equals(eduMngCertCommonDTO.getFilterCert()))
        {
        	query.append("x.educrscert_id IN (SELECT educrscert_id						");
            query.append("					  FROM 	 TAEDUCRSCERT						");
            query.append("					  WHERE  comp_no = '"+user.getCompNo()+"'	");
            query.getLikeQuery("description", eduMngCertCommonDTO.getFilterCert());
            query.append("					 )											");
        }
        */
        return query.toString();
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.mng.cert.dao.EduMngCertListDAO#findTotalCount(enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO, common.bean.User)
     */
    @Override
    public String findTotalCount(EduMngCertCommonDTO eduMngCertCommonDTO,
            User user) throws IOException
    {
        // TODO Auto-generated method stub
        return null;
    }
    
    public int deleteList(String id, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
        int rntValue=0;
        
        query.append("DELETE TAEDUUSRCERT                            ");
        query.append("WHERE  comp_no         = ?                     ");
        query.append("  AND  eduusrcert_id  = ?                      ");
        
        Object[] objects = new Object[] 
        		{ 
        		  loginUser.getCompNo()
        		 ,id
                };
        
        rntValue=this.getJdbcTemplate().update(query.toString(), getObject(objects));
        
        return rntValue;
    }
}
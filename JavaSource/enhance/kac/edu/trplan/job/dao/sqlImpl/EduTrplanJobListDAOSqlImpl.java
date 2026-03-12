package enhance.kac.edu.trplan.job.dao.sqlImpl;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobListDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;

/**
 * 직무교육훈련 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="eduTrplanJobListDAOTarget"
 * @spring.txbn id="eduTrplanJobListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanJobListDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduTrplanJobListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduTrplanJobCommonDTO
     * @return List
     * @throws IOException 
     */
    public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user) throws IOException
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 

        query.append("SELECT ''                                     isDelCheck      	");
        query.append("       ,''                                    seqNo				");
        query.append("       ,SFAIDTODESC(x.emp_id, '', 'EMP' , ?)	empName   			");
        query.append("       ,(SELECT a.description										");
        query.append("         FROM   TADEPT a INNER JOIN TAEMP b 						");
        query.append("         	  		ON a.comp_no = b.comp_no						");
        query.append("         	  		AND a.dept_id = b.dept_id						");
        query.append("         WHERE  b.comp_no = ?										");
        query.append("         AND    b.emp_id = x.emp_id)			deptDesc			");
        query.append("       ,y.description                          					"); 
        query.append("       ,SFACODE_TO_DESC(x.educrslst_type, 'EDUCRSLST_TYPE', 'SYS', ?, ?) eduCrslstTypeDesc	");
        query.append("       ,z.description                         eduUsrschedDesc		"); 
        query.append("       ,SFACODE_TO_DESC(z.eduusrsched_status, 'EDUUSRSCHED_STATUS', 'SYS', ?, ?)   eduUsrschedStatusDesc  "); 
        query.append("       ,z.start_date                          startDate     		");
        query.append("       ,z.end_date                           	endDate  			");
        query.append("       ,x.eduusrplan_id                       eduUsrplanId  		");
        query.append("FROM   TAEDUUSRPLAN x INNER JOIN TAEDUCRSLST y            		");
        query.append("			ON x.comp_no = y.comp_no           						");
        query.append("			AND x.educrslst_id = y.educrslst_id             		");
        query.append("   	 LEFT OUTER JOIN TAEDUUSRSCHED z            				");
        query.append("			ON x.comp_no = z.comp_no           						");
        query.append("			AND x.eduusrplan_id = z.eduusrplan_id             		");
        query.append("WHERE  1=1                                                		");
        query.append("AND 	 x.educrslst_type = 'M'										");
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.append(this.getWhere(eduTrplanJobCommonDTO, user));
        query.append("ORDER by x.eduusrplan_id                                       		");
        
        Object[] objects = new Object[] {   
        		user.getCompNo()
        		,user.getCompNo()
        		,user.getCompNo()
        		,user.getLangId()
        		,user.getCompNo()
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
     * @param eduTrplanJobCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        if (!"".equals(eduTrplanJobCommonDTO.getEduSpecialId()))
        {
            query.getAndQuery("x.eduusrplan_id", eduTrplanJobCommonDTO.getEduSpecialId());
            return query.toString();
        }
        
        // 성명 
        query.getLikeQuery("x.emp_id", eduTrplanJobCommonDTO.getFilterEmpId());
        
        // 부서
        if(!"".equals(eduTrplanJobCommonDTO.getFilterDeptId()))
        {
        	query.append("	AND x.emp_id IN (SELECT emp_id 													");
        	query.append("					 FROM 	TAEMP 													");
        	query.append("					 WHERE 	comp_no = '"+user.getCompNo()+"'						");
        	query.append("					 AND 	dept_id = '"+eduTrplanJobCommonDTO.getFilterDeptId()+"	");
        }
        
        // 교육과정명
        query.getLikeQuery("x.educrslst_id", eduTrplanJobCommonDTO.getFilterEduCrslstId());
        // 일정상태
//        query.getLikeQuery("z.eduusrsched_status", eduTrplanJobCommonDTO.getFilterEduUsrSchedStatusId());
        
        return query.toString();
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.trplan.job.dao.EduTrplanJobListDAO#findTotalCount(enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO, common.bean.User)
     */
    @Override
    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO,
            User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
}
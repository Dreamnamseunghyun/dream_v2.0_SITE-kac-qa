package enhance.kac.edu.mng.cert.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.mng.cert.dao.EduMngCertDetailDAO;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO;

/**
 * 자격증관리 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="eduMngCertDetailDAOTarget"
 * @spring.txbn id="eduMngCertDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngCertDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduMngCertDetailDAO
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
    public EduMngCertDetailDTO findDetail(EduMngCertCommonDTO eduMngCertCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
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
                };
    
        EduMngCertDetailDTO eduMngCertDetailDTO = 
        		(EduMngCertDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new EduMngCertDetailDTO()));
        
        return eduMngCertDetailDTO;
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.mng.cert.dao.EduMngCertDetailDAO#updateIssue(enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO, enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO, java.lang.String, common.bean.User)
     */
    @Override
    public int updateIssue(EduMngCertCommonDTO eduMngCertCommonDTO,
            EduMngCertDetailDTO eduMngCertDetailDTO, User user)
            throws Exception
    {
        // TODO Auto-generated method stub
        return 0;
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.mng.cert.dao.EduMngCertDetailDAO#updateStop(enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO, enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO, java.lang.String, common.bean.User)
     */
    @Override
    public int updateStop(EduMngCertCommonDTO eduMngCertCommonDTO,
            EduMngCertDetailDTO eduMngCertDetailDTO, User user)
            throws Exception
    {
        // TODO Auto-generated method stub
        return 0;
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.mng.cert.dao.EduMngCertDetailDAO#updateCancel(enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO, enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO, java.lang.String, common.bean.User)
     */
    @Override
    public int updateCancel(EduMngCertCommonDTO eduMngCertCommonDTO,
            EduMngCertDetailDTO eduMngCertDetailDTO, User user)
            throws Exception
    {
        // TODO Auto-generated method stub
        return 0;
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.mng.cert.dao.EduMngCertDetailDAO#updateExpiry(enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO, enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO, java.lang.String, common.bean.User)
     */
    @Override
    public int updateExpiry(EduMngCertCommonDTO eduMngCertCommonDTO,
            EduMngCertDetailDTO eduMngCertDetailDTO, User user)
            throws Exception
    {
        // TODO Auto-generated method stub
        return 0;
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.mng.cert.dao.EduMngCertDetailDAO#eduUsrcertHistInput(enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO, enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO, common.bean.User)
     */
    @Override
    public int eduUsrcertHistInput(EduMngCertCommonDTO eduMngCertCommonDTO,
            EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception
    {
        // TODO Auto-generated method stub
        return 0;
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.mng.cert.dao.EduMngCertDetailDAO#insertDetail(enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO, enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO, common.bean.User)
     */
    @Override
    public int insertDetail(EduMngCertCommonDTO eduMngCertCommonDTO,
            EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception
    {
        // TODO Auto-generated method stub
        return 0;
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.mng.cert.dao.EduMngCertDetailDAO#updateDetail(enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO, enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO, common.bean.User)
     */
    @Override
    public int updateDetail(EduMngCertCommonDTO eduMngCertCommonDTO,
            EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception
    {
        // TODO Auto-generated method stub
        return 0;
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.mng.cert.dao.EduMngCertDetailDAO#updateSerialId(enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO, enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO, common.bean.User)
     */
    @Override
    public int updateSerialId(EduMngCertCommonDTO eduMngCertCommonDTO,
            EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception
    {
        // TODO Auto-generated method stub
        return 0;
    }
}

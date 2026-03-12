package enhance.kac.edu.work.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.work.dao.EduUserWorkDailyDetailDAO;
import enhance.kac.edu.work.dto.EduUserWorkDailyCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDailyDetailDTO;

/**
 * 개인별근무표일정 상세 DAOOraImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduUserWorkDailyDetailDAOTarget"
 * @spring.txbn id="eduUserWorkDailyDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduUserWorkDailyDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduUserWorkDailyDetailDAO
{
    public EduUserWorkDailyDetailDTO findDetail(EduUserWorkDailyCommonDTO eduUserWorkDailyCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      x.work_date               AS workDate       ");
        query.append("      ,SFACODE_TO_DESC(x.work_type,'WORK_TIME_TYPE','SYS','','"+user.getLangId()+"')  AS workTypeDesc       ");
        query.append("      ,x.work_time              AS workTime       ");
        query.append("      ,x.work_type              AS workType       ");
        query.append("      ,x.emp_id                 AS empId          ");
        query.append("      ,x.worktable_id           AS workTableId    ");
        query.append("FROM  TADAILYWORKTABLE x                          ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.worktable_id", eduUserWorkDailyCommonDTO.getWorkTableId());
        query.getAndQuery("x.emp_id", eduUserWorkDailyCommonDTO.getEmpId());
        query.getAndQuery("x.work_date", eduUserWorkDailyCommonDTO.getWorkDate());
        
        EduUserWorkDailyDetailDTO eduUserWorkDailyDetailDTO = 
        		(EduUserWorkDailyDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduUserWorkDailyDetailDTO()));
        
        return eduUserWorkDailyDetailDTO;
    }
    
    public int updateDetail(EduUserWorkDailyDetailDTO eduUserWorkDailyDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                          ");
        query.append("      TADAILYWORKTABLE          ");
        query.append("SET                             ");
        query.append("      work_time       = ?       ");
        query.append("      ,work_type      = ?       ");
        query.append("WHERE 1=1                       ");
        query.append("AND   comp_no         = ?       ");
        query.append("AND   work_date       = ?       ");
        query.append("AND   emp_id          = ?       ");
        query.append("AND   worktable_id    = ?       ");
        
        Object[] objects = new Object[] {
                eduUserWorkDailyDetailDTO.getWorkTime()
                ,eduUserWorkDailyDetailDTO.getWorkType()
                ,compNo
                ,eduUserWorkDailyDetailDTO.getWorkDate()
                ,eduUserWorkDailyDetailDTO.getEmpId()
                ,eduUserWorkDailyDetailDTO.getWorkTableId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int updateEqDetail(EduUserWorkDailyDetailDTO eduUserWorkDailyDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                          ");
        query.append("      TADAILYEQTYPETABLE        ");
        query.append("SET                             ");
        query.append("      work_time       = ?       ");
        query.append("WHERE 1=1                       ");
        query.append("AND   comp_no         = ?       ");
        query.append("AND   work_date       = ?       ");
        query.append("AND   emp_id          = ?       ");
        query.append("AND   worktable_id    = ?       ");
        
        Object[] objects = new Object[] {
                eduUserWorkDailyDetailDTO.getWorkTime()
                ,compNo
                ,eduUserWorkDailyDetailDTO.getWorkDate()
                ,eduUserWorkDailyDetailDTO.getEmpId()
                ,eduUserWorkDailyDetailDTO.getWorkTableId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}
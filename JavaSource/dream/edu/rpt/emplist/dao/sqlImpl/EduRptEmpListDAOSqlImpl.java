package dream.edu.rpt.emplist.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;

import dream.edu.rpt.emplist.dao.EduRptEmpListDAO;
import dream.edu.rpt.emplist.dto.EduRptEmpCommonDTO;

/**
 * 자격증분류 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="eduRptEmpListDAOTarget"
 * @spring.txbn id="eduRptEmpListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduRptEmpListDAOSqlImpl extends BaseJdbcDaoSupportOra implements EduRptEmpListDAO
{
	/**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     *
     * @param eduRptEmpCommonDTO
     * @return List
     */
    public List findList(EduRptEmpCommonDTO eduRptEmpCommonDTO    ,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = eduRptEmpCommonDTO.getCompNo();

        query.append("SELECT		");
        query.append("       '' seqNo,		");
        query.append("       '' isDelCheck,		");
        query.append("       x.edu_no eduNo,		");
        query.append("       x.edu_name eduName,		");
        query.append("       dbo.SFACODE_TO_DESC(x.edu_type, 'EDU_TYPE', 'SYS', x.comp_no,'"+user.getLangId()+"') eduType,		");
        query.append("       x.edu_agency eduAgency,		");
        query.append("       x.is_use isUse,		");
        query.append("       x.description description,		");
        query.append("       x.comp_no compNo,		");
        query.append("       x.edulist_id eduListId		");
        query.append("FROM TAEDULIST x		");
        query.append("  WHERE x.comp_no = '"+compNo+"'                            ");
        query.append(this.getWhere(eduRptEmpCommonDTO, user));
        query.append("ORDER BY x.edulist_id                                   ");

        return getJdbcTemplate().queryForList(query.toString());
    }


    /**
     * Filter 조건
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     *
     * @param eduRptEmpCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(EduRptEmpCommonDTO eduRptEmpCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();


        //상태
        query.getCodeLikeQuery("c.course_type", "dbo.SFACODE_TO_DESC(c.course_type, 'EDU_TYPE', 'SYS', c.comp_no,'"+user.getLangId()+"')", 
                eduRptEmpCommonDTO.getFilterEduType(), eduRptEmpCommonDTO.getFilterEduTypeDesc());

        query.getLikeQuery("c.description", eduRptEmpCommonDTO.getFilterEduName());
        return query.toString();
    }


}
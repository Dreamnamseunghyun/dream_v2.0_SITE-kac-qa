package enhance.kac.edu.cert.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.cert.dao.EduCertDetailDAO;
import enhance.kac.edu.cert.dto.EduCertCommonDTO;
import enhance.kac.edu.cert.dto.EduCertDetailDTO;

/**
 * 자격증마스터 상세 DAOOraImpl
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @spring.bean id="eduCertDetailDAOTarget"
 * @spring.txbn id="eduCertDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCertDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduCertDetailDAO
{
    public EduCertDetailDTO findDetail(EduCertCommonDTO eduCertCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      x.educert_no              AS eduCertNo      ");
        query.append("      ,x.description            AS eduCertDesc    ");
        query.append("      ,x.cert_eq_parent         AS certEqParent   ");
        query.append("      ,x.cert_eq_num            AS certEqNum      ");
        query.append("      ,x.cert_eq_desc           AS certEqDesc     ");
        query.append("      ,x.validity_year          AS validityYear   ");
        query.append("      ,x.validity_time          AS validityTime   ");
        query.append("      ,x.issue_auth             AS issueAuth      ");
        query.append("      ,x.remark                 AS remark         ");
        query.append("      ,x.print_desc             AS printDesc      ");
        query.append("      ,x.educert_id             AS eduCertId      ");
        query.append("FROM  TAEDUCERT x                                 ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.educert_id", eduCertCommonDTO.getEduCertId());
        
        EduCertDetailDTO eduCertDetailDTO = 
        		(EduCertDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduCertDetailDTO()));
        
        return eduCertDetailDTO;
    }
    
    public int insertDetail(EduCertDetailDTO eduCertDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
    	String compNo = loginUser.getCompNo();
        Object[] objects = null;
        
        query.append("INSERT INTO TAEDUCERT (   ");
        query.append("    comp_no               ");
        query.append("    ,educert_id           ");
        query.append("    ,description          ");
        query.append("    ,validity_year        ");
        query.append("    ,validity_time        ");
        query.append("    ,issue_auth           ");
        query.append("    ,remark               ");
        query.append("    ,educert_no           ");
        query.append("    ,print_desc           ");
        query.append("    ,cert_eq_desc         ");
        query.append("    ,cert_eq_num          ");
        query.append("    ,cert_eq_parent       ");
        query.append(") VALUES (                ");
        query.append("    ?                     ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append(")                         ");

        objects = new Object[] {
                compNo
                ,eduCertDetailDTO.getEduCertId()
                ,eduCertDetailDTO.getEduCertDesc()
                ,eduCertDetailDTO.getValidityYear()
                ,eduCertDetailDTO.getValidityTime()
                ,eduCertDetailDTO.getIssueAuth()
                ,eduCertDetailDTO.getRemark()
                ,eduCertDetailDTO.getEduCertNo()
                ,eduCertDetailDTO.getPrintDesc()
                ,eduCertDetailDTO.getCertEqDesc()
                ,eduCertDetailDTO.getCertEqNum()
                ,eduCertDetailDTO.getCertEqParent()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduCertDetailDTO eduCertDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                        ");
        query.append("      TAEDUCERT               ");
        query.append("SET                           ");
        query.append("      description     = ?     ");
        query.append("      ,validity_year  = ?     ");
        query.append("      ,validity_time  = ?     ");
        query.append("      ,issue_auth     = ?     ");
        query.append("      ,remark         = ?     ");
        query.append("      ,educert_no     = ?     ");
        query.append("      ,print_desc     = ?     ");
        query.append("      ,cert_eq_desc   = ?     ");
        query.append("      ,cert_eq_num    = ?     ");
        query.append("      ,cert_eq_parent = ?     ");
        query.append("WHERE 1=1                     ");
        query.append("AND   comp_no         = ?     ");
        query.append("AND   educert_id      = ?     ");
        
        Object[] objects = new Object[] {
                eduCertDetailDTO.getEduCertDesc()
                ,eduCertDetailDTO.getValidityYear()
                ,eduCertDetailDTO.getValidityTime()
                ,eduCertDetailDTO.getIssueAuth()
                ,eduCertDetailDTO.getRemark()
                ,eduCertDetailDTO.getEduCertNo()
                ,eduCertDetailDTO.getPrintDesc()
                ,eduCertDetailDTO.getCertEqDesc()
                ,eduCertDetailDTO.getCertEqNum()
                ,eduCertDetailDTO.getCertEqParent()
                ,compNo
                ,eduCertDetailDTO.getEduCertId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}
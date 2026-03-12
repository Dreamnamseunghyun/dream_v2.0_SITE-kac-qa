package enhance.kac.edu.mng.tch.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.tch.dao.EduMngTchDetailDAO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchDetailDTO;

/**
 * 교관관리 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduMngTchDetailDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduMngTchDetailDAOTarget"
 * @spring.txbn id="eduMngTchDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngTchDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduMngTchDetailDAO
{
    public EduMngTchDetailDTO findDetail(EduMngTchCommonDTO eduMngTchCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        
        query.append("SELECT                                        ");
        query.append("      (SELECT                                 ");
        query.append("             a.description                    ");
        query.append("       FROM  TADEPT a                         ");
        query.append("       WHERE 1=1                              ");
        query.append("       AND   a.comp_no = y.comp_no            ");
        query.append("       AND   a.dept_id = y.dept_id            ");
        query.append("      )                         AS deptDesc   ");
        query.append("      ,y.emp_name               AS empName    ");
        query.append("      ,y.grade                  AS grade      ");
        query.append("      ,y.position               AS position   ");
        query.append("      ,y.occ_affil              AS occAffil   ");
        query.append("      ,y.occ_group              AS occGroup   ");
        query.append("      ,(SELECT                                ");
        query.append("              a.educert_no                    ");
        query.append("        FROM  TAEDUCERT a                     ");
        query.append("        WHERE 1=1                             ");
        query.append("        AND   a.comp_no = x.comp_no           ");
        query.append("        AND   a.educert_id = x.educert_id     ");
        query.append("      )                         AS eduCertNo  ");
        query.append("      ,(SELECT                                ");
        query.append("              a.description                   ");
        query.append("        FROM  TAEDUCERT a                     ");
        query.append("        WHERE 1=1                             ");
        query.append("        AND   a.comp_no = x.comp_no           ");
        query.append("        AND   a.educert_id = x.educert_id     ");
        query.append("      )                         AS eduCertDesc");
        query.append("      ,x.is_use                 AS isUse      ");
        query.append("      ,x.educert_id             AS eduCertId  ");
        query.append("      ,x.career                 AS career     ");
        query.append("      ,x.edu_comp               AS eduComp    ");
        query.append("      ,x.tch_edu_cert           AS tchEduCert ");
        query.append("      ,SFACODE_TO_DESC(x.tch_type,'TCH_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')  AS tchTypeDesc ");
        
        query.append("      ,(SELECT                                    ");
        query.append("              a.edueqtype_no                      ");
        query.append("        FROM  TAEDUEQTYPE a                       ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   a.comp_no = x.comp_no               ");
        query.append("        AND   a.edueqtype_id = x.edueqtype_id     ");
        query.append("      )                         AS eduEqTypeNo    ");
        query.append("      ,(SELECT                                    ");
        query.append("              a.description                       ");
        query.append("        FROM  TAEDUEQTYPE a                       ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   a.comp_no = x.comp_no               ");
        query.append("        AND   a.edueqtype_id = x.edueqtype_id     ");
        query.append("      )                         AS eduEqTypeDesc  ");
        query.append("      ,(SELECT                                    ");
        query.append("              a.print_desc                        ");
        query.append("        FROM  TAEDUEQTYPE a                       ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   a.comp_no = x.comp_no               ");
        query.append("        AND   a.edueqtype_id = x.edueqtype_id     ");
        query.append("      )                         AS eduEqTypePrintDesc  ");
        query.append("      ,x.edueqtype_id           AS eduEqTypeId    ");
        
        query.append("      ,x.remark                 AS remark     ");
        query.append("      ,x.tch_type               AS tchType    ");
        query.append("      ,x.emp_id                 AS empId      ");
        query.append("      ,x.edutch_id              AS eduTchId   ");
        query.append("FROM  TAEDUTCH x                              ");
        query.append("      ,TAEMP y                                ");
        query.append("WHERE 1=1                                     ");
        query.append("AND   x.comp_no = y.comp_no                   ");
        query.append("AND   x.emp_id = y.emp_id                     ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.edutch_id", eduMngTchCommonDTO.getEduTchId());
   
        EduMngTchDetailDTO eduMngTchDetailDTO = 
        		(EduMngTchDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduMngTchDetailDTO()));
        
        return eduMngTchDetailDTO;
    }

    public int insertDetail(EduMngTchDetailDTO eduMngTchDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo= loginUser.getCompNo();
        
        query.append("INSERT INTO TAEDUTCH (    ");
        query.append("    comp_no               ");
        query.append("    ,edutch_id            ");
        query.append("    ,emp_id               ");
        query.append("    ,is_use               ");
        query.append("    ,REMARK               ");
        query.append("    ,educert_id           ");
        query.append("    ,career               ");
        query.append("    ,edu_comp             ");
        query.append("    ,tch_edu_cert         ");
        query.append("    ,tch_type             ");
        query.append("    ,edueqtype_id         ");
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
        query.append(")                         ");

        Object[] objects = new Object[] {
                compNo
                ,eduMngTchDetailDTO.getEduTchId()
                ,eduMngTchDetailDTO.getEmpId()
                ,eduMngTchDetailDTO.getIsUse()
                ,eduMngTchDetailDTO.getRemark()
                ,eduMngTchDetailDTO.getEduCertId()
                ,eduMngTchDetailDTO.getCareer()
                ,eduMngTchDetailDTO.getEduComp()
                ,eduMngTchDetailDTO.getTchEduCert()
                ,eduMngTchDetailDTO.getTchType()
                ,eduMngTchDetailDTO.getEduEqTypeId()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduMngTchDetailDTO eduMngTchDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();

        query.append("UPDATE                ");
        query.append("      TAEDUTCH        ");
        query.append("SET                   ");
        query.append("      is_use     = ?  ");
        query.append("      ,REMARK    = ?  ");
        query.append("      ,educert_id    = ?  ");
        query.append("      ,career        = ?  ");
        query.append("      ,edu_comp      = ?  ");
        query.append("      ,tch_edu_cert  = ?  ");
        query.append("      ,tch_type  = ?  ");
        query.append("      ,edueqtype_id  = ?  ");
        query.append("WHERE 1=1             ");
        query.append("AND   comp_no    = ?  ");
        query.append("AND   emp_id     = ?  ");
        query.append("AND   edutch_id  = ?  ");
        
        Object[] objects = new Object[] {
                eduMngTchDetailDTO.getIsUse()
                ,eduMngTchDetailDTO.getRemark()
                ,eduMngTchDetailDTO.getEduCertId()
                ,eduMngTchDetailDTO.getCareer()
                ,eduMngTchDetailDTO.getEduComp()
                ,eduMngTchDetailDTO.getTchEduCert()
                ,eduMngTchDetailDTO.getTchType()
                ,eduMngTchDetailDTO.getEduEqTypeId()
                ,compNo
                ,eduMngTchDetailDTO.getEmpId()
                ,eduMngTchDetailDTO.getEduTchId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}

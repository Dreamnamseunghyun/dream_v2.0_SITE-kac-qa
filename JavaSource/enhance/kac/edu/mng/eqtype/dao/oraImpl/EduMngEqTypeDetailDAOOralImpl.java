package enhance.kac.edu.mng.eqtype.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.eqtype.dao.EduMngEqTypeDetailDAO;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeCommonDTO;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeDetailDTO;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduMngEqTypeDetailDAOTarget"
 * @spring.txbn id="eduMngEqTypeDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngEqTypeDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduMngEqTypeDetailDAO
{
    public EduMngEqTypeDetailDTO findDetail(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      x.edueqtype_no            AS eduEqTypeNo    ");
        query.append("      ,x.description            AS eduEqTypeDesc  ");
        query.append("      ,x.is_use                 AS isUse          ");
        query.append("      ,x.remark                 AS remark         ");
        query.append("      ,x.print_desc             AS printDesc      ");
        query.append("      ,x.edueqtype_id           AS eduEqTypeId    ");
        query.append("FROM  TAEDUEQTYPE x                               ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.edueqtype_id", eduMngEqTypeCommonDTO.getEduEqTypeId());
        
        EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO = 
        		(EduMngEqTypeDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduMngEqTypeDetailDTO()));
        
        return eduMngEqTypeDetailDTO;
    }
    
    public int insertDetail(EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        
        query.append("INSERT INTO TAEDUEQTYPE ( ");
        query.append("        comp_no           ");
        query.append("        ,edueqtype_no     ");
        query.append("        ,description      ");
        query.append("        ,is_use           ");
        query.append("        ,remark           ");
        query.append("        ,edueqtype_id     ");
        query.append("        ,print_desc       ");
        query.append(")VALUES(                  ");
        query.append("        ?                 ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append(")                         ");

        objects = new Object[] {
                compNo
                ,eduMngEqTypeDetailDTO.getEduEqTypeNo()
                ,eduMngEqTypeDetailDTO.getEduEqTypeDesc()
                ,eduMngEqTypeDetailDTO.getIsUse()
                ,eduMngEqTypeDetailDTO.getRemark()
                ,eduMngEqTypeDetailDTO.getEduEqTypeId()
                ,eduMngEqTypeDetailDTO.getPrintDesc()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                    ");
        query.append("      TAEDUEQTYPE         ");
        query.append("SET                       ");
        query.append("      description  =   ?  ");
        query.append("      ,is_use      =   ?  ");
        query.append("      ,remark      =   ?  ");
        query.append("      ,print_desc  =   ?  ");
        query.append("WHERE 1=1                 ");
        query.append("AND   comp_no      =   ?  ");
        query.append("AND   edueqtype_id =   ?  ");

        Object[] objects = new Object[] {
                eduMngEqTypeDetailDTO.getEduEqTypeDesc()
                ,eduMngEqTypeDetailDTO.getIsUse()
                ,eduMngEqTypeDetailDTO.getRemark()
                ,eduMngEqTypeDetailDTO.getPrintDesc()
                ,compNo
                ,eduMngEqTypeDetailDTO.getEduEqTypeId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}

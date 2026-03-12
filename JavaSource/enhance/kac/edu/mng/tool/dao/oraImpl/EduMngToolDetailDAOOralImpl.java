package enhance.kac.edu.mng.tool.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.tool.dao.EduMngToolDetailDAO;
import enhance.kac.edu.mng.tool.dto.EduMngToolCommonDTO;
import enhance.kac.edu.mng.tool.dto.EduMngToolDetailDTO;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="eduMngToolDetailDAOTarget"
 * @spring.txbn id="eduMngToolDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngToolDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduMngToolDetailDAO
{
    public EduMngToolDetailDTO findDetail(EduMngToolCommonDTO eduMngToolCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      x.description             AS toolDesc       ");
        query.append("      ,SFACODE_TO_DESC(x.tool_type,'EDU_TOOL','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    AS toolTypeDesc ");
        query.append("      ,x.airport                AS airport        ");
        query.append("      ,x.remark                 AS remark         ");
        query.append("      ,x.tool_type              AS toolType       ");
        query.append("      ,x.edutool_id             AS eduToolId      ");
        query.append("FROM  TAEDUTOOL x                                 ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.edutool_id", eduMngToolCommonDTO.getEduToolId());
        
        EduMngToolDetailDTO eduMngToolDetailDTO = 
        		(EduMngToolDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduMngToolDetailDTO()));
        
        return eduMngToolDetailDTO;
    }
    
    public int insertDetail(EduMngToolDetailDTO eduMngToolDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        Object[] objects = null;
        
        query.append("INSERT INTO TAEDUTOOL (   ");
        query.append("        comp_no           ");
        query.append("        ,description      ");
        query.append("        ,tool_type        ");
        query.append("        ,airport          ");
        query.append("        ,remark           ");
        query.append("        ,edutool_id       ");
        query.append(")VALUES(                  ");
        query.append("        ?                 ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append("        ,?                ");
        query.append(")                         ");

        objects = new Object[] {
                compNo
                ,eduMngToolDetailDTO.getToolDesc()
                ,eduMngToolDetailDTO.getToolType()
                ,eduMngToolDetailDTO.getAirport()
                ,eduMngToolDetailDTO.getRemark()
                ,eduMngToolDetailDTO.getEduToolId()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduMngToolDetailDTO eduMngToolDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                  ");
        query.append("      TAEDUTOOL         ");
        query.append("SET                     ");
        query.append("      description =   ? ");
        query.append("      ,tool_type  =   ? ");
        query.append("      ,airport    =   ? ");
        query.append("      ,remark     =   ? ");
        query.append("WHERE 1=1               ");
        query.append("AND   comp_no     =   ? ");
        query.append("AND   edutool_id  =   ? ");

        Object[] objects = new Object[] {
                eduMngToolDetailDTO.getToolDesc()
                ,eduMngToolDetailDTO.getToolType()
                ,eduMngToolDetailDTO.getAirport()
                ,eduMngToolDetailDTO.getRemark()
                ,compNo
                ,eduMngToolDetailDTO.getEduToolId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}

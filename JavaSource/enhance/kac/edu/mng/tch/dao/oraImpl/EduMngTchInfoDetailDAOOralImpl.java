package enhance.kac.edu.mng.tch.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.mng.tch.dao.EduMngTchInfoDetailDAO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoDetailDTO;

/**
 * 교관관리 - 상세 dao
 * @author hyosung
 * @version $Id: EduMngTchInfoDetailDAOImpl.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="eduMngTchInfoDetailDAOTarget"
 * @spring.txbn id="eduMngTchInfoDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduMngTchInfoDetailDAOOralImpl extends BaseJdbcDaoSupportOra implements EduMngTchInfoDetailDAO
{
    public EduMngTchInfoDetailDTO findDetail(EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=user.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("      x.description             AS eduTchHistDesc ");
        query.append("      ,(SELECT                                    ");
        query.append("              a.full_desc                         ");
        query.append("        FROM  TAEQCTG a                           ");
        query.append("        WHERE 1=1                                 ");
        query.append("        AND   a.comp_no = x.comp_no               ");
        query.append("        AND   a.eqctg_id = x.eqctg_id             ");
        query.append("      )                         AS eqCtgDesc      ");
        query.append("      ,x.start_date             AS startDate      ");
        query.append("      ,x.end_date               AS endDate        ");
        query.append("      ,x.remark                 AS remark         ");
        query.append("      ,x.eqctg_id               AS eqCtgId        ");
        query.append("      ,x.edutch_id              AS eduTchId       ");
        query.append("      ,x.edutchhist_id          AS eduTchHistId   ");
        query.append("FROM  TAEDUTCHHIST x                              ");
        query.append("WHERE 1=1                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.edutchhist_id", eduMngTchInfoCommonDTO.getEduTchHistId());
  
        EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO = 
        		(EduMngTchInfoDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduMngTchInfoDetailDTO()));
        
        return eduMngTchInfoDetailDTO;
    }
    
    public int insertDetail(EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo= loginUser.getCompNo();
        
        query.append("INSERT INTO TAEDUTCHHIST (    ");
        query.append("    comp_no                   ");
        query.append("    ,edutchhist_id            ");
        query.append("    ,edutch_id                ");
        query.append("    ,eqctg_id                 ");
        query.append("    ,start_date               ");
        query.append("    ,end_date                 ");
        query.append("    ,description              ");
        query.append("    ,REMARK                   ");
        query.append(") VALUES (                    ");
        query.append("    ?                         ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append("    ,?                        ");
        query.append(")                             ");

        Object[] objects = new Object[] {
                compNo
                ,eduMngTchInfoDetailDTO.getEduTchHistId()
                ,eduMngTchInfoDetailDTO.getEduTchId()
                ,eduMngTchInfoDetailDTO.getEqCtgId()
                ,eduMngTchInfoDetailDTO.getStartDate()
                ,eduMngTchInfoDetailDTO.getEndDate()
                ,eduMngTchInfoDetailDTO.getEduTchHistDesc()
                ,eduMngTchInfoDetailDTO.getRemark()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=loginUser.getCompNo();
        
        query.append("UPDATE                    ");
        query.append("      TAEDUTCHHIST        ");
        query.append("SET                       ");
        query.append("      description   = ?   ");
        query.append("      ,REMARK       = ?   ");
        query.append("WHERE 1=1                 ");
        query.append("AND   comp_no       = ?   ");
        query.append("AND   edutchhist_id = ?   ");

        Object[] objects = new Object[] {
               eduMngTchInfoDetailDTO.getEduTchHistDesc()
               ,eduMngTchInfoDetailDTO.getRemark()
               ,compNo
               ,eduMngTchInfoDetailDTO.getEduTchHistId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}

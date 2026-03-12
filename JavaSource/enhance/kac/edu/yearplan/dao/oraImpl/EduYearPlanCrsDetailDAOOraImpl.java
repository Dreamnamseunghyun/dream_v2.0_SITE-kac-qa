package enhance.kac.edu.yearplan.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.edu.yearplan.dao.EduYearPlanCrsDetailDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsListDTO;

/**
 * 교육훈련계획 리스트 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="eduYearPlanCrsDetailDAOTarget"
 * @spring.txbn id="eduYearPlanCrsDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduYearPlanCrsDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduYearPlanCrsDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param eduYearPlanCommonDTO
     * @param loginUser
     * @return
     */
    public EduYearPlanCrsDetailDTO findDetail(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanCrsListDTO eduYearPlanCrsListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        String compNo=  loginUser.getCompNo();
        
        query.append(" SELECT                   ");
        query.append("        x.eduyearplancrs_id eduCrsId      ");
        query.append("        ,x.educrslst_id crsId     ");
        query.append("        ,y.description crsDesc        ");
        //query.append("        ,y.educrslst_type eduCrsType      ");
        query.append("        ,SFACODE_TO_DESC(y.educrslst_type,'EDUCRSLST_TYPE','SYS','','"+loginUser.getLangId()+"') eduCrsTypeDesc  ");
        //query.append("        ,y.educrslst_type eduCrsTypeDesc      ");
        query.append("        ,x.start_date startDate       ");
        query.append("        ,x.end_date endDate       ");
        query.append("        ,x.duration duration      ");
        query.append("        ,x.remark remark                  ");
        query.append("        ,x.eduyearplan_id  eduId                                  ");
        query.append(" FROM TAEDUYEARPLANCRS x, TAEDUCRSLST y               ");
        query.append(" WHERE x.educrslst_id=y.educrslst_id              ");
        query.append(" AND x.comp_no=y.comp_no              ");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.eduyearplan_id", eduYearPlanCommonDTO.getEduId());
        query.getAndQuery("x.eduyearplancrs_id", eduYearPlanCrsListDTO.getEduCrsId());
    
        EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO = 
        		(EduYearPlanCrsDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduYearPlanCrsDetailDTO()));
        
        return eduYearPlanCrsDetailDTO;
    }
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanCrsDetailDTO
     * @return
     */
    public int insertDetail(EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO, EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEDUYEARPLANCRS                         ");
    	query.append("    (comp_no,           eduyearplancrs_id,           ");
    	query.append("     eduyearplan_id,    educrslst_id,                ");
    	query.append("     start_date,        end_date,                    ");
    	query.append("     duration,          remark                       ");
    	query.append("    )    VALUES                                      ");
    	query.append("    (?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?,                            ");
    	query.append("     ?,                ?                             ");
    	query.append("    )                                                ");
    	
    	Object[] objects = new Object[] {
    			loginUser.getCompNo()
    			,eduYearPlanCrsDetailDTO.getEduCrsId()
    			,eduYearPlanCommonDTO.getEduId()
    			,eduYearPlanCrsDetailDTO.getCrsId()
    			,eduYearPlanCrsDetailDTO.getStartDate()
    			,eduYearPlanCrsDetailDTO.getEndDate()
    			,eduYearPlanCrsDetailDTO.getDuration()
    			,eduYearPlanCrsDetailDTO.getRemark()
    			

    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanCrsDetailDTO
     * @return
     */
    public int updateDetail(EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO,EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;

    	query.append("UPDATE TAEDUYEARPLANCRS  SET  ");
    	query.append("    educrslst_id   = ?,  ");
    	query.append("    start_date     = ?,  ");
    	query.append("    end_date       = ?,  ");
    	query.append("    duration       = ?,  ");
    	query.append("    remark         = ?  ");
    	query.append("WHERE eduyearplancrs_id= ?   ");
    	query.append("  AND comp_no       = ?   ");
    	
    	objects = new Object[] {
    			eduYearPlanCrsDetailDTO.getCrsId()
    			,eduYearPlanCrsDetailDTO.getStartDate()
    			,eduYearPlanCrsDetailDTO.getEndDate()
    			,eduYearPlanCrsDetailDTO.getDuration()
    			,eduYearPlanCrsDetailDTO.getRemark()
    			,eduYearPlanCrsDetailDTO.getEduCrsId()
    	        ,loginUser.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}
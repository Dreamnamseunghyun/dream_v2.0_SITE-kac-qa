package dream.part.stk.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.stk.dao.LovChargListDAO;
import dream.part.stk.dto.LovChargListDTO;

/**
 * 배치번호LOV - LOV dao
 * @author  hyosung
 * @version LovChargListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="lovChargListDAOTarget"
 * @spring.txbn id="lovChargListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovChargListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovChargListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovChargListDTO
     * @return List
     */
    public List findList(LovChargListDTO lovChargListDTO, User user,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        
        query.append("SELECT                                                          ");
        query.append("         x.comp_no                                              ");
        query.append("        ,x.charg                                    as Zdisplay ");
        query.append("        ,X.part_id                                              ");
        query.append("        ,x.wcode_id                                             ");
        query.append("        ,y.part_no partNo                                       ");
        query.append("        ,y.description partDesc                                 ");
        query.append("       ,(SELECT                                               ");
        query.append("               pt.description                                 ");
        query.append("         FROM  TAPARTS pt                                     ");
        query.append("         WHERE 1=1                                            ");
        query.append("         AND   pt.comp_no = y.comp_no                         ");
        query.append("         AND   pt.part_id = y.p_part_id                       ");
        query.append("       )              AS parentPart                            ");
        query.append("        ,x.part_grade partGrade                                 ");
        query.append("        ,(SELECT 												  ");
        query.append("              nvl((select aa.key_name 						  ");
        query.append("              from talang aa									  ");
        query.append("              where  lang = '"+user.getLangId()+"'			  ");
        query.append("                  and x.key_type = aa.key_type				  ");
        query.append("                  and x.key_no = aa.key_no), description) as description	");
        query.append("        FROM TACDSYSD x										  ");
        query.append("        WHERE x.CDSYSD_NO = x.part_grade						  ");
        query.append("             AND x.list_type='PART_GRADE') partGradeDesc		  ");
        query.append("        ,z.wname  description                                   ");
        query.append("        ,x.charg                                    charg       ");
        query.append("        ,x.charg                                    chargDesc   ");
        query.append("        ,x.stock_qty                                stockQty    ");
        query.append("        ,x.rec_date                                 recDate     ");
        query.append("FROM TAPTSTOCK x INNER JOIN TAPARTS y ON x.comp_no = y.comp_no AND x.part_id = y.part_id     	");
        query.append("     INNER JOIN TAWAREHOUSE z ON x.wcode_id = z.wcode_id AND x.comp_no = z.comp_no  			");
        query.append("WHERE 1=1                                                       ");

        query.getAndQuery("x.comp_no", conditionMap);
        query.getAndQuery("x.part_id", conditionMap);
        query.getAndQuery("x.wcode_id", conditionMap);
        query.getAndQuery("y.part_no", conditionMap);
        
        query.getLikeQuery("x.charg", lovChargListDTO.getCharg());
        query.getLikeQuery("y.full_desc", lovChargListDTO.getPartDesc());
        query.getCodeLikeQuery("x.part_id", "y.part_no", lovChargListDTO.getPartId(), lovChargListDTO.getPartNo());
        query.getCodeLikeQuery("x.wcode_id", "z.wname", lovChargListDTO.getWcodeId(), lovChargListDTO.getWcodeDesc());
        
        query.append("ORDER BY x.rec_date DESC, y.part_no, x.wcode_id                             ");
       
        return getJdbcTemplate().queryForList(query.toString(lovChargListDTO.getIsLoadMaxCount(), lovChargListDTO.getFirstRow()));
//        return getJdbcTemplate().queryForList(query.toString());
    }

	@Override
	public String findTotalCount(LovChargListDTO lovChargListDTO, User loginUser, Map<String, String> conditionMap) {
		QueryBuffer query = new QueryBuffer();
        String compNo = loginUser.getCompNo();
        
        
        query.append("SELECT                                                          ");
        query.append("       COUNT(1)                                           	  ");
        query.append("FROM TAPTSTOCK x                                                ");
        query.append("WHERE 1=1                                                       ");

        query.getAndQuery("x.comp_no", conditionMap);
        query.getAndQuery("x.part_id", conditionMap);
        query.getAndQuery("x.wcode_id", conditionMap);
        
        query.getAndQuery("x.charg", lovChargListDTO.getCharg());
        
       
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}

}
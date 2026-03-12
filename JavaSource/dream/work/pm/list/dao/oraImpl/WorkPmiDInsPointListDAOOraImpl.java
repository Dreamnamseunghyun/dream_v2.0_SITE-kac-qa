package dream.work.pm.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.WorkPmiDInsPointListDAO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;

/**
 * WorkPmiDInsPoint Page - List DAO implements
 * @author youngjoo38
 * @version $Id: WorkPmiDInsPointListDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiDInsPointListDAOTarget"
 * @spring.txbn id="workPmiDInsPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiDInsPointListDAOOraImpl  extends BaseJdbcDaoSupportOra implements WorkPmiDInsPointListDAO
{

    /**
     * grid find
     * @author  youngjoo38
     * @version $Id: workPmiDInsPointListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return List
     */
    public List findList(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("  ''                          seqNo           ");
        query.append("  ,''                         isDelCheck      ");
        query.append("  , x.pm_point_id             pmPointId       ");
        query.append("  , x.pm_id                   pmId            ");
        query.append("  , x.step_num                stepNum         ");
        query.append("  , x.eqasmb_id               eqAsmbId        ");
        query.append("  , CASE WHEN x.eqasmb_id IS NULL             ");
        query.append("         THEN x.eqasmb_desc                   ");
        query.append("         ELSE (SELECT a.description           ");
        query.append("               FROM TAEQASMB a                ");
        query.append("               WHERE a.comp_no = x.comp_no    ");
        query.append("               AND a.eqasmb_id = x.eqasmb_id) ");
        query.append("         END                  eqAsmbDesc      ");
        query.append("  , x.check_point             checkPoint      ");
        query.append("  , x.check_method            checkMethod     ");
        query.append("  , x.fit_basis               fitBasis        ");
        query.append("  , x.check_type              checkTypeId     ");
        query.append("  , (SELECT SFACODE_TO_DESC(x.check_type, 'CHECK_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') FROM DUAL)        checkTypeDesc      ");
        query.append("  , (SELECT SFACODE_TO_DESC(y.pm_point_rslt_status, 'PM_POINT_RSLT_STATUS', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') FROM DUAL)	AS pmPointRsltStatusDesc	");
        query.append("  , y.pm_point_rslt_status    pmPointRsltStatus ");
        query.append("  , y.pm_point_rslt_status    pmPointRsltStatusId ");
        query.append("  , CASE WHEN NVL(y.result_value_dp,0)>0      						");
        query.append("         THEN TO_CHAR( y.result_value, 'FM9999999990.' || RPAD('0', y.result_value_dp, '0') )          ");
        query.append("         ELSE TO_CHAR(y.result_value)         						");
        query.append("     END                   						rsltResultValue       ");
        query.append("  , x.last_result_value		lastResultValue	");
        query.append("  , CASE          ");
        query.append("        WHEN y.pmsched_status = 'C' THEN          ");
        query.append("            CASE          ");
        query.append("                WHEN NVL(y.result_value_dp,0) > 0 THEN            ");
        query.append("                    TO_CHAR( y.result_value           ");
        query.append("                        , 'FM9999999990.' || RPAD('0', y.result_value_dp, '0') )          ");
        query.append("                ELSE TO_CHAR(y.result_value)          ");
        query.append("                END           ");
        query.append("        ELSE          ");
        query.append("            CASE          ");
        query.append("                WHEN y.result_value IS NOT NULL THEN          ");
        query.append("                    CASE          ");
        query.append("                        WHEN NVL(y.result_value_dp,0) > 0 THEN            ");
        query.append("                            TO_CHAR( y.result_value           ");
        query.append("                                , 'FM9999999990.' || RPAD('0', y.result_value_dp, '0') )          ");
        query.append("                        ELSE TO_CHAR(y.result_value)          ");
        query.append("                        END           ");
        query.append("                ELSE          ");
        query.append("                    CASE          ");
        query.append("                        WHEN NVL(x.last_result_value_dp,0) > 0 THEN           ");
        query.append("                            TO_CHAR( x.last_result_value          ");
        query.append("                                , 'FM9999999990.' || RPAD('0', x.last_result_value_dp, '0') )         ");
        query.append("                        ELSE TO_CHAR(x.last_result_value)         ");
        query.append("                        END           ");
        query.append("                END           ");
        query.append("    END AS resultValue            ");
        query.append("  , y.result_value_dp                 resultValueDp                   ");
        query.append("  , CASE WHEN NVL(x.check_min_dp,0)>0      							");
        query.append("         THEN TO_CHAR( x.check_min, 'FM9999999990.' || RPAD('0', x.check_min_dp, '0') )          ");
        query.append("         ELSE TO_CHAR(x.check_min)         							");
        query.append("     END                   						checkMin        	");
        query.append("  , CASE WHEN NVL(x.check_basis_val_dp,0)>0      						");
        query.append("         THEN TO_CHAR( x.check_basis_val, 'FM9999999990.' || RPAD('0', x.check_basis_val_dp, '0') )          ");
        query.append("         ELSE TO_CHAR(x.check_basis_val)         						");
        query.append("     END                   						checkBasisVal       ");
        query.append("  , CASE WHEN NVL(x.check_max_dp,0)>0      							");
        query.append("         THEN TO_CHAR( x.check_max, 'FM9999999990.' || RPAD('0', x.check_max_dp, '0') )          ");
        query.append("         ELSE TO_CHAR(x.check_max)         							");
        query.append("     END                   						checkMax        	");
        query.append("  , x.uom                     uom             ");
        query.append("  , x.is_active               isActive        ");
        query.append("  , y.remark               	remark	        ");
        query.append("  , y.pminsdpoint_id          pmInsDPointId   ");
        query.append("FROM TAPMPOINT x JOIN TAPMINSDPOINT y     	");
        query.append("ON  x.comp_no = y.comp_no      		        ");
        query.append("AND x.pm_point_id = y.pm_point_id      		");
        query.append(this.getWhere(workPmiDInsCommonDTO, user));
        query.getOrderByQuery("x.step_num", workPmiDInsCommonDTO.getOrderBy(), workPmiDInsCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workPmiDInsCommonDTO.getIsLoadMaxCount(), workPmiDInsCommonDTO.getFirstRow()));
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        query.append("WHERE  1=1 ");
        query.getAndQuery("x.comp_no", user.getCompNo());

        if (!"".equals(workPmiDInsCommonDTO.getPmInsDPointId()))
        {
            query.getAndQuery("y.pminsdpoint_id", workPmiDInsCommonDTO.getPmInsDPointId());
        }

        query.getAndQuery("y.pminsdlist_id", workPmiDInsCommonDTO.getPmInsDListId());
        
        return query.toString();
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: workPmiDInsPointListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAPMINSDPOINT   ");
        query.append("WHERE pminsdpoint_id = ?   ");
        query.append("  AND comp_no = ?       ");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public String findTotalCount(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                ");
        query.append("       COUNT(1)                       ");
        query.append("FROM TAPMPOINT x JOIN TAPMINSDPOINT y ");
        query.append("ON  x.comp_no = y.comp_no      		");
        query.append("AND x.pm_point_id = y.pm_point_id     ");
        query.append(this.getWhere(workPmiDInsCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }    
}

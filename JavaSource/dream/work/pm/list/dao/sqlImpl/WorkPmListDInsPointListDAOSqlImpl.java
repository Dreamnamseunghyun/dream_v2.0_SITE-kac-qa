package dream.work.pm.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.work.pm.list.dao.WorkPmListDInsPointListDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * WorkPmListDInsPoint Page - List DAO implements
 * @author youngjoo38
 * @version $Id: WorkPmListDInsPointListDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmListDInsPointListDAOTarget"
 * @spring.txbn id="workPmListDInsPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmListDInsPointListDAOSqlImpl  extends BaseJdbcDaoSupportOra implements WorkPmListDInsPointListDAO
{

    /**
     * grid find
     * @author  youngjoo38
     * @version $Id: workPmListDInsPointListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmListDInsPointListDTO
     * @return List
     */
    public List findList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                                    ");
        query.append("      ''                                              seqNo               ");
        query.append("      , ''                                            isDelCheck          ");
        query.append("      , x.step_num                                    stepNum             ");
        query.append("      , CASE WHEN x.eqasmb_id IS NULL                                     ");
        query.append("           THEN x.eqasmb_desc                                             ");
        query.append("           ELSE (SELECT description                                       ");
        query.append("                   FROM TAEQASMB                                          ");
        query.append("                  WHERE comp_no = x.comp_no                               ");
        query.append("                    AND eqasmb_id = x.eqasmb_id)                          ");
        query.append("           END                                        eqAsmbDesc          ");
        query.append("      , x.check_point                                 CHECKPOINT          ");
        query.append("      , x.check_method                                checkMethod         ");
        query.append("      , x.fit_basis                                   fitBasis            ");
        query.append("      , SFACODE_TO_DESC(x.check_type,'CHECK_TYPE','SYS','','"+user.getLangId()+"')   checkTypeDesc   ");
        query.append("      , x.check_min                                   checkMin            ");
        query.append("      , x.check_basis_val                             checkBasisVal       ");
        query.append("      , x.check_max                                   checkMax            ");
        query.append("      , x.uom                                         uom                 ");
        query.append("      , x.is_active                                   isActive            ");
        query.append("      , x.pmequip_id                                  pmEquipId           ");
        query.append("      , x.remark                                      remark              ");
        query.append("      , x.pm_point_id                                 pmPointId           ");
        query.append("FROM TAPMPOINT x                                                          ");
        query.append("WHERE 1=1                                                                 ");
        query.append(this.getWhere(maPmMstrCommonDTO, user));
                
        query.getOrderByQuery("x.step_num", maPmMstrCommonDTO.getOrderBy(), maPmMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maPmMstrCommonDTO.getIsLoadMaxCount(), maPmMstrCommonDTO.getFirstRow()));
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param workPmListDInsPointListDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPmMstrCommonDTO maPmMstrCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndNumKeyQuery("x.pm_id", maPmMstrCommonDTO.getPmId());
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.pm_point_id", maPmMstrCommonDTO.getPmPointId());
        if (!"".equals(maPmMstrCommonDTO.getPmEquipId()))
        {
            query.getAndNumKeyQuery("x.pmequip_id", maPmMstrCommonDTO.getPmEquipId());
            return query.toString();
        }
        
        return query.toString();
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: workPmListDInsPointListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmListDInsPointListDTO
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TAPMPOINT   ");
        query.append("WHERE pm_point_id = ?   ");
        query.append("  AND comp_no = ?       ");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public String findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User user) {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM   TAPMPOINT x                                        ");
        query.append("WHERE  1=1                                                ");
        query.append(this.getWhere(maPmMstrCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

	@Override
	public int inputList(MaPmMstrCommonDTO maPmMstrCommonDTO, String multiKey) {
		// TODO Auto-generated method stub
		return 0;
	}

    /* (non-Javadoc)
     * @see dream.work.pm.list.dao.WorkPmListDInsPointListDAO#inputFinfoList(dream.work.pm.list.dto.MaPmMstrCommonDTO, java.lang.String)
     */
    @Override
    public int inputFinfoList(MaPmMstrCommonDTO maPmMstrCommonDTO,
            String string)
    {
        // TODO Auto-generated method stub
        return 0;
    }    
}

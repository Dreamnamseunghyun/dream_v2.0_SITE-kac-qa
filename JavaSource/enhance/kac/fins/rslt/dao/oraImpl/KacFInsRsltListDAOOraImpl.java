package enhance.kac.fins.rslt.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.fins.rslt.dao.KacFInsRsltListDAO;
import enhance.kac.fins.rslt.dto.KacFInsRsltCommonDTO;
import enhance.kac.fins.rslt.dto.KacFInsRsltListDTO;

/**
 * 비행검사결과 - 목록 dao
 * @author  gnhan
 * @version $Id: KacFInsRsltListDAO.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 * @spring.bean id="kacFInsRsltListDAOTarget"
 * @spring.txbn id="kacFInsRsltListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacFInsRsltListDAOOraImpl extends BaseJdbcDaoSupportOra implements KacFInsRsltListDAO
{

    public String getColumns(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                                                                                             ");     
        query.append("    x.comp_no                                                                                                 compNo               ");
        query.append("    ,x.flyinsdtl_id                                                                                           flyinsdtlId          ");
        query.append("    ,SFACODE_TO_DESC(x.flyins_point, y.flyins_type, 'USR', '"+user.getCompNo()+"', '"+user.getLangId()+"')    flyinsPointDesc      ");
        query.append(" ,(select remark from tacdusrd a where x.comp_no = a.comp_no and x.flyins_point = a.cdusrd_no )               flyinsPointRemark    ");
        query.append("    ,x.TX1                                                                                                    tx1                  ");
        query.append("    ,x.TX2                                                                                                    tx2                  ");
        
        return query.toString();
    }
    
    public String getTables(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("FROM tzflyinsdtl x                       ");
        query.append("INNER JOIN tzflyinshdr y on 1=1          ");
        query.append("  AND x.comp_no = y.comp_no              ");
        query.append("  AND x.flyinshdr_id = y.flyinshdr_id    ");
        
        return query.toString();
    }
    
    public String getWhere(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("WHERE  1=1    ");
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        
        if (!CommonUtil.isNullCheck(kacFInsRsltCommonDTO.getFlyinsdtlId()))
        {
            query.getAndQuery("x.flyinsdtl_id", kacFInsRsltCommonDTO.getFlyinsdtlId());
            return query.toString();
        }
        
        query.getAndQuery("x.flyinshdr_id", kacFInsRsltCommonDTO.getFlyinshdrId());
        
        return query.toString();
    }
    
    public String getOrderBy(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.getOrderByQuery("x.flyins_point ASC",  kacFInsRsltCommonDTO.getOrderBy(), kacFInsRsltCommonDTO.getDirection());
        
        return query.toString();
    }
    
    
    @Override
    public List findList(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user)
    { 
        QueryBuffer query = new QueryBuffer();

        query.append(getColumns(kacFInsRsltCommonDTO, user));
        query.append(getTables(kacFInsRsltCommonDTO, user));
        query.append(this.getWhere(kacFInsRsltCommonDTO, user));
        query.append(getOrderBy(kacFInsRsltCommonDTO, user));

        return getJdbcTemplate().queryForList(query.toString(kacFInsRsltCommonDTO.getIsLoadMaxCount(), kacFInsRsltCommonDTO.getFirstRow()));
    }
    
    @Override
    public String findTotalCount(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                    ");
        query.append("       COUNT(1)           ");
        query.append(getTables(kacFInsRsltCommonDTO, user));
        query.append(this.getWhere(kacFInsRsltCommonDTO, user));

        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }

    @Override
    public int updateDetail(KacFInsRsltListDTO kacFInsRsltListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("UPDATE TZFLYINSDTL SET     ");
        query.append("      TX1           = ?    ");
        query.append("      ,TX2          = ?    ");
        query.append("WHERE comp_no       = ?    ");
        query.append("AND FLYINSDTL_ID    = ?    ");
        
        Object[] objects = new Object[] {
                  kacFInsRsltListDTO.getTx1()
                  ,kacFInsRsltListDTO.getTx2()
                  ,user.getCompNo()
                  ,kacFInsRsltListDTO.getFlyinsdtlId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
}
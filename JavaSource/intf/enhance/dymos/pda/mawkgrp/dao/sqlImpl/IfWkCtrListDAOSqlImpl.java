package intf.enhance.dymos.pda.mawkgrp.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.pda.mawkgrp.dao.IfWkCtrListDAO;
import intf.enhance.dymos.pda.mawkgrp.dto.IfWkCtrCommonDTO;

/**
 * 보전부서 - 목록 dao
 * @author
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="ifWkCtrListDAOTarget"
 * @spring.txbn id="ifWkCtrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfWkCtrListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfWkCtrListDAO
{
    /**
     * grid find
     * @author
     * @version $Id: $
     * @since   1.0
     *
     * @param map
     * @return List
     */
    public List findWkCtrList(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("select                                       ");
        query.append("    a.comp_no           as compNo            ");
        query.append("    ,a.wkctr_no         as wkCtrNo           ");
        query.append("    ,a.description      as wkCtrName         ");
        query.append("    ,(select aa.wkctr_no                     ");
        query.append("      from tawkctr aa                        ");
        query.append("      where a.comp_no = aa.comp_no                       ");
        query.append("          and a.p_wkctr_id = aa.wkctr_id)  as pWkCtrNo   ");
        query.append("from tawkctr a                                           ");
        query.append("where 1=1                                                ");
        query.getStringEqualQuery("a.comp_no", String.valueOf(map.get("compNo")));
        query.getStringEqualQuery("a.is_use", "Y");

        return getJdbcTemplate().queryForList(query.toString());
    }

    
}
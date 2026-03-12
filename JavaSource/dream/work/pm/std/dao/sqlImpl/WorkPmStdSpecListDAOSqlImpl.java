package dream.work.pm.std.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import dream.work.pm.std.dao.WorkPmStdSpecListDAO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecListDTO;

/**
 * 설비제원(스펙) 목록 dao
 * @author  kim21017
 * @version $Id: MaEqMstrSpecListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workPmStdSpecListDAOTarget"
 * @spring.txbn id="workPmStdSpecListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmStdSpecListDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkPmStdSpecListDAO
{
    @Override
    public List findSpecList(MaStdPointCommonDTO maStdPointCommonDTO,
            WorkPmStdSpecListDTO workPmStdSpecListDTO, User loginUser)
    {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int deleteSpecList(String id, String compNo)
    {
        // TODO Auto-generated method stub
        return 0;
    }
}
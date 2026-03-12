package dream.work.pm.std.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import dream.work.pm.std.dao.WorkPmStdSpecDetailDAO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.WorkPmStdSpecDetailDTO;

/**
 * 설비제원(스펙) 상세 dao
 * @author  kim21017
 * @version $Id: MaEqMstrSpecDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workPmStdSpecDetailDAOTarget"
 * @spring.txbn id="workPmStdSpecDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmStdSpecDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkPmStdSpecDetailDAO
{
    @Override
    public WorkPmStdSpecDetailDTO findDetail(String equipId, String eqSpecId,
            String compNo)
    {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int updateDetail(WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO,
            MaStdPointCommonDTO maStdPointCommonDTO)
    {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int insertDetail(WorkPmStdSpecDetailDTO workPmStdSpecDetailDTO,
            MaStdPointCommonDTO maStdPointCommonDTO)
    {
        // TODO Auto-generated method stub
        return 0;
    }
}
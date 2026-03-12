package enhance.kac.rpt.rins.edit.kacrptrinsedit.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;


public interface KacRptRinsEditListDAO extends BaseJdbcDaoSupportIntf
{

    public List findList(RptRinsEditDTO rptRinsEditDTO, User user);
    
    public String findTotalCount(RptRinsEditDTO rptRinsEditDTO, User user);

    public int deleteList(String id, String compNo);

    public RptRinsEditDTO findDetail(RptRinsEditDTO rptRinsEditDTO, User user);

    public int updateDetail(RptRinsEditDTO rptRinsEditDTO, User user);
    
    public String checkPoint(RptRinsEditDTO rptRinsEditDTO, User user);
    
    public int confirmDetail(RptRinsEditDTO rptRinsEditDTO, User user);

}
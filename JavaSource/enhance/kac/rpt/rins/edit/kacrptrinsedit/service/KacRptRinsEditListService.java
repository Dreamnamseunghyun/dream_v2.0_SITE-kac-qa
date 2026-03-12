package enhance.kac.rpt.rins.edit.kacrptrinsedit.service;

import java.util.List;

import common.bean.User;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;


public interface KacRptRinsEditListService
{     

    public List findList(RptRinsEditDTO rptRinsEditDTO, User user);
    
    public String findTotalCount(RptRinsEditDTO rptRinsEditDTO,User user);

    public int deleteList(String[] deleteRows, String compNo) throws Exception;

    public RptRinsEditDTO findDetail(RptRinsEditDTO rptRinsEditDTO, User user);

    public int updateDetail(RptRinsEditDTO findDetailDTO, User user);

    public String checkPoint(RptRinsEditDTO rptRinsEditDTO,User user) throws Exception;
    
    public int confirmDetail(RptRinsEditDTO findDetailDTO, User user);    
}

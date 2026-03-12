package dream.mgr.mngpt.dao;

import java.util.List;

import common.bean.User;
import dream.mgr.mngpt.dto.MgrMngPtCommonDTO;

public interface MgrMngPtListDAO
{
    public List findOriList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User user);
    public List findCopyList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User user);
    
    public int moveDataList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser);
    public int deleteDataList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser);
    public void dropTableList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser);
}

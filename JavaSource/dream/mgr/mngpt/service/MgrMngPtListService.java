package dream.mgr.mngpt.service;

import java.util.List;

import common.bean.User;
import dream.mgr.mngpt.dto.MgrMngPtCommonDTO;

public interface MgrMngPtListService
{     
    public List findOriList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User user) throws Exception;
    public List findCopyList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User user) throws Exception;

    public int moveDataList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser) throws Exception;
    public int deleteDataList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser) throws Exception;
    public void dropTableList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser) throws Exception;
}

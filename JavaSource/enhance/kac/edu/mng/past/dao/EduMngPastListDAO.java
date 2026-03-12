package enhance.kac.edu.mng.past.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.past.dto.EduMngPastCommonDTO;

public interface EduMngPastListDAO
{
    public List findList(EduMngPastCommonDTO eduMngPastCommonDTO, User user);
    public String findTotalCount(EduMngPastCommonDTO eduMngPastCommonDTO, User user);
    
    public int deleteList(String id,String compNo);
}

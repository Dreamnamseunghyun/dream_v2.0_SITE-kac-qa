package enhance.kac.edu.mng.tool.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.tool.dto.EduMngToolCommonDTO;

public interface EduMngToolListDAO
{
    public List findList(EduMngToolCommonDTO eduMngToolCommonDTO, User user);
    public String findTotalCount(EduMngToolCommonDTO eduMngToolCommonDTO, User user);
    
    public int deleteList(String id,String compNo);
}

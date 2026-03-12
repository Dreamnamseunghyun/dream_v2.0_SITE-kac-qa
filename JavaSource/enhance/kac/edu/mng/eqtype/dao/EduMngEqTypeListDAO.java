package enhance.kac.edu.mng.eqtype.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeCommonDTO;

public interface EduMngEqTypeListDAO
{
    public List findList(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO, User user);
    public String findTotalCount(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO, User user);
    
    public int deleteList(String id,String compNo);
}

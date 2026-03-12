package enhance.kac.edu.mng.tch.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;

/**
 * 교관관리 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduMngTchListDAO
{
    public List findList(EduMngTchCommonDTO eduMngTchCommonDTO, User user);
    public String findTotalCount(EduMngTchCommonDTO eduMngTchCommonDTO, User user);
    
    public int deleteList(String id, String compNo);
}

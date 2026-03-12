package enhance.kac.edu.mng.tch.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoCommonDTO;

/**
 * 교관관리 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduMngTchInfoListDAO
{
    public List findList(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO, User user);
    public String findTotalCount(EduMngTchCommonDTO eduMngTchCommonDTO, EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO, User user);

    public int deleteList(String id,String compNo);
}

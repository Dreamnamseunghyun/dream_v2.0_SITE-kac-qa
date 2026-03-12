package enhance.kac.edu.treval.job.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;

/**
 * 직무교육훈련실기 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduTrevalJobListDAO
{
    public List findList(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, User user);
    public String findTotalCount(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, User user);
    
    public int deleteList(String id,String compNo);
}

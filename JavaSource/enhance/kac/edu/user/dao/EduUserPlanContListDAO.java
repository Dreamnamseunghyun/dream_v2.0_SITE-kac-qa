package enhance.kac.edu.user.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.user.dto.EduUserPlanCommonDTO;

/**
 * 개인별훈련교과목 목록 DAO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduUserPlanContListDAO
{
    public List findList(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user);
    public String findTotalCount(EduUserPlanCommonDTO eduUserPlanCommonDTO, User user);
    
    public int deleteList(String id,String compNo);
}
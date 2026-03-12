package enhance.kac.edu.work.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;

/**
 * 개인별근무표일정 목록 DAO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduUserWorkDailyListDAO
{
    public List findList(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user);
    public String findTotalCount(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user);
}
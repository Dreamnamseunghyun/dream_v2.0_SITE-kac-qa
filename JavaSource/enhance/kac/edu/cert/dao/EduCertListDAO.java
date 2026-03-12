package enhance.kac.edu.cert.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.cert.dto.EduCertCommonDTO;

/**
 * 자격증마스터 목록 DAO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduCertListDAO
{
    public List findList(EduCertCommonDTO eduCertCommonDTO, User user);
    public String findTotalCount(EduCertCommonDTO eduCertCommonDTO, User user);
    
    public int deleteList(String id,String compNo);
}
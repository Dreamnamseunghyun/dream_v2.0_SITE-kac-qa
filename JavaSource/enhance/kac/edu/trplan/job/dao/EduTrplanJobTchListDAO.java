package enhance.kac.edu.trplan.job.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchListDTO;

/**
 * 직무교육훈련 교관  dao
 * @author  kim21017
 * @version $Id: EduTrplanJobTchListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface EduTrplanJobTchListDAO extends BaseJdbcDaoSupportIntf
{
    public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobTchListDTO eduTrplanJobTchListDTO, User loginUser);
    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobTchListDTO eduTrplanJobTchListDTO, User loginUser);
    public int deleteList(String id, String compNo);
}

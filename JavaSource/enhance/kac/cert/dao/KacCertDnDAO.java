package enhance.kac.cert.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.cert.dto.KacCertDnDTO;


/**
 * 자격인증훈련고시 DAO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 */
public interface KacCertDnDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacCertDnDTO
     * @return List
     */
    public List findList(KacCertDnDTO kacCertDnDTO, User user);
 
    public String findTotalCount(KacCertDnDTO kacCertDnDTO, User user) throws Exception;

    public int deleteList(String id, User user) throws Exception;
    
    public int insertDetail(KacCertDnDTO kacCertDnDTO, User user) throws Exception;

    public int updateDetail(KacCertDnDTO kacCertDnDTO, User user) throws Exception;

}
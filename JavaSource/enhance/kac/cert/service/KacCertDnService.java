package enhance.kac.cert.service;

import java.util.List;

import common.bean.User;
import enhance.kac.cert.dto.KacCertDnDTO;


/**
 * 자격인증훈련고시 service
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 */
public interface KacCertDnService
{     
    public List findList(KacCertDnDTO kacCertDnDTO, User user);    
    
    public String findTotalCount(KacCertDnDTO kacCertDnDTO, User user) throws Exception;

    public int deleteList(String[] deleteRows, User user) throws Exception;
    
    public KacCertDnDTO findDetail(KacCertDnDTO kacCertDnDTO, User user);

    public int insertDetail(KacCertDnDTO kacCertDnDTO, User user) throws Exception;
    
    public int updateDetail(KacCertDnDTO kacCertDnDTO, User user) throws Exception;

    public String valCheck(KacCertDnDTO kacCertDnDTO, User user) throws Exception;
}

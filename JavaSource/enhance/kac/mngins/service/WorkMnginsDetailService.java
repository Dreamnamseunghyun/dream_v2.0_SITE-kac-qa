package enhance.kac.mngins.service;

import common.bean.User;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsDetailDTO;

/**
 * 관리검사 - 상세 service
 * 
 * @author kim21017
 * @version $Id: WorkMnginsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface WorkMnginsDetailService
{    

    public WorkMnginsDetailDTO findDetail(WorkMnginsCommonDTO workMnginsCommonDTO,User user)throws Exception;

    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(WorkMnginsDetailDTO workMnginsDetailDTO) throws Exception;
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMnginsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkMnginsDetailDTO workMnginsDetailDTO) throws Exception;
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: WorkMnginsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     * @throws Exception
     */
    public int confirmDetail(WorkMnginsDetailDTO workMnginsDetailDTO, User user) throws Exception;
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: WorkMnginsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     * @throws Exception
     */
    public int createDetail(WorkMnginsDetailDTO workMnginsDetailDTO, User user) throws Exception;
    /**
     * detail check
     * @author kim21017
     * @version $Id: WorkMnginsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     * @throws Exception
     */
    public String checkDetail(WorkMnginsDetailDTO workMnginsDetailDTO) throws Exception;
}

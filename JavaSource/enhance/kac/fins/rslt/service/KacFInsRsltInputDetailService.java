package enhance.kac.fins.rslt.service;

import common.bean.User;
import enhance.kac.fins.rslt.dto.KacFInsRsltCommonDTO;
import enhance.kac.fins.rslt.dto.KacFInsRsltInputDetailDTO;

/**
 * 비행검사결과입력 - 상세 service
 * @author  gnhan
 * @version $Id: KacFInsRsltInputDetailService.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 */
public interface KacFInsRsltInputDetailService
{     
    public KacFInsRsltInputDetailDTO findDetail(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user)throws Exception;

    public int insertDetail(KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO, User user) throws Exception;
    
    public int updateDetail(KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO, User user) throws Exception;
}

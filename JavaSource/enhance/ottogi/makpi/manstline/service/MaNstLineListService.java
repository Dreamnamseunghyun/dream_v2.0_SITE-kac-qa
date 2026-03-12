package enhance.ottogi.makpi.manstline.service;

import java.util.List;

import enhance.ottogi.makpi.manstline.dto.MaNstLineListDTO;

/**
 * 무정지현황 service
 * @author  kim21017
 * @version $Id: MaNstLineListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaNstLineListService
{

    /**
     * 무정지 달성라인 조회
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maNstLineListDTO
     * @return
     */
    List findGoalList(MaNstLineListDTO maNstLineListDTO);

    /**
     * 일자별가동현황 조회
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maNstLineListDTO
     * @return
     */
    List findDayList(MaNstLineListDTO maNstLineListDTO);

    /**
     * 무정지현황(과별누계) 조회
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maNstLineListDTO
     * @return
     */
    List findSumList(MaNstLineListDTO maNstLineListDTO);     
    
}

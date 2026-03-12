package enhance.kac.pmi.trend.service;

import java.util.List;

import common.bean.User;
import enhance.kac.pmi.trend.dto.KacPmiTrendDTO;


/**
 * 최근3개년점검결과추이 - service
 * @author  nhkim8548
 * @version $Id$
 * @since   1.0
 */
public interface KacPmiTrendService
{     
    public List findPmiTrendChart(KacPmiTrendDTO kacPmiTrendDTO, User user);
    
    public List findLineXAxis(KacPmiTrendDTO kacPmiTrendDTO, User user);
}

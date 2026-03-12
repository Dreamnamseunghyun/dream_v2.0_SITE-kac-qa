package enhance.kac.pmi.trend.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.pmi.trend.dto.KacPmiTrendDTO;


/**
 * 최근3개년점검결과추이 - DAO
 * @author  nhkim8548
 * @version $Id$
 * @since   1.0
 */
public interface KacPmiTrendDAO
{
    public List findPmiTrendChart(KacPmiTrendDTO kacPmiTrendDTO, User user);
    
    public List findLineXAxis(KacPmiTrendDTO kacPmiTrendDTO, User user);
}
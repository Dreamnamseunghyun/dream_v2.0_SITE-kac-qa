package enhance.dymos.makpi.mastck.service.spring;

import java.util.List;

import enhance.dymos.makpi.mastck.dao.MaStckChartDAO;
import enhance.dymos.makpi.mastck.dto.MaStckChartDTO;
import enhance.dymos.makpi.mastck.service.MaStckChartService;

/**
 * 재고지표 serviceimpl
 * @author kim21017
 * @version $Id: MaStckChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maStckChartServiceTarget"
 * @spring.txbn id="maStckChartService"
 * @spring.property name="maStckChartDAO" ref="maStckChartDAO"
 */
public class MaStckChartServiceImpl implements MaStckChartService
{
    private MaStckChartDAO maStckChartDAO = null;

    public MaStckChartDAO getMaStckChartDAO() {
		return maStckChartDAO;
	}

	public void setMaStckChartDAO(MaStckChartDAO maStckChartDAO) {
		this.maStckChartDAO = maStckChartDAO;
	}

	public List findList(MaStckChartDTO maStckChartDTO)
    {      
        return maStckChartDAO.findList(maStckChartDTO);
    }
	
	public List findChart(MaStckChartDTO maStckChartDTO)
    {      
        return maStckChartDAO.findChart(maStckChartDTO);
    }
}
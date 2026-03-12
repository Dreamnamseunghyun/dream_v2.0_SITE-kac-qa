package enhance.dymos.makpi.madaylocdn.service.spring;

import java.util.List;

import enhance.dymos.makpi.madaylocdn.dao.MaDayLocDnChartDAO;
import enhance.dymos.makpi.madaylocdn.dto.MaDayLocDnChartDTO;
import enhance.dymos.makpi.madaylocdn.service.MaDayLocDnChartService;

/**
 * 일일보전지표 serviceimpl
 * @author kim21017
 * @version $Id: MaDayLocDnChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maDayLocDnChartServiceTarget"
 * @spring.txbn id="maDayLocDnChartService"
 * @spring.property name="maDayLocDnChartDAO" ref="maDayLocDnChartDAO"
 */
public class MaDayLocDnChartServiceImpl implements MaDayLocDnChartService
{
    private MaDayLocDnChartDAO maDayLocDnChartDAO = null;

    public MaDayLocDnChartDAO getMaDayLocDnChartDAO() {
		return maDayLocDnChartDAO;
	}

	public void setMaDayLocDnChartDAO(MaDayLocDnChartDAO maDayLocDnChartDAO) {
		this.maDayLocDnChartDAO = maDayLocDnChartDAO;
	}

	public List findLnList(MaDayLocDnChartDTO maDayLocDnChartDTO)
    {      
        return maDayLocDnChartDAO.findLnList(maDayLocDnChartDTO);
    }
	
	public List findEqList(MaDayLocDnChartDTO maDayLocDnChartDTO)
    {      
        return maDayLocDnChartDAO.findEqList(maDayLocDnChartDTO);
    }
}
package enhance.kac.pmi.trend.form;

import common.struts.BaseForm;
import enhance.kac.pmi.trend.dto.KacPmiTrendDTO;

/**
 * 최근3개년점검결과추이 - Form
 * @author  nhkim8548
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacPmiTrendForm"
 */
public class KacPmiTrendForm extends BaseForm
{    
    //===============================================================
	/** 항행안전시설관리 */
    private KacPmiTrendDTO kacPmiTrendDTO = new KacPmiTrendDTO();

    public KacPmiTrendDTO getKacPmiTrendDTO()
    {
        return kacPmiTrendDTO;
    }

    public void setKacPmiTrendDTO(
            KacPmiTrendDTO kacPmiTrendDTO)
    {
        this.kacPmiTrendDTO = kacPmiTrendDTO;
    }
}

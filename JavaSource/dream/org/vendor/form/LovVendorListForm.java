package dream.org.vendor.form;

import common.struts.BaseForm;
import dream.comm.form.MaFinderAcForm;
import dream.org.vendor.dto.LovVendorListDTO;

/**
 * 거래처팝업 Form
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="lovVendorListForm"
 */
public class LovVendorListForm extends MaFinderAcForm
{
    /** 거래처팝업 DTO */
    private LovVendorListDTO lovVendorListDTO = new LovVendorListDTO();

	public LovVendorListDTO getLovVendorListDTO() 
	{
		return lovVendorListDTO;
	}

	public void setLovVendorListDTO(LovVendorListDTO lovVendorListDTO) 
	{
		this.lovVendorListDTO = lovVendorListDTO;
	}
}

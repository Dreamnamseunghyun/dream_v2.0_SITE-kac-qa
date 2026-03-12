package dream.work.pm.std.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.MaStdWoTypeDetailDTO;
import dream.work.pm.std.dto.MaStdWoTypeListDTO;
import dream.work.pm.std.dto.MaStdWorkDetailDTO;
import dream.work.pm.std.dto.MaStdWorkListDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maStdWorkDetailForm"
 */
public class MaStdWorkDetailForm extends BaseForm
{
    //========================================================================
    private MaStdPointCommonDTO maStdPointCommonDTO = new MaStdPointCommonDTO();
    private MaStdWoTypeListDTO maStdWoTypeListDTO=new MaStdWoTypeListDTO();
    private MaStdWoTypeDetailDTO maStdWoTypeDetailDTO=new MaStdWoTypeDetailDTO();
    //========================================================================
    private MaStdWorkListDTO maStdWorkListDTO = new MaStdWorkListDTO();
    private MaStdWorkDetailDTO maStdWorkDetailDTO = new MaStdWorkDetailDTO();

    private MaDocLibCommonDTO maDocLibCommonDTO=new MaDocLibCommonDTO();  
    
    
	public MaStdPointCommonDTO getMaStdPointCommonDTO() 
	{
		return maStdPointCommonDTO;
	}

	public void setMaStdPointCommonDTO(MaStdPointCommonDTO maStdPointCommonDTO) 
	{
		this.maStdPointCommonDTO = maStdPointCommonDTO;
	}

	public MaStdWorkDetailDTO getMaStdWorkDetailDTO() 
	{
		return maStdWorkDetailDTO;
	}

	public void setMaStdWorkDetailDTO(MaStdWorkDetailDTO maStdWorkDetailDTO) 
	{
		this.maStdWorkDetailDTO = maStdWorkDetailDTO;
	}

	public MaStdWorkListDTO getMaStdWorkListDTO() {
		return maStdWorkListDTO;
	}

	public void setMaStdWorkListDTO(MaStdWorkListDTO maStdWorkListDTO) {
		this.maStdWorkListDTO = maStdWorkListDTO;
	}

	public MaStdWoTypeListDTO getMaStdWoTypeListDTO() {
		return maStdWoTypeListDTO;
	}

	public void setMaStdWoTypeListDTO(MaStdWoTypeListDTO maStdWoTypeListDTO) {
		this.maStdWoTypeListDTO = maStdWoTypeListDTO;
	}

	public MaStdWoTypeDetailDTO getMaStdWoTypeDetailDTO() {
		return maStdWoTypeDetailDTO;
	}

	public void setMaStdWoTypeDetailDTO(MaStdWoTypeDetailDTO maStdWoTypeDetailDTO) {
		this.maStdWoTypeDetailDTO = maStdWoTypeDetailDTO;
	}

	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}

	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}

}
